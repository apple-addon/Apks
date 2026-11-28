package p073D7;

/* JADX INFO: renamed from: D7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0800f {

    /* JADX INFO: renamed from: c */
    public static final C0800f f2688c = new C0800f(false, false);

    /* JADX INFO: renamed from: a */
    public final boolean f2689a;

    /* JADX INFO: renamed from: b */
    public final boolean f2690b;

    public C0800f(boolean z10, boolean z11) {
        this.f2689a = z10;
        this.f2690b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0800f)) {
            return false;
        }
        C0800f c0800f = (C0800f) obj;
        return this.f2689a == c0800f.f2689a && this.f2690b == c0800f.f2690b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2690b) + (Boolean.hashCode(this.f2689a) * 31);
    }

    public final String toString() {
        return "QueueCapabilityState(canPrependToQueue=" + this.f2689a + ", canAddToQueueSection=" + this.f2690b + ")";
    }
}
