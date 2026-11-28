package p155H4;

import java.math.RoundingMode;
import p047C3.C0519d0;
import p521Z3.C8177G;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: H4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1898f implements InterfaceC8176F {

    /* JADX INFO: renamed from: a */
    public final C1896d f6177a;

    /* JADX INFO: renamed from: b */
    public final int f6178b;

    /* JADX INFO: renamed from: c */
    public final long f6179c;

    /* JADX INFO: renamed from: d */
    public final long f6180d;

    /* JADX INFO: renamed from: e */
    public final long f6181e;

    public C1898f(C1896d c1896d, int i10, long j10, long j11) {
        this.f6177a = c1896d;
        this.f6178b = i10;
        this.f6179c = j10;
        long j12 = (j11 - j10) / ((long) c1896d.f6170c);
        this.f6180d = j12;
        this.f6181e = m3203c(j12);
    }

    /* JADX INFO: renamed from: c */
    public final long m3203c(long j10) {
        long j11 = j10 * ((long) this.f6178b);
        long j12 = this.f6177a.f6169b;
        int i10 = C0519d0.f1713a;
        return C0519d0.m977V(j11, 1000000L, j12, RoundingMode.DOWN);
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f6181e;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        C1896d c1896d = this.f6177a;
        long j11 = (((long) c1896d.f6169b) * j10) / (((long) this.f6178b) * 1000000);
        long j12 = this.f6180d;
        long jM997k = C0519d0.m997k(j11, 0L, j12 - 1);
        long j13 = ((long) c1896d.f6170c) * jM997k;
        long j14 = this.f6179c;
        long jM3203c = m3203c(jM997k);
        C8177G c8177g = new C8177G(jM3203c, j13 + j14);
        if (jM3203c >= j10 || jM997k == j12 - 1) {
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        long j15 = jM997k + 1;
        return new InterfaceC8176F.a(c8177g, new C8177G(m3203c(j15), (((long) c1896d.f6170c) * j15) + j14));
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return true;
    }
}
