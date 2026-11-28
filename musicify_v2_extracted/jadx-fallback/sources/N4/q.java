package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.Bundle f12883f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.os.Bundle f12889f;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f12884a = r0
                r1.f12885b = r0
                return
        }

        public a(N4.q r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.f12878a
                r1.f12884a = r0
                boolean r0 = r2.f12880c
                r1.f12886c = r0
                boolean r0 = r2.f12881d
                r1.f12887d = r0
                boolean r0 = r2.f12879b
                r1.f12885b = r0
                boolean r0 = r2.f12882e
                r1.f12888e = r0
                android.os.Bundle r2 = r2.f12883f
                if (r2 != 0) goto L1d
                r2 = 0
                goto L23
            L1d:
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>(r2)
                r2 = r0
            L23:
                r1.f12889f = r2
                return
        }
    }

    public q(N4.q.a r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.f12884a
            r1.f12878a = r0
            boolean r0 = r2.f12885b
            r1.f12879b = r0
            boolean r0 = r2.f12886c
            r1.f12880c = r0
            boolean r0 = r2.f12887d
            r1.f12881d = r0
            boolean r0 = r2.f12888e
            r1.f12882e = r0
            android.os.Bundle r2 = r2.f12889f
            if (r2 != 0) goto L1e
            android.os.Bundle r2 = android.os.Bundle.EMPTY
            goto L24
        L1e:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r2)
            r2 = r0
        L24:
            r1.f12883f = r2
            return
    }
}
