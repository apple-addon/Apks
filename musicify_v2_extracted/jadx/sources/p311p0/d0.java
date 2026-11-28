package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f67588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f67589c;

    public d0(boolean z10, D d10, B b10) {
        this.f67587a = z10;
        this.f67588b = d10;
        this.f67589c = b10;
    }

    public final EnumC5631n a() {
        B b10 = this.f67589c;
        int i10 = b10.f67491a;
        int i11 = b10.f67492b;
        if (i10 < i11) {
            return EnumC5631n.NOT_CROSSED;
        }
        return i10 > i11 ? EnumC5631n.CROSSED : EnumC5631n.COLLAPSED;
    }

    public final boolean b(d0 d0Var) {
        if (this.f67588b == null || d0Var == null || this.f67587a != d0Var.f67587a) {
            return true;
        }
        B b10 = this.f67589c;
        B b11 = d0Var.f67589c;
        return (b10.f67491a == b11.f67491a && b10.f67492b == b11.f67492b) ? false : true;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.f67587a + ", crossed=" + a() + ", info=\n\t" + this.f67589c + ')';
    }
}
