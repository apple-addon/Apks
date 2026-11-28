package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f80114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.p<T, T, T> f80115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80116c;

    public K() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public /* synthetic */ K(java.lang.String r2) {
            r1 = this;
            w1.J r0 = p447w1.J.f80113a
            r1.<init>(r2, r0)
            return
    }

    public K(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            r1 = 1
            r0.f80116c = r1
            return
    }

    public K(java.lang.String r1, p308oi.p<? super T, ? super T, ? extends T> r2) {
            r0 = this;
            r0.<init>()
            r0.f80114a = r1
            r0.f80115b = r2
            return
    }

    public K(java.lang.String r1, boolean r2, p308oi.p r3) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f80116c = r2
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AccessibilityKey: "
            r0.<init>(r1)
            java.lang.String r2 = r2.f80114a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
