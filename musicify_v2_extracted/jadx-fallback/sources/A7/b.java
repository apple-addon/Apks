package A7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f354b;

    public b(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f353a = r1
            r0.f354b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof A7.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            A7.b r5 = (A7.b) r5
            java.lang.String r1 = r5.f353a
            java.lang.String r3 = r4.f353a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.f354b
            java.lang.String r5 = r5.f354b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f353a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f354b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RecordLabel(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f353a
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r2 = r2.f354b
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
