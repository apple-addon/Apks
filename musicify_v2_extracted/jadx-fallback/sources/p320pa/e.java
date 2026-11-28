package p320pa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f68225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y9.f f68226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y9.e f68227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f68228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p381sa.f f68229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p320pa.d f68230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68233i;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p320pa.e f68234a;

        /* JADX INFO: renamed from: pa.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.remoteclient.RemoteClient$ProtoSessionListener$stateDidChange$1", f = "RemoteClient.kt", l = {367}, m = "invokeSuspend")
        public static final class C0802a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f68235a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p320pa.e f68236b;

            public C0802a(p320pa.e r1, kotlin.coroutines.Continuation<? super pa.e.a.C0802a> r2) {
                    r0 = this;
                    r0.f68236b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    pa.e$a$a r1 = new pa.e$a$a
                    pa.e r0 = r0.f68236b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    pa.e$a$a r0 = (pa.e.a.C0802a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f68235a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    r3.f68235a = r2
                    pa.e r4 = r3.f68236b
                    java.lang.Object r3 = p320pa.e.a(r4, r3)
                    if (r3 != r0) goto L23
                    return r0
                L23:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public a(p320pa.e r1) {
                r0 = this;
                r0.<init>()
                r0.f68234a = r1
                return
        }

        public final void a(sa.f.a r6, sa.f.a r7) {
                r5 = this;
                r0 = 3
                r1 = 0
                java.lang.String r2 = "oldState"
                kotlin.jvm.internal.l.g(r6, r2)
                java.lang.String r3 = "newState"
                kotlin.jvm.internal.l.g(r7, r3)
                pa.e r5 = r5.f68234a
                java.lang.String r3 = r5.f68228d
                r6.toString()
                r7.toString()
                sa.f$a r3 = sa.f.a.Negotiating
                if (r6 != r3) goto L2e
                sa.f$a r3 = sa.f.a.Connected
                if (r7 != r3) goto L2e
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Uj.d r3 = Nj.H.a(r3)
                pa.e$a$a r4 = new pa.e$a$a
                r4.<init>(r5, r1)
                Nj.C1699g.c(r3, r1, r1, r4, r0)
            L2e:
                Y9.f r5 = r5.f68226b
                r5.getClass()
                kotlin.jvm.internal.l.g(r6, r2)
                java.lang.String r6 = "state"
                kotlin.jvm.internal.l.g(r7, r6)
                sa.f$a r6 = sa.f.a.Connected
                if (r7 != r6) goto L58
                G7.f r6 = new G7.f
                r7 = 2
                r6.<init>(r5, r7)
                r5.a(r6)
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                Uj.d r6 = Nj.H.a(r6)
                Y9.k r7 = new Y9.k
                r7.<init>(r5, r1)
                Nj.C1699g.c(r6, r1, r1, r7, r0)
            L58:
                return
        }
    }

    public e(android.content.Context r2, Y9.f r3, Y9.e r4) {
            r1 = this;
            r1.<init>()
            r1.f68225a = r2
            r1.f68226b = r3
            r1.f68227c = r4
            java.lang.Class<pa.e> r3 = p320pa.e.class
            java.lang.String r3 = r3.getSimpleName()
            r1.f68228d = r3
            sa.l r3 = new sa.l
            r3.<init>(r2)
            sa.f r2 = new sa.f
            pa.e$a r0 = new pa.e$a
            r0.<init>(r1)
            r2.<init>(r3, r0)
            r1.f68229e = r2
            pa.d r3 = new pa.d
            r3.<init>(r2, r4)
            r1.f68230f = r3
            r2 = -1
            r1.f68231g = r2
            return
    }

    public static final java.lang.Object a(p320pa.e r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof p320pa.i
            if (r0 == 0) goto L16
            r0 = r5
            pa.i r0 = (p320pa.i) r0
            int r1 = r0.f68255d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f68255d = r1
            goto L1b
        L16:
            pa.i r0 = new pa.i
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f68253b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68255d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            pa.e r4 = r0.f68252a
            p020ai.r.b(r5)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r5)
            r0.f68252a = r4
            r0.f68255d = r3
            java.lang.Object r5 = r4.f(r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            java.lang.Float r5 = (java.lang.Float) r5
            if (r5 == 0) goto L6b
            float r5 = r5.floatValue()
            android.content.Context r0 = r4.f68225a
            java.lang.String r1 = "audio"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.media.AudioManager"
            kotlin.jvm.internal.l.e(r0, r1)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r1 = 3
            int r2 = r0.getStreamMaxVolume(r1)
            int r3 = r0.getStreamVolume(r1)
            r4.f68231g = r3
            float r4 = (float) r2
            float r5 = r5 * r4
            int r4 = (int) r5
            r5 = 0
            r0.setStreamVolume(r1, r4, r5)
        L6b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final java.lang.Object b(boolean r8, p150gi.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof p320pa.f
            if (r0 == 0) goto L13
            r0 = r9
            pa.f r0 = (p320pa.f) r0
            int r1 = r0.f68241e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68241e = r1
            goto L18
        L13:
            pa.f r0 = new pa.f
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f68239c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68241e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            pa.e r7 = r0.f68238b
            pa.e r8 = r0.f68237a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2f
            goto L97
        L2f:
            r7 = move-exception
            goto L9d
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            pa.e r7 = r0.f68238b
            pa.e r8 = r0.f68237a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2f
            r6 = r8
            r8 = r7
            r7 = r6
            goto L85
        L45:
            p020ai.r.b(r9)
            if (r8 == 0) goto L52
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r8 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.AutoPlay     // Catch: java.lang.Exception -> L4d
            goto L54
        L4d:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
            goto L9d
        L52:
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r8 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Reset     // Catch: java.lang.Exception -> L4d
        L54:
            java.lang.String r9 = "newEndAction"
            kotlin.jvm.internal.l.g(r8, r9)     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r9 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()     // Catch: java.lang.Exception -> L4d
            java.lang.String r5 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r9 = r9._create(r2)     // Catch: java.lang.Exception -> L4d
            r9.setQueueEndAction(r8)     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r8 = r9._build()     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.remoteclient.generated.CommandProtobuf r9 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeQueueEndAction     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = p381sa.e.m(r9, r8)     // Catch: java.lang.Exception -> L4d
            sa.f r9 = r7.f68229e     // Catch: java.lang.Exception -> L4d
            r0.f68237a = r7     // Catch: java.lang.Exception -> L4d
            r0.f68238b = r7     // Catch: java.lang.Exception -> L4d
            r0.f68241e = r4     // Catch: java.lang.Exception -> L4d
            java.lang.Object r9 = Gj.f.n(r8, r9, r0)     // Catch: java.lang.Exception -> L4d
            if (r9 != r1) goto L84
            goto L93
        L84:
            r8 = r7
        L85:
            Nj.N r9 = (Nj.N) r9     // Catch: java.lang.Exception -> L4d
            r0.f68237a = r7     // Catch: java.lang.Exception -> L4d
            r0.f68238b = r8     // Catch: java.lang.Exception -> L4d
            r0.f68241e = r3     // Catch: java.lang.Exception -> L4d
            java.lang.Object r9 = r9.l(r0)     // Catch: java.lang.Exception -> L4d
            if (r9 != r1) goto L94
        L93:
            return r1
        L94:
            r6 = r8
            r8 = r7
            r7 = r6
        L97:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r9 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r9     // Catch: java.lang.Exception -> L2f
            r7.k(r9)     // Catch: java.lang.Exception -> L2f
            goto La2
        L9d:
            Y9.f r8 = r8.f68226b
            r8.b(r7)
        La2:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public final java.lang.Object c(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p320pa.g
            if (r0 == 0) goto L13
            r0 = r8
            pa.g r0 = (p320pa.g) r0
            int r1 = r0.f68246e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68246e = r1
            goto L18
        L13:
            pa.g r0 = new pa.g
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f68244c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68246e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            pa.e r6 = r0.f68243b
            pa.e r7 = r0.f68242a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            goto L6f
        L2e:
            r6 = move-exception
            goto L79
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68243b
            pa.e r7 = r0.f68242a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            r5 = r7
            r7 = r6
            r6 = r5
            goto L5d
        L43:
            p020ai.r.b(r8)
            java.util.Objects.toString(r7)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.e(r7)     // Catch: java.lang.Exception -> L75
            sa.f r8 = r6.f68229e     // Catch: java.lang.Exception -> L75
            r0.f68242a = r6     // Catch: java.lang.Exception -> L75
            r0.f68243b = r6     // Catch: java.lang.Exception -> L75
            r0.f68246e = r4     // Catch: java.lang.Exception -> L75
            java.lang.Object r8 = Gj.f.n(r7, r8, r0)     // Catch: java.lang.Exception -> L75
            if (r8 != r1) goto L5c
            goto L6b
        L5c:
            r7 = r6
        L5d:
            Nj.N r8 = (Nj.N) r8     // Catch: java.lang.Exception -> L75
            r0.f68242a = r6     // Catch: java.lang.Exception -> L75
            r0.f68243b = r7     // Catch: java.lang.Exception -> L75
            r0.f68246e = r3     // Catch: java.lang.Exception -> L75
            java.lang.Object r8 = r8.l(r0)     // Catch: java.lang.Exception -> L75
            if (r8 != r1) goto L6c
        L6b:
            return r1
        L6c:
            r5 = r7
            r7 = r6
            r6 = r5
        L6f:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8     // Catch: java.lang.Exception -> L2e
            r6.k(r8)     // Catch: java.lang.Exception -> L2e
            goto L7e
        L75:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L79:
            Y9.f r7 = r7.f68226b
            r7.b(r6)
        L7e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object d(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p320pa.h
            if (r0 == 0) goto L13
            r0 = r8
            pa.h r0 = (p320pa.h) r0
            int r1 = r0.f68251e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68251e = r1
            goto L18
        L13:
            pa.h r0 = new pa.h
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f68249c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68251e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            pa.e r6 = r0.f68248b
            pa.e r7 = r0.f68247a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            goto L6f
        L2e:
            r6 = move-exception
            goto L79
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68248b
            pa.e r7 = r0.f68247a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            r5 = r7
            r7 = r6
            r6 = r5
            goto L5d
        L43:
            p020ai.r.b(r8)
            java.util.Objects.toString(r7)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.f(r7)     // Catch: java.lang.Exception -> L75
            sa.f r8 = r6.f68229e     // Catch: java.lang.Exception -> L75
            r0.f68247a = r6     // Catch: java.lang.Exception -> L75
            r0.f68248b = r6     // Catch: java.lang.Exception -> L75
            r0.f68251e = r4     // Catch: java.lang.Exception -> L75
            java.lang.Object r8 = Gj.f.n(r7, r8, r0)     // Catch: java.lang.Exception -> L75
            if (r8 != r1) goto L5c
            goto L6b
        L5c:
            r7 = r6
        L5d:
            Nj.N r8 = (Nj.N) r8     // Catch: java.lang.Exception -> L75
            r0.f68247a = r6     // Catch: java.lang.Exception -> L75
            r0.f68248b = r7     // Catch: java.lang.Exception -> L75
            r0.f68251e = r3     // Catch: java.lang.Exception -> L75
            java.lang.Object r8 = r8.l(r0)     // Catch: java.lang.Exception -> L75
            if (r8 != r1) goto L6c
        L6b:
            return r1
        L6c:
            r5 = r7
            r7 = r6
            r6 = r5
        L6f:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8     // Catch: java.lang.Exception -> L2e
            r6.k(r8)     // Catch: java.lang.Exception -> L2e
            goto L7e
        L75:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L79:
            Y9.f r7 = r7.f68226b
            r7.b(r6)
        L7e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.io.Serializable e(int r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p320pa.j
            if (r0 == 0) goto L13
            r0 = r6
            pa.j r0 = (p320pa.j) r0
            int r1 = r0.f68259d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68259d = r1
            goto L18
        L13:
            pa.j r0 = new pa.j
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f68257b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68259d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pa.e r4 = r0.f68256a
            p020ai.r.b(r6)
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            r0.f68256a = r4
            r0.f68259d = r3
            pa.d r6 = r4.f68230f
            java.lang.Object r6 = r6.d(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r6 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r6
            sa.f r4 = r4.f68229e
            r4.getClass()
            java.lang.String r5 = "queueProtobuf"
            kotlin.jvm.internal.l.g(r6, r5)
            ra.a r4 = r4.f75509e
            F2.a.k(r4, r6)
            r6.getContentItemCount()
            r6.getQueueIdentifier()
            java.util.List r4 = r6.getContentItemList()
            r4.size()
            return r6
    }

    public final java.lang.Object f(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof p320pa.k
            if (r0 == 0) goto L13
            r0 = r8
            pa.k r0 = (p320pa.k) r0
            int r1 = r0.f68263d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68263d = r1
            goto L18
        L13:
            pa.k r0 = new pa.k
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f68261b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68263d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            pa.e r7 = r0.f68260a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2c
            goto L86
        L2c:
            r8 = move-exception
            goto Lad
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            pa.e r7 = r0.f68260a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2c
            goto L79
        L3d:
            p020ai.r.b(r8)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r8 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()     // Catch: java.lang.Exception -> L2c
            java.lang.String r5 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r8 = r8._create(r2)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r2 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_GetVolume     // Catch: java.lang.Exception -> L2c
            r8.setType(r2)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt$Dsl$Companion r2 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt.Dsl.Companion     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder r6 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.newBuilder()     // Catch: java.lang.Exception -> L2c
            kotlin.jvm.internal.l.f(r6, r5)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt$Dsl r2 = r2._create(r6)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = r2._build()     // Catch: java.lang.Exception -> L2c
            r8.setGetVolumeMessage(r2)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = r8._build()     // Catch: java.lang.Exception -> L2c
            sa.f r2 = r7.f68229e     // Catch: java.lang.Exception -> L2c
            r0.f68260a = r7     // Catch: java.lang.Exception -> L2c
            r0.f68263d = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = Gj.f.n(r8, r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L79
            goto L85
        L79:
            Nj.N r8 = (Nj.N) r8     // Catch: java.lang.Exception -> L2c
            r0.f68260a = r7     // Catch: java.lang.Exception -> L2c
            r0.f68263d = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = r8.l(r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L86
        L85:
            return r1
        L86:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8     // Catch: java.lang.Exception -> L2c
            boolean r0 = r8.hasError()     // Catch: java.lang.Exception -> L2c
            if (r0 != 0) goto Lb2
            boolean r0 = r8.hasGetVolumeResultMessage()     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto Lb2
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = r8.getGetVolumeResultMessage()     // Catch: java.lang.Exception -> L2c
            boolean r0 = r0.hasVolume()     // Catch: java.lang.Exception -> L2c
            if (r0 != 0) goto L9f
            goto Lb2
        L9f:
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r8 = r8.getGetVolumeResultMessage()     // Catch: java.lang.Exception -> L2c
            float r8 = r8.getVolume()     // Catch: java.lang.Exception -> L2c
            java.lang.Float r0 = new java.lang.Float     // Catch: java.lang.Exception -> L2c
            r0.<init>(r8)     // Catch: java.lang.Exception -> L2c
            return r0
        Lad:
            Y9.f r7 = r7.f68226b
            r7.b(r8)
        Lb2:
            r7 = 0
            return r7
    }

    public final java.lang.Object g(com.apple.android.music.remoteclient.generated.Container.ContainerType r15, java.util.ArrayList r16, p381sa.b r17, java.lang.String r18, p150gi.c r19) {
            r14 = this;
            r0 = r19
            sa.f r1 = r14.f68229e
            boolean r2 = r0 instanceof p320pa.l
            if (r2 == 0) goto L17
            r2 = r0
            pa.l r2 = (p320pa.l) r2
            int r3 = r2.f68269f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f68269f = r3
            goto L1c
        L17:
            pa.l r2 = new pa.l
            r2.<init>(r14, r0)
        L1c:
            java.lang.Object r0 = r2.f68267d
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f68269f
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L4f
            if (r4 == r6) goto L41
            if (r4 != r5) goto L39
            pa.e r14 = r2.f68266c
            pa.e r1 = r2.f68265b
            pa.e r2 = r2.f68264a
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L35
            goto La0
        L35:
            r0 = move-exception
        L36:
            r14 = r0
            goto Lad
        L39:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L41:
            pa.e r14 = r2.f68266c
            pa.e r1 = r2.f68265b
            pa.e r4 = r2.f68264a
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L35
            r13 = r0
            r0 = r14
            r14 = r4
            r4 = r13
            goto L8b
        L4f:
            p020ai.r.b(r0)
            java.util.Objects.toString(r15)
            java.util.Objects.toString(r16)
            pa.a r0 = r1.f75514j     // Catch: java.lang.Exception -> Lab
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.f68198d     // Catch: java.lang.Exception -> Lab
        L5e:
            r11 = r0
            goto L62
        L60:
            r0 = 0
            goto L5e
        L62:
            Y9.e r0 = r14.f68227c     // Catch: java.lang.Exception -> Lab
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Exception -> Lab
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> Lab
            boolean r12 = r0.booleanValue()     // Catch: java.lang.Exception -> Lab
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = p381sa.e.i(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> Lab
            r2.f68264a = r14     // Catch: java.lang.Exception -> Lab
            r2.f68265b = r14     // Catch: java.lang.Exception -> Lab
            r2.f68266c = r14     // Catch: java.lang.Exception -> Lab
            r2.f68269f = r6     // Catch: java.lang.Exception -> Lab
            java.lang.Object r0 = Gj.f.n(r0, r1, r2)     // Catch: java.lang.Exception -> Lab
            if (r0 != r3) goto L88
            goto L9b
        L88:
            r1 = r14
            r4 = r0
            r0 = r1
        L8b:
            Nj.N r4 = (Nj.N) r4     // Catch: java.lang.Exception -> L35
            r2.f68264a = r14     // Catch: java.lang.Exception -> L35
            r2.f68265b = r1     // Catch: java.lang.Exception -> L35
            r2.f68266c = r0     // Catch: java.lang.Exception -> L35
            r2.f68269f = r5     // Catch: java.lang.Exception -> L35
            java.lang.Object r2 = r4.l(r2)     // Catch: java.lang.Exception -> L35
            if (r2 != r3) goto L9c
        L9b:
            return r3
        L9c:
            r13 = r2
            r2 = r14
            r14 = r0
            r0 = r13
        La0:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r0     // Catch: java.lang.Exception -> L35
            r14.k(r0)     // Catch: java.lang.Exception -> L35
            r14 = 0
            r2.f68233i = r14     // Catch: java.lang.Exception -> L35
            goto Lb2
        La9:
            r1 = r14
            goto L36
        Lab:
            r0 = move-exception
            goto La9
        Lad:
            Y9.f r0 = r1.f68226b
            r0.b(r14)
        Lb2:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }

    public final com.apple.android.music.remoteclient.generated.ContentItemProtobuf h(int r2) {
            r1 = this;
            pa.d r1 = r1.f68230f
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.f68223c
            java.util.List r1 = r1.getContentItemList()
            java.lang.String r0 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.Object r1 = p042bi.v.e0(r2, r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public final java.lang.Object i(java.lang.String r8, java.lang.String r9, p150gi.c r10) {
            r7 = this;
            boolean r0 = r10 instanceof p320pa.m
            if (r0 == 0) goto L13
            r0 = r10
            pa.m r0 = (p320pa.m) r0
            int r1 = r0.f68274e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68274e = r1
            goto L18
        L13:
            pa.m r0 = new pa.m
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f68272c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68274e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            pa.e r7 = r0.f68271b
            pa.e r8 = r0.f68270a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L2e
            goto L8f
        L2e:
            r7 = move-exception
            goto L99
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            pa.e r7 = r0.f68271b
            pa.e r8 = r0.f68270a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L2e
            r6 = r8
            r8 = r7
            r7 = r6
            goto L7d
        L44:
            p020ai.r.b(r10)
            java.lang.String r10 = "contentItemIdToOperateOn"
            kotlin.jvm.internal.l.g(r8, r10)     // Catch: java.lang.Exception -> L95
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r10 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion     // Catch: java.lang.Exception -> L95
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()     // Catch: java.lang.Exception -> L95
            java.lang.String r5 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L95
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r10 = r10._create(r2)     // Catch: java.lang.Exception -> L95
            r10.setContentItemID(r8)     // Catch: java.lang.Exception -> L95
            if (r9 == 0) goto L63
            r10.setInsertAfterContentItemID(r9)     // Catch: java.lang.Exception -> L95
        L63:
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r8 = r10._build()     // Catch: java.lang.Exception -> L95
            com.apple.android.music.remoteclient.generated.CommandProtobuf r9 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ReorderPlaybackQueue     // Catch: java.lang.Exception -> L95
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = p381sa.e.m(r9, r8)     // Catch: java.lang.Exception -> L95
            sa.f r9 = r7.f68229e     // Catch: java.lang.Exception -> L95
            r0.f68270a = r7     // Catch: java.lang.Exception -> L95
            r0.f68271b = r7     // Catch: java.lang.Exception -> L95
            r0.f68274e = r4     // Catch: java.lang.Exception -> L95
            java.lang.Object r10 = Gj.f.n(r8, r9, r0)     // Catch: java.lang.Exception -> L95
            if (r10 != r1) goto L7c
            goto L8b
        L7c:
            r8 = r7
        L7d:
            Nj.N r10 = (Nj.N) r10     // Catch: java.lang.Exception -> L95
            r0.f68270a = r7     // Catch: java.lang.Exception -> L95
            r0.f68271b = r8     // Catch: java.lang.Exception -> L95
            r0.f68274e = r3     // Catch: java.lang.Exception -> L95
            java.lang.Object r10 = r10.l(r0)     // Catch: java.lang.Exception -> L95
            if (r10 != r1) goto L8c
        L8b:
            return r1
        L8c:
            r6 = r8
            r8 = r7
            r7 = r6
        L8f:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r10 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r10     // Catch: java.lang.Exception -> L2e
            r7.k(r10)     // Catch: java.lang.Exception -> L2e
            goto L9e
        L95:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L99:
            Y9.f r8 = r8.f68226b
            r8.b(r7)
        L9e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public final java.lang.Object j(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p320pa.n
            if (r0 == 0) goto L13
            r0 = r7
            pa.n r0 = (p320pa.n) r0
            int r1 = r0.f68279e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68279e = r1
            goto L18
        L13:
            pa.n r0 = new pa.n
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f68277c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68279e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            pa.e r6 = r0.f68276b
            pa.e r0 = r0.f68275a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L2e
            goto L74
        L2e:
            r6 = move-exception
            goto L7d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68276b
            pa.e r2 = r0.f68275a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L44
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L61
        L44:
            r6 = move-exception
            r0 = r2
            goto L7d
        L47:
            p020ai.r.b(r7)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r7 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_NextTrack     // Catch: java.lang.Exception -> L7a
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.n(r7)     // Catch: java.lang.Exception -> L7a
            sa.f r2 = r6.f68229e     // Catch: java.lang.Exception -> L7a
            r0.f68275a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68276b = r6     // Catch: java.lang.Exception -> L7a
            r0.f68279e = r3     // Catch: java.lang.Exception -> L7a
            java.lang.Object r7 = Gj.f.n(r7, r2, r0)     // Catch: java.lang.Exception -> L7a
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            r2 = r7
            r7 = r6
        L61:
            Nj.N r2 = (Nj.N) r2     // Catch: java.lang.Exception -> L7a
            r0.f68275a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68276b = r7     // Catch: java.lang.Exception -> L7a
            r0.f68279e = r4     // Catch: java.lang.Exception -> L7a
            java.lang.Object r0 = r2.l(r0)     // Catch: java.lang.Exception -> L7a
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L74:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r7     // Catch: java.lang.Exception -> L2e
            r6.k(r7)     // Catch: java.lang.Exception -> L2e
            goto L82
        L7a:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L7d:
            Y9.f r7 = r0.f68226b
            r7.b(r6)
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final void k(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r3) {
            r2 = this;
            boolean r0 = r3.hasError()
            if (r0 == 0) goto L23
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r3.getError()
            java.lang.String r1 = "getError(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = r3.getError()
            java.lang.String r3 = r3.getLocalizedDescription()
            r0.<init>(r3)
            Y9.f r2 = r2.f68226b
            r2.b(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L23:
            return
    }

    public final java.lang.Object l(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p320pa.o
            if (r0 == 0) goto L13
            r0 = r7
            pa.o r0 = (p320pa.o) r0
            int r1 = r0.f68284e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68284e = r1
            goto L18
        L13:
            pa.o r0 = new pa.o
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f68282c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68284e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            pa.e r6 = r0.f68281b
            pa.e r0 = r0.f68280a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L2e
            goto L74
        L2e:
            r6 = move-exception
            goto L7d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68281b
            pa.e r2 = r0.f68280a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L44
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L61
        L44:
            r6 = move-exception
            r0 = r2
            goto L7d
        L47:
            p020ai.r.b(r7)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r7 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_Pause     // Catch: java.lang.Exception -> L7a
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.n(r7)     // Catch: java.lang.Exception -> L7a
            sa.f r2 = r6.f68229e     // Catch: java.lang.Exception -> L7a
            r0.f68280a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68281b = r6     // Catch: java.lang.Exception -> L7a
            r0.f68284e = r3     // Catch: java.lang.Exception -> L7a
            java.lang.Object r7 = Gj.f.n(r7, r2, r0)     // Catch: java.lang.Exception -> L7a
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            r2 = r7
            r7 = r6
        L61:
            Nj.N r2 = (Nj.N) r2     // Catch: java.lang.Exception -> L7a
            r0.f68280a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68281b = r7     // Catch: java.lang.Exception -> L7a
            r0.f68284e = r4     // Catch: java.lang.Exception -> L7a
            java.lang.Object r0 = r2.l(r0)     // Catch: java.lang.Exception -> L7a
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L74:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r7     // Catch: java.lang.Exception -> L2e
            r6.k(r7)     // Catch: java.lang.Exception -> L2e
            goto L82
        L7a:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L7d:
            Y9.f r7 = r0.f68226b
            r7.b(r6)
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object m(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p320pa.p
            if (r0 == 0) goto L13
            r0 = r7
            pa.p r0 = (p320pa.p) r0
            int r1 = r0.f68289e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68289e = r1
            goto L18
        L13:
            pa.p r0 = new pa.p
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f68287c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68289e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            pa.e r6 = r0.f68286b
            pa.e r0 = r0.f68285a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L2e
            goto L74
        L2e:
            r6 = move-exception
            goto L7d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68286b
            pa.e r2 = r0.f68285a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L44
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L61
        L44:
            r6 = move-exception
            r0 = r2
            goto L7d
        L47:
            p020ai.r.b(r7)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r7 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_Play     // Catch: java.lang.Exception -> L7a
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.n(r7)     // Catch: java.lang.Exception -> L7a
            sa.f r2 = r6.f68229e     // Catch: java.lang.Exception -> L7a
            r0.f68285a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68286b = r6     // Catch: java.lang.Exception -> L7a
            r0.f68289e = r3     // Catch: java.lang.Exception -> L7a
            java.lang.Object r7 = r2.e(r7, r0)     // Catch: java.lang.Exception -> L7a
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            r2 = r7
            r7 = r6
        L61:
            Nj.N r2 = (Nj.N) r2     // Catch: java.lang.Exception -> L7a
            r0.f68285a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68286b = r7     // Catch: java.lang.Exception -> L7a
            r0.f68289e = r4     // Catch: java.lang.Exception -> L7a
            java.lang.Object r0 = r2.l(r0)     // Catch: java.lang.Exception -> L7a
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L74:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r7     // Catch: java.lang.Exception -> L2e
            r6.k(r7)     // Catch: java.lang.Exception -> L2e
            goto L82
        L7a:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L7d:
            Y9.f r7 = r0.f68226b
            r7.b(r6)
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object n(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p320pa.q
            if (r0 == 0) goto L13
            r0 = r7
            pa.q r0 = (p320pa.q) r0
            int r1 = r0.f68294e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68294e = r1
            goto L18
        L13:
            pa.q r0 = new pa.q
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f68292c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68294e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            pa.e r6 = r0.f68291b
            pa.e r0 = r0.f68290a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L2e
            goto L74
        L2e:
            r6 = move-exception
            goto L7d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68291b
            pa.e r2 = r0.f68290a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L44
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L61
        L44:
            r6 = move-exception
            r0 = r2
            goto L7d
        L47:
            p020ai.r.b(r7)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r7 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_PreviousTrack     // Catch: java.lang.Exception -> L7a
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.n(r7)     // Catch: java.lang.Exception -> L7a
            sa.f r2 = r6.f68229e     // Catch: java.lang.Exception -> L7a
            r0.f68290a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68291b = r6     // Catch: java.lang.Exception -> L7a
            r0.f68294e = r3     // Catch: java.lang.Exception -> L7a
            java.lang.Object r7 = Gj.f.n(r7, r2, r0)     // Catch: java.lang.Exception -> L7a
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            r2 = r7
            r7 = r6
        L61:
            Nj.N r2 = (Nj.N) r2     // Catch: java.lang.Exception -> L7a
            r0.f68290a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68291b = r7     // Catch: java.lang.Exception -> L7a
            r0.f68294e = r4     // Catch: java.lang.Exception -> L7a
            java.lang.Object r0 = r2.l(r0)     // Catch: java.lang.Exception -> L7a
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L74:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r7     // Catch: java.lang.Exception -> L2e
            r6.k(r7)     // Catch: java.lang.Exception -> L2e
            goto L82
        L7a:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L7d:
            Y9.f r7 = r0.f68226b
            r7.b(r6)
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object o(java.lang.String r8, p150gi.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof p320pa.r
            if (r0 == 0) goto L13
            r0 = r9
            pa.r r0 = (p320pa.r) r0
            int r1 = r0.f68299e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68299e = r1
            goto L18
        L13:
            pa.r r0 = new pa.r
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f68297c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68299e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            pa.e r7 = r0.f68296b
            pa.e r8 = r0.f68295a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2e
            goto L8a
        L2e:
            r7 = move-exception
            goto L94
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            pa.e r7 = r0.f68296b
            pa.e r8 = r0.f68295a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2e
            r6 = r8
            r8 = r7
            r7 = r6
            goto L78
        L44:
            p020ai.r.b(r9)
            java.lang.String r9 = "contentItemId"
            kotlin.jvm.internal.l.g(r8, r9)     // Catch: java.lang.Exception -> L90
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r9 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion     // Catch: java.lang.Exception -> L90
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()     // Catch: java.lang.Exception -> L90
            java.lang.String r5 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L90
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r9 = r9._create(r2)     // Catch: java.lang.Exception -> L90
            r9.setContentItemID(r8)     // Catch: java.lang.Exception -> L90
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r8 = r9._build()     // Catch: java.lang.Exception -> L90
            com.apple.android.music.remoteclient.generated.CommandProtobuf r9 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_RemoveFromPlaybackQueue     // Catch: java.lang.Exception -> L90
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = p381sa.e.m(r9, r8)     // Catch: java.lang.Exception -> L90
            sa.f r9 = r7.f68229e     // Catch: java.lang.Exception -> L90
            r0.f68295a = r7     // Catch: java.lang.Exception -> L90
            r0.f68296b = r7     // Catch: java.lang.Exception -> L90
            r0.f68299e = r4     // Catch: java.lang.Exception -> L90
            java.lang.Object r9 = Gj.f.n(r8, r9, r0)     // Catch: java.lang.Exception -> L90
            if (r9 != r1) goto L77
            goto L86
        L77:
            r8 = r7
        L78:
            Nj.N r9 = (Nj.N) r9     // Catch: java.lang.Exception -> L90
            r0.f68295a = r7     // Catch: java.lang.Exception -> L90
            r0.f68296b = r8     // Catch: java.lang.Exception -> L90
            r0.f68299e = r3     // Catch: java.lang.Exception -> L90
            java.lang.Object r9 = r9.l(r0)     // Catch: java.lang.Exception -> L90
            if (r9 != r1) goto L87
        L86:
            return r1
        L87:
            r6 = r8
            r8 = r7
            r7 = r6
        L8a:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r9 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r9     // Catch: java.lang.Exception -> L2e
            r7.k(r9)     // Catch: java.lang.Exception -> L2e
            goto L99
        L90:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L94:
            Y9.f r8 = r8.f68226b
            r8.b(r7)
        L99:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public final java.lang.Object p(java.lang.String r21, com.apple.android.music.remoteclient.generated.Container.ContainerType r22, java.util.ArrayList r23, java.lang.String r24, p150gi.c r25) {
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r25
            boolean r3 = r2 instanceof p320pa.s
            if (r3 == 0) goto L19
            r3 = r2
            pa.s r3 = (p320pa.s) r3
            int r4 = r3.f68305f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f68305f = r4
            goto L1e
        L19:
            pa.s r3 = new pa.s
            r3.<init>(r1, r2)
        L1e:
            java.lang.Object r2 = r3.f68303d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f68305f
            r6 = 0
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            if (r5 == 0) goto L75
            if (r5 == r10) goto L65
            if (r5 == r9) goto L5a
            if (r5 == r8) goto L49
            if (r5 != r7) goto L41
            pa.e r0 = r3.f68302c
            pa.e r1 = r3.f68301b
            pa.e r3 = r3.f68300a
            p020ai.r.b(r2)     // Catch: java.lang.Exception -> L3e
            goto L123
        L3e:
            r0 = move-exception
            goto L12b
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            pa.e r0 = r3.f68302c
            pa.e r1 = r3.f68301b
            pa.e r5 = r3.f68300a
            p020ai.r.b(r2)     // Catch: java.lang.Exception -> L3e
            r19 = r2
            r2 = r1
            r1 = r5
            r5 = r19
            goto L10c
        L5a:
            pa.e r0 = r3.f68302c
            pa.e r1 = r3.f68301b
            pa.e r3 = r3.f68300a
            p020ai.r.b(r2)     // Catch: java.lang.Exception -> L3e
            goto Lcd
        L65:
            pa.e r0 = r3.f68302c
            pa.e r1 = r3.f68301b
            pa.e r5 = r3.f68300a
            p020ai.r.b(r2)     // Catch: java.lang.Exception -> L3e
            r19 = r2
            r2 = r1
            r1 = r5
            r5 = r19
            goto Lb6
        L75:
            p020ai.r.b(r2)
            java.util.Objects.toString(r22)
            java.util.Objects.toString(r23)
            Y9.e r2 = r1.f68227c
            r5 = 0
            sa.f r11 = r1.f68229e
            if (r0 == 0) goto Ld6
            java.lang.String r12 = "ra."
            boolean r12 = Gj.w.E(r0, r12, r6)     // Catch: java.lang.Exception -> L3e
            if (r12 != r10) goto Ld6
            boolean r7 = r1.f68232h     // Catch: java.lang.Exception -> L3e
            pa.a r8 = r11.f75514j     // Catch: java.lang.Exception -> L3e
            if (r8 == 0) goto L95
            java.lang.String r5 = r8.f68198d     // Catch: java.lang.Exception -> L3e
        L95:
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Exception -> L3e
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L3e
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L3e
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = p381sa.e.k(r0, r7, r5, r2)     // Catch: java.lang.Exception -> L3e
            r3.f68300a = r1     // Catch: java.lang.Exception -> L3e
            r3.f68301b = r1     // Catch: java.lang.Exception -> L3e
            r3.f68302c = r1     // Catch: java.lang.Exception -> L3e
            r3.f68305f = r10     // Catch: java.lang.Exception -> L3e
            java.lang.Object r2 = Gj.f.n(r0, r11, r3)     // Catch: java.lang.Exception -> L3e
            if (r2 != r4) goto Lb3
            goto L11c
        Lb3:
            r0 = r1
            r5 = r2
            r2 = r0
        Lb6:
            Nj.N r5 = (Nj.N) r5     // Catch: java.lang.Exception -> Ld3
            r3.f68300a = r1     // Catch: java.lang.Exception -> Ld3
            r3.f68301b = r2     // Catch: java.lang.Exception -> Ld3
            r3.f68302c = r0     // Catch: java.lang.Exception -> Ld3
            r3.f68305f = r9     // Catch: java.lang.Exception -> Ld3
            java.lang.Object r3 = r5.l(r3)     // Catch: java.lang.Exception -> Ld3
            if (r3 != r4) goto Lc7
            goto L11c
        Lc7:
            r19 = r3
            r3 = r1
            r1 = r2
            r2 = r19
        Lcd:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r2     // Catch: java.lang.Exception -> L3e
            r0.k(r2)     // Catch: java.lang.Exception -> L3e
            goto L128
        Ld3:
            r0 = move-exception
            r1 = r2
            goto L12b
        Ld6:
            boolean r14 = r1.f68232h     // Catch: java.lang.Exception -> L3e
            pa.a r0 = r11.f75514j     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto Lde
            java.lang.String r5 = r0.f68198d     // Catch: java.lang.Exception -> L3e
        Lde:
            r16 = r5
            java.lang.Object r0 = r2.invoke()     // Catch: java.lang.Exception -> L3e
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L3e
            boolean r17 = r0.booleanValue()     // Catch: java.lang.Exception -> L3e
            boolean r0 = r1.f68233i     // Catch: java.lang.Exception -> L3e
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L3e
            r12 = r22
            r13 = r23
            r15 = r24
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = p381sa.e.j(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Exception -> L3e
            r3.f68300a = r1     // Catch: java.lang.Exception -> L3e
            r3.f68301b = r1     // Catch: java.lang.Exception -> L3e
            r3.f68302c = r1     // Catch: java.lang.Exception -> L3e
            r3.f68305f = r8     // Catch: java.lang.Exception -> L3e
            java.lang.Object r2 = Gj.f.n(r0, r11, r3)     // Catch: java.lang.Exception -> L3e
            if (r2 != r4) goto L109
            goto L11c
        L109:
            r0 = r1
            r5 = r2
            r2 = r0
        L10c:
            Nj.N r5 = (Nj.N) r5     // Catch: java.lang.Exception -> Ld3
            r3.f68300a = r1     // Catch: java.lang.Exception -> Ld3
            r3.f68301b = r2     // Catch: java.lang.Exception -> Ld3
            r3.f68302c = r0     // Catch: java.lang.Exception -> Ld3
            r3.f68305f = r7     // Catch: java.lang.Exception -> Ld3
            java.lang.Object r3 = r5.l(r3)     // Catch: java.lang.Exception -> Ld3
            if (r3 != r4) goto L11d
        L11c:
            return r4
        L11d:
            r19 = r3
            r3 = r1
            r1 = r2
            r2 = r19
        L123:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r2     // Catch: java.lang.Exception -> L3e
            r0.k(r2)     // Catch: java.lang.Exception -> L3e
        L128:
            r3.f68233i = r6     // Catch: java.lang.Exception -> L3e
            goto L130
        L12b:
            Y9.f r1 = r1.f68226b
            r1.b(r0)
        L130:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final java.lang.Object q(double r7, p150gi.c r9) {
            r6 = this;
            boolean r0 = r9 instanceof p320pa.t
            if (r0 == 0) goto L13
            r0 = r9
            pa.t r0 = (p320pa.t) r0
            int r1 = r0.f68310e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68310e = r1
            goto L18
        L13:
            pa.t r0 = new pa.t
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f68308c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68310e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            pa.e r6 = r0.f68307b
            pa.e r7 = r0.f68306a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2e
            goto L6c
        L2e:
            r6 = move-exception
            goto L76
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68307b
            pa.e r7 = r0.f68306a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2e
            r5 = r7
            r7 = r6
            r6 = r5
            goto L5a
        L43:
            p020ai.r.b(r9)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.h(r7)     // Catch: java.lang.Exception -> L72
            sa.f r8 = r6.f68229e     // Catch: java.lang.Exception -> L72
            r0.f68306a = r6     // Catch: java.lang.Exception -> L72
            r0.f68307b = r6     // Catch: java.lang.Exception -> L72
            r0.f68310e = r4     // Catch: java.lang.Exception -> L72
            java.lang.Object r9 = Gj.f.n(r7, r8, r0)     // Catch: java.lang.Exception -> L72
            if (r9 != r1) goto L59
            goto L68
        L59:
            r7 = r6
        L5a:
            Nj.N r9 = (Nj.N) r9     // Catch: java.lang.Exception -> L72
            r0.f68306a = r6     // Catch: java.lang.Exception -> L72
            r0.f68307b = r7     // Catch: java.lang.Exception -> L72
            r0.f68310e = r3     // Catch: java.lang.Exception -> L72
            java.lang.Object r9 = r9.l(r0)     // Catch: java.lang.Exception -> L72
            if (r9 != r1) goto L69
        L68:
            return r1
        L69:
            r5 = r7
            r7 = r6
            r6 = r5
        L6c:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r9 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r9     // Catch: java.lang.Exception -> L2e
            r6.k(r9)     // Catch: java.lang.Exception -> L2e
            goto L7b
        L72:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L76:
            Y9.f r7 = r7.f68226b
            r7.b(r6)
        L7b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object r(float r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p320pa.u
            if (r0 == 0) goto L13
            r0 = r8
            pa.u r0 = (p320pa.u) r0
            int r1 = r0.f68315e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68315e = r1
            goto L18
        L13:
            pa.u r0 = new pa.u
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f68313c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68315e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            pa.e r6 = r0.f68312b
            pa.e r7 = r0.f68311a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            goto L6c
        L2e:
            r6 = move-exception
            goto L76
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68312b
            pa.e r7 = r0.f68311a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            r5 = r7
            r7 = r6
            r6 = r5
            goto L5a
        L43:
            p020ai.r.b(r8)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.l(r7)     // Catch: java.lang.Exception -> L72
            sa.f r8 = r6.f68229e     // Catch: java.lang.Exception -> L72
            r0.f68311a = r6     // Catch: java.lang.Exception -> L72
            r0.f68312b = r6     // Catch: java.lang.Exception -> L72
            r0.f68315e = r4     // Catch: java.lang.Exception -> L72
            java.lang.Object r8 = Gj.f.n(r7, r8, r0)     // Catch: java.lang.Exception -> L72
            if (r8 != r1) goto L59
            goto L68
        L59:
            r7 = r6
        L5a:
            Nj.N r8 = (Nj.N) r8     // Catch: java.lang.Exception -> L72
            r0.f68311a = r6     // Catch: java.lang.Exception -> L72
            r0.f68312b = r7     // Catch: java.lang.Exception -> L72
            r0.f68315e = r3     // Catch: java.lang.Exception -> L72
            java.lang.Object r8 = r8.l(r0)     // Catch: java.lang.Exception -> L72
            if (r8 != r1) goto L69
        L68:
            return r1
        L69:
            r5 = r7
            r7 = r6
            r6 = r5
        L6c:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8     // Catch: java.lang.Exception -> L2e
            r6.k(r8)     // Catch: java.lang.Exception -> L2e
            goto L7b
        L72:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L76:
            Y9.f r7 = r7.f68226b
            r7.b(r6)
        L7b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object s(java.lang.String r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p320pa.v
            if (r0 == 0) goto L13
            r0 = r8
            pa.v r0 = (p320pa.v) r0
            int r1 = r0.f68320e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68320e = r1
            goto L18
        L13:
            pa.v r0 = new pa.v
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f68318c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68320e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            pa.e r6 = r0.f68317b
            pa.e r7 = r0.f68316a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            goto L6c
        L2e:
            r6 = move-exception
            goto L76
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68317b
            pa.e r7 = r0.f68316a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2e
            r5 = r7
            r7 = r6
            r6 = r5
            goto L5a
        L43:
            p020ai.r.b(r8)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.g(r7)     // Catch: java.lang.Exception -> L72
            sa.f r8 = r6.f68229e     // Catch: java.lang.Exception -> L72
            r0.f68316a = r6     // Catch: java.lang.Exception -> L72
            r0.f68317b = r6     // Catch: java.lang.Exception -> L72
            r0.f68320e = r4     // Catch: java.lang.Exception -> L72
            java.lang.Object r8 = Gj.f.n(r7, r8, r0)     // Catch: java.lang.Exception -> L72
            if (r8 != r1) goto L59
            goto L68
        L59:
            r7 = r6
        L5a:
            Nj.N r8 = (Nj.N) r8     // Catch: java.lang.Exception -> L72
            r0.f68316a = r6     // Catch: java.lang.Exception -> L72
            r0.f68317b = r7     // Catch: java.lang.Exception -> L72
            r0.f68320e = r3     // Catch: java.lang.Exception -> L72
            java.lang.Object r8 = r8.l(r0)     // Catch: java.lang.Exception -> L72
            if (r8 != r1) goto L69
        L68:
            return r1
        L69:
            r5 = r7
            r7 = r6
            r6 = r5
        L6c:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8     // Catch: java.lang.Exception -> L2e
            r6.k(r8)     // Catch: java.lang.Exception -> L2e
            goto L7b
        L72:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L76:
            Y9.f r7 = r7.f68226b
            r7.b(r6)
        L7b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object t(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p320pa.w
            if (r0 == 0) goto L13
            r0 = r7
            pa.w r0 = (p320pa.w) r0
            int r1 = r0.f68325e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68325e = r1
            goto L18
        L13:
            pa.w r0 = new pa.w
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f68323c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68325e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            pa.e r6 = r0.f68322b
            pa.e r0 = r0.f68321a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L2e
            goto L74
        L2e:
            r6 = move-exception
            goto L7d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            pa.e r6 = r0.f68322b
            pa.e r2 = r0.f68321a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L44
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L61
        L44:
            r6 = move-exception
            r0 = r2
            goto L7d
        L47:
            p020ai.r.b(r7)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r7 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_Stop     // Catch: java.lang.Exception -> L7a
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = p381sa.e.n(r7)     // Catch: java.lang.Exception -> L7a
            sa.f r2 = r6.f68229e     // Catch: java.lang.Exception -> L7a
            r0.f68321a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68322b = r6     // Catch: java.lang.Exception -> L7a
            r0.f68325e = r3     // Catch: java.lang.Exception -> L7a
            java.lang.Object r7 = Gj.f.n(r7, r2, r0)     // Catch: java.lang.Exception -> L7a
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            r2 = r7
            r7 = r6
        L61:
            Nj.N r2 = (Nj.N) r2     // Catch: java.lang.Exception -> L7a
            r0.f68321a = r6     // Catch: java.lang.Exception -> L7a
            r0.f68322b = r7     // Catch: java.lang.Exception -> L7a
            r0.f68325e = r4     // Catch: java.lang.Exception -> L7a
            java.lang.Object r0 = r2.l(r0)     // Catch: java.lang.Exception -> L7a
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L74:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r7     // Catch: java.lang.Exception -> L2e
            r6.k(r7)     // Catch: java.lang.Exception -> L2e
            goto L82
        L7a:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L7d:
            Y9.f r7 = r0.f68226b
            r7.b(r6)
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
