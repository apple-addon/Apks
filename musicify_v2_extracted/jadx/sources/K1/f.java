package K1;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f9864d = new f(a.f9869c, 17, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9867c;

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f9868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final float f9869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final float f9870d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f9871a;

        static {
            a(0.0f);
            a(0.5f);
            f9868b = 0.5f;
            a(-1.0f);
            f9869c = -1.0f;
            a(1.0f);
            f9870d = 1.0f;
        }

        public static void a(float f10) {
            if ((0.0f > f10 || f10 > 1.0f) && f10 != -1.0f) {
                F1.a.c("topRatio should be in [0..1] range or -1");
            }
        }

        public static String b(float f10) {
            if (f10 == 0.0f) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == f9868b) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == f9869c) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == f9870d) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return Float.compare(this.f9871a, ((a) obj).f9871a) == 0;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f9871a);
        }

        public final String toString() {
            return b(this.f9871a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9872a;

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f9872a == ((b) obj).f9872a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f9872a);
        }

        public final String toString() {
            int i10 = this.f9872a;
            if (i10 == 0) {
                return "LineHeightStyle.Mode.Fixed";
            }
            if (i10 == 1) {
                return "LineHeightStyle.Mode.Minimum";
            }
            return i10 == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9873a;

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.f9873a == ((c) obj).f9873a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f9873a);
        }

        public final String toString() {
            int i10 = this.f9873a;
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

    public f(float f10, int i10, int i11) {
        this.f9865a = f10;
        this.f9866b = i10;
        this.f9867c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        float f10 = fVar.f9865a;
        float f11 = a.f9868b;
        if (Float.compare(this.f9865a, f10) == 0) {
            if (this.f9866b == fVar.f9866b) {
                if (this.f9867c == fVar.f9867c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        float f10 = a.f9868b;
        return Integer.hashCode(this.f9867c) + W.a(this.f9866b, Float.hashCode(this.f9865a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        sb2.append((Object) a.b(this.f9865a));
        sb2.append(", trim=");
        String str2 = "Invalid";
        int i10 = this.f9866b;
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
        int i11 = this.f9867c;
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
