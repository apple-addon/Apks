package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends com.airbnb.epoxy.D<Fa.a.C0048a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.MediaEntity f4140k;

    /* JADX INFO: renamed from: Fa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0048a extends com.airbnb.epoxy.AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.CustomImageView f4141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.widget.TextView f4142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.widget.TextView f4143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.widget.TextView f4144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.widget.TextView f4145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.widget.ImageView f4146f;

        public C0048a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(android.view.View r3) {
                r2 = this;
                java.lang.String r0 = "itemView"
                kotlin.jvm.internal.l.g(r3, r0)
                r0 = 2131364238(0x7f0a098e, float:1.8348307E38)
                android.view.View r0 = r3.findViewById(r0)
                com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
                java.lang.String r1 = "<set-?>"
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4141a = r0
                r0 = 2131364241(0x7f0a0991, float:1.8348314E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4142b = r0
                r0 = 2131364239(0x7f0a098f, float:1.834831E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4143c = r0
                r0 = 2131364237(0x7f0a098d, float:1.8348305E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4144d = r0
                r0 = 2131364233(0x7f0a0989, float:1.8348297E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4145e = r0
                r0 = 2131364236(0x7f0a098c, float:1.8348303E38)
                android.view.View r3 = r3.findViewById(r0)
                android.widget.ImageView r3 = (android.widget.ImageView) r3
                kotlin.jvm.internal.l.g(r3, r1)
                r2.f4146f = r3
                return
        }

        public final android.widget.TextView b() {
                r0 = this;
                android.widget.TextView r0 = r0.f4145e
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "ctaSecondaryButton"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.a$a r1 = (Fa.a.C0048a) r1
            r0.J(r1)
            return
    }

    public final void J(Fa.a.C0048a r10) {
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.f1.j(r0)
            if (r1 == 0) goto L14
            java.lang.String r1 = "searchLandingWide"
            goto L16
        L14:
            java.lang.String r1 = "searchLandingTall"
        L16:
            com.apple.android.music.common.CustomImageView r2 = r10.f4141a
            r3 = 0
            if (r2 == 0) goto L1c0
            j7.a r4 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r9.f4140k
            if (r9 == 0) goto L3a
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r9.getAttributes()
            if (r5 == 0) goto L3a
            java.util.Map r5 = r5.getMarketingArtwork()
            if (r5 == 0) goto L3a
            java.lang.Object r1 = r5.get(r1)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L3a
            java.lang.String r1 = r1.getUrl()
            goto L3b
        L3a:
            r1 = r3
        L3b:
            r2.h(r3, r4, r1)
            android.widget.TextView r1 = r10.f4142b
            if (r1 == 0) goto L1ba
            if (r9 == 0) goto L55
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r9.getAttributes()
            if (r2 == 0) goto L55
            com.apple.android.music.mediaapi.models.internals.Title r2 = r2.getTitle()
            if (r2 == 0) goto L55
            java.lang.String r2 = r2.getStringForDisplay()
            goto L56
        L55:
            r2 = r3
        L56:
            r1.setText(r2)
            android.widget.TextView r1 = r10.f4143c
            if (r1 == 0) goto L1b4
            if (r9 == 0) goto L6a
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r9.getAttributes()
            if (r2 == 0) goto L6a
            java.lang.String r2 = r2.getSubtitle()
            goto L6b
        L6a:
            r2 = r3
        L6b:
            r1.setText(r2)
            java.lang.String r1 = "ctaButton"
            r2 = 8
            r4 = 2132018189(0x7f14040d, float:1.9674678E38)
            java.lang.String r5 = "link"
            java.lang.String r6 = "buy"
            if (r9 == 0) goto L125
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r9.getAttributes()
            if (r7 == 0) goto L125
            java.util.Map r7 = r7.getOffers()
            if (r7 == 0) goto L125
            int r7 = r7.size()
            r8 = 2
            if (r7 != r8) goto L125
            android.widget.TextView r7 = r10.f4144d
            if (r7 == 0) goto L121
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r9.getAttributes()
            if (r1 == 0) goto La5
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto La5
            java.lang.Object r1 = r1.get(r6)
            com.apple.android.music.mediaapi.models.internals.Offer r1 = (com.apple.android.music.mediaapi.models.internals.Offer) r1
            goto La6
        La5:
            r1 = r3
        La6:
            if (r1 == 0) goto Lc3
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r9.getAttributes()
            if (r0 == 0) goto Lc1
            java.util.Map r0 = r0.getOffers()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r0.get(r6)
            com.apple.android.music.mediaapi.models.internals.Offer r0 = (com.apple.android.music.mediaapi.models.internals.Offer) r0
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r0.getCallToActionLabel()
            goto Lcb
        Lc1:
            r0 = r3
            goto Lcb
        Lc3:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getString(r4)
        Lcb:
            r7.setText(r0)
            android.widget.TextView r0 = r10.b()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r9.getAttributes()
            if (r1 == 0) goto Le5
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto Le5
            java.lang.Object r1 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Offer r1 = (com.apple.android.music.mediaapi.models.internals.Offer) r1
            goto Le6
        Le5:
            r1 = r3
        Le6:
            if (r1 == 0) goto L101
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L103
            java.util.Map r9 = r9.getOffers()
            if (r9 == 0) goto L103
            java.lang.Object r9 = r9.get(r5)
            com.apple.android.music.mediaapi.models.internals.Offer r9 = (com.apple.android.music.mediaapi.models.internals.Offer) r9
            if (r9 == 0) goto L103
            java.lang.String r3 = r9.getCallToActionLabel()
            goto L103
        L101:
            java.lang.String r3 = ""
        L103:
            r0.setText(r3)
            android.widget.TextView r9 = r10.b()
            java.lang.CharSequence r9 = r9.getText()
            java.lang.String r0 = "getText(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            int r9 = r9.length()
            if (r9 != 0) goto L1b3
            android.widget.TextView r9 = r10.b()
            r9.setVisibility(r2)
            return
        L121:
            kotlin.jvm.internal.l.m(r1)
            throw r3
        L125:
            if (r9 == 0) goto L1b3
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r9.getAttributes()
            if (r7 == 0) goto L1b3
            java.util.Map r7 = r7.getOffers()
            if (r7 == 0) goto L1b3
            int r7 = r7.size()
            r8 = 1
            if (r7 != r8) goto L1b3
            android.widget.TextView r7 = r10.f4144d
            if (r7 == 0) goto L1af
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r9.getAttributes()
            if (r1 == 0) goto L151
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto L151
            java.lang.Object r1 = r1.get(r6)
            com.apple.android.music.mediaapi.models.internals.Offer r1 = (com.apple.android.music.mediaapi.models.internals.Offer) r1
            goto L152
        L151:
            r1 = r3
        L152:
            if (r1 == 0) goto L16d
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L1a4
            java.util.Map r9 = r9.getOffers()
            if (r9 == 0) goto L1a4
            java.lang.Object r9 = r9.get(r6)
            com.apple.android.music.mediaapi.models.internals.Offer r9 = (com.apple.android.music.mediaapi.models.internals.Offer) r9
            if (r9 == 0) goto L1a4
            java.lang.String r3 = r9.getCallToActionLabel()
            goto L1a4
        L16d:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r9.getAttributes()
            if (r1 == 0) goto L180
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto L180
            java.lang.Object r1 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Offer r1 = (com.apple.android.music.mediaapi.models.internals.Offer) r1
            goto L181
        L180:
            r1 = r3
        L181:
            if (r1 == 0) goto L19c
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L1a4
            java.util.Map r9 = r9.getOffers()
            if (r9 == 0) goto L1a4
            java.lang.Object r9 = r9.get(r5)
            com.apple.android.music.mediaapi.models.internals.Offer r9 = (com.apple.android.music.mediaapi.models.internals.Offer) r9
            if (r9 == 0) goto L1a4
            java.lang.String r3 = r9.getCallToActionLabel()
            goto L1a4
        L19c:
            android.content.res.Resources r9 = r0.getResources()
            java.lang.String r3 = r9.getString(r4)
        L1a4:
            r7.setText(r3)
            android.widget.TextView r9 = r10.b()
            r9.setVisibility(r2)
            return
        L1af:
            kotlin.jvm.internal.l.m(r1)
            throw r3
        L1b3:
            return
        L1b4:
            java.lang.String r9 = "subtitleTextView"
            kotlin.jvm.internal.l.m(r9)
            throw r3
        L1ba:
            java.lang.String r9 = "titleTextView"
            kotlin.jvm.internal.l.m(r9)
            throw r3
        L1c0:
            java.lang.String r9 = "artworkImageView"
            kotlin.jvm.internal.l.m(r9)
            throw r3
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            Fa.a$a r1 = (Fa.a.C0048a) r1
            r0.J(r1)
            return
    }
}
