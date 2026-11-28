package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.E<Float> f5690a;

    public Q0(I.E e10) {
        this.f5690a = e10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q0)) {
            return false;
        }
        Q0 q2 = (Q0) obj;
        q2.getClass();
        return Float.compare(0.0f, 0.0f) == 0 && kotlin.jvm.internal.l.c(this.f5690a, q2.f5690a);
    }

    public final int hashCode() {
        return this.f5690a.hashCode() + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f5690a + ')';
    }
}
