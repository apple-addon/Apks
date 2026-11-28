package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p381sa.l f75505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pa.e.a f75506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f75507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public sa.f.a f75508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p360ra.a f75509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf f75510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p458wc.a[] f75511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f75512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList f75513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p320pa.a f75514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Nj.J0 f75515k;
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf l;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<sa.f.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ sa.f.a[] $VALUES = null;
        public static final sa.f.a Connected = null;
        public static final sa.f.a Disconnected = null;
        public static final sa.f.a Negotiating = null;
        public static final sa.f.a ReConnecting = null;

        static {
                sa.f$a r0 = new sa.f$a
                java.lang.String r1 = "Disconnected"
                r2 = 0
                r0.<init>(r1, r2)
                sa.f.a.Disconnected = r0
                sa.f$a r1 = new sa.f$a
                java.lang.String r2 = "Negotiating"
                r3 = 1
                r1.<init>(r2, r3)
                sa.f.a.Negotiating = r1
                sa.f$a r2 = new sa.f$a
                java.lang.String r3 = "Connected"
                r4 = 2
                r2.<init>(r3, r4)
                sa.f.a.Connected = r2
                sa.f$a r3 = new sa.f$a
                java.lang.String r4 = "ReConnecting"
                r5 = 3
                r3.<init>(r4, r5)
                sa.f.a.ReConnecting = r3
                sa.f$a[] r0 = new sa.f.a[]{r0, r1, r2, r3}
                sa.f.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                sa.f.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static sa.f.a valueOf(java.lang.String r1) {
                java.lang.Class<sa.f$a> r0 = sa.f.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                sa.f$a r1 = (sa.f.a) r1
                return r1
        }

        public static sa.f.a[] values() {
                sa.f$a[] r0 = sa.f.a.$VALUES
                java.lang.Object r0 = r0.clone()
                sa.f$a[] r0 = (sa.f.a[]) r0
                return r0
        }
    }

    public f(p381sa.l r3, pa.e.a r4) {
            r2 = this;
            r2.<init>()
            r2.f75505a = r3
            r2.f75506b = r4
            java.lang.Class<sa.f> r4 = p381sa.f.class
            java.lang.String r4 = r4.getSimpleName()
            r2.f75507c = r4
            sa.f$a r4 = sa.f.a.Disconnected
            r2.f75508d = r4
            ra.a r4 = new ra.a
            r0 = 0
            r4.<init>(r0)
            r2.f75509e = r4
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.newBuilder()
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r1.build()
            r2.f75510f = r1
            wc.a[] r0 = new p458wc.a[r0]
            r2.f75511g = r0
            r0 = 3
            r2.f75512h = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f75513i = r0
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.newBuilder()
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.build()
            r2.l = r0
            r3.f75541g = r2
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r2 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown
            java.lang.String r3 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r3)
            r4.f74894a = r2
            return
    }

    public static final java.lang.Object a(p381sa.f r7, java.util.UUID r8, java.lang.String r9, java.lang.String r10, p150gi.c r11) {
            r7.getClass()
            boolean r0 = r11 instanceof p381sa.g
            if (r0 == 0) goto L16
            r0 = r11
            sa.g r0 = (p381sa.g) r0
            int r1 = r0.f75519d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f75519d = r1
            goto L1b
        L16:
            sa.g r0 = new sa.g
            r0.<init>(r7, r11)
        L1b:
            java.lang.Object r11 = r0.f75517b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f75519d
            r3 = 1
            r4 = 2
            java.lang.String r5 = "Handshake failed "
            if (r2 == 0) goto L42
            if (r2 == r3) goto L3c
            if (r2 != r4) goto L34
            sa.f r7 = r0.f75516a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L31
            goto L8e
        L31:
            r8 = move-exception
            goto L107
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            sa.f r7 = r0.f75516a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L31
            goto L6a
        L42:
            p020ai.r.b(r11)
            sa.f$a r11 = sa.f.a.Negotiating
            sa.f$a r2 = r7.f75508d
            r7.f75508d = r11
            pa.e$a r6 = r7.f75506b
            r6.a(r2, r11)
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L31
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.l.f(r8, r11)     // Catch: java.lang.Exception -> L31
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = p381sa.e.d(r8, r9, r10)     // Catch: java.lang.Exception -> L31
            sa.l r9 = r7.f75505a     // Catch: java.lang.Exception -> L31
            r0.f75516a = r7     // Catch: java.lang.Exception -> L31
            r0.f75519d = r3     // Catch: java.lang.Exception -> L31
            java.io.Serializable r11 = p381sa.l.c(r9, r8, r0)     // Catch: java.lang.Exception -> L31
            if (r11 != r1) goto L6a
            goto L8d
        L6a:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r11 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r11     // Catch: java.lang.Exception -> L31
            boolean r8 = r11.hasError()     // Catch: java.lang.Exception -> L31
            if (r8 != 0) goto Lf1
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r8 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connected     // Catch: java.lang.Exception -> L31
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = p381sa.e.c(r8)     // Catch: java.lang.Exception -> L31
            sa.l r9 = r7.f75505a     // Catch: java.lang.Exception -> L31
            r9.a(r8)     // Catch: java.lang.Exception -> L31
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = p381sa.e.b()     // Catch: java.lang.Exception -> L31
            sa.l r9 = r7.f75505a     // Catch: java.lang.Exception -> L31
            r0.f75516a = r7     // Catch: java.lang.Exception -> L31
            r0.f75519d = r4     // Catch: java.lang.Exception -> L31
            java.io.Serializable r11 = p381sa.l.c(r9, r8, r0)     // Catch: java.lang.Exception -> L31
            if (r11 != r1) goto L8e
        L8d:
            return r1
        L8e:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r11 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r11     // Catch: java.lang.Exception -> L31
            boolean r8 = r11.hasError()     // Catch: java.lang.Exception -> L31
            if (r8 != 0) goto Ldb
            sa.l r8 = r7.f75505a     // Catch: java.lang.Exception -> L31
            wc.b r8 = r8.f75538d     // Catch: java.lang.Exception -> L31
            r9 = 0
            java.lang.String r10 = "groupActivities"
            if (r8 == 0) goto Ld7
            wc.b$b r8 = r8.state()     // Catch: java.lang.Exception -> L31
            wc.b$b r11 = p458wc.b.EnumC0873b.CONNECTED     // Catch: java.lang.Exception -> L31
            r0 = 0
            if (r8 != r11) goto Laa
            r8 = r3
            goto Lab
        Laa:
            r8 = r0
        Lab:
            if (r8 == 0) goto Lcf
            sa.f$a r8 = sa.f.a.Connected     // Catch: java.lang.Exception -> L31
            sa.f$a r1 = r7.f75508d     // Catch: java.lang.Exception -> L31
            r7.f75508d = r8     // Catch: java.lang.Exception -> L31
            pa.e$a r2 = r7.f75506b     // Catch: java.lang.Exception -> L31
            r2.a(r1, r8)     // Catch: java.lang.Exception -> L31
            sa.l r7 = r7.f75505a
            wc.b r7 = r7.f75538d
            if (r7 == 0) goto Lcb
            wc.b$b r7 = r7.state()
            if (r7 != r11) goto Lc5
            goto Lc6
        Lc5:
            r3 = r0
        Lc6:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            return r7
        Lcb:
            kotlin.jvm.internal.l.m(r10)
            throw r9
        Lcf:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> L31
            java.lang.String r9 = "Session ended while establishing the connection"
            r8.<init>(r9)     // Catch: java.lang.Exception -> L31
            throw r8     // Catch: java.lang.Exception -> L31
        Ld7:
            kotlin.jvm.internal.l.m(r10)     // Catch: java.lang.Exception -> L31
            throw r9     // Catch: java.lang.Exception -> L31
        Ldb:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> L31
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r9 = r11.getError()     // Catch: java.lang.Exception -> L31
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L31
            r10.<init>(r5)     // Catch: java.lang.Exception -> L31
            r10.append(r9)     // Catch: java.lang.Exception -> L31
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Exception -> L31
            r8.<init>(r9)     // Catch: java.lang.Exception -> L31
            throw r8     // Catch: java.lang.Exception -> L31
        Lf1:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> L31
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r9 = r11.getError()     // Catch: java.lang.Exception -> L31
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L31
            r10.<init>(r5)     // Catch: java.lang.Exception -> L31
            r10.append(r9)     // Catch: java.lang.Exception -> L31
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Exception -> L31
            r8.<init>(r9)     // Catch: java.lang.Exception -> L31
            throw r8     // Catch: java.lang.Exception -> L31
        L107:
            java.lang.String r9 = r7.f75507c
            sa.f$a r9 = sa.f.a.Disconnected
            sa.f$a r10 = r7.f75508d
            r7.f75508d = r9
            pa.e$a r7 = r7.f75506b
            r7.a(r10, r9)
            throw r8
    }

    public final void b(p320pa.a r4) {
            r3 = this;
            java.lang.String r0 = "withJoinParams"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            Nj.J0 r0 = r3.f75515k
            if (r0 == 0) goto L11
            java.lang.String r1 = "Cancel old join process because a new join arrived."
            Nj.C1727u0.f(r0, r1)
        L11:
            r3.f75514j = r4
            sa.l r3 = r3.f75505a
            r4.toString()
            Ba.q r0 = new Ba.q
            r1 = 9
            r0.<init>(r1)
            V.t r1 = new V.t
            r2 = 4
            r1.<init>(r3, r2, r4)
            java.util.ArrayList r4 = r3.f75543i
            r4.size()
            Nj.O r2 = r3.f75542h
            boolean r2 = r2.z()
            if (r2 == 0) goto L51
            wc.b r3 = r3.f75538d
            if (r3 == 0) goto L4a
            wc.b$b r3 = r3.state()
            java.lang.Object r3 = r0.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L51
            r1.invoke()
            return
        L4a:
            java.lang.String r3 = "groupActivities"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        L51:
            sa.l$b r3 = new sa.l$b
            r3.<init>(r0, r1)
            r4.add(r3)
            return
    }

    public final void c() {
            r3 = this;
            sa.f$a r0 = sa.f.a.Disconnected
            sa.f$a r1 = r3.f75508d
            r3.f75508d = r0
            pa.e$a r2 = r3.f75506b
            r2.a(r1, r0)
            sa.l r3 = r3.f75505a
            wc.b r0 = r3.f75538d
            if (r0 == 0) goto L26
            r0.c()
            sa.d r0 = r3.f75539e
            java.lang.Object r0 = r0.f75504b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.ArrayList r3 = r3.f75543i
            r3.size()
            r3.clear()
            return
        L26:
            java.lang.String r3 = "groupActivities"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }

    public final java.lang.Object d(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof p381sa.j
            if (r0 == 0) goto L13
            r0 = r8
            sa.j r0 = (p381sa.j) r0
            int r1 = r0.f75529f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75529f = r1
            goto L18
        L13:
            sa.j r0 = new sa.j
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f75527d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f75529f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.Pair r7 = r0.f75526c
            java.util.Iterator r2 = r0.f75525b
            sa.f r4 = r0.f75524a
            p020ai.r.b(r8)
            goto L85
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            p020ai.r.b(r8)
            java.util.ArrayList r8 = r7.f75513i
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r8, r2)
            monitor-enter(r8)
            java.util.List r2 = p042bi.v.M0(r8)     // Catch: java.lang.Throwable -> L95
            r8.clear()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r8)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r8 = r2.iterator()
            r2 = r8
        L4f:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L92
            java.lang.Object r8 = r2.next()
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.String r4 = r7.f75507c
            java.lang.Object r4 = r8.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r4
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r4 = r4.getType()
            r4.name()
            sa.l r4 = r7.f75505a
            java.lang.Object r5 = r8.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r5
            r0.f75524a = r7
            r0.f75525b = r2
            r0.f75526c = r8
            r0.f75529f = r3
            java.io.Serializable r4 = p381sa.l.c(r4, r5, r0)
            if (r4 != r1) goto L81
            return r1
        L81:
            r6 = r4
            r4 = r7
            r7 = r8
            r8 = r6
        L85:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8
            java.lang.Object r7 = r7.getSecond()
            Nj.r r7 = (Nj.r) r7
            r7.u(r8)
            r7 = r4
            goto L4f
        L92:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L95:
            r7 = move-exception
            monitor-exit(r8)
            throw r7
    }

    public final java.lang.Object e(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p381sa.k
            if (r0 == 0) goto L13
            r0 = r8
            sa.k r0 = (p381sa.k) r0
            int r1 = r0.f75534e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75534e = r1
            goto L18
        L13:
            sa.k r0 = new sa.k
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f75532c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f75534e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L84
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = r0.f75531b
            sa.f r6 = r0.f75530a
            p020ai.r.b(r8)
            goto L74
        L3a:
            p020ai.r.b(r8)
            sa.f$a r8 = r6.f75508d
            r8.name()
            java.util.ArrayList r8 = r6.f75513i
            r8.size()
            sa.f$a r2 = r6.f75508d
            sa.f$a r5 = sa.f.a.ReConnecting
            if (r2 != r5) goto L67
            kotlin.Pair r6 = new kotlin.Pair
            Nj.s r0 = new Nj.s
            r0.<init>()
            r6.<init>(r7, r0)
            r8.add(r6)
            java.lang.Object r6 = p042bi.v.l0(r8)
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.getSecond()
            Nj.N r6 = (Nj.N) r6
            return r6
        L67:
            r0.f75530a = r6
            r0.f75531b = r7
            r0.f75534e = r4
            java.lang.Object r8 = r6.d(r0)
            if (r8 != r1) goto L74
            goto L83
        L74:
            sa.l r6 = r6.f75505a
            r8 = 0
            r0.f75530a = r8
            r0.f75531b = r8
            r0.f75534e = r3
            java.io.Serializable r8 = p381sa.l.c(r6, r7, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8
            Nj.s r6 = new Nj.s
            r6.<init>()
            r6.m0(r8)
            return r6
    }
}
