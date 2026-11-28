package p209jh;

import E8.i;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p128fh.e;
import p188ih.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f61249a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f61250b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61251a;

        static {
            int[] iArr = new int[b.values().length];
            f61251a = iArr;
            try {
                iArr[b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61251a[b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61251a[b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61251a[b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void a(String str, b bVar, p128fh.a aVar, Charset charset) throws i {
        int i10;
        int i11 = a.f61251a[bVar.ordinal()];
        int i12 = 0;
        if (i11 == 1) {
            int length = str.length();
            while (i12 < length) {
                int iCharAt = str.charAt(i12) - '0';
                int i13 = i12 + 2;
                if (i13 < length) {
                    aVar.b(((str.charAt(i12 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i13) - '0'), 10);
                    i12 += 3;
                } else {
                    i12++;
                    if (i12 < length) {
                        aVar.b((iCharAt * 10) + (str.charAt(i12) - '0'), 7);
                        i12 = i13;
                    } else {
                        aVar.b(iCharAt, 4);
                    }
                }
            }
            return;
        }
        if (i11 == 2) {
            int length2 = str.length();
            while (i12 < length2) {
                char cCharAt = str.charAt(i12);
                int[] iArr = f61249a;
                int i14 = cCharAt < '`' ? iArr[cCharAt] : -1;
                if (i14 == -1) {
                    throw new i();
                }
                int i15 = i12 + 1;
                if (i15 < length2) {
                    char cCharAt2 = str.charAt(i15);
                    int i16 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                    if (i16 == -1) {
                        throw new i();
                    }
                    aVar.b((i14 * 45) + i16, 11);
                    i12 += 2;
                } else {
                    aVar.b(i14, 6);
                    i12 = i15;
                }
            }
            return;
        }
        if (i11 == 3) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i12 < length3) {
                aVar.b(bytes[i12], 8);
                i12++;
            }
            return;
        }
        if (i11 != 4) {
            throw new i("Invalid mode: " + bVar);
        }
        byte[] bytes2 = str.getBytes(e.f58168b);
        if (bytes2.length % 2 != 0) {
            throw new i("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i12 < length4) {
            int i17 = ((bytes2[i12] & 255) << 8) | (bytes2[i12 + 1] & 255);
            int i18 = 33088;
            if (i17 >= 33088 && i17 <= 40956) {
                i10 = i17 - i18;
            } else if (i17 < 57408 || i17 > 60351) {
                i10 = -1;
            } else {
                i18 = 49472;
                i10 = i17 - i18;
            }
            if (i10 == -1) {
                throw new i("Invalid byte sequence");
            }
            aVar.b(((i10 >> 8) * 192) + (i10 & 255), 13);
            i12 += 2;
        }
    }

    public static boolean b(String str) {
        byte[] bytes = str.getBytes(e.f58168b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10 += 2) {
            int i11 = bytes[i10] & 255;
            if ((i11 < 129 || i11 > 159) && (i11 < 224 || i11 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(int i10, p188ih.c cVar, p188ih.a aVar) {
        int i11 = cVar.f59894c;
        ih.c.b bVar = cVar.f59893b[aVar.ordinal()];
        int i12 = 0;
        for (ih.c.a aVar2 : bVar.f59898b) {
            i12 += aVar2.f59895a;
        }
        return i11 - (i12 * bVar.f59897a) >= (i10 + 7) / 8;
    }
}
