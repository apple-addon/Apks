package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f14657i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f14658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f14661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f14662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14663f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14664g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14665h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14666i;

        public final L a() {
            return new L(this.f14658a, this.f14659b, this.f14660c, this.f14661d, this.f14662e, this.f14663f, this.f14664g, this.f14665h, this.f14666i);
        }
    }

    public L() {
        throw null;
    }

    public L(boolean z10, boolean z11, int i10, boolean z12, boolean z13, int i11, int i12, int i13, int i14) {
        this.f14649a = z10;
        this.f14650b = z11;
        this.f14651c = i10;
        this.f14652d = z12;
        this.f14653e = z13;
        this.f14654f = i11;
        this.f14655g = i12;
        this.f14656h = i13;
        this.f14657i = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return this.f14649a == l.f14649a && this.f14650b == l.f14650b && this.f14651c == l.f14651c && this.f14652d == l.f14652d && this.f14653e == l.f14653e && this.f14654f == l.f14654f && this.f14655g == l.f14655g && this.f14656h == l.f14656h && this.f14657i == l.f14657i;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f14649a ? 1 : 0) * 31) + (this.f14650b ? 1 : 0)) * 31) + this.f14651c) * 923521) + (this.f14652d ? 1 : 0)) * 31) + (this.f14653e ? 1 : 0)) * 31) + this.f14654f) * 31) + this.f14655g) * 31) + this.f14656h) * 31) + this.f14657i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(L.class.getSimpleName());
        sb2.append("(");
        if (this.f14649a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f14650b) {
            sb2.append("restoreState ");
        }
        int i10 = this.f14657i;
        int i11 = this.f14656h;
        int i12 = this.f14655g;
        int i13 = this.f14654f;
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
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
