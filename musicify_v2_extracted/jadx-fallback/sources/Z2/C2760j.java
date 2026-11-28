package Z2;

/* JADX INFO: renamed from: Z2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2760j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27777c;

    public /* synthetic */ C2760j(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f27775a = r2
            r0.f27776b = r1
            r0.f27777c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.f27775a
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            switch(r0) {
                case 0: goto L37;
                default: goto Ld;
            }
        Ld:
            r0 = r7 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = 0
        L16:
            r7 = r7 & r2
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto L31
            z0.E1 r7 = p331q0.C5797z0.f69348a
            java.lang.Object r0 = r5.f27776b
            q0.S r0 = (p331q0.S) r0
            z0.P0 r7 = r7.b(r0)
            r0 = 8
            java.lang.Object r5 = r5.f27777c
            H0.h r5 = (H0.h) r5
            p506z0.F.a(r7, r5, r6, r0)
            goto L34
        L31:
            r6.I()
        L34:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L37:
            r7 = r7 & 3
            r0 = 2
            if (r7 != r0) goto L47
            boolean r7 = r6.j()
            if (r7 != 0) goto L43
            goto L47
        L43:
            r6.I()
            goto L91
        L47:
            z0.E1 r7 = X2.j.f25517b
            java.lang.Object r0 = r5.f27776b
            android.content.Context r0 = (android.content.Context) r0
            z0.P0 r7 = r7.b(r0)
            z0.E1 r1 = X2.j.f25519d
            java.lang.Object r5 = r5.f27777c
            Z2.l r5 = (Z2.C2764l) r5
            Z2.i r2 = r5.f27797f
            z0.P0 r1 = r1.b(r2)
            z0.T r2 = Z2.D.f27626a
            z0.C0 r3 = r5.f27802k
            java.lang.Object r3 = r3.getValue()
            android.os.Bundle r3 = (android.os.Bundle) r3
            if (r3 != 0) goto L6b
            android.os.Bundle r3 = android.os.Bundle.EMPTY
        L6b:
            z0.P0 r2 = r2.b(r3)
            z0.T r3 = X2.j.f25518c
            z0.C0 r4 = r5.f27801j
            java.lang.Object r4 = r4.getValue()
            z0.P0 r3 = r3.b(r4)
            z0.P0[] r7 = new p506z0.P0[]{r7, r1, r2, r3}
            Z2.k r1 = new Z2.k
            r1.<init>(r5, r0)
            r5 = 1
            r0 = -1811403166(0xffffffff94082e62, float:-6.875393E-27)
            H0.h r5 = H0.i.c(r0, r5, r1, r6)
            r0 = 56
            p506z0.F.b(r7, r5, r6, r0)
        L91:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
