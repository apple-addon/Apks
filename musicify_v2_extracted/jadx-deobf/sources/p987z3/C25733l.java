package p987z3;

import com.apple.android.music.mediaapi.models.TypesKt;
import java.util.Arrays;
import p047C3.C0519d0;
import p118F9.C1357c;
import p195J3.C2446B;

/* JADX INFO: renamed from: z3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25733l {

    /* JADX INFO: renamed from: h */
    public static final C25733l f88700h = new C25733l(1, 2, 3, -1, -1, null);

    /* JADX INFO: renamed from: i */
    public static final String f88701i;

    /* JADX INFO: renamed from: j */
    public static final String f88702j;

    /* JADX INFO: renamed from: k */
    public static final String f88703k;

    /* JADX INFO: renamed from: l */
    public static final String f88704l;

    /* JADX INFO: renamed from: m */
    public static final String f88705m;

    /* JADX INFO: renamed from: n */
    public static final String f88706n;

    /* JADX INFO: renamed from: a */
    public final int f88707a;

    /* JADX INFO: renamed from: b */
    public final int f88708b;

    /* JADX INFO: renamed from: c */
    public final int f88709c;

    /* JADX INFO: renamed from: d */
    public final byte[] f88710d;

    /* JADX INFO: renamed from: e */
    public final int f88711e;

    /* JADX INFO: renamed from: f */
    public final int f88712f;

    /* JADX INFO: renamed from: g */
    public int f88713g;

    static {
        int i10 = C0519d0.f1713a;
        f88701i = Integer.toString(0, 36);
        f88702j = Integer.toString(1, 36);
        f88703k = Integer.toString(2, 36);
        f88704l = Integer.toString(3, 36);
        f88705m = Integer.toString(4, 36);
        f88706n = Integer.toString(5, 36);
    }

    public C25733l(int i10, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f88707a = i10;
        this.f88708b = i11;
        this.f88709c = i12;
        this.f88710d = bArr;
        this.f88711e = i13;
        this.f88712f = i14;
    }

    /* JADX INFO: renamed from: a */
    public static String m32138a(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 != 1) {
            return i10 != 2 ? C1357c.m2282a(i10, "Undefined color range ") : "Limited range";
        }
        return "Full range";
    }

    /* JADX INFO: renamed from: b */
    public static String m32139b(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 != 1) {
            return i10 != 2 ? C1357c.m2282a(i10, "Undefined color space ") : "BT601";
        }
        return "BT709";
    }

    /* JADX INFO: renamed from: c */
    public static String m32140c(int i10) {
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
            return i10 != 7 ? C1357c.m2282a(i10, "Undefined color transfer ") : "HLG";
        }
        return "ST2084 PQ";
    }

    /* JADX INFO: renamed from: e */
    public static boolean m32141e(C25733l c25733l) {
        if (c25733l == null) {
            return true;
        }
        int i10 = c25733l.f88707a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c25733l.f88708b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c25733l.f88709c;
        if ((i12 != -1 && i12 != 3) || c25733l.f88710d != null) {
            return false;
        }
        int i13 = c25733l.f88712f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c25733l.f88711e;
        return i14 == -1 || i14 == 8;
    }

    /* JADX INFO: renamed from: f */
    public static int m32142f(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: g */
    public static int m32143g(int i10) {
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

    /* JADX INFO: renamed from: d */
    public final boolean m32144d() {
        return (this.f88707a == -1 || this.f88708b == -1 || this.f88709c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25733l.class == obj.getClass()) {
            C25733l c25733l = (C25733l) obj;
            if (this.f88707a == c25733l.f88707a && this.f88708b == c25733l.f88708b && this.f88709c == c25733l.f88709c && Arrays.equals(this.f88710d, c25733l.f88710d) && this.f88711e == c25733l.f88711e && this.f88712f == c25733l.f88712f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f88713g == 0) {
            this.f88713g = ((((Arrays.hashCode(this.f88710d) + ((((((527 + this.f88707a) * 31) + this.f88708b) * 31) + this.f88709c) * 31)) * 31) + this.f88711e) * 31) + this.f88712f;
        }
        return this.f88713g;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(m32139b(this.f88707a));
        sb2.append(", ");
        sb2.append(m32138a(this.f88708b));
        sb2.append(", ");
        sb2.append(m32140c(this.f88709c));
        sb2.append(", ");
        sb2.append(this.f88710d != null);
        sb2.append(", ");
        String str2 = TypesKt.NO_RELATIONSHIP_TYPE;
        int i10 = this.f88711e;
        if (i10 != -1) {
            str = i10 + "bit Luma";
        } else {
            str = TypesKt.NO_RELATIONSHIP_TYPE;
        }
        sb2.append(str);
        sb2.append(", ");
        int i11 = this.f88712f;
        if (i11 != -1) {
            str2 = i11 + "bit Chroma";
        }
        return C2446B.m3847a(sb2, str2, ")");
    }
}
