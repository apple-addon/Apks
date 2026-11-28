package Ta;

/* JADX INFO: renamed from: Ta.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2376a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum f21256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC2378c f21257b;

    public C2376a(Enum r10, EnumC2378c status) {
        kotlin.jvm.internal.l.g(status, "status");
        this.f21256a = r10;
        this.f21257b = status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2376a)) {
            return false;
        }
        C2376a c2376a = (C2376a) obj;
        return kotlin.jvm.internal.l.c(this.f21256a, c2376a.f21256a) && this.f21257b == c2376a.f21257b;
    }

    public final int hashCode() {
        Enum r10 = this.f21256a;
        return this.f21257b.hashCode() + ((r10 == null ? 0 : r10.hashCode()) * 31);
    }

    public final String toString() {
        return "AnimationPhase(state=" + this.f21256a + ", status=" + this.f21257b + ")";
    }
}
