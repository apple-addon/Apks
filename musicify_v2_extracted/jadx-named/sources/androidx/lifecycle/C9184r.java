package androidx.lifecycle;

import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;

/* JADX INFO: renamed from: androidx.lifecycle.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9184r {

    /* JADX INFO: renamed from: androidx.lifecycle.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/lifecycle/r$a;", "Lk5/c$a;", "<init>", "()V", "lifecycle-viewmodel-savedstate"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class a implements C19677c.a {
        @Override // p728k5.C19677c.a
        /* JADX INFO: renamed from: a */
        public final void mo12822a(InterfaceC19679e owner) {
            C19981l.m26525g(owner, "owner");
            if (!(owner instanceof InterfaceC9169g0)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            C9167f0 viewModelStore = ((InterfaceC9169g0) owner).getViewModelStore();
            C19677c savedStateRegistry = owner.getSavedStateRegistry();
            viewModelStore.getClass();
            LinkedHashMap linkedHashMap = viewModelStore.f32021a;
            for (String key : new HashSet(linkedHashMap.keySet())) {
                C19981l.m26525g(key, "key");
                AbstractC9159b0 abstractC9159b0 = (AbstractC9159b0) linkedHashMap.get(key);
                if (abstractC9159b0 != null) {
                    C9184r.m12821a(abstractC9159b0, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (new HashSet(linkedHashMap.keySet()).isEmpty()) {
                return;
            }
            savedStateRegistry.m26261d();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m12821a(AbstractC9159b0 abstractC9159b0, C19677c registry, AbstractC9187u lifecycle) {
        C19981l.m26525g(registry, "registry");
        C19981l.m26525g(lifecycle, "lifecycle");
        C9149T c9149t = (C9149T) abstractC9159b0.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (c9149t == null || c9149t.f31964c) {
            return;
        }
        c9149t.m12793a(lifecycle, registry);
        AbstractC9187u.b bVarMo12770b = lifecycle.mo12770b();
        if (bVarMo12770b == AbstractC9187u.b.INITIALIZED || bVarMo12770b.m12827a(AbstractC9187u.b.STARTED)) {
            registry.m26261d();
        } else {
            lifecycle.mo12769a(new C9185s(lifecycle, registry));
        }
    }
}
