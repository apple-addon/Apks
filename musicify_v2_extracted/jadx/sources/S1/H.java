package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U f18985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18988f;

    public H() {
        this(false, false, null, false, false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return this.f18983a == h3.f18983a && this.f18984b == h3.f18984b && this.f18985c == h3.f18985c && this.f18986d == h3.f18986d && this.f18987e == h3.f18987e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18987e) + F9.j.b((this.f18985c.hashCode() + F9.j.b(Boolean.hashCode(this.f18983a) * 31, 31, this.f18984b)) * 31, 31, this.f18986d);
    }

    public H(boolean z10, boolean z11, U u9, boolean z12, boolean z13, int i10) {
        z10 = (i10 & 1) != 0 ? true : z10;
        z11 = (i10 & 2) != 0 ? true : z11;
        u9 = (i10 & 4) != 0 ? U.Inherit : u9;
        z12 = (i10 & 8) != 0 ? true : z12;
        z13 = (i10 & 16) != 0 ? true : z13;
        this.f18983a = z10;
        this.f18984b = z11;
        this.f18985c = u9;
        this.f18986d = z12;
        this.f18987e = z13;
        this.f18988f = "";
    }

    public /* synthetic */ H(int i10, boolean z10, boolean z11) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0);
    }

    public H(boolean z10, boolean z11, boolean z12) {
        this(z10, z11, U.Inherit, z12, true, 32);
    }
}
