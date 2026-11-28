package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends p054c8.h<q7.f.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f69489H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f69490L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f69491M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f69492Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.model.extensions.DelegatingCollectionItemView f69493T;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f69494x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f69495y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.airbnb.epoxy.AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.view.View f69496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.common.views.CustomTextView f69497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.widget.TextView f69498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.apple.android.music.common.CustomImageView f69499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.apple.android.music.common.views.ContentArtDancingBarView f69500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.apple.android.music.common.views.CustomCheckBox f69501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.apple.android.music.common.CustomImageView f69502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public com.apple.android.music.common.views.Monogram f69503h;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(android.view.View r4) {
                r3 = this;
                java.lang.String r0 = "itemView"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
                android.view.View r0 = r4.findViewById(r0)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                java.lang.String r1 = "<set-?>"
                kotlin.jvm.internal.l.g(r0, r1)
                r3.f69497b = r0
                r0 = 2131364461(0x7f0a0a6d, float:1.834876E38)
                android.view.View r0 = r4.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r3.f69498c = r0
                r0 = 2131363461(0x7f0a0685, float:1.8346731E38)
                android.view.View r0 = r4.findViewById(r0)
                com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r3.f69499d = r0
                r0 = 2131364621(0x7f0a0b0d, float:1.8349084E38)
                android.view.View r0 = r4.findViewById(r0)
                com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r3.f69502g = r0
                r0 = 2131363492(0x7f0a06a4, float:1.8346794E38)
                android.view.View r0 = r4.findViewById(r0)
                java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.common.views.ContentArtDancingBarView"
                kotlin.jvm.internal.l.e(r0, r2)
                com.apple.android.music.common.views.ContentArtDancingBarView r0 = (com.apple.android.music.common.views.ContentArtDancingBarView) r0
                r3.f69500e = r0
                r0 = 2131363590(0x7f0a0706, float:1.8346993E38)
                android.view.View r0 = r4.findViewById(r0)
                java.lang.String r2 = "null cannot be cast to non-null type android.widget.ImageView"
                kotlin.jvm.internal.l.e(r0, r2)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r0 = 2131362426(0x7f0a027a, float:1.8344632E38)
                android.view.View r0 = r4.findViewById(r0)
                kotlin.jvm.internal.l.g(r0, r1)
                r3.f69496a = r0
                r0 = 2131362614(0x7f0a0336, float:1.8345014E38)
                android.view.View r0 = r4.findViewById(r0)
                java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.common.views.CustomCheckBox"
                kotlin.jvm.internal.l.e(r0, r2)
                com.apple.android.music.common.views.CustomCheckBox r0 = (com.apple.android.music.common.views.CustomCheckBox) r0
                r3.f69501f = r0
                r0 = 2131364622(0x7f0a0b0e, float:1.8349086E38)
                android.view.View r0 = r4.findViewById(r0)
                com.apple.android.music.common.views.Monogram r0 = (com.apple.android.music.common.views.Monogram) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r3.f69503h = r0
                r3 = 2131363487(0x7f0a069f, float:1.8346784E38)
                android.view.View r3 = r4.findViewById(r3)
                android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
                kotlin.jvm.internal.l.g(r3, r1)
                return
        }

        public final com.apple.android.music.common.CustomImageView b() {
                r0 = this;
                com.apple.android.music.common.CustomImageView r0 = r0.f69499d
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "imageView"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        public final com.apple.android.music.common.views.ContentArtDancingBarView c() {
                r0 = this;
                com.apple.android.music.common.views.ContentArtDancingBarView r0 = r0.f69500e
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "showPlayingView"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        public final com.apple.android.music.common.CustomImageView d() {
                r0 = this;
                com.apple.android.music.common.CustomImageView r0 = r0.f69502g
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "trackBadgeView"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }
    }

    public f(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.<init>()
            r0.f69494x = r1
            return
    }

    public static void K(q7.f.a r2) {
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.CustomImageView r0 = r2.b()
            r1 = 0
            r0.setImageDrawable(r1)
            com.apple.android.music.common.CustomImageView r0 = r2.b()
            r0.k()
            com.apple.android.music.common.CustomImageView r0 = r2.d()
            r0.setImageDrawable(r1)
            com.apple.android.music.common.CustomImageView r2 = r2.d()
            r2.k()
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            q7.f$a r1 = (q7.f.a) r1
            r0.J(r1)
            return
    }

    public final void J(q7.f.a r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.String r2 = "holder"
            kotlin.jvm.internal.l.g(r1, r2)
            super.C(r21)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f69494x
            boolean r3 = r2.isAvailable()
            java.lang.String r4 = "itemTitle"
            java.lang.String r5 = "title"
            r6 = 1
            r7 = 0
            r8 = 0
            if (r3 == 0) goto L56
            com.apple.android.music.common.views.CustomTextView r3 = r1.f69497b
            if (r3 == 0) goto L52
            java.lang.String r9 = r0.f69495y
            if (r9 == 0) goto L4e
            boolean r4 = r2.isExplicit()
            com.apple.android.music.utils.i1.s(r3, r9, r4)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f69497b
            if (r3 == 0) goto L4a
            gc.d r4 = p144gc.d.d()
            com.apple.android.music.common.views.CustomTextView r9 = r1.f69497b
            if (r9 == 0) goto L46
            android.content.Context r5 = r9.getContext()
            r4.getClass()
            boolean r4 = p144gc.d.c(r5)
            r4 = r4 ^ r6
            p338q8.G0.s(r3, r2, r4)
            goto L68
        L46:
            kotlin.jvm.internal.l.m(r5)
            throw r8
        L4a:
            kotlin.jvm.internal.l.m(r5)
            throw r8
        L4e:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L52:
            kotlin.jvm.internal.l.m(r5)
            throw r8
        L56:
            com.apple.android.music.common.views.CustomTextView r3 = r1.f69497b
            if (r3 == 0) goto L221
            java.lang.String r5 = r0.f69495y
            if (r5 == 0) goto L21d
            r3.setText(r5)
            android.view.View r3 = r1.f69496a
            if (r3 == 0) goto L217
            r3.setEnabled(r7)
        L68:
            android.widget.TextView r3 = r1.f69498c
            if (r3 == 0) goto L211
            java.lang.String r4 = r0.f69489H
            if (r4 == 0) goto L20b
            r3.setText(r4)
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r2.getMeta()
            java.lang.String r4 = "trackBadgeMonogram"
            r5 = 8
            if (r3 == 0) goto Lff
            java.util.Map r3 = r3.getAssociations()
            if (r3 == 0) goto Lff
            java.lang.String r9 = "collaborators"
            java.lang.Object r3 = r3.get(r9)
            com.apple.android.music.mediaapi.models.internals.Association r3 = (com.apple.android.music.mediaapi.models.internals.Association) r3
            if (r3 == 0) goto Lff
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto Lff
            java.lang.Object r3 = p042bi.n.W(r7, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r3 == 0) goto Lff
            com.apple.android.music.model.CollectionItemView r12 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r3, r8, r6, r8)
            if (r12 == 0) goto Lff
            boolean r3 = com.apple.android.music.utils.C4153i.t()
            K(r1)
            com.apple.android.music.common.CustomImageView r6 = r1.b()
            float r9 = r2.getImageAspectRatio()
            r6.setAspectRatio(r9)
            java.lang.String r11 = r12.getImageUrl()
            if (r11 != 0) goto Ldb
            com.apple.android.music.common.CustomImageView r6 = r1.d()
            r6.setVisibility(r5)
            com.apple.android.music.common.views.Monogram r6 = r1.f69503h
            if (r6 == 0) goto Ld7
            r6.setVisibility(r7)
            com.apple.android.music.common.views.Monogram r6 = r1.f69503h
            if (r6 == 0) goto Ld3
            java.lang.String r7 = r12.getTitle()
            r6.setUserName(r7)
            goto Lfd
        Ld3:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        Ld7:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        Ldb:
            com.apple.android.music.common.CustomImageView r6 = r1.d()
            r6.setVisibility(r7)
            e9.a r9 = new e9.a
            r9.<init>()
            com.apple.android.music.common.CustomImageView r10 = r1.d()
            j7.a r13 = p199j7.a.BOUNDED_BOX
            com.apple.android.music.i0 r14 = com.apple.android.music.EnumC3607i0.CIRCLE
            java.lang.Integer r16 = java.lang.Integer.valueOf(r7)
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            p338q8.G0.m(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        Lfd:
            r7 = r3
            goto L102
        Lff:
            K(r1)
        L102:
            java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            if (r7 != 0) goto L169
            com.apple.android.music.common.CustomImageView r6 = r1.b()
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            if (r7 == 0) goto L163
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r9 = 2131166625(0x7f0705a1, float:1.79475E38)
            int r3 = r3.getDimensionPixelSize(r9)
            r7.height = r3
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r10 = 2131166624(0x7f0705a0, float:1.7947499E38)
            int r3 = r3.getDimensionPixelSize(r10)
            r7.setMarginEnd(r3)
            r6.setLayoutParams(r7)
            com.apple.android.music.common.views.ContentArtDancingBarView r3 = r1.c()
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r6 = r6.getResources()
            int r6 = r6.getDimensionPixelSize(r9)
            r3.height = r6
            com.apple.android.music.common.CustomImageView r3 = r1.d()
            r3.setVisibility(r5)
            com.apple.android.music.common.views.Monogram r3 = r1.f69503h
            if (r3 == 0) goto L15f
            r3.setVisibility(r5)
            goto L1b3
        L15f:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L163:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r3)
            throw r0
        L169:
            com.apple.android.music.common.CustomImageView r4 = r1.b()
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            if (r5 == 0) goto L205
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r6 = 2131166639(0x7f0705af, float:1.794753E38)
            int r3 = r3.getDimensionPixelSize(r6)
            r5.height = r3
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r7 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r3 = r3.getDimensionPixelSize(r7)
            r5.setMarginEnd(r3)
            r4.setLayoutParams(r5)
            com.apple.android.music.common.views.ContentArtDancingBarView r3 = r1.c()
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r4 = r4.getResources()
            int r4 = r4.getDimensionPixelSize(r6)
            r3.height = r4
        L1b3:
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r8)
            if (r2 == 0) goto L1f3
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r3 = r0.f69493T
            if (r3 != 0) goto L1c3
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r3 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r3.<init>(r2)
            goto L1d1
        L1c3:
            androidx.lifecycle.H r3 = r3.getLiveImageUrls()
            if (r3 == 0) goto L1cc
            r3.removeObservers(r0)
        L1cc:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r3 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r3.<init>(r2)
        L1d1:
            r0.f69493T = r3
            androidx.lifecycle.H r2 = r3.getLiveImageUrls()
            if (r2 == 0) goto L1ec
            com.apple.android.music.common.MLArtworkObserver r3 = new com.apple.android.music.common.MLArtworkObserver
            com.apple.android.music.common.CustomImageView r4 = r1.b()
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r5 = r0.f69493T
            kotlin.jvm.internal.l.d(r5)
            j7.a r6 = p199j7.a.BOUNDED_BOX
            r3.<init>(r4, r5, r6)
            r2.observe(r0, r3)
        L1ec:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r2 = r0.f69493T
            if (r2 == 0) goto L1f3
            r2.notifyInitialImageUrl()
        L1f3:
            com.apple.android.music.common.views.CustomCheckBox r1 = r1.f69501f
            if (r1 == 0) goto L1ff
            boolean r0 = r0.L()
            r1.setChecked(r0)
            return
        L1ff:
            java.lang.String r0 = "checkBox"
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L205:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r3)
            throw r0
        L20b:
            java.lang.String r0 = "itemSubTitle"
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L211:
            java.lang.String r0 = "subtitle"
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L217:
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L21d:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L221:
            kotlin.jvm.internal.l.m(r5)
            throw r8
    }

    public boolean L() {
            r0 = this;
            boolean r0 = r0.f69492Q
            return r0
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            q7.f$a r1 = (q7.f.a) r1
            r0.J(r1)
            return
    }
}
