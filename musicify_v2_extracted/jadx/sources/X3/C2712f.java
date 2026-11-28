package X3;

import java.util.Arrays;

/* JADX INFO: renamed from: X3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2712f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f25592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f25593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25596e;

    /* JADX INFO: renamed from: X3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f25597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f25598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f25599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f25601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f25602f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean[] f25603g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f25604h;

        public final boolean a() {
            return this.f25600d > 15 && this.f25604h == 0;
        }

        public final void b(long j10) {
            long j11 = this.f25600d;
            if (j11 == 0) {
                this.f25597a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f25597a;
                this.f25598b = j12;
                this.f25602f = j12;
                this.f25601e = 1L;
            } else {
                long j13 = j10 - this.f25599c;
                int i10 = (int) (j11 % 15);
                long jAbs = Math.abs(j13 - this.f25598b);
                boolean[] zArr = this.f25603g;
                if (jAbs <= 1000000) {
                    this.f25601e++;
                    this.f25602f += j13;
                    if (zArr[i10]) {
                        zArr[i10] = false;
                        this.f25604h--;
                    }
                } else if (!zArr[i10]) {
                    zArr[i10] = true;
                    this.f25604h++;
                }
            }
            this.f25600d++;
            this.f25599c = j10;
        }

        public final void c() {
            this.f25600d = 0L;
            this.f25601e = 0L;
            this.f25602f = 0L;
            this.f25604h = 0;
            Arrays.fill(this.f25603g, false);
        }
    }
}
