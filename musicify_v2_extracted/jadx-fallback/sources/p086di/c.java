package p086di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements java.util.Comparator<java.lang.Comparable<? super java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p086di.c f56890a = null;

    static {
            di.c r0 = new di.c
            r0.<init>()
            p086di.c.f56890a = r0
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
            int r0 = r2.compareTo(r1)
            return r0
    }

    @Override // java.util.Comparator
    public final java.util.Comparator<java.lang.Comparable<? super java.lang.Object>> reversed() {
            r0 = this;
            di.b r0 = p086di.b.f56889a
            return r0
    }
}
