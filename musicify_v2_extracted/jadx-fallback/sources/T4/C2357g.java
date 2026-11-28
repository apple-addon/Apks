package T4;

/* JADX INFO: renamed from: T4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2357g implements Qj.InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f20988b;

    public /* synthetic */ C2357g(Qj.InterfaceC1832g r1, int r2) {
            r0 = this;
            r0.f20987a = r2
            r0.f20988b = r1
            r0.<init>()
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            int r0 = r1.f20987a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            ja.Z r0 = new ja.Z
            r0.<init>(r2)
            Qj.g r1 = r1.f20988b
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L15
            goto L17
        L15:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L17:
            return r1
        L18:
            T4.f r0 = new T4.f
            r0.<init>(r2)
            Qj.g r1 = r1.f20988b
            Qj.m0 r1 = (Qj.m0) r1
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L2a
            goto L2c
        L2a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L2c:
            return r1
    }
}
