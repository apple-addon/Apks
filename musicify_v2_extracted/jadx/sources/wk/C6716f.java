package wk;

import Gj.C1150b;
import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p242la.C5335f0;

/* JADX INFO: renamed from: wk.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6716f implements InterfaceC6718h, InterfaceC6717g, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D f82413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f82414b;

    public final void A0(long j10) {
        if (j10 == 0) {
            o0(48);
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
        D dS = S(i10);
        int i11 = dS.f82382c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            dS.f82380a[i12] = xk.a.f84139a[(int) (15 & j10)];
            j10 >>>= 4;
        }
        dS.f82382c += i10;
        this.f82414b += (long) i10;
    }

    public final void C(long j10) throws EOFException {
        while (j10 > 0) {
            D d10 = this.f82413a;
            if (d10 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, d10.f82382c - d10.f82381b);
            long j11 = iMin;
            this.f82414b -= j11;
            j10 -= j11;
            int i10 = d10.f82381b + iMin;
            d10.f82381b = i10;
            if (i10 == d10.f82382c) {
                this.f82413a = d10.a();
                E.a(d10);
            }
        }
    }

    public final void D0(int i10) {
        D dS = S(4);
        int i11 = dS.f82382c;
        byte[] bArr = dS.f82380a;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        dS.f82382c = i11 + 4;
        this.f82414b += 4;
    }

    public final C6719i G(int i10) {
        if (i10 == 0) {
            return C6719i.f82416d;
        }
        E0.x.l(this.f82414b, 0L, i10);
        D d10 = this.f82413a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            kotlin.jvm.internal.l.d(d10);
            int i14 = d10.f82382c;
            int i15 = d10.f82381b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            d10 = d10.f82385f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        D d11 = this.f82413a;
        int i16 = 0;
        while (i11 < i10) {
            kotlin.jvm.internal.l.d(d11);
            bArr[i16] = d11.f82380a;
            i11 += d11.f82382c - d11.f82381b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = d11.f82381b;
            d11.f82383d = true;
            i16++;
            d11 = d11.f82385f;
        }
        return new F(bArr, iArr);
    }

    @Override // wk.InterfaceC6718h
    public final InputStream K0() {
        return new a();
    }

    public final void L0(int i10, int i11, String string) {
        char cCharAt;
        kotlin.jvm.internal.l.g(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "beginIndex < 0: ").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(J3.r.d(i11, i10, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i11 > string.length()) {
            StringBuilder sbC = C1334e.c(i11, "endIndex > string.length: ", " > ");
            sbC.append(string.length());
            throw new IllegalArgumentException(sbC.toString().toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                D dS = S(1);
                int i12 = dS.f82382c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                byte[] bArr = dS.f82380a;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = dS.f82382c;
                int i15 = (i12 + i10) - i14;
                dS.f82382c = i14 + i15;
                this.f82414b += (long) i15;
            } else {
                if (cCharAt2 < 2048) {
                    D dS2 = S(2);
                    int i16 = dS2.f82382c;
                    byte[] bArr2 = dS2.f82380a;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    dS2.f82382c = i16 + 2;
                    this.f82414b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    D dS3 = S(3);
                    int i17 = dS3.f82382c;
                    byte[] bArr3 = dS3.f82380a;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    dS3.f82382c = i17 + 3;
                    this.f82414b += 3;
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        o0(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        D dS4 = S(4);
                        int i20 = dS4.f82382c;
                        byte[] bArr4 = dS4.f82380a;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        dS4.f82382c = i20 + 4;
                        this.f82414b += 4;
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
    }

    public final void M0(String string) {
        kotlin.jvm.internal.l.g(string, "string");
        L0(0, string.length(), string);
    }

    public final void N0(int i10) {
        String strU;
        int i11 = 0;
        if (i10 < 128) {
            o0(i10);
            return;
        }
        if (i10 < 2048) {
            D dS = S(2);
            int i12 = dS.f82382c;
            byte[] bArr = dS.f82380a;
            bArr[i12] = (byte) ((i10 >> 6) | 192);
            bArr[1 + i12] = (byte) ((i10 & 63) | 128);
            dS.f82382c = i12 + 2;
            this.f82414b += 2;
            return;
        }
        if (55296 <= i10 && i10 < 57344) {
            o0(63);
            return;
        }
        if (i10 < 65536) {
            D dS2 = S(3);
            int i13 = dS2.f82382c;
            byte[] bArr2 = dS2.f82380a;
            bArr2[i13] = (byte) ((i10 >> 12) | 224);
            bArr2[1 + i13] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[2 + i13] = (byte) ((i10 & 63) | 128);
            dS2.f82382c = i13 + 3;
            this.f82414b += 3;
            return;
        }
        if (i10 <= 1114111) {
            D dS3 = S(4);
            int i14 = dS3.f82382c;
            byte[] bArr3 = dS3.f82380a;
            bArr3[i14] = (byte) ((i10 >> 18) | 240);
            bArr3[1 + i14] = (byte) (((i10 >> 12) & 63) | 128);
            bArr3[2 + i14] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[3 + i14] = (byte) ((i10 & 63) | 128);
            dS3.f82382c = i14 + 4;
            this.f82414b += 4;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected code point: 0x");
        if (i10 != 0) {
            char[] cArr = xk.b.f84140a;
            char[] cArr2 = {cArr[(i10 >> 28) & 15], cArr[(i10 >> 24) & 15], cArr[(i10 >> 20) & 15], cArr[(i10 >> 16) & 15], cArr[(i10 >> 12) & 15], cArr[(i10 >> 8) & 15], cArr[(i10 >> 4) & 15], cArr[i10 & 15]};
            while (i11 < 8 && cArr2[i11] == '0') {
                i11++;
            }
            strU = Gj.w.u(cArr2, i11, 8);
        } else {
            strU = "0";
        }
        sb2.append(strU);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ InterfaceC6717g P(String str) {
        M0(str);
        return this;
    }

    public final D S(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        D d10 = this.f82413a;
        if (d10 == null) {
            D dB = E.b();
            this.f82413a = dB;
            dB.f82386g = dB;
            dB.f82385f = dB;
            return dB;
        }
        D d11 = d10.f82386g;
        kotlin.jvm.internal.l.d(d11);
        if (d11.f82382c + i10 <= 8192 && d11.f82384e) {
            return d11;
        }
        D dB2 = E.b();
        d11.b(dB2);
        return dB2;
    }

    @Override // wk.InterfaceC6718h
    public final long T(InterfaceC6717g interfaceC6717g) throws IOException {
        long j10 = this.f82414b;
        if (j10 > 0) {
            interfaceC6717g.a0(this, j10);
        }
        return j10;
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g W(byte[] source) {
        kotlin.jvm.internal.l.g(source, "source");
        c0(source.length, source);
        return this;
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ InterfaceC6717g X(C6719i c6719i) {
        e0(c6719i);
        return this;
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ InterfaceC6717g Z(long j10) {
        v0(j10);
        return this;
    }

    public final void a() throws EOFException {
        C(this.f82414b);
    }

    @Override // wk.G
    public final void a0(C6716f source, long j10) {
        D dB;
        kotlin.jvm.internal.l.g(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        E0.x.l(source.f82414b, 0L, j10);
        while (j10 > 0) {
            D d10 = source.f82413a;
            kotlin.jvm.internal.l.d(d10);
            int i10 = d10.f82382c;
            D d11 = source.f82413a;
            kotlin.jvm.internal.l.d(d11);
            long j11 = i10 - d11.f82381b;
            int i11 = 0;
            if (j10 < j11) {
                D d12 = this.f82413a;
                D d13 = d12 != null ? d12.f82386g : null;
                if (d13 != null && d13.f82384e) {
                    if ((((long) d13.f82382c) + j10) - ((long) (d13.f82383d ? 0 : d13.f82381b)) <= 8192) {
                        D d14 = source.f82413a;
                        kotlin.jvm.internal.l.d(d14);
                        d14.d(d13, (int) j10);
                        source.f82414b -= j10;
                        this.f82414b += j10;
                        return;
                    }
                }
                D d15 = source.f82413a;
                kotlin.jvm.internal.l.d(d15);
                int i12 = (int) j10;
                if (i12 <= 0 || i12 > d15.f82382c - d15.f82381b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i12 >= 1024) {
                    dB = d15.c();
                } else {
                    dB = E.b();
                    int i13 = d15.f82381b;
                    C5335f0.h(0, d15.f82380a, i13, dB.f82380a, i13 + i12);
                }
                dB.f82382c = dB.f82381b + i12;
                d15.f82381b += i12;
                D d16 = d15.f82386g;
                kotlin.jvm.internal.l.d(d16);
                d16.b(dB);
                source.f82413a = dB;
            }
            D d17 = source.f82413a;
            kotlin.jvm.internal.l.d(d17);
            long j12 = d17.f82382c - d17.f82381b;
            source.f82413a = d17.a();
            D d18 = this.f82413a;
            if (d18 == null) {
                this.f82413a = d17;
                d17.f82386g = d17;
                d17.f82385f = d17;
            } else {
                D d19 = d18.f82386g;
                kotlin.jvm.internal.l.d(d19);
                d19.b(d17);
                D d20 = d17.f82386g;
                if (d20 == d17) {
                    throw new IllegalStateException("cannot compact");
                }
                kotlin.jvm.internal.l.d(d20);
                if (d20.f82384e) {
                    int i14 = d17.f82382c - d17.f82381b;
                    D d21 = d17.f82386g;
                    kotlin.jvm.internal.l.d(d21);
                    int i15 = 8192 - d21.f82382c;
                    D d22 = d17.f82386g;
                    kotlin.jvm.internal.l.d(d22);
                    if (!d22.f82383d) {
                        D d23 = d17.f82386g;
                        kotlin.jvm.internal.l.d(d23);
                        i11 = d23.f82381b;
                    }
                    if (i14 <= i15 + i11) {
                        D d24 = d17.f82386g;
                        kotlin.jvm.internal.l.d(d24);
                        d17.d(d24, i14);
                        d17.a();
                        E.a(d17);
                    }
                }
            }
            source.f82414b -= j12;
            this.f82414b += j12;
            j10 -= j12;
        }
    }

    public final long b() {
        long j10 = this.f82414b;
        if (j10 == 0) {
            return 0L;
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        D d11 = d10.f82386g;
        kotlin.jvm.internal.l.d(d11);
        int i10 = d11.f82382c;
        return (i10 >= 8192 || !d11.f82384e) ? j10 : j10 - ((long) (i10 - d11.f82381b));
    }

    public final void c(C6716f out, long j10, long j11) {
        kotlin.jvm.internal.l.g(out, "out");
        long j12 = j10;
        E0.x.l(this.f82414b, j12, j11);
        if (j11 == 0) {
            return;
        }
        out.f82414b += j11;
        D d10 = this.f82413a;
        while (true) {
            kotlin.jvm.internal.l.d(d10);
            long j13 = d10.f82382c - d10.f82381b;
            if (j12 < j13) {
                break;
            }
            j12 -= j13;
            d10 = d10.f82385f;
        }
        long j14 = j11;
        while (j14 > 0) {
            kotlin.jvm.internal.l.d(d10);
            D dC = d10.c();
            int i10 = dC.f82381b + ((int) j12);
            dC.f82381b = i10;
            dC.f82382c = Math.min(i10 + ((int) j14), dC.f82382c);
            D d11 = out.f82413a;
            if (d11 == null) {
                dC.f82386g = dC;
                dC.f82385f = dC;
                out.f82413a = dC;
            } else {
                D d12 = d11.f82386g;
                kotlin.jvm.internal.l.d(d12);
                d12.b(dC);
            }
            j14 -= (long) (dC.f82382c - dC.f82381b);
            d10 = d10.f82385f;
            j12 = 0;
        }
    }

    public final void c0(int i10, byte[] source) {
        kotlin.jvm.internal.l.g(source, "source");
        int i11 = 0;
        long j10 = i10;
        E0.x.l(source.length, 0, j10);
        while (i11 < i10) {
            D dS = S(1);
            int iMin = Math.min(i10 - i11, 8192 - dS.f82382c);
            int i12 = i11 + iMin;
            C5335f0.h(dS.f82382c, source, i11, dS.f82380a, i12);
            dS.f82382c += iMin;
            i11 = i12;
        }
        this.f82414b += j10;
    }

    public final Object clone() {
        C6716f c6716f = new C6716f();
        if (this.f82414b == 0) {
            return c6716f;
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        D dC = d10.c();
        c6716f.f82413a = dC;
        dC.f82386g = dC;
        dC.f82385f = dC;
        for (D d11 = d10.f82385f; d11 != d10; d11 = d11.f82385f) {
            D d12 = dC.f82386g;
            kotlin.jvm.internal.l.d(d12);
            kotlin.jvm.internal.l.d(d11);
            d12.b(d11.c());
        }
        c6716f.f82414b = this.f82414b;
        return c6716f;
    }

    public final void e0(C6719i byteString) {
        kotlin.jvm.internal.l.g(byteString, "byteString");
        byteString.B(this, byteString.n());
    }

    public final boolean equals(Object obj) {
        boolean z10 = true;
        if (this == obj) {
            return true;
        }
        boolean z11 = false;
        if (!(obj instanceof C6716f)) {
            return false;
        }
        long j10 = this.f82414b;
        C6716f c6716f = (C6716f) obj;
        if (j10 != c6716f.f82414b) {
            return false;
        }
        if (j10 == 0) {
            return true;
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        D d11 = c6716f.f82413a;
        kotlin.jvm.internal.l.d(d11);
        int i10 = d10.f82381b;
        int i11 = d11.f82381b;
        long j11 = 0;
        while (j11 < this.f82414b) {
            long jMin = Math.min(d10.f82382c - i10, d11.f82382c - i11);
            long j12 = 0;
            while (j12 < jMin) {
                int i12 = i10 + 1;
                boolean z12 = z10;
                byte b10 = d10.f82380a[i10];
                int i13 = i11 + 1;
                boolean z13 = z11;
                if (b10 != d11.f82380a[i11]) {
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
            if (i10 == d10.f82382c) {
                D d12 = d10.f82385f;
                kotlin.jvm.internal.l.d(d12);
                i10 = d12.f82381b;
                d10 = d12;
            }
            if (i11 == d11.f82382c) {
                d11 = d11.f82385f;
                kotlin.jvm.internal.l.d(d11);
                i11 = d11.f82381b;
            }
            j11 += jMin;
            z10 = z14;
            z11 = z15;
        }
        return z10;
    }

    public final void f0(I source) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        while (source.m0(this, 8192L) != -1) {
        }
    }

    public final boolean h() {
        return this.f82414b == 0;
    }

    @Override // wk.InterfaceC6718h
    public final byte[] h0() {
        return n(this.f82414b);
    }

    public final int hashCode() {
        D d10 = this.f82413a;
        if (d10 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = d10.f82382c;
            for (int i12 = d10.f82381b; i12 < i11; i12++) {
                i10 = (i10 * 31) + d10.f82380a[i12];
            }
            d10 = d10.f82385f;
            kotlin.jvm.internal.l.d(d10);
        } while (d10 != this.f82413a);
        return i10;
    }

    public final byte i(long j10) {
        E0.x.l(this.f82414b, j10, 1L);
        D d10 = this.f82413a;
        if (d10 == null) {
            kotlin.jvm.internal.l.d(null);
            throw null;
        }
        long j11 = this.f82414b;
        if (j11 - j10 < j10) {
            while (j11 > j10) {
                d10 = d10.f82386g;
                kotlin.jvm.internal.l.d(d10);
                j11 -= (long) (d10.f82382c - d10.f82381b);
            }
            return d10.f82380a[(int) ((((long) d10.f82381b) + j10) - j11)];
        }
        long j12 = 0;
        while (true) {
            int i10 = d10.f82382c;
            int i11 = d10.f82381b;
            long j13 = ((long) (i10 - i11)) + j12;
            if (j13 > j10) {
                return d10.f82380a[(int) ((((long) i11) + j10) - j12)];
            }
            d10 = d10.f82385f;
            kotlin.jvm.internal.l.d(d10);
            j12 = j13;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long j(C6719i targetBytes) {
        int i10;
        int i11;
        kotlin.jvm.internal.l.g(targetBytes, "targetBytes");
        D d10 = this.f82413a;
        if (d10 == null) {
            return -1L;
        }
        long j10 = this.f82414b;
        long j11 = 0;
        if (j10 < 0) {
            while (j10 > 0) {
                d10 = d10.f82386g;
                kotlin.jvm.internal.l.d(d10);
                j10 -= (long) (d10.f82382c - d10.f82381b);
            }
            byte[] bArr = targetBytes.f82417a;
            if (bArr.length == 2) {
                byte b10 = bArr[0];
                byte b11 = bArr[1];
                while (j10 < this.f82414b) {
                    i10 = (int) ((((long) d10.f82381b) + j11) - j10);
                    int i12 = d10.f82382c;
                    while (true) {
                        if (i10 >= i12) {
                            j11 = ((long) (d10.f82382c - d10.f82381b)) + j10;
                            d10 = d10.f82385f;
                            kotlin.jvm.internal.l.d(d10);
                            j10 = j11;
                        } else {
                            byte b12 = d10.f82380a[i10];
                            if (b12 == b10 || b12 == b11) {
                                i11 = d10.f82381b;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j10 < this.f82414b) {
                i10 = (int) ((((long) d10.f82381b) + j11) - j10);
                int i13 = d10.f82382c;
                while (true) {
                    if (i10 < i13) {
                        byte b13 = d10.f82380a[i10];
                        int length = bArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                i10++;
                            } else if (b13 == bArr[i14]) {
                                i11 = d10.f82381b;
                            } else {
                                i14++;
                            }
                        }
                    } else {
                        j11 = ((long) (d10.f82382c - d10.f82381b)) + j10;
                        d10 = d10.f82385f;
                        kotlin.jvm.internal.l.d(d10);
                        j10 = j11;
                    }
                }
            }
            return -1L;
        }
        j10 = 0;
        while (true) {
            long j12 = ((long) (d10.f82382c - d10.f82381b)) + j10;
            if (j12 > 0) {
                break;
            }
            d10 = d10.f82385f;
            kotlin.jvm.internal.l.d(d10);
            j10 = j12;
        }
        byte[] bArr2 = targetBytes.f82417a;
        if (bArr2.length == 2) {
            byte b14 = bArr2[0];
            byte b15 = bArr2[1];
            while (j10 < this.f82414b) {
                i10 = (int) ((((long) d10.f82381b) + j11) - j10);
                int i15 = d10.f82382c;
                while (true) {
                    if (i10 >= i15) {
                        j11 = ((long) (d10.f82382c - d10.f82381b)) + j10;
                        d10 = d10.f82385f;
                        kotlin.jvm.internal.l.d(d10);
                        j10 = j11;
                    } else {
                        byte b16 = d10.f82380a[i10];
                        if (b16 == b14 || b16 == b15) {
                            i11 = d10.f82381b;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j10 < this.f82414b) {
            i10 = (int) ((((long) d10.f82381b) + j11) - j10);
            int i16 = d10.f82382c;
            while (true) {
                if (i10 < i16) {
                    byte b17 = d10.f82380a[i10];
                    int length2 = bArr2.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length2) {
                            i10++;
                        } else if (b17 == bArr2[i17]) {
                            i11 = d10.f82381b;
                        } else {
                            i17++;
                        }
                    }
                } else {
                    j11 = ((long) (d10.f82382c - d10.f82381b)) + j10;
                    d10 = d10.f82385f;
                    kotlin.jvm.internal.l.d(d10);
                    j10 = j11;
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + j10;
    }

    public final boolean k(C6719i bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        byte[] bArr = bytes.f82417a;
        int length = bArr.length;
        if (length >= 0 && this.f82414b >= length && bArr.length >= length) {
            for (int i10 = 0; i10 < length; i10++) {
                if (i(i10) == bytes.f82417a[i10]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ InterfaceC6717g k0(int i10) {
        o0(i10);
        return this;
    }

    public final int l(byte[] bArr, int i10, int i11) {
        E0.x.l(bArr.length, i10, i11);
        D d10 = this.f82413a;
        if (d10 == null) {
            return -1;
        }
        int iMin = Math.min(i11, d10.f82382c - d10.f82381b);
        int i12 = d10.f82381b;
        C5335f0.h(i10, d10.f82380a, i12, bArr, i12 + iMin);
        int i13 = d10.f82381b + iMin;
        d10.f82381b = i13;
        this.f82414b -= (long) iMin;
        if (i13 == d10.f82382c) {
            this.f82413a = d10.a();
            E.a(d10);
        }
        return iMin;
    }

    public final byte m() throws EOFException {
        if (this.f82414b == 0) {
            throw new EOFException();
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        int i10 = d10.f82381b;
        int i11 = d10.f82382c;
        int i12 = i10 + 1;
        byte b10 = d10.f82380a[i10];
        this.f82414b--;
        if (i12 != i11) {
            d10.f82381b = i12;
            return b10;
        }
        this.f82413a = d10.a();
        E.a(d10);
        return b10;
    }

    @Override // wk.I
    public final long m0(C6716f sink, long j10) {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
        }
        long j11 = this.f82414b;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        sink.a0(this, j10);
        return j10;
    }

    public final byte[] n(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(C3.J.b(j10, "byteCount: ").toString());
        }
        if (this.f82414b < j10) {
            throw new EOFException();
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int iL = l(bArr, i11, i10 - i11);
            if (iL == -1) {
                throw new EOFException();
            }
            i11 += iL;
        }
        return bArr;
    }

    public final C6719i o(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(C3.J.b(j10, "byteCount: ").toString());
        }
        if (this.f82414b < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new C6719i(n(j10));
        }
        C6719i c6719iG = G((int) j10);
        C(j10);
        return c6719iG;
    }

    public final void o0(int i10) {
        D dS = S(1);
        int i11 = dS.f82382c;
        dS.f82382c = i11 + 1;
        dS.f82380a[i11] = (byte) i10;
        this.f82414b++;
    }

    public final long p() throws EOFException {
        byte b10;
        int i10;
        byte b11;
        byte b12 = 48;
        long j10 = 0;
        if (this.f82414b == 0) {
            throw new EOFException();
        }
        long j11 = -7;
        long j12 = 0;
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        loop0: while (true) {
            D d10 = this.f82413a;
            kotlin.jvm.internal.l.d(d10);
            int i12 = d10.f82381b;
            int i13 = d10.f82382c;
            while (true) {
                if (i12 >= i13) {
                    b10 = b12;
                    j10 = j10;
                    i10 = 1;
                    break;
                }
                i10 = 1;
                b11 = d10.f82380a[i12];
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
                this.f82413a = d10.a();
                E.a(d10);
            } else {
                d10.f82381b = i12;
            }
            if (z11 || this.f82413a == null) {
                long j13 = this.f82414b - ((long) i11);
                this.f82414b = j13;
                if (i11 >= (z10 ? 2 : i10)) {
                    return z10 ? j12 : -j12;
                }
                if (j13 == j10) {
                    throw new EOFException();
                }
                StringBuilder sbE = A.e.e(z10 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                byte bI = i(j10);
                char[] cArr = xk.b.f84140a;
                char c10 = cArr[(bI >> 4) & 15];
                char c11 = cArr[bI & 15];
                char[] cArr2 = new char[2];
                cArr2[0] = c10;
                cArr2[i10] = c11;
                sbE.append(new String(cArr2));
                throw new NumberFormatException(sbE.toString());
            }
            b12 = b10;
            j10 = j10;
        }
        C6716f c6716f = new C6716f();
        c6716f.v0(j12);
        c6716f.o0(b11);
        if (!z10) {
            c6716f.m();
        }
        throw new NumberFormatException("Number too large: ".concat(c6716f.z()));
    }

    @Override // wk.I
    public final J q() {
        return J.f82393d;
    }

    public final long r() throws EOFException {
        int i10;
        if (this.f82414b == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            D d10 = this.f82413a;
            kotlin.jvm.internal.l.d(d10);
            int i12 = d10.f82381b;
            int i13 = d10.f82382c;
            while (i12 < i13) {
                byte b10 = d10.f82380a[i12];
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
                        char[] cArr = xk.b.f84140a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b10 >> 4) & 15], cArr[b10 & 15]})));
                    }
                    i10 = b10 - 55;
                }
                if ((j10 & (-1152921504606846976L)) != 0) {
                    C6716f c6716f = new C6716f();
                    c6716f.A0(j10);
                    c6716f.o0(b10);
                    throw new NumberFormatException("Number too large: ".concat(c6716f.z()));
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f82413a = d10.a();
                E.a(d10);
            } else {
                d10.f82381b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f82413a != null);
        this.f82414b -= (long) i11;
        return j10;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        D d10 = this.f82413a;
        if (d10 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), d10.f82382c - d10.f82381b);
        sink.put(d10.f82380a, d10.f82381b, iMin);
        int i10 = d10.f82381b + iMin;
        d10.f82381b = i10;
        this.f82414b -= (long) iMin;
        if (i10 == d10.f82382c) {
            this.f82413a = d10.a();
            E.a(d10);
        }
        return iMin;
    }

    @Override // wk.InterfaceC6718h
    public final boolean s(long j10) {
        return this.f82414b >= j10;
    }

    public final int t() throws EOFException {
        if (this.f82414b < 4) {
            throw new EOFException();
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        int i10 = d10.f82381b;
        int i11 = d10.f82382c;
        if (i11 - i10 < 4) {
            return (m() & 255) | ((m() & 255) << 24) | ((m() & 255) << 16) | ((m() & 255) << 8);
        }
        byte[] bArr = d10.f82380a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = i13 | (bArr[i12] & 255);
        this.f82414b -= 4;
        if (i14 != i11) {
            d10.f82381b = i14;
            return i15;
        }
        this.f82413a = d10.a();
        E.a(d10);
        return i15;
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ InterfaceC6717g t0(int i10, byte[] bArr) {
        c0(i10, bArr);
        return this;
    }

    public final String toString() {
        long j10 = this.f82414b;
        if (j10 <= 2147483647L) {
            return G((int) j10).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f82414b).toString());
    }

    public final short v() throws EOFException {
        if (this.f82414b < 2) {
            throw new EOFException();
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        int i10 = d10.f82381b;
        int i11 = d10.f82382c;
        if (i11 - i10 < 2) {
            return (short) ((m() & 255) | ((m() & 255) << 8));
        }
        int i12 = i10 + 1;
        byte[] bArr = d10.f82380a;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        this.f82414b -= 2;
        if (i14 == i11) {
            this.f82413a = d10.a();
            E.a(d10);
        } else {
            d10.f82381b = i14;
        }
        return (short) i15;
    }

    public final void v0(long j10) {
        boolean z10;
        byte[] bArr;
        if (j10 == 0) {
            o0(48);
            return;
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                M0("-9223372036854775808");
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
                i10 = j10 < com.google.android.exoplayer2.C.NANOS_PER_SECOND ? 9 : 10;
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
        D dS = S(i10);
        int i11 = dS.f82382c + i10;
        while (true) {
            bArr = dS.f82380a;
            if (j10 == 0) {
                break;
            }
            long j11 = 10;
            i11--;
            bArr[i11] = xk.a.f84139a[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        dS.f82382c += i10;
        this.f82414b += (long) i10;
    }

    public final short w() throws EOFException {
        short sV = v();
        return (short) (((sV & 255) << 8) | ((65280 & sV) >>> 8));
    }

    @Override // wk.InterfaceC6718h
    public final String w0(Charset charset) {
        return x(this.f82414b, charset);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            D dS = S(1);
            int iMin = Math.min(i10, 8192 - dS.f82382c);
            source.get(dS.f82380a, dS.f82382c, iMin);
            i10 -= iMin;
            dS.f82382c += iMin;
        }
        this.f82414b += (long) iRemaining;
        return iRemaining;
    }

    public final String x(long j10, Charset charset) throws EOFException {
        kotlin.jvm.internal.l.g(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(C3.J.b(j10, "byteCount: ").toString());
        }
        if (this.f82414b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        D d10 = this.f82413a;
        kotlin.jvm.internal.l.d(d10);
        int i10 = d10.f82381b;
        if (((long) i10) + j10 > d10.f82382c) {
            return new String(n(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(d10.f82380a, i10, i11, charset);
        int i12 = d10.f82381b + i11;
        d10.f82381b = i12;
        this.f82414b -= j10;
        if (i12 == d10.f82382c) {
            this.f82413a = d10.a();
            E.a(d10);
        }
        return str;
    }

    @Override // wk.InterfaceC6718h
    public final int x0(x options) throws EOFException {
        kotlin.jvm.internal.l.g(options, "options");
        int iB = xk.a.b(this, options, false);
        if (iB == -1) {
            return -1;
        }
        C(options.f82451a[iB].n());
        return iB;
    }

    public final String z() {
        return x(this.f82414b, C1150b.f5517b);
    }

    /* JADX INFO: renamed from: wk.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(C6716f.this.f82414b, Log.LOG_LEVEL_OFF);
        }

        @Override // java.io.InputStream
        public final int read() {
            C6716f c6716f = C6716f.this;
            if (c6716f.f82414b > 0) {
                return c6716f.m() & 255;
            }
            return -1;
        }

        public final String toString() {
            return C6716f.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(byte[] sink, int i10, int i11) {
            kotlin.jvm.internal.l.g(sink, "sink");
            return C6716f.this.l(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, wk.G
    public final void close() {
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() {
    }

    @Override // wk.InterfaceC6718h
    public final C6716f g() {
        return this;
    }
}
