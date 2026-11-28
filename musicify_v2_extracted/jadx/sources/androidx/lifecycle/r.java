package androidx.lifecycle;

import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/r$a;", "Lk5/c$a;", "<init>", "()V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k5.c.a {
        @Override // k5.c.a
        public final void a(p218k5.e owner) {
            kotlin.jvm.internal.l.g(owner, "owner");
            if (!(owner instanceof g0)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            f0 viewModelStore = ((g0) owner).getViewModelStore();
            p218k5.c savedStateRegistry = owner.getSavedStateRegistry();
            viewModelStore.getClass();
            LinkedHashMap linkedHashMap = viewModelStore.f31556a;
            for (String key : new HashSet(linkedHashMap.keySet())) {
                kotlin.jvm.internal.l.g(key, "key");
                b0 b0Var = (b0) linkedHashMap.get(key);
                if (b0Var != null) {
                    r.a(b0Var, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (new HashSet(linkedHashMap.keySet()).isEmpty()) {
                return;
            }
            savedStateRegistry.d();
        }
    }

    public static final void a(b0 b0Var, p218k5.c registry, AbstractC2922u lifecycle) {
        kotlin.jvm.internal.l.g(registry, "registry");
        kotlin.jvm.internal.l.g(lifecycle, "lifecycle");
        T t9 = (T) b0Var.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (t9 == null || t9.f31499c) {
            return;
        }
        t9.a(lifecycle, registry);
        AbstractC2922u.b bVarB = lifecycle.b();
        if (bVarB == AbstractC2922u.b.INITIALIZED || bVarB.a(AbstractC2922u.b.STARTED)) {
            registry.d();
        } else {
            lifecycle.a(new C2920s(lifecycle, registry));
        }
    }
}
