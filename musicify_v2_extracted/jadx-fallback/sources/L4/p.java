package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements java.util.function.Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(java.lang.Object r2) {
            r1 = this;
            B3.a r2 = (B3.a) r2
            float r1 = r2.f838e
            r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L11
            int r1 = r2.f839f
            r2 = 1
            if (r1 != r2) goto L11
            return r2
        L11:
            r1 = 0
            return r1
    }
}
