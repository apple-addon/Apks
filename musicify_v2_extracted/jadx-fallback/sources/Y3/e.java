package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y3.e.a f26622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y3.e.a f26623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26625d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y3.e.b[] f26626a;

        public a(Y3.e.b... r1) {
                r0 = this;
                r0.<init>()
                r0.f26626a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f26628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f26629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f26630d;

        public b(int r7, float[] r8, float[] r9, int r10) {
                r6 = this;
                r6.<init>()
                r6.f26627a = r7
                int r7 = r8.length
                long r0 = (long) r7
                r2 = 2
                long r0 = r0 * r2
                int r7 = r9.length
                long r2 = (long) r7
                r4 = 3
                long r2 = r2 * r4
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r7 != 0) goto L15
                r7 = 1
                goto L16
            L15:
                r7 = 0
            L16:
                F3.m.n(r7)
                r6.f26629c = r8
                r6.f26630d = r9
                r6.f26628b = r10
                return
        }
    }

    public e(Y3.e.a r1, Y3.e.a r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f26622a = r1
            r0.f26623b = r2
            r0.f26624c = r3
            if (r1 != r2) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            r0.f26625d = r1
            return
    }
}
