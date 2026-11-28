package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p414u4.d f76453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.M f76454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.InterfaceC2808p f76455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p414u4.f f76456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f76457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f76458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f76459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f76460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f76461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u4.h.a f76462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f76463k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f76464m;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p509z3.r f76465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u4.b.a f76466b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p414u4.f {
        @Override // p414u4.f
        public final long a(Z3.C2802j r1) {
                r0 = this;
                r0 = -1
                return r0
        }

        @Override // p414u4.f
        public final Z3.F createSeekMap() {
                r2 = this;
                Z3.F$b r2 = new Z3.F$b
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.<init>(r0)
                return r2
        }

        @Override // p414u4.f
        public final void startSeek(long r1) {
                r0 = this;
                return
        }
    }

    public h() {
            r1 = this;
            r1.<init>()
            u4.d r0 = new u4.d
            r0.<init>()
            r1.f76453a = r0
            u4.h$a r0 = new u4.h$a
            r0.<init>()
            r1.f76462j = r0
            return
    }

    public void a(long r1) {
            r0 = this;
            r0.f76459g = r1
            return
    }

    public abstract long b(C3.K r1);

    public abstract boolean c(C3.K r1, long r2, u4.h.a r4) throws java.io.IOException;

    public void d(boolean r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L11
            u4.h$a r5 = new u4.h$a
            r5.<init>()
            r4.f76462j = r5
            r4.f76458f = r0
            r5 = 0
            r4.f76460h = r5
            goto L14
        L11:
            r5 = 1
            r4.f76460h = r5
        L14:
            r2 = -1
            r4.f76457e = r2
            r4.f76459g = r0
            return
    }
}
