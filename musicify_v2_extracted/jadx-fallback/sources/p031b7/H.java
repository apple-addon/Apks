package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35139c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.MediaPlaybackService f35140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p455w9.InterfaceC6589a f35141b;

    public H(com.apple.android.music.player.MediaPlaybackService r2, p455w9.InterfaceC6589a r3) {
            r1 = this;
            java.lang.String r0 = "mediaApi"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f35140a = r2
            r1.f35141b = r3
            return
    }

    public static java.lang.String a(java.lang.String r2, java.util.List r3) {
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Le:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r1 = "/"
            r0.append(r1)
            goto Le
        L23:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static android.net.Uri b(int r2, int r3, java.lang.String r4) {
            if (r4 == 0) goto L3a
            int r0 = r4.length()
            if (r0 != 0) goto L9
            goto L3a
        L9:
            java.lang.String r2 = java.lang.Integer.toString(r2)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r1 = "{w}"
            java.lang.String r2 = Gj.w.B(r4, r1, r2)
            java.lang.String r3 = java.lang.Integer.toString(r3)
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.String r4 = "{h}"
            java.lang.String r2 = Gj.w.B(r2, r4, r3)
            java.lang.String r3 = "{c}"
            java.lang.String r4 = "cc"
            java.lang.String r2 = Gj.w.B(r2, r3, r4)
            java.lang.String r3 = "{f}"
            java.lang.String r4 = "jpg"
            java.lang.String r2 = Gj.w.B(r2, r3, r4)
            android.net.Uri r2 = android.net.Uri.parse(r2)
            return r2
        L3a:
            r2 = 0
            return r2
    }

    public static p509z3.C7059w e(android.os.Bundle r8, java.util.List r9, java.lang.String r10, java.lang.String r11, int r12, int r13, int r14, java.lang.String r15) {
            java.lang.String r0 = "idParts"
            kotlin.jvm.internal.l.g(r9, r0)
            android.os.Bundle r0 = new android.os.Bundle
            if (r8 != 0) goto Le
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        Le:
            r0.<init>(r8)
            java.lang.String r8 = "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"
            r0.putInt(r8, r13)
            java.lang.String r8 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r0.putInt(r8, r12)
            if (r14 == 0) goto L30
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r12 = "android.resource://com.apple.android.music/"
            r8.<init>(r12)
            r8.append(r14)
            java.lang.String r8 = r8.toString()
            android.net.Uri r8 = android.net.Uri.parse(r8)
            goto L38
        L30:
            if (r15 == 0) goto L37
            android.net.Uri r8 = android.net.Uri.parse(r15)
            goto L38
        L37:
            r8 = 0
        L38:
            z3.y$a r12 = new z3.y$a
            r12.<init>()
            r12.f87203a = r11
            r11 = 20
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r12.f87200H = r11
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r12.f87219r = r11
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r12.f87220s = r11
            r12.f87215n = r8
            r12.f87201I = r0
            z3.y r6 = new z3.y
            r6.<init>(r12)
            z3.w$c$a r8 = new z3.w$c$a
            r8.<init>()
            Uf.m0 r11 = Uf.m0.f22823g
            Uf.E$b r11 = Uf.E.f22670b
            Uf.l0 r11 = Uf.l0.f22820e
            java.util.List r11 = java.util.Collections.EMPTY_LIST
            Uf.l0 r11 = Uf.l0.f22820e
            z3.w$f$a r11 = new z3.w$f$a
            r11.<init>()
            z3.w$h r7 = p509z3.C7059w.h.f87090d
            java.lang.String r2 = a(r10, r9)
            z3.w r1 = new z3.w
            z3.w$d r3 = new z3.w$d
            r3.<init>(r8)
            z3.w$f r5 = new z3.w$f
            r5.<init>(r11)
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    public static p509z3.C7059w f(p031b7.H r8, java.util.List r9, java.lang.String r10, java.lang.String r11, java.lang.Integer r12, int r13) {
            r13 = r13 & 64
            r0 = 0
            if (r13 == 0) goto L6
            r12 = r0
        L6:
            r8.getClass()
            java.lang.String r13 = "idParts"
            kotlin.jvm.internal.l.g(r9, r13)
            java.lang.String r13 = "id"
            kotlin.jvm.internal.l.g(r10, r13)
            android.os.Bundle r13 = new android.os.Bundle
            r1 = 4
            r13.<init>(r1)
            java.lang.String r1 = "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"
            java.lang.String r2 = ""
            r13.putString(r1, r2)
            java.lang.String r1 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r2 = 2
            r13.putInt(r1, r2)
            java.lang.String r1 = "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"
            r13.putInt(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r2 = 5
            r13.putInt(r1, r2)
            if (r12 == 0) goto L59
            int r1 = r12.intValue()
            if (r1 == 0) goto L59
            com.apple.android.music.player.MediaPlaybackService r8 = r8.f35140a
            android.content.res.Resources r8 = r8.getResources()
            int r12 = r12.intValue()
            java.lang.String r8 = r8.getResourceEntryName(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "android.resource://com.apple.android.music/drawable/"
            r12.<init>(r0)
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            android.net.Uri r0 = android.net.Uri.parse(r8)
        L59:
            z3.y$a r8 = new z3.y$a
            r8.<init>()
            r8.f87203a = r11
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r8.f87220s = r11
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r8.f87219r = r11
            r8.f87215n = r0
            r8.f87201I = r13
            z3.y r6 = new z3.y
            r6.<init>(r8)
            z3.w$c$a r8 = new z3.w$c$a
            r8.<init>()
            Uf.m0 r11 = Uf.m0.f22823g
            Uf.E$b r11 = Uf.E.f22670b
            Uf.l0 r11 = Uf.l0.f22820e
            java.util.List r11 = java.util.Collections.EMPTY_LIST
            z3.w$f$a r11 = new z3.w$f$a
            r11.<init>()
            z3.w$h r7 = p509z3.C7059w.h.f87090d
            java.lang.String r2 = a(r10, r9)
            z3.w r1 = new z3.w
            z3.w$d r3 = new z3.w$d
            r3.<init>(r8)
            z3.w$f r5 = new z3.w$f
            r5.<init>(r11)
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    public static java.lang.String i(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            java.util.Map r0 = r5.getRelationships()
            r1 = 0
            if (r0 == 0) goto L1e
            java.lang.String r2 = "catalog"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L1e
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L1f
        L1e:
            r0 = r1
        L1f:
            java.lang.String r2 = r5.getType()
            if (r2 != 0) goto L27
            java.lang.String r2 = "NA"
        L27:
            boolean r3 = j(r2)
            java.lang.String r4 = ""
            if (r3 == 0) goto L38
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L36
            goto L4d
        L36:
            r4 = r0
            goto L4d
        L38:
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.catalogId()
        L3e:
            if (r1 == 0) goto L47
            java.lang.String r0 = r0.catalogId()
            if (r0 != 0) goto L36
            goto L4d
        L47:
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L36
        L4d:
            boolean r0 = j(r2)
            java.lang.String r1 = "-"
            if (r0 == 0) goto La5
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r5 = "non_catalog_library_playlists-"
            java.lang.String r5 = r5.concat(r4)
            return r5
        L68:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            java.lang.String r0 = r0.getType()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7b
            java.lang.String r5 = "non_catalog_library_albums-"
            java.lang.String r5 = r5.concat(r4)
            return r5
        L7b:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_SONGS
            java.lang.String r0 = r0.getType()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L8e
            java.lang.String r5 = "non_catalog_library_songs-"
            java.lang.String r5 = r5.concat(r4)
            return r5
        L8e:
            int r5 = r5.getContentType()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            r0.append(r4)
            java.lang.String r5 = r0.toString()
            return r5
        La5:
            int r5 = r5.getContentType()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r1)
            r0.append(r4)
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static boolean j(java.lang.String r1) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = "non_catalog_library_playlists"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = "non_catalog_library_albums"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_SONGS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = "non_catalog_library_songs"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L42
            goto L44
        L42:
            r1 = 0
            return r1
        L44:
            r1 = 1
            return r1
    }

    public static boolean k(java.lang.String r2) {
            java.lang.String r0 = "non_catalog_library_playlists"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 != 0) goto L25
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            int r1 = r0.ordinal()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L25
            java.lang.String r0 = r0.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L23
            goto L25
        L23:
            r2 = 0
            return r2
        L25:
            r2 = 1
            return r2
    }

    public final java.io.Serializable c(java.util.ArrayList r7, android.os.Bundle r8, java.util.List r9, p150gi.c r10) {
            r6 = this;
            boolean r0 = r10 instanceof p031b7.C
            if (r0 == 0) goto L13
            r0 = r10
            b7.C r0 = (p031b7.C) r0
            int r1 = r0.f35121h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35121h = r1
            goto L18
        L13:
            b7.C r0 = new b7.C
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f35119f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35121h
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.util.Iterator r6 = r0.f35118e
            java.util.ArrayList r7 = r0.f35117d
            java.util.List r8 = r0.f35116c
            java.util.List r8 = (java.util.List) r8
            android.os.Bundle r9 = r0.f35115b
            b7.H r2 = r0.f35114a
            p020ai.r.b(r10)
            r5 = r0
            r0 = r7
            r7 = r2
            r2 = r5
            r5 = r9
            r9 = r8
            r8 = r5
            goto L81
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            p020ai.r.b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r7 = r7.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.l.f(r7, r2)
            r5 = r7
            r7 = r6
            r6 = r5
        L56:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r6.next()
            java.lang.String r4 = "next(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r0.f35114a = r7
            r0.f35115b = r8
            r4 = r9
            java.util.List r4 = (java.util.List) r4
            r0.f35116c = r4
            r0.f35117d = r10
            r0.f35118e = r6
            r0.f35121h = r3
            java.lang.Object r2 = r7.d(r2, r8, r9, r0)
            if (r2 != r1) goto L7d
            return r1
        L7d:
            r5 = r0
            r0 = r10
            r10 = r2
            r2 = r5
        L81:
            z3.w r10 = (p509z3.C7059w) r10
            if (r10 == 0) goto L88
            r0.add(r10)
        L88:
            r10 = r0
            r0 = r2
            goto L56
        L8b:
            return r10
    }

    public final java.lang.Object d(com.apple.android.music.mediaapi.models.MediaEntity r18, android.os.Bundle r19, java.util.List r20, p150gi.c r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r21
            r3 = 1
            boolean r4 = r2 instanceof p031b7.D
            if (r4 == 0) goto L1a
            r4 = r2
            b7.D r4 = (p031b7.D) r4
            int r5 = r4.f35129h
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1a
            int r5 = r5 - r6
            r4.f35129h = r5
            goto L1f
        L1a:
            b7.D r4 = new b7.D
            r4.<init>(r0, r2)
        L1f:
            java.lang.Object r2 = r4.f35127f
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f35129h
            r7 = 0
            r8 = 2
            if (r6 == 0) goto L5e
            if (r6 == r3) goto L46
            if (r6 != r8) goto L3e
            java.lang.String r0 = r4.f35126e
            java.util.List r1 = r4.f35125d
            java.util.List r1 = (java.util.List) r1
            android.os.Bundle r5 = r4.f35124c
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.f35123b
            b7.H r4 = r4.f35122a
            p020ai.r.b(r2)
            goto Lf8
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L46:
            java.lang.String r0 = r4.f35126e
            java.util.List r1 = r4.f35125d
            java.util.List r1 = (java.util.List) r1
            android.os.Bundle r6 = r4.f35124c
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r4.f35123b
            b7.H r10 = r4.f35122a
            p020ai.r.b(r2)
            r16 = r9
            r9 = r0
            r0 = r10
            r10 = r2
            r2 = r1
            r1 = r16
            goto L9d
        L5e:
            p020ai.r.b(r2)
            if (r1 != 0) goto L64
            return r7
        L64:
            java.lang.String r2 = r1.getType()
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto La6
            r9 = r6
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            boolean r9 = r9.isReady()
            if (r9 == 0) goto La6
            if (r2 == 0) goto La6
            boolean r9 = j(r2)
            if (r9 == 0) goto La6
            r4.f35122a = r0
            r4.f35123b = r1
            r9 = r19
            r4.f35124c = r9
            r10 = r20
            java.util.List r10 = (java.util.List) r10
            r4.f35125d = r10
            r4.f35126e = r2
            r4.f35129h = r3
            java.lang.Object r6 = r0.h(r6, r1, r4)
            if (r6 != r5) goto L98
            goto Lf1
        L98:
            r10 = r6
            r6 = r9
            r9 = r2
            r2 = r20
        L9d:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto Lb1
            java.lang.String r10 = r1.getImageUrl()
            goto Lb1
        La6:
            r9 = r19
            java.lang.String r6 = r1.getImageUrl()
            r10 = r6
            r6 = r9
            r9 = r2
            r2 = r20
        Lb1:
            java.lang.String r11 = r1.getId()
            r4.f35122a = r0
            r4.f35123b = r1
            r4.f35124c = r6
            r12 = r2
            java.util.List r12 = (java.util.List) r12
            r4.f35125d = r12
            r4.f35126e = r10
            r4.f35129h = r8
            r0.getClass()
            boolean r8 = k(r9)
            if (r8 != 0) goto Ld0
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            goto Lef
        Ld0:
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 != 0) goto Ld9
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            goto Lef
        Ld9:
            com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d r9 = M6.d.b(r9, r11)
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            zh.m r7 = r8.C(r9, r7)
            b7.G<T, R> r8 = p031b7.G.f35138a
            Mh.l r7 = r7.h(r8)
            java.lang.Object r4 = com.apple.android.music.utils.P0.a(r7, r4)
        Lef:
            if (r4 != r5) goto Lf2
        Lf1:
            return r5
        Lf2:
            r5 = r6
            r6 = r1
            r1 = r2
            r2 = r4
            r4 = r0
            r0 = r10
        Lf8:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r7 = r2.booleanValue()
            android.os.Bundle r8 = new android.os.Bundle
            if (r5 != 0) goto L107
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
        L107:
            r8.<init>(r5)
            java.lang.String r5 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r9 = 5
            r8.putInt(r5, r9)
            z3.y$a r5 = new z3.y$a
            r5.<init>()
            java.lang.String r9 = r6.getTitle()
            r5.f87203a = r9
            r5.f87219r = r2
            r2 = r7 ^ 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r5.f87220s = r2
            if (r7 == 0) goto L129
            r3 = 20
        L129:
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r3)
            r5.f87200H = r2
            r4.getClass()
            r2 = 256(0x100, float:3.59E-43)
            android.net.Uri r0 = b(r2, r2, r0)
            r5.f87215n = r0
            r5.f87201I = r8
            z3.y r14 = new z3.y
            r14.<init>(r5)
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            Uf.m0 r2 = Uf.m0.f22823g
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            Uf.l0 r2 = Uf.l0.f22820e
            z3.w$f$a r2 = new z3.w$f$a
            r2.<init>()
            z3.w$h r15 = p509z3.C7059w.h.f87090d
            java.lang.String r3 = i(r6)
            java.lang.String r10 = a(r3, r1)
            z3.w r9 = new z3.w
            z3.w$d r11 = new z3.w$d
            r11.<init>(r0)
            z3.w$f r13 = new z3.w$f
            r13.<init>(r2)
            r12 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15)
            return r9
    }

    public final java.io.Serializable g(java.lang.String r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p031b7.E
            if (r0 == 0) goto L13
            r0 = r6
            b7.E r0 = (p031b7.E) r0
            int r1 = r0.f35133d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35133d = r1
            goto L18
        L13:
            b7.E r0 = new b7.E
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f35131b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35133d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            b7.H r4 = r0.f35130a
            p020ai.r.b(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r0.f35130a = r4
            r0.f35133d = r3
            w9.a r2 = r4.f35141b
            java.lang.String r3 = "auto"
            java.lang.Object r6 = r2.a(r5, r3, r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            if (r6 == 0) goto L59
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r6.getData()
            if (r5 == 0) goto L59
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            goto L5a
        L59:
            r5 = 0
        L5a:
            r4.getClass()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r5 == 0) goto Lb7
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto Lb7
            java.lang.String r6 = "tabs"
            java.lang.Object r5 = r5.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto Lb7
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto Lb7
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto Lb7
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto Lb7
            java.lang.String r6 = "children"
            java.lang.Object r5 = r5.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto Lb7
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto Lb7
            int r6 = r5.length
            r0 = 0
        L9a:
            if (r0 >= r6) goto Lb7
            r1 = r5[r0]
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r2 == 0) goto La6
            r4.add(r1)
            goto Lb4
        La6:
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.EditorialElement> r3 = com.apple.android.music.mediaapi.models.EditorialElement.class
            vi.d r2 = r2.b(r3)
            r2.i()
            java.util.Objects.toString(r1)
        Lb4:
            int r0 = r0 + 1
            goto L9a
        Lb7:
            return r4
    }

    public final java.lang.Object h(com.apple.android.medialibrary.library.MediaLibrary r6, com.apple.android.music.mediaapi.models.MediaEntity r7, p150gi.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof p031b7.F
            if (r0 == 0) goto L13
            r0 = r8
            b7.F r0 = (p031b7.F) r0
            int r1 = r0.f35137d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35137d = r1
            goto L18
        L13:
            b7.F r0 = new b7.F
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r5 = r0.f35135b
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35137d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            M6.d r6 = r0.f35134a
            p020ai.r.b(r5)
            goto L54
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r5)
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            java.lang.String r7 = r7.getId()
            M6.d r5 = M6.d.b(r5, r7)
            java.util.List r7 = Bd.c.l(r5)
            zh.m r6 = r6.q(r7)
            r0.f35134a = r5
            r0.f35137d = r2
            java.lang.Object r6 = com.apple.android.music.utils.P0.a(r6, r0)
            if (r6 != r8) goto L51
            return r8
        L51:
            r4 = r6
            r6 = r5
            r5 = r4
        L54:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            v6.a r5 = (p434v6.a) r5
            java.util.Vector r5 = r5.a(r6)
            java.lang.String r6 = "artworkForItemInfo(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Object r5 = p042bi.v.d0(r5)
            v6.a$a r5 = (p434v6.a.C0853a) r5
            if (r5 == 0) goto L6f
            java.lang.String r5 = r5.f77396b
            return r5
        L6f:
            r5 = 0
            return r5
    }
}
