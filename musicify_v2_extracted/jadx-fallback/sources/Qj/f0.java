package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16111c;

    public f0(Qj.InterfaceC1832g r1, Qj.InterfaceC1832g r2, p308oi.q r3) {
            r0 = this;
            r0.<init>()
            r0.f16109a = r1
            r0.f16110b = r2
            gi.i r3 = (p150gi.i) r3
            r0.f16111c = r3
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            Qj.g r0 = r4.f16109a
            Qj.g r1 = r4.f16110b
            r2 = 2
            Qj.g[] r2 = new Qj.InterfaceC1832g[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            Qj.h0 r0 = Qj.h0.f16116a
            Qj.g0 r1 = new Qj.g0
            gi.i r4 = r4.f16111c
            r3 = 0
            r1.<init>(r4, r3)
            java.lang.Object r4 = Rj.n.a(r5, r6, r0, r1, r2)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L20
            return r4
        L20:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
