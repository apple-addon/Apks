package L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L.a f11307b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L.a f11308c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f11309a;

    static {
            L.a r0 = new L.a
            java.lang.String r1 = "text/*"
            r0.<init>(r1)
            L.a.f11307b = r0
            L.a r0 = new L.a
            java.lang.String r1 = "*/*"
            r0.<init>(r1)
            L.a.f11308c = r0
            return
    }

    public a(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f11309a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof L.a
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            L.a r2 = (L.a) r2
            java.lang.String r2 = r2.f11309a
            java.lang.String r1 = r1.f11309a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f11309a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaType(representation='"
            r0.<init>(r1)
            java.lang.String r2 = r2.f11309a
            java.lang.String r1 = "')"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
