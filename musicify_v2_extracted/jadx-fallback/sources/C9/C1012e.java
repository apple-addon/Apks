package C9;

/* JADX INFO: renamed from: C9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1012e {

    /* JADX INFO: renamed from: C9.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1993a = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                C9.C1012e.a.f1993a = r0
                return
        }
    }

    public static final com.apple.android.music.mediaapi.models.Recommendation a(com.apple.android.medialibrary.results.l r3, p515z9.e r4) {
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            r1 = 0
            r2 = 20
            r0.<init>(r1, r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = C9.G.q(r3, r0)
            com.apple.android.music.mediaapi.models.Recommendation r0 = new com.apple.android.music.mediaapi.models.Recommendation
            java.lang.String r1 = "offline"
            r0.<init>(r4, r3, r1)
            return r0
    }

    public static final N6.f b() {
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            r1 = 1
            r0.f13183h = r1
            N6.g$a r1 = N6.g.a.Downloaded
            r0.f13178c = r1
            r1 = 0
            r0.f13181f = r1
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.c(r1)
            N6.l$a r1 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r2 = N6.l.b.DESCENDING_ORDER
            N6.l r3 = new N6.l
            r3.<init>(r1, r2)
            r0.f13176a = r3
            N6.f r1 = new N6.f
            r1.<init>(r0)
            return r1
    }

    public static final N6.f c() {
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$a r1 = N6.g.a.Downloaded
            r0.f13178c = r1
            r1 = 1
            r0.f13183h = r1
            r0.f13181f = r1
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.c(r1)
            N6.l$a r1 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r2 = N6.l.b.DESCENDING_ORDER
            N6.l r3 = new N6.l
            r3.<init>(r1, r2)
            r0.f13176a = r3
            N6.f r1 = new N6.f
            r1.<init>(r0)
            return r1
    }

    public static final Nj.O d(Nj.G r3, java.util.List r4) {
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "itemInfo"
            kotlin.jvm.internal.l.g(r4, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            C9.f r1 = new C9.f
            r2 = 0
            r1.<init>(r4, r2)
            r4 = 2
            Nj.O r3 = Nj.C1699g.a(r3, r0, r2, r1, r4)
            return r3
    }

    public static final N6.a e(int r2) {
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.g$a r1 = N6.g.a.Downloaded
            r0.f13138o = r1
            r1 = 1
            r0.f13183h = r1
            r0.f13181f = r1
            r0.f13184i = r2
            N6.a$a r2 = N6.a.EnumC0127a.ALBUM
            r0.d(r2)
            N6.a$a r2 = N6.a.EnumC0127a.COMPILATION
            r0.b(r2)
            N6.g r2 = r0.a()
            N6.a r2 = (N6.a) r2
            return r2
    }

    public static final java.lang.Object f(M6.d r10, N6.g r11, boolean r12, p150gi.c r13) {
            boolean r0 = r13 instanceof C9.C1014g
            if (r0 == 0) goto L13
            r0 = r13
            C9.g r0 = (C9.C1014g) r0
            int r1 = r0.f1998c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1998c = r1
            goto L18
        L13:
            C9.g r0 = new C9.g
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f1997b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1998c
            r3 = 2
            java.lang.String r4 = "toSuspendable(...)"
            r5 = 3
            r6 = 4
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L4c
            if (r2 == r7) goto L45
            if (r2 == r3) goto L3e
            if (r2 != r5) goto L36
            boolean r12 = r0.f1996a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L33
            goto L94
        L33:
            r10 = move-exception
            goto Lf4
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3e:
            boolean r12 = r0.f1996a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L33
            goto Lb9
        L45:
            boolean r12 = r0.f1996a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L33
            goto Lde
        L4c:
            p020ai.r.b(r13)
            com.apple.android.medialibrary.library.MediaLibrary r13 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L33
            if (r13 == 0) goto Lfb
            com.apple.android.medialibrary.library.a r13 = (com.apple.android.medialibrary.library.a) r13     // Catch: java.lang.Exception -> L33
            boolean r2 = r13.r()     // Catch: java.lang.Exception -> L33
            if (r2 != r7) goto Lfb
            if (r10 == 0) goto L65
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = r10.c()     // Catch: java.lang.Exception -> L33
            if (r2 != 0) goto L67
        L65:
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown     // Catch: java.lang.Exception -> L33
        L67:
            int[] r9 = C9.C1012e.a.f1993a     // Catch: java.lang.Exception -> L33
            int r2 = r2.ordinal()     // Catch: java.lang.Exception -> L33
            r2 = r9[r2]     // Catch: java.lang.Exception -> L33
            if (r2 == r5) goto Lcf
            if (r2 == r6) goto Lcf
            r7 = 5
            if (r2 == r7) goto Laa
            r3 = 6
            if (r2 == r3) goto L85
            if (r10 == 0) goto L80
            com.apple.android.medialibrary.library.MediaLibrary$e r10 = r10.c()     // Catch: java.lang.Exception -> L33
            goto L81
        L80:
            r10 = r8
        L81:
            java.util.Objects.toString(r10)     // Catch: java.lang.Exception -> L33
            return r8
        L85:
            zh.m r10 = r13.M(r10, r11)     // Catch: java.lang.Exception -> L33
            r0.f1996a = r12     // Catch: java.lang.Exception -> L33
            r0.f1998c = r5     // Catch: java.lang.Exception -> L33
            java.lang.Object r13 = p515z9.j.b(r10, r0)     // Catch: java.lang.Exception -> L33
            if (r13 != r1) goto L94
            goto Ldd
        L94:
            kotlin.jvm.internal.l.f(r13, r4)     // Catch: java.lang.Exception -> L33
            com.apple.android.medialibrary.results.l r13 = (com.apple.android.medialibrary.results.l) r13     // Catch: java.lang.Exception -> L33
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = C9.G.p(r13, r12, r8, r6)     // Catch: java.lang.Throwable -> La3
            if (r12 != 0) goto La2
            r13.release()     // Catch: java.lang.Exception -> L33
        La2:
            return r10
        La3:
            r10 = move-exception
            if (r12 != 0) goto La9
            r13.release()     // Catch: java.lang.Exception -> L33
        La9:
            throw r10     // Catch: java.lang.Exception -> L33
        Laa:
            zh.m r10 = r13.H(r10, r11)     // Catch: java.lang.Exception -> L33
            r0.f1996a = r12     // Catch: java.lang.Exception -> L33
            r0.f1998c = r3     // Catch: java.lang.Exception -> L33
            java.lang.Object r13 = p515z9.j.b(r10, r0)     // Catch: java.lang.Exception -> L33
            if (r13 != r1) goto Lb9
            goto Ldd
        Lb9:
            kotlin.jvm.internal.l.f(r13, r4)     // Catch: java.lang.Exception -> L33
            com.apple.android.medialibrary.results.l r13 = (com.apple.android.medialibrary.results.l) r13     // Catch: java.lang.Exception -> L33
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = C9.G.p(r13, r12, r8, r6)     // Catch: java.lang.Throwable -> Lc8
            if (r12 != 0) goto Lc7
            r13.release()     // Catch: java.lang.Exception -> L33
        Lc7:
            return r10
        Lc8:
            r10 = move-exception
            if (r12 != 0) goto Lce
            r13.release()     // Catch: java.lang.Exception -> L33
        Lce:
            throw r10     // Catch: java.lang.Exception -> L33
        Lcf:
            zh.m r10 = r13.t(r10, r11)     // Catch: java.lang.Exception -> L33
            r0.f1996a = r12     // Catch: java.lang.Exception -> L33
            r0.f1998c = r7     // Catch: java.lang.Exception -> L33
            java.lang.Object r13 = p515z9.j.b(r10, r0)     // Catch: java.lang.Exception -> L33
            if (r13 != r1) goto Lde
        Ldd:
            return r1
        Lde:
            kotlin.jvm.internal.l.f(r13, r4)     // Catch: java.lang.Exception -> L33
            com.apple.android.medialibrary.results.l r13 = (com.apple.android.medialibrary.results.l) r13     // Catch: java.lang.Exception -> L33
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = C9.G.p(r13, r12, r8, r6)     // Catch: java.lang.Throwable -> Led
            if (r12 != 0) goto Lec
            r13.release()     // Catch: java.lang.Exception -> L33
        Lec:
            return r10
        Led:
            r10 = move-exception
            if (r12 != 0) goto Lf3
            r13.release()     // Catch: java.lang.Exception -> L33
        Lf3:
            throw r10     // Catch: java.lang.Exception -> L33
        Lf4:
            boolean r11 = r10 instanceof java.util.concurrent.CancellationException
            if (r11 != 0) goto Lfc
            r10.printStackTrace()
        Lfb:
            return r8
        Lfc:
            throw r10
    }

    public static final java.lang.Object g(M6.d r8, N6.g r9, boolean r10, com.apple.android.music.mediaapi.repository.MediaApiPage r11, p150gi.c r12) {
            boolean r0 = r12 instanceof C9.h
            if (r0 == 0) goto L13
            r0 = r12
            C9.h r0 = (C9.h) r0
            int r1 = r0.f2002d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2002d = r1
            goto L18
        L13:
            C9.h r0 = new C9.h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f2001c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2002d
            java.lang.String r3 = "toSuspendable(...)"
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L44
            if (r2 == r6) goto L3c
            if (r2 != r4) goto L34
            boolean r10 = r0.f1999a
            com.apple.android.music.mediaapi.repository.MediaApiPage r11 = r0.f2000b
            p020ai.r.b(r12)     // Catch: java.lang.Exception -> L31
            goto L88
        L31:
            r8 = move-exception
            goto Lc5
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            boolean r10 = r0.f1999a
            com.apple.android.music.mediaapi.repository.MediaApiPage r11 = r0.f2000b
            p020ai.r.b(r12)     // Catch: java.lang.Exception -> L31
            goto Laf
        L44:
            p020ai.r.b(r12)
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L31
            if (r12 == 0) goto Lc9
            com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12     // Catch: java.lang.Exception -> L31
            boolean r2 = r12.r()     // Catch: java.lang.Exception -> L31
            if (r2 != r6) goto Lc9
            if (r8 == 0) goto L5d
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = r8.c()     // Catch: java.lang.Exception -> L31
            if (r2 != 0) goto L5f
        L5d:
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown     // Catch: java.lang.Exception -> L31
        L5f:
            int[] r7 = C9.C1012e.a.f1993a     // Catch: java.lang.Exception -> L31
            int r2 = r2.ordinal()     // Catch: java.lang.Exception -> L31
            r2 = r7[r2]     // Catch: java.lang.Exception -> L31
            if (r2 == r6) goto L9e
            if (r2 == r4) goto L77
            if (r8 == 0) goto L72
            com.apple.android.medialibrary.library.MediaLibrary$e r8 = r8.c()     // Catch: java.lang.Exception -> L31
            goto L73
        L72:
            r8 = r5
        L73:
            java.util.Objects.toString(r8)     // Catch: java.lang.Exception -> L31
            return r5
        L77:
            zh.m r8 = r12.e(r8, r9)     // Catch: java.lang.Exception -> L31
            r0.f2000b = r11     // Catch: java.lang.Exception -> L31
            r0.f1999a = r10     // Catch: java.lang.Exception -> L31
            r0.f2002d = r4     // Catch: java.lang.Exception -> L31
            java.lang.Object r12 = p515z9.j.b(r8, r0)     // Catch: java.lang.Exception -> L31
            if (r12 != r1) goto L88
            goto Lae
        L88:
            kotlin.jvm.internal.l.f(r12, r3)     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = C9.G.o(r12, r10, r11)     // Catch: java.lang.Throwable -> L97
            if (r10 != 0) goto L96
            r12.release()     // Catch: java.lang.Exception -> L31
        L96:
            return r8
        L97:
            r8 = move-exception
            if (r10 != 0) goto L9d
            r12.release()     // Catch: java.lang.Exception -> L31
        L9d:
            throw r8     // Catch: java.lang.Exception -> L31
        L9e:
            zh.m r8 = r12.d(r8, r9)     // Catch: java.lang.Exception -> L31
            r0.f2000b = r11     // Catch: java.lang.Exception -> L31
            r0.f1999a = r10     // Catch: java.lang.Exception -> L31
            r0.f2002d = r6     // Catch: java.lang.Exception -> L31
            java.lang.Object r12 = p515z9.j.b(r8, r0)     // Catch: java.lang.Exception -> L31
            if (r12 != r1) goto Laf
        Lae:
            return r1
        Laf:
            kotlin.jvm.internal.l.f(r12, r3)     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = C9.G.o(r12, r10, r11)     // Catch: java.lang.Throwable -> Lbe
            if (r10 != 0) goto Lbd
            r12.release()     // Catch: java.lang.Exception -> L31
        Lbd:
            return r8
        Lbe:
            r8 = move-exception
            if (r10 != 0) goto Lc4
            r12.release()     // Catch: java.lang.Exception -> L31
        Lc4:
            throw r8     // Catch: java.lang.Exception -> L31
        Lc5:
            boolean r9 = r8 instanceof java.util.concurrent.CancellationException
            if (r9 != 0) goto Lca
        Lc9:
            return r5
        Lca:
            throw r8
    }

    public static final java.lang.Object h(java.util.List r5, p150gi.c r6) {
            boolean r0 = r6 instanceof C9.i
            if (r0 == 0) goto L13
            r0 = r6
            C9.i r0 = (C9.i) r0
            int r1 = r0.f2004b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2004b = r1
            goto L18
        L13:
            C9.i r0 = new C9.i
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f2003a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2004b
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            p020ai.r.b(r6)
            goto L54
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L60
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r2 = r6.r()
            if (r2 != r4) goto L60
            zh.m r5 = r6.D(r5, r3)
            C9.d r6 = new C9.d
            r2 = 0
            r6.<init>(r2)
            r0.f2004b = r4
            java.lang.Object r6 = p515z9.j.c(r5, r6, r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6
            if (r6 != 0) goto L59
            goto L60
        L59:
            r5 = 4
            r0 = 0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r6, r0, r3, r5)
            return r5
        L60:
            return r3
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity i(com.apple.android.music.model.CollectionItemView r4) {
            r0 = 0
            if (r4 == 0) goto Lc
            int r1 = r4.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto Ld
        Lc:
            r1 = r0
        Ld:
            if (r1 != 0) goto L10
            goto L17
        L10:
            int r2 = r1.intValue()
            r3 = 1
            if (r2 == r3) goto L189
        L17:
            if (r1 != 0) goto L1a
            goto L24
        L1a:
            int r2 = r1.intValue()
            r3 = 36
            if (r2 != r3) goto L24
            goto L189
        L24:
            if (r1 != 0) goto L27
            goto L3b
        L27:
            int r2 = r1.intValue()
            r3 = 2
            if (r2 != r3) goto L3b
            com.apple.android.music.mediaapi.models.MusicVideo r0 = new com.apple.android.music.mediaapi.models.MusicVideo
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.MusicVideo"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.MusicVideo r4 = (com.apple.android.music.model.MusicVideo) r4
            r0.<init>(r4)
            return r0
        L3b:
            if (r1 != 0) goto L3e
            goto L53
        L3e:
            int r2 = r1.intValue()
            r3 = 27
            if (r2 != r3) goto L53
            com.apple.android.music.mediaapi.models.TvEpisode r0 = new com.apple.android.music.mediaapi.models.TvEpisode
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.TvEpisode"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.TvEpisode r4 = (com.apple.android.music.model.TvEpisode) r4
            r0.<init>(r4)
            return r0
        L53:
            if (r1 != 0) goto L56
            goto L6b
        L56:
            int r2 = r1.intValue()
            r3 = 30
            if (r2 != r3) goto L6b
            com.apple.android.music.mediaapi.models.Movie r0 = new com.apple.android.music.mediaapi.models.Movie
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Movie"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.Movie r4 = (com.apple.android.music.model.Movie) r4
            r0.<init>(r4)
            return r0
        L6b:
            if (r1 != 0) goto L6e
            goto L75
        L6e:
            int r2 = r1.intValue()
            r3 = 3
            if (r2 == r3) goto L17c
        L75:
            if (r1 != 0) goto L78
            goto L81
        L78:
            int r2 = r1.intValue()
            r3 = 5
            if (r2 != r3) goto L81
            goto L17c
        L81:
            if (r1 != 0) goto L84
            goto L99
        L84:
            int r2 = r1.intValue()
            r3 = 26
            if (r2 != r3) goto L99
            com.apple.android.music.mediaapi.models.TvSeason r0 = new com.apple.android.music.mediaapi.models.TvSeason
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.TvSeason"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.TvSeason r4 = (com.apple.android.music.model.TvSeason) r4
            r0.<init>(r4)
            return r0
        L99:
            if (r1 != 0) goto L9c
            goto Lb0
        L9c:
            int r2 = r1.intValue()
            r3 = 6
            if (r2 != r3) goto Lb0
            com.apple.android.music.mediaapi.models.Artist r0 = new com.apple.android.music.mediaapi.models.Artist
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.ArtistCollectionItem"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.ArtistCollectionItem r4 = (com.apple.android.music.model.ArtistCollectionItem) r4
            r0.<init>(r4)
            return r0
        Lb0:
            if (r1 != 0) goto Lb3
            goto Lc7
        Lb3:
            int r2 = r1.intValue()
            r3 = 4
            if (r2 != r3) goto Lc7
            com.apple.android.music.mediaapi.models.LibraryPlaylist r0 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.PlaylistCollectionItem"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.PlaylistCollectionItem r4 = (com.apple.android.music.model.PlaylistCollectionItem) r4
            r0.<init>(r4)
            return r0
        Lc7:
            if (r1 != 0) goto Lca
            goto Ldf
        Lca:
            int r2 = r1.intValue()
            r3 = 8
            if (r2 != r3) goto Ldf
            com.apple.android.music.mediaapi.models.Genre r0 = new com.apple.android.music.mediaapi.models.Genre
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Genre"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.Genre r4 = (com.apple.android.music.model.Genre) r4
            r0.<init>(r4)
            return r0
        Ldf:
            if (r1 != 0) goto Le2
            goto Lf6
        Le2:
            int r2 = r1.intValue()
            r3 = 7
            if (r2 != r3) goto Lf6
            com.apple.android.music.mediaapi.models.Composer r0 = new com.apple.android.music.mediaapi.models.Composer
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Composer"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.Composer r4 = (com.apple.android.music.model.Composer) r4
            r0.<init>(r4)
            return r0
        Lf6:
            if (r1 != 0) goto Lf9
            goto L10e
        Lf9:
            int r2 = r1.intValue()
            r3 = 14
            if (r2 != r3) goto L10e
            com.apple.android.music.mediaapi.models.UploadedVideo r0 = new com.apple.android.music.mediaapi.models.UploadedVideo
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.UploadedVideo"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.UploadedVideo r4 = (com.apple.android.music.model.UploadedVideo) r4
            r0.<init>(r4)
            return r0
        L10e:
            if (r1 != 0) goto L111
            goto L126
        L111:
            int r2 = r1.intValue()
            r3 = 52
            if (r2 != r3) goto L126
            com.apple.android.music.mediaapi.models.SocialProfile r0 = new com.apple.android.music.mediaapi.models.SocialProfile
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Collaborator"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.Collaborator r4 = (com.apple.android.music.model.Collaborator) r4
            r0.<init>(r4)
            return r0
        L126:
            if (r1 != 0) goto L129
            goto L13e
        L129:
            int r2 = r1.intValue()
            r3 = 53
            if (r2 != r3) goto L13e
            com.apple.android.music.mediaapi.models.Reaction r0 = new com.apple.android.music.mediaapi.models.Reaction
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Reaction"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.Reaction r4 = (com.apple.android.music.model.Reaction) r4
            r0.<init>(r4)
            return r0
        L13e:
            if (r1 != 0) goto L141
            goto L156
        L141:
            int r1 = r1.intValue()
            r2 = 9
            if (r1 != r2) goto L156
            com.apple.android.music.mediaapi.models.RadioStation r0 = new com.apple.android.music.mediaapi.models.RadioStation
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.RadioStation"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.RadioStation r4 = (com.apple.android.music.model.RadioStation) r4
            r0.<init>(r4)
            return r0
        L156:
            java.io.InvalidObjectException r1 = new java.io.InvalidObjectException
            if (r4 == 0) goto L162
            int r0 = r4.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L162:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid contentType: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = " item "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
        L17c:
            com.apple.android.music.mediaapi.models.LibraryAlbum r0 = new com.apple.android.music.mediaapi.models.LibraryAlbum
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.AlbumCollectionItem"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.AlbumCollectionItem r4 = (com.apple.android.music.model.AlbumCollectionItem) r4
            r0.<init>(r4)
            return r0
        L189:
            com.apple.android.music.mediaapi.models.Song r0 = new com.apple.android.music.mediaapi.models.Song
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Song"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.model.Song r4 = (com.apple.android.music.model.Song) r4
            r0.<init>(r4)
            return r0
    }
}
