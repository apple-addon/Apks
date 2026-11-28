package p509z3;

import C3.d0;
import F9.c;
import J3.B;
import com.apple.android.music.mediaapi.models.TypesKt;
import java.util.Arrays;

/* JADX INFO: renamed from: z3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7049l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C7049l f86771h = new C7049l(1, 2, 3, -1, -1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f86772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f86774k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f86775m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f86776n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f86780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86783g;

    static {
        int i10 = d0.f1720a;
        f86772i = Integer.toString(0, 36);
        f86773j = Integer.toString(1, 36);
        f86774k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        f86775m = Integer.toString(4, 36);
        f86776n = Integer.toString(5, 36);
    }

    public C7049l(int i10, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f86777a = i10;
        this.f86778b = i11;
        this.f86779c = i12;
        this.f86780d = bArr;
        this.f86781e = i13;
        this.f86782f = i14;
    }

    public static String a(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 != 1) {
            return i10 != 2 ? c.a(i10, "Undefined color range ") : "Limited range";
        }
        return "Full range";
    }

    public static String b(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 != 1) {
            return i10 != 2 ? c.a(i10, "Undefined color space ") : "BT601";
        }
        return "BT709";
    }

    public static String c(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 != 6) {
            return i10 != 7 ? c.a(i10, "Undefined color transfer ") : "HLG";
        }
        return "ST2084 PQ";
    }

    public static boolean e(C7049l c7049l) {
        if (c7049l == null) {
            return true;
        }
        int i10 = c7049l.f86777a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c7049l.f86778b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c7049l.f86779c;
        if ((i12 != -1 && i12 != 3) || c7049l.f86780d != null) {
            return false;
        }
        int i13 = c7049l.f86782f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c7049l.f86781e;
        return i14 == -1 || i14 == 8;
    }

    public static int f(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean d() {
        return (this.f86777a == -1 || this.f86778b == -1 || this.f86779c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7049l.class == obj.getClass()) {
            C7049l c7049l = (C7049l) obj;
            if (this.f86777a == c7049l.f86777a && this.f86778b == c7049l.f86778b && this.f86779c == c7049l.f86779c && Arrays.equals(this.f86780d, c7049l.f86780d) && this.f86781e == c7049l.f86781e && this.f86782f == c7049l.f86782f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f86783g == 0) {
            this.f86783g = ((((Arrays.hashCode(this.f86780d) + ((((((527 + this.f86777a) * 31) + this.f86778b) * 31) + this.f86779c) * 31)) * 31) + this.f86781e) * 31) + this.f86782f;
        }
        return this.f86783g;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(b(this.f86777a));
        sb2.append(", ");
        sb2.append(a(this.f86778b));
        sb2.append(", ");
        sb2.append(c(this.f86779c));
        sb2.append(", ");
        sb2.append(this.f86780d != null);
        sb2.append(", ");
        String str2 = TypesKt.NO_RELATIONSHIP_TYPE;
        int i10 = this.f86781e;
        if (i10 != -1) {
            str = i10 + "bit Luma";
        } else {
            str = TypesKt.NO_RELATIONSHIP_TYPE;
        }
        sb2.append(str);
        sb2.append(", ");
        int i11 = this.f86782f;
        if (i11 != -1) {
            str2 = i11 + "bit Chroma";
        }
        return B.a(sb2, str2, ")");
    }
}
