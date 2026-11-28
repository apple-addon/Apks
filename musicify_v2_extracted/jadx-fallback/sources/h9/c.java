package h9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f59087T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f59088U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f59089V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f59090W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public java.util.BitSet f59091X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f59092Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f59093Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f59094a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public com.apple.android.music.library.model.LibrarySections f59095b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f59096c0;

    public c(android.content.Context r1, p120f9.b r2, J9.a r3, com.apple.android.music.library.fragments.LibraryDetailsPageFragment r4) {
            r0 = this;
            r4 = 0
            r0.<init>(r1, r4)
            r1 = 1
            r0.f59089V = r1
            java.util.BitSet r1 = new java.util.BitSet
            r4 = 2
            r1.<init>(r4)
            r0.f59091X = r1
            if (r3 == 0) goto L13
            r0.f41695b = r3
        L13:
            r0.A0(r2)
            return
    }

    public final void A0(p120f9.b r2) {
            r1 = this;
            r1.f41694a = r2
            if (r2 != 0) goto L5
            return
        L5:
            boolean r0 = r2 instanceof p120f9.f
            com.apple.android.music.model.CollectionItemView r2 = r2.f58030k
            if (r2 == 0) goto Le
            r2 = 1
            r1.f59094a0 = r2
        Le:
            return
    }

    public final boolean B0() {
            r1 = this;
            boolean r0 = r1.f59096c0
            if (r0 == 0) goto L10
            com.apple.android.music.library.model.LibrarySections r1 = r1.f59095b0
            if (r1 == 0) goto L10
            boolean r1 = p202ja.Y.e(r1)
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a G(com.apple.android.music.common.activity.BaseActivity r3, int r4, com.apple.android.music.model.CollectionItemView r5, java.lang.String r6, android.view.View r7) {
            r2 = this;
            int r0 = r2.f59089V
            r1 = 7
            if (r0 != r1) goto L21
            if (r5 == 0) goto L21
            int r0 = r5.getContentType()
            boolean r0 = F9.o.u(r0)
            if (r0 != 0) goto L1b
            int r0 = r5.getContentType()
            boolean r0 = F9.o.q(r0)
            if (r0 == 0) goto L21
        L1b:
            F9.a r0 = r2.x0()
            r2.f41704x = r0
        L21:
            M9.s$a r3 = super.G(r3, r4, r5, r6, r7)
            java.lang.String r4 = r5.getTitle()
            android.os.Bundle r5 = r3.f12367a
            java.lang.String r6 = "intent_key_library_detail_title"
            r5.putString(r6, r4)
            boolean r2 = r2.f59087T
            if (r2 == 0) goto L3a
            java.lang.String r2 = "intent_key_show_albums"
            r4 = 1
            r5.putBoolean(r2, r4)
        L3a:
            return r3
    }

    @Override // com.apple.android.music.common.r
    public final boolean S() {
            r0 = this;
            boolean r0 = r0.f59093Z
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(android.widget.CompoundButton r2, boolean r3, com.apple.android.music.model.CollectionItemView r4, int r5) {
            r1 = this;
            J9.a r2 = r1.f41695b
            if (r2 == 0) goto L7c
            java.util.BitSet r2 = r1.f59091X
            if (r2 != 0) goto L10
            java.util.BitSet r2 = new java.util.BitSet
            r0 = 2
            r2.<init>(r0)
            r1.f59091X = r2
        L10:
            r2 = 35
            r0 = 0
            if (r3 == 0) goto L3b
            java.util.BitSet r3 = r1.f59091X
            boolean r3 = r3.get(r5)
            if (r3 != 0) goto L77
            java.util.BitSet r3 = r1.f59091X
            r3.set(r5)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            if (r4 == 0) goto L77
            int r3 = r4.getContentType()
            if (r3 != r2) goto L2d
            goto L77
        L2d:
            r4.getTitle()
            J9.a r2 = r1.f41695b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r4)
            r4 = -1
            r2.E(r3, r0, r4)
            goto L77
        L3b:
            java.util.BitSet r3 = r1.f59091X
            boolean r3 = r3.get(r5)
            if (r3 == 0) goto L60
            java.util.BitSet r3 = r1.f59091X
            r3.clear(r5)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            if (r4 == 0) goto L77
            int r3 = r4.getContentType()
            if (r3 != r2) goto L53
            goto L77
        L53:
            r4.getTitle()
            J9.a r2 = r1.f41695b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r4)
            r2.n(r3, r0)
            goto L77
        L60:
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            if (r4 == 0) goto L77
            int r3 = r4.getContentType()
            if (r3 != r2) goto L6b
            goto L77
        L6b:
            r4.getTitle()
            J9.a r2 = r1.f41695b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r4)
            r2.n(r3, r0)
        L77:
            java.util.BitSet r1 = r1.f59091X
            java.util.Objects.toString(r1)
        L7c:
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void h(android.view.View r7) {
            r6 = this;
            int r0 = r7.getId()
            r1 = 0
            r2 = 2131362216(0x7f0a01a8, float:1.8344206E38)
            r3 = 0
            r4 = 1
            if (r0 != r2) goto L5a
            Z6.f r7 = r6.f41694a
            boolean r0 = r7 instanceof p120f9.b
            if (r0 == 0) goto L22
            f9.b r7 = (p120f9.b) r7
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r7.f58025e
            if (r7 == 0) goto L22
            int r7 = r7.size()
            if (r7 <= 0) goto L22
            r6.z0(r1)
            return
        L22:
            Z6.f r7 = r6.f41694a
            boolean r0 = r7 instanceof p120f9.b
            if (r0 == 0) goto L2c
            f9.b r7 = (p120f9.b) r7
            int r1 = r7.f58029j
        L2c:
            if (r1 <= 0) goto Lb5
            boolean r7 = r6.B0()
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            r0.f4114e = r4
            int r1 = r6.f59089V
            long r4 = r6.f59088U
            r0.f4111b = r1
            r0.f4113d = r4
            boolean r1 = r6.f59090W
            r0.f4110a = r1
            r0.f4116g = r7
            int r7 = r6.y0()
            r0.f4112c = r7
            F9.a r7 = new F9.a
            r7.<init>(r0)
            com.apple.android.music.common.activity.BaseActivity r6 = r6.K()
            com.apple.android.music.player.L0.z(r7, r6, r3)
            return
        L5a:
            int r0 = r7.getId()
            r2 = 2131362221(0x7f0a01ad, float:1.8344216E38)
            if (r0 != r2) goto Lb6
            Z6.f r7 = r6.f41694a
            boolean r0 = r7 instanceof p120f9.b
            if (r0 == 0) goto L77
            f9.b r7 = (p120f9.b) r7
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r7.f58025e
            if (r7 == 0) goto L77
            int r7 = r7.size()
            if (r7 <= 0) goto L77
            r7 = r4
            goto L78
        L77:
            r7 = r1
        L78:
            if (r7 == 0) goto L7e
            r6.z0(r4)
            return
        L7e:
            Z6.f r7 = r6.f41694a
            boolean r0 = r7 instanceof p120f9.b
            if (r0 == 0) goto L88
            f9.b r7 = (p120f9.b) r7
            int r1 = r7.f58029j
        L88:
            if (r1 <= 0) goto Lb5
            boolean r7 = r6.B0()
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            r0.f4114e = r4
            int r1 = r6.f59089V
            long r4 = r6.f59088U
            r0.f4111b = r1
            r0.f4113d = r4
            boolean r1 = r6.f59090W
            r0.f4110a = r1
            r0.f4116g = r7
            int r7 = r6.y0()
            r0.f4112c = r7
            F9.a r7 = new F9.a
            r7.<init>(r0)
            com.apple.android.music.common.activity.BaseActivity r6 = r6.K()
            com.apple.android.music.player.L0.L(r7, r6, r3)
        Lb5:
            return
        Lb6:
            super.h(r7)
            return
    }

    @Override // com.apple.android.music.common.r, p239l7.b
    public final boolean m(int r3) {
            r2 = this;
            java.util.BitSet r0 = r2.f59091X
            java.util.Objects.toString(r0)
            boolean r0 = super.m(r3)
            java.util.BitSet r1 = r2.f59091X
            if (r1 == 0) goto L1a
            boolean r1 = r1.get(r3)
            if (r1 == 0) goto L1a
            if (r0 != 0) goto L1a
            java.util.BitSet r2 = r2.f59091X
            r2.clear(r3)
        L1a:
            return r0
    }

    @Override // com.apple.android.music.common.r
    public final boolean m0(com.apple.android.music.common.activity.BaseActivity r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final boolean s(int r2, android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
            r1 = this;
            if (r4 == 0) goto L1c
            int r0 = r4.getContentType()
            boolean r0 = F9.o.u(r0)
            if (r0 != 0) goto L16
            int r0 = r4.getContentType()
            boolean r0 = F9.o.q(r0)
            if (r0 == 0) goto L1c
        L16:
            F9.a r0 = r1.x0()
            r1.f41704x = r0
        L1c:
            com.apple.android.music.model.CollectionItemView r0 = r1.f41697d
            if (r0 != 0) goto L25
            boolean r1 = super.s(r2, r3, r4)
            return r1
        L25:
            r1 = 1
            return r1
    }

    public final void w0(int r6, android.view.View r7, com.apple.android.music.model.CollectionItemView r8) {
            r5 = this;
            boolean r0 = r8.isFolder()
            r1 = 1
            if (r0 == 0) goto L15
            com.apple.android.music.model.CollectionItemView r0 = r5.f41697d
            r5.f41697d = r0
            int r0 = r5.f41705y
            int r0 = r0 + r1
            r5.f41705y = r0
            r0 = 0
            r5.a0(r8, r7, r6, r0)
            return
        L15:
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r0 = M6.d.b.ID_TYPE_PID
            long r2 = r8.getPersistentId()
            M6.d r4 = new M6.d
            r4.<init>(r6, r0, r2)
            boolean r6 = r5.f41701h
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r4.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = r0.get()
            r0.setFromCollectionLibrary(r6)
            N6.f$a r6 = new N6.f$a
            r6.<init>()
            int[] r0 = new int[r1]
            boolean r2 = r5.f41701h
            r6.f13181f = r2
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L3f
            goto Lb4
        L3f:
            N6.f r3 = new N6.f
            r3.<init>(r6)
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r6 = r2.e(r4, r3)
            G8.p r2 = new G8.p
            r3 = 8
            r2.<init>(r0, r3)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            r6.j(r2, r3)
            com.apple.android.music.model.CollectionItemView r6 = r5.f41697d
            F9.a r2 = r5.f41704x
            java.util.Objects.toString(r2)
            boolean r2 = r5.f41701h
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r4.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r3 = r3.get()
            r3.setFromCollectionLibrary(r2)
            F9.a r2 = r5.f41704x
            if (r2 == 0) goto L80
            M6.d r2 = F9.o.c(r2)
            if (r2 == 0) goto L80
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r4.e(r2)
        L80:
            r5.K()
            com.apple.android.music.storeapi.model.UserProfile r2 = Xa.c.c()
            if (r2 == 0) goto L8e
            java.lang.String r2 = r2.getSocialProfileId()
            goto L90
        L8e:
            java.lang.String r2 = ""
        L90:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r6 = r3.T(r4, r6, r2, r1)
            h9.b r2 = new h9.b
            r2.<init>(r5, r4)
            Mh.i r6 = r6.f(r2)
            J3.u r2 = new J3.u
            r2.<init>(r0, r8)
            com.apple.android.music.common.D0 r8 = new com.apple.android.music.common.D0
            r8.<init>()
            com.apple.android.music.common.D0$a r8 = r8.a()
            r6.j(r2, r8)
        Lb4:
            int r5 = r5.f41705y
            int r5 = r5 + r1
        Lb7:
            if (r1 >= r5) goto Lc3
            O4.w r6 = Hj.d.b(r7)
            r6.f()
            int r1 = r1 + 1
            goto Lb7
        Lc3:
            return
    }

    public final F9.a x0() {
            r4 = this;
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            r1 = 1
            r0.f4114e = r1
            int r1 = r4.f59089V
            long r2 = r4.f59088U
            r0.f4111b = r1
            r0.f4113d = r2
            boolean r1 = r4.f59090W
            r0.f4110a = r1
            int r4 = r4.y0()
            r0.f4112c = r4
            F9.a r4 = new F9.a
            r4.<init>(r0)
            return r4
    }

    public final int y0() {
            r3 = this;
            Z6.f r0 = r3.f41694a
            if (r0 != 0) goto L5
            goto L2f
        L5:
            r0 = 0
        L6:
            Z6.f r1 = r3.f41694a
            int r1 = r1.getItemCount()
            if (r0 >= r1) goto L2f
            Z6.f r1 = r3.f41694a
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r0)
            if (r1 != 0) goto L17
            goto L2c
        L17:
            int r1 = r1.getContentType()
            r2 = 2
            if (r1 != r2) goto L1f
            return r2
        L1f:
            boolean r2 = F9.o.u(r1)
            if (r2 != 0) goto L2f
            boolean r1 = F9.o.q(r1)
            if (r1 == 0) goto L2c
            goto L2f
        L2c:
            int r0 = r0 + 1
            goto L6
        L2f:
            r3 = 1
            return r3
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r14, android.view.View r15, com.apple.android.music.model.CollectionItemView r16) {
            r13 = this;
            r0 = r16
            r1 = 1
            boolean r2 = r13.f59094a0
            if (r2 == 0) goto L12
            if (r14 != r1) goto L10
            r13.K()
            r13.w0(r14, r15, r16)
            return
        L10:
            int r14 = r14 + (-3)
        L12:
            r2 = r14
            boolean r14 = r13.f59087T
            if (r14 == 0) goto L85
            int r14 = r0.getContentType()
            r3 = 39
            if (r14 != r3) goto L85
            boolean r13 = r13.f59092Y
            r14 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            java.lang.String r1 = "titleOfPage"
            java.lang.String r2 = "medialibrary_pid"
            java.lang.String r3 = "adamId"
            java.lang.String r4 = "intent_destination_id"
            if (r13 != 0) goto L58
            r13 = 2131362056(0x7f0a0108, float:1.8343882E38)
            android.os.Bundle r13 = F9.f.b(r13, r4)
            java.lang.String r5 = r0.getId()
            r13.putString(r3, r5)
            long r7 = r0.getPersistentId()
            r13.putLong(r2, r7)
            java.lang.String r0 = r0.getSubTitle()
            r13.putString(r1, r0)
            java.lang.String r0 = "intent_key_content_type"
            r1 = 6
            r13.putInt(r0, r1)
            int r14 = r13.getInt(r4, r14)
            M9.p.o(r15, r14, r13)
            return
        L58:
            r13 = 2131364324(0x7f0a09e4, float:1.8348482E38)
            android.os.Bundle r13 = F9.f.b(r13, r4)
            java.lang.String r5 = r0.getId()
            r13.putString(r3, r5)
            long r7 = r0.getPersistentId()
            r13.putLong(r2, r7)
            java.lang.String r2 = r0.getSubTitle()
            r13.putString(r1, r2)
            java.lang.String r1 = "url"
            java.lang.String r0 = r0.getUrl()
            r13.putString(r1, r0)
            int r14 = r13.getInt(r4, r14)
            M9.p.o(r15, r14, r13)
            return
        L85:
            int r14 = r0.getContentType()
            java.lang.String r3 = "context"
            r4 = -1
            r5 = 36
            r7 = 0
            if (r14 == r1) goto L97
            int r14 = r0.getContentType()
            if (r14 != r5) goto L11b
        L97:
            J9.a r14 = r13.f41695b
            if (r14 != 0) goto L11b
            boolean r14 = r13.B0()
            int r6 = r0.getContentType()
            if (r6 != r5) goto La7
            r5 = r1
            goto La8
        La7:
            r5 = r6
        La8:
            F9.a$b r8 = new F9.a$b
            r8.<init>()
            r8.f4114e = r1
            boolean r9 = r13.f59090W
            r8.f4110a = r9
            r8.f4116g = r14
            r8.f4111b = r5
            r9 = 0
            r8.f4113d = r9
            r8.f4112c = r6
            F9.a r14 = new F9.a
            r14.<init>(r8)
            Z6.f r5 = r13.f41694a
            boolean r6 = r5 instanceof p120f9.d
            if (r6 == 0) goto L105
            f9.d r5 = (p120f9.d) r5
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r5.f58025e
            int r2 = r2 - r1
            if (r6 == 0) goto Le5
            int r1 = r6.size()
            if (r1 <= 0) goto Le5
            int r1 = r6.size()
            if (r2 >= r1) goto Le5
            com.apple.android.music.common.activity.BaseActivity r13 = r13.K()
            android.util.Pair[] r14 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.w(r5, r0, r13, r14)
            return
        Le5:
            long r1 = r0.getPersistentId()
            com.apple.android.medialibrary.results.l r6 = r5.f58023c
            if (r6 == 0) goto Lf3
            int r1 = r6.c(r1)
        Lf1:
            r2 = r1
            goto L105
        Lf3:
            java.lang.ref.WeakReference<com.apple.android.medialibrary.results.l> r5 = r5.f58024d
            if (r5 == 0) goto L104
            java.lang.Object r5 = r5.get()
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            if (r5 == 0) goto L104
            int r1 = r5.c(r1)
            goto Lf1
        L104:
            r2 = r4
        L105:
            r1 = r2
            com.apple.android.music.common.activity.BaseActivity r4 = r13.K()
            com.apple.android.music.player.L0 r13 = com.apple.android.music.player.L0.f45981a
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.player.L0 r13 = com.apple.android.music.player.L0.f45981a
            r13.getClass()
            r2 = 0
            r5 = 0
            r3 = r14
            com.apple.android.music.player.L0.A(r0, r1, r2, r3, r4, r5)
            return
        L11b:
            int r14 = r0.getContentType()
            r5 = 2
            r8 = 0
            if (r14 != r5) goto L228
            J9.a r14 = r13.f41695b
            if (r14 != 0) goto L228
            boolean r14 = r13.B0()
            F9.a$b r5 = new F9.a$b
            r5.<init>()
            r5.f4114e = r1
            boolean r6 = r13.f59090W
            r5.f4110a = r6
            r5.f4116g = r14
            int r14 = r13.f59089V
            long r9 = r13.f59088U
            r5.f4111b = r14
            r5.f4113d = r9
            int r14 = r0.getContentType()
            r5.f4112c = r14
            F9.a r14 = new F9.a
            r14.<init>(r5)
            Z6.f r5 = r13.f41694a
            boolean r6 = r5 instanceof p120f9.b
            if (r6 == 0) goto L199
            if (r5 == 0) goto L199
            r6 = r5
            f9.b r6 = (p120f9.b) r6
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r9 = r6.f58025e
            if (r9 == 0) goto L199
            int r5 = r6.f58018W
            if (r5 != r1) goto L15f
            int r2 = r2 - r1
        L15f:
            if (r9 == 0) goto L179
            int r1 = r9.size()
            if (r1 <= 0) goto L179
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r6.f58025e
            int r1 = r1.size()
            if (r2 >= r1) goto L179
            com.apple.android.music.common.activity.BaseActivity r13 = r13.K()
            android.util.Pair[] r14 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.w(r6, r0, r13, r14)
            return
        L179:
            long r1 = r0.getPersistentId()
            com.apple.android.medialibrary.results.l r5 = r6.f58023c
            if (r5 == 0) goto L186
            int r4 = r5.c(r1)
            goto L196
        L186:
            java.lang.ref.WeakReference<com.apple.android.medialibrary.results.l> r5 = r6.f58024d
            if (r5 == 0) goto L196
            java.lang.Object r5 = r5.get()
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            if (r5 == 0) goto L196
            int r4 = r5.c(r1)
        L196:
            r1 = r4
            goto L20d
        L199:
            boolean r6 = r5 instanceof p120f9.c
            if (r6 == 0) goto L1f0
            f9.c r5 = (p120f9.c) r5
            java.util.ArrayList r4 = r5.f58039o0
            if (r4 == 0) goto L1b7
            int r6 = r4.size()
            if (r6 <= 0) goto L1b7
            f9.b r6 = new f9.b
            android.content.Context r5 = r5.f58028h
            java.lang.Object r4 = J3.C1330c.b(r1, r4)
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            r6.<init>(r5, r4, r8, r7)
            r8 = r6
        L1b7:
            if (r8 == 0) goto L1c3
            com.apple.android.music.common.activity.BaseActivity r13 = r13.K()
            android.util.Pair[] r14 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.w(r8, r0, r13, r14)
            return
        L1c3:
            Z6.f r4 = r13.f41694a
            f9.c r4 = (p120f9.c) r4
            java.util.ArrayList r5 = r4.f58037m0
            if (r5 == 0) goto L1ec
            int r5 = r4.f58034j0
            int r5 = r5 - r1
            if (r2 >= r5) goto L1ec
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            java.util.ArrayList r6 = r4.f58037m0
            int r5 = java.util.Collections.binarySearch(r6, r5)
            if (r5 >= 0) goto L1e1
            int r5 = java.lang.Math.abs(r5)
            int r5 = r5 - r1
        L1e1:
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r4 = r4.f58038n0
            int r5 = r5 - r1
            int r4 = r4.keyAt(r5)
            int r4 = r4 + r1
            int r2 = r2 - r4
        L1ea:
            r4 = r2
            goto L196
        L1ec:
            int r1 = r4.f58018W
            int r2 = r2 - r1
            goto L1ea
        L1f0:
            boolean r6 = r5 instanceof p120f9.d
            if (r6 == 0) goto L196
            f9.d r5 = (p120f9.d) r5
            java.util.List<java.lang.Integer> r4 = r5.f58016U
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            int r4 = java.util.Collections.binarySearch(r4, r6)
            if (r4 >= 0) goto L207
            int r4 = java.lang.Math.abs(r4)
            int r4 = r4 - r1
        L207:
            int r2 = r2 - r4
            int r1 = r5.f58018W
            int r4 = r2 - r1
            goto L196
        L20d:
            r13.K()
            com.apple.android.music.common.r.h0(r0)
            com.apple.android.music.common.activity.BaseActivity r4 = r13.K()
            com.apple.android.music.player.L0 r13 = com.apple.android.music.player.L0.f45981a
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.player.L0 r13 = com.apple.android.music.player.L0.f45981a
            r13.getClass()
            r2 = 0
            r5 = 0
            r3 = r14
            com.apple.android.music.player.L0.A(r0, r1, r2, r3, r4, r5)
            return
        L228:
            com.apple.android.music.model.CollectionItemView r14 = r13.f41697d
            if (r14 == 0) goto L233
            r13.K()
            r13.w0(r2, r15, r0)
            return
        L233:
            r14 = 2131363720(0x7f0a0788, float:1.8347257E38)
            java.lang.Object r4 = r15.getTag(r14)
            boolean r4 = r4 instanceof com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType
            if (r4 == 0) goto L24c
            java.lang.Object r14 = r15.getTag(r14)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r14 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r14
            java.lang.String r4 = r14.getTargetName()
            r12 = r4
            r4 = r14
            r14 = r12
            goto L24e
        L24c:
            r14 = r8
            r4 = r14
        L24e:
            int r9 = r0.getContentType()
            r10 = 27
            r11 = 26
            if (r9 != r10) goto L29f
            r13.K()
            com.apple.android.music.common.r.h0(r0)
            Z6.f r14 = r13.f41694a
            if (r14 == 0) goto L295
            int r14 = r14.getItemCount()
            if (r14 >= r1) goto L269
            goto L295
        L269:
            F9.a$b r14 = new F9.a$b
            r14.<init>()
            long r4 = r13.f59088U
            r14.f4111b = r11
            r14.f4113d = r4
            r14.f4114e = r1
            boolean r1 = r13.f59090W
            r14.f4110a = r1
            F9.a r1 = new F9.a
            r1.<init>(r14)
            com.apple.android.music.common.activity.BaseActivity r4 = r13.K()
            com.apple.android.music.player.L0 r13 = com.apple.android.music.player.L0.f45981a
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.player.L0 r13 = com.apple.android.music.player.L0.f45981a
            r13.getClass()
            r3 = r1
            r1 = r2
            r2 = 0
            r5 = 0
            com.apple.android.music.player.L0.A(r0, r1, r2, r3, r4, r5)
            return
        L295:
            com.apple.android.music.common.activity.BaseActivity r13 = r13.K()
            android.util.Pair[] r14 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.u(r0, r13, r14)
            return
        L29f:
            r1 = r2
            int r2 = r0.getContentType()
            r3 = 30
            if (r2 != r3) goto L2b8
            r13.K()
            com.apple.android.music.common.r.h0(r0)
            com.apple.android.music.common.activity.BaseActivity r13 = r13.K()
            android.util.Pair[] r14 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.u(r0, r13, r14)
            return
        L2b8:
            int r2 = r0.getContentType()
            r3 = 33
            if (r2 != r3) goto L2e1
            boolean r14 = r13 instanceof h9.a
            if (r14 != 0) goto L2d7
            com.apple.android.music.common.activity.BaseActivity r14 = r13.K()
            java.util.ArrayList r2 = r13.L(r1, r0)
            java.lang.String r3 = r0.getId()
            r5 = 0
            r1 = r0
            r0 = r14
            com.apple.android.music.metrics.b.D(r0, r1, r2, r3, r4, r5)
            r0 = r1
        L2d7:
            com.apple.android.music.common.activity.BaseActivity r14 = r13.K()
            boolean r1 = r13.f59093Z
            r13.g0(r0, r14, r1, r15)
            return
        L2e1:
            int r2 = r0.getContentType()
            if (r2 != r11) goto L309
            boolean r14 = r13 instanceof h9.a
            if (r14 != 0) goto L2fe
            com.apple.android.music.common.activity.BaseActivity r14 = r13.K()
            java.util.ArrayList r2 = r13.L(r1, r0)
            java.lang.String r3 = r0.getId()
            r5 = 0
            r1 = r0
            r0 = r14
            com.apple.android.music.metrics.b.D(r0, r1, r2, r3, r4, r5)
            r0 = r1
        L2fe:
            r14 = r0
            com.apple.android.music.model.BaseShow r14 = (com.apple.android.music.model.BaseShow) r14
            com.apple.android.music.common.activity.BaseActivity r0 = r13.K()
            r13.f0(r14, r0, r15)
            return
        L309:
            int r2 = r0.getContentType()
            if (r2 != r5) goto L323
            boolean r2 = r13.f59087T
            if (r2 == 0) goto L323
            r13.K()
            com.apple.android.music.common.r.h0(r0)
            com.apple.android.music.common.activity.BaseActivity r13 = r13.K()
            android.util.Pair[] r14 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.u(r0, r13, r14)
            return
        L323:
            int r2 = r0.getContentType()
            r3 = 4
            if (r2 != r3) goto L33c
            com.apple.android.music.library.model.LibrarySections r2 = r13.f59095b0
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r2 != r3) goto L33c
            r7 = 0
            r3 = 1
            r5 = 0
            r4 = r14
            r6 = r15
            r2 = r1
            r1 = r0
            r0 = r13
            r0.W(r1, r2, r3, r4, r5, r6, r7)
            return
        L33c:
            r2 = r1
            r1 = r0
            r13.a0(r1, r15, r2, r8)
            return
    }

    public final void z0(boolean r19) {
            r18 = this;
            r0 = r18
            Z6.f r1 = r0.f41694a
            boolean r2 = r1 instanceof p120f9.b
            if (r2 == 0) goto Le8
            f9.b r1 = (p120f9.b) r1
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r1.f58025e
            if (r2 == 0) goto Le8
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Le8
            int r2 = r1.l
            r3 = 3
            if (r2 == r3) goto L71
            r3 = 5
            if (r2 == r3) goto L71
            r3 = 6
            if (r2 == r3) goto L71
            r3 = 7
            if (r2 == r3) goto L71
            r3 = 8
            if (r2 == r3) goto L71
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r1.f58025e
            int r3 = r2.size()
            r4 = 0
            java.util.List r7 = r2.subList(r4, r3)
            f9.d r5 = new f9.d
            android.content.Context r6 = r1.f58028h
            java.lang.String r10 = r1.f58031x
            int r11 = r1.l
            r8 = 0
            r9 = 1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            if (r19 == 0) goto L63
            com.apple.android.music.model.CollectionItemView r9 = r5.getItemAtIndex(r4)
            com.apple.android.music.common.activity.BaseActivity r12 = r0.K()
            android.util.Pair[] r15 = new android.util.Pair[r4]
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            java.lang.String r0 = "startItem"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r12, r0)
            r13 = 0
            r17 = 352(0x160, float:4.93E-43)
            r10 = 1
            r11 = 0
            r14 = 0
            r16 = 0
            r8 = r5
            com.apple.android.music.player.L0.y(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        L63:
            com.apple.android.music.model.CollectionItemView r1 = r5.getItemAtIndex(r4)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.util.Pair[] r2 = new android.util.Pair[r4]
            com.apple.android.music.player.L0.w(r5, r1, r0, r2)
            return
        L71:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f58025e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L7c:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r1.next()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r3 == 0) goto L7c
            java.lang.Long r4 = r3.getPersistentId()
            if (r4 == 0) goto L7c
            long r4 = r4.longValue()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L7c
            int r4 = r3.getContentType()
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = F9.o.w(r4)
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            java.lang.Long r3 = r3.getPersistentId()
            long r6 = r3.longValue()
            M6.d r3 = new M6.d
            r3.<init>(r4, r5, r6)
            r2.add(r3)
            goto L7c
        Lb5:
            F9.a$b r1 = new F9.a$b
            r1.<init>()
            r3 = 1
            r1.f4114e = r3
            int r3 = r0.f59089V
            long r4 = r0.f59088U
            r1.f4111b = r3
            r1.f4113d = r4
            boolean r3 = r0.f59090W
            r1.f4110a = r3
            int r3 = r0.y0()
            r1.f4112c = r3
            r1.f4115f = r2
            F9.a r2 = new F9.a
            r2.<init>(r1)
            r1 = 0
            if (r19 == 0) goto Le1
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.player.L0.L(r2, r0, r1)
            return
        Le1:
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.player.L0.z(r2, r0, r1)
        Le8:
            return
    }
}
