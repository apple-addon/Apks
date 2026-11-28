package F2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3701b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3702a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f3702a = r1
            r0.<init>()
            return
    }

    public static final O0.i b(O0.i r8, float r9, float r10, V0.a0.a r11) {
            r0 = 0
            if (r11 == 0) goto L7
            r1 = 1
            r5 = r0
            r7 = r1
            goto La
        L7:
            r1 = 3
            r7 = r0
            r5 = r1
        La:
            float r0 = (float) r0
            int r1 = O1.f.a(r9, r0)
            if (r1 <= 0) goto L17
            int r0 = O1.f.a(r10, r0)
            if (r0 > 0) goto L19
        L17:
            if (r7 == 0) goto L25
        L19:
            S0.a r2 = new S0.a
            r3 = r9
            r4 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            O0.i r8 = V0.L.a(r8, r2)
        L25:
            return r8
    }

    public static final void c(android.view.View r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            x2.L r0 = new x2.L
            r1 = 0
            r0.<init>(r3, r1)
            Fj.j r3 = com.apple.android.music.library3.librarypin.q.l(r0)
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r3.next()
            android.view.View r0 = (android.view.View) r0
            F2.c r0 = h(r0)
            java.util.ArrayList<F2.b> r0 = r0.f3703a
            int r1 = p042bi.o.s(r0)
        L25:
            r2 = -1
            if (r2 >= r1) goto Lf
            java.lang.Object r2 = r0.get(r1)
            F2.b r2 = (F2.b) r2
            r2.a()
            int r1 = r1 + (-1)
            goto L25
        L34:
            return
    }

    public static int d(int r1, int r2) {
            int r0 = android.graphics.Color.alpha(r1)
            int r0 = r0 * r2
            int r0 = r0 / 255
            int r1 = p272n2.a.i(r1, r0)
            return r1
    }

    public static final long e() {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            return r0
    }

    public static int f(android.content.Context r1, int r2, int r3) {
            android.util.TypedValue r2 = p480xf.b.a(r1, r2)
            if (r2 == 0) goto L16
            int r0 = r2.resourceId
            if (r0 == 0) goto Lf
            int r1 = r1.getColor(r0)
            goto L11
        Lf:
            int r1 = r2.data
        L11:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L17
        L16:
            r1 = 0
        L17:
            if (r1 == 0) goto L1e
            int r1 = r1.intValue()
            return r1
        L1e:
            return r3
    }

    public static int g(android.view.View r2, int r3) {
            android.content.Context r0 = r2.getContext()
            android.content.Context r1 = r2.getContext()
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            android.util.TypedValue r2 = p480xf.b.c(r3, r1, r2)
            int r3 = r2.resourceId
            if (r3 == 0) goto L1d
            int r2 = r0.getColor(r3)
            return r2
        L1d:
            int r2 = r2.data
            return r2
    }

    public static final F2.c h(android.view.View r2) {
            r0 = 2131364050(0x7f0a08d2, float:1.8347926E38)
            java.lang.Object r1 = r2.getTag(r0)
            F2.c r1 = (F2.c) r1
            if (r1 != 0) goto L13
            F2.c r1 = new F2.c
            r1.<init>()
            r2.setTag(r0, r1)
        L13:
            return r1
    }

    public static boolean i(int r4) {
            if (r4 == 0) goto Le
            double r0 = p272n2.a.e(r4)
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Le
            r4 = 1
            return r4
        Le:
            r4 = 0
            return r4
    }

    public static int j(float r1, int r2, int r3) {
            int r0 = android.graphics.Color.alpha(r3)
            float r0 = (float) r0
            float r0 = r0 * r1
            int r1 = java.lang.Math.round(r0)
            int r1 = p272n2.a.i(r3, r1)
            int r1 = p272n2.a.g(r1, r2)
            return r1
    }

    public static final void k(p360ra.a r2, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getContentItemCount()
            if (r0 <= 0) goto L37
            java.util.List r3 = r3.getContentItemList()
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r3
            boolean r0 = r3.hasMetadata()
            if (r0 == 0) goto L37
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r3 = r3.getMetadata()
            java.lang.String r0 = "getMetadata(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            boolean r0 = r3.hasPlaybackRate()
            if (r0 == 0) goto L37
            float r3 = r3.getPlaybackRate()
            double r0 = (double) r3
            r2.f74895b = r0
        L37:
            return
    }

    public static final void l(p360ra.a r4, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeRepeatMode
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = Gj.f.e(r5, r0)
            if (r0 == 0) goto L15
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r0.getRepeatMode()
            if (r0 == 0) goto L15
            r4.f74896c = r0
        L15:
            com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_AdvanceShuffleMode
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = Gj.f.e(r5, r0)
            if (r0 == 0) goto L25
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = r0.getShuffleMode()
            if (r0 == 0) goto L25
            r4.f74897d = r0
        L25:
            com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeQueueEndAction
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r5 = Gj.f.e(r5, r0)
            if (r5 == 0) goto L5b
            java.util.List r5 = r5.getSupportedQueueEndActionsList()
            if (r5 == 0) goto L5b
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L3e:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r5.next()
            r2 = r1
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r2 = (com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf) r2
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r3 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.AutoPlay
            if (r2 != r3) goto L3e
            r0.add(r1)
            goto L3e
        L53:
            java.lang.Object r5 = p042bi.v.d0(r0)
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r5 = (com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf) r5
            if (r5 != 0) goto L5d
        L5b:
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r5 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.None
        L5d:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.f74898e = r5
            return
    }

    public static final java.lang.Object m(gk.AbstractC5005c r2, java.lang.String r3, gk.y r4, p044bk.b r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "discriminator"
            kotlin.jvm.internal.l.g(r3, r0)
            hk.I r0 = new hk.I
            dk.e r1 = r5.getDescriptor()
            r0.<init>(r2, r4, r3, r1)
            java.lang.Object r2 = r0.a0(r5)
            return r2
    }

    public static final long n(double r2) {
            r0 = 978307200(0x3a4fc880, float:7.9263E-4)
            double r0 = (double) r0
            double r2 = r2 + r0
            r0 = 1000(0x3e8, float:1.401E-42)
            double r0 = (double) r0
            double r2 = r2 * r0
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r2 = (long) r2
            r0.setTime(r2)
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            long r2 = r2.getTime()
            long r0 = r0.getTime()
            long r2 = r2 - r0
            return r2
    }

    public static final long o(long r5, long r7) {
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r7 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 * r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r6 = r7 & r3
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 * r5
            int r5 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r7 = r7 << r0
            long r5 = r5 & r3
            long r5 = r5 | r7
            return r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f3702a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.s5 r2 = com.google.android.gms.internal.measurement.C4690s5.f53879b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.r5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4683r5) r2
            long r0 = r2.b()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.i()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
