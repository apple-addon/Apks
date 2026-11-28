package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f19211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19212b;

    public I(H h3, String str) {
        this.f19211a = h3;
        this.f19212b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return this.f19211a == i10.f19211a && kotlin.jvm.internal.l.c(this.f19212b, i10.f19212b);
    }

    public final int hashCode() {
        return this.f19212b.hashCode() + (this.f19211a.hashCode() * 31);
    }

    public final String toString() {
        return "InternalDebugTextInputState(textInput=" + this.f19211a + ", initialValue=" + this.f19212b + ")";
    }
}
