package p283ne;

/* JADX INFO: renamed from: ne.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5542q implements ke.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p283ne.C5542q f66044b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f66045a;

    static {
            ne.q r0 = new ne.q
            r1 = 0
            r0.<init>(r1)
            p283ne.C5542q.f66044b = r0
            return
    }

    public /* synthetic */ C5542q(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f66045a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p283ne.C5542q
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            ne.q r2 = (p283ne.C5542q) r2
            java.lang.String r1 = r1.f66045a
            java.lang.String r2 = r2.f66045a
            boolean r1 = p283ne.C5537l.a(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f66045a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }
}
