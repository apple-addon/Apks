package p985z1;

/* JADX INFO: renamed from: z1.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25644B {

    /* JADX INFO: renamed from: c */
    public static final C25644B f88150c = new C25644B();

    /* JADX INFO: renamed from: a */
    public final boolean f88151a;

    /* JADX INFO: renamed from: b */
    public final int f88152b;

    public C25644B(int i10) {
        this.f88151a = false;
        this.f88152b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25644B)) {
            return false;
        }
        C25644B c25644b = (C25644B) obj;
        if (this.f88151a != c25644b.f88151a) {
            return false;
        }
        return this.f88152b == c25644b.f88152b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f88152b) + (Boolean.hashCode(this.f88151a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f88151a + ", emojiSupportMatch=" + ((Object) C25682m.m32030a(this.f88152b)) + ')';
    }

    public C25644B(int i10, boolean z10) {
        this.f88151a = z10;
        this.f88152b = i10;
    }

    public C25644B() {
        this(0, false);
    }
}
