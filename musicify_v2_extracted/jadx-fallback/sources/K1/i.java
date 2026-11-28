package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final K1.i f9875b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1.i f9876c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1.i f9877d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9878a;

    static {
            K1.i r0 = new K1.i
            r1 = 0
            r0.<init>(r1)
            K1.i.f9875b = r0
            K1.i r0 = new K1.i
            r1 = 1
            r0.<init>(r1)
            K1.i.f9876c = r0
            K1.i r0 = new K1.i
            r1 = 2
            r0.<init>(r1)
            K1.i.f9877d = r0
            return
    }

    public i(int r1) {
            r0 = this;
            r0.<init>()
            r0.f9878a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof K1.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.i r4 = (K1.i) r4
            int r4 = r4.f9878a
            int r3 = r3.f9878a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f9878a
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            int r4 = r4.f9878a
            if (r4 != 0) goto L7
            java.lang.String r4 = "TextDecoration.None"
            return r4
        L7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r4 & 1
            if (r1 == 0) goto L15
            java.lang.String r1 = "Underline"
            r0.add(r1)
        L15:
            r4 = r4 & 2
            if (r4 == 0) goto L1e
            java.lang.String r4 = "LineThrough"
            r0.add(r4)
        L1e:
            int r4 = r0.size()
            r1 = 1
            if (r4 != r1) goto L3b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "TextDecoration."
            r4.<init>(r1)
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            return r4
        L3b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "TextDecoration["
            r4.<init>(r1)
            java.lang.String r1 = ", "
            r2 = 0
            r3 = 62
            java.lang.String r0 = Q1.a.b(r0, r1, r2, r3)
            r1 = 93
            java.lang.String r4 = H.C1151a.f(r4, r0, r1)
            return r4
    }
}
