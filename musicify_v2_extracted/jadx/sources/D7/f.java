package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f2686c = new f(false, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2688b;

    public f(boolean z10, boolean z11) {
        this.f2687a = z10;
        this.f2688b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f2687a == fVar.f2687a && this.f2688b == fVar.f2688b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2688b) + (Boolean.hashCode(this.f2687a) * 31);
    }

    public final String toString() {
        return "QueueCapabilityState(canPrependToQueue=" + this.f2687a + ", canAddToQueueSection=" + this.f2688b + ")";
    }
}
