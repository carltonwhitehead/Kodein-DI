package org.kodein.di.test

import kotlin.test.Test
import kotlin.test.assertEquals
import org.kodein.di.DI
import org.kodein.di.bindSet
import org.kodein.di.bindings.Scope
import org.kodein.di.bindings.ScopeRegistry
import org.kodein.di.bindings.StandardScopeRegistry
import org.kodein.di.instance
import org.kodein.di.on
import org.kodein.di.scoped
import org.kodein.di.singleton

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class Tests_29_ScopedSetBindings {

    @Test
    fun test_scoped_set_binding() {
        val di = DI {
            scoped(MyScope).apply {
                bindSet<SomeInterface> {
                    bind {
                        singleton {
                            SomeInterfaceImpl(
                                context = context
                            )
                        }
                    }
                }
            }
        }
        val container = MyScope.Container()

        val actual by di.on(container).instance<Set<SomeInterface>>()

        assertEquals(actual.size, 1)
    }
}

private object MyScope : Scope<MyScope.Container> {

    override fun getRegistry(context: Container) =
        context.scopeRegistry
            ?: StandardScopeRegistry().also { context.scopeRegistry = it }

    class Container {
        var scopeRegistry: ScopeRegistry? = null
    }
}

private interface SomeInterface

private class SomeInterfaceImpl(context: MyScope.Container) : SomeInterface
