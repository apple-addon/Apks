package p298O4;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: O4.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4355L {

    /* JADX INFO: renamed from: a */
    public final boolean f14836a;

    /* JADX INFO: renamed from: b */
    public final boolean f14837b;

    /* JADX INFO: renamed from: c */
    public final int f14838c;

    /* JADX INFO: renamed from: d */
    public final boolean f14839d;

    /* JADX INFO: renamed from: e */
    public final boolean f14840e;

    /* JADX INFO: renamed from: f */
    public final int f14841f;

    /* JADX INFO: renamed from: g */
    public final int f14842g;

    /* JADX INFO: renamed from: h */
    public final int f14843h;

    /* JADX INFO: renamed from: i */
    public final int f14844i;

    /* JADX INFO: renamed from: O4.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f14845a;

        /* JADX INFO: renamed from: b */
        public boolean f14846b;

        /* JADX INFO: renamed from: c */
        public int f14847c;

        /* JADX INFO: renamed from: d */
        public boolean f14848d;

        /* JADX INFO: renamed from: e */
        public boolean f14849e;

        /* JADX INFO: renamed from: f */
        public int f14850f;

        /* JADX INFO: renamed from: g */
        public int f14851g;

        /* JADX INFO: renamed from: h */
        public int f14852h;

        /* JADX INFO: renamed from: i */
        public int f14853i;

        /* JADX INFO: renamed from: a */
        public final C4355L m6679a() {
            return new C4355L(this.f14845a, this.f14846b, this.f14847c, this.f14848d, this.f14849e, this.f14850f, this.f14851g, this.f14852h, this.f14853i);
        }
    }

    public C4355L() {
        throw null;
    }

    public C4355L(boolean z10, boolean z11, int i10, boolean z12, boolean z13, int i11, int i12, int i13, int i14) {
        this.f14836a = z10;
        this.f14837b = z11;
        this.f14838c = i10;
        this.f14839d = z12;
        this.f14840e = z13;
        this.f14841f = i11;
        this.f14842g = i12;
        this.f14843h = i13;
        this.f14844i = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4355L)) {
            return false;
        }
        C4355L c4355l = (C4355L) obj;
        return this.f14836a == c4355l.f14836a && this.f14837b == c4355l.f14837b && this.f14838c == c4355l.f14838c && this.f14839d == c4355l.f14839d && this.f14840e == c4355l.f14840e && this.f14841f == c4355l.f14841f && this.f14842g == c4355l.f14842g && this.f14843h == c4355l.f14843h && this.f14844i == c4355l.f14844i;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f14836a ? 1 : 0) * 31) + (this.f14837b ? 1 : 0)) * 31) + this.f14838c) * 923521) + (this.f14839d ? 1 : 0)) * 31) + (this.f14840e ? 1 : 0)) * 31) + this.f14841f) * 31) + this.f14842g) * 31) + this.f14843h) * 31) + this.f14844i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C4355L.class.getSimpleName());
        sb2.append("(");
        if (this.f14836a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f14837b) {
            sb2.append("restoreState ");
        }
        int i10 = this.f14844i;
        int i11 = this.f14843h;
        int i12 = this.f14842g;
        int i13 = this.f14841f;
        if (i13 != -1 || i12 != -1 || i11 != -1 || i10 != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(i13));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(i12));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(i11));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(i10));
            sb2.append(")");
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
