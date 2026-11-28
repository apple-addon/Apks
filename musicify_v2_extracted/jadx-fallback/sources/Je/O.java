package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends Je.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f9345a;

    public O(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f9345a = r1
            return
    }

    @Override // Je.P
    public final int a() {
            r0 = this;
            r0 = 3
            return r0
    }

    @Override // java.lang.Comparable
    public final int compareTo(java.lang.Object r3) {
            r2 = this;
            Je.P r3 = (Je.P) r3
            int r0 = r3.a()
            r1 = 3
            if (r1 == r0) goto Lf
            int r2 = r3.a()
            int r1 = r1 - r2
            return r1
        Lf:
            Je.O r3 = (Je.O) r3
            java.lang.String r3 = r3.f9345a
            int r0 = r3.length()
            java.lang.String r2 = r2.f9345a
            int r1 = r2.length()
            if (r1 == r0) goto L29
            int r3 = r3.length()
            int r2 = r2.length()
            int r2 = r2 - r3
            return r2
        L29:
            int r2 = r2.compareTo(r3)
            return r2
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            java.lang.Class r1 = r4.getClass()
            java.lang.Class<Je.O> r2 = Je.O.class
            if (r2 == r1) goto L11
            return r0
        L11:
            Je.O r4 = (Je.O) r4
            java.lang.String r3 = r3.f9345a
            java.lang.String r4 = r4.f9345a
            boolean r3 = r3.equals(r4)
            return r3
    }

    public final int hashCode() {
            r1 = this;
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r1.f9345a
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\""
            r0.<init>(r1)
            java.lang.String r2 = r2.f9345a
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
