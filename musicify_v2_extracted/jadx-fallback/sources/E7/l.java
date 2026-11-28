package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements Qj.InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3233b;

    public l(Rj.k r2) {
            r1 = this;
            r0 = 0
            r1.f3232a = r0
            r1.<init>()
            r1.f3233b = r2
            return
    }

    public l(p308oi.q r2) {
            r1 = this;
            r0 = 1
            r1.f3232a = r0
            r1.<init>()
            gi.i r2 = (p150gi.i) r2
            r1.f3233b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            int r0 = r2.f3232a
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            Rj.q r0 = new Rj.q
            java.lang.Object r2 = r2.f3233b
            gi.i r2 = (p150gi.i) r2
            r1 = 0
            r0.<init>(r2, r3, r1)
            Rj.p r2 = new Rj.p
            ei.e r3 = r4.getContext()
            r2.<init>(r4, r3)
            r3 = 1
            java.lang.Object r2 = H1.a.l(r2, r3, r2, r0)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L22
            goto L24
        L22:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L24:
            return r2
        L25:
            E7.k r0 = new E7.k
            r0.<init>(r3)
            java.lang.Object r2 = r2.f3233b
            Rj.k r2 = (Rj.k) r2
            java.lang.Object r2 = r2.collect(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L37
            goto L39
        L37:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L39:
            return r2
    }
}
