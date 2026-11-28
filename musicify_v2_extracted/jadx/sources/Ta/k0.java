package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2377b.d f21327a;

    public k0(AbstractC2377b.d dVar) {
        this.f21327a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && kotlin.jvm.internal.l.c(this.f21327a, ((k0) obj).f21327a);
    }

    public final int hashCode() {
        return this.f21327a.hashCode();
    }

    public final String toString() {
        return "PostProcessProperties(opacity=" + this.f21327a + ")";
    }
}
