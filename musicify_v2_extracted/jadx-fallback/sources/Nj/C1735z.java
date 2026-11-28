package Nj;

/* JADX INFO: renamed from: Nj.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1735z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13686a;

    public /* synthetic */ C1735z(int r1) {
            r0 = this;
            r1 = 3
            r0.f13686a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1735z(int r1, byte r2) {
            r0 = this;
            r0.f13686a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r3 = r3.f13686a
            switch(r3) {
                case 0: goto L83;
                case 1: goto L66;
                case 2: goto L5d;
                case 3: goto L4b;
                case 4: goto L2c;
                default: goto L5;
            }
        L5:
            L0.w r4 = (L0.w) r4
            z1.S r5 = (p507z1.S) r5
            z1.L r3 = r5.f86319a
            L0.u r0 = p507z1.H.f86255i
            java.lang.Object r3 = p507z1.H.a(r3, r0, r4)
            z1.L r1 = r5.f86320b
            java.lang.Object r1 = p507z1.H.a(r1, r0, r4)
            z1.L r2 = r5.f86321c
            java.lang.Object r2 = p507z1.H.a(r2, r0, r4)
            z1.L r5 = r5.f86322d
            java.lang.Object r4 = p507z1.H.a(r5, r0, r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r1, r2, r4}
            java.util.ArrayList r3 = p042bi.o.p(r3)
            return r3
        L2c:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r5 = r3 & 3
            r0 = 2
            r1 = 1
            if (r5 == r0) goto L3c
            r5 = r1
            goto L3d
        L3c:
            r5 = 0
        L3d:
            r3 = r3 & r1
            boolean r3 = r4.s(r3, r5)
            if (r3 == 0) goto L45
            goto L48
        L45:
            r4.I()
        L48:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L4b:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.g(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5d:
            Z2.L r4 = (Z2.L) r4
            X2.s r5 = (X2.s) r5
            r4.f27658d = r5
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L66:
            L0.w r4 = (L0.w) r4
            U.L r5 = (U.L) r5
            int r3 = r5.h()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r5.i()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r4}
            java.util.List r3 = p042bi.o.t(r3)
            return r3
        L83:
            ei.e r4 = (p108ei.e) r4
            ei.e$a r5 = (ei.e.a) r5
            boolean r3 = r5 instanceof Nj.InterfaceC1730w
            if (r3 == 0) goto L96
            Nj.w r5 = (Nj.InterfaceC1730w) r5
            Nj.w r3 = r5.r()
            ei.e r3 = r4.plus(r3)
            goto L9a
        L96:
            ei.e r3 = r4.plus(r5)
        L9a:
            return r3
    }
}
