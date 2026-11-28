package p086di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements java.util.Comparator<java.lang.Comparable<? super java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p086di.b f56889a = null;

    static {
            di.b r0 = new di.b
            r0.<init>()
            p086di.b.f56889a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Comparable<? super java.lang.Object> r1, java.lang.Comparable<? super java.lang.Object> r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r1.compareTo(r2)
            return r0
    }

    @Override // java.util.Comparator
    public final java.util.Comparator<java.lang.Comparable<? super java.lang.Object>> reversed() {
            r0 = this;
            di.c r0 = p086di.c.f56890a
            return r0
    }
}
