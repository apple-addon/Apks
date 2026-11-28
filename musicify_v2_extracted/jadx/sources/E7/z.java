package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D7.d f3259a;

    public z(D7.d action) {
        kotlin.jvm.internal.l.g(action, "action");
        this.f3259a = action;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && kotlin.jvm.internal.l.c(this.f3259a, ((z) obj).f3259a);
    }

    public final int hashCode() {
        return this.f3259a.hashCode();
    }

    public final String toString() {
        return "Mutate(action=" + this.f3259a + ")";
    }
}
