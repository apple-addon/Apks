package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N4.l f12822c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f12823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<java.lang.String> f12824b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ArrayList<java.lang.String> f12825a;

        public final N4.l a() {
                r3 = this;
                java.util.ArrayList<java.lang.String> r0 = r3.f12825a
                if (r0 != 0) goto L7
                N4.l r3 = N4.l.f12822c
                return r3
            L7:
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.util.ArrayList<java.lang.String> r1 = r3.f12825a
                java.lang.String r2 = "controlCategories"
                r0.putStringArrayList(r2, r1)
                N4.l r1 = new N4.l
                java.util.ArrayList<java.lang.String> r3 = r3.f12825a
                r1.<init>(r0, r3)
                return r1
        }
    }

    static {
            N4.l r0 = new N4.l
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r2 = 0
            r0.<init>(r1, r2)
            N4.l.f12822c = r0
            return
    }

    public l(android.os.Bundle r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f12823a = r1
            r0.f12824b = r2
            return
    }

    public static N4.l b(android.os.Bundle r2) {
            r0 = 0
            if (r2 == 0) goto L9
            N4.l r1 = new N4.l
            r1.<init>(r2, r0)
            return r1
        L9:
            return r0
    }

    public final void a() {
            r2 = this;
            java.util.List<java.lang.String> r0 = r2.f12824b
            if (r0 != 0) goto L1a
            android.os.Bundle r0 = r2.f12823a
            java.lang.String r1 = "controlCategories"
            java.util.ArrayList r0 = r0.getStringArrayList(r1)
            r2.f12824b = r0
            if (r0 == 0) goto L16
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
        L16:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.f12824b = r0
        L1a:
            return
    }

    public final java.util.ArrayList c() {
            r1 = this;
            r1.a()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<java.lang.String> r1 = r1.f12824b
            r0.<init>(r1)
            return r0
    }

    public final boolean d() {
            r0 = this;
            r0.a()
            java.util.List<java.lang.String> r0 = r0.f12824b
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof N4.l
            if (r0 == 0) goto L15
            N4.l r2 = (N4.l) r2
            r1.a()
            r2.a()
            java.util.List<java.lang.String> r1 = r1.f12824b
            java.util.List<java.lang.String> r2 = r2.f12824b
            boolean r1 = r1.equals(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            r0.a()
            java.util.List<java.lang.String> r0 = r0.f12824b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaRouteSelector{ controlCategories="
            r0.<init>(r1)
            java.util.ArrayList r2 = r2.c()
            java.lang.Object[] r2 = r2.toArray()
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = " }"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
