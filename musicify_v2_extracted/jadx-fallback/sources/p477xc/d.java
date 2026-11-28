package p477xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p458wc.b, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final xc.d.a f83753o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.svgroupactivities.impl.webview.WebViewHolder f83754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uj.C2505d f83755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p458wc.b.EnumC0873b f83756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f83757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xc.d.b f83758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashSet f83759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf f83760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf f83761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf f83762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p458wc.a[] f83763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Nj.J0 f83764k;
    public final java.util.LinkedHashSet l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.String f83765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Pj.c f83766n;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final java.lang.Object a(android.content.Context r5, p150gi.c r6) {
                r4 = this;
                boolean r0 = r6 instanceof p477xc.c
                if (r0 == 0) goto L13
                r0 = r6
                xc.c r0 = (p477xc.c) r0
                int r1 = r0.f83752c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f83752c = r1
                goto L18
            L13:
                xc.c r0 = new xc.c
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r4 = r0.f83750a
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.f83752c
                r2 = 1
                if (r1 == 0) goto L2f
                if (r1 != r2) goto L27
                p020ai.r.b(r4)
                goto L3f
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r4)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion r4 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.Companion
                r0.f83752c = r2
                java.lang.String r1 = "SVGroupActivities"
                java.lang.Object r4 = r4.create(r5, r1, r0)
                if (r4 != r6) goto L3f
                return r6
            L3f:
                com.apple.android.svgroupactivities.impl.webview.WebViewHolder r4 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder) r4
                xc.d r5 = new xc.d
                r5.<init>(r4)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<xc.d.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ xc.d.b[] $VALUES = null;
        public static final xc.d.b CLOSED = null;
        public static final xc.d.b CONNECTING = null;
        public static final xc.d.b OPEN = null;

        static {
                xc.d$b r0 = new xc.d$b
                java.lang.String r1 = "CONNECTING"
                r2 = 0
                r0.<init>(r1, r2)
                xc.d.b.CONNECTING = r0
                xc.d$b r1 = new xc.d$b
                java.lang.String r2 = "OPEN"
                r3 = 1
                r1.<init>(r2, r3)
                xc.d.b.OPEN = r1
                xc.d$b r2 = new xc.d$b
                java.lang.String r3 = "CLOSED"
                r4 = 2
                r2.<init>(r3, r4)
                xc.d.b.CLOSED = r2
                xc.d$b[] r0 = new xc.d.b[]{r0, r1, r2}
                xc.d.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                xc.d.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static xc.d.b valueOf(java.lang.String r1) {
                java.lang.Class<xc.d$b> r0 = xc.d.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                xc.d$b r1 = (xc.d.b) r1
                return r1
        }

        public static xc.d.b[] values() {
                xc.d$b[] r0 = xc.d.b.$VALUES
                java.lang.Object r0 = r0.clone()
                xc.d$b[] r0 = (xc.d.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83767a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f83768b = null;

        static {
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType[] r0 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r2 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.LeaderDiscovery     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r3 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShare     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r4 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShareReply     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r4 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.MemberSync     // Catch: java.lang.NoSuchFieldError -> L2b
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r5 = 4
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r4 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.SessionEnd     // Catch: java.lang.NoSuchFieldError -> L34
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r5 = 5
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r4 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.RemoteControl     // Catch: java.lang.NoSuchFieldError -> L3d
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r5 = 6
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                xc.d.c.f83767a = r0
                xc.d$b[] r0 = xc.d.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                xc.d$b r4 = xc.d.b.OPEN     // Catch: java.lang.NoSuchFieldError -> L4e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                xc.d$b r1 = xc.d.b.CONNECTING     // Catch: java.lang.NoSuchFieldError -> L56
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                xc.d$b r1 = xc.d.b.CLOSED     // Catch: java.lang.NoSuchFieldError -> L5e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5e
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L5e
            L5e:
                xc.d.c.f83768b = r0
                return
        }
    }

    /* JADX INFO: renamed from: xc.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifySessionEnded$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C0888d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p477xc.d f83769a;

        public C0888d(p477xc.d r1, kotlin.coroutines.Continuation<? super p477xc.d.C0888d> r2) {
                r0 = this;
                r0.f83769a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                xc.d$d r1 = new xc.d$d
                xc.d r0 = r0.f83769a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                xc.d$d r0 = (p477xc.d.C0888d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                xc.d r2 = r2.f83769a
                Pj.c r3 = r2.f83766n
                H1.n r0 = new H1.n
                r1 = 11
                r0.<init>(r1)
                r3.e(r0)
                java.util.LinkedHashSet r2 = r2.f83759f
                java.util.Iterator r2 = r2.iterator()
            L19:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L29
                java.lang.Object r3 = r2.next()
                wc.b$a r3 = (wc.b.a) r3
                r3.a()
                goto L19
            L29:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$startLeaderDiscoveryTimer$1", f = "SVGroupActivitiesImpl.kt", l = {387}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p477xc.d f83771b;

        public e(p477xc.d r1, kotlin.coroutines.Continuation<? super xc.d.e> r2) {
                r0 = this;
                r0.f83771b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                xc.d$e r1 = new xc.d$e
                xc.d r0 = r0.f83771b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                xc.d$e r0 = (xc.d.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f83770a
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
                r3.f83770a = r2
                r1 = 15000(0x3a98, double:7.411E-320)
                java.lang.Object r4 = Nj.S.b(r1, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                xc.d r3 = r3.f83771b
                r3.c()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            xc.d$a r0 = new xc.d$a
            r0.<init>()
            p477xc.d.f83753o = r0
            return
    }

    public d(com.apple.android.svgroupactivities.impl.webview.WebViewHolder r4) {
            r3 = this;
            r3.<init>()
            r3.f83754a = r4
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            r1 = 1
            r2 = 0
            Nj.C r0 = r0.v0(r1, r2)
            Uj.d r0 = Nj.H.a(r0)
            r3.f83755b = r0
            wc.b$b r0 = p458wc.b.EnumC0873b.IDLE
            r3.f83756c = r0
            r0 = -1
            r3.f83757d = r0
            xc.d$b r0 = xc.d.b.CLOSED
            r3.f83758e = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.f83759f = r0
            r0 = 0
            wc.a[] r1 = new p458wc.a[r0]
            r3.f83763j = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r3.l = r1
            r1 = 7
            Pj.c r0 = Pj.k.a(r0, r1, r2)
            r3.f83766n = r0
            r4.addListener(r3)
            return
    }

    @Override // p458wc.b
    public final void a(byte[] r4) {
            r3 = this;
            com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt$Dsl$Companion r0 = com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt.Dsl.Companion
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$Builder r1 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r1 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.RemoteControl
            r0.setMessageType(r1)
            int r1 = r4.length
            r2 = 0
            com.google.protobuf.h$h r4 = com.google.protobuf.AbstractC4890h.f(r4, r2, r1)
            r0.setPayload(r4)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf r4 = r0._build()
            byte[] r4 = r4.toByteArray()
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r3.f(r4)
            return
    }

    @Override // p458wc.b
    public final void b(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r3 = this;
            wc.b$b r0 = r3.f83756c
            java.util.Objects.toString(r0)
            wc.b$b r0 = r3.f83756c
            wc.b$b r1 = p458wc.b.EnumC0873b.INITIALIZED
            if (r0 != r1) goto L6d
            com.apple.android.svgroupactivities.generated.UserIdentityProtobufKt$Dsl$Companion r0 = com.apple.android.svgroupactivities.generated.UserIdentityProtobufKt.Dsl.Companion
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.svgroupactivities.generated.UserIdentityProtobufKt$Dsl r0 = r0._create(r1)
            r0.setIdentifier(r7)
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r7 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity
            r0.setType(r7)
            r0.setDisplayName(r6)
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r7 = r0._build()
            r3.f83760g = r7
            com.apple.android.svgroupactivities.generated.GroupSessionJoinRequestProtobufKt$Dsl$Companion r7 = com.apple.android.svgroupactivities.generated.GroupSessionJoinRequestProtobufKt.Dsl.Companion
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder r0 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r0, r2)
            com.apple.android.svgroupactivities.generated.GroupSessionJoinRequestProtobufKt$Dsl r7 = r7._create(r0)
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r3.f83760g
            kotlin.jvm.internal.l.d(r0)
            r7.setIdentity(r0)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionJoinRequestProtobuf r7 = r7._build()
            byte[] r7 = r7.toByteArray()
            r0 = 2
            java.lang.String r7 = android.util.Base64.encodeToString(r7, r0)
            java.lang.String r0 = "FasySyncConnectionWrapper.createSession(\""
            java.lang.String r1 = "\", \""
            java.lang.StringBuilder r4 = A6.m.b(r0, r4, r1, r5, r1)
            java.lang.String r5 = "\", \"com.apple.private.alloy.groupRemoteControl.cloud\", \"com.apple.private.alloy.groupRemoteControl.session\", \""
            java.lang.String r0 = "\", \"\")"
            java.lang.String r4 = I3.C1283d.e(r4, r6, r5, r7, r0)
            S.Q r5 = new S.Q
            r6 = 6
            r5.<init>(r3, r6)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder r6 = r3.f83754a
            r6.evaluateJavaScript(r4, r5)
            wc.b$b r4 = p458wc.b.EnumC0873b.CONNECTING
            r3.g(r4)
        L6d:
            return
    }

    @Override // p458wc.b
    public final void c() {
            r3 = this;
            wc.b$b r0 = r3.f83756c
            java.util.Objects.toString(r0)
            wc.b$b r0 = r3.f83756c
            wc.b$b r1 = p458wc.b.EnumC0873b.CONNECTING
            if (r0 == r1) goto L11
            wc.b$b r1 = p458wc.b.EnumC0873b.CONNECTED
            if (r0 != r1) goto L10
            goto L11
        L10:
            return
        L11:
            r0 = 0
            wc.a[] r0 = new p458wc.a[r0]
            r3.f83763j = r0
            r0 = 0
            r3.f83760g = r0
            r3.f83761h = r0
            r3.f83762i = r0
            r3.f83765m = r0
            Nj.J0 r1 = r3.f83764k
            if (r1 == 0) goto L26
            r1.a(r0)
        L26:
            java.util.LinkedHashSet r0 = r3.l
            r0.clear()
            int r0 = r3.f83757d
            java.lang.String r1 = "FasySyncConnectionWrapper.close("
            java.lang.String r2 = ")"
            java.lang.String r0 = J3.C1358q.d(r0, r1, r2)
            bb.a r1 = new bb.a
            r2 = 9
            r1.<init>(r3, r2)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder r2 = r3.f83754a
            r2.evaluateJavaScript(r0, r1)
            r0 = -1
            r3.f83757d = r0
            return
    }

    @Override // p458wc.b
    public final void d(wc.b.a r3) {
            r2 = this;
            java.util.LinkedHashSet r0 = r2.f83759f
            monitor-enter(r0)
            java.util.LinkedHashSet r1 = r2.f83759f     // Catch: java.lang.Throwable -> Lf
            r1.add(r3)     // Catch: java.lang.Throwable -> Lf
            java.util.LinkedHashSet r2 = r2.f83759f     // Catch: java.lang.Throwable -> Lf
            r2.size()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public final void e() {
            r4 = this;
            java.util.LinkedHashSet r0 = r4.f83759f
            monitor-enter(r0)
            Uj.d r1 = r4.f83755b     // Catch: java.lang.Throwable -> L11
            xc.d$d r2 = new xc.d$d     // Catch: java.lang.Throwable -> L11
            r3 = 0
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L11
            r4 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r4)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            return
        L11:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    public final void f(byte[] r4) {
            r3 = this;
            r0 = 2
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r0)
            int r0 = r3.f83757d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FasySyncConnectionWrapper.sendMessage("
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", \""
            r1.append(r0)
            r1.append(r4)
            java.lang.String r4 = "\")"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder r3 = r3.f83754a
            r3.evaluateJavaScript(r4)
            return
    }

    public final void g(p458wc.b.EnumC0873b r6) {
            r5 = this;
            wc.b$b r0 = r5.f83756c
            if (r0 == r6) goto L1a
            r5.f83756c = r6
            java.util.LinkedHashSet r1 = r5.f83759f
            monitor-enter(r1)
            Uj.d r2 = r5.f83755b     // Catch: java.lang.Throwable -> L17
            xc.g r3 = new xc.g     // Catch: java.lang.Throwable -> L17
            r4 = 0
            r3.<init>(r0, r6, r5, r4)     // Catch: java.lang.Throwable -> L17
            r5 = 3
            Nj.C1699g.c(r2, r4, r4, r3, r5)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        L17:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
        L1a:
            return
    }

    public final void h() {
            r5 = this;
            xc.d$b r0 = r5.f83758e
            java.util.Objects.toString(r0)
            xc.d$b r0 = r5.f83758e
            xc.d$b r1 = xc.d.b.OPEN
            if (r0 != r1) goto L20
            Nj.J0 r0 = r5.f83764k
            if (r0 != 0) goto L20
            Xj.c r0 = Nj.Y.f13596a
            xc.d$e r1 = new xc.d$e
            r2 = 0
            r1.<init>(r5, r2)
            r3 = 2
            Uj.d r4 = r5.f83755b
            Nj.J0 r0 = Nj.C1699g.c(r4, r0, r2, r1, r3)
            r5.f83764k = r0
        L20:
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleError(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleEvent(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.hashCode()
            r1 = -1357520532(0xffffffffaf15e16c, float:-1.3631557E-10)
            if (r0 == r1) goto L30
            r1 = -775651656(0xffffffffd1c47eb8, float:-1.0549245E11)
            if (r0 == r1) goto L24
            r1 = 3417674(0x34264a, float:4.789181E-39)
            if (r0 == r1) goto L19
            goto L38
        L19:
            java.lang.String r0 = "open"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L38
            xc.d$b r3 = xc.d.b.OPEN
            goto L3d
        L24:
            java.lang.String r0 = "connecting"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L2d
            goto L38
        L2d:
            xc.d$b r3 = xc.d.b.CONNECTING
            goto L3d
        L30:
            java.lang.String r0 = "closed"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3b
        L38:
            xc.d$b r3 = r2.f83758e
            goto L3d
        L3b:
            xc.d$b r3 = xc.d.b.CLOSED
        L3d:
            r2.f83758e = r3
            int[] r0 = xc.d.c.f83768b
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L5a
            r0 = 2
            if (r3 == r0) goto L5d
            r0 = 3
            if (r3 != r0) goto L54
            r2.c()
            goto L5d
        L54:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L5a:
            r2.h()
        L5d:
            xc.d$b r2 = r2.f83758e
            java.util.Objects.toString(r2)
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleMessage(java.lang.String r13, java.lang.String r14) {
            r12 = this;
            java.lang.String r0 = "participantId"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r14, r0)
            r0 = 0
            byte[] r14 = android.util.Base64.decode(r14, r0)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf r14 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.parseFrom(r14)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r1 = r14.getMessageType()
            java.util.Objects.toString(r1)
            java.lang.String r1 = r12.f83765m
            if (r1 == 0) goto L24
            int r1 = r1.length()
            if (r1 != 0) goto L26
        L24:
            r12.f83765m = r13
        L26:
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r13 = r14.getMessageType()
            if (r13 != 0) goto L2e
            r13 = -1
            goto L36
        L2e:
            int[] r1 = xc.d.c.f83767a
            int r13 = r13.ordinal()
            r13 = r1[r13]
        L36:
            r1 = 1
            r2 = 0
            if (r13 == r1) goto L298
            r3 = 3
            if (r13 == r3) goto L25e
            r4 = 4
            if (r13 == r4) goto L94
            r0 = 5
            if (r13 == r0) goto L72
            r0 = 6
            if (r13 == r0) goto L48
            goto L2f9
        L48:
            wc.b$b r13 = r12.f83756c
            java.util.Objects.toString(r13)
            wc.b$b r13 = r12.f83756c
            wc.b$b r0 = p458wc.b.EnumC0873b.CONNECTED
            if (r13 != r0) goto L2f9
            com.google.protobuf.h r13 = r14.getPayload()
            byte[] r13 = r13.A()
            java.lang.String r14 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            java.util.LinkedHashSet r14 = r12.f83759f
            monitor-enter(r14)
            Uj.d r0 = r12.f83755b     // Catch: java.lang.Throwable -> L6f
            xc.f r1 = new xc.f     // Catch: java.lang.Throwable -> L6f
            r1.<init>(r13, r12, r2)     // Catch: java.lang.Throwable -> L6f
            Nj.C1699g.c(r0, r2, r2, r1, r3)     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r14)
            return
        L6f:
            r12 = move-exception
            monitor-exit(r14)
            throw r12
        L72:
            wc.b$b r13 = r12.f83756c
            com.google.protobuf.h r14 = r14.getPayload()
            r14.size()
            java.util.Objects.toString(r13)
            wc.b$b r13 = r12.f83756c
            wc.b$b r14 = p458wc.b.EnumC0873b.CONNECTING
            if (r13 == r14) goto L88
            wc.b$b r14 = p458wc.b.EnumC0873b.CONNECTED
            if (r13 != r14) goto L2f9
        L88:
            r12.e()
            r12.c()
            wc.b$b r13 = p458wc.b.EnumC0873b.INITIALIZED
            r12.g(r13)
            return
        L94:
            wc.b$b r13 = r12.f83756c
            java.util.Objects.toString(r13)
            com.google.protobuf.h r13 = r14.getPayload()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionMemberSyncMessageProtobuf r13 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobuf.parseFrom(r13)
            java.lang.String r14 = "parseFrom(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            r13.toString()
            wc.b$b r14 = r12.f83756c
            wc.b$b r4 = p458wc.b.EnumC0873b.CONNECTING
            if (r14 != r4) goto Lb4
            wc.b$b r14 = p458wc.b.EnumC0873b.CONNECTED
            r12.g(r14)
        Lb4:
            java.util.List r14 = r13.getParticipantsList()
            java.lang.String r4 = "getParticipantsList(...)"
            kotlin.jvm.internal.l.f(r14, r4)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r14 = r14.iterator()
        Lc8:
            boolean r6 = r14.hasNext()
            if (r6 == 0) goto Led
            java.lang.Object r6 = r14.next()
            r7 = r6
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r7 = (com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf) r7
            java.lang.String r7 = r7.getIdentifier()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r8 = r12.f83762i
            if (r8 == 0) goto Le2
            java.lang.String r8 = r8.getIdentifier()
            goto Le3
        Le2:
            r8 = r2
        Le3:
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto Lc8
            r5.add(r6)
            goto Lc8
        Led:
            java.util.ArrayList r14 = new java.util.ArrayList
            r6 = 10
            int r7 = p042bi.p.A(r5, r6)
            r14.<init>(r7)
            java.util.Iterator r5 = r5.iterator()
        Lfc:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L127
            java.lang.Object r7 = r5.next()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r7 = (com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf) r7
            java.lang.String r8 = r7.getIdentifier()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r9 = r12.f83761h
            if (r9 == 0) goto L115
            java.lang.String r9 = r9.getIdentifier()
            goto L116
        L115:
            r9 = r2
        L116:
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L11e
            r8 = r3
            goto L11f
        L11e:
            r8 = r1
        L11f:
            wc.a r7 = p477xc.b.a(r7, r8, r0)
            r14.add(r7)
            goto Lfc
        L127:
            java.util.List r5 = r13.getPendingParticipantsList()
            r5.size()
            java.util.List r5 = r13.getPendingParticipantsList()
            java.lang.String r7 = "getPendingParticipantsList(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = p042bi.p.A(r5, r6)
            r7.<init>(r8)
            java.util.Iterator r5 = r5.iterator()
        L146:
            boolean r8 = r5.hasNext()
            r9 = 2
            if (r8 == 0) goto L171
            java.lang.Object r8 = r5.next()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r8 = (com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf) r8
            java.lang.String r10 = r8.getIdentifier()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r11 = r12.f83761h
            if (r11 == 0) goto L160
            java.lang.String r11 = r11.getIdentifier()
            goto L161
        L160:
            r11 = r2
        L161:
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L168
            goto L169
        L168:
            r9 = r0
        L169:
            wc.a r8 = p477xc.b.a(r8, r9, r1)
            r7.add(r8)
            goto L146
        L171:
            xc.e r1 = new xc.e
            r1.<init>()
            java.util.List r1 = p042bi.v.E0(r7, r1)
            java.util.List r5 = r13.getParticipantsList()
            r5.size()
            java.util.List r13 = r13.getParticipantsList()
            kotlin.jvm.internal.l.f(r13, r4)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r13 = r13.iterator()
        L193:
            boolean r5 = r13.hasNext()
            if (r5 == 0) goto L1b8
            java.lang.Object r5 = r13.next()
            r7 = r5
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r7 = (com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf) r7
            java.lang.String r7 = r7.getIdentifier()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r8 = r12.f83762i
            if (r8 == 0) goto L1ad
            java.lang.String r8 = r8.getIdentifier()
            goto L1ae
        L1ad:
            r8 = r2
        L1ae:
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L193
            r4.add(r5)
            goto L193
        L1b8:
            java.util.ArrayList r13 = new java.util.ArrayList
            int r5 = p042bi.p.A(r4, r6)
            r13.<init>(r5)
            java.util.Iterator r4 = r4.iterator()
        L1c5:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L1f0
            java.lang.Object r5 = r4.next()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r5 = (com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf) r5
            java.lang.String r6 = r5.getIdentifier()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r7 = r12.f83761h
            if (r7 == 0) goto L1de
            java.lang.String r7 = r7.getIdentifier()
            goto L1df
        L1de:
            r7 = r2
        L1df:
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L1e7
            r6 = r9
            goto L1e8
        L1e7:
            r6 = r0
        L1e8:
            wc.a r5 = p477xc.b.a(r5, r6, r0)
            r13.add(r5)
            goto L1c5
        L1f0:
            Re.J1 r4 = new Re.J1
            r5 = 1
            r4.<init>(r5)
            java.util.List r13 = p042bi.v.E0(r13, r4)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r14 = p042bi.v.u0(r1, r14)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r13 = p042bi.v.u0(r13, r14)
            wc.a[] r14 = new p458wc.a[r0]
            java.lang.Object[] r13 = r13.toArray(r14)
            wc.a[] r13 = (p458wc.a[]) r13
            wc.a[] r14 = r12.f83763j
            boolean r14 = java.util.Arrays.equals(r14, r13)
            if (r14 != 0) goto L22a
            r12.f83763j = r13
            java.util.LinkedHashSet r13 = r12.f83759f
            monitor-enter(r13)
            Uj.d r14 = r12.f83755b     // Catch: java.lang.Throwable -> L227
            xc.h r1 = new xc.h     // Catch: java.lang.Throwable -> L227
            r1.<init>(r12, r2)     // Catch: java.lang.Throwable -> L227
            Nj.C1699g.c(r14, r2, r2, r1, r3)     // Catch: java.lang.Throwable -> L227
            monitor-exit(r13)
            goto L22a
        L227:
            r12 = move-exception
            monitor-exit(r13)
            throw r12
        L22a:
            wc.a[] r13 = r12.f83763j
            int r14 = r13.length
        L22d:
            if (r0 >= r14) goto L24d
            r1 = r13[r0]
            java.lang.String r3 = r1.f82298a
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r4 = r12.f83762i
            if (r4 == 0) goto L242
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r4 = r4.getIdentity()
            if (r4 == 0) goto L242
            java.lang.String r4 = r4.getIdentifier()
            goto L243
        L242:
            r4 = r2
        L243:
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L24a
            goto L24e
        L24a:
            int r0 = r0 + 1
            goto L22d
        L24d:
            r1 = r2
        L24e:
            if (r1 == 0) goto L25a
            Nj.J0 r13 = r12.f83764k
            if (r13 == 0) goto L257
            r13.a(r2)
        L257:
            r12.f83764k = r2
            return
        L25a:
            r12.h()
            return
        L25e:
            wc.b$b r13 = r12.f83756c
            java.util.Objects.toString(r13)
            com.google.protobuf.h r13 = r14.getPayload()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf r13 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobuf.parseFrom(r13)
            java.lang.String r14 = "parseFrom(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r14 = r13.getLeaderParticipant()
            r12.f83762i = r14
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r14 = r13.getLocalParticipant()
            r12.f83761h = r14
            r13.toString()
            wc.b$b r13 = r12.f83756c
            wc.b$b r14 = p458wc.b.EnumC0873b.CONNECTING
            if (r13 != r14) goto L2f9
            wc.b$b r13 = p458wc.b.EnumC0873b.CONNECTED
            r12.g(r13)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionParticipantProtobuf r13 = r12.f83762i
            if (r13 == 0) goto L2f9
            Nj.J0 r13 = r12.f83764k
            if (r13 == 0) goto L295
            r13.a(r2)
        L295:
            r12.f83764k = r2
            return
        L298:
            com.google.protobuf.h r13 = r14.getPayload()
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf r13 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobuf.parseFrom(r13)
            java.lang.String r14 = "parseFrom(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            java.util.Objects.toString(r13)
            Nj.J0 r13 = r12.f83764k
            if (r13 == 0) goto L2af
            r13.a(r2)
        L2af:
            r12.f83764k = r2
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r13 = r12.f83760g
            java.util.Objects.toString(r13)
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r13 = r12.f83760g
            if (r13 == 0) goto L2f9
            com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt$Dsl$Companion r14 = com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt.Dsl.Companion
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$Builder r0 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.newBuilder()
            java.lang.String r1 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt$Dsl r14 = r14._create(r0)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType r0 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShare
            r14.setMessageType(r0)
            com.apple.android.svgroupactivities.generated.GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion r0 = com.apple.android.svgroupactivities.generated.GroupSessionIdentityShareMessageProtobufKt.Dsl.Companion
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder r2 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r2, r1)
            com.apple.android.svgroupactivities.generated.GroupSessionIdentityShareMessageProtobufKt$Dsl r0 = r0._create(r2)
            r0.setIdentity(r13)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionIdentityShareMessageProtobuf r13 = r0._build()
            com.google.protobuf.h r13 = r13.toByteString()
            r14.setPayload(r13)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionFastSyncMessageProtobuf r13 = r14._build()
            byte[] r13 = r13.toByteArray()
            java.lang.String r14 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            r12.f(r13)
        L2f9:
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleParticipantsAdded(java.util.List<java.lang.String> r3) {
            r2 = this;
            java.lang.String r0 = "participants"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.size()
            java.util.Iterator r3 = r3.iterator()
        Lc:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.LinkedHashSet r1 = r2.l
            r1.add(r0)
            goto Lc
        L1e:
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleParticipantsRemoved(java.util.List<java.lang.String> r4) {
            r3 = this;
            java.lang.String r0 = "participants"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.size()
            java.util.Iterator r4 = r4.iterator()
        Lc:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.LinkedHashSet r1 = r3.l
            r1.remove(r0)
            java.lang.String r1 = r3.f83765m
            r2 = 0
            boolean r0 = Gj.w.y(r1, r0, r2)
            if (r0 == 0) goto Lc
            r0 = 0
            r3.f83765m = r0
            r3.h()
            goto Lc
        L2d:
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onPageLoadComplete() {
            r2 = this;
            wc.b$b r0 = r2.f83756c
            java.util.Objects.toString(r0)
            wc.b$b r0 = r2.f83756c
            wc.b$b r1 = p458wc.b.EnumC0873b.IDLE
            if (r0 != r1) goto L10
            wc.b$b r0 = p458wc.b.EnumC0873b.INITIALIZED
            r2.g(r0)
        L10:
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onPageLoadError() {
            r0 = this;
            wc.b$b r0 = r0.f83756c
            java.util.Objects.toString(r0)
            return
    }

    @Override // p458wc.b
    public final p458wc.b.EnumC0873b state() {
            r0 = this;
            wc.b$b r0 = r0.f83756c
            return r0
    }
}
