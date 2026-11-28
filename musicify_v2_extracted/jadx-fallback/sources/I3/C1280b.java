package I3;

/* JADX INFO: renamed from: I3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1280b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I3.C1280b f7015b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.Object> f7016a;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            I3.b r1 = new I3.b
            r1.<init>(r0)
            I3.C1280b.f7015b = r1
            return
    }

    public C1280b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C1280b(java.util.HashMap r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            r0.f7016a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof I3.C1280b
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            I3.b r2 = (I3.C1280b) r2
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.f7016a
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.f7016a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.f7016a
            int r0 = r0.hashCode()
            return r0
    }
}
