package p626ej;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: ej.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18316d {

    /* JADX INFO: renamed from: c */
    public int f58880c;

    /* JADX INFO: renamed from: e */
    public final InputStream f58882e;

    /* JADX INFO: renamed from: f */
    public int f58883f;

    /* JADX INFO: renamed from: i */
    public int f58886i;

    /* JADX INFO: renamed from: h */
    public int f58885h = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: a */
    public final byte[] f58878a = new byte[4096];

    /* JADX INFO: renamed from: b */
    public int f58879b = 0;

    /* JADX INFO: renamed from: d */
    public int f58881d = 0;

    /* JADX INFO: renamed from: g */
    public int f58884g = 0;

    public C18316d(InputStream inputStream) {
        this.f58882e = inputStream;
    }

    /* JADX INFO: renamed from: a */
    public final void m24356a(int i10) throws C18322j {
        if (this.f58883f != i10) {
            throw new C18322j("Protocol message end-group tag did not match expected tag.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m24357b() {
        int i10 = this.f58885h;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f58884g + this.f58881d);
    }

    /* JADX INFO: renamed from: c */
    public final void m24358c(int i10) {
        this.f58885h = i10;
        m24370o();
    }

    /* JADX INFO: renamed from: d */
    public final int m24359d(int i10) throws C18322j {
        if (i10 < 0) {
            throw new C18322j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f58884g + this.f58881d + i10;
        int i12 = this.f58885h;
        if (i11 > i12) {
            throw C18322j.m24430a();
        }
        this.f58885h = i11;
        m24370o();
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public final C18327o m24360e() throws IOException {
        int iM24366k = m24366k();
        int i10 = this.f58879b;
        int i11 = this.f58881d;
        if (iM24366k > i10 - i11 || iM24366k <= 0) {
            return iM24366k == 0 ? AbstractC18315c.f58871a : new C18327o(m24363h(iM24366k));
        }
        C18327o c18327o = AbstractC18315c.f58871a;
        byte[] bArr = new byte[iM24366k];
        System.arraycopy(this.f58878a, i11, bArr, 0, iM24366k);
        C18327o c18327o2 = new C18327o(bArr);
        this.f58881d += iM24366k;
        return c18327o2;
    }

    /* JADX INFO: renamed from: f */
    public final int m24361f() throws IOException {
        return m24366k();
    }

    /* JADX INFO: renamed from: g */
    public final <T extends InterfaceC18328p> T m24362g(InterfaceC18330r<T> interfaceC18330r, C18318f c18318f) throws IOException {
        int iM24366k = m24366k();
        if (this.f58886i >= 64) {
            throw new C18322j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iM24359d = m24359d(iM24366k);
        this.f58886i++;
        T tMo10460a = interfaceC18330r.mo10460a(this, c18318f);
        m24356a(0);
        this.f58886i--;
        m24358c(iM24359d);
        return tMo10460a;
    }

    /* JADX INFO: renamed from: h */
    public final byte[] m24363h(int i10) throws IOException {
        if (i10 <= 0) {
            if (i10 == 0) {
                return C18321i.f58916a;
            }
            throw new C18322j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f58884g;
        int i12 = this.f58881d;
        int i13 = i11 + i12 + i10;
        int i14 = this.f58885h;
        if (i13 > i14) {
            m24373r((i14 - i11) - i12);
            throw C18322j.m24430a();
        }
        byte[] bArr = this.f58878a;
        if (i10 < 4096) {
            byte[] bArr2 = new byte[i10];
            int i15 = this.f58879b - i12;
            System.arraycopy(bArr, i12, bArr2, 0, i15);
            this.f58881d = this.f58879b;
            int i16 = i10 - i15;
            if (i16 > 0) {
                m24371p(i16);
            }
            System.arraycopy(bArr, 0, bArr2, i15, i16);
            this.f58881d = i16;
            return bArr2;
        }
        int i17 = this.f58879b;
        this.f58884g = i11 + i17;
        this.f58881d = 0;
        this.f58879b = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr3 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.f58882e;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr3, i19, iMin - i19);
                if (i20 == -1) {
                    throw C18322j.m24430a();
                }
                this.f58884g += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i10];
        System.arraycopy(bArr, i12, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    /* JADX INFO: renamed from: i */
    public final int m24364i() throws IOException {
        int i10 = this.f58881d;
        if (this.f58879b - i10 < 4) {
            m24371p(4);
            i10 = this.f58881d;
        }
        this.f58881d = i10 + 4;
        byte[] bArr = this.f58878a;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: j */
    public final long m24365j() throws IOException {
        int i10 = this.f58881d;
        if (this.f58879b - i10 < 8) {
            m24371p(8);
            i10 = this.f58881d;
        }
        this.f58881d = i10 + 8;
        byte[] bArr = this.f58878a;
        return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: k */
    public final int m24366k() throws IOException {
        int i10;
        int i11 = this.f58881d;
        int i12 = this.f58879b;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f58878a;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f58881d = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b11 << 28))) ^ 266354560);
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f58881d = i14;
                return i10;
            }
        }
        return (int) m24368m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m24367l() throws IOException {
        long j10;
        long j11;
        long j12;
        int i10 = this.f58881d;
        int i11 = this.f58879b;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f58878a;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f58881d = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                long j13 = (bArr[i12] << 7) ^ b10;
                if (j13 >= 0) {
                    int i14 = i10 + 3;
                    long j14 = j13 ^ ((long) (bArr[i13] << 14));
                    if (j14 >= 0) {
                        j12 = 16256;
                    } else {
                        i13 = i10 + 4;
                        j13 = j14 ^ ((long) (bArr[i14] << 21));
                        if (j13 < 0) {
                            j11 = -2080896;
                        } else {
                            i14 = i10 + 5;
                            j14 = j13 ^ (((long) bArr[i13]) << 28);
                            if (j14 >= 0) {
                                j12 = 266354560;
                            } else {
                                i13 = i10 + 6;
                                j13 = j14 ^ (((long) bArr[i14]) << 35);
                                if (j13 >= 0) {
                                    i14 = i10 + 7;
                                    j14 = j13 ^ (((long) bArr[i13]) << 42);
                                    if (j14 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i13 = i10 + 8;
                                        j13 = j14 ^ (((long) bArr[i14]) << 49);
                                        if (j13 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            int i15 = i10 + 9;
                                            long j15 = (j13 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                            i13 = j15 < 0 ? i10 + 10 : i15;
                                            j10 = j15;
                                        }
                                    }
                                    this.f58881d = i13;
                                    return j10;
                                }
                                j11 = -34093383808L;
                            }
                        }
                    }
                    i13 = i14;
                    j10 = j12 ^ j14;
                    this.f58881d = i13;
                    return j10;
                }
                j11 = -128;
                j10 = j11 ^ j13;
                this.f58881d = i13;
                return j10;
            }
        }
        return m24368m();
    }

    /* JADX INFO: renamed from: m */
    public final long m24368m() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f58881d == this.f58879b) {
                m24371p(1);
            }
            int i11 = this.f58881d;
            this.f58881d = i11 + 1;
            byte b10 = this.f58878a[i11];
            j10 |= ((long) (b10 & 127)) << i10;
            if ((b10 & 128) == 0) {
                return j10;
            }
        }
        throw new C18322j("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: n */
    public final int m24369n() throws IOException {
        if (this.f58881d == this.f58879b && !m24374s(1)) {
            this.f58883f = 0;
            return 0;
        }
        int iM24366k = m24366k();
        this.f58883f = iM24366k;
        if ((iM24366k >>> 3) != 0) {
            return iM24366k;
        }
        throw new C18322j("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: o */
    public final void m24370o() {
        int i10 = this.f58879b + this.f58880c;
        this.f58879b = i10;
        int i11 = this.f58884g + i10;
        int i12 = this.f58885h;
        if (i11 <= i12) {
            this.f58880c = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f58880c = i13;
        this.f58879b = i10 - i13;
    }

    /* JADX INFO: renamed from: p */
    public final void m24371p(int i10) throws IOException {
        if (!m24374s(i10)) {
            throw C18322j.m24430a();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m24372q(int i10, C18317e c18317e) throws IOException {
        int iM24369n;
        int i11 = i10 & 7;
        if (i11 == 0) {
            long jM24367l = m24367l();
            c18317e.m24396v(i10);
            c18317e.m24397w(jM24367l);
            return true;
        }
        if (i11 == 1) {
            long jM24365j = m24365j();
            c18317e.m24396v(i10);
            c18317e.m24395u(jM24365j);
            return true;
        }
        if (i11 == 2) {
            C18327o c18327oM24360e = m24360e();
            c18317e.m24396v(i10);
            c18317e.m24396v(c18327oM24360e.size());
            c18317e.m24392r(c18327oM24360e);
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw new C18322j("Protocol message tag had invalid wire type.");
            }
            int iM24364i = m24364i();
            c18317e.m24396v(i10);
            c18317e.m24394t(iM24364i);
            return true;
        }
        c18317e.m24396v(i10);
        do {
            iM24369n = m24369n();
            if (iM24369n == 0) {
                break;
            }
        } while (m24372q(iM24369n, c18317e));
        int i12 = ((i10 >>> 3) << 3) | 4;
        m24356a(i12);
        c18317e.m24396v(i12);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final void m24373r(int i10) throws IOException {
        int i11 = this.f58879b;
        int i12 = this.f58881d;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f58881d = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new C18322j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f58884g;
        int i15 = i14 + i12 + i10;
        int i16 = this.f58885h;
        if (i15 > i16) {
            m24373r((i16 - i14) - i12);
            throw C18322j.m24430a();
        }
        this.f58881d = i11;
        m24371p(1);
        while (true) {
            int i17 = i10 - i13;
            int i18 = this.f58879b;
            if (i17 <= i18) {
                this.f58881d = i17;
                return;
            } else {
                i13 += i18;
                this.f58881d = i18;
                m24371p(1);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m24374s(int i10) throws IOException {
        InputStream inputStream;
        int i11 = this.f58881d;
        int i12 = i11 + i10;
        int i13 = this.f58879b;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f58884g + i11 + i10 <= this.f58885h && (inputStream = this.f58882e) != null) {
            byte[] bArr = this.f58878a;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f58884g += i11;
                this.f58879b -= i11;
                this.f58881d = 0;
            }
            int i14 = this.f58879b;
            int i15 = inputStream.read(bArr, i14, bArr.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i15);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i15 > 0) {
                this.f58879b += i15;
                if ((this.f58884g + i10) - 67108864 > 0) {
                    throw new C18322j("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                m24370o();
                if (this.f58879b >= i10) {
                    return true;
                }
                return m24374s(i10);
            }
        }
        return false;
    }
}
