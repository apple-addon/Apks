package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35111c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.MediaPlaybackService f35112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p031b7.H f35113b;

    public B(com.apple.android.music.player.MediaPlaybackService r2, p031b7.H r3) {
            r1 = this;
            java.lang.String r0 = "mediaItemGenerator"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f35112a = r2
            r1.f35113b = r3
            return
    }

    public final java.lang.Object a(com.apple.android.medialibrary.library.MediaLibrary r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p031b7.C3072j
            if (r0 == 0) goto L13
            r0 = r6
            b7.j r0 = (p031b7.C3072j) r0
            int r1 = r0.f35294c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35294c = r1
            goto L18
        L13:
            b7.j r0 = new b7.j
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f35292a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35294c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L50
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            N6.f$a r4 = new N6.f$a
            r4.<init>()
            N6.g$a r1 = N6.g.a.Downloaded
            r4.f13178c = r1
            r1 = 0
            r4.f13181f = r1
            N6.f r1 = new N6.f
            r1.<init>(r4)
            zh.m r4 = r5.p(r1)
            r0.f35294c = r2
            java.lang.Object r4 = com.apple.android.music.utils.P0.a(r4, r0)
            if (r4 != r6) goto L50
            return r6
        L50:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public final java.lang.Object b(com.apple.android.medialibrary.library.MediaLibrary r5, boolean r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof p031b7.C3073k
            if (r0 == 0) goto L13
            r0 = r7
            b7.k r0 = (p031b7.C3073k) r0
            int r1 = r0.f35297c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35297c = r1
            goto L18
        L13:
            b7.k r0 = new b7.k
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f35295a
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35297c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L4e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            N6.i$a r4 = new N6.i$a
            r4.<init>()
            if (r6 == 0) goto L3d
            N6.g$a r6 = N6.g.a.Downloaded
            r4.f13178c = r6
        L3d:
            N6.g r4 = r4.a()
            zh.m r4 = r5.p(r4)
            r0.f35297c = r2
            java.lang.Object r4 = com.apple.android.music.utils.P0.a(r4, r0)
            if (r4 != r7) goto L4e
            return r7
        L4e:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public final java.lang.Object c(com.apple.android.medialibrary.library.MediaLibrary r5, boolean r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof p031b7.C3074l
            if (r0 == 0) goto L13
            r0 = r7
            b7.l r0 = (p031b7.C3074l) r0
            int r1 = r0.f35300c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35300c = r1
            goto L18
        L13:
            b7.l r0 = new b7.l
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f35298a
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35300c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L4f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            N6.f$a r4 = new N6.f$a
            r4.<init>()
            if (r6 == 0) goto L3d
            N6.g$a r6 = N6.g.a.Downloaded
            r4.f13178c = r6
        L3d:
            N6.f r6 = new N6.f
            r6.<init>(r4)
            zh.m r4 = r5.p(r6)
            r0.f35300c = r2
            java.lang.Object r4 = com.apple.android.music.utils.P0.a(r4, r0)
            if (r4 != r7) goto L4f
            return r7
        L4f:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public final java.io.Serializable d(com.apple.android.medialibrary.results.l r23, java.lang.String r24, int r25, java.util.List r26, p150gi.c r27) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r27
            r5 = 1
            boolean r6 = r4 instanceof p031b7.C3075m
            if (r6 == 0) goto L1e
            r6 = r4
            b7.m r6 = (p031b7.C3075m) r6
            int r7 = r6.f35309j
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L1e
            int r7 = r7 - r8
            r6.f35309j = r7
            goto L23
        L1e:
            b7.m r6 = new b7.m
            r6.<init>(r0, r4)
        L23:
            java.lang.Object r4 = r6.f35307g
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r8 = r6.f35309j
            r9 = 0
            if (r8 == 0) goto L55
            if (r8 != r5) goto L4d
            java.util.ArrayList r0 = r6.f35306f
            java.util.ArrayList r1 = r6.f35305e
            z3.y$a r2 = r6.f35304d
            java.util.List r3 = r6.f35303c
            java.util.List r3 = (java.util.List) r3
            com.apple.android.medialibrary.results.l r7 = r6.f35302b
            b7.B r6 = r6.f35301a
            p020ai.r.b(r4)
            r21 = r2
            r2 = r0
            r0 = r6
            r6 = r21
            r21 = r4
            r4 = r1
            r1 = r7
            r7 = r21
            goto Lcc
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            p020ai.r.b(r4)
            if (r1 == 0) goto L178
            int r4 = r1.getItemCount()
            if (r4 != 0) goto L62
            goto L178
        L62:
            z3.y$a r4 = new z3.y$a
            r4.<init>()
            android.os.Bundle r8 = new android.os.Bundle
            r10 = 4
            r8.<init>(r10)
            java.lang.String r10 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r8.putInt(r10, r3)
            java.lang.String r10 = "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"
            r8.putInt(r10, r3)
            if (r2 == 0) goto L7e
            java.lang.String r3 = "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"
            r8.putString(r3, r2)
        L7e:
            java.lang.String r2 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r3 = 5
            r8.putInt(r2, r3)
            r4.f87201I = r8
            int r2 = r1.getItemCount()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            java.util.LinkedHashMap r2 = p031b7.C3064b.f35243g
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r8 = r1.getItemCount()
            r10 = r9
        L9b:
            if (r10 >= r8) goto La6
            com.apple.android.music.model.CollectionItemView r11 = r1.getItemAtIndex(r10)
            r2.add(r11)
            int r10 = r10 + r5
            goto L9b
        La6:
            com.apple.android.music.model.CollectionItemView[] r8 = new com.apple.android.music.model.CollectionItemView[r9]
            java.lang.Object[] r8 = r2.toArray(r8)
            com.apple.android.music.model.CollectionItemView[] r8 = (com.apple.android.music.model.CollectionItemView[]) r8
            r6.f35301a = r0
            r6.f35302b = r1
            r10 = r26
            java.util.List r10 = (java.util.List) r10
            r6.f35303c = r10
            r6.f35304d = r4
            r6.f35305e = r3
            r6.f35306f = r2
            r6.f35309j = r5
            java.lang.Object r6 = r0.g(r8, r6)
            if (r6 != r7) goto Lc7
            return r7
        Lc7:
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r26
        Lcc:
            java.util.List r7 = (java.util.List) r7
            int r8 = r2.size()
        Ld2:
            if (r9 >= r8) goto L174
            java.lang.Object r10 = r2.get(r9)
            com.apple.android.music.model.CollectionItemView r10 = (com.apple.android.music.model.CollectionItemView) r10
            int r11 = r10.getContentType()
            boolean r12 = r10.isFolder()
            b7.H r13 = r0.f35113b
            int r14 = r10.getContentType()
            r15 = r5
            r22 = r6
            long r5 = r10.getPersistentId()
            r23 = r15
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            java.lang.String r14 = "-"
            r15.append(r14)
            r15.append(r5)
            java.lang.String r5 = r15.toString()
            r13.getClass()
            java.lang.String r15 = p031b7.H.a(r5, r3)
            java.lang.String r5 = r10.getTitle()
            r6 = r22
            r6.f87203a = r5
            java.lang.String r5 = r10.getSubTitle()
            r6.f87208f = r5
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)
            r6.f87219r = r5
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r6.f87220s = r5
            r5 = 6
            if (r11 == r5) goto L136
            java.lang.Object r5 = r7.get(r9)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L131
            java.lang.String r5 = ""
        L131:
            android.net.Uri r5 = android.net.Uri.parse(r5)
            goto L137
        L136:
            r5 = 0
        L137:
            r6.f87215n = r5
            z3.y r5 = new z3.y
            r5.<init>(r6)
            z3.w$c$a r10 = new z3.w$c$a
            r10.<init>()
            Uf.m0 r11 = Uf.m0.f22823g
            Uf.E$b r11 = Uf.E.f22670b
            Uf.l0 r11 = Uf.l0.f22820e
            java.util.List r11 = java.util.Collections.EMPTY_LIST
            Uf.l0 r11 = Uf.l0.f22820e
            z3.w$f$a r11 = new z3.w$f$a
            r11.<init>()
            z3.w$h r20 = p509z3.C7059w.h.f87090d
            z3.w r14 = new z3.w
            z3.w$d r12 = new z3.w$d
            r12.<init>(r10)
            z3.w$f r10 = new z3.w$f
            r10.<init>(r11)
            r17 = 0
            r19 = r5
            r18 = r10
            r16 = r12
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r4.add(r14)
            int r9 = r9 + 1
            r5 = r23
            goto Ld2
        L174:
            r1.release()
            return r4
        L178:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    public final java.io.Serializable e(java.lang.String r8, java.lang.String r9, boolean r10, kotlin.coroutines.Continuation r11) {
            r7 = this;
            boolean r0 = r11 instanceof p031b7.C3076n
            if (r0 == 0) goto L13
            r0 = r11
            b7.n r0 = (p031b7.C3076n) r0
            int r1 = r0.f35314e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35314e = r1
            goto L18
        L13:
            b7.n r0 = new b7.n
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r7 = r0.f35312c
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35314e
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L36
            if (r1 != r4) goto L2e
            boolean r10 = r0.f35311b
            java.lang.String r9 = r0.f35310a
            p020ai.r.b(r7)     // Catch: java.lang.NumberFormatException -> L10d
            goto Ld7
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            p020ai.r.b(r7)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 != 0) goto L41
            goto L10d
        L41:
            java.lang.String r1 = "songs"
            boolean r1 = r1.equals(r8)
            r5 = 0
            if (r1 == 0) goto L5d
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder
            r7.<init>(r4, r5)
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.shuffleMode(r4)
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r9)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7 = r7.build()
            return r7
        L5d:
            java.lang.String r1 = "downloaded_music"
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L7b
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder
            r7.<init>(r4, r5)
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.shuffleMode(r4)
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.filterOfflineContent(r4)
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r9)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7 = r7.build()
            return r7
        L7b:
            Gj.n r1 = new Gj.n
            java.lang.String r5 = "-"
            r1.<init>(r5)
            r5 = 2
            java.util.List r8 = r1.h(r5, r8)
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r1 = new java.lang.String[r3]
            java.lang.Object[] r8 = r8.toArray(r1)
            java.lang.String[] r8 = (java.lang.String[]) r8
            r1 = r8[r3]
            r6 = r8[r4]
            int r6 = r8.length
            if (r6 >= r5) goto L99
            goto L10d
        L99:
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L10d
            r8 = r8[r4]     // Catch: java.lang.NumberFormatException -> L10d
            long r5 = java.lang.Long.parseLong(r8)     // Catch: java.lang.NumberFormatException -> L10d
            r8 = 6
            if (r1 != r8) goto Lc0
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder     // Catch: java.lang.NumberFormatException -> L10d
            r7.<init>(r1, r5)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.filterSubType(r4)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.shuffleMode(r4)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.filterOfflineContent(r10)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r9)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7 = r7.build()     // Catch: java.lang.NumberFormatException -> L10d
            return r7
        Lc0:
            M6.d r8 = F9.o.h(r1, r5)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7     // Catch: java.lang.NumberFormatException -> L10d
            zh.m r7 = r7.C(r8, r2)     // Catch: java.lang.NumberFormatException -> L10d
            r0.f35310a = r9     // Catch: java.lang.NumberFormatException -> L10d
            r0.f35311b = r10     // Catch: java.lang.NumberFormatException -> L10d
            r0.f35314e = r4     // Catch: java.lang.NumberFormatException -> L10d
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r0)     // Catch: java.lang.NumberFormatException -> L10d
            if (r7 != r11) goto Ld7
            return r11
        Ld7:
            java.lang.String r8 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r7, r8)     // Catch: java.lang.NumberFormatException -> L10d
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7     // Catch: java.lang.NumberFormatException -> L10d
            int r8 = r7.getItemCount()     // Catch: java.lang.Throwable -> L103
            if (r8 <= 0) goto L105
            com.apple.android.music.model.CollectionItemView r8 = r7.getItemAtIndex(r3)     // Catch: java.lang.Throwable -> L103
            if (r8 == 0) goto L105
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r8 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder     // Catch: java.lang.Throwable -> L103
            com.apple.android.music.model.CollectionItemView r11 = r7.getItemAtIndex(r3)     // Catch: java.lang.Throwable -> L103
            r8.<init>(r11)     // Catch: java.lang.Throwable -> L103
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r8 = r8.filterOfflineContent(r10)     // Catch: java.lang.Throwable -> L103
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r8 = r8.playActivityFeatureName(r9)     // Catch: java.lang.Throwable -> L103
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r8 = r8.build()     // Catch: java.lang.Throwable -> L103
            r7.release()     // Catch: java.lang.NumberFormatException -> L10d
            return r8
        L103:
            r8 = move-exception
            goto L109
        L105:
            r7.release()     // Catch: java.lang.NumberFormatException -> L10d
            return r2
        L109:
            r7.release()     // Catch: java.lang.NumberFormatException -> L10d
            throw r8     // Catch: java.lang.NumberFormatException -> L10d
        L10d:
            return r2
    }

    public final java.lang.Object f(com.apple.android.medialibrary.library.MediaLibrary r7, int r8, p150gi.c r9) {
            r6 = this;
            boolean r0 = r9 instanceof p031b7.C3077o
            if (r0 == 0) goto L13
            r0 = r9
            b7.o r0 = (p031b7.C3077o) r0
            int r1 = r0.f35317c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35317c = r1
            goto L18
        L13:
            b7.o r0 = new b7.o
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.f35315a
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35317c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r6)
            goto L94
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r6)
            N6.a$b r6 = new N6.a$b
            r6.<init>()
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r6.b(r1)
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r6.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r6.e(r1)
            N6.l$a r1 = N6.l.a.BY_RECENTLY_ADDED
            N6.l$b r3 = N6.l.b.DESCENDING_ORDER
            N6.l r4 = new N6.l
            r4.<init>(r1, r3)
            r6.f13176a = r4
            N6.j r4 = new N6.j
            r4.<init>(r8)
            r6.f13177b = r4
            N6.i$a r4 = new N6.i$a
            r4.<init>()
            N6.l r5 = new N6.l
            r5.<init>(r1, r3)
            r4.f13176a = r5
            N6.j r1 = new N6.j
            r1.<init>(r8)
            r4.f13177b = r1
            r4.f13197p = r2
            r4.f13195n = r2
            F.a r8 = new F.a
            r1 = 2
            r8.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            N6.g r6 = r6.a()
            r8.put(r1, r6)
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            N6.g r1 = r4.a()
            r8.put(r6, r1)
            zh.m r6 = r7.j(r8)
            r0.f35317c = r2
            java.lang.Object r6 = com.apple.android.music.utils.P0.a(r6, r0)
            if (r6 != r9) goto L94
            return r9
        L94:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }

    public final java.lang.Object g(com.apple.android.music.model.CollectionItemView[] r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p031b7.C3078p
            if (r0 == 0) goto L13
            r0 = r10
            b7.p r0 = (p031b7.C3078p) r0
            int r1 = r0.f35326j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35326j = r1
            goto L18
        L13:
            b7.p r0 = new b7.p
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r8 = r0.f35324g
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f35326j
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L50
            if (r1 == r2) goto L46
            if (r1 != r4) goto L3e
            java.util.Collection r9 = r0.f35323f
            java.util.Collection r9 = (java.util.Collection) r9
            M6.d r1 = r0.f35322e
            java.util.Iterator r2 = r0.f35321d
            java.util.Collection r5 = r0.f35320c
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.Object r6 = r0.f35319b
            v6.a r6 = (p434v6.a) r6
            com.apple.android.medialibrary.library.MediaLibrary r7 = r0.f35318a
            p020ai.r.b(r8)
            goto L113
        L3e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L46:
            java.lang.Object r9 = r0.f35319b
            java.util.List r9 = (java.util.List) r9
            com.apple.android.medialibrary.library.MediaLibrary r1 = r0.f35318a
            p020ai.r.b(r8)
            goto L9b
        L50:
            p020ai.r.b(r8)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r9 == 0) goto L71
            java.util.ArrayList r8 = new java.util.ArrayList
            int r5 = r9.length
            r8.<init>(r5)
            int r5 = r9.length
            r6 = 0
        L61:
            if (r6 >= r5) goto L6f
            r7 = r9[r6]
            M6.d r7 = M6.d.a(r7)
            r8.add(r7)
            int r6 = r6 + 1
            goto L61
        L6f:
            r9 = r8
            goto L72
        L71:
            r9 = r3
        L72:
            if (r9 == 0) goto L12f
            boolean r8 = r9.isEmpty()
            if (r8 == 0) goto L7c
            goto L12f
        L7c:
            if (r1 == 0) goto L12f
            r8 = r1
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            boolean r5 = r8.r()
            if (r5 != 0) goto L89
            goto L12f
        L89:
            zh.m r8 = r8.q(r9)
            r0.f35318a = r1
            r0.f35319b = r9
            r0.f35326j = r2
            java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r0)
            if (r8 != r10) goto L9b
            goto L111
        L9b:
            java.lang.String r2 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r8, r2)
            v6.a r8 = (p434v6.a) r8
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r9, r5)
            r2.<init>(r5)
            java.util.Iterator r9 = r9.iterator()
            r6 = r2
            r2 = r9
            r9 = r6
            r6 = r8
            r7 = r1
        Lb8:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L12c
            java.lang.Object r8 = r2.next()
            r1 = r8
            M6.d r1 = (M6.d) r1
            java.util.Vector r8 = r6.a(r1)
            if (r8 == 0) goto Ld1
            java.lang.Object r8 = p042bi.v.d0(r8)
            v6.a$a r8 = (p434v6.a.C0853a) r8
        Ld1:
            java.util.Vector r8 = r6.a(r1)
            if (r8 == 0) goto Ldd
            java.lang.Object r8 = p042bi.v.d0(r8)
            v6.a$a r8 = (p434v6.a.C0853a) r8
        Ldd:
            java.util.Vector r8 = r6.a(r1)
            if (r8 == 0) goto Lf2
            java.lang.Object r8 = p042bi.v.d0(r8)
            v6.a$a r8 = (p434v6.a.C0853a) r8
            if (r8 == 0) goto Lf2
            java.lang.String r8 = r8.f77396b
            if (r8 != 0) goto Lf0
            goto Lf2
        Lf0:
            r5 = r9
            goto L127
        Lf2:
            java.util.List r8 = Bd.c.l(r1)
            zh.m r8 = r7.q(r8)
            r0.f35318a = r7
            r0.f35319b = r6
            r5 = r9
            java.util.Collection r5 = (java.util.Collection) r5
            r0.f35320c = r5
            r0.f35321d = r2
            r0.f35322e = r1
            r0.f35323f = r5
            r0.f35326j = r4
            java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r0)
            if (r8 != r10) goto L112
        L111:
            return r10
        L112:
            r5 = r9
        L113:
            v6.a r8 = (p434v6.a) r8
            java.util.Vector r8 = r8.a(r1)
            if (r8 == 0) goto L126
            java.lang.Object r8 = p042bi.v.d0(r8)
            v6.a$a r8 = (p434v6.a.C0853a) r8
            if (r8 == 0) goto L126
            java.lang.String r8 = r8.f77396b
            goto L127
        L126:
            r8 = r3
        L127:
            r9.add(r8)
            r9 = r5
            goto Lb8
        L12c:
            java.util.List r9 = (java.util.List) r9
            return r9
        L12f:
            bi.x r8 = p042bi.x.f36258a
            return r8
    }

    public final java.io.Serializable h(java.util.List r8, com.apple.android.medialibrary.library.MediaLibrary r9, p150gi.c r10) {
            r7 = this;
            boolean r0 = r10 instanceof p031b7.C3079q
            if (r0 == 0) goto L14
            r0 = r10
            b7.q r0 = (p031b7.C3079q) r0
            int r1 = r0.f35331e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35331e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.q r0 = new b7.q
            r0.<init>(r7, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f35329c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35331e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            p020ai.r.b(r10)     // Catch: java.lang.NumberFormatException -> Lc0
            goto Lbd
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            b7.B r7 = r6.f35328b
            java.util.List r8 = r6.f35327a
            java.util.List r8 = (java.util.List) r8
            p020ai.r.b(r10)     // Catch: java.lang.NumberFormatException -> Lc0
        L3e:
            r1 = r7
            r5 = r8
            goto La5
        L41:
            p020ai.r.b(r10)
            int r10 = r8.size()
            int r10 = r10 - r3
            java.lang.Object r10 = r8.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            Gj.n r1 = new Gj.n
            java.lang.String r4 = "-"
            r1.<init>(r4)
            java.util.List r10 = r1.h(r2, r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r10 = r10.toArray(r1)
            java.lang.String[] r10 = (java.lang.String[]) r10
            int r1 = r10.length
            if (r1 >= r2) goto L6e
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L6e:
            r10 = r10[r3]     // Catch: java.lang.NumberFormatException -> Lc0
            long r4 = java.lang.Long.parseLong(r10)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.a$b r10 = new N6.a$b     // Catch: java.lang.NumberFormatException -> Lc0
            r10.<init>()     // Catch: java.lang.NumberFormatException -> Lc0
            N6.g$c r1 = N6.g.c.MediaTypeSong     // Catch: java.lang.NumberFormatException -> Lc0
            r10.e(r1)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM     // Catch: java.lang.NumberFormatException -> Lc0
            r10.d(r1)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION     // Catch: java.lang.NumberFormatException -> Lc0
            r10.b(r1)     // Catch: java.lang.NumberFormatException -> Lc0
            r1 = 6
            M6.d r1 = F9.o.h(r1, r4)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.g r10 = r10.a()     // Catch: java.lang.NumberFormatException -> Lc0
            zh.m r9 = r9.t(r1, r10)     // Catch: java.lang.NumberFormatException -> Lc0
            r10 = r8
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35327a = r10     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35328b = r7     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35331e = r3     // Catch: java.lang.NumberFormatException -> Lc0
            java.lang.Object r10 = com.apple.android.music.utils.P0.a(r9, r6)     // Catch: java.lang.NumberFormatException -> Lc0
            if (r10 != r0) goto L3e
            goto Lbc
        La5:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r10, r7)     // Catch: java.lang.NumberFormatException -> Lc0
            com.apple.android.medialibrary.results.l r10 = (com.apple.android.medialibrary.results.l) r10     // Catch: java.lang.NumberFormatException -> Lc0
            r7 = 0
            r6.f35327a = r7     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35328b = r7     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35331e = r2     // Catch: java.lang.NumberFormatException -> Lc0
            r3 = 0
            r4 = 2
            r2 = r10
            java.io.Serializable r10 = r1.d(r2, r3, r4, r5, r6)     // Catch: java.lang.NumberFormatException -> Lc0
            if (r10 != r0) goto Lbd
        Lbc:
            return r0
        Lbd:
            java.util.ArrayList r10 = (java.util.ArrayList) r10     // Catch: java.lang.NumberFormatException -> Lc0
            return r10
        Lc0:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
    }

    public final java.lang.Object i(java.util.List r19, int r20, com.apple.android.medialibrary.library.MediaLibrary r21, p150gi.c r22) {
            r18 = this;
            r0 = r18
            r1 = r21
            r2 = r22
            boolean r3 = r2 instanceof p031b7.r
            if (r3 == 0) goto L19
            r3 = r2
            b7.r r3 = (p031b7.r) r3
            int r4 = r3.f35339h
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f35339h = r4
            goto L1e
        L19:
            b7.r r3 = new b7.r
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.f35337f
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f35339h
            r6 = 3
            r7 = 2
            r8 = 1
            if (r5 == 0) goto L61
            if (r5 == r8) goto L4d
            if (r5 == r7) goto L3b
            if (r5 != r6) goto L33
            p020ai.r.b(r2)
            return r2
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            boolean r0 = r3.f35336e
            int r1 = r3.f35335d
            com.apple.android.medialibrary.library.MediaLibrary r5 = r3.f35334c
            java.util.List r7 = r3.f35333b
            java.util.List r7 = (java.util.List) r7
            b7.B r9 = r3.f35332a
            p020ai.r.b(r2)
            r10 = r7
            r7 = r9
            goto La5
        L4d:
            int r0 = r3.f35335d
            com.apple.android.medialibrary.library.MediaLibrary r1 = r3.f35334c
            java.util.List r5 = r3.f35333b
            java.util.List r5 = (java.util.List) r5
            b7.B r9 = r3.f35332a
            p020ai.r.b(r2)
            r17 = r2
            r2 = r0
            r0 = r9
            r9 = r17
            goto L82
        L61:
            p020ai.r.b(r2)
            java.util.Objects.toString(r19)
            r3.f35332a = r0
            r2 = r19
            java.util.List r2 = (java.util.List) r2
            r3.f35333b = r2
            r3.f35334c = r1
            r2 = r20
            r3.f35335d = r2
            r3.f35339h = r8
            java.lang.Object r5 = r0.c(r1, r8, r3)
            if (r5 != r4) goto L7f
            goto L12d
        L7f:
            r9 = r5
            r5 = r19
        L82:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r3.f35332a = r0
            r10 = r5
            java.util.List r10 = (java.util.List) r10
            r3.f35333b = r10
            r3.f35334c = r1
            r3.f35335d = r2
            r3.f35336e = r9
            r3.f35339h = r7
            java.lang.Object r7 = r0.b(r1, r8, r3)
            if (r7 != r4) goto L9f
            goto L12d
        L9f:
            r10 = r5
            r5 = r1
            r1 = r2
            r2 = r7
            r7 = r0
            r0 = r9
        La5:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            int r9 = r10.size()
            if (r9 > r1) goto L11d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r2 != 0) goto Ld5
            b7.H r2 = r7.f35113b
            com.apple.android.music.player.MediaPlaybackService r3 = r7.f35112a
            r4 = 2132019212(0x7f14080c, float:1.9676753E38)
            java.lang.String r12 = r3.getString(r4)
            r2.getClass()
            r9 = 0
            java.lang.String r11 = "playlists"
            r13 = 1
            r14 = 1
            r15 = 0
            r16 = 0
            z3.w r2 = p031b7.H.e(r9, r10, r11, r12, r13, r14, r15, r16)
            r1.add(r2)
        Ld5:
            if (r0 != 0) goto L11c
            b7.H r0 = r7.f35113b
            com.apple.android.music.player.MediaPlaybackService r2 = r7.f35112a
            r3 = 2132017679(0x7f14020f, float:1.9673643E38)
            java.lang.String r12 = r2.getString(r3)
            r0.getClass()
            r9 = 0
            java.lang.String r11 = "artists"
            r13 = 1
            r14 = 1
            r15 = 0
            r16 = 0
            z3.w r0 = p031b7.H.e(r9, r10, r11, r12, r13, r14, r15, r16)
            r1.add(r0)
            r0 = 2132017549(0x7f14018d, float:1.967338E38)
            java.lang.String r12 = r2.getString(r0)
            b7.H r0 = r7.f35113b
            r0.getClass()
            java.lang.String r11 = "albums"
            z3.w r3 = p031b7.H.e(r9, r10, r11, r12, r13, r14, r15, r16)
            r1.add(r3)
            r3 = 2132019892(0x7f140ab4, float:1.9678132E38)
            java.lang.String r12 = r2.getString(r3)
            r0.getClass()
            java.lang.String r11 = "songs"
            z3.w r0 = p031b7.H.e(r9, r10, r11, r12, r13, r14, r15, r16)
            r1.add(r0)
        L11c:
            return r1
        L11d:
            int r1 = r1 + r8
            r0 = 0
            r3.f35332a = r0
            r3.f35333b = r0
            r3.f35334c = r0
            r3.f35339h = r6
            java.io.Serializable r0 = r7.j(r10, r1, r5, r3)
            if (r0 != r4) goto L12e
        L12d:
            return r4
        L12e:
            return r0
    }

    public final java.io.Serializable j(java.util.List r9, int r10, com.apple.android.medialibrary.library.MediaLibrary r11, p150gi.c r12) {
            r8 = this;
            boolean r0 = r12 instanceof p031b7.C3080s
            if (r0 == 0) goto L14
            r0 = r12
            b7.s r0 = (p031b7.C3080s) r0
            int r1 = r0.f35345f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35345f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.s r0 = new b7.s
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f35343d
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35345f
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L69
            if (r1 == r5) goto L5c
            if (r1 == r4) goto L50
            if (r1 == r3) goto L43
            if (r1 != r2) goto L3b
            java.lang.String r8 = r6.f35342c
            java.util.List r9 = r6.f35341b
            java.util.List r9 = (java.util.List) r9
            b7.B r10 = r6.f35340a
            p020ai.r.b(r12)
            goto L113
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            java.lang.String r8 = r6.f35342c
            java.util.List r9 = r6.f35341b
            java.util.List r9 = (java.util.List) r9
            b7.B r10 = r6.f35340a
            p020ai.r.b(r12)
            goto Ld7
        L50:
            java.lang.String r8 = r6.f35342c
            java.util.List r9 = r6.f35341b
            java.util.List r9 = (java.util.List) r9
            b7.B r10 = r6.f35340a
            p020ai.r.b(r12)
            goto Lb1
        L5c:
            java.lang.String r8 = r6.f35342c
            java.util.List r9 = r6.f35341b
            java.util.List r9 = (java.util.List) r9
            b7.B r10 = r6.f35340a
            p020ai.r.b(r12)
            goto Lfa
        L69:
            p020ai.r.b(r12)
            java.lang.Object r12 = p042bi.v.l0(r9)
            java.lang.String r12 = (java.lang.String) r12
            r9.toString()
            int r1 = r12.hashCode()
            r7 = -1865828127(0xffffffff90c9b8e1, float:-7.956537E-29)
            if (r1 == r7) goto Lda
            r7 = -1415163932(0xffffffffaba64fe4, float:-1.1817184E-12)
            if (r1 == r7) goto Lb6
            r3 = -732362228(0xffffffffd4590a0c, float:-3.7287058E12)
            if (r1 == r3) goto L8c
        L88:
            r1 = r8
            r4 = r11
            goto Lfd
        L8c:
            java.lang.String r1 = "artists"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L95
            goto L88
        L95:
            r6.f35340a = r8
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            r6.f35341b = r1
            r6.f35342c = r12
            r6.f35345f = r4
            r5 = 1
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            java.lang.Object r8 = r1.m(r2, r3, r4, r5, r6)
            if (r8 != r0) goto Lad
            goto L10e
        Lad:
            r10 = r12
            r12 = r8
            r8 = r10
            r10 = r1
        Lb1:
            java.util.ArrayList r12 = (java.util.ArrayList) r12
        Lb3:
            r1 = r9
            goto L116
        Lb6:
            r1 = r8
            r4 = r11
            java.lang.String r8 = "albums"
            boolean r8 = r12.equals(r8)
            if (r8 != 0) goto Lc1
            goto Lfd
        Lc1:
            r6.f35340a = r1
            r8 = r9
            java.util.List r8 = (java.util.List) r8
            r6.f35341b = r8
            r6.f35342c = r12
            r6.f35345f = r3
            java.lang.Object r8 = r1.l(r9, r4, r5, r6)
            if (r8 != r0) goto Ld3
            goto L10e
        Ld3:
            r10 = r12
            r12 = r8
            r8 = r10
            r10 = r1
        Ld7:
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            goto Lb3
        Lda:
            r1 = r8
            r4 = r11
            java.lang.String r8 = "playlists"
            boolean r8 = r12.equals(r8)
            if (r8 == 0) goto Lfd
            r6.f35340a = r1
            r8 = r9
            java.util.List r8 = (java.util.List) r8
            r6.f35341b = r8
            r6.f35342c = r12
            r6.f35345f = r5
            java.lang.Object r8 = r1.n(r9, r4, r5, r6)
            if (r8 != r0) goto Lf6
            goto L10e
        Lf6:
            r10 = r12
            r12 = r8
            r8 = r10
            r10 = r1
        Lfa:
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            goto Lb3
        Lfd:
            r6.f35340a = r1
            r8 = r9
            java.util.List r8 = (java.util.List) r8
            r6.f35341b = r8
            r6.f35342c = r12
            r6.f35345f = r2
            java.lang.Object r8 = r1.p(r9, r4, r5, r6)
            if (r8 != r0) goto L10f
        L10e:
            return r0
        L10f:
            r10 = r12
            r12 = r8
            r8 = r10
            r10 = r1
        L113:
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            goto Lb3
        L116:
            java.lang.String r9 = "songs"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L14a
            b7.H r0 = r10.f35113b
            com.apple.android.music.player.MediaPlaybackService r8 = r10.f35112a
            r9 = 2132018672(0x7f1405f0, float:1.9675657E38)
            java.lang.String r3 = r8.getString(r9)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r8)
            java.lang.Integer r4 = new java.lang.Integer
            r8 = 2131231672(0x7f0803b8, float:1.8079432E38)
            r4.<init>(r8)
            r5 = 160(0xa0, float:2.24E-43)
            java.lang.String r2 = "downloaded_music"
            z3.w r8 = p031b7.H.f(r0, r1, r2, r3, r4, r5)
            z3.w[] r8 = new p509z3.C7059w[]{r8}
            java.util.ArrayList r8 = p042bi.o.p(r8)
            r8.addAll(r12)
            return r8
        L14a:
            return r12
    }

    public final java.lang.Object k(int r12, p150gi.c r13, java.util.List r14) {
            r11 = this;
            boolean r0 = r13 instanceof p031b7.C3081t
            if (r0 == 0) goto L14
            r0 = r13
            b7.t r0 = (p031b7.C3081t) r0
            int r1 = r0.f35354j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35354j = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.t r0 = new b7.t
            r0.<init>(r11, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.f35352g
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35354j
            r2 = 0
            switch(r1) {
                case 0: goto L80;
                case 1: goto L6b;
                case 2: goto L55;
                case 3: goto L40;
                case 4: goto L3c;
                case 5: goto L38;
                case 6: goto L34;
                case 7: goto L30;
                case 8: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2c:
            p020ai.r.b(r13)
            return r13
        L30:
            p020ai.r.b(r13)
            return r13
        L34:
            p020ai.r.b(r13)
            return r13
        L38:
            p020ai.r.b(r13)
            return r13
        L3c:
            p020ai.r.b(r13)
            return r13
        L40:
            boolean r11 = r6.f35351f
            boolean r12 = r6.f35350e
            java.lang.Object r14 = r6.f35348c
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            java.util.List r0 = r6.f35347b
            java.util.List r0 = (java.util.List) r0
            b7.B r1 = r6.f35346a
            p020ai.r.b(r13)
            r6 = r1
            r1 = r0
            goto L100
        L55:
            boolean r11 = r6.f35350e
            java.util.ArrayList r12 = r6.f35349d
            java.lang.Object r14 = r6.f35348c
            com.apple.android.medialibrary.library.MediaLibrary r14 = (com.apple.android.medialibrary.library.MediaLibrary) r14
            java.util.List r1 = r6.f35347b
            java.util.List r1 = (java.util.List) r1
            b7.B r3 = r6.f35346a
            p020ai.r.b(r13)
            r10 = r12
            r12 = r11
            r11 = r10
            goto Lda
        L6b:
            java.util.ArrayList r11 = r6.f35349d
            java.lang.Object r12 = r6.f35348c
            com.apple.android.medialibrary.library.MediaLibrary r12 = (com.apple.android.medialibrary.library.MediaLibrary) r12
            java.util.List r14 = r6.f35347b
            java.util.List r14 = (java.util.List) r14
            b7.B r1 = r6.f35346a
            p020ai.r.b(r13)
            r10 = r12
            r12 = r11
            r11 = r1
            r1 = r14
            r14 = r10
            goto Lb7
        L80:
            p020ai.r.b(r13)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L21c
            r13 = r4
            com.apple.android.medialibrary.library.a r13 = (com.apple.android.medialibrary.library.a) r13
            boolean r13 = r13.r()
            if (r13 != 0) goto L94
            goto L21c
        L94:
            int r13 = r14.size()
            r1 = 1
            if (r12 < r13) goto L19e
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r6.f35346a = r11
            r13 = r14
            java.util.List r13 = (java.util.List) r13
            r6.f35347b = r13
            r6.f35348c = r4
            r6.f35349d = r12
            r6.f35354j = r1
            java.lang.Object r13 = r11.c(r4, r2, r6)
            if (r13 != r0) goto Lb5
            goto L21a
        Lb5:
            r1 = r14
            r14 = r4
        Lb7:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r6.f35346a = r11
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            r6.f35347b = r3
            r6.f35348c = r14
            r6.f35349d = r12
            r6.f35350e = r13
            r3 = 2
            r6.f35354j = r3
            java.lang.Object r3 = r11.a(r14, r6)
            if (r3 != r0) goto Ld5
            goto L21a
        Ld5:
            r10 = r3
            r3 = r11
            r11 = r12
            r12 = r13
            r13 = r10
        Lda:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r6.f35346a = r3
            r4 = r1
            java.util.List r4 = (java.util.List) r4
            r6.f35347b = r4
            r6.f35348c = r11
            r4 = 0
            r6.f35349d = r4
            r6.f35350e = r12
            r6.f35351f = r13
            r4 = 3
            r6.f35354j = r4
            java.lang.Object r14 = r3.b(r14, r2, r6)
            if (r14 != r0) goto Lfb
            goto L21a
        Lfb:
            r6 = r14
            r14 = r11
            r11 = r13
            r13 = r6
            r6 = r3
        L100:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            b7.H r0 = r6.f35113b
            com.apple.android.music.player.MediaPlaybackService r8 = r6.f35112a
            r2 = 2132019729(0x7f140a11, float:1.9677801E38)
            java.lang.String r3 = r8.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r2)
            java.lang.String r2 = "songs"
            r4 = 0
            r5 = 224(0xe0, float:3.14E-43)
            z3.w r0 = p031b7.H.f(r0, r1, r2, r3, r4, r5)
            r14.add(r0)
            r0 = 2132019297(0x7f140861, float:1.9676925E38)
            java.lang.String r3 = r8.getString(r0)
            b7.H r9 = r6.f35113b
            r9.getClass()
            r0 = 0
            java.lang.String r2 = "recently_added"
            r4 = 2
            r5 = 2
            r6 = 0
            r7 = 0
            z3.w r0 = p031b7.H.e(r0, r1, r2, r3, r4, r5, r6, r7)
            r14.add(r0)
            if (r13 != 0) goto L156
            r13 = 2132019212(0x7f14080c, float:1.9676753E38)
            java.lang.String r3 = r8.getString(r13)
            r9.getClass()
            r0 = 0
            java.lang.String r2 = "playlists"
            r4 = 1
            r5 = 1
            r6 = 0
            r7 = 0
            z3.w r13 = p031b7.H.e(r0, r1, r2, r3, r4, r5, r6, r7)
            r14.add(r13)
        L156:
            if (r12 != 0) goto L183
            r12 = 2132017679(0x7f14020f, float:1.9673643E38)
            java.lang.String r3 = r8.getString(r12)
            r9.getClass()
            r0 = 0
            java.lang.String r2 = "artists"
            r4 = 1
            r5 = 1
            r6 = 0
            r7 = 0
            z3.w r12 = p031b7.H.e(r0, r1, r2, r3, r4, r5, r6, r7)
            r14.add(r12)
            r12 = 2132017549(0x7f14018d, float:1.967338E38)
            java.lang.String r3 = r8.getString(r12)
            r9.getClass()
            java.lang.String r2 = "albums"
            z3.w r12 = p031b7.H.e(r0, r1, r2, r3, r4, r5, r6, r7)
            r14.add(r12)
        L183:
            if (r11 != 0) goto L19d
            r11 = 2132018311(0x7f140487, float:1.9674925E38)
            java.lang.String r3 = r8.getString(r11)
            r9.getClass()
            r0 = 0
            java.lang.String r2 = "offline_content"
            r4 = 1
            r5 = 1
            r6 = 0
            r7 = 0
            z3.w r11 = p031b7.H.e(r0, r1, r2, r3, r4, r5, r6, r7)
            r14.add(r11)
        L19d:
            return r14
        L19e:
            java.lang.Object r13 = r14.get(r12)
            java.lang.String r13 = (java.lang.String) r13
            int r3 = r13.hashCode()
            switch(r3) {
                case -1991616995: goto L201;
                case -1865828127: goto L1ed;
                case -1415163932: goto L1d9;
                case -732362228: goto L1c0;
                case 140963625: goto L1ac;
                default: goto L1ab;
            }
        L1ab:
            goto L209
        L1ac:
            java.lang.String r12 = "recently_added"
            boolean r12 = r13.equals(r12)
            if (r12 != 0) goto L1b5
            goto L209
        L1b5:
            r12 = 7
            r6.f35354j = r12
            java.lang.Object r11 = r11.o(r14, r4, r6)
            if (r11 != r0) goto L1bf
            goto L21a
        L1bf:
            return r11
        L1c0:
            java.lang.String r2 = "artists"
            boolean r13 = r13.equals(r2)
            if (r13 != 0) goto L1c9
            goto L209
        L1c9:
            int r3 = r12 + 1
            r12 = 5
            r6.f35354j = r12
            r5 = 0
            r1 = r11
            r2 = r14
            java.lang.Object r11 = r1.m(r2, r3, r4, r5, r6)
            if (r11 != r0) goto L1d8
            goto L21a
        L1d8:
            return r11
        L1d9:
            java.lang.String r12 = "albums"
            boolean r12 = r13.equals(r12)
            if (r12 != 0) goto L1e2
            goto L209
        L1e2:
            r12 = 6
            r6.f35354j = r12
            java.lang.Object r11 = r11.l(r14, r4, r2, r6)
            if (r11 != r0) goto L1ec
            goto L21a
        L1ec:
            return r11
        L1ed:
            java.lang.String r12 = "playlists"
            boolean r12 = r13.equals(r12)
            if (r12 != 0) goto L1f6
            goto L209
        L1f6:
            r12 = 4
            r6.f35354j = r12
            java.lang.Object r11 = r11.n(r14, r4, r2, r6)
            if (r11 != r0) goto L200
            goto L21a
        L200:
            return r11
        L201:
            java.lang.String r2 = "offline_content"
            boolean r13 = r13.equals(r2)
            if (r13 != 0) goto L20f
        L209:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            return r11
        L20f:
            int r12 = r12 + r1
            r13 = 8
            r6.f35354j = r13
            java.lang.Object r11 = r11.i(r14, r12, r4, r6)
            if (r11 != r0) goto L21b
        L21a:
            return r0
        L21b:
            return r11
        L21c:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            return r11
    }

    public final java.lang.Object l(java.util.List r8, com.apple.android.medialibrary.library.MediaLibrary r9, boolean r10, p150gi.c r11) {
            r7 = this;
            boolean r0 = r11 instanceof p031b7.C3082u
            if (r0 == 0) goto L14
            r0 = r11
            b7.u r0 = (p031b7.C3082u) r0
            int r1 = r0.f35359e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35359e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.u r0 = new b7.u
            r0.<init>(r7, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f35357c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35359e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p020ai.r.b(r11)
            return r11
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            b7.B r7 = r6.f35356b
            java.util.List r8 = r6.f35355a
            java.util.List r8 = (java.util.List) r8
            p020ai.r.b(r11)
        L3d:
            r1 = r7
            r5 = r8
            goto L90
        L40:
            p020ai.r.b(r11)
            java.util.Objects.toString(r8)
            N6.a$b r11 = new N6.a$b
            r11.<init>()
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r11.d(r1)
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r11.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r11.e(r1)
            r1 = 0
            r11.f13139p = r1
            r11.f13181f = r3
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            N6.l r1 = com.apple.android.music.library.model.LibraryQueryHelper.getLibrarySectionSortDescriptor(r1)
            r11.f13176a = r1
            N6.j r1 = new N6.j
            r4 = 500(0x1f4, float:7.0E-43)
            r1.<init>(r4)
            r11.f13177b = r1
            if (r10 == 0) goto L78
            N6.g$a r10 = N6.g.a.Downloaded
            r11.f13178c = r10
            r11.f13138o = r10
        L78:
            N6.g r10 = r11.a()
            zh.m r9 = r9.v(r10)
            r10 = r8
            java.util.List r10 = (java.util.List) r10
            r6.f35355a = r10
            r6.f35356b = r7
            r6.f35359e = r3
            java.lang.Object r11 = com.apple.android.music.utils.P0.a(r9, r6)
            if (r11 != r0) goto L3d
            goto La7
        L90:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r11, r7)
            com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11
            r7 = 0
            r6.f35355a = r7
            r6.f35356b = r7
            r6.f35359e = r2
            r3 = 0
            r4 = 1
            r2 = r11
            java.io.Serializable r7 = r1.d(r2, r3, r4, r5, r6)
            if (r7 != r0) goto La8
        La7:
            return r0
        La8:
            return r7
    }

    public final java.lang.Object m(java.util.List r7, int r8, com.apple.android.medialibrary.library.MediaLibrary r9, boolean r10, p150gi.c r11) {
            r6 = this;
            boolean r0 = r11 instanceof p031b7.C3083v
            if (r0 == 0) goto L14
            r0 = r11
            b7.v r0 = (p031b7.C3083v) r0
            int r1 = r0.f35364e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35364e = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            b7.v r0 = new b7.v
            r0.<init>(r6, r11)
            goto L12
        L1a:
            java.lang.Object r0 = r11.f35362c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r11.f35364e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            p020ai.r.b(r0)
            return r0
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p020ai.r.b(r0)
            return r0
        L3b:
            b7.B r6 = r11.f35361b
            java.util.List r7 = r11.f35360a
            java.util.List r7 = (java.util.List) r7
            p020ai.r.b(r0)
        L44:
            r10 = r7
            goto L87
        L46:
            p020ai.r.b(r0)
            java.util.Objects.toString(r7)
            int r0 = r7.size()
            if (r8 < r0) goto L9f
            N6.b$a r8 = new N6.b$a
            r8.<init>()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            N6.l r0 = com.apple.android.music.library.model.LibraryQueryHelper.getLibrarySectionSortDescriptor(r0)
            r8.f13176a = r0
            N6.j r0 = new N6.j
            r2 = 500(0x1f4, float:7.0E-43)
            r0.<init>(r2)
            r8.f13177b = r0
            if (r10 == 0) goto L6e
            N6.g$a r10 = N6.g.a.Downloaded
            r8.f13178c = r10
        L6e:
            N6.b r10 = new N6.b
            r10.<init>(r8)
            zh.m r8 = r9.h(r10)
            r9 = r7
            java.util.List r9 = (java.util.List) r9
            r11.f35360a = r9
            r11.f35361b = r6
            r11.f35364e = r5
            java.lang.Object r0 = com.apple.android.music.utils.P0.a(r8, r11)
            if (r0 != r1) goto L44
            goto La7
        L87:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r0, r7)
            r7 = r0
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
            r8 = 0
            r11.f35360a = r8
            r11.f35361b = r8
            r11.f35364e = r4
            r9 = 2
            java.io.Serializable r6 = r6.d(r7, r8, r9, r10, r11)
            if (r6 != r1) goto L9e
            goto La7
        L9e:
            return r6
        L9f:
            r11.f35364e = r3
            java.io.Serializable r6 = r6.h(r7, r9, r11)
            if (r6 != r1) goto La8
        La7:
            return r1
        La8:
            return r6
    }

    public final java.lang.Object n(java.util.List r8, com.apple.android.medialibrary.library.MediaLibrary r9, boolean r10, p150gi.c r11) {
            r7 = this;
            boolean r0 = r11 instanceof p031b7.C3084w
            if (r0 == 0) goto L14
            r0 = r11
            b7.w r0 = (p031b7.C3084w) r0
            int r1 = r0.f35369e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35369e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.w r0 = new b7.w
            r0.<init>(r7, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f35367c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35369e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p020ai.r.b(r11)
            return r11
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            b7.B r7 = r6.f35366b
            java.util.List r8 = r6.f35365a
            java.util.List r8 = (java.util.List) r8
            p020ai.r.b(r11)
        L3d:
            r1 = r7
            r5 = r8
            goto L7a
        L40:
            p020ai.r.b(r11)
            java.util.Objects.toString(r8)
            N6.i$a r11 = new N6.i$a
            r11.<init>()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            N6.l r1 = com.apple.android.music.library.model.LibraryQueryHelper.getLibrarySectionSortDescriptor(r1)
            r11.f13176a = r1
            N6.j r1 = new N6.j
            r4 = 500(0x1f4, float:7.0E-43)
            r1.<init>(r4)
            r11.f13177b = r1
            if (r10 == 0) goto L62
            N6.g$a r10 = N6.g.a.Downloaded
            r11.f13178c = r10
        L62:
            N6.g r10 = r11.a()
            zh.m r9 = r9.R(r10)
            r10 = r8
            java.util.List r10 = (java.util.List) r10
            r6.f35365a = r10
            r6.f35366b = r7
            r6.f35369e = r3
            java.lang.Object r11 = com.apple.android.music.utils.P0.a(r9, r6)
            if (r11 != r0) goto L3d
            goto L91
        L7a:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r11, r7)
            com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11
            r7 = 0
            r6.f35365a = r7
            r6.f35366b = r7
            r6.f35369e = r2
            r3 = 0
            r4 = 1
            r2 = r11
            java.io.Serializable r7 = r1.d(r2, r3, r4, r5, r6)
            if (r7 != r0) goto L92
        L91:
            return r0
        L92:
            return r7
    }

    public final java.lang.Object o(java.util.List r8, com.apple.android.medialibrary.library.MediaLibrary r9, p150gi.c r10) {
            r7 = this;
            boolean r0 = r10 instanceof p031b7.C3085x
            if (r0 == 0) goto L14
            r0 = r10
            b7.x r0 = (p031b7.C3085x) r0
            int r1 = r0.f35375f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35375f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.x r0 = new b7.x
            r0.<init>(r7, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f35373d
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35375f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L43
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p020ai.r.b(r10)
            return r10
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            b7.B r7 = r6.f35372c
            java.util.List r8 = r6.f35371b
            java.util.List r8 = (java.util.List) r8
            b7.B r9 = r6.f35370a
            p020ai.r.b(r10)
            r1 = r7
            r7 = r9
        L41:
            r5 = r8
            goto L5f
        L43:
            p020ai.r.b(r10)
            java.util.Objects.toString(r8)
            r6.f35370a = r7
            r10 = r8
            java.util.List r10 = (java.util.List) r10
            r6.f35371b = r10
            r6.f35372c = r7
            r6.f35375f = r3
            r10 = 12
            java.lang.Object r10 = r7.f(r9, r10, r6)
            if (r10 != r0) goto L5d
            goto L7b
        L5d:
            r1 = r7
            goto L41
        L5f:
            com.apple.android.medialibrary.results.l r10 = (com.apple.android.medialibrary.results.l) r10
            com.apple.android.music.player.MediaPlaybackService r7 = r7.f35112a
            r8 = 2132019297(0x7f140861, float:1.9676925E38)
            java.lang.String r3 = r7.getString(r8)
            r7 = 0
            r6.f35370a = r7
            r6.f35371b = r7
            r6.f35372c = r7
            r6.f35375f = r2
            r4 = 2
            r2 = r10
            java.io.Serializable r7 = r1.d(r2, r3, r4, r5, r6)
            if (r7 != r0) goto L7c
        L7b:
            return r0
        L7c:
            return r7
    }

    public final java.lang.Object p(java.util.List r9, com.apple.android.medialibrary.library.MediaLibrary r10, boolean r11, p150gi.c r12) {
            r8 = this;
            boolean r0 = r12 instanceof p031b7.C3086y
            if (r0 == 0) goto L14
            r0 = r12
            b7.y r0 = (p031b7.C3086y) r0
            int r1 = r0.f35380e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35380e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.y r0 = new b7.y
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f35378c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35380e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p020ai.r.b(r12)
            return r12
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            b7.B r8 = r6.f35377b
            java.util.List r9 = r6.f35376a
            java.util.List r9 = (java.util.List) r9
            p020ai.r.b(r12)
        L3d:
            r1 = r8
            r5 = r9
            goto L9c
        L40:
            p020ai.r.b(r12)
            java.util.Objects.toString(r9)
            N6.f$a r12 = new N6.f$a
            r12.<init>()
            N6.d r1 = new N6.d
            r1.<init>()
            boolean r4 = p202ja.U.c()
            r4 = r4 ^ r3
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r5 = r1.f13147a
            r5.setRestrictExplicitLyrics(r4)
            N6.l$a r4 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r5 = N6.l.b.DESCENDING_ORDER
            N6.l r7 = new N6.l
            r7.<init>(r4, r5)
            r12.f13176a = r7
            N6.j r4 = new N6.j
            r5 = 500(0x1f4, float:7.0E-43)
            r4.<init>(r5)
            r12.f13177b = r4
            r12.f13180e = r1
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r12.c(r1)
            r12.f13181f = r3
            r12.f13156n = r3
            N6.g$a r1 = N6.g.a.None
            r12.f13178c = r1
            if (r11 == 0) goto L83
            N6.g$a r11 = N6.g.a.Downloaded
            r12.f13178c = r11
        L83:
            N6.f r11 = new N6.f
            r11.<init>(r12)
            zh.m r10 = r10.g(r11)
            r11 = r9
            java.util.List r11 = (java.util.List) r11
            r6.f35376a = r11
            r6.f35377b = r8
            r6.f35380e = r3
            java.lang.Object r12 = com.apple.android.music.utils.P0.a(r10, r6)
            if (r12 != r0) goto L3d
            goto Lb3
        L9c:
            java.lang.String r8 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r12, r8)
            com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12
            r8 = 0
            r6.f35376a = r8
            r6.f35377b = r8
            r6.f35380e = r2
            r3 = 0
            r4 = 1
            r2 = r12
            java.io.Serializable r8 = r1.d(r2, r3, r4, r5, r6)
            if (r8 != r0) goto Lb4
        Lb3:
            return r0
        Lb4:
            return r8
    }

    public final java.lang.Object q(java.util.List r10, p150gi.c r11) {
            r9 = this;
            boolean r0 = r11 instanceof p031b7.z
            if (r0 == 0) goto L14
            r0 = r11
            b7.z r0 = (p031b7.z) r0
            int r1 = r0.f35385e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35385e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.z r0 = new b7.z
            r0.<init>(r9, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f35383c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35385e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p020ai.r.b(r11)
            return r11
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            b7.B r9 = r6.f35382b
            java.util.List r10 = r6.f35381a
            java.util.List r10 = (java.util.List) r10
            p020ai.r.b(r11)
        L3d:
            r1 = r9
            r5 = r10
            goto Lc6
        L41:
            p020ai.r.b(r11)
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
            if (r11 != 0) goto L50
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        L50:
            java.lang.Object r1 = p042bi.v.l0(r10)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            Gj.n r4 = new Gj.n
            java.lang.String r5 = "-"
            r4.<init>(r5)
            java.util.List r1 = r4.h(r2, r1)
            java.util.Collection r1 = (java.util.Collection) r1
            r4 = 0
            java.lang.String[] r5 = new java.lang.String[r4]
            java.lang.Object[] r1 = r1.toArray(r5)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r4 = r1[r4]
            r1 = r1[r3]
            N6.i$a r5 = new N6.i$a
            r5.<init>()
            java.lang.String r7 = "non_catalog_library_playlists"
            boolean r7 = kotlin.jvm.internal.l.c(r4, r7)
            if (r7 == 0) goto La6
            java.util.LinkedHashMap r7 = p031b7.C3064b.f35243g
            M6.d r1 = p031b7.C3064b.a.b(r1, r4)
            N6.g r4 = r5.a()
            r7 = r11
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            zh.m r1 = r7.C(r1, r4)
            b7.A<T, R> r4 = p031b7.A.f35110a
            Mh.l r1 = r1.h(r4)
            java.lang.Object r1 = r1.d()
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Long"
            kotlin.jvm.internal.l.e(r1, r4)
            java.lang.Long r1 = (java.lang.Long) r1
            long r7 = r1.longValue()
            r5.f13194m = r7
            goto Lac
        La6:
            long r7 = java.lang.Long.parseLong(r1)
            r5.f13194m = r7
        Lac:
            N6.g r1 = r5.a()
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
            zh.m r11 = r11.R(r1)
            r1 = r10
            java.util.List r1 = (java.util.List) r1
            r6.f35381a = r1
            r6.f35382b = r9
            r6.f35385e = r3
            java.lang.Object r11 = com.apple.android.music.utils.P0.a(r11, r6)
            if (r11 != r0) goto L3d
            goto Ldd
        Lc6:
            java.lang.String r9 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r11, r9)
            com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11
            r9 = 0
            r6.f35381a = r9
            r6.f35382b = r9
            r6.f35385e = r2
            r3 = 0
            r4 = 1
            r2 = r11
            java.io.Serializable r9 = r1.d(r2, r3, r4, r5, r6)
            if (r9 != r0) goto Lde
        Ldd:
            return r0
        Lde:
            return r9
    }
}
