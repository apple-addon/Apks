package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends p054c8.h<Fa.c> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f4162H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4163L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4164M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f4165Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f4166T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.lang.String f4167U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4168V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public java.lang.String f4169W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f4170X;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.MediaEntity f4171x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f4172y;

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.c r1 = (Fa.c) r1
            r0.J(r1)
            return
    }

    public final void J(Fa.c r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "holder"
            kotlin.jvm.internal.l.g(r1, r2)
            super.C(r17)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f4171x
            r2.getTitle()
            r2.getId()
            r2.getPersistentId()
            boolean r3 = r0.L()
            r4 = 4
            r5 = 0
            if (r3 == 0) goto L27
            android.widget.ImageView r3 = r1.f()
            r3.setVisibility(r5)
            goto L2e
        L27:
            android.widget.ImageView r3 = r1.f()
            r3.setVisibility(r4)
        L2e:
            int r3 = r2.getContentType()
            r6 = 37
            r7 = 7
            r8 = 0
            r9 = 8
            if (r3 != r7) goto L42
            android.widget.FrameLayout r3 = r1.h()
            r3.setVisibility(r9)
            goto Lb3
        L42:
            int r3 = r2.getContentType()
            if (r3 != r6) goto L6e
            java.lang.String r3 = r2.getImageUrl()
            if (r3 == 0) goto L54
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L6e
        L54:
            com.apple.android.music.common.CustomImageView r3 = r1.g()
            r3.setVisibility(r9)
            com.apple.android.music.common.views.Monogram r3 = r1.j()
            r3.setVisibility(r5)
            com.apple.android.music.common.views.Monogram r3 = r1.j()
            java.lang.String r10 = r2.getTitle()
            r3.setUserName(r10)
            goto Lb3
        L6e:
            android.widget.FrameLayout r3 = r1.h()
            r3.setVisibility(r5)
            com.apple.android.music.common.CustomImageView r3 = r1.g()
            r3.setVisibility(r5)
            com.apple.android.music.common.views.Monogram r3 = r1.j()
            r3.setVisibility(r9)
            com.apple.android.music.model.CollectionItemView r3 = r2.toCollectionItemView(r8)
            if (r3 == 0) goto Lb3
            com.apple.android.music.common.CustomImageView r10 = r1.g()
            float r11 = r3.getImageAspectRatio()
            r10.setAspectRatio(r11)
            float r10 = r3.getImageAspectRatio()
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r11 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r11.<init>(r3)
            androidx.lifecycle.H r3 = r11.getLiveImageUrls()
            com.apple.android.music.common.MLArtworkObserver r12 = new com.apple.android.music.common.MLArtworkObserver
            com.apple.android.music.common.CustomImageView r13 = r1.g()
            j7.a r14 = p199j7.a.BOUNDED_BOX
            r12.<init>(r13, r11, r14)
            r3.observe(r0, r12)
            r11.notifyInitialImageUrl()
            goto Lb5
        Lb3:
            r10 = 1065353216(0x3f800000, float:1.0)
        Lb5:
            com.apple.android.music.common.views.CustomTextView r3 = r1.e()
            java.lang.String r11 = r0.f4169W
            if (r11 == 0) goto Lc2
            android.text.Spanned r11 = android.text.Html.fromHtml(r11, r5)
            goto Lc3
        Lc2:
            r11 = r8
        Lc3:
            r3.setText(r11)
            com.apple.android.music.common.views.CustomTextView r3 = r1.e()
            java.lang.String r11 = r0.f4169W
            if (r11 == 0) goto Ld7
            boolean r11 = Gj.A.Q(r11)
            if (r11 == 0) goto Ld5
            goto Ld7
        Ld5:
            r11 = r5
            goto Ld8
        Ld7:
            r11 = r9
        Ld8:
            r3.setVisibility(r11)
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            java.lang.String r11 = r2.getTitle()
            boolean r12 = r2.isExplicit()
            com.apple.android.music.utils.i1.s(r3, r11, r12)
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            lb.a r11 = Oc.c.h()
            mb.a r11 = r11.f()
            com.apple.android.music.common.views.CustomTextView r12 = r1.m()
            android.content.Context r12 = r12.getContext()
            mb.b r11 = (p262mb.b) r11
            boolean r11 = r11.h(r12)
            r12 = 1
            r11 = r11 ^ r12
            p338q8.G0.s(r3, r2, r11)
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            boolean r11 = r0.f4164M
            p338q8.G0.u(r3, r11)
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            boolean r11 = r0.f4164M
            r11 = r11 ^ r12
            r3.setEnabled(r11)
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            java.lang.CharSequence r3 = r3.getText()
            if (r3 == 0) goto L135
            int r3 = r3.length()
            if (r3 != 0) goto L12d
            goto L135
        L12d:
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            r3.setVisibility(r5)
            goto L13c
        L135:
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            r3.setVisibility(r4)
        L13c:
            android.widget.TextView r3 = r1.l()
            android.content.Context r3 = r3.getContext()
            java.lang.String r11 = "getContext(...)"
            kotlin.jvm.internal.l.f(r3, r11)
            r2.getTitle()
            r2.getContentType()
            int r13 = r2.getContentType()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            int r14 = r13.intValue()
            r15 = 6
            java.lang.String r8 = "getString(...)"
            r9 = 30
            r5 = 27
            r7 = 14
            r6 = 2
            if (r14 != r15) goto L174
            r13 = 2132020030(0x7f140b3e, float:1.9678412E38)
            java.lang.String r3 = r3.getString(r13)
            kotlin.jvm.internal.l.f(r3, r8)
        L171:
            r8 = r3
            goto L253
        L174:
            int r14 = r13.intValue()
            r15 = 3
            if (r14 != r15) goto L181
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.c(r3, r2)
            goto L253
        L181:
            int r14 = r13.intValue()
            if (r14 != r12) goto L18d
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.j(r3, r2)
            goto L253
        L18d:
            int r14 = r13.intValue()
            if (r14 != r4) goto L199
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.g(r3, r2)
            goto L253
        L199:
            int r14 = r13.intValue()
            r15 = 11
            if (r14 != r15) goto L1a7
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.d(r3, r2)
            goto L253
        L1a7:
            int r14 = r13.intValue()
            r15 = 12
            if (r14 != r15) goto L1b5
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.d(r3, r2)
            goto L253
        L1b5:
            int r14 = r13.intValue()
            r15 = 9
            if (r14 != r15) goto L1c3
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.k(r3, r2)
            goto L253
        L1c3:
            int r14 = r13.intValue()
            if (r14 != r6) goto L1cf
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.m(r3, r2)
            goto L253
        L1cf:
            int r14 = r13.intValue()
            if (r14 != r7) goto L1db
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.l(r3, r2)
            goto L253
        L1db:
            int r14 = r13.intValue()
            r15 = 33
            if (r14 != r15) goto L1e9
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.h(r3, r2)
            goto L253
        L1e9:
            int r14 = r13.intValue()
            if (r14 != r5) goto L1f4
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.e(r3, r2)
            goto L253
        L1f4:
            int r14 = r13.intValue()
            if (r14 != r9) goto L1ff
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.f(r3, r2)
            goto L253
        L1ff:
            int r14 = r13.intValue()
            r15 = 10
            r7 = 2132020031(0x7f140b3f, float:1.9678414E38)
            if (r14 != r15) goto L213
            java.lang.String r3 = r3.getString(r7)
            kotlin.jvm.internal.l.f(r3, r8)
            goto L171
        L213:
            int r8 = r13.intValue()
            r14 = 15
            if (r8 != r14) goto L220
            java.lang.String r8 = r3.getString(r7)
            goto L253
        L220:
            int r7 = r13.intValue()
            r8 = 37
            if (r7 != r8) goto L22d
            java.lang.String r8 = com.apple.android.music.search.fragments.viewpager.F.a.i(r3, r2)
            goto L253
        L22d:
            int r7 = r13.intValue()
            r8 = 7
            if (r7 != r8) goto L23c
            r7 = 2132020032(0x7f140b40, float:1.9678416E38)
            java.lang.String r8 = r3.getString(r7)
            goto L253
        L23c:
            int r7 = r13.intValue()
            r8 = 45
            if (r7 != r8) goto L24c
            r7 = 2132020039(0x7f140b47, float:1.967843E38)
            java.lang.String r8 = r3.getString(r7)
            goto L253
        L24c:
            r2.getTitle()
            r2.getContentType()
            r8 = 0
        L253:
            if (r8 == 0) goto L272
            int r3 = r8.length()
            if (r3 != 0) goto L25c
            goto L272
        L25c:
            android.widget.TextView r3 = r1.l()
            com.apple.android.music.utils.i r7 = com.apple.android.music.utils.C4153i.f51285a
            r7 = 0
            android.text.Spanned r8 = android.text.Html.fromHtml(r8, r7)
            r3.setText(r8)
            android.widget.TextView r3 = r1.l()
            r3.setVisibility(r7)
            goto L27b
        L272:
            android.widget.TextView r3 = r1.l()
            r7 = 8
            r3.setVisibility(r7)
        L27b:
            int r3 = r2.getContentType()
            if (r3 == r12) goto L287
            int r3 = r2.getContentType()
            if (r3 != r6) goto L2e9
        L287:
            boolean r3 = r0.K()
            if (r3 != 0) goto L2e9
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r3.setVisibility(r4)
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r7 = 0
            r3.setVisibility(r7)
            com.apple.android.music.download.controller.a r3 = com.apple.android.music.download.controller.a.f43025a
            int r7 = r0.f4162H
            r3.getClass()
            int r3 = com.apple.android.music.download.controller.a.h(r7)
            if (r3 == 0) goto L2e1
            com.apple.android.music.common.views.TintableImageView r7 = r1.n()
            android.content.Context r7 = r7.getContext()
            android.graphics.drawable.Drawable r3 = r7.getDrawable(r3)
            com.apple.android.music.common.views.TintableImageView r7 = r1.n()
            r7.setImageDrawable(r3)
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            L7.b r7 = L7.b.f11625a
            com.apple.android.music.common.views.TintableImageView r8 = r1.n()
            android.content.Context r8 = r8.getContext()
            kotlin.jvm.internal.l.f(r8, r11)
            int r11 = r0.f4162H
            r7.getClass()
            java.lang.String r7 = L7.b.a(r8, r11)
            r3.setContentDescription(r7)
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            L7.b.b(r3)
            goto L2f2
        L2e1:
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r3.setVisibility(r4)
            goto L2f2
        L2e9:
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r7 = 8
            r3.setVisibility(r7)
        L2f2:
            int r3 = r2.getContentType()
            if (r3 == r12) goto L2fe
            int r3 = r2.getContentType()
            if (r3 != r6) goto L31c
        L2fe:
            boolean r3 = r0.K()
            if (r3 == 0) goto L31c
            boolean r3 = r0.f4164M
            if (r3 != 0) goto L31c
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            r7 = 0
            r3.setVisibility(r7)
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            boolean r7 = r0.N()
            r3.setChecked(r7)
            goto L325
        L31c:
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            r7 = 8
            r3.setVisibility(r7)
        L325:
            boolean r3 = r0.K()
            if (r3 != 0) goto L366
            int r3 = r0.f4162H
            if (r3 != r6) goto L366
            float r3 = r0.f4166T
            double r7 = (double) r3
            r13 = 0
            int r3 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r3 <= 0) goto L366
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r3.setVisibility(r4)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r7 = 0
            r3.setVisibility(r7)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            float r4 = r0.f4166T
            r3.setDownloadProgress(r4)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            com.apple.android.music.download.views.DownloadProgressButton r4 = r1.c()
            android.content.Context r4 = r4.getContext()
            float r7 = r0.f4166T
            java.lang.String r4 = com.apple.android.music.common.TrackActionButton.i(r7, r4)
            r3.setContentDescription(r4)
            goto L36f
        L366:
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r7 = 8
            r3.setVisibility(r7)
        L36f:
            int r3 = r2.getContentType()
            if (r3 == r12) goto L38f
            int r3 = r2.getContentType()
            if (r3 == r6) goto L38f
            int r3 = r2.getContentType()
            if (r3 == r9) goto L38f
            int r3 = r2.getContentType()
            if (r3 == r5) goto L38f
            int r2 = r2.getContentType()
            r3 = 14
            if (r2 != r3) goto L39e
        L38f:
            boolean r2 = r0.K()
            if (r2 != 0) goto L39e
            android.widget.ImageView r2 = r1.i()
            r7 = 0
            r2.setVisibility(r7)
            goto L3a7
        L39e:
            android.widget.ImageView r2 = r1.i()
            r7 = 8
            r2.setVisibility(r7)
        L3a7:
            boolean r0 = r0.M()
            r1.b(r10, r0)
            return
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

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560215(0x7f0d0717, float:1.8745796E38)
            return r0
    }
}
