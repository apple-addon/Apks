package Z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends androidx.paging.AbstractC2935h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z6.f f28244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28245b;

    public f(Z6.f r1, boolean r2, int r3) {
            r0 = this;
            if (r2 == 0) goto L3
            goto L6
        L3:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L6:
            r0.<init>()
            r0.f28244a = r1
            r0.f28245b = r3
            return
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final androidx.paging.AbstractC2935h a() {
            r2 = this;
            Z7.e r0 = new Z7.e
            Z6.f r1 = r2.f28244a
            int r2 = r2.f28245b
            r0.<init>(r1, r2)
            r0.f28243g = r1
            return r0
    }
}
