package p205jd;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.Writer;
import p174i2.a;
import p282nd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f61111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f61112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f61113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61116f;

    public f(a aVar, c cVar) {
        this.f61111a = aVar;
        this.f61112b = cVar;
        if (((byte[]) aVar.f59552b) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        byte[] bArrA = ((p282nd.a) aVar.f59551a).a(1);
        aVar.f59552b = bArrA;
        this.f61113c = bArrA;
        this.f61114d = bArrA.length - 4;
        this.f61115e = 0;
    }

    public static void b(int i10) throws IOException {
        throw new IOException(c(i10));
    }

    public static String c(int i10) {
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

    public final int a(int i10) throws IOException {
        int i11 = this.f61116f;
        this.f61116f = 0;
        if (i10 >= 56320 && i10 <= 57343) {
            return (i10 - 56320) + ((i11 - 55296) << 10) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
        c cVar = this.f61112b;
        if (cVar != null) {
            int i10 = this.f61115e;
            if (i10 > 0) {
                cVar.write(this.f61113c, 0, i10);
                this.f61115e = 0;
            }
            c cVar2 = this.f61112b;
            this.f61112b = null;
            byte[] bArr = this.f61113c;
            if (bArr != null) {
                this.f61113c = null;
                a aVar = this.f61111a;
                byte[] bArr2 = (byte[]) aVar.f59552b;
                if (bArr != bArr2 && bArr.length < bArr2.length) {
                    throw new IllegalArgumentException("Trying to release buffer smaller than original");
                }
                aVar.f59552b = null;
                ((p282nd.a) aVar.f59551a).f65858a[1] = bArr;
            }
            cVar2.getClass();
            int i11 = this.f61116f;
            this.f61116f = 0;
            if (i11 <= 0) {
                return;
            }
            b(i11);
            throw null;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws IOException {
        c cVar = this.f61112b;
        if (cVar != null) {
            int i10 = this.f61115e;
            if (i10 > 0) {
                cVar.write(this.f61113c, 0, i10);
                this.f61115e = 0;
            }
            this.f61112b.getClass();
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
        if (this.f61116f > 0) {
            i11--;
            write(a(cArr[i10]));
            i10++;
        }
        int i12 = this.f61115e;
        byte[] bArr = this.f61113c;
        int i13 = i11 + i10;
        while (i10 < i13) {
            int i14 = this.f61114d;
            if (i12 >= i14) {
                this.f61112b.write(bArr, 0, i12);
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
                    this.f61115e = i12;
                    b(c10);
                    throw null;
                }
                this.f61116f = c10;
                if (i15 >= i13) {
                    break;
                }
                i10 = i15 + 1;
                int iA = a(cArr[i15]);
                if (iA > 1114111) {
                    this.f61115e = i12;
                    b(iA);
                    throw null;
                }
                bArr[i12] = (byte) ((iA >> 18) | 240);
                bArr[i12 + 1] = (byte) (((iA >> 12) & 63) | 128);
                int i22 = i12 + 3;
                bArr[i12 + 2] = (byte) (((iA >> 6) & 63) | 128);
                i12 += 4;
                bArr[i22] = (byte) ((iA & 63) | 128);
            }
            i10 = i15;
        }
        this.f61115e = i12;
    }

    @Override // java.io.Writer
    public final void write(int i10) throws IOException {
        int i11;
        if (this.f61116f > 0) {
            i10 = a(i10);
        } else if (i10 >= 55296 && i10 <= 57343) {
            if (i10 <= 56319) {
                this.f61116f = i10;
                return;
            } else {
                b(i10);
                throw null;
            }
        }
        int i12 = this.f61115e;
        if (i12 >= this.f61114d) {
            this.f61112b.write(this.f61113c, 0, i12);
            this.f61115e = 0;
        }
        if (i10 < 128) {
            byte[] bArr = this.f61113c;
            int i13 = this.f61115e;
            this.f61115e = i13 + 1;
            bArr[i13] = (byte) i10;
            return;
        }
        int i14 = this.f61115e;
        if (i10 < 2048) {
            byte[] bArr2 = this.f61113c;
            int i15 = i14 + 1;
            bArr2[i14] = (byte) ((i10 >> 6) | 192);
            i11 = i14 + 2;
            bArr2[i15] = (byte) ((i10 & 63) | 128);
        } else if (i10 <= 65535) {
            byte[] bArr3 = this.f61113c;
            bArr3[i14] = (byte) ((i10 >> 12) | 224);
            int i16 = i14 + 2;
            bArr3[i14 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i14 + 3;
            bArr3[i16] = (byte) ((i10 & 63) | 128);
        } else if (i10 <= 1114111) {
            byte[] bArr4 = this.f61113c;
            bArr4[i14] = (byte) ((i10 >> 18) | 240);
            bArr4[i14 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            int i17 = i14 + 3;
            bArr4[i14 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i14 + 4;
            bArr4[i17] = (byte) ((i10 & 63) | 128);
        } else {
            b(i10);
            throw null;
        }
        this.f61115e = i11;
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
        if (this.f61116f > 0) {
            i11--;
            write(a(str.charAt(i10)));
            i10++;
        }
        int i12 = this.f61115e;
        byte[] bArr = this.f61113c;
        int i13 = i11 + i10;
        while (i10 < i13) {
            int i14 = this.f61114d;
            if (i12 >= i14) {
                this.f61112b.write(bArr, 0, i12);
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
                this.f61116f = cCharAt;
                if (i15 >= i13) {
                    break;
                }
                i10 = i15 + 1;
                int iA = a(str.charAt(i15));
                if (iA <= 1114111) {
                    bArr[i12] = (byte) ((iA >> 18) | 240);
                    bArr[i12 + 1] = (byte) (((iA >> 12) & 63) | 128);
                    int i22 = i12 + 3;
                    bArr[i12 + 2] = (byte) (((iA >> 6) & 63) | 128);
                    i12 += 4;
                    bArr[i22] = (byte) ((iA & 63) | 128);
                } else {
                    this.f61115e = i12;
                    b(iA);
                    throw null;
                }
            } else {
                this.f61115e = i12;
                b(cCharAt);
                throw null;
            }
            i10 = i15;
        }
        this.f61115e = i12;
    }
}
