package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f75535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f75536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sa.l.a f75537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p458wc.b f75538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p381sa.d f75539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Map<java.util.UUID, p308oi.l<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf, kotlin.Unit>> f75540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p381sa.f f75541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Nj.O f75542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList f75543i;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements wc.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p381sa.l f75544a;

        /* JADX INFO: renamed from: sa.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0824a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f75545a = null;

            static {
                    wc.b$b[] r0 = p458wc.b.EnumC0873b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    wc.b$b r1 = p458wc.b.EnumC0873b.CONNECTED     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    wc.b$b r1 = p458wc.b.EnumC0873b.ERROR     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    sa.l.a.C0824a.f75545a = r0
                    return
            }
        }

        public a(p381sa.l r1) {
                r0 = this;
                r0.<init>()
                r0.f75544a = r1
                return
        }

        @Override // wc.b.a
        public final void a() {
                r5 = this;
                r0 = 0
                r1 = 0
                sa.l r5 = r5.f75544a
                java.util.ArrayList r2 = r5.f75543i
                r2.size()
                r2.clear()
                sa.f r5 = r5.f75541g
                if (r5 == 0) goto Lae
                Nj.J0 r2 = r5.f75515k
                if (r2 == 0) goto L19
                java.lang.String r3 = "Cancel Joni attempt because the Connection pipe was closed."
                Nj.C1727u0.f(r2, r3)
            L19:
                r5.f75515k = r1
                pa.e$a r5 = r5.f75506b
                pa.e r5 = r5.f68234a
                Y9.f r5 = r5.f68226b
                boolean r2 = r5.f26828j
                r3 = 1
                if (r2 != r3) goto L28
                goto Lae
            L28:
                r5.f26828j = r3
                Y9.f$c r2 = new Y9.f$c
                Y9.f$c$a r3 = Y9.f.c.a.RemoteEndDisconnected
                r2.<init>(r3)
                Y9.b r3 = new Y9.b
                r3.<init>(r5, r0, r2)
                r5.a(r3)
                Z9.a r2 = r5.f26827h
                boolean r3 = r2 instanceof p012aa.a
                if (r3 == 0) goto L42
                aa.a r2 = (p012aa.a) r2
                goto L43
            L42:
                r2 = r1
            L43:
                if (r2 == 0) goto L68
                java.util.ArrayList r3 = r2.f28928c
                monitor-enter(r3)
                java.util.ArrayList r2 = r2.f28928c     // Catch: java.lang.Throwable -> L65
                java.util.List r2 = p042bi.v.M0(r2)     // Catch: java.lang.Throwable -> L65
                monitor-exit(r3)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L55:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L68
                java.lang.Object r3 = r2.next()
                Z9.a$a r3 = (Z9.a.InterfaceC0318a) r3
                r3.a()
                goto L55
            L65:
                r5 = move-exception
                monitor-exit(r3)
                throw r5
            L68:
                com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r5.f26824e
                com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getItemAtIndex(r0)
                if (r2 == 0) goto L75
                com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.getItem()
                goto L76
            L75:
                r3 = r1
            L76:
                boolean r4 = r3 instanceof com.apple.android.music.playback.model.StoreMediaItem
                if (r4 == 0) goto L7d
                com.apple.android.music.playback.model.StoreMediaItem r3 = (com.apple.android.music.playback.model.StoreMediaItem) r3
                goto L7e
            L7d:
                r3 = r1
            L7e:
                if (r3 == 0) goto L85
                java.lang.String r3 = r3.getRadioStationId()
                goto L86
            L85:
                r3 = r1
            L86:
                if (r2 == 0) goto L91
                com.apple.android.music.playback.model.PlayerMediaItem r4 = r2.getItem()
                if (r4 == 0) goto L91
                r4.getType()
            L91:
                if (r2 == 0) goto Lae
                if (r3 == 0) goto Lae
                java.lang.String r2 = "ra."
                boolean r0 = Gj.w.E(r3, r2, r0)
                if (r0 == 0) goto Lae
                Xj.c r0 = Nj.Y.f13596a
                Xj.b r0 = Xj.b.f26480b
                Uj.d r0 = Nj.H.a(r0)
                Y9.f$d r2 = new Y9.f$d
                r2.<init>(r5, r3, r1)
                r5 = 3
                Nj.C1699g.a(r0, r1, r1, r2, r5)
            Lae:
                return
        }

        @Override // wc.b.a
        public final void b(p458wc.b.EnumC0873b r7, p458wc.b.EnumC0873b r8) {
                r6 = this;
                java.lang.String r0 = "oldState"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "newState"
                kotlin.jvm.internal.l.g(r8, r0)
                sa.l r6 = r6.f75544a
                java.lang.String r0 = r6.f75536b
                r7.toString()
                r8.toString()
                int[] r7 = sa.l.a.C0824a.f75545a
                int r0 = r8.ordinal()
                r7 = r7[r0]
                r0 = 1
                r1 = 3
                r2 = 0
                if (r7 == r0) goto L87
                r0 = 2
                if (r7 == r0) goto L26
                goto Lad
            L26:
                sa.f r7 = r6.f75541g
                if (r7 == 0) goto Lad
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r3 = "TODO: way to pull out of groupActivity?"
                r0.<init>(r3)
                sa.l r3 = r7.f75505a
                wc.b r4 = r3.f75538d
                java.lang.String r5 = "groupActivities"
                if (r4 == 0) goto L83
                wc.b$b r4 = r4.state()
                r0.toString()
                java.util.Objects.toString(r4)
                wc.b r3 = r3.f75538d
                if (r3 == 0) goto L7f
                wc.b$b r3 = r3.state()
                wc.b$b r4 = p458wc.b.EnumC0873b.ERROR
                pa.e$a r5 = r7.f75506b
                if (r3 != r4) goto L72
                int r3 = r7.f75512h
                if (r3 <= 0) goto L72
                int r3 = r3 + (-1)
                r7.f75512h = r3
                sa.f$a r3 = sa.f.a.ReConnecting
                sa.f$a r4 = r7.f75508d
                r7.f75508d = r3
                r5.a(r4, r3)
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Uj.d r3 = Nj.H.a(r3)
                sa.i r4 = new sa.i
                r4.<init>(r7, r2)
                Nj.C1699g.c(r3, r2, r2, r4, r1)
            L72:
                pa.e r7 = r5.f68234a
                java.lang.String r1 = r7.f68228d
                java.lang.String.valueOf(r0)
                Y9.f r7 = r7.f68226b
                r7.b(r0)
                goto Lad
            L7f:
                kotlin.jvm.internal.l.m(r5)
                throw r2
            L83:
                kotlin.jvm.internal.l.m(r5)
                throw r2
            L87:
                sa.f r7 = r6.f75541g
                if (r7 == 0) goto Lad
                Nj.J0 r0 = r7.f75515k
                if (r0 == 0) goto L94
                java.lang.String r3 = "Cancel previous handshake job because a new one is about to start"
                Nj.C1727u0.f(r0, r3)
            L94:
                r7.f75515k = r2
                pa.a r0 = r7.f75514j
                if (r0 == 0) goto Lad
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Uj.d r3 = Nj.H.a(r3)
                sa.h r4 = new sa.h
                r4.<init>(r7, r0, r2)
                Nj.J0 r0 = Nj.C1699g.c(r3, r2, r2, r4, r1)
                r7.f75515k = r0
            Lad:
                java.util.ArrayList r6 = r6.f75543i
                r6.size()
                java.util.Objects.toString(r8)
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r0 = r6.iterator()
            Lbe:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto Le4
                java.lang.Object r1 = r0.next()
                sa.l$b r1 = (sa.l.b) r1
                Ba.q r2 = r1.f75546a
                java.lang.Object r2 = r2.invoke(r8)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto Lbe
                java.util.Objects.toString(r8)
                V.t r2 = r1.f75547b
                r2.invoke()
                r7.add(r1)
                goto Lbe
            Le4:
                r6.removeAll(r7)
                return
        }

        @Override // wc.b.a
        public final void c(byte[] r15) {
                r14 = this;
                r0 = 3
                r1 = 1
                r2 = 0
                sa.l r14 = r14.f75544a
                java.lang.String r3 = r14.f75536b
                sa.d r3 = r14.f75539e
                r3.getClass()
                java.lang.Object r3 = r3.f75504b
                java.util.ArrayList r3 = (java.util.ArrayList) r3
                java.util.List r15 = p042bi.n.i0(r15)
                java.util.Collection r15 = (java.util.Collection) r15
                r3.addAll(r15)
                sa.d r15 = r14.f75539e
                r15.getClass()
                sa.c r3 = new sa.c
                r3.<init>(r15)
            L23:
                boolean r15 = r3.hasNext()
                if (r15 == 0) goto L3cb
                java.lang.Object r15 = r3.next()
                byte[] r15 = (byte[]) r15
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r4 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()     // Catch: com.google.protobuf.L -> L3bb
                com.google.protobuf.a$a r4 = r4.mergeFrom(r15)     // Catch: com.google.protobuf.L -> L3bb
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r4 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r4     // Catch: com.google.protobuf.L -> L3bb
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r15 = r4.build()     // Catch: com.google.protobuf.L -> L3bb
                java.lang.String r4 = r14.f75536b
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Received msg: "
                r5.<init>(r6)
                r5.append(r15)
                java.lang.String r5 = r5.toString()
                Gj.C1149a.r(r4, r5)
                java.lang.String r4 = r15.getReplyIdentifier()
                java.lang.String r5 = "getReplyIdentifier(...)"
                kotlin.jvm.internal.l.f(r4, r5)
                java.util.UUID r4 = java.util.UUID.fromString(r4)     // Catch: java.lang.Exception -> L5e
                goto L5f
            L5e:
                r4 = 0
            L5f:
                if (r4 != 0) goto L354
                sa.f r4 = r14.f75541g
                if (r4 == 0) goto L23
                boolean r5 = r15.hasDeviceInfoMessage()
                pa.e$a r6 = r4.f75506b
                pa.e r7 = r6.f68234a
                if (r5 == 0) goto L7d
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r5 = r15.getDeviceInfoMessage()
                java.lang.String r8 = "getDeviceInfoMessage(...)"
                kotlin.jvm.internal.l.f(r5, r8)
                Y9.f r8 = r7.f68226b
                r5.toString()
            L7d:
                boolean r5 = r15.hasSetStateMessage()
                ra.a r8 = r4.f75509e
                if (r5 == 0) goto L2c0
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                boolean r5 = r5.hasPlaybackQueue()
                java.lang.String r9 = "getPlaybackQueue(...)"
                if (r5 == 0) goto L100
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r5.getPlaybackQueue()
                r5.getContentItemCount()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r5.getPlaybackQueue()
                r5.getQueueIdentifier()
                boolean r5 = r15.hasPlaybackQueueRequest()
                if (r5 == 0) goto Lbb
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r5.getPlaybackQueue()
                kotlin.jvm.internal.l.f(r5, r9)
                Y9.f r5 = r7.f68226b
                goto L100
            Lbb:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r5.getPlaybackQueue()
                kotlin.jvm.internal.l.f(r5, r9)
                pa.e r7 = r6.f68234a
                sa.f r7 = r7.f68229e
                r7.getClass()
                ra.a r7 = r7.f75509e
                F2.a.k(r7, r5)
                pa.e r7 = r6.f68234a
                pa.d r7 = r7.f68230f
                r7.getClass()
                int r10 = r5.getContentItemCount()
                r11 = r2
            Lde:
                if (r11 >= r10) goto Lf9
                java.util.List r12 = r5.getContentItemList()
                java.lang.Object r12 = r12.get(r11)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r12 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r12
                monitor-enter(r7)
                kotlin.jvm.internal.l.d(r12)     // Catch: java.lang.Throwable -> Lf6
                r7.a(r12)     // Catch: java.lang.Throwable -> Lf6
                kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lf6
                monitor-exit(r7)
                int r11 = r11 + r1
                goto Lde
            Lf6:
                r14 = move-exception
                monitor-exit(r7)
                throw r14
            Lf9:
                pa.e r7 = r6.f68234a
                Y9.f r7 = r7.f68226b
                r7.e(r5)
            L100:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                boolean r5 = r5.hasPlaybackState()
                java.lang.String r7 = "getSupportedCommands(...)"
                if (r5 == 0) goto L1a6
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r5 = r8.f74894a
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r10 = r15.getSetStateMessage()
                java.lang.String r11 = "getSetStateMessage(...)"
                kotlin.jvm.internal.l.f(r10, r11)
                boolean r11 = r10.hasPlaybackState()
                java.lang.String r12 = "<set-?>"
                if (r11 == 0) goto L128
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r11 = r10.getPlaybackState()
                kotlin.jvm.internal.l.g(r11, r12)
                r8.f74894a = r11
            L128:
                boolean r11 = r10.hasNowPlayingInfo()
                if (r11 == 0) goto L155
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r11 = r10.getNowPlayingInfo()
                java.lang.String r13 = "getNowPlayingInfo(...)"
                kotlin.jvm.internal.l.f(r11, r13)
                boolean r13 = r11.hasRepeatMode()
                if (r13 == 0) goto L146
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r13 = r11.getRepeatMode()
                kotlin.jvm.internal.l.g(r13, r12)
                r8.f74896c = r13
            L146:
                boolean r13 = r11.hasShuffleMode()
                if (r13 == 0) goto L155
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r11 = r11.getShuffleMode()
                kotlin.jvm.internal.l.g(r11, r12)
                r8.f74897d = r11
            L155:
                boolean r11 = r10.hasPlaybackQueue()
                if (r11 == 0) goto L165
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r11 = r10.getPlaybackQueue()
                kotlin.jvm.internal.l.f(r11, r9)
                F2.a.k(r8, r11)
            L165:
                boolean r9 = r10.hasSupportedCommands()
                if (r9 == 0) goto L175
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r9 = r10.getSupportedCommands()
                kotlin.jvm.internal.l.f(r9, r7)
                F2.a.l(r8, r9)
            L175:
                r8.toString()
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r9 = r8.f74894a
                r6.getClass()
                java.lang.String r10 = "oldState"
                kotlin.jvm.internal.l.g(r5, r10)
                java.lang.String r10 = "newState"
                kotlin.jvm.internal.l.g(r9, r10)
                pa.e r10 = r6.f68234a
                Y9.f r10 = r10.f68226b
                r10.getClass()
                java.lang.String r11 = "oldState"
                kotlin.jvm.internal.l.g(r5, r11)
                java.lang.String r11 = "newState"
                kotlin.jvm.internal.l.g(r9, r11)
                r5.name()
                r9.name()
                Y9.c r11 = new Y9.c
                r11.<init>(r10, r5, r9, r2)
                r10.a(r11)
            L1a6:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r5 = r5.getNowPlayingInfo()
                boolean r5 = r5.hasShuffleMode()
                if (r5 != 0) goto L1c2
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r5 = r5.getNowPlayingInfo()
                boolean r5 = r5.hasRepeatMode()
                if (r5 == 0) goto L1fa
            L1c2:
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r5 = r8.f74897d
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r9 = r8.f74896c
                r6.getClass()
                java.lang.String r10 = "shuffleMode"
                kotlin.jvm.internal.l.g(r5, r10)
                java.lang.String r10 = "repeatMode"
                kotlin.jvm.internal.l.g(r9, r10)
                pa.e r10 = r6.f68234a
                Y9.f r10 = r10.f68226b
                r10.getClass()
                java.lang.String r11 = "shuffleMode"
                kotlin.jvm.internal.l.g(r5, r11)
                java.lang.String r11 = "repeatMode"
                kotlin.jvm.internal.l.g(r9, r11)
                r5.name()
                r9.name()
                com.apple.android.music.playback.queue.LocalPlaybackQueueManager r10 = r10.f26824e
                int r5 = p034ba.a.e(r5)
                r10.setShuffleMode(r5, r2)
                int r5 = p034ba.a.d(r9)
                r10.setRepeatMode(r5)
            L1fa:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                boolean r5 = r5.hasSupportedCommands()
                if (r5 == 0) goto L2c0
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r5 = r5.getSupportedCommands()
                r4.f75510f = r5
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5 = r15.getSetStateMessage()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r5 = r5.getSupportedCommands()
                kotlin.jvm.internal.l.f(r5, r7)
                F2.a.l(r8, r5)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r5 = r4.f75510f
                java.lang.String r7 = "supportedCommands"
                kotlin.jvm.internal.l.f(r5, r7)
                r6.getClass()
                java.lang.String r7 = "newSupportedCommands"
                kotlin.jvm.internal.l.g(r5, r7)
                pa.e r7 = r6.f68234a
                Y9.f r7 = r7.f68226b
                r7.getClass()
                java.lang.String r9 = "newSupportedCommands"
                kotlin.jvm.internal.l.g(r5, r9)
                pa.e r9 = r7.f26825f
                if (r9 == 0) goto L24a
                sa.f r9 = r9.f68229e
                ra.a r9 = r9.f75509e
                if (r9 == 0) goto L24a
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r9 = r9.f74894a
                if (r9 == 0) goto L24a
                int r9 = p034ba.a.f(r9)
                goto L24b
            L24a:
                r9 = r0
            L24b:
                Y9.d r10 = new Y9.d
                r10.<init>(r7, r9)
                r7.a(r10)
                com.apple.android.music.remoteclient.generated.CommandProtobuf r9 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeRepeatMode
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r9 = Gj.f.e(r5, r9)
                com.apple.android.music.playback.queue.LocalPlaybackQueueManager r10 = r7.f26824e
                if (r9 == 0) goto L279
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r9 = r9.getRepeatMode()
                if (r9 == 0) goto L279
                boolean r11 = r10.canSetRepeatMode()
                if (r11 == 0) goto L274
                p034ba.a.d(r9)
                int r9 = p034ba.a.d(r9)
                r10.setRepeatMode(r9)
                goto L279
            L274:
                p034ba.a.d(r9)
                r7.f26829k = r1
            L279:
                com.apple.android.music.remoteclient.generated.CommandProtobuf r9 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeShuffleMode
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r9 = Gj.f.e(r5, r9)
                if (r9 == 0) goto L29d
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r9 = r9.getShuffleMode()
                if (r9 == 0) goto L29d
                boolean r11 = r10.canSetShuffleMode()
                if (r11 == 0) goto L298
                p034ba.a.e(r9)
                int r9 = p034ba.a.e(r9)
                r10.setShuffleMode(r9, r2)
                goto L29d
            L298:
                p034ba.a.e(r9)
                r7.f26829k = r1
            L29d:
                com.apple.android.music.remoteclient.generated.CommandProtobuf r9 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeQueueEndAction
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r5 = Gj.f.e(r5, r9)
                if (r5 == 0) goto L2ab
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r5 = r5.getCurrentQueueEndAction()
                if (r5 != 0) goto L2ad
            L2ab:
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r5 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Reset
            L2ad:
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r9 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.AutoPlay
                if (r5 != r9) goto L2b3
                r5 = r1
                goto L2b4
            L2b3:
                r5 = r2
            L2b4:
                boolean r9 = r10.canSetContinuousPlaybackMode()
                if (r9 == 0) goto L2be
                r10.setContinuousPlaybackState(r5)
                goto L2c0
            L2be:
                r7.f26829k = r1
            L2c0:
                boolean r5 = r15.hasUpdateContentItemMessage()
                if (r5 == 0) goto L340
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r5 = r15.getUpdateContentItemMessage()
                java.lang.String r7 = "getUpdateContentItemMessage(...)"
                kotlin.jvm.internal.l.f(r5, r7)
                java.lang.String r9 = "<this>"
                kotlin.jvm.internal.l.g(r8, r9)
                int r9 = r5.getContentItemsCount()
                if (r9 <= 0) goto L300
                java.util.List r5 = r5.getContentItemsList()
                java.lang.Object r5 = r5.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r5 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r5
                boolean r9 = r5.hasMetadata()
                if (r9 == 0) goto L300
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r5 = r5.getMetadata()
                java.lang.String r9 = "getMetadata(...)"
                kotlin.jvm.internal.l.f(r5, r9)
                boolean r9 = r5.hasPlaybackRate()
                if (r9 == 0) goto L300
                float r5 = r5.getPlaybackRate()
                double r9 = (double) r5
                r8.f74895b = r9
            L300:
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r5 = r15.getUpdateContentItemMessage()
                kotlin.jvm.internal.l.f(r5, r7)
                pa.e r7 = r6.f68234a
                pa.d r7 = r7.f68230f
                r7.getClass()
                int r9 = r5.getContentItemsCount()
                r10 = r2
            L313:
                if (r10 >= r9) goto L32e
                java.util.List r11 = r5.getContentItemsList()
                java.lang.Object r11 = r11.get(r10)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r11 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r11
                monitor-enter(r7)
                kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Throwable -> L32b
                r7.a(r11)     // Catch: java.lang.Throwable -> L32b
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L32b
                monitor-exit(r7)
                int r10 = r10 + r1
                goto L313
            L32b:
                r14 = move-exception
                monitor-exit(r7)
                throw r14
            L32e:
                pa.e r6 = r6.f68234a
                Y9.f r6 = r6.f68226b
                r6.getClass()
                r5.getContentItemsCount()
                P.e r7 = new P.e
                r7.<init>(r6, r0, r5)
                r6.a(r7)
            L340:
                boolean r5 = r15.hasPlayerClientParticipantsUpdateMessage()
                if (r5 == 0) goto L34f
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r15 = r15.getPlayerClientParticipantsUpdateMessage()
                r4.l = r15
                r15.getParticipantsCount()
            L34f:
                java.util.Objects.toString(r8)
                goto L23
            L354:
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                monitor-enter(r14)
                java.util.Map<java.util.UUID, oi.l<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf, kotlin.Unit>> r6 = r14.f75540f     // Catch: java.lang.Throwable -> L396
                java.lang.String r7 = "waitingReply"
                kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Throwable -> L396
                java.util.Set r6 = r6.entrySet()     // Catch: java.lang.Throwable -> L396
                java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L396
            L369:
                boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L396
                if (r7 == 0) goto L398
                java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L396
                java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch: java.lang.Throwable -> L396
                java.lang.Object r8 = r7.getKey()     // Catch: java.lang.Throwable -> L396
                java.util.UUID r8 = (java.util.UUID) r8     // Catch: java.lang.Throwable -> L396
                java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L396
                oi.l r7 = (p308oi.l) r7     // Catch: java.lang.Throwable -> L396
                int r9 = r4.compareTo(r8)     // Catch: java.lang.Throwable -> L396
                if (r9 != 0) goto L369
                java.util.Objects.toString(r8)     // Catch: java.lang.Throwable -> L396
                kotlin.Pair r8 = new kotlin.Pair     // Catch: java.lang.Throwable -> L396
                r8.<init>(r15, r7)     // Catch: java.lang.Throwable -> L396
                r5.add(r8)     // Catch: java.lang.Throwable -> L396
                r6.remove()     // Catch: java.lang.Throwable -> L396
                goto L369
            L396:
                r15 = move-exception
                goto L3b9
            L398:
                kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L396
                monitor-exit(r14)
                java.util.Iterator r15 = r5.iterator()
            L39f:
                boolean r4 = r15.hasNext()
                if (r4 == 0) goto L23
                java.lang.Object r4 = r15.next()
                kotlin.Pair r4 = (kotlin.Pair) r4
                java.lang.Object r5 = r4.getSecond()
                oi.l r5 = (p308oi.l) r5
                java.lang.Object r4 = r4.getFirst()
                r5.invoke(r4)
                goto L39f
            L3b9:
                monitor-exit(r14)
                throw r15
            L3bb:
                r0 = move-exception
                java.lang.String r14 = r14.f75536b
                java.lang.String r15 = java.util.Arrays.toString(r15)
                java.lang.String r1 = "toString(...)"
                kotlin.jvm.internal.l.f(r15, r1)
                Gj.C1149a.r(r14, r15)
                throw r0
            L3cb:
                return
        }

        @Override // wc.b.a
        public final void d(p458wc.a[] r5) {
                r4 = this;
                java.lang.String r0 = "participants"
                kotlin.jvm.internal.l.g(r5, r0)
                sa.l r4 = r4.f75544a
                java.lang.String r1 = r4.f75536b
                int r1 = r5.length
                r2 = 0
            Lb:
                if (r2 >= r1) goto L15
                r3 = r5[r2]
                java.util.Objects.toString(r3)
                int r2 = r2 + 1
                goto Lb
            L15:
                sa.f r4 = r4.f75541g
                if (r4 == 0) goto L3f
                r4.f75511g = r5
                pa.e$a r4 = r4.f75506b
                r4.getClass()
                kotlin.jvm.internal.l.g(r5, r0)
                pa.e r4 = r4.f68234a
                Y9.f r4 = r4.f68226b
                r4.getClass()
                kotlin.jvm.internal.l.g(r5, r0)
                Xj.c r0 = Nj.Y.f13596a
                Xj.b r0 = Xj.b.f26480b
                Uj.d r0 = Nj.H.a(r0)
                Y9.f$e r1 = new Y9.f$e
                r2 = 0
                r1.<init>(r5, r4, r2)
                r4 = 3
                Nj.C1699g.c(r0, r2, r2, r1, r4)
            L3f:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ba.C0974q f75546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V.C2528t f75547b;

        public b(Ba.C0974q r1, V.C2528t r2) {
                r0 = this;
                r0.<init>()
                r0.f75546a = r1
                r0.f75547b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L21
            L3:
                boolean r0 = r3 instanceof sa.l.b
                if (r0 != 0) goto L8
                goto L1f
            L8:
                sa.l$b r3 = (sa.l.b) r3
                Ba.q r0 = r3.f75546a
                Ba.q r1 = r2.f75546a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L1f
            L15:
                V.t r2 = r2.f75547b
                V.t r3 = r3.f75547b
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L21
            L1f:
                r2 = 0
                return r2
            L21:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                Ba.q r0 = r1.f75546a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                V.t r1 = r1.f75547b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Subscriber(check="
                r0.<init>(r1)
                Ba.q r1 = r2.f75546a
                r0.append(r1)
                java.lang.String r1 = ", block="
                r0.append(r1)
                V.t r2 = r2.f75547b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.remoteclient.transport.ProtoTransport$constructorTask$1", f = "ProtoTransport.kt", l = {77}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p381sa.l f75548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p381sa.l f75550c;

        public c(p381sa.l r1, kotlin.coroutines.Continuation<? super sa.l.c> r2) {
                r0 = this;
                r0.f75550c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                sa.l$c r1 = new sa.l$c
                sa.l r0 = r0.f75550c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                sa.l$c r0 = (sa.l.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f75549b
                r2 = 1
                sa.l r3 = r4.f75550c
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                sa.l r4 = r4.f75548a
                p020ai.r.b(r5)
                goto L2e
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.String r5 = r3.f75536b
                xc.d$a r5 = p477xc.d.f83753o
                android.content.Context r1 = r3.f75535a
                r4.f75548a = r3
                r4.f75549b = r2
                java.lang.Object r5 = r5.a(r1, r4)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                r4 = r3
            L2e:
                wc.b r5 = (p458wc.b) r5
                r4.f75538d = r5
                wc.b r4 = r3.f75538d
                if (r4 == 0) goto L49
                sa.l$a r5 = r3.f75537c
                r4.d(r5)
                java.lang.String r4 = r3.f75536b
                java.lang.String r5 = "SVGroupActivitiesImpl instance created."
                int r4 = android.util.Log.i(r4, r5)
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r4)
                return r5
            L49:
                java.lang.String r4 = "groupActivities"
                kotlin.jvm.internal.l.m(r4)
                r4 = 0
                throw r4
        }
    }

    public l(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            r3.f75535a = r4
            java.lang.Class<sa.l> r4 = p381sa.l.class
            java.lang.String r4 = r4.getSimpleName()
            r3.f75536b = r4
            sa.l$a r4 = new sa.l$a
            r4.<init>(r3)
            r3.f75537c = r4
            sa.d r4 = new sa.d
            r0 = 0
            r4.<init>(r0)
            r3.f75539e = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Map r4 = java.util.Collections.synchronizedMap(r4)
            r3.f75540f = r4
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            Uj.d r4 = Nj.H.a(r4)
            sa.l$c r0 = new sa.l$c
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.O r4 = Nj.C1699g.a(r4, r1, r1, r0, r2)
            r3.f75542h = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f75543i = r4
            return
    }

    public static /* synthetic */ java.io.Serializable c(p381sa.l r2, com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r3, p150gi.c r4) {
            r0 = 7
            Hj.c r1 = Hj.c.SECONDS
            long r0 = Gj.C1149a.u(r0, r1)
            java.io.Serializable r2 = r2.b(r3, r0, r4)
            return r2
    }

    public final void a(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2) {
            r1 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = r2.toBuilder()
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = r2.setUniqueIdentifier(r0)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = r2.build()
            java.util.Objects.toString(r2)
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r2.writeDelimitedTo(r0)
            wc.b r1 = r1.f75538d
            if (r1 == 0) goto L35
            byte[] r2 = r0.toByteArray()
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1.a(r2)
            return
        L35:
            java.lang.String r1 = "groupActivities"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    public final java.io.Serializable b(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7, long r8, p150gi.c r10) {
            r6 = this;
            boolean r0 = r10 instanceof p381sa.m
            if (r0 == 0) goto L13
            r0 = r10
            sa.m r0 = (p381sa.m) r0
            int r1 = r0.f75556f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75556f = r1
            goto L18
        L13:
            sa.m r0 = new sa.m
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f75554d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f75556f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r8 = r0.f75553c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = r0.f75552b
            sa.l r6 = r0.f75551a
            p020ai.r.b(r10)     // Catch: Nj.Q0 -> L2d
            goto L72
        L2d:
            r10 = move-exception
            goto L75
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p020ai.r.b(r10)
            java.util.UUID r10 = java.util.UUID.randomUUID()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = r7.toBuilder()
            java.util.UUID r4 = java.util.UUID.randomUUID()
            java.lang.String r4 = r4.toString()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = r2.setUniqueIdentifier(r4)
            java.lang.String r4 = r10.toString()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = r2.setReplyIdentifier(r4)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = r2.build()
            java.util.Objects.toString(r2)
            sa.n r4 = new sa.n     // Catch: Nj.Q0 -> L2d
            r5 = 0
            r4.<init>(r5, r2, r6, r10)     // Catch: Nj.Q0 -> L2d
            r0.f75551a = r6     // Catch: Nj.Q0 -> L2d
            r0.f75552b = r7     // Catch: Nj.Q0 -> L2d
            r0.f75553c = r8     // Catch: Nj.Q0 -> L2d
            r0.f75556f = r3     // Catch: Nj.Q0 -> L2d
            java.lang.Object r10 = Nj.S0.c(r8, r4, r0)     // Catch: Nj.Q0 -> L2d
            if (r10 != r1) goto L72
            return r1
        L72:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r10 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r10     // Catch: Nj.Q0 -> L2d
            return r10
        L75:
            java.lang.String r0 = r6.f75536b
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = r7.getType()
            Hj.a.u(r8)
            java.util.Objects.toString(r0)
            r7.toString()
            sa.f r6 = r6.f75541g
            if (r6 == 0) goto L8b
            r6.c()
        L8b:
            throw r10
    }
}
