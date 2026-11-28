package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3890e implements z3.F.c, J4.C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.player.C3890e f46359a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.CopyOnWriteArraySet<z3.F.c> f46360b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.CopyOnWriteArraySet<J4.B.a> f46361c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.os.Handler f46362d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.apple.android.music.player.C3890e.a f46363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Qj.y0 f46364f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Qj.l0 f46365g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qj.y0 f46366h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qj.l0 f46367i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Qj.y0 f46368j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Qj.l0 f46369k = null;

    /* JADX INFO: renamed from: com.apple.android.music.player.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f46370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f46371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uj.C2505d f46372c;

        public a(java.lang.String r1, java.lang.String r2, Uj.C2505d r3) {
                r0 = this;
                r0.<init>()
                r0.f46370a = r1
                r0.f46371b = r2
                r0.f46372c = r3
                return
        }
    }

    static {
            com.apple.android.music.player.e r0 = new com.apple.android.music.player.e
            r0.<init>()
            com.apple.android.music.player.C3890e.f46359a = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            com.apple.android.music.player.C3890e.f46360b = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            com.apple.android.music.player.C3890e.f46361c = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.apple.android.music.player.C3890e.f46362d = r0
            com.apple.android.music.player.a r0 = com.apple.android.music.player.C3882a.f46318g
            Qj.y0 r0 = Qj.z0.a(r0)
            com.apple.android.music.player.C3890e.f46364f = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            com.apple.android.music.player.C3890e.f46365g = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r1 = Qj.z0.a(r0)
            com.apple.android.music.player.C3890e.f46366h = r1
            Qj.l0 r1 = com.apple.android.music.library3.Q0.f(r1)
            com.apple.android.music.player.C3890e.f46367i = r1
            Qj.y0 r0 = Qj.z0.a(r0)
            com.apple.android.music.player.C3890e.f46368j = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            com.apple.android.music.player.C3890e.f46369k = r0
            return
    }

    public static final void E(z3.F.c r1) {
            java.lang.String r0 = "playerListener"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r0 = com.apple.android.music.player.C3890e.f46360b
            r0.add(r1)
            r0.size()
            return
    }

    public static final void F(J4.B.a r1) {
            java.lang.String r0 = "mediaControllerListener"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.concurrent.CopyOnWriteArraySet<J4.B$a> r0 = com.apple.android.music.player.C3890e.f46361c
            boolean r1 = r0.add(r1)
            if (r1 != 0) goto Le
            return
        Le:
            r0.size()
            return
    }

    public static final void G(z3.F.c r1) {
            java.lang.String r0 = "playerListener"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r0 = com.apple.android.music.player.C3890e.f46360b
            r0.remove(r1)
            return
    }

    public static final void H(J4.B.a r1) {
            java.lang.String r0 = "mediaControllerListener"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.concurrent.CopyOnWriteArraySet<J4.B$a> r0 = com.apple.android.music.player.C3890e.f46361c
            boolean r1 = r0.remove(r1)
            if (r1 != 0) goto Le
            return
        Le:
            r0.size()
            return
    }

    public static com.apple.android.music.player.C3882a I(com.apple.android.music.player.C3882a r12, p509z3.y r13) {
            r0 = 0
            if (r13 == 0) goto L6
            android.os.Bundle r13 = r13.f87167J
            goto L7
        L6:
            r13 = r0
        L7:
            if (r13 == 0) goto L19
            java.lang.String r1 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
            java.lang.String r1 = r13.getString(r1)
            if (r1 == 0) goto L19
            int r2 = r1.length()
            if (r2 <= 0) goto L19
            r4 = r1
            goto L1a
        L19:
            r4 = r0
        L1a:
            r1 = 0
            if (r13 == 0) goto L2e
            java.lang.String r3 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
            long r5 = r13.getLong(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 == 0) goto L2e
            r8 = r3
            goto L2f
        L2e:
            r8 = r0
        L2f:
            if (r13 == 0) goto L41
            java.lang.String r3 = "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"
            long r5 = r13.getLong(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 == 0) goto L41
            r9 = r3
            goto L42
        L41:
            r9 = r0
        L42:
            if (r13 == 0) goto L54
            java.lang.String r3 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            java.lang.String r3 = r13.getString(r3)
            if (r3 == 0) goto L54
            int r5 = r3.length()
            if (r5 <= 0) goto L54
            r6 = r3
            goto L55
        L54:
            r6 = r0
        L55:
            if (r13 == 0) goto L67
            java.lang.String r3 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"
            long r10 = r13.getLong(r3)
            java.lang.Long r13 = java.lang.Long.valueOf(r10)
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 == 0) goto L67
            r7 = r13
            goto L68
        L67:
            r7 = r0
        L68:
            r10 = 2
            r5 = 0
            r3 = r12
            com.apple.android.music.player.a r12 = com.apple.android.music.player.C3882a.a(r3, r4, r5, r6, r7, r8, r9, r10)
            return r12
    }

    public static final void release() {
            com.apple.android.music.player.e$a r0 = com.apple.android.music.player.C3890e.f46363e
            r1 = 0
            if (r0 == 0) goto L22
            Uj.d r2 = r0.f46372c
            java.lang.String r3 = r0.f46370a
            java.lang.String r4 = "from release(): Media session or main fragment is destroyed. Canceling: "
            java.lang.String r5 = " ("
            java.lang.StringBuilder r3 = H.C1151a.h(r4, r3, r5)
            java.lang.String r0 = r0.f46371b
            r3.append(r0)
            java.lang.String r0 = ")"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            Nj.H.c(r2, r0, r1)
        L22:
            com.apple.android.music.player.C3890e.f46363e = r1
            return
    }

    public final void D(p509z3.y r4) {
            r3 = this;
        L0:
            Qj.y0 r3 = com.apple.android.music.player.C3890e.f46364f
            java.lang.Object r0 = r3.getValue()
            r1 = r0
            com.apple.android.music.player.a r1 = (com.apple.android.music.player.C3882a) r1
            com.apple.android.music.player.e r2 = com.apple.android.music.player.C3890e.f46359a
            r2.getClass()
            com.apple.android.music.player.a r1 = I(r1, r4)
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L0
            if (r4 == 0) goto L30
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r3 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r3 = r3.iterator()
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onMediaMetadataChanged(r4)
            goto L20
        L30:
            return
    }

    @Override // J4.B.a
    public final Zf.q<J4.v4> i(J4.B r2, J4.r4 r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r1 = "controller"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "args"
            kotlin.jvm.internal.l.g(r4, r1)
            java.util.concurrent.CopyOnWriteArraySet<J4.B$a> r1 = com.apple.android.music.player.C3890e.f46361c
            r1.size()
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r1.next()
            J4.B$a r0 = (J4.B.a) r0
            r0.i(r2, r3, r4)
            goto L13
        L23:
            r1 = 0
            Zf.o r1 = F9.i.e(r1)
            return r1
    }

    @Override // J4.B.a
    public final void l(J4.B r5) {
            r4 = this;
            java.lang.String r4 = "controller"
            kotlin.jvm.internal.l.g(r5, r4)
            java.util.concurrent.CopyOnWriteArraySet<J4.B$a> r4 = com.apple.android.music.player.C3890e.f46361c
            r4.size()
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r0 = com.apple.android.music.player.C3890e.f46360b
            r0.size()
            release()
            com.apple.android.music.player.a r1 = com.apple.android.music.player.C3882a.f46318g
            Qj.y0 r2 = com.apple.android.music.player.C3890e.f46364f
            r2.getClass()
            r3 = 0
            r2.j(r3, r1)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            Qj.y0 r2 = com.apple.android.music.player.C3890e.f46366h
            r2.getClass()
            r2.j(r3, r1)
            Qj.y0 r2 = com.apple.android.music.player.C3890e.f46368j
            r2.getClass()
            r2.j(r3, r1)
            java.util.Iterator r4 = r4.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r4, r1)
        L38:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r4.next()
            J4.B$a r1 = (J4.B.a) r1
            r4.remove()
            r1.l(r5)
            goto L38
        L4b:
            r0.clear()
            return
    }

    @Override // z3.F.c
    public final void onCues(B3.c r2) {
            r1 = this;
            java.lang.String r1 = "cueGroup"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onCues(r2)
            goto Lb
        L1b:
            return
    }

    @Override // z3.F.c
    public final void onEvents(p509z3.F r2, z3.F.b r3) {
            r1 = this;
            java.lang.String r1 = "player"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onEvents(r2, r3)
            goto Lb
        L1b:
            return
    }

    @Override // z3.F.c
    public final void onMediaMetadataChanged(p509z3.y r18) {
            r17 = this;
            r0 = r18
            r1 = 2
            java.lang.String r2 = "mediaMetadata"
            kotlin.jvm.internal.l.g(r0, r2)
            com.apple.android.music.model.PlaybackItem r2 = com.apple.android.music.player.P.b(r0)
            java.lang.String r3 = r2.getId()
            com.apple.android.music.player.e$a r4 = com.apple.android.music.player.C3890e.f46363e
            r5 = 0
            if (r4 == 0) goto L18
            java.lang.String r4 = r4.f46370a
            goto L19
        L18:
            r4 = r5
        L19:
            boolean r4 = kotlin.jvm.internal.l.c(r3, r4)
            if (r4 != 0) goto L4b
            com.apple.android.music.player.e$a r4 = com.apple.android.music.player.C3890e.f46363e
            if (r4 == 0) goto L49
            Uj.d r6 = r4.f46372c
            java.lang.String r7 = r4.f46370a
            java.lang.String r8 = r2.getTitle()
            java.lang.String r9 = "from onMetadataChanged(): PlaybackItem changed. Canceling: "
            java.lang.String r10 = " ("
            java.lang.StringBuilder r7 = H.C1151a.h(r9, r7, r10)
            java.lang.String r4 = r4.f46371b
            java.lang.String r9 = ")   New: "
            G4.A.c(r7, r4, r9, r3, r10)
            r7.append(r8)
            java.lang.String r4 = ")"
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            Nj.H.c(r6, r4, r5)
        L49:
            com.apple.android.music.player.C3890e.f46363e = r5
        L4b:
            r4 = 0
            android.os.Bundle r6 = r0.f87167J
            if (r6 == 0) goto L57
            java.lang.String r7 = "com.apple.android.music.playback.metadata.IS_LIBRARY_ITEM"
            boolean r7 = r6.getBoolean(r7)
            goto L58
        L57:
            r7 = r4
        L58:
            boolean r8 = p202ja.C5143u0.c()
            r9 = 3
            r10 = 1
            if (r8 == 0) goto Lee
            if (r7 == 0) goto Lee
            boolean r7 = r2 instanceof com.apple.android.music.model.Song
            if (r7 == 0) goto Lee
            r14 = r2
            com.apple.android.music.model.Song r14 = (com.apple.android.music.model.Song) r14
            java.util.Map r7 = r14.getEditorialVideos()
            if (r7 == 0) goto L75
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto Lee
        L75:
            com.apple.android.music.player.w0 r12 = com.apple.android.music.player.C3973w0.f47153a
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.c()
            Sa.v r15 = new Sa.v
            r15.<init>(r3, r1, r0)
            r12.getClass()
            java.lang.String r13 = r14.getId()
            android.util.LruCache<java.lang.String, com.apple.android.music.player.w0$a> r7 = com.apple.android.music.player.C3973w0.f47155c
            java.lang.Object r8 = r7.get(r13)
            com.apple.android.music.player.w0$a r8 = (com.apple.android.music.player.C3973w0.a) r8
            if (r8 == 0) goto Lad
            boolean r11 = r8.f47157b
            if (r11 == 0) goto L98
            r7 = r5
            goto Ld9
        L98:
            java.util.Map<java.lang.String, ? extends java.lang.Object> r4 = r8.f47156a
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyEditorialVideo(r14, r4)
            r14.getTitle()
            r7.size()
            java.util.Map r4 = r14.getEditorialVideos()
            java.util.Objects.toString(r4)
            r7 = r5
            r4 = r10
            goto Ld9
        Lad:
            com.apple.android.music.player.w0$a r8 = new com.apple.android.music.player.w0$a
            r8.<init>(r10)
            r7.put(r13, r8)
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            Nj.L0 r8 = Gj.p.c()
            ei.e r7 = r7.plus(r8)
            Uj.d r7 = Nj.H.a(r7)
            com.apple.android.music.player.y0 r11 = new com.apple.android.music.player.y0
            r16 = 0
            r11.<init>(r12, r13, r14, r15, r16)
            Nj.J0 r8 = Nj.C1699g.c(r7, r5, r5, r11, r9)
            Ba.W r11 = new Ba.W
            r12 = 6
            r11.<init>(r13, r12, r14)
            r8.G(r11)
        Ld9:
            if (r4 == 0) goto Lde
            com.apple.android.music.player.C3890e.f46363e = r5
            goto Lee
        Lde:
            if (r7 == 0) goto Lee
            com.apple.android.music.player.e$a r4 = new com.apple.android.music.player.e$a
            kotlin.jvm.internal.l.d(r3)
            java.lang.String r8 = r14.getTitle()
            r4.<init>(r3, r8, r7)
            com.apple.android.music.player.C3890e.f46363e = r4
        Lee:
            com.apple.android.music.player.e$a r4 = com.apple.android.music.player.C3890e.f46363e
            if (r4 == 0) goto L115
            if (r3 == 0) goto L114
            com.apple.android.music.player.w0 r6 = com.apple.android.music.player.C3973w0.f47153a
            r2.getTitle()
            com.apple.android.music.player.c r7 = new com.apple.android.music.player.c
            r7.<init>(r3, r0, r2)
            r6.getClass()
            Uj.d r0 = r4.f46372c
            com.apple.android.music.player.x0 r2 = new com.apple.android.music.player.x0
            r2.<init>(r7, r5)
            Nj.J0 r0 = Nj.C1699g.c(r0, r5, r5, r2, r9)
            b0.A r2 = new b0.A
            r2.<init>(r1)
            r0.G(r2)
        L114:
            return
        L115:
            boolean r1 = r2 instanceof com.apple.android.music.model.Song
            if (r1 == 0) goto L11c
            r5 = r2
            com.apple.android.music.model.Song r5 = (com.apple.android.music.model.Song) r5
        L11c:
            if (r5 == 0) goto L155
            java.util.Map r1 = r5.getEditorialVideos()
            if (r1 == 0) goto L155
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r10
            if (r1 != r10) goto L155
            com.apple.android.music.model.Song r2 = (com.apple.android.music.model.Song) r2
            java.util.Map r1 = r2.getEditorialVideos()
            java.lang.String r1 = com.apple.android.music.playback.util.SerializationUtils.serializeStringObjectMap(r1)
            z3.y$a r0 = r0.a()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            if (r6 != 0) goto L145
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
        L145:
            r2.putAll(r6)
            java.lang.String r3 = "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"
            r2.putString(r3, r1)
            r0.f87201I = r2
            z3.y r1 = new z3.y
            r1.<init>(r0)
            r0 = r1
        L155:
            r1 = r17
            r1.D(r0)
            return
    }

    @Override // z3.F.c
    public final void onPlayWhenReadyChanged(boolean r10, int r11) {
            r9 = this;
        L0:
            Qj.y0 r9 = com.apple.android.music.player.C3890e.f46364f
            java.lang.Object r0 = r9.getValue()
            r1 = r0
            com.apple.android.music.player.a r1 = (com.apple.android.music.player.C3882a) r1
            boolean r2 = r1.f46320b
            if (r2 == r10) goto L21
            java.lang.String r2 = "<this>"
            com.apple.android.music.player.e r3 = com.apple.android.music.player.C3890e.f46359a
            kotlin.jvm.internal.l.g(r3, r2)
            r6 = 0
            r7 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r8 = 61
            r3 = r10
            com.apple.android.music.player.a r1 = com.apple.android.music.player.C3882a.a(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L22
        L21:
            r3 = r10
        L22:
            boolean r9 = r9.compareAndSet(r0, r1)
            if (r9 == 0) goto L3f
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r9 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r9 = r9.iterator()
        L2e:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L3e
            java.lang.Object r10 = r9.next()
            z3.F$c r10 = (z3.F.c) r10
            r10.onPlayWhenReadyChanged(r3, r11)
            goto L2e
        L3e:
            return
        L3f:
            r10 = r3
            goto L0
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onPlaybackStateChanged(r2)
            goto L6
        L16:
            return
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D r2) {
            r1 = this;
            java.lang.String r1 = "error"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onPlayerError(r2)
            goto Lb
        L1b:
            return
    }

    @Override // z3.F.c
    public final void onRepeatModeChanged(int r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onRepeatModeChanged(r2)
            goto L6
        L16:
            return
    }

    @Override // z3.F.c
    public final void onShuffleModeEnabledChanged(boolean r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onShuffleModeEnabledChanged(r2)
            goto L6
        L16:
            return
    }

    @Override // z3.F.c
    public final void onTimelineChanged(p509z3.M r2, int r3) {
            r1 = this;
            java.lang.String r1 = "timeline"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onTimelineChanged(r2, r3)
            goto Lb
        L1b:
            return
    }

    @Override // z3.F.c
    public final void onVideoSizeChanged(p509z3.W r2) {
            r1 = this;
            java.lang.String r1 = "videoSize"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.concurrent.CopyOnWriteArraySet<z3.F$c> r1 = com.apple.android.music.player.C3890e.f46360b
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            z3.F$c r0 = (z3.F.c) r0
            r0.onVideoSizeChanged(r2)
            goto Lb
        L1b:
            return
    }

    @Override // J4.B.a
    public final void u(J4.B r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r3 = "controller"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "extras"
            kotlin.jvm.internal.l.g(r5, r3)
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            r0 = 0
            boolean r3 = r5.getBoolean(r3, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            Qj.y0 r1 = com.apple.android.music.player.C3890e.f46366h
            r1.getClass()
            r2 = 0
            r1.j(r2, r3)
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"
            boolean r3 = r5.getBoolean(r3, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            Qj.y0 r0 = com.apple.android.music.player.C3890e.f46368j
            r0.getClass()
            r0.j(r2, r3)
            java.util.concurrent.CopyOnWriteArraySet<J4.B$a> r3 = com.apple.android.music.player.C3890e.f46361c
            java.util.Iterator r3 = r3.iterator()
        L36:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r3.next()
            J4.B$a r0 = (J4.B.a) r0
            r0.u(r4, r5)
            goto L36
        L46:
            return
    }
}
