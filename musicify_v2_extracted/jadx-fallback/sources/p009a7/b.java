package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28826b;

    public /* synthetic */ b(com.apple.android.music.ui.modal.X r1, int r2) {
            r0 = this;
            r2 = 2
            r0.f28825a = r2
            r0.<init>()
            r0.f28826b = r1
            return
    }

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f28825a = r2
            r0.f28826b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            java.lang.Object r0 = r6.f28826b
            int r6 = r6.f28825a
            switch(r6) {
                case 0: goto La5;
                case 1: goto L8d;
                case 2: goto L79;
                default: goto L7;
            }
        L7:
            O1.k r7 = (O1.k) r7
            O1.k r8 = (O1.k) r8
            float r6 = p446w0.C6431j2.f79280a
            int r6 = r8.f14402a
            int r1 = r7.f14404c
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r6 < r1) goto L18
        L16:
            r6 = r3
            goto L3e
        L18:
            int r6 = r8.f14404c
            int r1 = r7.f14402a
            if (r6 > r1) goto L20
            r6 = r2
            goto L3e
        L20:
            int r4 = r8.d()
            if (r4 != 0) goto L27
            goto L16
        L27:
            int r4 = r8.f14402a
            int r1 = java.lang.Math.max(r1, r4)
            int r5 = r7.f14404c
            int r6 = java.lang.Math.min(r5, r6)
            int r6 = r6 + r1
            int r6 = r6 / 2
            int r6 = r6 - r4
            float r6 = (float) r6
            int r1 = r8.d()
            float r1 = (float) r1
            float r6 = r6 / r1
        L3e:
            int r1 = r8.f14403b
            int r4 = r7.f14405d
            if (r1 < r4) goto L46
        L44:
            r2 = r3
            goto L68
        L46:
            int r5 = r8.f14405d
            int r7 = r7.f14403b
            if (r5 > r7) goto L4d
            goto L68
        L4d:
            int r2 = r8.b()
            if (r2 != 0) goto L54
            goto L44
        L54:
            int r7 = java.lang.Math.max(r7, r1)
            int r2 = java.lang.Math.min(r4, r5)
            int r2 = r2 + r7
            int r2 = r2 / 2
            int r2 = r2 - r1
            float r7 = (float) r2
            int r8 = r8.b()
            float r8 = (float) r8
            float r2 = r7 / r8
        L68:
            long r6 = V0.C2551q.a(r6, r2)
            V0.l0 r8 = new V0.l0
            r8.<init>(r6)
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r8)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L79:
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            r6 = 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            com.apple.android.music.ui.modal.X r0 = (com.apple.android.music.ui.modal.X) r0
            com.apple.android.music.ui.modal.D.c(r0, r7, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L8d:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            java.util.List r8 = (java.util.List) r8
            java.lang.String r7 = "entities"
            kotlin.jvm.internal.l.g(r8, r7)
            int r7 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            r7 = 0
            com.apple.android.music.profiles.CuratorLabelFragment r0 = (com.apple.android.music.profiles.CuratorLabelFragment) r0
            r0.onLockupLongClicked(r6, r8, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        La5:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            Nj.G r8 = (Nj.G) r8
            int r6 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            java.lang.String r6 = "cause"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "lifecycleScope"
            kotlin.jvm.internal.l.g(r8, r6)
            boolean r6 = Nj.H.g(r8)
            if (r6 == 0) goto Lc0
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r0 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r0
            r0.t1()
        Lc0:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
