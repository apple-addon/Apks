package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends Nj.J0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.coroutines.Continuation<kotlin.Unit> f13557d;

    public A0(p108ei.e r2, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            kotlin.coroutines.Continuation r2 = com.apple.android.music.library3.W.b(r1, r1, r3)
            r1.f13557d = r2
            return
    }

    @Override // Nj.C1733x0
    public final void s0() {
            r2 = this;
            kotlin.coroutines.Continuation<kotlin.Unit> r0 = r2.f13557d
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> Lc
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc
            Uj.C2509h.a(r1, r0)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            boolean r1 = r0 instanceof Nj.U
            if (r1 == 0) goto L15
            Nj.U r0 = (Nj.U) r0
            java.lang.Throwable r0 = r0.f13588a
        L15:
            ai.q$a r1 = p020ai.r.a(r0)
            r2.resumeWith(r1)
            throw r0
    }
}
