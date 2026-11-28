package p214K1;

import ni.InterfaceC20884b;
import p110F1.C1235a;
import p170I.C2084W;

/* JADX INFO: renamed from: K1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3074f {

    /* JADX INFO: renamed from: d */
    public static final C3074f f9976d = new C3074f(a.f9981c, 17, 0);

    /* JADX INFO: renamed from: a */
    public final float f9977a;

    /* JADX INFO: renamed from: b */
    public final int f9978b;

    /* JADX INFO: renamed from: c */
    public final int f9979c;

    /* JADX INFO: renamed from: K1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final float f9980b;

        /* JADX INFO: renamed from: c */
        public static final float f9981c;

        /* JADX INFO: renamed from: d */
        public static final float f9982d;

        /* JADX INFO: renamed from: a */
        public final float f9983a;

        static {
            m4893a(0.0f);
            m4893a(0.5f);
            f9980b = 0.5f;
            m4893a(-1.0f);
            f9981c = -1.0f;
            m4893a(1.0f);
            f9982d = 1.0f;
        }

        /* JADX INFO: renamed from: a */
        public static void m4893a(float f10) {
            if ((0.0f > f10 || f10 > 1.0f) && f10 != -1.0f) {
                C1235a.m2148c("topRatio should be in [0..1] range or -1");
            }
        }

        /* JADX INFO: renamed from: b */
        public static String m4894b(float f10) {
            if (f10 == 0.0f) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == f9980b) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == f9981c) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == f9982d) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return Float.compare(this.f9983a, ((a) obj).f9983a) == 0;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f9983a);
        }

        public final String toString() {
            return m4894b(this.f9983a);
        }
    }

    /* JADX INFO: renamed from: K1.f$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f9984a;

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f9984a == ((b) obj).f9984a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f9984a);
        }

        public final String toString() {
            int i10 = this.f9984a;
            if (i10 == 0) {
                return "LineHeightStyle.Mode.Fixed";
            }
            if (i10 == 1) {
                return "LineHeightStyle.Mode.Minimum";
            }
            return i10 == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
        }
    }

    /* JADX INFO: renamed from: K1.f$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f9985a;

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.f9985a == ((c) obj).f9985a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f9985a);
        }

        public final String toString() {
            int i10 = this.f9985a;
            if (i10 == 1) {
                return "LineHeightStyle.Trim.FirstLineTop";
            }
            if (i10 == 16) {
                return "LineHeightStyle.Trim.LastLineBottom";
            }
            if (i10 == 17) {
                return "LineHeightStyle.Trim.Both";
            }
            return i10 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
    }

    public C3074f(float f10, int i10, int i11) {
        this.f9977a = f10;
        this.f9978b = i10;
        this.f9979c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3074f)) {
            return false;
        }
        C3074f c3074f = (C3074f) obj;
        float f10 = c3074f.f9977a;
        float f11 = a.f9980b;
        if (Float.compare(this.f9977a, f10) == 0) {
            if (this.f9978b == c3074f.f9978b) {
                if (this.f9979c == c3074f.f9979c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        float f10 = a.f9980b;
        return Integer.hashCode(this.f9979c) + C2084W.m3470a(this.f9978b, Float.hashCode(this.f9977a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        sb2.append((Object) a.m4894b(this.f9977a));
        sb2.append(", trim=");
        String str2 = "Invalid";
        int i10 = this.f9978b;
        if (i10 == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i10 == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i10 == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i10 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(",mode=");
        int i11 = this.f9979c;
        if (i11 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i11 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i11 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        }
        sb2.append((Object) str2);
        sb2.append(')');
        return sb2.toString();
    }
}
