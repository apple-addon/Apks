package p715jd;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.Writer;
import p684i2.C19084a;
import p780nd.C20797a;
import p780nd.C20799c;

/* JADX INFO: renamed from: jd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19502f extends Writer {

    /* JADX INFO: renamed from: a */
    public final C19084a f62700a;

    /* JADX INFO: renamed from: b */
    public C20799c f62701b;

    /* JADX INFO: renamed from: c */
    public byte[] f62702c;

    /* JADX INFO: renamed from: d */
    public final int f62703d;

    /* JADX INFO: renamed from: e */
    public int f62704e;

    /* JADX INFO: renamed from: f */
    public int f62705f;

    public C19502f(C19084a c19084a, C20799c c20799c) {
        this.f62700a = c19084a;
        this.f62701b = c20799c;
        if (((byte[]) c19084a.f61115b) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        byte[] bArrM27376a = ((C20797a) c19084a.f61114a).m27376a(1);
        c19084a.f61115b = bArrM27376a;
        this.f62702c = bArrM27376a;
        this.f62703d = bArrM27376a.length - 4;
        this.f62704e = 0;
    }

    /* JADX INFO: renamed from: b */
    public static void m25874b(int i10) throws IOException {
        throw new IOException(m25875c(i10));
    }

    /* JADX INFO: renamed from: c */
    public static String m25875c(int i10) {
        if (i10 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i10) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i10 < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i10) + ") to output";
        }
        if (i10 <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i10) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i10) + ")";
    }

    /* JADX INFO: renamed from: a */
    public final int m25876a(int i10) throws IOException {
        int i11 = this.f62705f;
        this.f62705f = 0;
        if (i10 >= 56320 && i10 <= 57343) {
            return (i10 - 56320) + ((i11 - 55296) << 10) + C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i11) + ", second 0x" + Integer.toHexString(i10) + "; illegal combination");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c10) throws IOException {
        write(c10);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C20799c c20799c = this.f62701b;
        if (c20799c != null) {
            int i10 = this.f62704e;
            if (i10 > 0) {
                c20799c.write(this.f62702c, 0, i10);
                this.f62704e = 0;
            }
            C20799c c20799c2 = this.f62701b;
            this.f62701b = null;
            byte[] bArr = this.f62702c;
            if (bArr != null) {
                this.f62702c = null;
                C19084a c19084a = this.f62700a;
                byte[] bArr2 = (byte[]) c19084a.f61115b;
                if (bArr != bArr2 && bArr.length < bArr2.length) {
                    throw new IllegalArgumentException("Trying to release buffer smaller than original");
                }
                c19084a.f61115b = null;
                ((C20797a) c19084a.f61114a).f67514a[1] = bArr;
            }
            c20799c2.getClass();
            int i11 = this.f62705f;
            this.f62705f = 0;
            if (i11 <= 0) {
                return;
            }
            m25874b(i11);
            throw null;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws IOException {
        C20799c c20799c = this.f62701b;
        if (c20799c != null) {
            int i10 = this.f62704e;
            if (i10 > 0) {
                c20799c.write(this.f62702c, 0, i10);
                this.f62704e = 0;
            }
            this.f62701b.getClass();
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(char c10) throws IOException {
        write(c10);
        return this;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i10, int i11) throws IOException {
        if (i11 < 2) {
            if (i11 == 1) {
                write(cArr[i10]);
                return;
            }
            return;
        }
        if (this.f62705f > 0) {
            i11--;
            write(m25876a(cArr[i10]));
            i10++;
        }
        int i12 = this.f62704e;
        byte[] bArr = this.f62702c;
        int i13 = i11 + i10;
        while (i10 < i13) {
            int i14 = this.f62703d;
            if (i12 >= i14) {
                this.f62701b.write(bArr, 0, i12);
                i12 = 0;
            }
            int i15 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 < 128) {
                int i16 = i12 + 1;
                bArr[i12] = (byte) c10;
                int i17 = i13 - i15;
                int i18 = i14 - i16;
                if (i17 > i18) {
                    i17 = i18;
                }
                int i19 = i17 + i15;
                while (true) {
                    i10 = i15;
                    i12 = i16;
                    if (i10 >= i19) {
                        continue;
                    } else {
                        i15 = i10 + 1;
                        c10 = cArr[i10];
                        if (c10 < 128) {
                            i16 = i12 + 1;
                            bArr[i12] = (byte) c10;
                        }
                    }
                }
            }
            if (c10 < 2048) {
                int i20 = i12 + 1;
                bArr[i12] = (byte) ((c10 >> 6) | 192);
                i12 += 2;
                bArr[i20] = (byte) ((c10 & '?') | 128);
            } else if (c10 < 55296 || c10 > 57343) {
                bArr[i12] = (byte) ((c10 >> '\f') | 224);
                int i21 = i12 + 2;
                bArr[i12 + 1] = (byte) (((c10 >> 6) & 63) | 128);
                i12 += 3;
                bArr[i21] = (byte) ((c10 & '?') | 128);
            } else {
                if (c10 > 56319) {
                    this.f62704e = i12;
                    m25874b(c10);
                    throw null;
                }
                this.f62705f = c10;
                if (i15 >= i13) {
                    break;
                }
                i10 = i15 + 1;
                int iM25876a = m25876a(cArr[i15]);
                if (iM25876a > 1114111) {
                    this.f62704e = i12;
                    m25874b(iM25876a);
                    throw null;
                }
                bArr[i12] = (byte) ((iM25876a >> 18) | 240);
                bArr[i12 + 1] = (byte) (((iM25876a >> 12) & 63) | 128);
                int i22 = i12 + 3;
                bArr[i12 + 2] = (byte) (((iM25876a >> 6) & 63) | 128);
                i12 += 4;
                bArr[i22] = (byte) ((iM25876a & 63) | 128);
            }
            i10 = i15;
        }
        this.f62704e = i12;
    }

    @Override // java.io.Writer
    public final void write(int i10) throws IOException {
        int i11;
        if (this.f62705f > 0) {
            i10 = m25876a(i10);
        } else if (i10 >= 55296 && i10 <= 57343) {
            if (i10 <= 56319) {
                this.f62705f = i10;
                return;
            } else {
                m25874b(i10);
                throw null;
            }
        }
        int i12 = this.f62704e;
        if (i12 >= this.f62703d) {
            this.f62701b.write(this.f62702c, 0, i12);
            this.f62704e = 0;
        }
        if (i10 < 128) {
            byte[] bArr = this.f62702c;
            int i13 = this.f62704e;
            this.f62704e = i13 + 1;
            bArr[i13] = (byte) i10;
            return;
        }
        int i14 = this.f62704e;
        if (i10 < 2048) {
            byte[] bArr2 = this.f62702c;
            int i15 = i14 + 1;
            bArr2[i14] = (byte) ((i10 >> 6) | 192);
            i11 = i14 + 2;
            bArr2[i15] = (byte) ((i10 & 63) | 128);
        } else if (i10 <= 65535) {
            byte[] bArr3 = this.f62702c;
            bArr3[i14] = (byte) ((i10 >> 12) | 224);
            int i16 = i14 + 2;
            bArr3[i14 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i14 + 3;
            bArr3[i16] = (byte) ((i10 & 63) | 128);
        } else if (i10 <= 1114111) {
            byte[] bArr4 = this.f62702c;
            bArr4[i14] = (byte) ((i10 >> 18) | 240);
            bArr4[i14 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            int i17 = i14 + 3;
            bArr4[i14 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i14 + 4;
            bArr4[i17] = (byte) ((i10 & 63) | 128);
        } else {
            m25874b(i10);
            throw null;
        }
        this.f62704e = i11;
    }

    @Override // java.io.Writer
    public final void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public final void write(String str, int i10, int i11) throws IOException {
        if (i11 < 2) {
            if (i11 == 1) {
                write(str.charAt(i10));
                return;
            }
            return;
        }
        if (this.f62705f > 0) {
            i11--;
            write(m25876a(str.charAt(i10)));
            i10++;
        }
        int i12 = this.f62704e;
        byte[] bArr = this.f62702c;
        int i13 = i11 + i10;
        while (i10 < i13) {
            int i14 = this.f62703d;
            if (i12 >= i14) {
                this.f62701b.write(bArr, 0, i12);
                i12 = 0;
            }
            int i15 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                int i16 = i12 + 1;
                bArr[i12] = (byte) cCharAt;
                int i17 = i13 - i15;
                int i18 = i14 - i16;
                if (i17 > i18) {
                    i17 = i18;
                }
                int i19 = i17 + i15;
                while (true) {
                    i10 = i15;
                    i12 = i16;
                    if (i10 >= i19) {
                        continue;
                    } else {
                        i15 = i10 + 1;
                        cCharAt = str.charAt(i10);
                        if (cCharAt < 128) {
                            i16 = i12 + 1;
                            bArr[i12] = (byte) cCharAt;
                        }
                    }
                }
            }
            if (cCharAt < 2048) {
                int i20 = i12 + 1;
                bArr[i12] = (byte) ((cCharAt >> 6) | 192);
                i12 += 2;
                bArr[i20] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                bArr[i12] = (byte) ((cCharAt >> '\f') | 224);
                int i21 = i12 + 2;
                bArr[i12 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                i12 += 3;
                bArr[i21] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt <= 56319) {
                this.f62705f = cCharAt;
                if (i15 >= i13) {
                    break;
                }
                i10 = i15 + 1;
                int iM25876a = m25876a(str.charAt(i15));
                if (iM25876a <= 1114111) {
                    bArr[i12] = (byte) ((iM25876a >> 18) | 240);
                    bArr[i12 + 1] = (byte) (((iM25876a >> 12) & 63) | 128);
                    int i22 = i12 + 3;
                    bArr[i12 + 2] = (byte) (((iM25876a >> 6) & 63) | 128);
                    i12 += 4;
                    bArr[i22] = (byte) ((iM25876a & 63) | 128);
                } else {
                    this.f62704e = i12;
                    m25874b(iM25876a);
                    throw null;
                }
            } else {
                this.f62704e = i12;
                m25874b(cCharAt);
                throw null;
            }
            i10 = i15;
        }
        this.f62704e = i12;
    }
}
