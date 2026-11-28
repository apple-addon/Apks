package p807p0;

/* JADX INFO: renamed from: p0.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21329d0 {

    /* JADX INFO: renamed from: a */
    public final boolean f69267a;

    /* JADX INFO: renamed from: b */
    public final C21300D f69268b;

    /* JADX INFO: renamed from: c */
    public final C21297B f69269c;

    public C21329d0(boolean z10, C21300D c21300d, C21297B c21297b) {
        this.f69267a = z10;
        this.f69268b = c21300d;
        this.f69269c = c21297b;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC21348n m28084a() {
        C21297B c21297b = this.f69269c;
        int i10 = c21297b.f69171a;
        int i11 = c21297b.f69172b;
        if (i10 < i11) {
            return EnumC21348n.NOT_CROSSED;
        }
        return i10 > i11 ? EnumC21348n.CROSSED : EnumC21348n.COLLAPSED;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m28085b(C21329d0 c21329d0) {
        if (this.f69268b == null || c21329d0 == null || this.f69267a != c21329d0.f69267a) {
            return true;
        }
        C21297B c21297b = this.f69269c;
        C21297B c21297b2 = c21329d0.f69269c;
        return (c21297b.f69171a == c21297b2.f69171a && c21297b.f69172b == c21297b2.f69172b) ? false : true;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.f69267a + ", crossed=" + m28084a() + ", info=\n\t" + this.f69269c + ')';
    }
}
