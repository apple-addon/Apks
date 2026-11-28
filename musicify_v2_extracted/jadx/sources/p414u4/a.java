package p414u4;

import C3.d0;
import F3.m;
import Z3.C2802j;
import Z3.F;
import Z3.G;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f76417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f76418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f76419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f76420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f76422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f76423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f76424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f76425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f76426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f76427k;
    public long l;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0834a implements F {
        public C0834a() {
        }

        @Override // Z3.F
        public final long getDurationUs() {
            a aVar = a.this;
            return (aVar.f76422f * 1000000) / ((long) aVar.f76420d.f76461i);
        }

        @Override // Z3.F
        public final F.a getSeekPoints(long j10) {
            a aVar = a.this;
            BigInteger bigIntegerValueOf = BigInteger.valueOf((((long) aVar.f76420d.f76461i) * j10) / 1000000);
            long j11 = aVar.f76419c;
            long j12 = aVar.f76418b;
            G g10 = new G(j10, d0.k((bigIntegerValueOf.multiply(BigInteger.valueOf(j11 - j12)).divide(BigInteger.valueOf(aVar.f76422f)).longValue() + j12) - 30000, aVar.f76418b, j11 - 1));
            return new F.a(g10, g10);
        }

        @Override // Z3.F
        public final boolean isSeekable() {
            return true;
        }
    }

    public a(h hVar, long j10, long j11, long j12, long j13, boolean z10) {
        m.n(j10 >= 0 && j11 > j10);
        this.f76420d = hVar;
        this.f76418b = j10;
        this.f76419c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f76422f = j13;
            this.f76421e = 4;
        } else {
            this.f76421e = 0;
        }
        this.f76417a = new e();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // p414u4.f
    public final long a(C2802j c2802j) throws IOException {
        long j10;
        ?? r10;
        long j11;
        long j12;
        long jK;
        int i10 = this.f76421e;
        long j13 = this.f76419c;
        e eVar = this.f76417a;
        if (i10 == 0) {
            j10 = 0;
            long j14 = c2802j.f28092d;
            this.f76423g = j14;
            this.f76421e = 1;
            long j15 = j13 - 65307;
            if (j15 > j14) {
                return j15;
            }
            r10 = 0;
        } else if (i10 != 1) {
            if (i10 == 2) {
                j11 = 2;
                long j16 = this.f76425i;
                long j17 = this.f76426j;
                if (j16 == j17) {
                    jK = -1;
                    j12 = -1;
                } else {
                    long j18 = c2802j.f28092d;
                    if (eVar.b(c2802j, j17)) {
                        eVar.a(c2802j, false);
                        c2802j.f28094f = 0;
                        long j19 = this.f76424h;
                        long j20 = eVar.f76444b;
                        long j21 = j19 - j20;
                        int i11 = eVar.f76446d + eVar.f76447e;
                        if (0 > j21 || j21 >= 72000) {
                            if (j21 < 0) {
                                this.f76426j = j18;
                                this.l = j20;
                            } else {
                                this.f76425i = c2802j.f28092d + ((long) i11);
                                this.f76427k = j20;
                            }
                            long j22 = this.f76426j;
                            long j23 = this.f76425i;
                            if (j22 - j23 < 100000) {
                                this.f76426j = j23;
                                j12 = -1;
                                jK = j23;
                            } else {
                                j12 = -1;
                                jK = d0.k((((j22 - j23) * j21) / (this.l - this.f76427k)) + (c2802j.f28092d - (((long) i11) * (j21 <= 0 ? 2L : 1L))), j23, j22 - 1);
                            }
                        } else {
                            jK = -1;
                            j12 = -1;
                        }
                    } else {
                        jK = this.f76425i;
                        if (jK == j18) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j12 = -1;
                    }
                }
                if (jK != j12) {
                    return jK;
                }
                this.f76421e = 3;
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j12 = -1;
                eVar = eVar;
                j11 = 2;
            }
            long j24 = j12;
            while (true) {
                eVar.b(c2802j, j24);
                eVar.a(c2802j, false);
                if (eVar.f76444b > this.f76424h) {
                    c2802j.f28094f = 0;
                    this.f76421e = 4;
                    return -(this.f76427k + j11);
                }
                c2802j.h(eVar.f76446d + eVar.f76447e, false);
                this.f76425i = c2802j.f28092d;
                this.f76427k = eVar.f76444b;
                j24 = -1;
            }
        } else {
            j10 = 0;
            r10 = 0;
        }
        eVar.f76443a = r10;
        eVar.f76444b = j10;
        eVar.f76445c = r10;
        eVar.f76446d = r10;
        eVar.f76447e = r10;
        if (!eVar.b(c2802j, -1L)) {
            throw new EOFException();
        }
        eVar.a(c2802j, r10);
        c2802j.h(eVar.f76446d + eVar.f76447e, r10);
        long j25 = eVar.f76444b;
        while ((eVar.f76443a & 4) != 4 && eVar.b(c2802j, -1L) && c2802j.f28092d < j13 && eVar.a(c2802j, true)) {
            try {
                c2802j.h(eVar.f76446d + eVar.f76447e, false);
                j25 = eVar.f76444b;
            } catch (EOFException unused) {
            }
        }
        this.f76422f = j25;
        this.f76421e = 4;
        return this.f76423g;
    }

    @Override // p414u4.f
    public final F createSeekMap() {
        if (this.f76422f != 0) {
            return new C0834a();
        }
        return null;
    }

    @Override // p414u4.f
    public final void startSeek(long j10) {
        this.f76424h = d0.k(j10, 0L, this.f76422f - 1);
        this.f76421e = 2;
        this.f76425i = this.f76418b;
        this.f76426j = this.f76419c;
        this.f76427k = 0L;
        this.l = this.f76422f;
    }
}
