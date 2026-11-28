package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f86235c = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f86236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86237b;

    public B(int i10) {
        this.f86236a = false;
        this.f86237b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        if (this.f86236a != b10.f86236a) {
            return false;
        }
        return this.f86237b == b10.f86237b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86237b) + (Boolean.hashCode(this.f86236a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f86236a + ", emojiSupportMatch=" + ((Object) C7025m.a(this.f86237b)) + ')';
    }

    public B(int i10, boolean z10) {
        this.f86236a = z10;
        this.f86237b = i10;
    }

    public B() {
        this(0, false);
    }
}
