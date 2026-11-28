package p386S8;

/* JADX INFO: renamed from: S8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5757f {

    /* JADX INFO: renamed from: a */
    public final long f19431a;

    /* JADX INFO: renamed from: b */
    public final int f19432b;

    public C5757f(long j10, int i10) {
        this.f19431a = j10;
        this.f19432b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5757f)) {
            return false;
        }
        C5757f c5757f = (C5757f) obj;
        return this.f19431a == c5757f.f19431a && this.f19432b == c5757f.f19432b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19432b) + (Long.hashCode(this.f19431a) * 31);
    }

    public final String toString() {
        return "SubscriptionInfo(account=" + this.f19431a + ", state=" + this.f19432b + ")";
    }
}
