package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f77385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.view.View f77386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList<p433v5.p> f77387c;

    @java.lang.Deprecated
    public v() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f77385a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f77387c = r0
            return
    }

    public v(android.view.View r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f77385a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f77387c = r0
            r1.f77386b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p433v5.v
            if (r0 == 0) goto L18
            v5.v r3 = (p433v5.v) r3
            android.view.View r0 = r3.f77386b
            android.view.View r1 = r2.f77386b
            if (r1 != r0) goto L18
            java.util.HashMap r2 = r2.f77385a
            java.util.HashMap r3 = r3.f77385a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            android.view.View r0 = r1.f77386b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.HashMap r1 = r1.f77385a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransitionValues@"
            r0.<init>(r1)
            int r1 = r5.hashCode()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = ":\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "    view = "
            java.lang.StringBuilder r0 = A.e.e(r0, r1)
            android.view.View r1 = r5.f77386b
            r0.append(r1)
            java.lang.String r1 = "\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "    values:"
            java.lang.String r0 = A.c.d(r0, r2)
            java.util.HashMap r5 = r5.f77385a
            java.util.Set r2 = r5.keySet()
            java.util.Iterator r2 = r2.iterator()
        L3f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6f
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = "    "
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ": "
            r4.append(r0)
            java.lang.Object r0 = r5.get(r3)
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            goto L3f
        L6f:
            return r0
    }
}
