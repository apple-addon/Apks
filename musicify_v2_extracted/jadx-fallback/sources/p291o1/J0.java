package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f66545a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f66546b = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final int a(int r1, long r2) {
                int r0 = p291o1.J0.f66546b
                int r1 = r1 * 15
                long r1 = r2 >> r1
                int r1 = (int) r1
                r1 = r1 & 32767(0x7fff, float:4.5916E-41)
                return r1
        }

        public static long b(int r3, int r4, int r5, int r6) {
                r3 = r3 & 32767(0x7fff, float:4.5916E-41)
                long r0 = (long) r3
                r3 = r4 & 32767(0x7fff, float:4.5916E-41)
                long r3 = (long) r3
                r2 = 15
                long r3 = r3 << r2
                long r3 = r3 | r0
                r5 = r5 & 32767(0x7fff, float:4.5916E-41)
                long r0 = (long) r5
                r5 = 30
                long r0 = r0 << r5
                long r3 = r3 | r0
                r5 = r6 & 32767(0x7fff, float:4.5916E-41)
                long r5 = (long) r5
                r0 = 45
                long r5 = r5 << r0
                long r3 = r3 | r5
                r5 = -9223372036854775808
                long r3 = r3 | r5
                return r3
        }
    }

    static {
            r0 = 0
            long r0 = o1.J0.a.b(r0, r0, r0, r0)
            p291o1.J0.f66545a = r0
            return
    }
}
