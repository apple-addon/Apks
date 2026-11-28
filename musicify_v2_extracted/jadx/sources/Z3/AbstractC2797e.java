package Z3;

import C3.d0;
import java.io.IOException;

/* JADX INFO: renamed from: Z3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2797e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f28053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f28054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28055d;

    /* JADX INFO: renamed from: Z3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f28056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f28057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f28058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f28059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f28060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f28061f;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14) {
            this.f28056a = dVar;
            this.f28057b = j10;
            this.f28058c = j11;
            this.f28059d = j12;
            this.f28060e = j13;
            this.f28061f = j14;
        }

        @Override // Z3.F
        public final long getDurationUs() {
            return this.f28057b;
        }

        @Override // Z3.F
        public final F.a getSeekPoints(long j10) {
            G g10 = new G(j10, c.a(this.f28056a.timeUsToTargetTime(j10), 0L, this.f28058c, this.f28059d, this.f28060e, this.f28061f));
            return new F.a(g10, g10);
        }

        @Override // Z3.F
        public final boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: renamed from: Z3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f28062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f28063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f28064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f28065d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f28066e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f28067f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f28068g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f28069h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f28062a = j10;
            this.f28063b = j11;
            this.f28066e = j12;
            this.f28067f = j13;
            this.f28068g = j14;
            this.f28064c = j15;
            this.f28069h = a(j11, 0L, j12, j13, j14, j15);
        }

        public static long a(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return d0.k(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }
    }

    /* JADX INFO: renamed from: Z3.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        long timeUsToTargetTime(long j10);
    }

    /* JADX INFO: renamed from: Z3.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0311e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0311e f28070d = new C0311e(-3, com.google.android.exoplayer2.C.TIME_UNSET, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f28072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f28073c;

        public C0311e(int i10, long j10, long j11) {
            this.f28071a = i10;
            this.f28072b = j10;
            this.f28073c = j11;
        }
    }

    public AbstractC2797e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, int i10) {
        this.f28053b = fVar;
        this.f28055d = i10;
        this.f28052a = new a(dVar, j10, j11, j12, j13, j14);
    }

    public static int b(C2802j c2802j, long j10, E e10) {
        if (j10 == c2802j.f28092d) {
            return 0;
        }
        e10.f27974a = j10;
        return 1;
    }

    public final int a(C2802j c2802j, E e10) throws IOException {
        while (true) {
            c cVar = this.f28054c;
            cVar.getClass();
            long j10 = cVar.f28067f;
            long j11 = cVar.f28068g;
            long j12 = cVar.f28069h;
            long j13 = j11 - j10;
            long j14 = this.f28055d;
            f fVar = this.f28053b;
            if (j13 <= j14) {
                this.f28054c = null;
                fVar.onSeekFinished();
                return b(c2802j, j10, e10);
            }
            long j15 = j12 - c2802j.f28092d;
            if (j15 < 0 || j15 > 262144) {
                return b(c2802j, j12, e10);
            }
            c2802j.h((int) j15, false);
            c2802j.f28094f = 0;
            C0311e c0311eA = fVar.a(c2802j, cVar.f28063b);
            int i10 = c0311eA.f28071a;
            if (i10 == -3) {
                this.f28054c = null;
                fVar.onSeekFinished();
                return b(c2802j, j12, e10);
            }
            long j16 = c0311eA.f28072b;
            long j17 = c0311eA.f28073c;
            if (i10 == -2) {
                cVar.f28065d = j16;
                cVar.f28067f = j17;
                cVar.f28069h = c.a(cVar.f28063b, j16, cVar.f28066e, j17, cVar.f28068g, cVar.f28064c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long j18 = j17 - c2802j.f28092d;
                    if (j18 >= 0 && j18 <= 262144) {
                        c2802j.h((int) j18, false);
                    }
                    this.f28054c = null;
                    fVar.onSeekFinished();
                    return b(c2802j, j17, e10);
                }
                cVar.f28066e = j16;
                cVar.f28068g = j17;
                cVar.f28069h = c.a(cVar.f28063b, cVar.f28065d, j16, cVar.f28067f, j17, cVar.f28064c);
            }
        }
    }

    public final void c(long j10) {
        c cVar = this.f28054c;
        if (cVar == null || cVar.f28062a != j10) {
            a aVar = this.f28052a;
            this.f28054c = new c(j10, aVar.f28056a.timeUsToTargetTime(j10), aVar.f28058c, aVar.f28059d, aVar.f28060e, aVar.f28061f);
        }
    }

    /* JADX INFO: renamed from: Z3.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        C0311e a(C2802j c2802j, long j10) throws IOException;

        default void onSeekFinished() {
        }
    }

    /* JADX INFO: renamed from: Z3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // Z3.AbstractC2797e.d
        public final long timeUsToTargetTime(long j10) {
            return j10;
        }
    }
}
