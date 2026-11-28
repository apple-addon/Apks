package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class W2 implements p338q8.InterfaceC6171w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R6.b f71416a = null;

    static {
            R6.b r0 = new R6.b
            r1 = 6
            r0.<init>(r1)
            p338q8.W2.f71416a = r0
            return
    }

    public W2() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int A(int r2) {
            r0 = 1
            if (r2 == 0) goto L20
            r1 = 2
            if (r2 == r0) goto L1f
            if (r2 == r1) goto L1c
            r0 = 3
            if (r2 == r0) goto L19
            r0 = 4
            if (r2 == r0) goto L16
            r0 = 5
            if (r2 == r0) goto L13
            r2 = 0
            return r2
        L13:
            r2 = 33
            return r2
        L16:
            r2 = 30
            return r2
        L19:
            r2 = 27
            return r2
        L1c:
            r2 = 26
            return r2
        L1f:
            return r1
        L20:
            return r0
    }

    public static java.lang.String B(com.apple.android.music.model.CollectionItemView r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.RadioStation
            if (r0 == 0) goto Lb
            com.apple.android.music.model.RadioStation r1 = (com.apple.android.music.model.RadioStation) r1
            java.lang.String r1 = r1.getStationProviderName()
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public static void N(android.widget.TextView r2, java.lang.String r3) {
            r0 = 4
            if (r3 == 0) goto L18
            r1 = 0
            r2.setVisibility(r1)
            android.text.Spanned r1 = android.text.Html.fromHtml(r3)
            r2.setText(r1)
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L17
            r2.setVisibility(r0)
        L17:
            return
        L18:
            r3 = 0
            r2.setText(r3)
            r2.setVisibility(r0)
            return
    }

    public static int O(com.apple.android.music.mediaapi.models.MediaEntity r8, boolean r9) {
            if (r8 != 0) goto Lc
            if (r9 == 0) goto L8
            r8 = 2131232080(0x7f080550, float:1.808026E38)
            return r8
        L8:
            r8 = 2131232081(0x7f080551, float:1.8080261E38)
            return r8
        Lc:
            int r0 = r8.getContentType()
            r1 = 4
            if (r0 == r1) goto L43
            q8.M2 r1 = new q8.M2
            r1.<init>(r9)
            q8.N2 r2 = new q8.N2
            r2.<init>(r9)
            Ua.S r3 = new Ua.S
            r8 = 7
            r3.<init>(r8)
            q8.O2 r4 = new q8.O2
            r4.<init>(r9)
            q8.P2 r5 = new q8.P2
            r5.<init>(r9)
            Ua.S r6 = new Ua.S
            r8 = 7
            r6.<init>(r8)
            q8.Q2 r7 = new q8.Q2
            r7.<init>(r9)
            java.lang.Object r8 = com.apple.android.music.model.ContentTypeAware.executeByContentType(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            return r8
        L43:
            q8.R2 r0 = new q8.R2
            r0.<init>(r9)
            q8.S2 r1 = new q8.S2
            r1.<init>(r9)
            q8.T2 r2 = new q8.T2
            r2.<init>(r9)
            q8.U2 r3 = new q8.U2
            r3.<init>(r9)
            java.lang.Object r8 = com.apple.android.music.model.ContentTypeAware.executeByPlaylistType(r8, r0, r1, r2, r3)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            return r8
    }

    public void C(android.widget.ImageView r7, com.apple.android.music.model.CollectionItemView r8, boolean r9) {
            r6 = this;
            if (r8 != 0) goto L3
            return
        L3:
            int r6 = r8.getContentType()
            r0 = 1
            r1 = 0
            if (r6 == r0) goto L2b
            r2 = 2
            if (r6 == r2) goto L2b
            r2 = 30
            if (r6 == r2) goto L2b
            r2 = 27
            if (r6 == r2) goto L2b
            r2 = 4
            if (r6 == r2) goto L2b
            r2 = 3
            if (r6 == r2) goto L2b
            r2 = 5
            if (r6 == r2) goto L2b
            r2 = 36
            if (r6 != r2) goto L24
            goto L2b
        L24:
            r8.getTitle()
            r7.setImageDrawable(r1)
            return
        L2b:
            boolean r6 = r8 instanceof com.apple.android.music.model.BaseContentItem
            if (r6 == 0) goto L33
            r6 = r8
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            goto L34
        L33:
            r6 = r1
        L34:
            t8.e r2 = p398t8.e.a()
            java.lang.String r3 = r6.getId()
            boolean r2 = r2.b(r3)
            t8.e r3 = p398t8.e.a()
            java.lang.String r4 = r6.getId()
            java.lang.String r5 = "id"
            kotlin.jvm.internal.l.g(r4, r5)
            java.util.HashMap<java.lang.String, t8.d> r3 = r3.f76166a
            java.lang.Object r3 = r3.get(r4)
            t8.d r3 = (p398t8.d) r3
            r4 = 0
            if (r3 == 0) goto L5e
            t8.d r5 = p398t8.d.REQUEST_RECEIVED
            if (r3 != r5) goto L5e
            r3 = r0
            goto L5f
        L5e:
            r3 = r4
        L5f:
            r8.getTitle()
            boolean r5 = r8.isDownloaded()
            if (r5 == 0) goto L78
            android.content.Context r0 = r7.getContext()
            r5 = 2132017719(0x7f140237, float:1.9673724E38)
            java.lang.String r0 = r0.getString(r5)
            r7.setContentDescription(r0)
            r0 = r4
            goto L9b
        L78:
            boolean r4 = r8.isInLibrary()
            if (r4 == 0) goto L8d
            android.content.Context r4 = r7.getContext()
            r5 = 2132017718(0x7f140236, float:1.9673722E38)
            java.lang.String r4 = r4.getString(r5)
            r7.setContentDescription(r4)
            goto L9b
        L8d:
            android.content.Context r4 = r7.getContext()
            r5 = 2132017700(0x7f140224, float:1.9673686E38)
            java.lang.String r4 = r4.getString(r5)
            r7.setContentDescription(r4)
        L9b:
            if (r9 != 0) goto La7
            if (r0 == 0) goto La7
            q8.V2 r0 = new q8.V2
            r0.<init>()
            r7.setAccessibilityDelegate(r0)
        La7:
            boolean r0 = r8.isDownloaded()
            if (r0 == 0) goto Lb7
            r8.getTitle()
            r6 = 2131231936(0x7f0804c0, float:1.8079967E38)
            r7.setImageResource(r6)
            return
        Lb7:
            boolean r6 = r6.isDownloading()
            if (r6 != 0) goto Lc1
            if (r2 != 0) goto Lc1
            if (r3 == 0) goto Ld1
        Lc1:
            boolean r6 = com.apple.android.music.download.controller.a.m()
            if (r6 == 0) goto Ld1
            r8.getTitle()
            r6 = 2131231939(0x7f0804c3, float:1.8079973E38)
            r7.setImageResource(r6)
            return
        Ld1:
            if (r9 == 0) goto Lda
            r8.getTitle()
            r7.setImageDrawable(r1)
            return
        Lda:
            boolean r6 = r8.isInLibrary()
            if (r6 == 0) goto Le7
            r6 = 2131232233(0x7f0805e9, float:1.808057E38)
            r7.setImageResource(r6)
            return
        Le7:
            r6 = 2131232232(0x7f0805e8, float:1.8080567E38)
            r7.setImageResource(r6)
            return
    }

    public final void D(android.widget.CheckBox r1, boolean r2) {
            r0 = this;
            boolean r0 = r1.isEnabled()
            if (r0 == 0) goto Lc
            r1.setChecked(r2)
            r1.jumpDrawablesToCurrentState()
        Lc:
            return
    }

    public final void E(com.apple.android.music.common.views.CustomTextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            if (r2 == 0) goto L1d
            java.lang.String r0 = r2.getDescription()
            if (r0 == 0) goto L1d
            java.lang.String r0 = r2.getDescription()
            if (r0 == 0) goto L17
            java.lang.String r0 = r2.getDescription()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            goto L19
        L17:
            java.lang.String r0 = ""
        L19:
            r1.setText(r0)
            return
        L1d:
            r0 = 8
            r1.setVisibility(r0)
            return
    }

    public final void F(android.view.View r1, int r2, boolean r3) {
            r0 = this;
            r0 = 4
            if (r2 == r0) goto Lb
            if (r3 == 0) goto La
            r0 = 8
            r1.setVisibility(r0)
        La:
            return
        Lb:
            if (r3 == 0) goto L12
            r0 = 0
            r1.setVisibility(r0)
            return
        L12:
            r1.setVisibility(r0)
            return
    }

    public final void G(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L14
            android.content.Context r0 = r1.getContext()
            java.lang.String r2 = r2.getTitle()
            ai.t r3 = p223ka.d.f62653a
            android.text.SpannableString r0 = ka.d.a.j(r0, r2)
            r1.setText(r0)
            return
        L14:
            java.lang.String r0 = r2.getTitle()
            r1.setText(r0)
            return
    }

    public final void H(com.apple.android.music.common.views.CustomTextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = p338q8.I8.f70159b
            if (r2 == 0) goto L17
            java.lang.String r0 = r2.getSubTitle()
            if (r0 == 0) goto L17
            java.lang.String r0 = r2.getSubTitle()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L19
        L17:
            r0 = 8
        L19:
            r1.setVisibility(r0)
            return
    }

    public final void I(android.view.View r3, int r4, boolean r5) {
            r2 = this;
            r2 = 2
            r0 = 4
            r1 = 0
            if (r4 == r2) goto L27
            r2 = 3
            if (r4 == r2) goto L10
            if (r5 == 0) goto Lf
            r2 = 8
            r3.setVisibility(r2)
        Lf:
            return
        L10:
            if (r5 == 0) goto L23
            boolean r2 = r3 instanceof android.widget.TextView
            if (r2 == 0) goto L1f
            r2 = r3
            android.widget.TextView r2 = (android.widget.TextView) r2
            r4 = 2132019176(0x7f1407e8, float:1.967668E38)
            r2.setText(r4)
        L1f:
            r3.setVisibility(r1)
            return
        L23:
            r3.setVisibility(r0)
            return
        L27:
            if (r5 == 0) goto L3a
            boolean r2 = r3 instanceof android.widget.TextView
            if (r2 == 0) goto L36
            r2 = r3
            android.widget.TextView r2 = (android.widget.TextView) r2
            r4 = 2132019177(0x7f1407e9, float:1.9676682E38)
            r2.setText(r4)
        L36:
            r3.setVisibility(r1)
            return
        L3a:
            r3.setVisibility(r0)
            return
    }

    public final void J(android.widget.TextView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            r2.getContext()
            java.lang.String r1 = B(r3)
            if (r1 == 0) goto L11
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L11
            r1 = 0
            goto L13
        L11:
            r1 = 8
        L13:
            r2.setVisibility(r1)
            android.content.Context r1 = r2.getContext()
            r2.getContext()
            java.lang.String r3 = B(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r0 = 2132019921(0x7f140ad1, float:1.967819E38)
            java.lang.String r1 = r1.getString(r0, r3)
            r2.setText(r1)
            return
    }

    public void K(android.widget.ImageView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3, boolean r4) {
            r0 = this;
            if (r3 == 0) goto L17
            r0 = 2131231522(0x7f080322, float:1.8079127E38)
            r1.setImageResource(r0)
            android.content.Context r0 = r1.getContext()
            r2 = 2132017721(0x7f140239, float:1.9673728E38)
            java.lang.String r0 = r0.getString(r2)
            r1.setContentDescription(r0)
            return
        L17:
            r0.C(r1, r2, r4)
            return
    }

    public final void L(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            java.lang.String r0 = r2.getSecondarySubTitle()
            if (r0 == 0) goto L11
            java.lang.String r0 = r2.getSecondarySubTitle()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            r1.setText(r0)
        L11:
            return
    }

    public final void M(com.apple.android.music.common.views.CustomTextView r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            java.lang.String r2 = r4.getTitle()
            java.lang.String r0 = r4.getSubTitle()
            boolean r1 = p338q8.G0.l(r4)
            if (r1 == 0) goto Lf
            r2 = r0
        Lf:
            if (r2 != 0) goto L17
            r2 = 8
            r3.setVisibility(r2)
            return
        L17:
            r0 = 0
            r3.setVisibility(r0)
            boolean r4 = p338q8.G0.l(r4)
            if (r4 == 0) goto L23
            r4 = 2
            goto L24
        L23:
            r4 = 1
        L24:
            r3.setMaxLines(r4)
            android.text.Spanned r2 = android.text.Html.fromHtml(r2)
            r3.setText(r2)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void a(int r3, android.view.View r4, com.apple.android.music.model.CollectionItemView r5) {
            r2 = this;
            int r2 = r4.getId()
            r3 = 2131364605(0x7f0a0afd, float:1.8349052E38)
            r0 = 8
            if (r2 != r3) goto Lf
            r4.setVisibility(r0)
            return
        Lf:
            int r2 = r4.getId()
            r3 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r1 = 0
            if (r2 != r3) goto L26
            if (r5 == 0) goto L26
            boolean r2 = r5.isDividerVisible()
            if (r2 == 0) goto L22
            r0 = r1
        L22:
            r4.setVisibility(r0)
            return
        L26:
            int r2 = r4.getId()
            r3 = 2131362583(0x7f0a0317, float:1.834495E38)
            if (r2 != r3) goto L4c
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            int r2 = com.apple.android.music.common.PageHeaderActionButton.f40611y
            if (r5 != 0) goto L36
            goto L49
        L36:
            boolean r2 = r5.isDownloaded()
            if (r2 == 0) goto L49
            boolean r2 = r5.isLoading()
            if (r2 != 0) goto L49
            boolean r2 = r5.isInLibrary()
            if (r2 == 0) goto L49
            r0 = r1
        L49:
            r4.setVisibility(r0)
        L4c:
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public int b(com.apple.android.music.model.ContentTypeAware r5) {
            r4 = this;
            if (r5 != 0) goto L6
            r4 = 2131232650(0x7f08078a, float:1.8081415E38)
            return r4
        L6:
            int r0 = r5.getContentType()
            r1 = 4
            if (r0 == r1) goto L12
            int r4 = r4.t(r0)
            return r4
        L12:
            Ua.N r4 = new Ua.N
            r0 = 5
            r4.<init>(r0)
            Sa.d r0 = new Sa.d
            r1 = 6
            r0.<init>(r1)
            Sa.e r1 = new Sa.e
            r2 = 5
            r1.<init>(r2)
            Sa.f r2 = new Sa.f
            r3 = 4
            r2.<init>(r3)
            java.lang.Object r4 = com.apple.android.music.model.ContentTypeAware.executeByPlaylistType(r5, r4, r0, r1, r2)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            return r4
    }

    @Override // p338q8.InterfaceC6171w0
    public void c(com.apple.android.music.common.views.CustomTextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            java.lang.String r0 = r2.getTitle()
            if (r0 == 0) goto L12
            java.lang.String r0 = r2.getTitle()
            r1.setText(r0)
            r0 = 0
            r1.setVisibility(r0)
            return
        L12:
            r0 = 8
            r1.setVisibility(r0)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void d(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            r0 = this;
            java.lang.String r0 = r0.q(r1, r2, r3)
            N(r1, r0)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void e(p338q8.InterfaceC6171w0 r1, android.widget.TextView r2, com.apple.android.music.model.CollectionItemView r3) {
            r0 = this;
            r0 = 1
            r2.setMaxLines(r0)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public com.apple.android.music.common.R0 f(android.content.Context r1, Z6.f r2) {
            r0 = this;
            com.apple.android.music.common.r r0 = new com.apple.android.music.common.r
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p338q8.InterfaceC6171w0
    public int g() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131427366(0x7f0b0026, float:1.8476346E38)
            int r1 = r1.getInteger(r0)
            return r1
    }

    @Override // p338q8.InterfaceC6171w0
    public void h(android.view.View r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            if (r2 == 0) goto L17
            boolean r0 = r2.isAvailable()
            if (r0 == 0) goto L17
            boolean r0 = r2.isExplicit()
            if (r0 == 0) goto L15
            boolean r0 = p202ja.L0.d()
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 4
        L18:
            r1.setVisibility(r0)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void i(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            r0 = this;
            r0 = 8
            r1.setVisibility(r0)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void j(com.apple.android.music.common.views.CustomTextView r1, int r2) {
            r0 = this;
            r0 = 8
            r1.setVisibility(r0)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public p199j7.a k(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            int r0 = r1.getContentType()
            j7.a r0 = com.apple.android.music.common.G.b(r0)
            return r0
    }

    @Override // p338q8.InterfaceC6171w0
    public void l(com.apple.android.music.common.views.CustomTextView r5, com.apple.android.music.model.CollectionItemView r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.model.PageModule
            java.lang.String r1 = ""
            if (r0 == 0) goto L6f
            r0 = r6
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            int r2 = r0.getGroupedItemCountForIds()
            r3 = 1
            if (r2 <= r3) goto L6b
            java.lang.String r2 = r6.getRoomUrl()
            r3 = 2132019459(0x7f140903, float:1.9677253E38)
            if (r2 == 0) goto L2b
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L2b
            android.content.Context r4 = r5.getContext()
            java.lang.String r4 = r4.getString(r3)
            r5.setText(r4)
            return
        L2b:
            boolean r2 = r6 instanceof p338q8.D8
            if (r2 == 0) goto L4b
            q8.D8 r6 = (p338q8.D8) r6
            com.apple.android.music.model.PageModule r4 = r6.f22217a
            java.util.List r4 = r4.getContentIds()
            int r4 = r4.size()
            int r6 = p338q8.D8.f69773c
            if (r4 <= r6) goto L66
            android.content.Context r4 = r5.getContext()
            java.lang.String r4 = r4.getString(r3)
            r5.setText(r4)
            return
        L4b:
            boolean r6 = r4.w(r0)
            if (r6 == 0) goto L67
            int r4 = r4.g()
            int r6 = r0.getGroupedItemCountForIds()
            if (r6 <= r4) goto L66
            android.content.Context r4 = r5.getContext()
            java.lang.String r4 = r4.getString(r3)
            r5.setText(r4)
        L66:
            return
        L67:
            r5.setText(r1)
            return
        L6b:
            r5.setText(r1)
            return
        L6f:
            r5.setText(r1)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void m(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0.s(r1, r2)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public final boolean n(Z6.f r1) {
            r0 = this;
            boolean r0 = r1.isGroupedCollectionItemDataSource()
            return r0
    }

    @Override // androidx.databinding.f
    public p338q8.InterfaceC5979kb o() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.f
    public final p338q8.W2 p() {
            r0 = this;
            return r0
    }

    @Override // p338q8.InterfaceC6171w0
    public java.lang.String q(android.widget.TextView r3, com.apple.android.music.model.CollectionItemView r4, boolean r5) {
            r2 = this;
            if (r5 == 0) goto L17
            boolean r2 = r4 instanceof com.apple.android.music.model.Playlist
            if (r2 == 0) goto L17
            r2 = r4
            com.apple.android.music.model.Playlist r2 = (com.apple.android.music.model.Playlist) r2
            android.content.Context r5 = r3.getContext()
            java.util.Date r2 = r2.getLastModifiedDate()
            java.lang.String r2 = com.apple.android.music.utils.C4153i.k(r5, r2)
            goto Laf
        L17:
            int r2 = r3.getId()
            r5 = 2131362779(0x7f0a03db, float:1.8345348E38)
            r0 = 0
            if (r2 != r5) goto L51
            if (r4 == 0) goto L4f
            int r2 = r4.getContentType()
            r5 = 4
            if (r2 != r5) goto L4a
            java.lang.String r2 = r4.getShortDescription()
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 == 0) goto Laf
            java.lang.String r2 = r4.getDescription()
            if (r2 == 0) goto L43
            java.lang.String r2 = r4.getDescription()
            android.text.Spanned r2 = android.text.Html.fromHtml(r2)
            goto L45
        L43:
            java.lang.String r2 = ""
        L45:
            java.lang.String r2 = r2.toString()
            goto Laf
        L4a:
            java.lang.String r2 = r4.getSubTitle()
            goto Laf
        L4f:
            r2 = r0
            goto Laf
        L51:
            if (r4 == 0) goto L8a
            java.lang.String r2 = r4.getSubTitle()
            if (r2 == 0) goto L8a
            java.lang.String r2 = r4.getSubTitle()
            boolean r5 = r4 instanceof com.apple.android.music.model.Show
            if (r5 == 0) goto L82
            r2 = r4
            com.apple.android.music.model.Show r2 = (com.apple.android.music.model.Show) r2
            int r2 = r2.getEpisodeCount()
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r5 = r5.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886124(0x7f12002c, float:1.9406818E38)
            java.lang.String r2 = r5.getQuantityString(r1, r2, r0)
            goto L8b
        L82:
            boolean r5 = r4 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r5 != 0) goto L8a
            boolean r5 = r4 instanceof com.apple.android.music.model.SocialProfile
            if (r5 == 0) goto L8b
        L8a:
            r2 = r0
        L8b:
            if (r4 == 0) goto Laf
            boolean r5 = r4 instanceof com.apple.android.music.model.RadioStation
            if (r5 == 0) goto Laf
            r5 = r4
            com.apple.android.music.model.RadioStation r5 = (com.apple.android.music.model.RadioStation) r5
            java.lang.String r5 = r5.getStationProviderName()
            if (r5 == 0) goto Laf
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2132019285(0x7f140855, float:1.96769E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r2 = r2.getString(r0, r5)
        Laf:
            int r3 = r3.getId()
            r5 = 2131364481(0x7f0a0a81, float:1.83488E38)
            if (r3 != r5) goto Lbc
            java.lang.String r2 = r4.getSubTitle()
        Lbc:
            boolean r3 = r4 instanceof com.apple.android.music.model.Playlist
            if (r3 == 0) goto Le4
            if (r2 == 0) goto Lc8
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto Le4
        Lc8:
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            boolean r3 = r4.isOwner()
            if (r3 == 0) goto Le4
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            lb.b r3 = D1.v.e()
            java.lang.String r3 = r3.k()
            java.lang.String r2 = r2.userName(r3)
        Le4:
            return r2
    }

    @Override // p338q8.InterfaceC6171w0
    public void r(android.view.View r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void s(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public final int t(int r9) {
            r8 = this;
            Sa.i r1 = new Sa.i
            r8 = 6
            r1.<init>(r8)
            Sa.j r2 = new Sa.j
            r8 = 5
            r2.<init>(r8)
            com.apple.android.music.collection.mediaapi.viewmodel.x r3 = new com.apple.android.music.collection.mediaapi.viewmodel.x
            r8 = 4
            r3.<init>(r8)
            K.V0 r4 = new K.V0
            r8 = 7
            r4.<init>(r8)
            Ua.Q r5 = new Ua.Q
            r8 = 4
            r5.<init>(r8)
            Ua.S r6 = new Ua.S
            r8 = 7
            r6.<init>(r8)
            b9.o r7 = new b9.o
            r8 = 4
            r7.<init>(r8)
            r0 = r9
            java.lang.Object r8 = com.apple.android.music.model.ContentTypeAware.executeByContentType(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            return r8
    }

    @Override // p338q8.InterfaceC6171w0
    public void u(android.view.View r1, float r2, float r3, com.apple.android.music.model.CollectionItemView r4, int r5) {
            r0 = this;
            r0 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto La
            int r2 = r1.getPaddingLeft()
            goto Lb
        La:
            int r2 = (int) r2
        Lb:
            int r4 = r1.getPaddingTop()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L18
            int r0 = r1.getPaddingRight()
            goto L19
        L18:
            int r0 = (int) r3
        L19:
            int r3 = r1.getPaddingBottom()
            r1.setPaddingRelative(r2, r4, r0, r3)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void v(com.apple.android.music.common.CustomImageView r1, float r2, com.apple.android.music.model.CollectionItemView r3) {
            r0 = this;
            r1.setAspectRatio(r2)
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public boolean w(com.apple.android.music.model.PageModule r1) {
            r0 = this;
            boolean r0 = r1 instanceof p338q8.D8
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // p338q8.InterfaceC6171w0
    public void x(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // p338q8.InterfaceC6171w0
    public void y(android.widget.ImageView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0 = 8
            r1.setVisibility(r0)
            return
    }

    public int z() {
            r0 = this;
            r0 = 2
            return r0
    }
}
