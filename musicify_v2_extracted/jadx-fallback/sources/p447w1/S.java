package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements java.util.Comparator<kotlin.Pair<? extends U0.d, ? extends java.util.List<p447w1.y>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p447w1.S f80126a = null;

    static {
            w1.S r0 = new w1.S
            r0.<init>()
            p447w1.S.f80126a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(kotlin.Pair<? extends U0.d, ? extends java.util.List<p447w1.y>> r2, kotlin.Pair<? extends U0.d, ? extends java.util.List<p447w1.y>> r3) {
            r1 = this;
            kotlin.Pair r2 = (kotlin.Pair) r2
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r1 = r2.getFirst()
            U0.d r1 = (U0.d) r1
            float r1 = r1.f21746b
            java.lang.Object r0 = r3.getFirst()
            U0.d r0 = (U0.d) r0
            float r0 = r0.f21746b
            int r1 = java.lang.Float.compare(r1, r0)
            if (r1 == 0) goto L1b
            return r1
        L1b:
            java.lang.Object r1 = r2.getFirst()
            U0.d r1 = (U0.d) r1
            float r1 = r1.f21748d
            java.lang.Object r2 = r3.getFirst()
            U0.d r2 = (U0.d) r2
            float r2 = r2.f21748d
            int r1 = java.lang.Float.compare(r1, r2)
            return r1
    }
}
