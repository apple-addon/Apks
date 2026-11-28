package p718jh;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p096E8.C1038i;
import p646fh.C18470a;
import p646fh.C18474e;
import p697ih.C19215c;
import p697ih.EnumC19213a;
import p697ih.EnumC19214b;

/* JADX INFO: renamed from: jh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19565c {

    /* JADX INFO: renamed from: a */
    public static final int[] f62838a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b */
    public static final Charset f62839b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: jh.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f62840a;

        static {
            int[] iArr = new int[EnumC19214b.values().length];
            f62840a = iArr;
            try {
                iArr[EnumC19214b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62840a[EnumC19214b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62840a[EnumC19214b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62840a[EnumC19214b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25945a(String str, EnumC19214b enumC19214b, C18470a c18470a, Charset charset) throws C1038i {
        int i10;
        int i11 = a.f62840a[enumC19214b.ordinal()];
        int i12 = 0;
        if (i11 == 1) {
            int length = str.length();
            while (i12 < length) {
                int iCharAt = str.charAt(i12) - '0';
                int i13 = i12 + 2;
                if (i13 < length) {
                    c18470a.m24620b(((str.charAt(i12 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i13) - '0'), 10);
                    i12 += 3;
                } else {
                    i12++;
                    if (i12 < length) {
                        c18470a.m24620b((iCharAt * 10) + (str.charAt(i12) - '0'), 7);
                        i12 = i13;
                    } else {
                        c18470a.m24620b(iCharAt, 4);
                    }
                }
            }
            return;
        }
        if (i11 == 2) {
            int length2 = str.length();
            while (i12 < length2) {
                char cCharAt = str.charAt(i12);
                int[] iArr = f62838a;
                int i14 = cCharAt < '`' ? iArr[cCharAt] : -1;
                if (i14 == -1) {
                    throw new C1038i();
                }
                int i15 = i12 + 1;
                if (i15 < length2) {
                    char cCharAt2 = str.charAt(i15);
                    int i16 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                    if (i16 == -1) {
                        throw new C1038i();
                    }
                    c18470a.m24620b((i14 * 45) + i16, 11);
                    i12 += 2;
                } else {
                    c18470a.m24620b(i14, 6);
                    i12 = i15;
                }
            }
            return;
        }
        if (i11 == 3) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i12 < length3) {
                c18470a.m24620b(bytes[i12], 8);
                i12++;
            }
            return;
        }
        if (i11 != 4) {
            throw new C1038i("Invalid mode: " + enumC19214b);
        }
        byte[] bytes2 = str.getBytes(C18474e.f59716b);
        if (bytes2.length % 2 != 0) {
            throw new C1038i("Kanji byte size not even");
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
                throw new C1038i("Invalid byte sequence");
            }
            c18470a.m24620b(((i10 >> 8) * 192) + (i10 & 255), 13);
            i12 += 2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25946b(String str) {
        byte[] bytes = str.getBytes(C18474e.f59716b);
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

    /* JADX INFO: renamed from: c */
    public static boolean m25947c(int i10, C19215c c19215c, EnumC19213a enumC19213a) {
        int i11 = c19215c.f61462c;
        C19215c.b bVar = c19215c.f61461b[enumC19213a.ordinal()];
        int i12 = 0;
        for (C19215c.a aVar : bVar.f61466b) {
            i12 += aVar.f61463a;
        }
        return i11 - (i12 * bVar.f61465a) >= (i10 + 7) / 8;
    }
}
