package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b f30157a;

    public c(androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b r1) {
            r0 = this;
            r0.f30157a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r1 = this;
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r1 = r1.f30157a
            Ck.q0 r1 = r1.f29992a
            java.lang.Object r1 = r1.f2390a
            J0.d r1 = (J0.d) r1
            boolean r0 = r1.f7839b
            if (r0 == 0) goto Ld
            goto L1c
        Ld:
            boolean r0 = r1.f7840c
            if (r0 == 0) goto L16
            java.lang.String r0 = "ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?"
            K0.a.a(r0)
        L16:
            r1.a()
            r0 = 1
            r1.f7840c = r0
        L1c:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
