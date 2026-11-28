package C7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f1915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f1916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f1917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1918d;

    public a(java.lang.String r2, java.lang.String r3, java.util.ArrayList r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f1915a = r2
            r1.f1916b = r3
            r1.f1917c = r4
            r1.f1918d = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L33
        L3:
            boolean r0 = r3 instanceof C7.a
            if (r0 != 0) goto L8
            goto L31
        L8:
            C7.a r3 = (C7.a) r3
            java.lang.String r0 = r3.f1915a
            java.lang.String r1 = r2.f1915a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L31
        L15:
            java.lang.String r0 = r2.f1916b
            java.lang.String r1 = r3.f1916b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L31
        L20:
            java.util.ArrayList r0 = r2.f1917c
            java.util.ArrayList r1 = r3.f1917c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2b
            goto L31
        L2b:
            boolean r2 = r2.f1918d
            boolean r3 = r3.f1918d
            if (r2 == r3) goto L33
        L31:
            r2 = 0
            return r2
        L33:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f1915a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.f1916b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.ArrayList r1 = r2.f1917c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r2 = r2.f1918d
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollectionRelatedContent(key="
            r0.<init>(r1)
            java.lang.String r1 = r2.f1915a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f1916b
            r0.append(r1)
            java.lang.String r1 = ", entities="
            r0.append(r1)
            java.util.ArrayList r1 = r2.f1917c
            r0.append(r1)
            java.lang.String r1 = ", hasSeeAll="
            r0.append(r1)
            boolean r2 = r2.f1918d
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
