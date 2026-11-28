package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class R1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17604a;

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            Re.I1 r5 = r5.f17604a
            r5.g()
            Re.x0 r0 = r5.d()
            Re.w0 r0 = r0.f18191W
            boolean r0 = r0.b()
            if (r0 == 0) goto L1d
            Re.m0 r5 = r5.j()
            java.lang.String r0 = "Deferred Deep Link already retrieved. Not fetching again."
            Re.o0 r5 = r5.f17997y
            r5.b(r0)
            return
        L1d:
            Re.x0 r0 = r5.d()
            Re.y0 r0 = r0.f18192X
            long r0 = r0.a()
            Re.x0 r2 = r5.d()
            r3 = 1
            long r3 = r3 + r0
            Re.y0 r2 = r2.f18192X
            r2.b(r3)
            r2 = 5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L4f
            Re.m0 r0 = r5.j()
            java.lang.String r1 = "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries."
            Re.o0 r0 = r0.f17994j
            r0.b(r1)
            Re.x0 r5 = r5.d()
            Re.w0 r5 = r5.f18191W
            r0 = 1
            r5.a(r0)
            return
        L4f:
            Re.g2 r0 = r5.f17421V
            if (r0 != 0) goto L5c
            Re.g2 r0 = new Re.g2
            Re.R0 r1 = r5.f18141a
            r0.<init>(r5, r1)
            r5.f17421V = r0
        L5c:
            Re.g2 r5 = r5.f17421V
            r0 = 0
            r5.b(r0)
            return
    }
}
