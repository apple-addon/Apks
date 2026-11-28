package T4;

/* JADX INFO: renamed from: T4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2367q implements Qj.InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f21057b;

    public /* synthetic */ C2367q(Qj.InterfaceC1832g r1, int r2) {
            r0 = this;
            r0.f21056a = r2
            r0.f21057b = r1
            r0.<init>()
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            int r0 = r1.f21056a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            ja.l0 r0 = new ja.l0
            r0.<init>(r2)
            Qj.g r1 = r1.f21057b
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L15
            goto L17
        L15:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L17:
            return r1
        L18:
            T4.p r0 = new T4.p
            r0.<init>(r2)
            Qj.g r1 = r1.f21057b
            Qj.y0 r1 = (Qj.y0) r1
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
