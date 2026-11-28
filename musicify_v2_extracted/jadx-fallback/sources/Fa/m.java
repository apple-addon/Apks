package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends p054c8.h<Fa.c> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f4193H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4194L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4195M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f4196Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f4197T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4198U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4199V;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.MediaEntity f4200x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f4201y;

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
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f4200x
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r3.getArtwork()
            if (r3 == 0) goto L27
            java.lang.String r3 = r3.getBgColor()
            if (r3 == 0) goto L27
            com.apple.android.music.common.CustomImageView r4 = r1.g()
            r4.setBackgroundColor(r3)
        L27:
            boolean r3 = r0.L()
            r4 = 4
            r5 = 0
            if (r3 == 0) goto L37
            android.widget.ImageView r3 = r1.f()
            r3.setVisibility(r5)
            goto L3e
        L37:
            android.widget.ImageView r3 = r1.f()
            r3.setVisibility(r4)
        L3e:
            int r3 = r2.getContentType()
            r6 = 0
            r7 = 37
            r8 = 7
            r9 = 8
            if (r3 != r8) goto L52
            android.widget.FrameLayout r3 = r1.h()
            r3.setVisibility(r9)
            goto Lc3
        L52:
            int r3 = r2.getContentType()
            if (r3 != r7) goto L7e
            java.lang.String r3 = r2.getImageUrl()
            if (r3 == 0) goto L64
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L7e
        L64:
            com.apple.android.music.common.CustomImageView r3 = r1.g()
            r3.setVisibility(r9)
            com.apple.android.music.common.views.Monogram r3 = r1.j()
            r3.setVisibility(r5)
            com.apple.android.music.common.views.Monogram r3 = r1.j()
            java.lang.String r10 = r2.getTitle()
            r3.setUserName(r10)
            goto Lc3
        L7e:
            android.widget.FrameLayout r3 = r1.h()
            r3.setVisibility(r5)
            com.apple.android.music.common.CustomImageView r3 = r1.g()
            r3.setVisibility(r5)
            com.apple.android.music.common.views.Monogram r3 = r1.j()
            r3.setVisibility(r9)
            com.apple.android.music.model.CollectionItemView r3 = r2.toCollectionItemView(r6)
            if (r3 == 0) goto Lc3
            com.apple.android.music.common.CustomImageView r10 = r1.g()
            float r11 = r3.getImageAspectRatio()
            r10.setAspectRatio(r11)
            float r10 = r3.getImageAspectRatio()
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r11 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r11.<init>(r3)
            androidx.lifecycle.H r3 = r11.getLiveImageUrls()
            com.apple.android.music.common.MLArtworkObserver r12 = new com.apple.android.music.common.MLArtworkObserver
            com.apple.android.music.common.CustomImageView r13 = r1.g()
            j7.a r14 = p199j7.a.CONSTRAINED_WIDTH
            r12.<init>(r13, r11, r14)
            r3.observe(r0, r12)
            r11.notifyInitialImageUrl()
            goto Lc5
        Lc3:
            r10 = 1065353216(0x3f800000, float:1.0)
        Lc5:
            com.apple.android.music.common.views.CustomTextView r3 = r1.e()
            android.content.Context r3 = r3.getContext()
            java.lang.String r11 = "getContext(...)"
            kotlin.jvm.internal.l.f(r3, r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r2.getAttributes()
            if (r12 == 0) goto Le3
            com.apple.android.music.mediaapi.models.internals.AirTime r12 = r12.getAirTime()
            if (r12 == 0) goto Le3
            java.util.Date r12 = r12.getStartTime()
            goto Le4
        Le3:
            r12 = r6
        Le4:
            if (r12 == 0) goto Lf8
            com.apple.android.music.utils.J$a r13 = com.apple.android.music.utils.J.a.MONTH_DAY_YEAR
            java.lang.String r3 = com.apple.android.music.utils.J.s(r3, r12, r13, r6)
            java.util.Locale r12 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toUpperCase(r12)
            java.lang.String r12 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r3, r12)
            goto Lf9
        Lf8:
            r3 = r6
        Lf9:
            if (r3 == 0) goto L117
            int r12 = r3.length()
            if (r12 != 0) goto L102
            goto L117
        L102:
            com.apple.android.music.common.views.CustomTextView r12 = r1.e()
            com.apple.android.music.utils.i r13 = com.apple.android.music.utils.C4153i.f51285a
            android.text.Spanned r3 = android.text.Html.fromHtml(r3, r5)
            r12.setText(r3)
            com.apple.android.music.common.views.CustomTextView r3 = r1.e()
            r3.setVisibility(r5)
            goto L11e
        L117:
            com.apple.android.music.common.views.CustomTextView r3 = r1.e()
            r3.setVisibility(r9)
        L11e:
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            java.lang.String r12 = r2.getTitle()
            boolean r13 = r2.isExplicit()
            com.apple.android.music.utils.i1.s(r3, r12, r13)
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            gc.d r12 = p144gc.d.d()
            com.apple.android.music.common.views.CustomTextView r13 = r1.m()
            android.content.Context r13 = r13.getContext()
            r12.getClass()
            boolean r12 = p144gc.d.c(r13)
            r13 = 1
            r12 = r12 ^ r13
            p338q8.G0.s(r3, r2, r12)
            boolean r3 = r0.f4198U
            if (r3 == 0) goto L16b
            com.apple.android.music.common.views.CustomTextView r3 = r1.m()
            int r3 = r3.getCurrentTextColor()
            r12 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r12
            r12 = 2130706432(0x7f000000, float:1.7014118E38)
            r3 = r3 | r12
            com.apple.android.music.common.views.CustomTextView r12 = r1.m()
            r12.setTextColor(r3)
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            r3.setEnabled(r5)
            goto L172
        L16b:
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            r3.setEnabled(r13)
        L172:
            android.widget.TextView r3 = r1.l()
            android.content.Context r3 = r3.getContext()
            kotlin.jvm.internal.l.f(r3, r11)
            r2.getTitle()
            r2.getContentType()
            int r12 = r2.getContentType()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            int r14 = r12.intValue()
            r15 = 6
            r6 = 30
            r9 = 27
            r8 = 14
            r7 = 2
            if (r14 != r15) goto L19c
        L199:
            r3 = 0
            goto L3ba
        L19c:
            int r14 = r12.intValue()
            r15 = 3
            if (r14 != r15) goto L1fc
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r2.getAttributes()
            if (r12 == 0) goto L1ae
            java.util.Date r12 = r12.getReleaseDate()
            goto L1af
        L1ae:
            r12 = 0
        L1af:
            if (r12 == 0) goto L1bd
            java.util.Calendar r14 = java.util.Calendar.getInstance()
            r14.setTime(r12)
            int r12 = r14.get(r13)
            goto L1be
        L1bd:
            r12 = r5
        L1be:
            if (r12 != 0) goto L1cc
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getArtistName()
            goto L3ba
        L1cc:
            java.util.Locale r14 = java.util.Locale.getDefault()
            java.text.NumberFormat r14 = java.text.NumberFormat.getInstance(r14)
            r14.setGroupingUsed(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r2.getAttributes()
            if (r15 == 0) goto L1e2
            java.lang.String r15 = r15.getArtistName()
            goto L1e3
        L1e2:
            r15 = 0
        L1e3:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r12 = r14.format(r12)
            java.lang.String r12 = r12.toString()
            java.lang.Object[] r12 = new java.lang.Object[]{r15, r12}
            r14 = 2132019250(0x7f140832, float:1.967683E38)
            java.lang.String r3 = r3.getString(r14, r12)
            goto L3ba
        L1fc:
            int r14 = r12.intValue()
            if (r14 != r13) goto L20e
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getArtistName()
            goto L3ba
        L20e:
            int r14 = r12.intValue()
            java.lang.String r15 = "@"
            if (r14 != r4) goto L258
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L221
            java.lang.String r3 = r3.getPlaylistType()
            goto L222
        L221:
            r3 = 0
        L222:
            java.lang.String r12 = "user-shared"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r12)
            if (r3 == 0) goto L24c
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L235
            java.lang.String r3 = r3.getCuratorSocialHandle()
            goto L236
        L235:
            r3 = 0
        L236:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r2.getAttributes()
            if (r12 == 0) goto L241
            java.lang.String r12 = r12.getCuratorName()
            goto L242
        L241:
            r12 = 0
        L242:
            java.lang.String r14 = "("
            java.lang.String r4 = ")"
            java.lang.String r3 = J3.C1344j.e(r15, r3, r14, r12, r4)
            goto L3ba
        L24c:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getCuratorName()
            goto L3ba
        L258:
            int r4 = r12.intValue()
            r14 = 11
            if (r4 != r14) goto L266
            java.lang.String r3 = com.apple.android.music.search.fragments.viewpager.F.a.d(r3, r2)
            goto L3ba
        L266:
            int r4 = r12.intValue()
            r14 = 12
            if (r4 != r14) goto L274
            java.lang.String r3 = com.apple.android.music.search.fragments.viewpager.F.a.d(r3, r2)
            goto L3ba
        L274:
            int r4 = r12.intValue()
            r14 = 9
            if (r4 != r14) goto L319
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L287
            java.lang.String r3 = r3.getStreamingRadioSubType()
            goto L288
        L287:
            r3 = 0
        L288:
            java.lang.String r4 = "Episode"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L2a2
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r3 = r3.getEditorialNotes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getStandard()
            goto L3ba
        L2a2:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L2ad
            java.lang.String r3 = r3.getArtistName()
            goto L2ae
        L2ad:
            r3 = 0
        L2ae:
            if (r3 == 0) goto L2ec
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L2b7
            goto L2ec
        L2b7:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L2c2
            java.lang.String r3 = r3.getStationProviderName()
            goto L2c3
        L2c2:
            r3 = 0
        L2c3:
            if (r3 == 0) goto L2ec
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L2cc
            goto L2ec
        L2cc:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L2d7
            java.lang.String r3 = r3.getArtistName()
            goto L2d8
        L2d7:
            r3 = 0
        L2d8:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r2.getAttributes()
            if (r4 == 0) goto L2e3
            java.lang.String r4 = r4.getStationProviderName()
            goto L2e4
        L2e3:
            r4 = 0
        L2e4:
            java.lang.String r12 = "/"
            java.lang.String r3 = J3.C1334e.a(r3, r12, r4)
            goto L3ba
        L2ec:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L2f7
            java.lang.String r3 = r3.getStationProviderName()
            goto L2f8
        L2f7:
            r3 = 0
        L2f8:
            if (r3 == 0) goto L30d
            int r3 = r3.length()
            if (r3 != 0) goto L301
            goto L30d
        L301:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getStationProviderName()
            goto L3ba
        L30d:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getArtistName()
            goto L3ba
        L319:
            int r4 = r12.intValue()
            if (r4 != r7) goto L32b
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L199
            java.lang.String r3 = r3.getArtistName()
            goto L3ba
        L32b:
            int r4 = r12.intValue()
            if (r4 != r8) goto L337
            java.lang.String r3 = com.apple.android.music.search.fragments.viewpager.F.a.l(r3, r2)
            goto L3ba
        L337:
            int r4 = r12.intValue()
            r14 = 33
            if (r4 != r14) goto L345
            java.lang.String r3 = com.apple.android.music.search.fragments.viewpager.F.a.h(r3, r2)
            goto L3ba
        L345:
            int r4 = r12.intValue()
            if (r4 != r9) goto L351
            java.lang.String r3 = com.apple.android.music.search.fragments.viewpager.F.a.e(r3, r2)
            goto L3ba
        L351:
            int r4 = r12.intValue()
            if (r4 != r6) goto L35c
            java.lang.String r3 = com.apple.android.music.search.fragments.viewpager.F.a.f(r3, r2)
            goto L3ba
        L35c:
            int r3 = r12.intValue()
            r4 = 10
            if (r3 != r4) goto L366
            goto L199
        L366:
            int r3 = r12.intValue()
            r4 = 15
            if (r3 != r4) goto L370
            goto L199
        L370:
            int r3 = r12.intValue()
            r4 = 37
            if (r3 != r4) goto L39f
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L383
            java.lang.String r3 = r3.getHandle()
            goto L384
        L383:
            r3 = 0
        L384:
            if (r3 == 0) goto L199
            int r3 = r3.length()
            if (r3 != 0) goto L38e
            goto L199
        L38e:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L399
            java.lang.String r3 = r3.getHandle()
            goto L39a
        L399:
            r3 = 0
        L39a:
            java.lang.String r3 = A.b.e(r15, r3)
            goto L3ba
        L39f:
            int r3 = r12.intValue()
            r4 = 7
            if (r3 != r4) goto L3a8
            goto L199
        L3a8:
            int r3 = r12.intValue()
            r4 = 45
            if (r3 != r4) goto L3b2
            goto L199
        L3b2:
            r2.getContentType()
            r2.getTitle()
            goto L199
        L3ba:
            if (r3 == 0) goto L3d8
            boolean r4 = Gj.A.Q(r3)
            if (r4 == 0) goto L3c3
            goto L3d8
        L3c3:
            android.widget.TextView r4 = r1.l()
            r4.setVisibility(r5)
            android.widget.TextView r4 = r1.l()
            com.apple.android.music.utils.i r12 = com.apple.android.music.utils.C4153i.f51285a
            android.text.Spanned r3 = android.text.Html.fromHtml(r3, r5)
            r4.setText(r3)
            goto L3e1
        L3d8:
            android.widget.TextView r3 = r1.l()
            r4 = 8
            r3.setVisibility(r4)
        L3e1:
            int r3 = r2.getContentType()
            if (r13 != r3) goto L460
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r2.getMeta()
            if (r3 == 0) goto L3f2
            java.util.List r3 = r3.getSnippets()
            goto L3f3
        L3f2:
            r3 = 0
        L3f3:
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L460
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3fe
            goto L460
        L3fe:
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r2.getMeta()
            if (r3 == 0) goto L409
            java.util.List r3 = r3.getSnippets()
            goto L40a
        L409:
            r3 = 0
        L40a:
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L456
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L416
            goto L456
        L416:
            java.lang.Object r4 = r3.get(r5)
            com.apple.android.music.mediaapi.models.internals.Snippet r4 = (com.apple.android.music.mediaapi.models.internals.Snippet) r4
            java.lang.String r4 = r4.getText()
            if (r4 == 0) goto L456
            boolean r4 = Gj.A.Q(r4)
            if (r4 == 0) goto L429
            goto L456
        L429:
            com.apple.android.music.common.views.CustomTextView r4 = r1.k()
            r4.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r4 = r1.k()
            com.apple.android.music.common.views.CustomTextView r12 = r1.k()
            android.content.Context r12 = r12.getContext()
            kotlin.jvm.internal.l.f(r12, r11)
            java.lang.Object r3 = r3.get(r5)
            com.apple.android.music.mediaapi.models.internals.Snippet r3 = (com.apple.android.music.mediaapi.models.internals.Snippet) r3
            java.lang.String r3 = r3.getText()
            android.text.Spanned r3 = com.apple.android.music.search.fragments.viewpager.F.a.a(r12, r3)
            if (r3 == 0) goto L450
            goto L452
        L450:
            java.lang.String r3 = ""
        L452:
            r4.setText(r3)
            goto L469
        L456:
            com.apple.android.music.common.views.CustomTextView r3 = r1.k()
            r4 = 8
            r3.setVisibility(r4)
            goto L469
        L460:
            r4 = 8
            com.apple.android.music.common.views.CustomTextView r3 = r1.k()
            r3.setVisibility(r4)
        L469:
            int r3 = r2.getContentType()
            if (r3 == r13) goto L475
            int r3 = r2.getContentType()
            if (r3 != r7) goto L4d6
        L475:
            boolean r3 = r0.K()
            if (r3 != 0) goto L4d6
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r4 = 4
            r3.setVisibility(r4)
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r3.setVisibility(r5)
            com.apple.android.music.download.controller.a r3 = com.apple.android.music.download.controller.a.f43025a
            int r4 = r0.f4193H
            r3.getClass()
            int r3 = com.apple.android.music.download.controller.a.h(r4)
            if (r3 == 0) goto L4cd
            com.apple.android.music.common.views.TintableImageView r4 = r1.n()
            com.apple.android.music.AppleMusicApplication r12 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r12 = com.apple.android.music.AppleMusicApplication.a.a()
            android.graphics.drawable.Drawable r3 = r12.getDrawable(r3)
            r4.setImageDrawable(r3)
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            L7.b r4 = L7.b.f11625a
            com.apple.android.music.common.views.TintableImageView r12 = r1.n()
            android.content.Context r12 = r12.getContext()
            kotlin.jvm.internal.l.f(r12, r11)
            int r11 = r0.f4193H
            r4.getClass()
            java.lang.String r4 = L7.b.a(r12, r11)
            r3.setContentDescription(r4)
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            L7.b.b(r3)
            goto L4df
        L4cd:
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r4 = 4
            r3.setVisibility(r4)
            goto L4df
        L4d6:
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r4 = 8
            r3.setVisibility(r4)
        L4df:
            int r3 = r2.getContentType()
            if (r3 == r13) goto L4eb
            int r3 = r2.getContentType()
            if (r3 != r7) goto L508
        L4eb:
            boolean r3 = r0.K()
            if (r3 == 0) goto L508
            boolean r3 = r0.f4198U
            if (r3 != 0) goto L508
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            r3.setVisibility(r5)
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            boolean r4 = r0.N()
            r3.setChecked(r4)
            goto L511
        L508:
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.d()
            r4 = 8
            r3.setVisibility(r4)
        L511:
            boolean r3 = r0.K()
            if (r3 != 0) goto L549
            int r3 = r0.f4193H
            if (r3 != r7) goto L549
            com.apple.android.music.common.views.TintableImageView r3 = r1.n()
            r4 = 4
            r3.setVisibility(r4)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r3.setVisibility(r5)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            float r4 = r0.f4196Q
            r3.setDownloadProgress(r4)
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            com.apple.android.music.download.views.DownloadProgressButton r4 = r1.c()
            android.content.Context r4 = r4.getContext()
            float r11 = r0.f4196Q
            java.lang.String r4 = com.apple.android.music.common.TrackActionButton.i(r11, r4)
            r3.setContentDescription(r4)
            goto L552
        L549:
            com.apple.android.music.download.views.DownloadProgressButton r3 = r1.c()
            r4 = 8
            r3.setVisibility(r4)
        L552:
            int r3 = r2.getContentType()
            if (r3 == r13) goto L570
            int r3 = r2.getContentType()
            if (r3 == r7) goto L570
            int r3 = r2.getContentType()
            if (r3 == r6) goto L570
            int r3 = r2.getContentType()
            if (r3 == r9) goto L570
            int r2 = r2.getContentType()
            if (r2 != r8) goto L57e
        L570:
            boolean r2 = r0.K()
            if (r2 != 0) goto L57e
            android.widget.ImageView r2 = r1.i()
            r2.setVisibility(r5)
            goto L587
        L57e:
            android.widget.ImageView r2 = r1.i()
            r4 = 8
            r2.setVisibility(r4)
        L587:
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
}
