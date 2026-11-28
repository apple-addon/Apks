package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23412d;

        public a(int r1, int r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f23409a = r1
                r0.f23410b = r2
                r0.f23411c = r3
                r0.f23412d = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23414b;

        public b(int r3, long r4) {
                r2 = this;
                r2.<init>()
                r0 = 0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 < 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                F3.m.n(r0)
                r2.f23413a = r3
                r2.f23414b = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.IOException f23415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23416b;

        public c(int r1, java.io.IOException r2) {
                r0 = this;
                r0.<init>()
                r0.f23415a = r2
                r0.f23416b = r1
                return
        }
    }

    long a(V3.i.c r1);

    int getMinimumLoadableRetryCount(int r1);
}
