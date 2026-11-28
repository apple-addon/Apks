package H;

/* JADX INFO: renamed from: H.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1169j extends kotlin.jvm.internal.n implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q<java.lang.Object> f5809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.r<java.lang.Object> f5811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.r<H.InterfaceC1175m, java.lang.Object, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f5812d;

    public C1169j(M0.q<java.lang.Object> r1, java.lang.Object r2, H.r<java.lang.Object> r3, p308oi.r<? super H.InterfaceC1175m, java.lang.Object, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r4) {
            r0 = this;
            r0.f5809a = r1
            r0.f5810b = r2
            r0.f5811c = r3
            r0.f5812d = r4
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(H.U r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            H.U r7 = (H.U) r7
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0 = r9 & 6
            if (r0 != 0) goto L21
            r0 = r9 & 8
            if (r0 != 0) goto L17
            boolean r0 = r8.O(r7)
            goto L1b
        L17:
            boolean r0 = r8.C(r7)
        L1b:
            if (r0 == 0) goto L1f
            r0 = 4
            goto L20
        L1f:
            r0 = 2
        L20:
            r9 = r9 | r0
        L21:
            r0 = r9 & 19
            r1 = 1
            r2 = 18
            r3 = 0
            if (r0 == r2) goto L2b
            r0 = r1
            goto L2c
        L2b:
            r0 = r3
        L2c:
            r9 = r9 & r1
            boolean r9 = r8.s(r9, r0)
            if (r9 == 0) goto L87
            M0.q<java.lang.Object> r9 = r6.f5809a
            boolean r0 = r8.O(r9)
            java.lang.Object r1 = r6.f5810b
            boolean r2 = r8.C(r1)
            r0 = r0 | r2
            H.r<java.lang.Object> r2 = r6.f5811c
            boolean r4 = r8.C(r2)
            r0 = r0 | r4
            java.lang.Object r4 = r8.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L51
            if (r4 != r5) goto L59
        L51:
            H.i r4 = new H.i
            r4.<init>(r9, r1, r2)
            r8.t(r4)
        L59:
            oi.l r4 = (p308oi.l) r4
            p506z0.V.c(r7, r4, r8)
            F.K<S, z0.D1<O1.l>> r9 = r2.f5858e
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"
            kotlin.jvm.internal.l.e(r7, r0)
            r0 = r7
            H.V r0 = (H.V) r0
            z0.C0 r0 = r0.f5702b
            r9.m(r1, r0)
            java.lang.Object r9 = r8.A()
            if (r9 != r5) goto L7b
            H.n r9 = new H.n
            r9.<init>(r7)
            r8.t(r9)
        L7b:
            H.n r9 = (H.C1177n) r9
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            oi.r<H.m, java.lang.Object, z0.n, java.lang.Integer, kotlin.Unit> r6 = r6.f5812d
            r6.invoke(r9, r1, r8, r7)
            goto L8a
        L87:
            r8.I()
        L8a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
