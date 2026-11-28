package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements C3.C1004w.a, p389t.a, W0.i, r2.d.a, androidx.fragment.app.M, Dh.h, Dh.e, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8347b;

    public /* synthetic */ Y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8346a = r2
            r0.f8347b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f8346a
            switch(r0) {
                case 7: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f8347b
            com.apple.android.music.library.LibraryBaseViewModel r4 = (com.apple.android.music.library.LibraryBaseViewModel) r4
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            com.apple.android.music.library.LibraryBaseViewModel.h(r4, r5)
            return
        Lf:
            com.apple.android.music.model.SocialProfileStatus r5 = (com.apple.android.music.model.SocialProfileStatus) r5
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r1 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r2 = W7.d.c.PROFILE_BLOCK
            java.lang.Object r4 = r4.f8347b
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            java.lang.String r3 = r4.getTitle()
            java.lang.String r3 = r3.trim()
            r1.<init>(r2, r3)
            r0.f(r1)
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            if (r5 == r0) goto L32
            r4.setSocialProfileFollowStatus(r5)
        L32:
            ja.E0 r4 = p202ja.T0.e()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r0 = p202ja.T0.f60569m
            r4.h(r0, r5)
            P9.a r4 = new P9.a
            com.apple.android.music.viewmodel.e r5 = com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED
            r4.<init>(r5)
            P9.f.a(r4)
            return
    }

    @Override // p389t.a, Tf.e
    public java.lang.Object apply(java.lang.Object r2) {
            r1 = this;
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r1.f8347b
            U5.e r1 = (U5.C2431e) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.Object r1 = r1.invoke(r2)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r7, android.os.Bundle r8) {
            r6 = this;
            int r0 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r7 = com.apple.android.music.utils.G.f51106c
            java.lang.String r8 = r8.getString(r7)
            if (r8 != 0) goto L10
            return
        L10:
            java.lang.Object r6 = r6.f8347b
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r6 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r6
            O4.w r0 = E1.M.g(r6)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r7, r8)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r6}
            android.os.Bundle r2 = p352r2.c.a(r6)
            r3 = 0
            r4 = 0
            r1 = 2131362762(0x7f0a03ca, float:1.8345314E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8347b
            return r0
    }

    @Override // W0.i
    public double h(double r7) {
            r6 = this;
            java.lang.Object r6 = r6.f8347b
            W0.p r6 = (W0.p) r6
            double r0 = r6.f24721b
            double r2 = r6.f24724e
            double r4 = r6.f24723d
            double r2 = r2 * r4
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 < 0) goto L20
            double r2 = r6.f24725f
            double r7 = r7 - r2
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r6.f24720a
            double r2 = r2 / r4
            double r7 = java.lang.Math.pow(r7, r2)
            double r2 = r6.f24722c
            double r7 = r7 - r2
            double r7 = r7 / r0
            return r7
        L20:
            double r0 = r6.f24726g
            double r7 = r7 - r0
            double r7 = r7 / r4
            return r7
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f8346a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 0: goto L11;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f8347b
            J4.m4 r1 = (J4.m4) r1
            z3.P r1 = r1.f8796G
            r2.onTrackSelectionParametersChanged(r1)
            return
        L11:
            java.lang.Object r1 = r1.f8347b
            z3.E r1 = (p509z3.E) r1
            r2.onPlaybackParametersChanged(r1)
            return
    }

    @Override // r2.d.a
    public void onCancel() {
            r1 = this;
            java.lang.String r0 = "this$0"
            java.lang.Object r1 = r1.f8347b
            androidx.fragment.app.d0$b r1 = (androidx.fragment.app.d0.b) r1
            kotlin.jvm.internal.l.g(r1, r0)
            r1.a()
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.common.O r1 = (com.apple.android.music.common.O) r1
            java.lang.Object r0 = r0.f8347b
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            r0.getClass()
            java.util.ArrayList r0 = r1.f40601e
            r0.size()
            java.util.TreeMap r0 = r1.f40602f
            r0.size()
            java.util.ArrayList r1 = r1.f40601e
            int r1 = r1.size()
            int r0 = r0.size()
            if (r1 <= r0) goto L21
            r0 = 1
            return r0
        L21:
            r0 = 0
            return r0
    }
}
