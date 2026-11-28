package p939wk;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p000A.C0004e;
import p047C3.C0496J;
import p088E0.C0938x;
import p118F9.C1357c;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p195J3.C2495e;
import p195J3.C2521r;
import p961xk.C25207a;
import p961xk.C25208b;

/* JADX INFO: renamed from: wk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24742f implements InterfaceC24744h, InterfaceC24743g, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    public C24729D f84258a;

    /* JADX INFO: renamed from: b */
    public long f84259b;

    /* JADX INFO: renamed from: A0 */
    public final void m30782A0(long j10) {
        if (j10 == 0) {
            m30804o0(48);
            return;
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C24729D c24729dM30789S = m30789S(i10);
        int i11 = c24729dM30789S.f84226c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            c24729dM30789S.f84224a[i12] = C25207a.f86001a[(int) (15 & j10)];
            j10 >>>= 4;
        }
        c24729dM30789S.f84226c += i10;
        this.f84259b += (long) i10;
    }

    /* JADX INFO: renamed from: C */
    public final void m30783C(long j10) throws EOFException {
        while (j10 > 0) {
            C24729D c24729d = this.f84258a;
            if (c24729d == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, c24729d.f84226c - c24729d.f84225b);
            long j11 = iMin;
            this.f84259b -= j11;
            j10 -= j11;
            int i10 = c24729d.f84225b + iMin;
            c24729d.f84225b = i10;
            if (i10 == c24729d.f84226c) {
                this.f84258a = c24729d.m30749a();
                C24730E.m30753a(c24729d);
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m30784D0(int i10) {
        C24729D c24729dM30789S = m30789S(4);
        int i11 = c24729dM30789S.f84226c;
        byte[] bArr = c24729dM30789S.f84224a;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        c24729dM30789S.f84226c = i11 + 4;
        this.f84259b += 4;
    }

    /* JADX INFO: renamed from: G */
    public final C24745i m30785G(int i10) {
        if (i10 == 0) {
            return C24745i.f84261d;
        }
        C0938x.m1638l(this.f84259b, 0L, i10);
        C24729D c24729d = this.f84258a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            C19981l.m26522d(c24729d);
            int i14 = c24729d.f84226c;
            int i15 = c24729d.f84225b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            c24729d = c24729d.f84229f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        C24729D c24729d2 = this.f84258a;
        int i16 = 0;
        while (i11 < i10) {
            C19981l.m26522d(c24729d2);
            bArr[i16] = c24729d2.f84224a;
            i11 += c24729d2.f84226c - c24729d2.f84225b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = c24729d2.f84225b;
            c24729d2.f84227d = true;
            i16++;
            c24729d2 = c24729d2.f84229f;
        }
        return new C24731F(bArr, iArr);
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: K0 */
    public final InputStream mo30729K0() {
        return new a();
    }

    /* JADX INFO: renamed from: L0 */
    public final void m30786L0(int i10, int i11, String string) {
        char cCharAt;
        C19981l.m26525g(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "beginIndex < 0: ").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(C2521r.m4025d(i11, i10, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i11 > string.length()) {
            StringBuilder sbM3981c = C2495e.m3981c(i11, "endIndex > string.length: ", " > ");
            sbM3981c.append(string.length());
            throw new IllegalArgumentException(sbM3981c.toString().toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                C24729D c24729dM30789S = m30789S(1);
                int i12 = c24729dM30789S.f84226c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                byte[] bArr = c24729dM30789S.f84224a;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = c24729dM30789S.f84226c;
                int i15 = (i12 + i10) - i14;
                c24729dM30789S.f84226c = i14 + i15;
                this.f84259b += (long) i15;
            } else {
                if (cCharAt2 < 2048) {
                    C24729D c24729dM30789S2 = m30789S(2);
                    int i16 = c24729dM30789S2.f84226c;
                    byte[] bArr2 = c24729dM30789S2.f84224a;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c24729dM30789S2.f84226c = i16 + 2;
                    this.f84259b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C24729D c24729dM30789S3 = m30789S(3);
                    int i17 = c24729dM30789S3.f84226c;
                    byte[] bArr3 = c24729dM30789S3.f84224a;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c24729dM30789S3.f84226c = i17 + 3;
                    this.f84259b += 3;
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m30804o0(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        C24729D c24729dM30789S4 = m30789S(4);
                        int i20 = c24729dM30789S4.f84226c;
                        byte[] bArr4 = c24729dM30789S4.f84224a;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        c24729dM30789S4.f84226c = i20 + 4;
                        this.f84259b += 4;
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m30787M0(String string) {
        C19981l.m26525g(string, "string");
        m30786L0(0, string.length(), string);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m30788N0(int i10) {
        String strM2976u;
        int i11 = 0;
        if (i10 < 128) {
            m30804o0(i10);
            return;
        }
        if (i10 < 2048) {
            C24729D c24729dM30789S = m30789S(2);
            int i12 = c24729dM30789S.f84226c;
            byte[] bArr = c24729dM30789S.f84224a;
            bArr[i12] = (byte) ((i10 >> 6) | 192);
            bArr[1 + i12] = (byte) ((i10 & 63) | 128);
            c24729dM30789S.f84226c = i12 + 2;
            this.f84259b += 2;
            return;
        }
        if (55296 <= i10 && i10 < 57344) {
            m30804o0(63);
            return;
        }
        if (i10 < 65536) {
            C24729D c24729dM30789S2 = m30789S(3);
            int i13 = c24729dM30789S2.f84226c;
            byte[] bArr2 = c24729dM30789S2.f84224a;
            bArr2[i13] = (byte) ((i10 >> 12) | 224);
            bArr2[1 + i13] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[2 + i13] = (byte) ((i10 & 63) | 128);
            c24729dM30789S2.f84226c = i13 + 3;
            this.f84259b += 3;
            return;
        }
        if (i10 <= 1114111) {
            C24729D c24729dM30789S3 = m30789S(4);
            int i14 = c24729dM30789S3.f84226c;
            byte[] bArr3 = c24729dM30789S3.f84224a;
            bArr3[i14] = (byte) ((i10 >> 18) | 240);
            bArr3[1 + i14] = (byte) (((i10 >> 12) & 63) | 128);
            bArr3[2 + i14] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[3 + i14] = (byte) ((i10 & 63) | 128);
            c24729dM30789S3.f84226c = i14 + 4;
            this.f84259b += 4;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected code point: 0x");
        if (i10 != 0) {
            char[] cArr = C25208b.f86002a;
            char[] cArr2 = {cArr[(i10 >> 28) & 15], cArr[(i10 >> 24) & 15], cArr[(i10 >> 20) & 15], cArr[(i10 >> 16) & 15], cArr[(i10 >> 12) & 15], cArr[(i10 >> 8) & 15], cArr[(i10 >> 4) & 15], cArr[i10 & 15]};
            while (i11 < 8 && cArr2[i11] == '0') {
                i11++;
            }
            strM2976u = C1732w.m2976u(cArr2, i11, 8);
        } else {
            strM2976u = "0";
        }
        sb2.append(strM2976u);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: P */
    public final /* bridge */ /* synthetic */ InterfaceC24743g mo30720P(String str) {
        m30787M0(str);
        return this;
    }

    /* JADX INFO: renamed from: S */
    public final C24729D m30789S(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C24729D c24729d = this.f84258a;
        if (c24729d == null) {
            C24729D c24729dM30754b = C24730E.m30754b();
            this.f84258a = c24729dM30754b;
            c24729dM30754b.f84230g = c24729dM30754b;
            c24729dM30754b.f84229f = c24729dM30754b;
            return c24729dM30754b;
        }
        C24729D c24729d2 = c24729d.f84230g;
        C19981l.m26522d(c24729d2);
        if (c24729d2.f84226c + i10 <= 8192 && c24729d2.f84228e) {
            return c24729d2;
        }
        C24729D c24729dM30754b2 = C24730E.m30754b();
        c24729d2.m30750b(c24729dM30754b2);
        return c24729dM30754b2;
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: T */
    public final long mo30730T(InterfaceC24743g interfaceC24743g) throws IOException {
        long j10 = this.f84259b;
        if (j10 > 0) {
            interfaceC24743g.mo10959a0(this, j10);
        }
        return j10;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: W */
    public final InterfaceC24743g mo30721W(byte[] source) {
        C19981l.m26525g(source, "source");
        m30793c0(source.length, source);
        return this;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: X */
    public final /* bridge */ /* synthetic */ InterfaceC24743g mo30722X(C24745i c24745i) {
        m30794e0(c24745i);
        return this;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: Z */
    public final /* bridge */ /* synthetic */ InterfaceC24743g mo30723Z(long j10) {
        m30809v0(j10);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m30790a() throws EOFException {
        m30783C(this.f84259b);
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public final void mo10959a0(C24742f source, long j10) {
        C24729D c24729dM30754b;
        C19981l.m26525g(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        C0938x.m1638l(source.f84259b, 0L, j10);
        while (j10 > 0) {
            C24729D c24729d = source.f84258a;
            C19981l.m26522d(c24729d);
            int i10 = c24729d.f84226c;
            C24729D c24729d2 = source.f84258a;
            C19981l.m26522d(c24729d2);
            long j11 = i10 - c24729d2.f84225b;
            int i11 = 0;
            if (j10 < j11) {
                C24729D c24729d3 = this.f84258a;
                C24729D c24729d4 = c24729d3 != null ? c24729d3.f84230g : null;
                if (c24729d4 != null && c24729d4.f84228e) {
                    if ((((long) c24729d4.f84226c) + j10) - ((long) (c24729d4.f84227d ? 0 : c24729d4.f84225b)) <= 8192) {
                        C24729D c24729d5 = source.f84258a;
                        C19981l.m26522d(c24729d5);
                        c24729d5.m30752d(c24729d4, (int) j10);
                        source.f84259b -= j10;
                        this.f84259b += j10;
                        return;
                    }
                }
                C24729D c24729d6 = source.f84258a;
                C19981l.m26522d(c24729d6);
                int i12 = (int) j10;
                if (i12 <= 0 || i12 > c24729d6.f84226c - c24729d6.f84225b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i12 >= 1024) {
                    c24729dM30754b = c24729d6.m30751c();
                } else {
                    c24729dM30754b = C24730E.m30754b();
                    int i13 = c24729d6.f84225b;
                    C20236f0.m26726h(0, c24729d6.f84224a, i13, c24729dM30754b.f84224a, i13 + i12);
                }
                c24729dM30754b.f84226c = c24729dM30754b.f84225b + i12;
                c24729d6.f84225b += i12;
                C24729D c24729d7 = c24729d6.f84230g;
                C19981l.m26522d(c24729d7);
                c24729d7.m30750b(c24729dM30754b);
                source.f84258a = c24729dM30754b;
            }
            C24729D c24729d8 = source.f84258a;
            C19981l.m26522d(c24729d8);
            long j12 = c24729d8.f84226c - c24729d8.f84225b;
            source.f84258a = c24729d8.m30749a();
            C24729D c24729d9 = this.f84258a;
            if (c24729d9 == null) {
                this.f84258a = c24729d8;
                c24729d8.f84230g = c24729d8;
                c24729d8.f84229f = c24729d8;
            } else {
                C24729D c24729d10 = c24729d9.f84230g;
                C19981l.m26522d(c24729d10);
                c24729d10.m30750b(c24729d8);
                C24729D c24729d11 = c24729d8.f84230g;
                if (c24729d11 == c24729d8) {
                    throw new IllegalStateException("cannot compact");
                }
                C19981l.m26522d(c24729d11);
                if (c24729d11.f84228e) {
                    int i14 = c24729d8.f84226c - c24729d8.f84225b;
                    C24729D c24729d12 = c24729d8.f84230g;
                    C19981l.m26522d(c24729d12);
                    int i15 = 8192 - c24729d12.f84226c;
                    C24729D c24729d13 = c24729d8.f84230g;
                    C19981l.m26522d(c24729d13);
                    if (!c24729d13.f84227d) {
                        C24729D c24729d14 = c24729d8.f84230g;
                        C19981l.m26522d(c24729d14);
                        i11 = c24729d14.f84225b;
                    }
                    if (i14 <= i15 + i11) {
                        C24729D c24729d15 = c24729d8.f84230g;
                        C19981l.m26522d(c24729d15);
                        c24729d8.m30752d(c24729d15, i14);
                        c24729d8.m30749a();
                        C24730E.m30753a(c24729d8);
                    }
                }
            }
            source.f84259b -= j12;
            this.f84259b += j12;
            j10 -= j12;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m30791b() {
        long j10 = this.f84259b;
        if (j10 == 0) {
            return 0L;
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        C24729D c24729d2 = c24729d.f84230g;
        C19981l.m26522d(c24729d2);
        int i10 = c24729d2.f84226c;
        return (i10 >= 8192 || !c24729d2.f84228e) ? j10 : j10 - ((long) (i10 - c24729d2.f84225b));
    }

    /* JADX INFO: renamed from: c */
    public final void m30792c(C24742f out, long j10, long j11) {
        C19981l.m26525g(out, "out");
        long j12 = j10;
        C0938x.m1638l(this.f84259b, j12, j11);
        if (j11 == 0) {
            return;
        }
        out.f84259b += j11;
        C24729D c24729d = this.f84258a;
        while (true) {
            C19981l.m26522d(c24729d);
            long j13 = c24729d.f84226c - c24729d.f84225b;
            if (j12 < j13) {
                break;
            }
            j12 -= j13;
            c24729d = c24729d.f84229f;
        }
        long j14 = j11;
        while (j14 > 0) {
            C19981l.m26522d(c24729d);
            C24729D c24729dM30751c = c24729d.m30751c();
            int i10 = c24729dM30751c.f84225b + ((int) j12);
            c24729dM30751c.f84225b = i10;
            c24729dM30751c.f84226c = Math.min(i10 + ((int) j14), c24729dM30751c.f84226c);
            C24729D c24729d2 = out.f84258a;
            if (c24729d2 == null) {
                c24729dM30751c.f84230g = c24729dM30751c;
                c24729dM30751c.f84229f = c24729dM30751c;
                out.f84258a = c24729dM30751c;
            } else {
                C24729D c24729d3 = c24729d2.f84230g;
                C19981l.m26522d(c24729d3);
                c24729d3.m30750b(c24729dM30751c);
            }
            j14 -= (long) (c24729dM30751c.f84226c - c24729dM30751c.f84225b);
            c24729d = c24729d.f84229f;
            j12 = 0;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m30793c0(int i10, byte[] source) {
        C19981l.m26525g(source, "source");
        int i11 = 0;
        long j10 = i10;
        C0938x.m1638l(source.length, 0, j10);
        while (i11 < i10) {
            C24729D c24729dM30789S = m30789S(1);
            int iMin = Math.min(i10 - i11, 8192 - c24729dM30789S.f84226c);
            int i12 = i11 + iMin;
            C20236f0.m26726h(c24729dM30789S.f84226c, source, i11, c24729dM30789S.f84224a, i12);
            c24729dM30789S.f84226c += iMin;
            i11 = i12;
        }
        this.f84259b += j10;
    }

    public final Object clone() {
        C24742f c24742f = new C24742f();
        if (this.f84259b == 0) {
            return c24742f;
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        C24729D c24729dM30751c = c24729d.m30751c();
        c24742f.f84258a = c24729dM30751c;
        c24729dM30751c.f84230g = c24729dM30751c;
        c24729dM30751c.f84229f = c24729dM30751c;
        for (C24729D c24729d2 = c24729d.f84229f; c24729d2 != c24729d; c24729d2 = c24729d2.f84229f) {
            C24729D c24729d3 = c24729dM30751c.f84230g;
            C19981l.m26522d(c24729d3);
            C19981l.m26522d(c24729d2);
            c24729d3.m30750b(c24729d2.m30751c());
        }
        c24742f.f84259b = this.f84259b;
        return c24742f;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m30794e0(C24745i byteString) {
        C19981l.m26525g(byteString, "byteString");
        byteString.mo30755B(this, byteString.mo30760n());
    }

    public final boolean equals(Object obj) {
        boolean z10 = true;
        if (this == obj) {
            return true;
        }
        boolean z11 = false;
        if (!(obj instanceof C24742f)) {
            return false;
        }
        long j10 = this.f84259b;
        C24742f c24742f = (C24742f) obj;
        if (j10 != c24742f.f84259b) {
            return false;
        }
        if (j10 == 0) {
            return true;
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        C24729D c24729d2 = c24742f.f84258a;
        C19981l.m26522d(c24729d2);
        int i10 = c24729d.f84225b;
        int i11 = c24729d2.f84225b;
        long j11 = 0;
        while (j11 < this.f84259b) {
            long jMin = Math.min(c24729d.f84226c - i10, c24729d2.f84226c - i11);
            long j12 = 0;
            while (j12 < jMin) {
                int i12 = i10 + 1;
                boolean z12 = z10;
                byte b10 = c24729d.f84224a[i10];
                int i13 = i11 + 1;
                boolean z13 = z11;
                if (b10 != c24729d2.f84224a[i11]) {
                    return z13;
                }
                j12++;
                i11 = i13;
                i10 = i12;
                z10 = z12;
                z11 = z13;
            }
            boolean z14 = z10;
            boolean z15 = z11;
            if (i10 == c24729d.f84226c) {
                C24729D c24729d3 = c24729d.f84229f;
                C19981l.m26522d(c24729d3);
                i10 = c24729d3.f84225b;
                c24729d = c24729d3;
            }
            if (i11 == c24729d2.f84226c) {
                c24729d2 = c24729d2.f84229f;
                C19981l.m26522d(c24729d2);
                i11 = c24729d2.f84225b;
            }
            j11 += jMin;
            z10 = z14;
            z11 = z15;
        }
        return z10;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m30795f0(InterfaceC24734I source) throws IOException {
        C19981l.m26525g(source, "source");
        while (source.mo395m0(this, 8192L) != -1) {
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m30796h() {
        return this.f84259b == 0;
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: h0 */
    public final byte[] mo30736h0() {
        return m30802n(this.f84259b);
    }

    public final int hashCode() {
        C24729D c24729d = this.f84258a;
        if (c24729d == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = c24729d.f84226c;
            for (int i12 = c24729d.f84225b; i12 < i11; i12++) {
                i10 = (i10 * 31) + c24729d.f84224a[i12];
            }
            c24729d = c24729d.f84229f;
            C19981l.m26522d(c24729d);
        } while (c24729d != this.f84258a);
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final byte m30797i(long j10) {
        C0938x.m1638l(this.f84259b, j10, 1L);
        C24729D c24729d = this.f84258a;
        if (c24729d == null) {
            C19981l.m26522d(null);
            throw null;
        }
        long j11 = this.f84259b;
        if (j11 - j10 < j10) {
            while (j11 > j10) {
                c24729d = c24729d.f84230g;
                C19981l.m26522d(c24729d);
                j11 -= (long) (c24729d.f84226c - c24729d.f84225b);
            }
            return c24729d.f84224a[(int) ((((long) c24729d.f84225b) + j10) - j11)];
        }
        long j12 = 0;
        while (true) {
            int i10 = c24729d.f84226c;
            int i11 = c24729d.f84225b;
            long j13 = ((long) (i10 - i11)) + j12;
            if (j13 > j10) {
                return c24729d.f84224a[(int) ((((long) i11) + j10) - j12)];
            }
            c24729d = c24729d.f84229f;
            C19981l.m26522d(c24729d);
            j12 = j13;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final long m30798j(C24745i targetBytes) {
        int i10;
        int i11;
        C19981l.m26525g(targetBytes, "targetBytes");
        C24729D c24729d = this.f84258a;
        if (c24729d == null) {
            return -1L;
        }
        long j10 = this.f84259b;
        long j11 = 0;
        if (j10 < 0) {
            while (j10 > 0) {
                c24729d = c24729d.f84230g;
                C19981l.m26522d(c24729d);
                j10 -= (long) (c24729d.f84226c - c24729d.f84225b);
            }
            byte[] bArr = targetBytes.f84262a;
            if (bArr.length == 2) {
                byte b10 = bArr[0];
                byte b11 = bArr[1];
                while (j10 < this.f84259b) {
                    i10 = (int) ((((long) c24729d.f84225b) + j11) - j10);
                    int i12 = c24729d.f84226c;
                    while (true) {
                        if (i10 >= i12) {
                            j11 = ((long) (c24729d.f84226c - c24729d.f84225b)) + j10;
                            c24729d = c24729d.f84229f;
                            C19981l.m26522d(c24729d);
                            j10 = j11;
                        } else {
                            byte b12 = c24729d.f84224a[i10];
                            if (b12 == b10 || b12 == b11) {
                                i11 = c24729d.f84225b;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j10 < this.f84259b) {
                i10 = (int) ((((long) c24729d.f84225b) + j11) - j10);
                int i13 = c24729d.f84226c;
                while (true) {
                    if (i10 < i13) {
                        byte b13 = c24729d.f84224a[i10];
                        int length = bArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                i10++;
                            } else if (b13 == bArr[i14]) {
                                i11 = c24729d.f84225b;
                            } else {
                                i14++;
                            }
                        }
                    } else {
                        j11 = ((long) (c24729d.f84226c - c24729d.f84225b)) + j10;
                        c24729d = c24729d.f84229f;
                        C19981l.m26522d(c24729d);
                        j10 = j11;
                    }
                }
            }
            return -1L;
        }
        j10 = 0;
        while (true) {
            long j12 = ((long) (c24729d.f84226c - c24729d.f84225b)) + j10;
            if (j12 > 0) {
                break;
            }
            c24729d = c24729d.f84229f;
            C19981l.m26522d(c24729d);
            j10 = j12;
        }
        byte[] bArr2 = targetBytes.f84262a;
        if (bArr2.length == 2) {
            byte b14 = bArr2[0];
            byte b15 = bArr2[1];
            while (j10 < this.f84259b) {
                i10 = (int) ((((long) c24729d.f84225b) + j11) - j10);
                int i15 = c24729d.f84226c;
                while (true) {
                    if (i10 >= i15) {
                        j11 = ((long) (c24729d.f84226c - c24729d.f84225b)) + j10;
                        c24729d = c24729d.f84229f;
                        C19981l.m26522d(c24729d);
                        j10 = j11;
                    } else {
                        byte b16 = c24729d.f84224a[i10];
                        if (b16 == b14 || b16 == b15) {
                            i11 = c24729d.f84225b;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j10 < this.f84259b) {
            i10 = (int) ((((long) c24729d.f84225b) + j11) - j10);
            int i16 = c24729d.f84226c;
            while (true) {
                if (i10 < i16) {
                    byte b17 = c24729d.f84224a[i10];
                    int length2 = bArr2.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length2) {
                            i10++;
                        } else if (b17 == bArr2[i17]) {
                            i11 = c24729d.f84225b;
                        } else {
                            i17++;
                        }
                    }
                } else {
                    j11 = ((long) (c24729d.f84226c - c24729d.f84225b)) + j10;
                    c24729d = c24729d.f84229f;
                    C19981l.m26522d(c24729d);
                    j10 = j11;
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + j10;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m30799k(C24745i bytes) {
        C19981l.m26525g(bytes, "bytes");
        byte[] bArr = bytes.f84262a;
        int length = bArr.length;
        if (length >= 0 && this.f84259b >= length && bArr.length >= length) {
            for (int i10 = 0; i10 < length; i10++) {
                if (m30797i(i10) == bytes.f84262a[i10]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: k0 */
    public final /* bridge */ /* synthetic */ InterfaceC24743g mo30727k0(int i10) {
        m30804o0(i10);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final int m30800l(byte[] bArr, int i10, int i11) {
        C0938x.m1638l(bArr.length, i10, i11);
        C24729D c24729d = this.f84258a;
        if (c24729d == null) {
            return -1;
        }
        int iMin = Math.min(i11, c24729d.f84226c - c24729d.f84225b);
        int i12 = c24729d.f84225b;
        C20236f0.m26726h(i10, c24729d.f84224a, i12, bArr, i12 + iMin);
        int i13 = c24729d.f84225b + iMin;
        c24729d.f84225b = i13;
        this.f84259b -= (long) iMin;
        if (i13 == c24729d.f84226c) {
            this.f84258a = c24729d.m30749a();
            C24730E.m30753a(c24729d);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: m */
    public final byte m30801m() throws EOFException {
        if (this.f84259b == 0) {
            throw new EOFException();
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        int i10 = c24729d.f84225b;
        int i11 = c24729d.f84226c;
        int i12 = i10 + 1;
        byte b10 = c24729d.f84224a[i10];
        this.f84259b--;
        if (i12 != i11) {
            c24729d.f84225b = i12;
            return b10;
        }
        this.f84258a = c24729d.m30749a();
        C24730E.m30753a(c24729d);
        return b10;
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) {
        C19981l.m26525g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
        }
        long j11 = this.f84259b;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        sink.mo10959a0(this, j10);
        return j10;
    }

    /* JADX INFO: renamed from: n */
    public final byte[] m30802n(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount: ").toString());
        }
        if (this.f84259b < j10) {
            throw new EOFException();
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int iM30800l = m30800l(bArr, i11, i10 - i11);
            if (iM30800l == -1) {
                throw new EOFException();
            }
            i11 += iM30800l;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: o */
    public final C24745i m30803o(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount: ").toString());
        }
        if (this.f84259b < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new C24745i(m30802n(j10));
        }
        C24745i c24745iM30785G = m30785G((int) j10);
        m30783C(j10);
        return c24745iM30785G;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m30804o0(int i10) {
        C24729D c24729dM30789S = m30789S(1);
        int i11 = c24729dM30789S.f84226c;
        c24729dM30789S.f84226c = i11 + 1;
        c24729dM30789S.f84224a[i11] = (byte) i10;
        this.f84259b++;
    }

    /* JADX INFO: renamed from: p */
    public final long m30805p() throws EOFException {
        byte b10;
        int i10;
        byte b11;
        byte b12 = 48;
        long j10 = 0;
        if (this.f84259b == 0) {
            throw new EOFException();
        }
        long j11 = -7;
        long j12 = 0;
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        loop0: while (true) {
            C24729D c24729d = this.f84258a;
            C19981l.m26522d(c24729d);
            int i12 = c24729d.f84225b;
            int i13 = c24729d.f84226c;
            while (true) {
                if (i12 >= i13) {
                    b10 = b12;
                    j10 = j10;
                    i10 = 1;
                    break;
                }
                i10 = 1;
                b11 = c24729d.f84224a[i12];
                b10 = b12;
                if (b11 < b12 || b11 > 57) {
                    j10 = j10;
                    if (b11 != 45 || i11 != 0) {
                        z11 = true;
                        break;
                    }
                    j11--;
                    z10 = true;
                } else {
                    int i14 = 48 - b11;
                    if (j12 < -922337203685477580L || (j12 == -922337203685477580L && i14 < j11)) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i14);
                }
                i12++;
                i11++;
                b12 = b10;
                j10 = j10;
            }
            if (i12 == i13) {
                this.f84258a = c24729d.m30749a();
                C24730E.m30753a(c24729d);
            } else {
                c24729d.f84225b = i12;
            }
            if (z11 || this.f84258a == null) {
                long j13 = this.f84259b - ((long) i11);
                this.f84259b = j13;
                if (i11 >= (z10 ? 2 : i10)) {
                    return z10 ? j12 : -j12;
                }
                if (j13 == j10) {
                    throw new EOFException();
                }
                StringBuilder sbM32e = C0004e.m32e(z10 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                byte bM30797i = m30797i(j10);
                char[] cArr = C25208b.f86002a;
                char c10 = cArr[(bM30797i >> 4) & 15];
                char c11 = cArr[bM30797i & 15];
                char[] cArr2 = new char[2];
                cArr2[0] = c10;
                cArr2[i10] = c11;
                sbM32e.append(new String(cArr2));
                throw new NumberFormatException(sbM32e.toString());
            }
            b12 = b10;
            j10 = j10;
        }
        C24742f c24742f = new C24742f();
        c24742f.m30809v0(j12);
        c24742f.m30804o0(b11);
        if (!z10) {
            c24742f.m30801m();
        }
        throw new NumberFormatException("Number too large: ".concat(c24742f.m30812z()));
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return C24735J.f84237d;
    }

    /* JADX INFO: renamed from: r */
    public final long m30806r() throws EOFException {
        int i10;
        if (this.f84259b == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            C24729D c24729d = this.f84258a;
            C19981l.m26522d(c24729d);
            int i12 = c24729d.f84225b;
            int i13 = c24729d.f84226c;
            while (i12 < i13) {
                byte b10 = c24729d.f84224a[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        char[] cArr = C25208b.f86002a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b10 >> 4) & 15], cArr[b10 & 15]})));
                    }
                    i10 = b10 - 55;
                }
                if ((j10 & (-1152921504606846976L)) != 0) {
                    C24742f c24742f = new C24742f();
                    c24742f.m30782A0(j10);
                    c24742f.m30804o0(b10);
                    throw new NumberFormatException("Number too large: ".concat(c24742f.m30812z()));
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f84258a = c24729d.m30749a();
                C24730E.m30753a(c24729d);
            } else {
                c24729d.f84225b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f84258a != null);
        this.f84259b -= (long) i11;
        return j10;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) throws IOException {
        C19981l.m26525g(sink, "sink");
        C24729D c24729d = this.f84258a;
        if (c24729d == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c24729d.f84226c - c24729d.f84225b);
        sink.put(c24729d.f84224a, c24729d.f84225b, iMin);
        int i10 = c24729d.f84225b + iMin;
        c24729d.f84225b = i10;
        this.f84259b -= (long) iMin;
        if (i10 == c24729d.f84226c) {
            this.f84258a = c24729d.m30749a();
            C24730E.m30753a(c24729d);
        }
        return iMin;
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: s */
    public final boolean mo30746s(long j10) {
        return this.f84259b >= j10;
    }

    /* JADX INFO: renamed from: t */
    public final int m30807t() throws EOFException {
        if (this.f84259b < 4) {
            throw new EOFException();
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        int i10 = c24729d.f84225b;
        int i11 = c24729d.f84226c;
        if (i11 - i10 < 4) {
            return (m30801m() & 255) | ((m30801m() & 255) << 24) | ((m30801m() & 255) << 16) | ((m30801m() & 255) << 8);
        }
        byte[] bArr = c24729d.f84224a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = i13 | (bArr[i12] & 255);
        this.f84259b -= 4;
        if (i14 != i11) {
            c24729d.f84225b = i14;
            return i15;
        }
        this.f84258a = c24729d.m30749a();
        C24730E.m30753a(c24729d);
        return i15;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: t0 */
    public final /* bridge */ /* synthetic */ InterfaceC24743g mo30728t0(int i10, byte[] bArr) {
        m30793c0(i10, bArr);
        return this;
    }

    public final String toString() {
        long j10 = this.f84259b;
        if (j10 <= 2147483647L) {
            return m30785G((int) j10).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f84259b).toString());
    }

    /* JADX INFO: renamed from: v */
    public final short m30808v() throws EOFException {
        if (this.f84259b < 2) {
            throw new EOFException();
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        int i10 = c24729d.f84225b;
        int i11 = c24729d.f84226c;
        if (i11 - i10 < 2) {
            return (short) ((m30801m() & 255) | ((m30801m() & 255) << 8));
        }
        int i12 = i10 + 1;
        byte[] bArr = c24729d.f84224a;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        this.f84259b -= 2;
        if (i14 == i11) {
            this.f84258a = c24729d.m30749a();
            C24730E.m30753a(c24729d);
        } else {
            c24729d.f84225b = i14;
        }
        return (short) i15;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m30809v0(long j10) {
        boolean z10;
        byte[] bArr;
        if (j10 == 0) {
            m30804o0(48);
            return;
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                m30787M0("-9223372036854775808");
                return;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 < 100000000) {
            if (j10 < 10000) {
                if (j10 >= 100) {
                    i10 = j10 < 1000 ? 3 : 4;
                } else if (j10 >= 10) {
                    i10 = 2;
                }
            } else if (j10 < 1000000) {
                i10 = j10 < 100000 ? 5 : 6;
            } else {
                i10 = j10 < 10000000 ? 7 : 8;
            }
        } else if (j10 < 1000000000000L) {
            if (j10 < 10000000000L) {
                i10 = j10 < C16311C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i10 = j10 < 100000000000L ? 11 : 12;
            }
        } else if (j10 < 1000000000000000L) {
            if (j10 < 10000000000000L) {
                i10 = 13;
            } else {
                i10 = j10 < 100000000000000L ? 14 : 15;
            }
        } else if (j10 < 100000000000000000L) {
            i10 = j10 < 10000000000000000L ? 16 : 17;
        } else {
            i10 = j10 < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i10++;
        }
        C24729D c24729dM30789S = m30789S(i10);
        int i11 = c24729dM30789S.f84226c + i10;
        while (true) {
            bArr = c24729dM30789S.f84224a;
            if (j10 == 0) {
                break;
            }
            long j11 = 10;
            i11--;
            bArr[i11] = C25207a.f86001a[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        c24729dM30789S.f84226c += i10;
        this.f84259b += (long) i10;
    }

    /* JADX INFO: renamed from: w */
    public final short m30810w() throws EOFException {
        short sM30808v = m30808v();
        return (short) (((sM30808v & 255) << 8) | ((65280 & sM30808v) >>> 8));
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: w0 */
    public final String mo30747w0(Charset charset) {
        return m30811x(this.f84259b, charset);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) throws IOException {
        C19981l.m26525g(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            C24729D c24729dM30789S = m30789S(1);
            int iMin = Math.min(i10, 8192 - c24729dM30789S.f84226c);
            source.get(c24729dM30789S.f84224a, c24729dM30789S.f84226c, iMin);
            i10 -= iMin;
            c24729dM30789S.f84226c += iMin;
        }
        this.f84259b += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: x */
    public final String m30811x(long j10, Charset charset) throws EOFException {
        C19981l.m26525g(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount: ").toString());
        }
        if (this.f84259b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        C24729D c24729d = this.f84258a;
        C19981l.m26522d(c24729d);
        int i10 = c24729d.f84225b;
        if (((long) i10) + j10 > c24729d.f84226c) {
            return new String(m30802n(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(c24729d.f84224a, i10, i11, charset);
        int i12 = c24729d.f84225b + i11;
        c24729d.f84225b = i12;
        this.f84259b -= j10;
        if (i12 == c24729d.f84226c) {
            this.f84258a = c24729d.m30749a();
            C24730E.m30753a(c24729d);
        }
        return str;
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: x0 */
    public final int mo30748x0(C24760x options) throws EOFException {
        C19981l.m26525g(options, "options");
        int iM31313b = C25207a.m31313b(this, options, false);
        if (iM31313b == -1) {
            return -1;
        }
        m30783C(options.f84296a[iM31313b].mo30760n());
        return iM31313b;
    }

    /* JADX INFO: renamed from: z */
    public final String m30812z() {
        return m30811x(this.f84259b, C1711b.f5563b);
    }

    /* JADX INFO: renamed from: wk.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(C24742f.this.f84259b, Log.LOG_LEVEL_OFF);
        }

        @Override // java.io.InputStream
        public final int read() {
            C24742f c24742f = C24742f.this;
            if (c24742f.f84259b > 0) {
                return c24742f.m30801m() & 255;
            }
            return -1;
        }

        public final String toString() {
            return C24742f.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(byte[] sink, int i10, int i11) {
            C19981l.m26525g(sink, "sink");
            return C24742f.this.m30800l(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p939wk.InterfaceC24732G
    public final void close() {
    }

    @Override // p939wk.InterfaceC24732G, java.io.Flushable
    public final void flush() {
    }

    @Override // p939wk.InterfaceC24744h
    /* JADX INFO: renamed from: g */
    public final C24742f mo30734g() {
        return this;
    }
}
