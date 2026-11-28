package p521Z3;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0519d0;

/* JADX INFO: renamed from: Z3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8191e {

    /* JADX INFO: renamed from: a */
    public final a f28449a;

    /* JADX INFO: renamed from: b */
    public final f f28450b;

    /* JADX INFO: renamed from: c */
    public c f28451c;

    /* JADX INFO: renamed from: d */
    public final int f28452d;

    /* JADX INFO: renamed from: Z3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC8176F {

        /* JADX INFO: renamed from: a */
        public final d f28453a;

        /* JADX INFO: renamed from: b */
        public final long f28454b;

        /* JADX INFO: renamed from: c */
        public final long f28455c;

        /* JADX INFO: renamed from: d */
        public final long f28456d;

        /* JADX INFO: renamed from: e */
        public final long f28457e;

        /* JADX INFO: renamed from: f */
        public final long f28458f;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14) {
            this.f28453a = dVar;
            this.f28454b = j10;
            this.f28455c = j11;
            this.f28456d = j12;
            this.f28457e = j13;
            this.f28458f = j14;
        }

        @Override // p521Z3.InterfaceC8176F
        public final long getDurationUs() {
            return this.f28454b;
        }

        @Override // p521Z3.InterfaceC8176F
        public final InterfaceC8176F.a getSeekPoints(long j10) {
            C8177G c8177g = new C8177G(j10, c.m10720a(this.f28453a.timeUsToTargetTime(j10), 0L, this.f28455c, this.f28456d, this.f28457e, this.f28458f));
            return new InterfaceC8176F.a(c8177g, c8177g);
        }

        @Override // p521Z3.InterfaceC8176F
        public final boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: renamed from: Z3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f28459a;

        /* JADX INFO: renamed from: b */
        public final long f28460b;

        /* JADX INFO: renamed from: c */
        public final long f28461c;

        /* JADX INFO: renamed from: d */
        public long f28462d = 0;

        /* JADX INFO: renamed from: e */
        public long f28463e;

        /* JADX INFO: renamed from: f */
        public long f28464f;

        /* JADX INFO: renamed from: g */
        public long f28465g;

        /* JADX INFO: renamed from: h */
        public long f28466h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f28459a = j10;
            this.f28460b = j11;
            this.f28463e = j12;
            this.f28464f = j13;
            this.f28465g = j14;
            this.f28461c = j15;
            this.f28466h = m10720a(j11, 0L, j12, j13, j14, j15);
        }

        /* JADX INFO: renamed from: a */
        public static long m10720a(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return C0519d0.m997k(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }
    }

    /* JADX INFO: renamed from: Z3.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        long timeUsToTargetTime(long j10);
    }

    /* JADX INFO: renamed from: Z3.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f28467d = new e(-3, C16311C.TIME_UNSET, -1);

        /* JADX INFO: renamed from: a */
        public final int f28468a;

        /* JADX INFO: renamed from: b */
        public final long f28469b;

        /* JADX INFO: renamed from: c */
        public final long f28470c;

        public e(int i10, long j10, long j11) {
            this.f28468a = i10;
            this.f28469b = j10;
            this.f28470c = j11;
        }
    }

    public AbstractC8191e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, int i10) {
        this.f28450b = fVar;
        this.f28452d = i10;
        this.f28449a = new a(dVar, j10, j11, j12, j13, j14);
    }

    /* JADX INFO: renamed from: b */
    public static int m10717b(C8196j c8196j, long j10, C8175E c8175e) {
        if (j10 == c8196j.f28489d) {
            return 0;
        }
        c8175e.f28370a = j10;
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public final int m10718a(C8196j c8196j, C8175E c8175e) throws IOException {
        while (true) {
            c cVar = this.f28451c;
            cVar.getClass();
            long j10 = cVar.f28464f;
            long j11 = cVar.f28465g;
            long j12 = cVar.f28466h;
            long j13 = j11 - j10;
            long j14 = this.f28452d;
            f fVar = this.f28450b;
            if (j13 <= j14) {
                this.f28451c = null;
                fVar.onSeekFinished();
                return m10717b(c8196j, j10, c8175e);
            }
            long j15 = j12 - c8196j.f28489d;
            if (j15 < 0 || j15 > 262144) {
                return m10717b(c8196j, j12, c8175e);
            }
            c8196j.m10730h((int) j15, false);
            c8196j.f28491f = 0;
            e eVarMo2606a = fVar.mo2606a(c8196j, cVar.f28460b);
            int i10 = eVarMo2606a.f28468a;
            if (i10 == -3) {
                this.f28451c = null;
                fVar.onSeekFinished();
                return m10717b(c8196j, j12, c8175e);
            }
            long j16 = eVarMo2606a.f28469b;
            long j17 = eVarMo2606a.f28470c;
            if (i10 == -2) {
                cVar.f28462d = j16;
                cVar.f28464f = j17;
                cVar.f28466h = c.m10720a(cVar.f28460b, j16, cVar.f28463e, j17, cVar.f28465g, cVar.f28461c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long j18 = j17 - c8196j.f28489d;
                    if (j18 >= 0 && j18 <= 262144) {
                        c8196j.m10730h((int) j18, false);
                    }
                    this.f28451c = null;
                    fVar.onSeekFinished();
                    return m10717b(c8196j, j17, c8175e);
                }
                cVar.f28463e = j16;
                cVar.f28465g = j17;
                cVar.f28466h = c.m10720a(cVar.f28460b, cVar.f28462d, j16, cVar.f28464f, j17, cVar.f28461c);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10719c(long j10) {
        c cVar = this.f28451c;
        if (cVar == null || cVar.f28459a != j10) {
            a aVar = this.f28449a;
            this.f28451c = new c(j10, aVar.f28453a.timeUsToTargetTime(j10), aVar.f28455c, aVar.f28456d, aVar.f28457e, aVar.f28458f);
        }
    }

    /* JADX INFO: renamed from: Z3.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        /* JADX INFO: renamed from: a */
        e mo2606a(C8196j c8196j, long j10) throws IOException;

        default void onSeekFinished() {
        }
    }

    /* JADX INFO: renamed from: Z3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // p521Z3.AbstractC8191e.d
        public final long timeUsToTargetTime(long j10) {
            return j10;
        }
    }
}
