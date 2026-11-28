package p031b7;

/* JADX INFO: renamed from: b7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3064b implements com.apple.android.music.playback.BrowserMediaProvider, com.apple.android.music.playback.PlaybackMediaIdHandler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.LinkedHashMap f35243g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.LinkedHashMap f35244h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.MediaPlaybackService f35245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f35246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f35247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f35248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f35249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p031b7.H f35250f;

    /* JADX INFO: renamed from: b7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final java.lang.String a(java.util.ArrayList r7) {
                r0 = 1
                java.util.LinkedHashMap r1 = p031b7.C3064b.f35243g
                int r1 = r7.size()
                r2 = 2
                if (r1 >= r2) goto Lc
                r7 = 0
                return r7
            Lc:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                int r2 = r7.size()
                int r2 = r2 - r0
                r3 = r0
            L17:
                if (r3 >= r2) goto L95
                java.lang.Object r4 = r7.get(r3)
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L93
                java.lang.String r5 = "radio"
                boolean r6 = r5.equals(r4)
                if (r6 == 0) goto L2d
                r1.append(r5)
                goto L93
            L2d:
                java.lang.String r5 = "home"
                boolean r6 = r5.equals(r4)
                if (r6 == 0) goto L39
                r1.append(r5)
                goto L93
            L39:
                java.lang.String r5 = "library"
                boolean r6 = r5.equals(r4)
                if (r6 == 0) goto L45
                r1.append(r5)
                goto L93
            L45:
                java.lang.String r5 = "playlists"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L53
                java.lang.String r4 = " / playlists"
                r1.append(r4)
                goto L93
            L53:
                java.lang.String r5 = "albums"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L61
                java.lang.String r4 = " / albums"
                r1.append(r4)
                goto L93
            L61:
                java.lang.String r5 = "artists"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L6f
                java.lang.String r4 = " / artists"
                r1.append(r4)
                goto L93
            L6f:
                java.lang.String r5 = "songs"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L7d
                java.lang.String r4 = " / songs"
                r1.append(r4)
                goto L93
            L7d:
                java.lang.String r5 = "downloaded_music"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L8b
                java.lang.String r4 = " / downloaded_music"
                r1.append(r4)
                goto L93
            L8b:
                java.lang.String r5 = " / "
                r1.append(r5)
                r1.append(r4)
            L93:
                int r3 = r3 + r0
                goto L17
            L95:
                java.lang.String r7 = r1.toString()
                return r7
        }

        public static M6.d b(java.lang.String r2, java.lang.String r3) {
                java.lang.String r0 = "cloudId"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = r3.hashCode()
                r1 = -1512033310(0xffffffffa5e033e2, float:-3.8892963E-16)
                if (r0 == r1) goto L3b
                r1 = -146831744(0xfffffffff73f8680, float:-3.8845964E33)
                if (r0 == r1) goto L2c
                r1 = 191081669(0xb63acc5, float:4.3848587E-32)
                if (r0 != r1) goto L4a
                java.lang.String r0 = "non_catalog_library_playlists"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L4a
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d r2 = M6.d.b(r3, r2)
                return r2
            L2c:
                java.lang.String r0 = "non_catalog_library_albums"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L4a
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
                M6.d r2 = M6.d.b(r3, r2)
                return r2
            L3b:
                java.lang.String r0 = "non_catalog_library_songs"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L4a
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
                M6.d r2 = M6.d.b(r3, r2)
                return r2
            L4a:
                java.lang.Exception r2 = new java.lang.Exception
                java.lang.String r0 = "is not supported!"
                java.lang.String r3 = r3.concat(r0)
                r2.<init>(r3)
                throw r2
        }

        public static java.lang.String c(java.lang.String r3) {
                r0 = 0
                java.lang.String r1 = "/"
                boolean r0 = Gj.A.F(r3, r1, r0)
                java.lang.String r2 = "_"
                if (r0 == 0) goto Lf
                java.lang.String r3 = Gj.w.B(r3, r1, r2)
            Lf:
                java.lang.String r0 = " "
                java.lang.String r3 = Gj.w.B(r3, r0, r2)
                return r3
        }
    }

    /* JADX INFO: renamed from: b7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.androidauto.AndroidAutoMediaProvider", f = "AndroidAutoMediaProvider.kt", l = {78, 81, 84, 87, 90}, m = "provideChildrenForTabs")
    public static final class C0418b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f35251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p031b7.C3064b f35252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f35253c;

        public C0418b(p031b7.C3064b r1, kotlin.coroutines.Continuation<? super p031b7.C3064b.C0418b> r2) {
                r0 = this;
                r0.f35252b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f35251a = r2
                int r2 = r1.f35253c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f35253c = r2
                java.util.LinkedHashMap r2 = p031b7.C3064b.f35243g
                b7.b r2 = r1.f35252b
                r0 = 0
                java.lang.Object r1 = r2.a(r0, r1)
                return r1
        }
    }

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            p031b7.C3064b.f35243g = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            p031b7.C3064b.f35244h = r0
            return
    }

    public C3064b(com.apple.android.music.player.MediaPlaybackService r3) {
            r2 = this;
            r2.<init>()
            r2.f35245a = r3
            b7.a r0 = new b7.a
            r1 = 0
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f35246b = r0
            Ck.h0 r0 = new Ck.h0
            r1 = 2
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f35247c = r0
            Q9.f r0 = new Q9.f
            r1 = 1
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f35248d = r0
            Rb.i r0 = new Rb.i
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f35249e = r0
            b7.H r1 = new b7.H
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            r1.<init>(r3, r0)
            r2.f35250f = r1
            return
    }

    public final java.lang.Object a(java.util.List<java.lang.String> r13, kotlin.coroutines.Continuation<? super java.util.List<p509z3.C7059w>> r14) {
            r12 = this;
            boolean r0 = r14 instanceof p031b7.C3064b.C0418b
            if (r0 == 0) goto L13
            r0 = r14
            b7.b$b r0 = (p031b7.C3064b.C0418b) r0
            int r1 = r0.f35253c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35253c = r1
            goto L18
        L13:
            b7.b$b r0 = new b7.b$b
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f35251a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35253c
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 1
            r7 = 2
            if (r2 == 0) goto L4f
            if (r2 == r6) goto L4b
            if (r2 == r7) goto L46
            if (r2 == r5) goto L41
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            p020ai.r.b(r14)
            goto L111
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3c:
            p020ai.r.b(r14)
            goto Lf6
        L41:
            p020ai.r.b(r14)
            goto Ld9
        L46:
            p020ai.r.b(r14)
            goto Lbe
        L4b:
            p020ai.r.b(r14)
            goto L9f
        L4f:
            p020ai.r.b(r14)
            boolean r14 = r13.isEmpty()
            bi.x r2 = p042bi.x.f36258a
            if (r14 == 0) goto L5b
            return r2
        L5b:
            java.lang.Object r14 = r13.get(r6)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r8 = p042bi.v.l0(r13)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            Gj.n r9 = new Gj.n
            java.lang.String r10 = "-"
            r9.<init>(r10)
            java.util.List r8 = r9.h(r7, r8)
            java.util.Collection r8 = (java.util.Collection) r8
            r9 = 0
            java.lang.String[] r10 = new java.lang.String[r9]
            java.lang.Object[] r8 = r8.toArray(r10)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r10 = r8.length
            ai.t r11 = r12.f35247c
            if (r10 != r7) goto La4
            b7.H r10 = r12.f35250f
            r8 = r8[r9]
            r10.getClass()
            boolean r8 = p031b7.H.k(r8)
            if (r8 == 0) goto La4
            java.lang.Object r12 = r11.getValue()
            b7.B r12 = (p031b7.B) r12
            r0.f35253c = r6
            java.lang.Object r14 = r12.q(r13, r0)
            if (r14 != r1) goto L9f
            goto L110
        L9f:
            r2 = r14
            java.util.List r2 = (java.util.List) r2
            goto L114
        La4:
            java.lang.String r6 = "recently_played"
            boolean r6 = kotlin.jvm.internal.l.c(r14, r6)
            ai.t r8 = r12.f35248d
            if (r6 == 0) goto Lc2
            java.lang.Object r12 = r8.getValue()
            b7.i r12 = (p031b7.C3071i) r12
            r0.f35253c = r7
            r14 = 0
            java.io.Serializable r14 = r12.c(r0, r14, r13)
            if (r14 != r1) goto Lbe
            goto L110
        Lbe:
            r2 = r14
            java.util.List r2 = (java.util.List) r2
            goto L114
        Lc2:
            java.lang.String r6 = "home"
            boolean r6 = kotlin.jvm.internal.l.c(r14, r6)
            if (r6 == 0) goto Ldd
            java.lang.Object r12 = r8.getValue()
            b7.i r12 = (p031b7.C3071i) r12
            r0.f35253c = r5
            java.lang.Object r14 = r12.f(r7, r0, r13)
            if (r14 != r1) goto Ld9
            goto L110
        Ld9:
            r2 = r14
            java.util.List r2 = (java.util.List) r2
            goto L114
        Ldd:
            java.lang.String r5 = "radio"
            boolean r5 = kotlin.jvm.internal.l.c(r14, r5)
            if (r5 == 0) goto Lfa
            ai.t r12 = r12.f35246b
            java.lang.Object r12 = r12.getValue()
            b7.Y r12 = (p031b7.Y) r12
            r0.f35253c = r4
            java.lang.Object r14 = r12.n(r7, r0, r13)
            if (r14 != r1) goto Lf6
            goto L110
        Lf6:
            r2 = r14
            java.util.List r2 = (java.util.List) r2
            goto L114
        Lfa:
            java.lang.String r12 = "library"
            boolean r12 = kotlin.jvm.internal.l.c(r14, r12)
            if (r12 == 0) goto L114
            java.lang.Object r12 = r11.getValue()
            b7.B r12 = (p031b7.B) r12
            r0.f35253c = r3
            java.lang.Object r14 = r12.k(r7, r0, r13)
            if (r14 != r1) goto L111
        L110:
            return r1
        L111:
            r2 = r14
            java.util.List r2 = (java.util.List) r2
        L114:
            r2.size()
            return r2
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public final boolean canProvideMediaForParentId(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "parentId"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            java.lang.String r0 = "__AUTO_ROOT__"
            boolean r1 = Gj.w.E(r2, r0, r1)
            return r1
    }

    @Override // com.apple.android.music.playback.PlaybackMediaIdHandler
    public final java.lang.Object createProviderForMediaId(java.lang.String r12, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r13) {
            r11 = this;
            int r0 = r12.length()
            r1 = 0
            if (r0 != 0) goto L9
            goto L139
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r2 = "/"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r3 = 6
            java.util.List r12 = Gj.A.a0(r12, r2, r3)
            java.util.Collection r12 = (java.util.Collection) r12
            r2 = 0
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r12 = r12.toArray(r3)
            java.lang.String[] r12 = (java.lang.String[]) r12
            int r3 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r3)
            java.util.List r12 = p042bi.o.t(r12)
            java.util.Collection r12 = (java.util.Collection) r12
            r0.<init>(r12)
            boolean r12 = r0.isEmpty()
            if (r12 != 0) goto L139
            int r12 = r0.size()
            r3 = 2
            if (r12 >= r3) goto L3e
            goto L139
        L3e:
            java.util.List r12 = p042bi.v.W(r0)
            java.lang.Object r12 = p042bi.v.l0(r12)
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            Gj.n r4 = new Gj.n
            java.lang.String r5 = "-"
            r4.<init>(r5)
            java.util.List r12 = r4.h(r3, r12)
            java.util.Collection r12 = (java.util.Collection) r12
            java.lang.String[] r4 = new java.lang.String[r2]
            java.lang.Object[] r12 = r12.toArray(r4)
            int r12 = r12.length
            r4 = 1
            if (r12 != r3) goto L60
            r2 = r4
        L60:
            java.lang.String r12 = "offline_content"
            boolean r12 = r0.contains(r12)
            java.lang.Object r5 = r0.get(r4)
            java.lang.String r6 = "library"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L8c
            java.lang.Object r5 = r0.get(r4)
            java.lang.String r6 = "home"
            boolean r5 = r6.equals(r5)
            java.lang.String r7 = "recently_played"
            if (r5 == 0) goto L8f
            java.lang.Object r5 = r0.get(r3)
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L8f
            if (r2 == 0) goto L8f
        L8c:
            r10 = r13
            goto L122
        L8f:
            java.lang.Object r12 = r0.get(r4)
            java.lang.String r2 = "radio"
            boolean r12 = r2.equals(r12)
            if (r12 == 0) goto Lb2
            ai.t r11 = r11.f35246b
            java.lang.Object r11 = r11.getValue()
            b7.Y r11 = (p031b7.Y) r11
            java.lang.Object r12 = J3.C1330c.b(r4, r0)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r0 = p031b7.C3064b.a.a(r0)
            java.io.Serializable r11 = r11.c(r12, r0, r13)
            return r11
        Lb2:
            java.lang.Object r12 = r0.get(r4)
            boolean r12 = r6.equals(r12)
            if (r12 != 0) goto Lc6
            java.lang.Object r12 = r0.get(r4)
            boolean r12 = r7.equals(r12)
            if (r12 == 0) goto L139
        Lc6:
            ai.t r11 = r11.f35248d
            java.lang.Object r11 = r11.getValue()
            r5 = r11
            b7.i r5 = (p031b7.C3071i) r5
            java.lang.Object r11 = J3.C1330c.b(r4, r0)
            r6 = r11
            java.lang.String r6 = (java.lang.String) r6
            int r11 = r0.size()
            if (r11 >= r3) goto Lde
        Ldc:
            r7 = r1
            goto Lfa
        Lde:
            java.util.LinkedHashMap r11 = p031b7.C3064b.f35243g
            if (r11 == 0) goto Ldc
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto Le9
            goto Ldc
        Le9:
            java.lang.Object r12 = J3.C1330c.b(r3, r0)
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto Ldc
            java.lang.Object r11 = r11.get(r12)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto Ldc
            r7 = r11
        Lfa:
            java.lang.String r8 = p031b7.C3064b.a.a(r0)
            int r11 = r0.size()
            if (r11 >= r3) goto L107
        L104:
            r10 = r13
            r9 = r1
            goto L11d
        L107:
            java.util.LinkedHashMap r11 = p031b7.C3064b.f35244h
            boolean r12 = r11.isEmpty()
            if (r12 != 0) goto L104
            java.lang.Object r12 = J3.C1330c.b(r4, r0)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r11.get(r12)
            r1 = r11
            java.lang.String r1 = (java.lang.String) r1
            goto L104
        L11d:
            java.io.Serializable r11 = r5.b(r6, r7, r8, r9, r10)
            return r11
        L122:
            ai.t r11 = r11.f35247c
            java.lang.Object r11 = r11.getValue()
            b7.B r11 = (p031b7.B) r11
            java.lang.Object r13 = J3.C1330c.b(r4, r0)
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r0 = p031b7.C3064b.a.a(r0)
            java.io.Serializable r11 = r11.e(r13, r0, r12, r10)
            return r11
        L139:
            return r1
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public final java.lang.Object provideMediaForParentId(java.lang.String r11, kotlin.coroutines.Continuation<? super java.util.List<p509z3.C7059w>> r12) {
            r10 = this;
            int r0 = r11.length()
            if (r0 != 0) goto L9
            bi.x r10 = p042bi.x.f36258a
            return r10
        L9:
            java.lang.String r0 = "/"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r3 = Gj.A.a0(r11, r0, r1)
            int r11 = r3.size()
            r0 = 1
            if (r11 != r0) goto L98
            r3.size()
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 3
            r11.<init>(r12)
            Qb.a r12 = Qb.a.f15781a
            r12.getClass()
            boolean r12 = Qb.a.h()
            com.apple.android.music.player.MediaPlaybackService r0 = r10.f35245a
            if (r12 == 0) goto L4d
            r12 = 2132018727(0x7f140627, float:1.9675769E38)
            java.lang.String r5 = r0.getString(r12)
            b7.H r12 = r10.f35250f
            r12.getClass()
            r2 = 0
            java.lang.String r4 = "home"
            r6 = 1
            r7 = 1
            r8 = 2131231607(0x7f080377, float:1.80793E38)
            r9 = 0
            z3.w r12 = p031b7.H.e(r2, r3, r4, r5, r6, r7, r8, r9)
            r11.add(r12)
        L4d:
            boolean r12 = A.b.g()
            if (r12 != 0) goto L59
            boolean r12 = Qb.a.k()
            if (r12 == 0) goto L75
        L59:
            r12 = 2132019277(0x7f14084d, float:1.9676884E38)
            java.lang.String r5 = r0.getString(r12)
            b7.H r12 = r10.f35250f
            r12.getClass()
            r2 = 0
            java.lang.String r4 = "radio"
            r6 = 2
            r7 = 1
            r8 = 2131232590(0x7f08074e, float:1.8081294E38)
            r9 = 0
            z3.w r12 = p031b7.H.e(r2, r3, r4, r5, r6, r7, r8, r9)
            r11.add(r12)
        L75:
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
            if (r12 == 0) goto L97
            r12 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r5 = r0.getString(r12)
            b7.H r10 = r10.f35250f
            r10.getClass()
            r2 = 0
            java.lang.String r4 = "library"
            r6 = 1
            r7 = 1
            r8 = 2131232589(0x7f08074d, float:1.8081292E38)
            r9 = 0
            z3.w r10 = p031b7.H.e(r2, r3, r4, r5, r6, r7, r8, r9)
            r11.add(r10)
        L97:
            return r11
        L98:
            java.lang.Object r10 = r10.a(r3, r12)
            return r10
    }

    @Override // com.apple.android.music.playback.PlaybackMediaIdHandler
    public final boolean supportsMediaId(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "mediaId"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            java.lang.String r0 = "__AUTO_ROOT__"
            boolean r1 = Gj.w.E(r2, r0, r1)
            return r1
    }
}
