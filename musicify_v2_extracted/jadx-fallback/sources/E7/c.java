package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3204c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<java.lang.String, java.lang.String> f3205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p338q8.W2 f3206b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f3207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f3208b;

        public a(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f3207a = r1
                r0.f3208b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof E7.c.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                E7.c$a r5 = (E7.c.a) r5
                java.lang.String r1 = r5.f3207a
                java.lang.String r3 = r4.f3207a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f3208b
                java.lang.String r5 = r5.f3208b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                r0 = 0
                java.lang.String r1 = r2.f3207a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r2.f3208b
                if (r2 != 0) goto L12
                goto L16
            L12:
                int r0 = r2.hashCode()
            L16:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ArtworkBgColors(motion="
                r0.<init>(r1)
                java.lang.String r1 = r2.f3207a
                r0.append(r1)
                java.lang.String r1 = ", static="
                r0.append(r1)
                java.lang.String r2 = r2.f3208b
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<E7.c.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ E7.c.b[] $VALUES = null;
        public static final E7.c.b CATALOG = null;
        public static final E7.c.b LIBRARY = null;

        static {
                E7.c$b r0 = new E7.c$b
                java.lang.String r1 = "LIBRARY"
                r2 = 0
                r0.<init>(r1, r2)
                E7.c.b.LIBRARY = r0
                E7.c$b r1 = new E7.c$b
                java.lang.String r2 = "CATALOG"
                r3 = 1
                r1.<init>(r2, r3)
                E7.c.b.CATALOG = r1
                E7.c$b[] r0 = new E7.c.b[]{r0, r1}
                E7.c.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                E7.c.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static E7.c.b valueOf(java.lang.String r1) {
                java.lang.Class<E7.c$b> r0 = E7.c.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                E7.c$b r1 = (E7.c.b) r1
                return r1
        }

        public static E7.c.b[] values() {
                E7.c$b[] r0 = E7.c.b.$VALUES
                java.lang.Object r0 = r0.clone()
                E7.c$b[] r0 = (E7.c.b[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: E7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0035c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f3209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E7.c.b f3210b;

        public C0035c(java.lang.String r2, E7.c.b r3) {
                r1 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f3209a = r2
                r1.f3210b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof E7.c.C0035c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                E7.c$c r5 = (E7.c.C0035c) r5
                java.lang.String r1 = r5.f3209a
                java.lang.String r3 = r4.f3209a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                E7.c$b r4 = r4.f3210b
                E7.c$b r5 = r5.f3210b
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f3209a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                int r0 = r0 * 31
                E7.c$b r1 = r1.f3210b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ResolvedAsset(url="
                r0.<init>(r1)
                java.lang.String r1 = r2.f3209a
                r0.append(r1)
                java.lang.String r1 = ", source="
                r0.append(r1)
                E7.c$b r2 = r2.f3210b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public c(java.lang.Object r2) {
            r1 = this;
            E7.b r2 = new E7.b
            r0 = 0
            r2.<init>(r0)
            r1.<init>()
            r1.f3205a = r2
            q8.W2 r2 = new q8.W2
            r2.<init>()
            r1.f3206b = r2
            return
    }

    public static boolean a(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            r0 = 0
            if (r4 == 0) goto L3c
            java.util.Map r4 = r4.getAllArtworkTokens()
            if (r4 != 0) goto Le
            goto L3c
        Le:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            java.lang.Object r1 = r4.get(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 1
            if (r1 == 0) goto L22
            int r1 = r1.length()
            if (r1 != 0) goto L20
            goto L22
        L20:
            r1 = r0
            goto L23
        L22:
            r1 = r2
        L23:
            com.apple.android.music.model.ArtworkVariantType r3 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.Object r4 = r4.get(r3)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            if (r4 == 0) goto L36
            int r4 = r4.length()
            if (r4 != 0) goto L34
            goto L36
        L34:
            r4 = r0
            goto L37
        L36:
            r4 = r2
        L37:
            if (r1 == 0) goto L3b
            if (r4 != 0) goto L3c
        L3b:
            return r2
        L3c:
            return r0
    }

    public static E7.c.a c(com.apple.android.music.mediaapi.models.MediaEntity r7, boolean r8, com.apple.android.music.mediaapi.models.internals.EditorialVideo r9) {
            r0 = 0
            com.apple.android.music.model.CollectionItemView r1 = r7.toCollectionItemView(r0)
            if (r1 == 0) goto L12
            com.apple.android.music.model.ArtworkVariantsInfo r2 = r1.getArtworkVariantsInfo()
            if (r2 == 0) goto L12
            com.apple.android.music.model.ArtworkVariants r2 = r2.getArtworkContentMap()
            goto L13
        L12:
            r2 = r0
        L13:
            if (r1 == 0) goto L26
            com.apple.android.music.model.CoverArtworkRecipe r3 = r1.getCoverArtworkRecipe()
            if (r3 == 0) goto L26
            com.apple.android.music.model.ColorInfo r3 = r3.getColorInfo()
            if (r3 == 0) goto L26
            java.lang.String r3 = r3.getColor4()
            goto L27
        L26:
            r3 = r0
        L27:
            if (r2 == 0) goto L49
            if (r8 == 0) goto L3c
            com.apple.android.music.model.ArtworkVariant r4 = r2.getStaticSquare()
            if (r4 == 0) goto L49
            com.apple.android.music.model.JoeColor r4 = r4.getJoeColor()
            if (r4 == 0) goto L49
        L37:
            java.lang.String r4 = r4.getBgColor()
            goto L4a
        L3c:
            com.apple.android.music.model.ArtworkVariant r4 = r2.getStatic3x4()
            if (r4 == 0) goto L49
            com.apple.android.music.model.JoeColor r4 = r4.getJoeColor()
            if (r4 == 0) goto L49
            goto L37
        L49:
            r4 = r0
        L4a:
            if (r2 == 0) goto L6c
            if (r8 == 0) goto L5f
            com.apple.android.music.model.ArtworkVariant r5 = r2.getMotionSquare()
            if (r5 == 0) goto L6c
            com.apple.android.music.model.JoeColor r5 = r5.getJoeColor()
            if (r5 == 0) goto L6c
        L5a:
            java.lang.String r5 = r5.getBgColor()
            goto L6d
        L5f:
            com.apple.android.music.model.ArtworkVariant r5 = r2.getMotion3x4()
            if (r5 == 0) goto L6c
            com.apple.android.music.model.JoeColor r5 = r5.getJoeColor()
            if (r5 == 0) goto L6c
            goto L5a
        L6c:
            r5 = r0
        L6d:
            if (r2 == 0) goto L74
            java.lang.String r1 = r1.getArtworkBGColor()
            goto L75
        L74:
            r1 = r0
        L75:
            r2 = 1
            if (r4 != 0) goto L96
            if (r1 != 0) goto L94
            if (r3 != 0) goto L92
            if (r8 == 0) goto L81
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r6 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            goto L83
        L81:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r6 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
        L83:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r6 = r6.getFallbackArt()
            java.lang.String r6 = r7.getEditorialArtworkBGColor(r6, r2)
            if (r6 != 0) goto L97
            java.lang.String r6 = r7.getArtworkBGColor()
            goto L97
        L92:
            r6 = r3
            goto L97
        L94:
            r6 = r1
            goto L97
        L96:
            r6 = r4
        L97:
            if (r5 != 0) goto Lc3
            if (r4 != 0) goto Lc1
            if (r1 != 0) goto Lbf
            if (r3 != 0) goto Lc4
            if (r9 == 0) goto La5
            java.lang.String r0 = r9.getPreviewFrameArtworkBGColor()
        La5:
            if (r0 != 0) goto Lbd
            if (r8 == 0) goto Lac
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r8 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            goto Lae
        Lac:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r8 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
        Lae:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r8 = r8.getFallbackArt()
            java.lang.String r3 = r7.getEditorialArtworkBGColor(r8, r2)
            if (r3 != 0) goto Lc4
            java.lang.String r3 = r7.getArtworkBGColor()
            goto Lc4
        Lbd:
            r3 = r0
            goto Lc4
        Lbf:
            r3 = r1
            goto Lc4
        Lc1:
            r3 = r4
            goto Lc4
        Lc3:
            r3 = r5
        Lc4:
            E7.c$a r7 = new E7.c$a
            r7.<init>(r3, r6)
            return r7
    }

    public static boolean e(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 != 0) goto L15
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r0 != 0) goto L15
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L13
            boolean r1 = r1.isUserCreatedPlaylist()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    public final java.lang.Object b(com.apple.android.music.mediaapi.models.MediaEntity r5, com.apple.android.music.model.ArtworkVariantType r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof E7.d
            if (r0 == 0) goto L13
            r0 = r7
            E7.d r0 = (E7.d) r0
            int r1 = r0.f3214d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3214d = r1
            goto L18
        L13:
            E7.d r0 = new E7.d
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f3212b
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f3214d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.apple.android.music.model.ArtworkVariantType r6 = r0.f3211a
            p020ai.r.b(r4)
            goto L65
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            r4 = 0
            com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r4)
            if (r5 != 0) goto L3e
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3e:
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r3 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r3.<init>(r5, r1, r2)
            com.apple.android.music.common.N r5 = com.apple.android.music.common.N.INSTANCE
            r5.x(r3, r6)
            Xj.c r5 = Nj.Y.f13596a
            Oj.e r5 = Uj.q.f22955a
            Oj.e r5 = r5.z0()
            E7.e r3 = new E7.e
            r3.<init>(r1, r4)
            r0.f3211a = r6
            r0.f3214d = r2
            java.lang.Object r4 = Nj.C1699g.f(r5, r3, r0)
            if (r4 != r7) goto L65
            return r7
        L65:
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 != 0) goto L6c
            java.util.Objects.toString(r6)
        L6c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final E7.c.C0035c d(com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, com.apple.android.music.mediaapi.models.internals.EditorialVideo r6, boolean r7) {
            r3 = this;
            boolean r0 = e(r4)
            r1 = 0
            if (r0 == 0) goto L49
            if (r5 == 0) goto Lc
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            goto Le
        Lc:
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.MOTION
        Le:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L21
            java.util.Map r0 = r0.getAllArtworkTokens()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            goto L22
        L21:
            r0 = r1
        L22:
            java.lang.Long r4 = r4.getPersistentId()
            if (r0 == 0) goto L49
            int r2 = r0.length()
            if (r2 != 0) goto L2f
            goto L49
        L2f:
            if (r4 == 0) goto L49
            long r6 = r4.longValue()
            java.lang.String r4 = com.apple.android.music.common.N.q(r6, r0, r5)
            oi.l<java.lang.String, java.lang.String> r3 = r3.f3205a
            java.lang.Object r3 = r3.invoke(r4)
            java.lang.String r3 = (java.lang.String) r3
            E7.c$c r4 = new E7.c$c
            E7.c$b r5 = E7.c.b.LIBRARY
            r4.<init>(r3, r5)
            return r4
        L49:
            if (r7 != 0) goto L53
            E7.c$c r3 = new E7.c$c
            E7.c$b r4 = E7.c.b.CATALOG
            r3.<init>(r1, r4)
            return r3
        L53:
            if (r6 == 0) goto L59
            java.lang.String r1 = r6.getHlsVideoUrl()
        L59:
            E7.c$c r3 = new E7.c$c
            E7.c$b r4 = E7.c.b.CATALOG
            r3.<init>(r1, r4)
            return r3
    }
}
