package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends p054c8.h<Fa.c> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f4182H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4183L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4184M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f4185Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f4186T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4187U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.Integer f4188V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f4189W;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.MediaEntity f4190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f4191y;

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.c r1 = (Fa.c) r1
            r0.J(r1)
            return
    }

    public final void J(Fa.c r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "holder"
            kotlin.jvm.internal.l.g(r1, r2)
            super.C(r18)
            boolean r2 = r0.L()
            r3 = 4
            r4 = 0
            if (r2 == 0) goto L1c
            android.widget.ImageView r2 = r1.f()
            r2.setVisibility(r4)
            goto L23
        L1c:
            android.widget.ImageView r2 = r1.f()
            r2.setVisibility(r3)
        L23:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f4190x
            int r5 = r2.getContentType()
            r6 = 0
            r7 = 37
            r8 = 7
            r9 = 8
            if (r5 != r8) goto L39
            android.widget.FrameLayout r5 = r1.h()
            r5.setVisibility(r9)
            goto Laa
        L39:
            int r5 = r2.getContentType()
            if (r5 != r7) goto L65
            java.lang.String r5 = r2.getImageUrl()
            if (r5 == 0) goto L4b
            boolean r5 = Gj.A.Q(r5)
            if (r5 == 0) goto L65
        L4b:
            com.apple.android.music.common.CustomImageView r5 = r1.g()
            r5.setVisibility(r9)
            com.apple.android.music.common.views.Monogram r5 = r1.j()
            r5.setVisibility(r4)
            com.apple.android.music.common.views.Monogram r5 = r1.j()
            java.lang.String r10 = r2.getTitle()
            r5.setUserName(r10)
            goto Laa
        L65:
            android.widget.FrameLayout r5 = r1.h()
            r5.setVisibility(r4)
            com.apple.android.music.common.CustomImageView r5 = r1.g()
            r5.setVisibility(r4)
            com.apple.android.music.common.views.Monogram r5 = r1.j()
            r5.setVisibility(r9)
            com.apple.android.music.model.CollectionItemView r5 = r2.toCollectionItemView(r6)
            if (r5 == 0) goto Laa
            com.apple.android.music.common.CustomImageView r10 = r1.g()
            float r11 = r5.getImageAspectRatio()
            r10.setAspectRatio(r11)
            float r10 = r5.getImageAspectRatio()
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r11 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r11.<init>(r5)
            androidx.lifecycle.H r5 = r11.getLiveImageUrls()
            com.apple.android.music.common.MLArtworkObserver r12 = new com.apple.android.music.common.MLArtworkObserver
            com.apple.android.music.common.CustomImageView r13 = r1.g()
            j7.a r14 = p199j7.a.BOUNDED_BOX
            r12.<init>(r13, r11, r14)
            r5.observe(r0, r12)
            r11.notifyInitialImageUrl()
            goto Lac
        Laa:
            r10 = 1065353216(0x3f800000, float:1.0)
        Lac:
            com.apple.android.music.common.views.CustomTextView r5 = r1.e()
            r5.setVisibility(r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.m()
            java.lang.String r11 = r2.getTitle()
            boolean r12 = r2.isExplicit()
            com.apple.android.music.utils.i1.s(r5, r11, r12)
            com.apple.android.music.common.views.CustomTextView r5 = r1.m()
            gc.d r11 = p144gc.d.d()
            com.apple.android.music.common.views.CustomTextView r12 = r1.m()
            android.content.Context r12 = r12.getContext()
            r11.getClass()
            boolean r11 = p144gc.d.c(r12)
            r12 = 1
            r11 = r11 ^ r12
            p338q8.G0.s(r5, r2, r11)
            com.apple.android.music.common.views.CustomTextView r5 = r1.m()
            boolean r11 = r0.f4183L
            p338q8.G0.u(r5, r11)
            com.apple.android.music.common.views.CustomCheckBox r5 = r1.d()
            boolean r11 = r0.f4183L
            r11 = r11 ^ r12
            r5.setEnabled(r11)
            android.widget.TextView r5 = r1.l()
            android.content.Context r5 = r5.getContext()
            java.lang.String r11 = "getContext(...)"
            kotlin.jvm.internal.l.f(r5, r11)
            r2.getTitle()
            r2.getContentType()
            int r13 = r2.getContentType()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            int r14 = r13.intValue()
            r15 = 6
            r16 = r6
            java.lang.String r6 = "getString(...)"
            r9 = 30
            r4 = 27
            r8 = 14
            r7 = 2
            if (r14 != r15) goto L12a
            r13 = 2132020030(0x7f140b3e, float:1.9678412E38)
            java.lang.String r5 = r5.getString(r13)
            kotlin.jvm.internal.l.f(r5, r6)
            goto L209
        L12a:
            int r14 = r13.intValue()
            r15 = 3
            if (r14 != r15) goto L137
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.c(r5, r2)
            goto L209
        L137:
            int r14 = r13.intValue()
            if (r14 != r12) goto L143
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.j(r5, r2)
            goto L209
        L143:
            int r14 = r13.intValue()
            if (r14 != r3) goto L14f
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.g(r5, r2)
            goto L209
        L14f:
            int r14 = r13.intValue()
            r15 = 11
            if (r14 != r15) goto L15d
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.d(r5, r2)
            goto L209
        L15d:
            int r14 = r13.intValue()
            r15 = 12
            if (r14 != r15) goto L16b
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.d(r5, r2)
            goto L209
        L16b:
            int r14 = r13.intValue()
            r15 = 9
            if (r14 != r15) goto L179
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.k(r5, r2)
            goto L209
        L179:
            int r14 = r13.intValue()
            if (r14 != r7) goto L185
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.m(r5, r2)
            goto L209
        L185:
            int r14 = r13.intValue()
            if (r14 != r8) goto L191
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.l(r5, r2)
            goto L209
        L191:
            int r14 = r13.intValue()
            r15 = 33
            if (r14 != r15) goto L19f
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.h(r5, r2)
            goto L209
        L19f:
            int r14 = r13.intValue()
            if (r14 != r4) goto L1aa
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.e(r5, r2)
            goto L209
        L1aa:
            int r14 = r13.intValue()
            if (r14 != r9) goto L1b5
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.f(r5, r2)
            goto L209
        L1b5:
            int r14 = r13.intValue()
            r15 = 10
            r8 = 2132020031(0x7f140b3f, float:1.9678414E38)
            if (r14 != r15) goto L1c8
            java.lang.String r5 = r5.getString(r8)
            kotlin.jvm.internal.l.f(r5, r6)
            goto L209
        L1c8:
            int r6 = r13.intValue()
            r14 = 15
            if (r6 != r14) goto L1d5
            java.lang.String r5 = r5.getString(r8)
            goto L209
        L1d5:
            int r6 = r13.intValue()
            r8 = 37
            if (r6 != r8) goto L1e2
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.i(r5, r2)
            goto L209
        L1e2:
            int r6 = r13.intValue()
            r8 = 7
            if (r6 != r8) goto L1f1
            r6 = 2132020032(0x7f140b40, float:1.9678416E38)
            java.lang.String r5 = r5.getString(r6)
            goto L209
        L1f1:
            int r6 = r13.intValue()
            r8 = 45
            if (r6 != r8) goto L201
            r6 = 2132020039(0x7f140b47, float:1.967843E38)
            java.lang.String r5 = r5.getString(r6)
            goto L209
        L201:
            r2.getTitle()
            r2.getContentType()
            r5 = r16
        L209:
            if (r5 == 0) goto L211
            int r6 = r5.length()
            if (r6 != 0) goto L213
        L211:
            r8 = 0
            goto L229
        L213:
            android.widget.TextView r6 = r1.l()
            com.apple.android.music.utils.i r8 = com.apple.android.music.utils.C4153i.f51285a
            r8 = 0
            android.text.Spanned r5 = android.text.Html.fromHtml(r5, r8)
            r6.setText(r5)
            android.widget.TextView r5 = r1.l()
            r5.setVisibility(r8)
            goto L232
        L229:
            android.widget.TextView r5 = r1.l()
            r6 = 8
            r5.setVisibility(r6)
        L232:
            java.lang.Boolean r5 = r2.isFromLibrary()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L25c
            com.apple.android.music.common.views.CustomTextView r5 = r1.k()
            r5.setVisibility(r8)
            com.apple.android.music.common.views.CustomTextView r5 = r1.k()
            com.apple.android.music.common.views.CustomTextView r8 = r1.k()
            android.content.Context r8 = r8.getContext()
            r13 = 2132019304(0x7f140868, float:1.967694E38)
            java.lang.CharSequence r8 = r8.getText(r13)
            r5.setText(r8)
            goto L265
        L25c:
            com.apple.android.music.common.views.CustomTextView r5 = r1.k()
            r8 = 8
            r5.setVisibility(r8)
        L265:
            int r5 = r2.getContentType()
            if (r12 != r5) goto L2f4
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r2.getMeta()
            if (r5 == 0) goto L276
            java.util.List r5 = r5.getSnippets()
            goto L278
        L276:
            r5 = r16
        L278:
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L2f4
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L284
            goto L2f4
        L284:
            java.lang.Boolean r5 = r2.isFromLibrary()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L2f4
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r2.getMeta()
            if (r5 == 0) goto L299
            java.util.List r5 = r5.getSnippets()
            goto L29b
        L299:
            r5 = r16
        L29b:
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L2ea
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L2a7
            goto L2ea
        L2a7:
            r8 = 0
            java.lang.Object r6 = r5.get(r8)
            com.apple.android.music.mediaapi.models.internals.Snippet r6 = (com.apple.android.music.mediaapi.models.internals.Snippet) r6
            java.lang.String r6 = r6.getText()
            if (r6 == 0) goto L2ea
            boolean r6 = Gj.A.Q(r6)
            if (r6 == 0) goto L2bb
            goto L2ea
        L2bb:
            com.apple.android.music.common.views.CustomTextView r6 = r1.k()
            r6.setVisibility(r8)
            com.apple.android.music.common.views.CustomTextView r6 = r1.k()
            com.apple.android.music.common.views.CustomTextView r13 = r1.k()
            android.content.Context r13 = r13.getContext()
            kotlin.jvm.internal.l.f(r13, r11)
            java.lang.Object r5 = r5.get(r8)
            com.apple.android.music.mediaapi.models.internals.Snippet r5 = (com.apple.android.music.mediaapi.models.internals.Snippet) r5
            java.lang.String r5 = r5.getText()
            android.text.Spanned r5 = com.apple.android.music.search.fragments.viewpager.F.a.a(r13, r5)
            if (r5 == 0) goto L2e2
            goto L2e4
        L2e2:
            java.lang.String r5 = ""
        L2e4:
            r6.setText(r5)
            r8 = 8
            goto L307
        L2ea:
            com.apple.android.music.common.views.CustomTextView r5 = r1.k()
            r8 = 8
            r5.setVisibility(r8)
            goto L307
        L2f4:
            r8 = 8
            java.lang.Boolean r5 = r2.isFromLibrary()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L307
            com.apple.android.music.common.views.CustomTextView r5 = r1.k()
            r5.setVisibility(r8)
        L307:
            int r5 = r2.getContentType()
            if (r5 == r12) goto L31c
            int r5 = r2.getContentType()
            if (r5 != r7) goto L314
            goto L31c
        L314:
            com.apple.android.music.common.views.TintableImageView r5 = r1.n()
            r5.setVisibility(r8)
            goto L37a
        L31c:
            com.apple.android.music.download.views.DownloadProgressButton r5 = r1.c()
            r5.setVisibility(r3)
            com.apple.android.music.common.views.TintableImageView r5 = r1.n()
            r8 = 0
            r5.setVisibility(r8)
            com.apple.android.music.download.controller.a r5 = com.apple.android.music.download.controller.a.f43025a
            int r6 = r0.f4185Q
            r5.getClass()
            int r5 = com.apple.android.music.download.controller.a.h(r6)
            r2.getTitle()
            if (r5 == 0) goto L373
            com.apple.android.music.common.views.TintableImageView r6 = r1.n()
            android.content.Context r6 = r6.getContext()
            android.graphics.drawable.Drawable r5 = Bj.a.f(r6, r5)
            com.apple.android.music.common.views.TintableImageView r6 = r1.n()
            r6.setImageDrawable(r5)
            com.apple.android.music.common.views.TintableImageView r5 = r1.n()
            L7.b r6 = L7.b.f11625a
            com.apple.android.music.common.views.TintableImageView r8 = r1.n()
            android.content.Context r8 = r8.getContext()
            kotlin.jvm.internal.l.f(r8, r11)
            int r11 = r0.f4185Q
            r6.getClass()
            java.lang.String r6 = L7.b.a(r8, r11)
            r5.setContentDescription(r6)
            com.apple.android.music.common.views.TintableImageView r5 = r1.n()
            L7.b.b(r5)
            goto L37a
        L373:
            com.apple.android.music.common.views.TintableImageView r5 = r1.n()
            r5.setVisibility(r3)
        L37a:
            int r5 = r0.f4185Q
            if (r5 != r7) goto L3ac
            com.apple.android.music.common.views.TintableImageView r5 = r1.n()
            r5.setVisibility(r3)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r8 = 0
            r3.setVisibility(r8)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            float r5 = r0.f4186T
            r3.setDownloadProgress(r5)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            com.apple.android.music.download.views.DownloadProgressButton r5 = r1.c()
            android.content.Context r5 = r5.getContext()
            float r6 = r0.f4186T
            java.lang.String r5 = com.apple.android.music.common.TrackActionButton.i(r6, r5)
            r3.setContentDescription(r5)
            goto L3b5
        L3ac:
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r8 = 8
            r3.setVisibility(r8)
        L3b5:
            int r3 = r2.getContentType()
            if (r3 == r12) goto L3d5
            int r3 = r2.getContentType()
            if (r3 == r7) goto L3d5
            int r3 = r2.getContentType()
            if (r3 == r9) goto L3d5
            int r3 = r2.getContentType()
            if (r3 == r4) goto L3d5
            int r3 = r2.getContentType()
            r4 = 14
            if (r3 != r4) goto L3e4
        L3d5:
            boolean r3 = r0.K()
            if (r3 != 0) goto L3e4
            android.widget.ImageView r3 = r1.i()
            r8 = 0
            r3.setVisibility(r8)
            goto L3ed
        L3e4:
            android.widget.ImageView r3 = r1.i()
            r8 = 8
            r3.setVisibility(r8)
        L3ed:
            int r3 = r2.getContentType()
            if (r3 == r12) goto L3f9
            int r2 = r2.getContentType()
            if (r2 != r7) goto L417
        L3f9:
            boolean r2 = r0.K()
            if (r2 == 0) goto L417
            boolean r2 = r0.f4183L
            if (r2 != 0) goto L417
            com.apple.android.music.common.views.CustomCheckBox r2 = r1.d()
            r8 = 0
            r2.setVisibility(r8)
            com.apple.android.music.common.views.CustomCheckBox r2 = r1.d()
            boolean r3 = r0.N()
            r2.setChecked(r3)
            goto L420
        L417:
            com.apple.android.music.common.views.CustomCheckBox r2 = r1.d()
            r8 = 8
            r2.setVisibility(r8)
        L420:
            android.view.View r2 = r1.f4159n
            if (r2 == 0) goto L455
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            if (r3 == 0) goto L44d
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            java.lang.Integer r4 = r0.f4188V
            if (r4 == 0) goto L43b
            int r4 = r4.intValue()
            r3.setMarginStart(r4)
            r3.setMarginEnd(r4)
            goto L442
        L43b:
            r8 = 0
            r3.setMarginStart(r8)
            r3.setMarginEnd(r8)
        L442:
            r2.setLayoutParams(r3)
            boolean r0 = r0.M()
            r1.b(r10, r0)
            return
        L44d:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r0.<init>(r1)
            throw r0
        L455:
            java.lang.String r0 = "root"
            kotlin.jvm.internal.l.m(r0)
            throw r16
    }

    public abstract boolean K();

    public abstract boolean L();

    public abstract boolean M();

    public abstract boolean N();

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            Fa.c r1 = (Fa.c) r1
            r0.J(r1)
            return
    }
}
