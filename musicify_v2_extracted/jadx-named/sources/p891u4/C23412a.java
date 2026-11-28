package p891u4;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p047C3.C0519d0;
import p112F3.C1255m;
import p521Z3.C8177G;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: u4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23412a implements InterfaceC23417f {

    /* JADX INFO: renamed from: a */
    public final C23416e f78163a;

    /* JADX INFO: renamed from: b */
    public final long f78164b;

    /* JADX INFO: renamed from: c */
    public final long f78165c;

    /* JADX INFO: renamed from: d */
    public final AbstractC23419h f78166d;

    /* JADX INFO: renamed from: e */
    public int f78167e;

    /* JADX INFO: renamed from: f */
    public long f78168f;

    /* JADX INFO: renamed from: g */
    public long f78169g;

    /* JADX INFO: renamed from: h */
    public long f78170h;

    /* JADX INFO: renamed from: i */
    public long f78171i;

    /* JADX INFO: renamed from: j */
    public long f78172j;

    /* JADX INFO: renamed from: k */
    public long f78173k;

    /* JADX INFO: renamed from: l */
    public long f78174l;

    /* JADX INFO: renamed from: u4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC8176F {
        public a() {
        }

        @Override // p521Z3.InterfaceC8176F
        public final long getDurationUs() {
            C23412a c23412a = C23412a.this;
            return (c23412a.f78168f * 1000000) / ((long) c23412a.f78166d.f78208i);
        }

        @Override // p521Z3.InterfaceC8176F
        public final InterfaceC8176F.a getSeekPoints(long j10) {
            C23412a c23412a = C23412a.this;
            BigInteger bigIntegerValueOf = BigInteger.valueOf((((long) c23412a.f78166d.f78208i) * j10) / 1000000);
            long j11 = c23412a.f78165c;
            long j12 = c23412a.f78164b;
            C8177G c8177g = new C8177G(j10, C0519d0.m997k((bigIntegerValueOf.multiply(BigInteger.valueOf(j11 - j12)).divide(BigInteger.valueOf(c23412a.f78168f)).longValue() + j12) - 30000, c23412a.f78164b, j11 - 1));
            return new InterfaceC8176F.a(c8177g, c8177g);
        }

        @Override // p521Z3.InterfaceC8176F
        public final boolean isSeekable() {
            return true;
        }
    }

    public C23412a(AbstractC23419h abstractC23419h, long j10, long j11, long j12, long j13, boolean z10) {
        C1255m.m2200n(j10 >= 0 && j11 > j10);
        this.f78166d = abstractC23419h;
        this.f78164b = j10;
        this.f78165c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f78168f = j13;
            this.f78167e = 4;
        } else {
            this.f78167e = 0;
        }
        this.f78163a = new C23416e();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // p891u4.InterfaceC23417f
    /* JADX INFO: renamed from: a */
    public final long mo29702a(C8196j c8196j) throws IOException {
        long j10;
        ?? r10;
        long j11;
        long j12;
        long jM997k;
        int i10 = this.f78167e;
        long j13 = this.f78165c;
        C23416e c23416e = this.f78163a;
        if (i10 == 0) {
            j10 = 0;
            long j14 = c8196j.f28489d;
            this.f78169g = j14;
            this.f78167e = 1;
            long j15 = j13 - 65307;
            if (j15 > j14) {
                return j15;
            }
            r10 = 0;
        } else if (i10 != 1) {
            if (i10 == 2) {
                j11 = 2;
                long j16 = this.f78171i;
                long j17 = this.f78172j;
                if (j16 == j17) {
                    jM997k = -1;
                    j12 = -1;
                } else {
                    long j18 = c8196j.f28489d;
                    if (c23416e.m29710b(c8196j, j17)) {
                        c23416e.m29709a(c8196j, false);
                        c8196j.f28491f = 0;
                        long j19 = this.f78170h;
                        long j20 = c23416e.f78191b;
                        long j21 = j19 - j20;
                        int i11 = c23416e.f78193d + c23416e.f78194e;
                        if (0 > j21 || j21 >= 72000) {
                            if (j21 < 0) {
                                this.f78172j = j18;
                                this.f78174l = j20;
                            } else {
                                this.f78171i = c8196j.f28489d + ((long) i11);
                                this.f78173k = j20;
                            }
                            long j22 = this.f78172j;
                            long j23 = this.f78171i;
                            if (j22 - j23 < 100000) {
                                this.f78172j = j23;
                                j12 = -1;
                                jM997k = j23;
                            } else {
                                j12 = -1;
                                jM997k = C0519d0.m997k((((j22 - j23) * j21) / (this.f78174l - this.f78173k)) + (c8196j.f28489d - (((long) i11) * (j21 <= 0 ? 2L : 1L))), j23, j22 - 1);
                            }
                        } else {
                            jM997k = -1;
                            j12 = -1;
                        }
                    } else {
                        jM997k = this.f78171i;
                        if (jM997k == j18) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j12 = -1;
                    }
                }
                if (jM997k != j12) {
                    return jM997k;
                }
                this.f78167e = 3;
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j12 = -1;
                c23416e = c23416e;
                j11 = 2;
            }
            long j24 = j12;
            while (true) {
                c23416e.m29710b(c8196j, j24);
                c23416e.m29709a(c8196j, false);
                if (c23416e.f78191b > this.f78170h) {
                    c8196j.f28491f = 0;
                    this.f78167e = 4;
                    return -(this.f78173k + j11);
                }
                c8196j.m10730h(c23416e.f78193d + c23416e.f78194e, false);
                this.f78171i = c8196j.f28489d;
                this.f78173k = c23416e.f78191b;
                j24 = -1;
            }
        } else {
            j10 = 0;
            r10 = 0;
        }
        c23416e.f78190a = r10;
        c23416e.f78191b = j10;
        c23416e.f78192c = r10;
        c23416e.f78193d = r10;
        c23416e.f78194e = r10;
        if (!c23416e.m29710b(c8196j, -1L)) {
            throw new EOFException();
        }
        c23416e.m29709a(c8196j, r10);
        c8196j.m10730h(c23416e.f78193d + c23416e.f78194e, r10);
        long j25 = c23416e.f78191b;
        while ((c23416e.f78190a & 4) != 4 && c23416e.m29710b(c8196j, -1L) && c8196j.f28489d < j13 && c23416e.m29709a(c8196j, true)) {
            try {
                c8196j.m10730h(c23416e.f78193d + c23416e.f78194e, false);
                j25 = c23416e.f78191b;
            } catch (EOFException unused) {
            }
        }
        this.f78168f = j25;
        this.f78167e = 4;
        return this.f78169g;
    }

    @Override // p891u4.InterfaceC23417f
    public final InterfaceC8176F createSeekMap() {
        if (this.f78168f != 0) {
            return new a();
        }
        return null;
    }

    @Override // p891u4.InterfaceC23417f
    public final void startSeek(long j10) {
        this.f78170h = C0519d0.m997k(j10, 0L, this.f78168f - 1);
        this.f78167e = 2;
        this.f78171i = this.f78164b;
        this.f78172j = this.f78165c;
        this.f78173k = 0L;
        this.f78174l = this.f78168f;
    }
}
