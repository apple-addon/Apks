package K3;

/* JADX INFO: renamed from: K3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1618v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K3.C1618v.a f10425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K3.C1620x.c f10427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10433i;

    /* JADX INFO: renamed from: K3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.AudioTrack f10434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.media.AudioTimestamp f10435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f10436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f10437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f10438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f10439f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f10440g;

        public a(android.media.AudioTrack r1) {
                r0 = this;
                r0.<init>()
                r0.f10434a = r1
                android.media.AudioTimestamp r1 = new android.media.AudioTimestamp
                r1.<init>()
                r0.f10435b = r1
                return
        }
    }

    public C1618v(android.media.AudioTrack r2, K3.C1620x.c r3) {
            r1 = this;
            r1.<init>()
            K3.v$a r0 = new K3.v$a
            r0.<init>(r2)
            r1.f10425a = r0
            int r2 = r2.getSampleRate()
            r1.f10426b = r2
            r1.f10427c = r3
            r2 = 0
            r1.a(r2)
            return
    }

    public final void a(int r7) {
            r6 = this;
            r6.f10428d = r7
            r0 = 10000(0x2710, double:4.9407E-320)
            if (r7 == 0) goto L27
            r2 = 1
            if (r7 == r2) goto L24
            r0 = 2
            if (r7 == r0) goto L1e
            r0 = 3
            if (r7 == r0) goto L1e
            r0 = 4
            if (r7 != r0) goto L18
            r0 = 500000(0x7a120, double:2.47033E-318)
            r6.f10430f = r0
            return
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L1e:
            r0 = 10000000(0x989680, double:4.9406565E-317)
            r6.f10430f = r0
            return
        L24:
            r6.f10430f = r0
            return
        L27:
            r2 = 0
            r6.f10431g = r2
            r2 = -1
            r6.f10432h = r2
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f10433i = r2
            long r2 = java.lang.System.nanoTime()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            r6.f10429e = r2
            r6.f10430f = r0
            return
    }
}
