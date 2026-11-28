package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.apple.android.music.playback.controller.MediaPlayerController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f26821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.AbstractSet f26822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.playback.player.MediaPlayerContext f26823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.playback.queue.LocalPlaybackQueueManager f26824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p320pa.e f26825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y9.f.b f26826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z9.a f26827h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26829k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ba.c0 f26830x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f26831y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf f26832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> f26833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.LinkedHashMap f26834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Object f26835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f26836e;

        public a(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1, java.util.Map r2, java.util.LinkedHashMap r3, java.util.Map r4, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f26832a = r1
                r0.f26833b = r2
                r0.f26834c = r3
                r0.f26835d = r4
                r0.f26836e = r5
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L3e
            L3:
                boolean r0 = r3 instanceof Y9.f.a
                if (r0 != 0) goto L8
                goto L3c
            L8:
                Y9.f$a r3 = (Y9.f.a) r3
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r3.f26832a
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r2.f26832a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L3c
            L15:
                java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r0 = r2.f26833b
                java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r3.f26833b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L20
                goto L3c
            L20:
                java.util.LinkedHashMap r0 = r2.f26834c
                java.util.LinkedHashMap r1 = r3.f26834c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L2b
                goto L3c
            L2b:
                java.lang.Object r0 = r2.f26835d
                java.lang.Object r1 = r3.f26835d
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L36
                goto L3c
            L36:
                boolean r2 = r2.f26836e
                boolean r3 = r3.f26836e
                if (r2 == r3) goto L3e
            L3c:
                r2 = 0
                return r2
            L3e:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r2.f26832a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r2.f26833b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                java.util.LinkedHashMap r0 = r2.f26834c
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.Object r1 = r2.f26835d
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                boolean r2 = r2.f26836e
                int r2 = java.lang.Boolean.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FetchRemoteQueueResult(queue="
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r2.f26832a
                r0.append(r1)
                java.lang.String r1 = ", socialIdToArtworkMap="
                r0.append(r1)
                java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r2.f26833b
                r0.append(r1)
                java.lang.String r1 = ", resolvedMetadata="
                r0.append(r1)
                java.util.LinkedHashMap r1 = r2.f26834c
                r0.append(r1)
                java.lang.String r1 = ", personIdToSocialIdMap="
                r0.append(r1)
                java.lang.Object r1 = r2.f26835d
                r0.append(r1)
                java.lang.String r1 = ", isAlwaysLive="
                r0.append(r1)
                boolean r2 = r2.f26836e
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements com.apple.android.music.playback.queue.PlaybackQueueManager.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26837a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f26838a = null;

            static {
                    com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType[] r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_ADDED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_MOVED     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_REMOVED     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    Y9.f.b.a.f26838a = r0
                    return
            }
        }

        /* JADX INFO: renamed from: Y9.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackQueueChanged$2", f = "WranglerPlayerController.kt", l = {218}, m = "invokeSuspend")
        public static final class C0295b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueManager f26840b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Y9.f f26841c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ java.util.ArrayList f26842d;

            public C0295b(com.apple.android.music.playback.queue.PlaybackQueueManager r1, Y9.f r2, java.util.ArrayList r3, kotlin.coroutines.Continuation r4) {
                    r0 = this;
                    r0.f26840b = r1
                    r0.f26841c = r2
                    r0.f26842d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    Y9.f$b$b r3 = new Y9.f$b$b
                    java.util.ArrayList r0 = r2.f26842d
                    com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r2.f26840b
                    Y9.f r2 = r2.f26841c
                    r3.<init>(r1, r2, r0, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Y9.f$b$b r0 = (Y9.f.b.C0295b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    r10 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r10.f26839a
                    r2 = 1
                    Y9.f r3 = r10.f26841c
                    if (r1 == 0) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r11)
                    goto L89
                L10:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L18:
                    p020ai.r.b(r11)
                    com.apple.android.music.playback.queue.PlaybackQueueManager r11 = r10.f26840b
                    int r1 = r11.getCurrentIndex()
                    java.lang.String r5 = r11.getContainerStoreIdAtIndex(r1)
                    int r1 = r11.getCurrentIndex()
                    int r1 = r11.getContainerTypeAtIndex(r1)
                    switch(r1) {
                        case 0: goto L46;
                        case 1: goto L43;
                        case 2: goto L40;
                        case 3: goto L3d;
                        case 4: goto L3a;
                        case 5: goto L37;
                        case 6: goto L34;
                        default: goto L30;
                    }
                L30:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
                L32:
                    r6 = r1
                    goto L49
                L34:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
                    goto L32
                L37:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.SEASON
                    goto L32
                L3a:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ARTIST
                    goto L32
                L3d:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.RADIO_STATION
                    goto L32
                L40:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.PLAYLIST
                    goto L32
                L43:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ALBUM
                    goto L32
                L46:
                    com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
                    goto L32
                L49:
                    java.lang.String r1 = r3.f26820a
                    java.util.ArrayList r7 = r10.f26842d
                    r7.size()
                    java.util.Objects.toString(r6)
                    boolean r1 = r7.isEmpty()
                    if (r1 == 0) goto L6e
                    if (r5 != 0) goto L6e
                    com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r10 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.newBuilder()
                    com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r10 = r10.build()
                    java.lang.String r11 = "build(...)"
                    kotlin.jvm.internal.l.f(r10, r11)
                    r3.e(r10)
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
                L6e:
                    pa.e r4 = r3.f26825f
                    if (r4 == 0) goto L89
                    int r1 = r11.getCurrentIndex()
                    java.lang.String r11 = r11.getFeatureNameAtIndex(r1)
                    if (r11 != 0) goto L7e
                    java.lang.String r11 = ""
                L7e:
                    r8 = r11
                    r10.f26839a = r2
                    r9 = r10
                    java.lang.Object r10 = r4.p(r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L89
                    return r0
                L89:
                    r3.f26831y = r2
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackRepeatModeChanged$1", f = "WranglerPlayerController.kt", l = {}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            public c() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Y9.f$b$c r0 = new Y9.f$b$c
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Y9.f$b$c r0 = (Y9.f.b.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                    r0 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackShuffleModeChanged$1", f = "WranglerPlayerController.kt", l = {}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            public d() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Y9.f$b$d r0 = new Y9.f$b$d
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Y9.f$b$d r0 = (Y9.f.b.d) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                    r0 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(Y9.f r1) {
                r0 = this;
                r0.<init>()
                r0.f26837a = r1
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackModeChange(com.apple.android.music.playback.queue.PlaybackQueueManager r3, com.apple.android.music.playback.queue.PlaybackModeContainer r4) {
                r2 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r3, r0)
                Y9.f r0 = r2.f26837a
                java.lang.String r1 = r0.f26820a
                r3.toString()
                java.util.Objects.toString(r4)
                kotlin.jvm.internal.l.d(r4)
                boolean r1 = r4.didShuffleModeChange()
                if (r1 == 0) goto L1f
                int r1 = r4.getShuffleMode()
                r2.onPlaybackShuffleModeChanged(r3, r1)
            L1f:
                boolean r1 = r4.didRepeatModeChanged()
                if (r1 == 0) goto L2c
                int r1 = r4.getRepeatMode()
                r2.onPlaybackRepeatModeChanged(r3, r1)
            L2c:
                Y9.g r2 = new Y9.g
                r3 = 0
                r2.<init>(r0, r3, r4)
                r0.a(r2)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r6, int r7) {
                r5 = this;
                r7 = 2
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r6, r0)
                Y9.f r5 = r5.f26837a
                java.lang.String r0 = r5.f26820a
                r6.getCurrentIndex()
                r6.getItemCount()
                java.util.List r0 = r6.getUpcomingItems()
                java.lang.String r1 = "getUpcomingItems(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Iterator r0 = r0.iterator()
            L1f:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L4e
                java.lang.Object r2 = r0.next()
                com.apple.android.music.playback.model.PlayerQueueItem r2 = (com.apple.android.music.playback.model.PlayerQueueItem) r2
                com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.getItem()
                java.lang.String r4 = "getItem(...)"
                kotlin.jvm.internal.l.f(r3, r4)
                int r4 = r3.getPlaybackEndpointType()
                if (r4 != r7) goto L1f
                java.lang.String r3 = r3.getSubscriptionStoreId()
                if (r3 == 0) goto L46
                int r3 = r3.length()
                if (r3 != 0) goto L1f
            L46:
                long r2 = r2.getPlaybackQueueId()
                r6.removeItemWithId(r2)
                goto L1f
            L4e:
                int r0 = r6.getCurrentIndex()
                int r2 = r6.getItemCount()
                Ba.c0 r3 = r5.f26830x
                java.util.ArrayList r0 = p034ba.a.b(r6, r0, r2, r3)
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                Uj.d r2 = Nj.H.a(r2)
                Y9.f$b$b r3 = new Y9.f$b$b
                r4 = 0
                r3.<init>(r6, r5, r0, r4)
                r0 = 3
                Nj.C1699g.c(r2, r4, r4, r3, r0)
                java.util.List r6 = r6.getUpcomingItems()
                kotlin.jvm.internal.l.f(r6, r1)
                K.H r0 = new K.H
                r0.<init>(r5, r7, r6)
                r5.a(r0)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueError(com.apple.android.music.playback.queue.PlaybackQueueManager r2, java.lang.Exception r3) {
                r1 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "error"
                kotlin.jvm.internal.l.g(r3, r0)
                Y9.f r1 = r1.f26837a
                java.lang.String r0 = r1.f26820a
                r2.toString()
                r3.toString()
                Q7.j r2 = new Q7.j
                r0 = 1
                r2.<init>(r3, r0, r1)
                r1.a(r2)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r2, com.apple.android.music.playback.model.PlayerQueueItem r3) {
                r1 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "queueItem"
                kotlin.jvm.internal.l.g(r3, r0)
                Y9.f r1 = r1.f26837a
                java.lang.String r1 = r1.f26820a
                r2.toString()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemProviderError(com.apple.android.music.playback.queue.PlaybackQueueManager r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, java.lang.Exception r4) {
                r1 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "queueItemProvider"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r3 = "error"
                kotlin.jvm.internal.l.g(r4, r3)
                Y9.f r1 = r1.f26837a
                java.lang.String r1 = r1.f26820a
                r2.toString()
                r4.toString()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueManager r5, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r6) {
                r4 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "playbackQueueItemsAdded"
                kotlin.jvm.internal.l.g(r6, r0)
                Y9.f r4 = r4.f26837a
                java.lang.String r0 = r4.f26820a
                r6.getInsertionType()
                r6.getContainerType()
                r6.getItemType()
                r6.getInsertionNotificationMode()
                r0 = 0
                com.apple.android.music.playback.model.PlayerQueueItem r1 = r5.getItemAtIndex(r0)
                K.I r2 = new K.I
                r3 = 2
                r2.<init>(r4, r3, r1)
                r4.a(r2)
                Y9.i r1 = new Y9.i
                r2 = 0
                r1.<init>(r4, r2)
                r4.a(r1)
                O.r r1 = new O.r
                r2 = 1
                r1.<init>(r4, r2, r6)
                r4.a(r1)
                boolean r6 = r4.f26829k
                if (r6 == 0) goto L8f
                r4.f26829k = r0
                pa.e r6 = r4.f26825f
                if (r6 == 0) goto L51
                sa.f r6 = r6.f68229e
                ra.a r6 = r6.f75509e
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r6 = r6.f74897d
                if (r6 == 0) goto L51
                int r6 = p034ba.a.e(r6)
                goto L52
            L51:
                r6 = -1
            L52:
                r5.setShuffleMode(r6, r0)
                pa.e r6 = r4.f26825f
                if (r6 == 0) goto L66
                sa.f r6 = r6.f68229e
                ra.a r6 = r6.f75509e
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r6 = r6.f74896c
                if (r6 == 0) goto L66
                int r6 = p034ba.a.d(r6)
                goto L67
            L66:
                r6 = r0
            L67:
                r5.setRepeatMode(r6)
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L8c
                sa.f r4 = r4.f68229e
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r4 = r4.f75510f
                java.lang.String r6 = "supportedCommands"
                kotlin.jvm.internal.l.f(r4, r6)
                com.apple.android.music.remoteclient.generated.CommandProtobuf r6 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeQueueEndAction
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r4 = Gj.f.e(r4, r6)
                if (r4 == 0) goto L85
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r4 = r4.getCurrentQueueEndAction()
                if (r4 != 0) goto L87
            L85:
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r4 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Reset
            L87:
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r6 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.AutoPlay
                if (r4 != r6) goto L8c
                r0 = 1
            L8c:
                r5.setContinuousPlaybackState(r0)
            L8f:
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueTimelineInvalidated(com.apple.android.music.playback.queue.PlaybackQueueManager r2) {
                r1 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r2, r0)
                Y9.f r1 = r1.f26837a
                java.lang.String r1 = r1.f26820a
                r2.toString()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueUpdated(com.apple.android.music.playback.queue.PlaybackQueueManager r12, com.apple.android.music.playback.queue.PlaybackQueueUpdate r13) {
                r11 = this;
                r0 = 0
                r1 = 1
                java.lang.String r2 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r12, r2)
                java.lang.String r2 = "playbackQueueUpdate"
                kotlin.jvm.internal.l.g(r13, r2)
                Y9.f r5 = r11.f26837a
                java.lang.String r11 = r5.f26820a
                r12.toString()
                r13.toString()
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r11 = r13.updateType()
                if (r11 != 0) goto L1e
                r11 = -1
                goto L26
            L1e:
                int[] r2 = Y9.f.b.a.f26838a
                int r11 = r11.ordinal()
                r11 = r2[r11]
            L26:
                if (r11 == r1) goto Lf2
                r2 = 2
                r9 = 3
                r10 = 0
                if (r11 == r2) goto Lac
                if (r11 == r9) goto L60
                r1 = 4
                if (r11 == r1) goto L34
                goto Lf2
            L34:
                com.apple.android.music.playback.queue.PlaybackQueueItemRemoved r13 = (com.apple.android.music.playback.queue.PlaybackQueueItemRemoved) r13
                int r11 = r13.getItemIndex()
                pa.e r13 = r5.f26825f
                if (r13 == 0) goto L43
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r11 = r13.h(r11)
                goto L44
            L43:
                r11 = r10
            L44:
                if (r11 == 0) goto L4b
                java.lang.String r11 = r11.getIdentifier()
                goto L4c
            L4b:
                r11 = r10
            L4c:
                if (r11 == 0) goto Lf2
                Xj.c r13 = Nj.Y.f13596a
                Xj.b r13 = Xj.b.f26480b
                Uj.d r13 = Nj.H.a(r13)
                Y9.p r1 = new Y9.p
                r1.<init>(r5, r11, r10)
                Nj.C1699g.c(r13, r10, r10, r1, r9)
                goto Lf2
            L60:
                com.apple.android.music.playback.queue.PlaybackQueueItemMoved r13 = (com.apple.android.music.playback.queue.PlaybackQueueItemMoved) r13
                r13.getFromIndex()
                r13.getToIndex()
                r13.toString()
                int r11 = r13.getFromIndex()
                int r13 = r13.getToIndex()
                pa.e r2 = r5.f26825f
                if (r2 == 0) goto L82
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.h(r11)
                if (r2 == 0) goto L82
                java.lang.String r2 = r2.getIdentifier()
                goto L83
            L82:
                r2 = r10
            L83:
                pa.e r3 = r5.f26825f
                if (r3 == 0) goto L96
                if (r11 >= r13) goto L8a
                goto L8b
            L8a:
                int r13 = r13 - r1
            L8b:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r11 = r3.h(r13)
                if (r11 == 0) goto L96
                java.lang.String r11 = r11.getIdentifier()
                goto L97
            L96:
                r11 = r10
            L97:
                if (r2 == 0) goto Lf2
                if (r11 == 0) goto Lf2
                Xj.c r13 = Nj.Y.f13596a
                Xj.b r13 = Xj.b.f26480b
                Uj.d r13 = Nj.H.a(r13)
                Y9.o r1 = new Y9.o
                r1.<init>(r5, r2, r11, r10)
                Nj.C1699g.c(r13, r10, r10, r1, r9)
                goto Lf2
            Lac:
                com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r13 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r13
                boolean r11 = r5.f26831y
                if (r11 == 0) goto Lbb
                int r11 = r13.getContainerType()
                if (r11 != r9) goto Lbb
                r5.f26831y = r0
                goto Lf2
            Lbb:
                int r7 = r13.getIndex()
                int r11 = r13.getNumOfItems()
                com.apple.android.music.playback.queue.LocalPlaybackQueueManager r13 = r5.f26824e
                int r11 = r11 + r7
                Ba.c0 r2 = r5.f26830x
                java.util.ArrayList r6 = p034ba.a.b(r13, r7, r11, r2)
                pa.e r11 = r5.f26825f
                if (r11 == 0) goto Ld8
                int r13 = r7 + (-1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r11 = r11.h(r13)
                r4 = r11
                goto Ld9
            Ld8:
                r4 = r10
            Ld9:
                boolean r11 = r6.isEmpty()
                if (r11 != 0) goto Lf2
                if (r4 == 0) goto Lf2
                Xj.c r11 = Nj.Y.f13596a
                Xj.b r11 = Xj.b.f26480b
                Uj.d r11 = Nj.H.a(r11)
                Y9.n r3 = new Y9.n
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                Nj.C1699g.c(r11, r10, r10, r3, r9)
            Lf2:
                java.util.List r11 = r12.getUpcomingItems()
                java.lang.String r12 = "getUpcomingItems(...)"
                kotlin.jvm.internal.l.f(r11, r12)
                Y9.h r12 = new Y9.h
                r12.<init>(r5, r0, r11)
                r5.a(r12)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackRepeatModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r4, int r5) {
                r3 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r4, r0)
                Y9.f r3 = r3.f26837a
                java.lang.String r0 = r3.f26820a
                r4.toString()
                Xj.c r4 = Nj.Y.f13596a
                Xj.b r4 = Xj.b.f26480b
                Uj.d r4 = Nj.H.a(r4)
                Y9.f$b$c r0 = new Y9.f$b$c
                r1 = 2
                r2 = 0
                r0.<init>(r1, r2)
                r1 = 3
                Nj.C1699g.c(r4, r2, r2, r0, r1)
                M0.p r4 = new M0.p
                r4.<init>(r3, r5)
                r3.a(r4)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackShuffleModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r4, int r5) {
                r3 = this;
                r5 = 2
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r4, r0)
                Y9.f r3 = r3.f26837a
                java.lang.String r4 = r3.f26820a
                Xj.c r4 = Nj.Y.f13596a
                Xj.b r4 = Xj.b.f26480b
                Uj.d r4 = Nj.H.a(r4)
                Y9.f$b$d r0 = new Y9.f$b$d
                r1 = 0
                r0.<init>(r5, r1)
                r2 = 3
                Nj.C1699g.c(r4, r1, r1, r0, r2)
                W.n r4 = new W.n
                r4.<init>(r3, r5)
                r3.a(r4)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onReadyToAddContinuousProvider(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
                r0 = this;
                java.lang.String r0 = "playbackQueueManager"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends java.lang.RuntimeException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y9.f.c.a f26843a;

        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<Y9.f.c.a> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ Y9.f.c.a[] $VALUES = null;
            public static final Y9.f.c.a RemoteEndDisconnected = null;
            public static final Y9.f.c.a Unknown = null;

            static {
                    Y9.f$c$a r0 = new Y9.f$c$a
                    java.lang.String r1 = "Unknown"
                    r2 = 0
                    r0.<init>(r1, r2)
                    Y9.f.c.a.Unknown = r0
                    Y9.f$c$a r1 = new Y9.f$c$a
                    java.lang.String r2 = "RemoteEndDisconnected"
                    r3 = 1
                    r1.<init>(r2, r3)
                    Y9.f.c.a.RemoteEndDisconnected = r1
                    Y9.f$c$a[] r0 = new Y9.f.c.a[]{r0, r1}
                    Y9.f.c.a.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    Y9.f.c.a.$ENTRIES = r0
                    return
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static Y9.f.c.a valueOf(java.lang.String r1) {
                    java.lang.Class<Y9.f$c$a> r0 = Y9.f.c.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    Y9.f$c$a r1 = (Y9.f.c.a) r1
                    return r1
            }

            public static Y9.f.c.a[] values() {
                    Y9.f$c$a[] r0 = Y9.f.c.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    Y9.f$c$a[] r0 = (Y9.f.c.a[]) r0
                    return r0
            }
        }

        public c() {
                r1 = this;
                Y9.f$c$a r0 = Y9.f.c.a.Unknown
                r1.<init>(r0)
                return
        }

        public c(Y9.f.c.a r2) {
                r1 = this;
                java.lang.String r0 = "subType"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f26843a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$connectionDidClosed$3", f = "WranglerPlayerController.kt", l = {1122}, m = "invokeSuspend")
    public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f26845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f26847d;

        public d(Y9.f r1, java.lang.String r2, kotlin.coroutines.Continuation<? super Y9.f.d> r3) {
                r0 = this;
                r0.f26846c = r1
                r0.f26847d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Y9.f$d r0 = new Y9.f$d
                Y9.f r1 = r2.f26846c
                java.lang.String r2 = r2.f26847d
                r0.<init>(r1, r2, r4)
                r0.f26845b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$d r0 = (Y9.f.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f26844a
                java.lang.String r2 = r6.f26847d
                Y9.f r3 = r6.f26846c
                r4 = 1
                if (r1 == 0) goto L1d
                if (r1 != r4) goto L15
                java.lang.Object r6 = r6.f26845b
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r7)
                goto L3b
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f26845b
                Nj.G r7 = (Nj.G) r7
                java.lang.String r1 = r3.f26820a
                w9.a r1 = E.a.h()
                r6.f26845b = r7
                r6.f26844a = r4
                bi.y r7 = p042bi.y.f36259a
                java.lang.String r5 = "stations"
                w9.Q r1 = (p455w9.Q) r1
                java.lang.Object r7 = r1.b0(r6, r5, r2, r7)
                if (r7 != r0) goto L3b
                return r0
            L3b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
                r6 = 0
                if (r7 == 0) goto L4a
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                if (r7 == 0) goto L4a
                r0 = 0
                r7 = r7[r0]
                goto L4b
            L4a:
                r7 = r6
            L4b:
                if (r7 == 0) goto L51
                com.apple.android.music.model.CollectionItemView r6 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r7, r6, r4, r6)
            L51:
                if (r6 == 0) goto L88
                java.lang.String r7 = r3.f26820a
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
                r7.<init>()
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r6 = r7.sourceItem(r6)
                com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r6 = r6.build()
                com.apple.android.music.player.X r7 = com.apple.android.music.player.X.a()
                Y9.j r0 = new Y9.j
                r0.<init>(r3, r6)
                r7.getClass()
                java.util.Objects.toString(r0)
                com.apple.android.music.playback.controller.MediaPlayerController r6 = r7.f46290b
                boolean r1 = r6 instanceof Y9.f
                if (r1 != 0) goto L80
                boolean r1 = r6 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
                if (r1 == 0) goto L7c
                goto L80
            L7c:
                r0.a(r0, r6)
                goto L85
            L80:
                java.util.ArrayList<com.apple.android.music.player.X$a> r6 = r7.f46289a
                r6.add(r0)
            L85:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L88:
                java.lang.String r6 = r3.f26820a
                java.lang.String r7 = "Failed to resolve "
                java.lang.String r7 = r7.concat(r2)
                int r6 = android.util.Log.i(r6, r7)
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$participantsDidChange$1", f = "WranglerPlayerController.kt", l = {1065}, m = "invokeSuspend")
    public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p458wc.a[] f26849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26850c;

        public e(p458wc.a[] r1, Y9.f r2, kotlin.coroutines.Continuation<? super Y9.f.e> r3) {
                r0 = this;
                r0.f26849b = r1
                r0.f26850c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Y9.f$e r2 = new Y9.f$e
                wc.a[] r0 = r1.f26849b
                Y9.f r1 = r1.f26850c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$e r0 = (Y9.f.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f26848a
                wc.a[] r2 = r11.f26849b
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r12)
                goto L65
            L10:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L18:
                p020ai.r.b(r12)
                java.util.HashSet r12 = new java.util.HashSet
                r12.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                int r5 = r2.length
                r6 = r4
            L27:
                if (r6 >= r5) goto L39
                r7 = r2[r6]
                java.lang.String r8 = r7.f82298a
                boolean r8 = r12.add(r8)
                if (r8 == 0) goto L36
                r1.add(r7)
            L36:
                int r6 = r6 + 1
                goto L27
            L39:
                java.util.ArrayList r12 = new java.util.ArrayList
                r5 = 10
                int r5 = p042bi.p.A(r1, r5)
                r12.<init>(r5)
                java.util.Iterator r1 = r1.iterator()
            L48:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L5a
                java.lang.Object r5 = r1.next()
                wc.a r5 = (p458wc.a) r5
                java.lang.String r5 = r5.f82298a
                r12.add(r5)
                goto L48
            L5a:
                Xa.h$a r1 = Xa.h.f26124a
                r11.f26848a = r3
                java.io.Serializable r12 = r1.b(r12, r11)
                if (r12 != r0) goto L65
                return r0
            L65:
                java.util.Map r12 = (java.util.Map) r12
                int r0 = r2.length
                r1 = r4
            L69:
                Y9.f r3 = r11.f26850c
                if (r1 >= r0) goto Lc0
                r5 = r2[r1]
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>()
                java.util.Set r7 = r12.entrySet()
                java.util.Iterator r7 = r7.iterator()
            L7c:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto La0
                java.lang.Object r8 = r7.next()
                java.util.Map$Entry r8 = (java.util.Map.Entry) r8
                java.lang.Object r9 = r8.getKey()
                java.lang.String r10 = r5.f82298a
                boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
                if (r9 == 0) goto L7c
                java.lang.Object r9 = r8.getKey()
                java.lang.Object r8 = r8.getValue()
                r6.put(r9, r8)
                goto L7c
            La0:
                java.util.Collection r6 = r6.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.lang.Object r6 = p042bi.v.c0(r6)
                com.apple.android.music.mediaapi.models.internals.Artwork r6 = (com.apple.android.music.mediaapi.models.internals.Artwork) r6
                if (r6 == 0) goto Lb4
                java.lang.String r6 = r6.getUrl()
                if (r6 != 0) goto Lb6
            Lb4:
                java.lang.String r6 = ""
            Lb6:
                r5.getClass()
                r5.f82305h = r6
                java.lang.String r3 = r3.f26820a
                int r1 = r1 + 1
                goto L69
            Lc0:
                Z9.a r11 = r3.f26827h
                boolean r12 = r11 instanceof p012aa.a
                if (r12 == 0) goto Lc9
                aa.a r11 = (p012aa.a) r11
                goto Lca
            Lc9:
                r11 = 0
            Lca:
                if (r11 == 0) goto L129
                java.util.ArrayList r12 = r11.f28928c
                monitor-enter(r12)
                java.util.ArrayList r11 = r11.f28928c     // Catch: java.lang.Throwable -> L126
                java.util.List r11 = p042bi.v.M0(r11)     // Catch: java.lang.Throwable -> L126
                monitor-exit(r12)
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.Iterator r11 = r11.iterator()
            Ldc:
                boolean r12 = r11.hasNext()
                if (r12 == 0) goto L129
                java.lang.Object r12 = r11.next()
                Z9.a$a r12 = (Z9.a.InterfaceC0318a) r12
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                int r1 = r2.length
                r3 = r4
            Lef:
                if (r3 >= r1) goto Lfd
                r5 = r2[r3]
                boolean r6 = r5.f82304g
                if (r6 == 0) goto Lfa
                r0.add(r5)
            Lfa:
                int r3 = r3 + 1
                goto Lef
            Lfd:
                wc.a[] r1 = new p458wc.a[r4]
                java.lang.Object[] r0 = r0.toArray(r1)
                wc.a[] r0 = (p458wc.a[]) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                int r3 = r2.length
                r5 = r4
            L10c:
                if (r5 >= r3) goto L11a
                r6 = r2[r5]
                boolean r7 = r6.f82304g
                if (r7 != 0) goto L117
                r1.add(r6)
            L117:
                int r5 = r5 + 1
                goto L10c
            L11a:
                wc.a[] r3 = new p458wc.a[r4]
                java.lang.Object[] r1 = r1.toArray(r3)
                wc.a[] r1 = (p458wc.a[]) r1
                r12.b(r0, r1)
                goto Ldc
            L126:
                r11 = move-exception
                monitor-exit(r12)
                throw r11
            L129:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: renamed from: Y9.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$pause$1", f = "WranglerPlayerController.kt", l = {520}, m = "invokeSuspend")
    public static final class C0296f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26852b;

        public C0296f(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.f.C0296f> r2) {
                r0 = this;
                r0.f26852b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y9.f$f r1 = new Y9.f$f
                Y9.f r0 = r0.f26852b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$f r0 = (Y9.f.C0296f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26851a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26852b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L27
                r3.f26851a = r2
                java.lang.Object r3 = r4.l(r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$play$1", f = "WranglerPlayerController.kt", l = {513}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26854b;

        public g(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.f.g> r2) {
                r0 = this;
                r0.f26854b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y9.f$g r1 = new Y9.f$g
                Y9.f r0 = r0.f26854b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$g r0 = (Y9.f.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26853a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26854b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L27
                r3.f26853a = r2
                java.lang.Object r3 = r4.m(r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$playbackQueueDidInvalidate$1", f = "WranglerPlayerController.kt", l = {984}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26856b;

        public h(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.f.h> r2) {
                r0 = this;
                r0.f26856b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y9.f$h r1 = new Y9.f$h
                Y9.f r0 = r0.f26856b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$h r0 = (Y9.f.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f26855a
                r2 = 1
                Y9.f r3 = r4.f26856b
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r5)
                goto L35
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                pa.e r5 = r3.f26825f
                if (r5 == 0) goto L2a
                sa.f r5 = r5.f68229e
                sa.f$a r5 = r5.f75508d
                sa.f$a r1 = sa.f.a.Connected
                if (r5 != r1) goto L27
                goto L2a
            L27:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L2a:
                r4.f26855a = r2
                r5 = 100
                java.lang.Object r5 = r3.d(r5, r4)
                if (r5 != r0) goto L35
                return r0
            L35:
                Y9.f$a r5 = (Y9.f.a) r5
                boolean r4 = r5.f26836e
                r3.l = r4
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4 = r5.f26832a
                r4.getContentItemCount()
                java.util.Objects.toString(r4)
                java.util.List r4 = r4.getContentItemList()
                java.lang.String r0 = "getContentItemList(...)"
                kotlin.jvm.internal.l.f(r4, r0)
                java.lang.Object r4 = p042bi.v.d0(r4)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r4
                r0 = 0
                if (r4 == 0) goto L64
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r4 = r4.getMetadata()
                if (r4 == 0) goto L64
                int r4 = p034ba.a.a(r4)
                int r4 = p034ba.a.c(r4)
                goto L65
            L64:
                r4 = r0
            L65:
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
                r1.<init>()
                Y9.a r2 = new Y9.a
                r2.<init>(r5)
                r5 = 0
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r5 = r1.dataSource(r2, r5)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r4 = r5.setContainerType(r4)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r4 = r4.setInsertionNotificationMode(r0)
                r5 = 2147483646(0x7ffffffe, float:NaN)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r4 = r4.setStaticId(r5)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r4.build()
                com.apple.android.music.playback.queue.LocalPlaybackQueueManager r5 = r3.f26824e
                r0 = 5
                r5.addItems(r4, r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$seekToPosition$1", f = "WranglerPlayerController.kt", l = {538}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f26859c;

        public i(Y9.f r1, long r2, kotlin.coroutines.Continuation<? super Y9.f.i> r4) {
                r0 = this;
                r0.f26858b = r1
                r0.f26859c = r2
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                Y9.f$i r4 = new Y9.f$i
                Y9.f r0 = r3.f26858b
                long r1 = r3.f26859c
                r4.<init>(r0, r1, r5)
                return r4
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$i r0 = (Y9.f.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f26857a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2a
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Y9.f r6 = r5.f26858b
                pa.e r6 = r6.f26825f
                if (r6 == 0) goto L2a
                long r3 = r5.f26859c
                double r3 = (double) r3
                r5.f26857a = r2
                java.lang.Object r5 = r6.q(r3, r5)
                if (r5 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setContinuousPlaybackState$1", f = "WranglerPlayerController.kt", l = {641}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f26862c;

        public j(Y9.f r1, boolean r2, kotlin.coroutines.Continuation<? super Y9.f.j> r3) {
                r0 = this;
                r0.f26861b = r1
                r0.f26862c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Y9.f$j r2 = new Y9.f$j
                Y9.f r0 = r1.f26861b
                boolean r1 = r1.f26862c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$j r0 = (Y9.f.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26860a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26861b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L29
                r3.f26860a = r2
                boolean r1 = r3.f26862c
                java.lang.Object r3 = r4.b(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setRepeatMode$1", f = "WranglerPlayerController.kt", l = {599}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f26865c;

        public k(Y9.f r1, int r2, kotlin.coroutines.Continuation<? super Y9.f.k> r3) {
                r0 = this;
                r0.f26864b = r1
                r0.f26865c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Y9.f$k r2 = new Y9.f$k
                Y9.f r0 = r1.f26864b
                int r1 = r1.f26865c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$k r0 = (Y9.f.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f26863a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Y9.f r5 = r4.f26864b
                pa.e r5 = r5.f26825f
                if (r5 == 0) goto L3b
                int r1 = r4.f26865c
                if (r1 == 0) goto L30
                if (r1 == r2) goto L2d
                r3 = 2
                if (r1 == r3) goto L2a
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r1 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
                goto L32
            L2a:
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r1 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_All
                goto L32
            L2d:
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r1 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_One
                goto L32
            L30:
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r1 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_None
            L32:
                r4.f26863a = r2
                java.lang.Object r4 = r5.c(r1, r4)
                if (r4 != r0) goto L3b
                return r0
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setShuffleMode$1", f = "WranglerPlayerController.kt", l = {606}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f26868c;

        public l(Y9.f r1, int r2, kotlin.coroutines.Continuation<? super Y9.f.l> r3) {
                r0 = this;
                r0.f26867b = r1
                r0.f26868c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Y9.f$l r2 = new Y9.f$l
                Y9.f r0 = r1.f26867b
                int r1 = r1.f26868c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$l r0 = (Y9.f.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26866a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L35
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26867b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L35
                int r1 = r3.f26868c
                if (r1 == 0) goto L2a
                if (r1 == r2) goto L27
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
                goto L2c
            L27:
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Songs
                goto L2c
            L2a:
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Off
            L2c:
                r3.f26866a = r2
                java.lang.Object r3 = r4.d(r1, r3)
                if (r3 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToNextItem$1", f = "WranglerPlayerController.kt", l = {552}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26870b;

        public m(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.f.m> r2) {
                r0 = this;
                r0.f26870b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y9.f$m r1 = new Y9.f$m
                Y9.f r0 = r0.f26870b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$m r0 = (Y9.f.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26869a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26870b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L27
                r3.f26869a = r2
                java.lang.Object r3 = r4.j(r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToPreviousItem$1", f = "WranglerPlayerController.kt", l = {545}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26872b;

        public n(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.f.n> r2) {
                r0 = this;
                r0.f26872b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y9.f$n r1 = new Y9.f$n
                Y9.f r0 = r0.f26872b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$n r0 = (Y9.f.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26871a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26872b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L27
                r3.f26871a = r2
                java.lang.Object r3 = r4.n(r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToQueueItemWithId$1", f = "WranglerPlayerController.kt", l = {565}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f26874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.PlayerQueueItem f26875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f26877e;

        public o(com.apple.android.music.playback.model.PlayerQueueItem r1, Y9.f r2, long r3, kotlin.coroutines.Continuation<? super Y9.f.o> r5) {
                r0 = this;
                r0.f26875c = r1
                r0.f26876d = r2
                r0.f26877e = r3
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Y9.f$o r0 = new Y9.f$o
                Y9.f r2 = r6.f26876d
                long r3 = r6.f26877e
                com.apple.android.music.playback.model.PlayerQueueItem r1 = r6.f26875c
                r5 = r8
                r0.<init>(r1, r2, r3, r5)
                r0.f26874b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$o r0 = (Y9.f.o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f26873a
                Y9.f r2 = r12.f26876d
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.Object r12 = r12.f26874b
                Nj.G r12 = (Nj.G) r12
                p020ai.r.b(r13)
                goto L78
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f26874b
                Nj.G r13 = (Nj.G) r13
                r1 = 0
                com.apple.android.music.playback.model.PlayerQueueItem r4 = r12.f26875c
                if (r4 == 0) goto L66
                com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.getItem()
                if (r4 == 0) goto L66
                java.lang.String r4 = r4.getSubscriptionStoreId()
                if (r4 == 0) goto L66
                pa.e r5 = r2.f26825f
                if (r5 == 0) goto L66
                long r6 = java.lang.Long.parseLong(r4)
                pa.d r4 = r5.f68230f
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r4.f68223c
                int r5 = r5.getContentItemCount()
                r8 = 0
            L44:
                if (r8 >= r5) goto L66
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r9 = r4.f68223c
                java.util.List r9 = r9.getContentItemList()
                java.lang.Object r9 = r9.get(r8)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r9 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r9
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r10 = r9.getMetadata()
                long r10 = r10.getITunesStoreIdentifier()
                int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r10 != 0) goto L63
                java.lang.String r4 = r9.getIdentifier()
                goto L67
            L63:
                int r8 = r8 + 1
                goto L44
            L66:
                r4 = r1
            L67:
                if (r4 == 0) goto L7a
                pa.e r2 = r2.f26825f
                if (r2 == 0) goto L7a
                r12.f26874b = r13
                r12.f26873a = r3
                java.lang.Object r12 = r2.s(r4, r12)
                if (r12 != r0) goto L78
                return r0
            L78:
                kotlin.Unit r1 = kotlin.Unit.f62964a
            L7a:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$stop$1", f = "WranglerPlayerController.kt", l = {531}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y9.f f26879b;

        public p(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.f.p> r2) {
                r0 = this;
                r0.f26879b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y9.f$p r1 = new Y9.f$p
                Y9.f r0 = r0.f26879b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y9.f$p r0 = (Y9.f.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26878a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Y9.f r4 = r3.f26879b
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L27
                r3.f26878a = r2
                java.lang.Object r3 = r4.t(r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public f(android.os.Handler r6) {
            r5 = this;
            java.lang.String r0 = "eventHandler"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.<init>()
            java.lang.Class<Y9.f> r0 = Y9.f.class
            java.lang.String r0 = r0.getSimpleName()
            r5.f26820a = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r5.f26822c = r0
            Y9.f$b r0 = new Y9.f$b
            r0.<init>(r5)
            r5.f26826g = r0
            aa.b r1 = new aa.b
            r1.<init>()
            r5.f26827h = r1
            android.os.HandlerThread r1 = new android.os.HandlerThread
            java.lang.String r2 = "WranglerPlayerController:Handler"
            r1.<init>(r2)
            r1.start()
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r1 = r1.getLooper()
            r2.<init>(r1)
            r5.f26821b = r2
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            r5.f26823d = r1
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r3 = new com.apple.android.music.playback.queue.LocalPlaybackQueueManager
            r4 = 0
            r3.<init>(r1, r2, r6, r4)
            r5.f26824e = r3
            r3.addListener(r0)
            pa.e r6 = new pa.e
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            Y9.e r1 = new Y9.e
            r1.<init>(r4)
            r6.<init>(r0, r5, r1)
            r5.f26825f = r6
            Ba.c0 r6 = new Ba.c0
            r0 = 2
            r6.<init>(r5, r0)
            r5.f26830x = r6
            return
    }

    public final void a(p308oi.l<? super com.apple.android.music.playback.controller.MediaPlayerController.Listener, kotlin.Unit> r5) {
            r4 = this;
            K.x r0 = new K.x
            r1 = 1
            r0.<init>(r4, r1, r5)
            android.os.Handler r4 = r4.f26821b
            int r5 = Oj.f.f15195a
            Oj.d r5 = new Oj.d
            r2 = 0
            java.lang.String r3 = "WranglerPlayerController"
            r5.<init>(r4, r3, r2)
            Uj.d r4 = Nj.H.a(r5)
            U3.f r2 = new U3.f
            r2.<init>(r0, r1)
            ei.e r4 = r4.f22923a
            r5.c0(r4, r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void addListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.AbstractSet r0 = r1.f26822c
            java.util.LinkedHashSet r2 = p042bi.L.v(r0, r2)
            r1.f26822c = r2
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, int r3) {
            r1 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r1.addItems(r2, r3)
            return
    }

    public final void b(java.lang.Exception r3) {
            r2 = this;
            r3.toString()
            Ba.d0 r0 = new Ba.d0
            r1 = 1
            r0.<init>(r3, r1, r2)
            r2.a(r0)
            return
    }

    public final java.io.Serializable c(java.lang.String r6, java.util.ArrayList r7, p150gi.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof Y9.l
            if (r0 == 0) goto L13
            r0 = r8
            Y9.l r0 = (Y9.l) r0
            int r1 = r0.f26894c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26894c = r1
            goto L18
        L13:
            Y9.l r0 = new Y9.l
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r5 = r0.f26892a
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f26894c
            bi.y r2 = p042bi.y.f36259a
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2a
            p020ai.r.b(r5)
            goto L51
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r5)
            r7.size()
            w9.Q r5 = new w9.Q
            r5.<init>(r4)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.d()
            r1.storeFrontLanguageOrDefault()
            r0.f26894c = r3
            java.lang.Object r5 = r5.H(r6, r7, r2, r0)
            if (r5 != r8) goto L51
            return r8
        L51:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto Lca
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            if (r5 == 0) goto Lca
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r7 = r5.length
        L61:
            r8 = 0
            if (r4 >= r7) goto L7e
            r0 = r5[r4]
            java.lang.String r1 = r0.getId()
            if (r1 == 0) goto L7b
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto L76
            com.apple.android.music.mediaapi.models.internals.Artwork r8 = r1.getArtwork()
        L76:
            if (r8 == 0) goto L7b
            r6.add(r0)
        L7b:
            int r4 = r4 + 1
            goto L61
        L7e:
            r5 = 10
            int r5 = p042bi.p.A(r6, r5)
            int r5 = p042bi.G.n(r5)
            r7 = 16
            if (r5 >= r7) goto L8d
            r5 = r7
        L8d:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>(r5)
            java.util.Iterator r5 = r6.iterator()
        L96:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lc9
            java.lang.Object r6 = r5.next()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            java.lang.String r0 = r6.getId()
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto Lb4
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = r6.getArtwork()
            goto Lb5
        Lb4:
            r6 = r8
        Lb5:
            kotlin.jvm.internal.l.d(r6)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r6)
            java.lang.Object r6 = r1.getFirst()
            java.lang.Object r0 = r1.getSecond()
            r7.put(r6, r0)
            goto L96
        Lc9:
            return r7
        Lca:
            return r2
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canAddToQueueSection() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 10
            boolean r1 = r1.canAddItems(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canAppendToPlaybackQueue() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 2
            boolean r1 = r1.canAddItems(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canEditPlaybackQueue() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            boolean r0 = r0.canEdit()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canPrependToPlaybackQueue() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 4
            boolean r1 = r1.canAddItems(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSeek() {
            r3 = this;
            pa.e r3 = r3.f26825f
            r0 = 0
            if (r3 == 0) goto L20
            sa.f r3 = r3.f68229e
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r3 = r3.f75510f
            java.lang.String r1 = "supportedCommands"
            kotlin.jvm.internal.l.f(r3, r1)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r1 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_SeekToPlaybackPosition
            java.lang.String r2 = "command"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = Gj.f.e(r3, r1)
            if (r3 == 0) goto L20
            boolean r3 = r3.getEnabled()
            return r3
        L20:
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetContinuousPlaybackMode() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            boolean r0 = r0.canSetContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetCrossFadeMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetRadioLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetRepeatMode() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            boolean r0 = r0.canSetRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetShuffleMode() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToNextItem() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            int r0 = r1.getCurrentIndex()
            int r1 = r1.nextItemIndexForIndex(r0)
            r0 = -1
            if (r1 == r0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToPreviousItem() {
            r3 = this;
            pa.e r3 = r3.f26825f
            r0 = 0
            if (r3 == 0) goto L20
            sa.f r3 = r3.f68229e
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r3 = r3.f75510f
            java.lang.String r1 = "supportedCommands"
            kotlin.jvm.internal.l.f(r3, r1)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r1 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_PreviousTrack
            java.lang.String r2 = "command"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = Gj.f.e(r3, r1)
            if (r3 == 0) goto L20
            boolean r3 = r3.getEnabled()
            return r3
        L20:
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToQueueItem() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void clearQueueSection() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            r0.clearQueueSection()
            return
    }

    public final java.lang.Object d(int r19, p150gi.c r20) {
            r18 = this;
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof Y9.m
            if (r2 == 0) goto L17
            r2 = r1
            Y9.m r2 = (Y9.m) r2
            int r3 = r2.f26903j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f26903j = r3
            goto L1c
        L17:
            Y9.m r2 = new Y9.m
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f26901g
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f26903j
            bi.y r5 = p042bi.y.f36259a
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r4 == 0) goto L81
            if (r4 == r9) goto L7b
            if (r4 == r8) goto L68
            if (r4 == r7) goto L51
            if (r4 != r6) goto L49
            java.util.Map r0 = r2.f26900f
            java.util.Map r0 = (java.util.Map) r0
            java.util.Map r3 = r2.f26899e
            java.util.Map r3 = (java.util.Map) r3
            java.util.List r4 = r2.f26898d
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r6 = r2.f26897c
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r7 = r2.f26896b
            Y9.f r2 = r2.f26895a
            p020ai.r.b(r1)
            goto L36c
        L49:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L51:
            java.util.Map r0 = r2.f26900f
            java.util.Map r0 = (java.util.Map) r0
            java.util.Map r4 = r2.f26899e
            java.util.Map r4 = (java.util.Map) r4
            java.util.List r7 = r2.f26898d
            java.util.List r7 = (java.util.List) r7
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r8 = r2.f26897c
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r9 = r2.f26896b
            Y9.f r10 = r2.f26895a
            p020ai.r.b(r1)
            goto L2db
        L68:
            java.util.Map r0 = r2.f26899e
            java.util.Map r0 = (java.util.Map) r0
            java.util.List r4 = r2.f26898d
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r8 = r2.f26897c
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r9 = r2.f26896b
            Y9.f r10 = r2.f26895a
            p020ai.r.b(r1)
            goto L249
        L7b:
            Y9.f r0 = r2.f26895a
            p020ai.r.b(r1)
            goto L96
        L81:
            p020ai.r.b(r1)
            pa.e r1 = r0.f26825f
            if (r1 == 0) goto L9e
            r2.f26895a = r0
            r2.f26903j = r9
            r4 = r19
            java.io.Serializable r1 = r1.e(r4, r2)
            if (r1 != r3) goto L96
            goto L366
        L96:
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            if (r1 != 0) goto L9b
            goto L9e
        L9b:
            r10 = r0
            r9 = r1
            goto La7
        L9e:
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.newBuilder()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.build()
            goto L9b
        La7:
            pa.e r0 = r10.f26825f
            if (r0 == 0) goto Lb5
            sa.f r0 = r0.f68229e
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.l
            java.lang.String r4 = "queueAttributions"
            kotlin.jvm.internal.l.f(r0, r4)
            goto Lb6
        Lb5:
            r0 = 0
        Lb6:
            if (r9 == 0) goto L17c
            java.util.List r4 = r9.getContentItemList()
            if (r4 == 0) goto L17c
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r4 = r4.iterator()
        Lc9:
            boolean r12 = r4.hasNext()
            if (r12 == 0) goto Le0
            java.lang.Object r12 = r4.next()
            r13 = r12
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r13 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r13
            boolean r13 = r13.hasAssociatedParticipantIdentifier()
            if (r13 == 0) goto Lc9
            r11.add(r12)
            goto Lc9
        Le0:
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r11 = r11.iterator()
        Lee:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L109
            java.lang.Object r13 = r11.next()
            r14 = r13
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r14 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r14
            java.lang.String r14 = r14.getAssociatedParticipantIdentifier()
            boolean r14 = r4.add(r14)
            if (r14 == 0) goto Lee
            r12.add(r13)
            goto Lee
        L109:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r11 = r12.iterator()
        L112:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L17d
            java.lang.Object r12 = r11.next()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r12 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r12
            if (r0 == 0) goto L160
            java.util.List r13 = r0.getParticipantsList()
            if (r13 == 0) goto L160
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L12c:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L15c
            java.lang.Object r14 = r13.next()
            r15 = r14
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r15 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r15
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r16 = r15.getIdentity()
            java.lang.String r1 = r16.getIdentifier()
            java.lang.String r6 = r12.getAssociatedParticipantIdentifier()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r6)
            if (r1 != 0) goto L15d
            java.lang.String r1 = r15.getIdentifier()
            java.lang.String r6 = r12.getAssociatedParticipantIdentifier()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r6)
            if (r1 == 0) goto L15a
            goto L15d
        L15a:
            r6 = 4
            goto L12c
        L15c:
            r14 = 0
        L15d:
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r14 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r14
            goto L161
        L160:
            r14 = 0
        L161:
            if (r14 == 0) goto L16e
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = r14.getIdentity()
            if (r1 == 0) goto L16e
            java.lang.String r1 = r1.getIdentifier()
            goto L16f
        L16e:
            r1 = 0
        L16f:
            if (r1 != 0) goto L175
            java.lang.String r1 = r12.getAssociatedParticipantIdentifier()
        L175:
            if (r1 == 0) goto L17a
            r4.add(r1)
        L17a:
            r6 = 4
            goto L112
        L17c:
            r4 = 0
        L17d:
            if (r9 == 0) goto L22d
            java.util.List r1 = r9.getContentItemList()
            if (r1 == 0) goto L22d
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r1 = r1.iterator()
        L190:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L1b9
            java.lang.Object r11 = r1.next()
            r12 = r11
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r12 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r12
            if (r12 == 0) goto L1b2
            java.util.List r12 = r12.getRemoteArtworksList()
            if (r12 == 0) goto L1b2
            java.lang.Object r12 = p042bi.v.d0(r12)
            com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r12 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf) r12
            if (r12 == 0) goto L1b2
            com.google.protobuf.h r12 = r12.getArtworkURLTemplateData()
            goto L1b3
        L1b2:
            r12 = 0
        L1b3:
            if (r12 != 0) goto L190
            r6.add(r11)
            goto L190
        L1b9:
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r6 = r6.iterator()
        L1c7:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L1eb
            java.lang.Object r12 = r6.next()
            r13 = r12
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r13 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r13
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r13 = r13.getMetadata()
            long r13 = r13.getITunesStoreIdentifier()
            java.lang.Long r15 = new java.lang.Long
            r15.<init>(r13)
            boolean r13 = r1.add(r15)
            if (r13 == 0) goto L1c7
            r11.add(r12)
            goto L1c7
        L1eb:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Iterator r6 = r11.iterator()
        L1f4:
            boolean r11 = r6.hasNext()
            if (r11 == 0) goto L22e
            java.lang.Object r11 = r6.next()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r11 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r11
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r12 = r11.getMetadata()
            int r12 = r12.getMediaType()
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r12)
            java.lang.Object r12 = r1.get(r13)
            if (r12 != 0) goto L21b
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r1.put(r13, r12)
        L21b:
            java.util.List r12 = (java.util.List) r12
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r11 = r11.getMetadata()
            long r13 = r11.getITunesStoreIdentifier()
            java.lang.String r11 = java.lang.String.valueOf(r13)
            r12.add(r11)
            goto L1f4
        L22d:
            r1 = 0
        L22e:
            if (r4 == 0) goto L257
            Xa.h$a r6 = Xa.h.f26124a
            r2.f26895a = r10
            r2.f26896b = r9
            r2.f26897c = r0
            r2.f26898d = r4
            r2.f26899e = r1
            r2.f26903j = r8
            java.io.Serializable r6 = r6.b(r4, r2)
            if (r6 != r3) goto L246
            goto L366
        L246:
            r8 = r0
            r0 = r1
            r1 = r6
        L249:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L250
            r1 = r0
            r0 = r8
            goto L257
        L250:
            r17 = r4
            r4 = r0
            r0 = r1
            r1 = r17
            goto L25c
        L257:
            r8 = r4
            r4 = r1
            r1 = r8
            r8 = r0
            r0 = r5
        L25c:
            if (r4 == 0) goto L2e6
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Set r11 = r4.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L26b:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L295
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getKey()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            com.apple.android.music.remoteclient.generated.Item$MediaType r14 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG
            int r14 = r14.ordinal()
            if (r13 != r14) goto L26b
            java.lang.Object r13 = r12.getKey()
            java.lang.Object r12 = r12.getValue()
            r6.put(r13, r12)
            goto L26b
        L295:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2a2:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L2b8
            java.lang.Object r12 = r6.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r12 = r12.getValue()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            p042bi.s.D(r12, r11)
            goto L2a2
        L2b8:
            r2.f26895a = r10
            r2.f26896b = r9
            r2.f26897c = r8
            r6 = r1
            java.util.List r6 = (java.util.List) r6
            r2.f26898d = r6
            r6 = r4
            java.util.Map r6 = (java.util.Map) r6
            r2.f26899e = r6
            r6 = r0
            java.util.Map r6 = (java.util.Map) r6
            r2.f26900f = r6
            r2.f26903j = r7
            java.lang.String r6 = "songs"
            java.io.Serializable r6 = r10.c(r6, r11, r2)
            if (r6 != r3) goto L2d9
            goto L366
        L2d9:
            r7 = r1
            r1 = r6
        L2db:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L2e1
            r1 = r7
            goto L2e6
        L2e1:
            r6 = r1
            r1 = r0
            r0 = r6
        L2e4:
            r6 = r8
            goto L2ea
        L2e6:
            r7 = r1
            r1 = r0
            r0 = r5
            goto L2e4
        L2ea:
            if (r4 == 0) goto L377
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L2f9:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L323
            java.lang.Object r11 = r4.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r12 = r11.getKey()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            com.apple.android.music.remoteclient.generated.Item$MediaType r13 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG
            int r13 = r13.ordinal()
            if (r12 == r13) goto L2f9
            java.lang.Object r12 = r11.getKey()
            java.lang.Object r11 = r11.getValue()
            r8.put(r12, r11)
            goto L2f9
        L323:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L330:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto L346
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r11 = r11.getValue()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            p042bi.s.D(r11, r4)
            goto L330
        L346:
            r2.f26895a = r10
            r2.f26896b = r9
            r2.f26897c = r6
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            r2.f26898d = r8
            r8 = r1
            java.util.Map r8 = (java.util.Map) r8
            r2.f26899e = r8
            r8 = r0
            java.util.Map r8 = (java.util.Map) r8
            r2.f26900f = r8
            r8 = 4
            r2.f26903j = r8
            java.lang.String r8 = "music-videos"
            java.io.Serializable r2 = r10.c(r8, r4, r2)
            if (r2 != r3) goto L367
        L366:
            return r3
        L367:
            r3 = r1
            r1 = r2
            r4 = r7
            r7 = r9
            r2 = r10
        L36c:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L375
            r10 = r2
            r1 = r3
            r9 = r7
            r7 = r4
            goto L377
        L375:
            r8 = r3
            goto L37c
        L377:
            r8 = r1
            r1 = r5
            r4 = r7
            r7 = r9
            r2 = r10
        L37c:
            java.util.LinkedHashMap r9 = p042bi.H.v(r0, r1)
            if (r6 == 0) goto L3f5
            java.util.List r0 = r6.getParticipantsList()
            if (r0 == 0) goto L3f5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L393:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3b4
            java.lang.Object r3 = r0.next()
            r5 = r3
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r5 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r5
            java.lang.String r6 = r5.getIdentifier()
            if (r6 == 0) goto L393
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r5 = r5.getIdentity()
            java.lang.String r5 = r5.getIdentifier()
            if (r5 == 0) goto L393
            r1.add(r3)
            goto L393
        L3b4:
            r0 = 10
            int r0 = p042bi.p.A(r1, r0)
            int r0 = p042bi.G.n(r0)
            r3 = 16
            if (r0 >= r3) goto L3c3
            r0 = r3
        L3c3:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>(r0)
            java.util.Iterator r0 = r1.iterator()
        L3cc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f5
            java.lang.Object r1 = r0.next()
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r1
            java.lang.String r3 = r1.getIdentifier()
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = r1.getIdentity()
            java.lang.String r1 = r1.getIdentifier()
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r3, r1)
            java.lang.Object r1 = r6.getFirst()
            java.lang.Object r3 = r6.getSecond()
            r5.put(r1, r3)
            goto L3cc
        L3f5:
            r10 = r5
            java.util.List r0 = r7.getContentItemList()
            java.lang.String r1 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r0
            if (r0 == 0) goto L413
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r0.getMetadata()
            if (r0 == 0) goto L413
            boolean r0 = r0.getIsAlwaysLive()
        L411:
            r11 = r0
            goto L415
        L413:
            r0 = 0
            goto L411
        L415:
            java.util.List r0 = r7.getContentItemList()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r0
            if (r0 == 0) goto L42e
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r0.getMetadata()
            if (r0 == 0) goto L42e
            java.lang.String r0 = r0.getTitle()
        L42e:
            java.lang.String r0 = r2.f26820a
            r8.size()
            if (r4 == 0) goto L43e
            int r0 = r4.size()
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
        L43e:
            r7.getContentItemCount()
            r8.toString()
            r9.toString()
            r10.toString()
            Y9.f$a r6 = new Y9.f$a
            r6.<init>(r7, r8, r9, r10, r11)
            return r6
    }

    public final void e(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r3) {
            r2 = this;
            r3.getQueueIdentifier()
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Uj.d r3 = Nj.H.a(r3)
            Y9.f$h r0 = new Y9.f$h
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            java.util.List r1 = r1.getAllItems()
            java.lang.String r0 = "getAllItems(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getAudioVariant() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getAvailableTracks() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            java.util.Set r0 = p042bi.v.Q0(r0)
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getBufferedPosition() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.lang.String getContainerArtworkToken() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            java.lang.String r0 = r0.getContainerArtworkToken()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getContinuousPlaybackState() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            int r0 = r0.getContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCrossFadeDuration() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCrossFadeMode() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCrossFadeState() {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.lang.String getCurrentContainerHashId() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 0
            java.lang.String r1 = r1.getContainerHashIdAtIndex(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCurrentContainerIndex() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 0
            int r1 = r1.getContainerIndexAtIndex(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getCurrentContainerPersistentId() {
            r2 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.f26824e
            r0 = 0
            long r0 = r2.getContainerPersistentIdAtIndex(r0)
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.lang.String getCurrentContainerStoreId() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 0
            java.lang.String r1 = r1.getContainerStoreIdAtIndex(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCurrentContainerType() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            r0 = 0
            int r1 = r1.getContainerTypeAtIndex(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem() {
            r1 = this;
            r0 = 0
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getItemAtIndex(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat() {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackFormat$Builder r0 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
            r0.<init>()
            com.apple.android.music.playback.player.PlaybackFormat r0 = r0.build()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getCurrentPosition() {
            r11 = this;
            pa.e r11 = r11.f26825f
            r0 = 0
            if (r11 == 0) goto La5
            pa.d r11 = r11.f68230f
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r11.f68223c
            java.util.List r2 = r2.getContentItemList()
            java.lang.String r3 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L19:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L39
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r5 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r5
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r5 = r5.getMetadata()
            float r5 = r5.getPlaybackRate()
            double r5 = (double) r5
            r7 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L19
            goto L3a
        L39:
            r4 = 0
        L3a:
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r4
            if (r4 != 0) goto L4e
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r11 = r11.f68223c
            java.util.List r11 = r11.getContentItemList()
            kotlin.jvm.internal.l.f(r11, r3)
            java.lang.Object r11 = p042bi.v.d0(r11)
            r4 = r11
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r4
        L4e:
            if (r4 == 0) goto L5b
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r11 = r4.getMetadata()
            if (r11 == 0) goto L5b
            double r2 = r11.getElapsedTimeTimestamp()
            goto L5d
        L5b:
            r2 = 0
        L5d:
            if (r4 == 0) goto L6a
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r11 = r4.getMetadata()
            if (r11 == 0) goto L6a
            float r11 = r11.getPlaybackRate()
            goto L6b
        L6a:
            r11 = 0
        L6b:
            if (r4 == 0) goto L79
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r5 = r4.getMetadata()
            if (r5 == 0) goto L79
            double r5 = r5.getElapsedTime()
            long r5 = (long) r5
            goto L7a
        L79:
            r5 = r0
        L7a:
            r7 = 1000(0x3e8, float:1.401E-42)
            long r7 = (long) r7
            long r5 = r5 * r7
            if (r4 == 0) goto L8c
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r4 = r4.getMetadata()
            if (r4 == 0) goto L8c
            double r7 = r4.getDuration()
            long r7 = (long) r7
            goto L8d
        L8c:
            r7 = r0
        L8d:
            r4 = 10000(0x2710, float:1.4013E-41)
            long r9 = (long) r4
            long r7 = r7 * r9
            long r9 = F2.a.n(r2)
            float r4 = (float) r9
            float r4 = r4 * r11
            float r11 = (float) r5
            float r4 = r4 + r11
            long r4 = (long) r4
            F2.a.n(r2)
            long r0 = java.lang.Long.max(r0, r4)
            long r0 = java.lang.Long.min(r7, r0)
        La5:
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getDuration() {
            r2 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r2.getCurrentItem()
            if (r0 == 0) goto L16
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getCurrentItem()
            kotlin.jvm.internal.l.d(r2)
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.getItem()
            long r0 = r2.getDuration()
            return r0
        L16:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueIndex() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueItemCount() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueRepeatableItemCount() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            int r0 = r0.getRepeatableItemCount()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getPlaybackRate() {
            r2 = this;
            pa.e r2 = r2.f26825f
            if (r2 == 0) goto Le
            sa.f r2 = r2.f68229e
            ra.a r2 = r2.f75509e
            if (r2 == 0) goto Le
            double r0 = r2.f74895b
            float r2 = (float) r0
            return r2
        Le:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackState() {
            r1 = this;
            pa.e r0 = r1.f26825f
            if (r0 == 0) goto Ld
            sa.f r0 = r0.f68229e
            ra.a r0 = r0.f75509e
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = r0.f74894a
            goto Le
        Ld:
            r0 = 0
        Le:
            java.util.Objects.toString(r0)
            pa.e r1 = r1.f26825f
            if (r1 == 0) goto L24
            sa.f r1 = r1.f68229e
            ra.a r1 = r1.f75509e
            if (r1 == 0) goto L24
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = r1.f74894a
            if (r1 == 0) goto L24
            int r1 = p034ba.a.f(r1)
            return r1
        L24:
            r1 = 3
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
            r1 = this;
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy$Companion r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.Companion
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.f26823d
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r1 = r0.with(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean getQueueHasMultipleContainers() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            boolean r0 = r0.getQueueHasMultipleContainers()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems() {
            r1 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = r1.f26824e
            java.util.List r1 = r1.getUpcomingItems()
            java.lang.String r0 = "getUpcomingItems(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getRepeatMode() {
            r0 = this;
            pa.e r0 = r0.f26825f
            if (r0 == 0) goto L11
            sa.f r0 = r0.f68229e
            ra.a r0 = r0.f75509e
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r0.f74896c
            if (r0 == 0) goto L11
            int r0 = p034ba.a.d(r0)
            return r0
        L11:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getSavedPlaybackPosition() {
            r2 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getShuffleMode() {
            r0 = this;
            pa.e r0 = r0.f26825f
            if (r0 == 0) goto L11
            sa.f r0 = r0.f68229e
            ra.a r0 = r0.f75509e
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = r0.f74897d
            if (r0 == 0) goto L11
            int r0 = p034ba.a.e(r0)
            return r0
        L11:
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final java.lang.String getSourceContainerTitle() {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            java.lang.String r0 = r0.getSourceContainerTitle()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final com.apple.android.music.playback.player.PlaybackFormat getTargetedPlaybackFormat(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackFormat$Builder r0 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
            r0.<init>()
            com.apple.android.music.playback.player.PlaybackFormat r0 = r0.build()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVideoHeight() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getVideoPixelAspectRatio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVideoWidth() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getVocalAttenuationLevel() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVocalAttenuationMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVocalAttenuationState() {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean isBuffering() {
            r3 = this;
            pa.e r3 = r3.f26825f
            r0 = 0
            if (r3 == 0) goto La
            sa.f r3 = r3.f68229e
            ra.a r3 = r3.f75509e
            goto Lb
        La:
            r3 = r0
        Lb:
            if (r3 == 0) goto L10
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = r3.f74894a
            goto L11
        L10:
            r1 = r0
        L11:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r2 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Playing
            if (r1 == r2) goto L17
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            if (r3 == 0) goto L1c
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = r3.f74894a
        L1c:
            java.util.Objects.toString(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean isLiveStream() {
            r2 = this;
            boolean r0 = r2.l
            if (r0 != 0) goto L2c
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.f26824e
            r0 = 0
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getItemAtIndex(r0)
            if (r2 == 0) goto L2b
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.getItem()
            java.lang.String r1 = "getItem(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            boolean r1 = r2 instanceof com.apple.android.music.playback.model.RadioMediaItem
            if (r1 == 0) goto L2b
            com.apple.android.music.playback.model.RadioMediaItem r2 = (com.apple.android.music.playback.model.RadioMediaItem) r2
            boolean r1 = r2.isLiveRadio()
            if (r1 == 0) goto L2b
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r2 = r2.getStreamType()
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            if (r2 != r1) goto L2b
            goto L2c
        L2b:
            return r0
        L2c:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void moveQueueItemWithId(long r1, long r3, int r5) {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            r0.moveItemWithId(r1, r3, r5)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void pause() {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$f r1 = new Y9.f$f
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void play() {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$g r1 = new Y9.f$g
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.prepare(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, int r3, boolean r4) {
            r1 = this;
            java.lang.String r3 = "queueProvider"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 1
            r0 = -1
            r1.prepare(r2, r3, r4, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, int r4, boolean r5, int r6) {
            r2 = this;
            java.lang.String r6 = "queueProvider"
            kotlin.jvm.internal.l.g(r3, r6)
            int r6 = r3.getShuffleMode()
            r0 = 0
            r1 = 1
            if (r6 != r1) goto L17
            r3.setShuffleMode(r0)
            pa.e r6 = r2.f26825f
            if (r6 == 0) goto L1d
            r6.f68233i = r1
            goto L1d
        L17:
            pa.e r6 = r2.f26825f
            if (r6 == 0) goto L1d
            r6.f68233i = r0
        L1d:
            pa.e r6 = r2.f26825f
            if (r6 == 0) goto L23
            r6.f68232h = r5
        L23:
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.f26824e
            r2.addItems(r3, r4)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r1.prepare(r2, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void release() {
            r2 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r2.f26824e
            Y9.f$b r1 = r2.f26826g
            r0.removeListener(r1)
            r0.release()
            r0 = 0
            r2.f26825f = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r2.f26822c = r0
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.AbstractSet r0 = r1.f26822c
            java.util.LinkedHashSet r2 = p042bi.L.r(r0, r2)
            r1.f26822c = r2
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0 = this;
            kotlin.jvm.internal.l.d(r1)
            r1.getId()
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            r0.removeProvider(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeQueueItemWithId(long r1) {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            r0.removeItemWithId(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void restoreState(boolean r4, boolean r5) {
            r3 = this;
            Ba.P r4 = new Ba.P
            r5 = 1
            r4.<init>(r3, r5)
            android.os.Handler r3 = r3.f26821b
            int r0 = Oj.f.f15195a
            Oj.d r0 = new Oj.d
            r1 = 0
            java.lang.String r2 = "WranglerPlayerController"
            r0.<init>(r3, r2, r1)
            Uj.d r3 = Nj.H.a(r0)
            U3.f r1 = new U3.f
            r1.<init>(r4, r5)
            ei.e r3 = r3.f22923a
            r0.c0(r3, r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void seekToPosition(long r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$i r1 = new Y9.f$i
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setContinuousPlaybackState(boolean r4) {
            r3 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r3.f26824e
            r0.setContinuousPlaybackState(r4)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$j r1 = new Y9.f$j
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setCrossFadeDuration(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setCrossFadeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setItemPositionProvider(com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setMediaAssetCacheUpdateWhenReady() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setPauseReason(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setQueueUpcomingItemsMaxCount(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r0.f26824e
            r0.setUpcomingItemsMaxCount(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setRadioLikeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setRepeatMode(int r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$k r1 = new Y9.f$k
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setShuffleMode(int r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$l r1 = new Y9.f$l
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setTimedTextOutputHandler(com.apple.android.music.playback.player.TimedTextOutput r1, android.os.Handler r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setTimedTextTrackSelection(com.apple.android.music.playback.model.MediaPlayerTrackInfo r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVideoOutputSurface(android.view.Surface r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVocalAttenuationLevel(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVocalAttenuationMode(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVolume(java.lang.Float r4) {
            r3 = this;
            float r4 = r4.floatValue()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.q r1 = new Y9.q
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToNextItem() {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$m r1 = new Y9.f$m
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToPreviousItem() {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$n r1 = new Y9.f$n
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToQueueItemWithId(long r9) {
            r8 = this;
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r8.f26824e
            int r1 = r0.indexOfId(r9)
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r0.getItemAtIndex(r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$o r2 = new Y9.f$o
            r7 = 0
            r4 = r8
            r5 = r9
            r2.<init>(r3, r4, r5, r7)
            r8 = 3
            r9 = 0
            Nj.C1699g.c(r0, r9, r9, r2, r8)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void stop() {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.f$p r1 = new Y9.f$p
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
