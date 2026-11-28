package p481X3;

import java.util.Arrays;

/* JADX INFO: renamed from: X3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7639f {

    /* JADX INFO: renamed from: a */
    public a f25937a;

    /* JADX INFO: renamed from: b */
    public a f25938b;

    /* JADX INFO: renamed from: c */
    public boolean f25939c;

    /* JADX INFO: renamed from: d */
    public long f25940d;

    /* JADX INFO: renamed from: e */
    public int f25941e;

    /* JADX INFO: renamed from: X3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f25942a;

        /* JADX INFO: renamed from: b */
        public long f25943b;

        /* JADX INFO: renamed from: c */
        public long f25944c;

        /* JADX INFO: renamed from: d */
        public long f25945d;

        /* JADX INFO: renamed from: e */
        public long f25946e;

        /* JADX INFO: renamed from: f */
        public long f25947f;

        /* JADX INFO: renamed from: g */
        public final boolean[] f25948g = new boolean[15];

        /* JADX INFO: renamed from: h */
        public int f25949h;

        /* JADX INFO: renamed from: a */
        public final boolean m10138a() {
            return this.f25945d > 15 && this.f25949h == 0;
        }

        /* JADX INFO: renamed from: b */
        public final void m10139b(long j10) {
            long j11 = this.f25945d;
            if (j11 == 0) {
                this.f25942a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f25942a;
                this.f25943b = j12;
                this.f25947f = j12;
                this.f25946e = 1L;
            } else {
                long j13 = j10 - this.f25944c;
                int i10 = (int) (j11 % 15);
                long jAbs = Math.abs(j13 - this.f25943b);
                boolean[] zArr = this.f25948g;
                if (jAbs <= 1000000) {
                    this.f25946e++;
                    this.f25947f += j13;
                    if (zArr[i10]) {
                        zArr[i10] = false;
                        this.f25949h--;
                    }
                } else if (!zArr[i10]) {
                    zArr[i10] = true;
                    this.f25949h++;
                }
            }
            this.f25945d++;
            this.f25944c = j10;
        }

        /* JADX INFO: renamed from: c */
        public final void m10140c() {
            this.f25945d = 0L;
            this.f25946e = 0L;
            this.f25947f = 0L;
            this.f25949h = 0;
            Arrays.fill(this.f25948g, false);
        }
    }
}
