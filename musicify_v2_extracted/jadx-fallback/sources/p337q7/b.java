package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends com.airbnb.epoxy.D<p337q7.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f69414H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f69415L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f69416M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f69417Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f69418T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f69419U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f69420V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f69421W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f69422X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f69423Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f69424Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f69425a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f69426b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f69427c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f69428d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f69429e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p258m7.f f69430f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f69431g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f69432h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final java.text.NumberFormat f69433i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float f69434j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f69435k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final float f69436k0;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f69437x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f69438y;

    public b(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.<init>()
            r0.f69435k = r1
            java.lang.String r1 = ""
            r0.l = r1
            r0.f69437x = r1
            r0.f69416M = r1
            r1 = 1
            r0.f69421W = r1
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.text.NumberFormat r1 = java.text.NumberFormat.getInstance(r1)
            r0.f69433i0 = r1
            r1 = 1028443341(0x3d4ccccd, float:0.05)
            r0.f69434j0 = r1
            r1 = 1034147594(0x3da3d70a, float:0.08)
            r0.f69436k0 = r1
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.S(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.J(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public /* bridge */ /* synthetic */ void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.S(r1)
            return
    }

    public final void J(p337q7.a r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 2
            r3 = 0
            r4 = 1
            java.lang.String r5 = "holder"
            kotlin.jvm.internal.l.g(r1, r5)
            m7.f r5 = r0.f69430f0
            if (r5 != 0) goto L16
            int r5 = p258m7.f.f65148k
            m7.f r5 = m7.f.a.d()
        L16:
            com.apple.android.music.common.views.CustomTextView r6 = r1.g()
            java.lang.String r7 = r0.l
            r6.setText(r7)
            boolean r6 = r0.M()
            if (r6 == 0) goto L3b
            com.apple.android.music.common.views.CustomTextView r6 = r1.g()
            r6.setEnabled(r4)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f()
            r6.setEnabled(r4)
            android.view.View r6 = r1.i()
            r6.setEnabled(r4)
            goto L50
        L3b:
            com.apple.android.music.common.views.CustomTextView r6 = r1.g()
            r6.setEnabled(r3)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f()
            r6.setEnabled(r3)
            android.view.View r6 = r1.i()
            r6.setEnabled(r3)
        L50:
            boolean r6 = r0.f69422X
            r7 = 8
            if (r6 == 0) goto L67
            com.apple.android.music.common.views.CustomTextView r6 = r1.f()
            r6.setVisibility(r3)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f()
            java.lang.String r8 = r0.f69437x
            r6.setText(r8)
            goto L6e
        L67:
            com.apple.android.music.common.views.CustomTextView r6 = r1.f()
            r6.setVisibility(r7)
        L6e:
            boolean r6 = r0.O()
            java.lang.String r8 = "videoGlyph"
            r9 = 0
            if (r6 == 0) goto L83
            android.widget.ImageView r6 = r1.f69410j
            if (r6 == 0) goto L7f
            r6.setVisibility(r3)
            goto L8a
        L7f:
            kotlin.jvm.internal.l.m(r8)
            throw r9
        L83:
            android.widget.ImageView r6 = r1.f69410j
            if (r6 == 0) goto L482
            r6.setVisibility(r7)
        L8a:
            com.apple.android.music.common.views.CustomTextView r6 = r1.g()
            java.lang.String r10 = r0.l
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r0.f69435k
            boolean r12 = r11.isExplicit()
            com.apple.android.music.utils.i1.s(r6, r10, r12)
            boolean r6 = r0.N()
            java.lang.String r10 = "favoriteImageView"
            java.lang.String r12 = "popularityIndicator"
            r13 = 4
            if (r6 == 0) goto Lbb
            android.widget.ImageView r6 = r1.f69404d
            if (r6 == 0) goto Lb7
            r6.setVisibility(r13)
            android.widget.ImageView r6 = r1.f69405e
            if (r6 == 0) goto Lb3
            r6.setVisibility(r3)
            goto Ld0
        Lb3:
            kotlin.jvm.internal.l.m(r10)
            throw r9
        Lb7:
            kotlin.jvm.internal.l.m(r12)
            throw r9
        Lbb:
            android.widget.ImageView r6 = r1.f69404d
            if (r6 == 0) goto L47c
            boolean r14 = r0.f69438y
            if (r14 == 0) goto Lc5
            r14 = r3
            goto Lc6
        Lc5:
            r14 = r13
        Lc6:
            r6.setVisibility(r14)
            android.widget.ImageView r6 = r1.f69405e
            if (r6 == 0) goto L476
            r6.setVisibility(r13)
        Ld0:
            com.apple.android.music.common.views.IndexDancingBarView r6 = r1.e()
            boolean r14 = r0.f69414H
            r6.setPlaying(r14)
            java.lang.String r6 = r0.f69415L
            if (r6 == 0) goto L10e
            java.lang.String r14 = "itemIndex"
            if (r6 == 0) goto L108
            java.text.NumberFormat r6 = r0.f69433i0
            r6.setGroupingUsed(r3)
            com.apple.android.music.common.views.IndexDancingBarView r15 = r1.e()
            android.widget.TextView r15 = r15.getIndexView()
            r16 = r9
            java.lang.String r9 = r0.f69415L
            if (r9 == 0) goto L104
            int r9 = java.lang.Integer.parseInt(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r6 = r6.format(r9)
            r15.setText(r6)
            goto L11d
        L104:
            kotlin.jvm.internal.l.m(r14)
            throw r16
        L108:
            r16 = r9
            kotlin.jvm.internal.l.m(r14)
            throw r16
        L10e:
            r16 = r9
            com.apple.android.music.common.views.IndexDancingBarView r6 = r1.e()
            android.widget.TextView r6 = r6.getIndexView()
            java.lang.String r9 = " "
            r6.setText(r9)
        L11d:
            com.apple.android.music.common.views.CustomTextView r6 = r1.f69413n
            java.lang.String r9 = "getContext(...)"
            if (r6 == 0) goto L18f
            java.lang.String r14 = r0.f69416M
            r6.setText(r14)
            java.lang.String r14 = r0.f69416M
            java.lang.String r15 = ":"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            r7 = 6
            java.util.List r7 = Gj.A.a0(r14, r15, r7)
            int r14 = r7.size()
            java.lang.String r15 = ""
            if (r14 == r4) goto L18c
            if (r14 == r2) goto L16d
            r13 = 3
            if (r14 == r13) goto L143
            goto L18c
        L143:
            java.lang.Object r13 = r7.get(r3)
            java.lang.String r13 = (java.lang.String) r13
            int r13 = java.lang.Integer.parseInt(r13)
            java.lang.Object r14 = r7.get(r4)
            java.lang.String r14 = (java.lang.String) r14
            int r14 = java.lang.Integer.parseInt(r14)
            java.lang.Object r7 = r7.get(r2)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = java.lang.Integer.parseInt(r7)
            android.content.Context r15 = r6.getContext()
            kotlin.jvm.internal.l.f(r15, r9)
            java.lang.String r15 = com.apple.android.music.utils.J.q(r15, r13, r14, r7)
            goto L18c
        L16d:
            java.lang.Object r13 = r7.get(r3)
            java.lang.String r13 = (java.lang.String) r13
            int r13 = java.lang.Integer.parseInt(r13)
            java.lang.Object r7 = r7.get(r4)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = java.lang.Integer.parseInt(r7)
            android.content.Context r14 = r6.getContext()
            kotlin.jvm.internal.l.f(r14, r9)
            java.lang.String r15 = com.apple.android.music.utils.J.r(r14, r13, r7)
        L18c:
            r6.setContentDescription(r15)
        L18f:
            boolean r6 = r0.L()
            if (r6 == 0) goto L1ef
            com.apple.android.music.common.views.CustomCheckBox r6 = r1.c()
            boolean r7 = r0.L()
            if (r7 == 0) goto L1a1
            r7 = r3
            goto L1a3
        L1a1:
            r7 = 8
        L1a3:
            r6.setVisibility(r7)
            com.apple.android.music.common.views.CustomCheckBox r6 = r1.c()
            boolean r7 = r0.Q()
            r6.setChecked(r7)
            boolean r6 = r0.P()
            java.lang.String r7 = "previewProgressView"
            if (r6 == 0) goto L1da
            com.apple.android.music.common.views.IndexDancingBarView r6 = r1.e()
            r13 = 4
            r6.setVisibility(r13)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.f69407g
            if (r6 == 0) goto L1d6
            r6.setVisibility(r3)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.f69407g
            if (r6 == 0) goto L1d2
            float r7 = r0.f69427c0
            r6.setDownloadProgress(r7)
            goto L1f8
        L1d2:
            kotlin.jvm.internal.l.m(r7)
            throw r16
        L1d6:
            kotlin.jvm.internal.l.m(r7)
            throw r16
        L1da:
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.f69407g
            if (r6 == 0) goto L1eb
            r13 = 8
            r6.setVisibility(r13)
            com.apple.android.music.common.views.IndexDancingBarView r6 = r1.e()
            r6.setVisibility(r3)
            goto L1f8
        L1eb:
            kotlin.jvm.internal.l.m(r7)
            throw r16
        L1ef:
            r13 = 8
            com.apple.android.music.common.views.CustomCheckBox r6 = r1.c()
            r6.setVisibility(r13)
        L1f8:
            boolean r6 = r0.L()
            if (r6 != 0) goto L2a5
            com.apple.android.music.download.controller.a r6 = com.apple.android.music.download.controller.a.f43025a
            int r7 = r0.f69424Z
            r6.getClass()
            int r6 = com.apple.android.music.download.controller.a.h(r7)
            r11.getTitle()
            r11.getPersistentId()
            int r7 = r0.f69424Z
            if (r7 != r2) goto L242
            android.widget.ImageView r6 = r1.h()
            r13 = 8
            r6.setVisibility(r13)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.b()
            r6.setVisibility(r3)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.b()
            float r7 = r0.f69425a0
            r6.setDownloadProgress(r7)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.b()
            android.widget.ImageView r7 = r1.h()
            android.content.Context r7 = r7.getContext()
            float r9 = r0.f69425a0
            java.lang.String r7 = com.apple.android.music.common.TrackActionButton.i(r9, r7)
            r6.setContentDescription(r7)
            goto L29d
        L242:
            if (r6 == 0) goto L28c
            android.widget.ImageView r7 = r1.h()
            r7.setVisibility(r3)
            android.widget.ImageView r7 = r1.h()
            android.widget.ImageView r13 = r1.h()
            android.content.Context r13 = r13.getContext()
            android.graphics.drawable.Drawable r6 = r13.getDrawable(r6)
            r7.setImageDrawable(r6)
            android.widget.ImageView r6 = r1.h()
            L7.b r7 = L7.b.f11625a
            android.widget.ImageView r13 = r1.h()
            android.content.Context r13 = r13.getContext()
            kotlin.jvm.internal.l.f(r13, r9)
            int r9 = r0.f69424Z
            r7.getClass()
            java.lang.String r7 = L7.b.a(r13, r9)
            r6.setContentDescription(r7)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.b()
            r13 = 8
            r6.setVisibility(r13)
            android.widget.ImageView r6 = r1.h()
            L7.b.b(r6)
            goto L29d
        L28c:
            r13 = 8
            android.widget.ImageView r6 = r1.h()
            r7 = 4
            r6.setVisibility(r7)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.b()
            r6.setVisibility(r13)
        L29d:
            android.widget.ImageView r6 = r1.d()
            r6.setVisibility(r3)
            goto L2bc
        L2a5:
            r13 = 8
            android.widget.ImageView r6 = r1.h()
            r6.setVisibility(r13)
            com.apple.android.music.download.views.DownloadProgressButton r6 = r1.b()
            r6.setVisibility(r13)
            android.widget.ImageView r6 = r1.d()
            r6.setVisibility(r13)
        L2bc:
            android.view.View r6 = r1.i()
            com.airbnb.epoxy.q0 r7 = r0.f69431g0
            r6.setOnClickListener(r7)
            android.view.View r6 = r1.i()
            com.airbnb.epoxy.q0 r7 = r0.f69432h0
            r6.setOnLongClickListener(r7)
            boolean r6 = r0.L()
            if (r6 != 0) goto L2e3
            m7.d r6 = r5.a()
            android.view.View r7 = r1.i()
            int r6 = r6.f65131h
            android.graphics.drawable.Drawable r6 = com.apple.android.music.utils.i1.C(r7, r6)
            goto L308
        L2e3:
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.view.View r7 = r1.i()
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources$Theme r7 = r7.getTheme()
            r9 = 16843534(0x101030e, float:2.369575E-38)
            r7.resolveAttribute(r9, r6, r4)
            android.view.View r7 = r1.i()
            android.content.Context r7 = r7.getContext()
            int r6 = r6.resourceId
            android.graphics.drawable.Drawable r6 = r7.getDrawable(r6)
        L308:
            java.lang.String r7 = r0.f69417Q
            java.lang.String r9 = r11.getId()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r9)
            if (r7 == 0) goto L38f
            boolean r7 = r0.L()
            if (r7 != 0) goto L351
            boolean r7 = r5.d()
            if (r7 == 0) goto L328
            r7 = -1
            float r9 = r0.f69434j0
            int r7 = com.apple.android.music.utils.F.e(r9, r7)
            goto L330
        L328:
            r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            float r9 = r0.f69436k0
            int r7 = com.apple.android.music.utils.F.e(r9, r7)
        L330:
            int r9 = r5.b()
            boolean r13 = r5.d()
            int r7 = com.apple.android.music.utils.F.a(r9, r7, r13)
            boolean r9 = r5.d()
            if (r9 == 0) goto L345
            android.graphics.BlendMode r9 = android.graphics.BlendMode.LIGHTEN
            goto L347
        L345:
            android.graphics.BlendMode r9 = android.graphics.BlendMode.DARKEN
        L347:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r7, r9)
            goto L36b
        L351:
            android.view.View r7 = r1.i()
            android.content.Context r7 = r7.getContext()
            r9 = 2131100743(0x7f060447, float:1.7813876E38)
            int r7 = r7.getColor(r9)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            android.graphics.BlendMode r9 = android.graphics.BlendMode.SRC_IN
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r7, r9)
        L36b:
            java.lang.Object r7 = r13.component1()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r9 = r13.component2()
            android.graphics.BlendMode r9 = (android.graphics.BlendMode) r9
            android.graphics.drawable.ColorDrawable r13 = new android.graphics.drawable.ColorDrawable
            r13.<init>(r7)
            r13.setTintBlendMode(r9)
            android.graphics.drawable.LayerDrawable r7 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r2 = new android.graphics.drawable.Drawable[r2]
            r2[r3] = r13
            r2[r4] = r6
            r7.<init>(r2)
            r6 = r7
        L38f:
            if (r6 == 0) goto L398
            android.view.View r2 = r1.i()
            r2.setBackground(r6)
        L398:
            boolean r2 = r0.L()
            if (r2 != 0) goto L44a
            m7.d$a r2 = r5.c()
            com.apple.android.music.common.views.CustomTextView r6 = r1.g()
            android.content.res.ColorStateList r7 = r2.f65140f
            r6.setTextColor(r7)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f()
            android.content.res.ColorStateList r7 = r2.f65141g
            r6.setTextColor(r7)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f69413n
            if (r6 == 0) goto L3bb
            r6.setTextColor(r7)
        L3bb:
            android.view.View r6 = r1.f69412m
            if (r6 == 0) goto L444
            m7.d r5 = r5.a()
            int r5 = r5.f65134k
            r6.setBackgroundColor(r5)
            com.apple.android.music.common.views.IndexDancingBarView r5 = r1.e()
            int r6 = r2.f65135a
            r5.setDancingBarColor(r6)
            com.apple.android.music.common.views.IndexDancingBarView r5 = r1.e()
            android.widget.TextView r5 = r5.getIndexView()
            r5.setTextColor(r7)
            com.apple.android.music.download.views.DownloadProgressButton r5 = r1.b()
            com.apple.android.music.common.views.CircleView r7 = r5.f42597b
            if (r7 == 0) goto L3e9
            int r9 = r2.f65137c
            r7.setColor(r9)
        L3e9:
            com.apple.android.music.common.views.CircleProgressView r7 = r5.f42598c
            if (r7 == 0) goto L3f0
            r7.setTintColor(r6)
        L3f0:
            android.widget.ProgressBar r5 = r5.f42599d
            if (r5 == 0) goto L3fd
            android.graphics.drawable.Drawable r5 = r5.getIndeterminateDrawable()
            android.graphics.PorterDuff$Mode r7 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r5.setColorFilter(r6, r7)
        L3fd:
            com.apple.android.music.common.views.CustomTextView r5 = r1.g()
            int r6 = r2.f65136b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.setExplicitBadgeColor(r6)
            int r5 = p258m7.f.f65148k
            android.widget.ImageView r5 = r1.h()
            android.widget.ImageView[] r5 = new android.widget.ImageView[]{r5}
            android.content.res.ColorStateList r2 = r2.f65142h
            m7.f.a.b(r2, r5)
            android.widget.ImageView r5 = r1.f69405e
            if (r5 == 0) goto L440
            android.widget.ImageView r6 = r1.f69404d
            if (r6 == 0) goto L43c
            android.widget.ImageView[] r5 = new android.widget.ImageView[]{r5, r6}
            m7.f.a.b(r2, r5)
            android.widget.ImageView r5 = r1.f69410j
            if (r5 == 0) goto L438
            android.widget.ImageView r6 = r1.d()
            android.widget.ImageView[] r5 = new android.widget.ImageView[]{r5, r6}
            m7.f.a.b(r2, r5)
            goto L44a
        L438:
            kotlin.jvm.internal.l.m(r8)
            throw r16
        L43c:
            kotlin.jvm.internal.l.m(r12)
            throw r16
        L440:
            kotlin.jvm.internal.l.m(r10)
            throw r16
        L444:
            java.lang.String r0 = "divider"
            kotlin.jvm.internal.l.m(r0)
            throw r16
        L44a:
            com.apple.android.music.common.views.CustomTextView r2 = r1.g()
            boolean r5 = r0.R()
            if (r5 != 0) goto L45d
            boolean r5 = r0.M()
            if (r5 != 0) goto L45b
            goto L45d
        L45b:
            r5 = r3
            goto L45e
        L45d:
            r5 = r4
        L45e:
            p338q8.G0.s(r2, r11, r5)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f()
            boolean r2 = r0.R()
            if (r2 != 0) goto L471
            boolean r0 = r0.M()
            if (r0 != 0) goto L472
        L471:
            r3 = r4
        L472:
            p338q8.G0.s(r1, r11, r3)
            return
        L476:
            r16 = r9
            kotlin.jvm.internal.l.m(r10)
            throw r16
        L47c:
            r16 = r9
            kotlin.jvm.internal.l.m(r12)
            throw r16
        L482:
            r16 = r9
            kotlin.jvm.internal.l.m(r8)
            throw r16
    }

    public final void K(p337q7.a r2, com.airbnb.epoxy.AbstractC3245w<?> r3) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            q7.b r3 = (p337q7.b) r3
            boolean r3 = r3.Q()
            boolean r0 = r1.Q()
            if (r3 == r0) goto L1d
            com.apple.android.music.common.views.CustomCheckBox r2 = r2.c()
            boolean r1 = r1.Q()
            r2.setChecked(r1)
            return
        L1d:
            r1.J(r2)
            return
    }

    public boolean L() {
            r0 = this;
            boolean r0 = r0.f69419U
            return r0
    }

    public boolean M() {
            r0 = this;
            boolean r0 = r0.f69421W
            return r0
    }

    public boolean N() {
            r0 = this;
            boolean r0 = r0.f69429e0
            return r0
    }

    public boolean O() {
            r0 = this;
            boolean r0 = r0.f69423Y
            return r0
    }

    public boolean P() {
            r0 = this;
            boolean r0 = r0.f69426b0
            return r0
    }

    public boolean Q() {
            r0 = this;
            boolean r0 = r0.f69420V
            return r0
    }

    public boolean R() {
            r0 = this;
            boolean r0 = r0.f69428d0
            return r0
    }

    public void S(p337q7.a r1) {
            r0 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r1, r0)
            android.view.View r0 = r1.i()
            r1 = 0
            r0.setOnClickListener(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void f(com.airbnb.epoxy.AbstractC3243u r1, com.airbnb.epoxy.AbstractC3245w r2) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.K(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void h(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            q7.a r2 = (p337q7.a) r2
            r0.K(r2, r1)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.J(r1)
            return
    }
}
