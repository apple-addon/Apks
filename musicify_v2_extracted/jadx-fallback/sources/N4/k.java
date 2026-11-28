package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<N4.g> f12820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12821b;

    public k(java.util.ArrayList r2, boolean r3) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Le
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r1.f12820a = r2
            goto L19
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            java.util.List r2 = java.util.Collections.unmodifiableList(r0)
            r1.f12820a = r2
        L19:
            r1.f12821b = r3
            return
    }

    public static N4.k a(android.os.Bundle r7) {
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "routes"
            java.util.ArrayList r2 = r7.getParcelableArrayList(r2)
            r3 = 0
            if (r2 == 0) goto L2e
            r4 = r3
        L13:
            int r5 = r2.size()
            if (r4 >= r5) goto L2e
            java.lang.Object r5 = r2.get(r4)
            android.os.Bundle r5 = (android.os.Bundle) r5
            if (r5 == 0) goto L27
            N4.g r6 = new N4.g
            r6.<init>(r5)
            goto L28
        L27:
            r6 = r0
        L28:
            r1.add(r6)
            int r4 = r4 + 1
            goto L13
        L2e:
            java.lang.String r0 = "supportsDynamicGroupRoute"
            boolean r7 = r7.getBoolean(r0, r3)
            N4.k r0 = new N4.k
            r0.<init>(r1, r7)
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaRouteProviderDescriptor{ routes="
            r0.<init>(r1)
            java.util.List<N4.g> r5 = r5.f12820a
            java.lang.Object[] r1 = r5.toArray()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", isValid="
            r0.append(r1)
            int r1 = r5.size()
            r2 = 0
            r3 = r2
        L1f:
            if (r3 >= r1) goto L33
            java.lang.Object r4 = r5.get(r3)
            N4.g r4 = (N4.g) r4
            if (r4 == 0) goto L34
            boolean r4 = r4.e()
            if (r4 != 0) goto L30
            goto L34
        L30:
            int r3 = r3 + 1
            goto L1f
        L33:
            r2 = 1
        L34:
            java.lang.String r5 = " }"
            java.lang.String r5 = J3.C1340h.b(r0, r2, r5)
            return r5
    }
}
