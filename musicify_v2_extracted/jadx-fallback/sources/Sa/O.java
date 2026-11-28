package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f19223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f19225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Integer f19226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f19227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19228f;

    public O(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Integer r4, java.lang.String r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f19223a = r1
            r0.f19224b = r2
            r0.f19225c = r3
            r0.f19226d = r4
            r0.f19227e = r5
            r0.f19228f = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L49
        L3:
            boolean r0 = r3 instanceof Sa.O
            if (r0 != 0) goto L8
            goto L47
        L8:
            Sa.O r3 = (Sa.O) r3
            java.lang.String r0 = r3.f19223a
            java.lang.String r1 = r2.f19223a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L47
        L15:
            java.lang.String r0 = r2.f19224b
            java.lang.String r1 = r3.f19224b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L47
        L20:
            java.lang.String r0 = r2.f19225c
            java.lang.String r1 = r3.f19225c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L47
        L2b:
            java.lang.Integer r0 = r2.f19226d
            java.lang.Integer r1 = r3.f19226d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L36
            goto L47
        L36:
            java.lang.String r0 = r2.f19227e
            java.lang.String r1 = r3.f19227e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
            goto L47
        L41:
            boolean r2 = r2.f19228f
            boolean r3 = r3.f19228f
            if (r2 == r3) goto L49
        L47:
            r2 = 0
            return r2
        L49:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f19223a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r4.f19224b
            int r1 = J3.C.a(r1, r2, r3)
            java.lang.String r3 = r4.f19225c
            if (r3 != 0) goto L1a
            r3 = r0
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.Integer r3 = r4.f19226d
            if (r3 != 0) goto L26
            r3 = r0
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f19227e
            if (r3 != 0) goto L31
            goto L35
        L31:
            int r0 = r3.hashCode()
        L35:
            int r1 = r1 + r0
            int r1 = r1 * r2
            boolean r4 = r4.f19228f
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RenewalOptionUIData(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f19223a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f19224b
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f19225c
            r0.append(r1)
            java.lang.String r1 = ", descriptionColorRes="
            r0.append(r1)
            java.lang.Integer r1 = r2.f19226d
            r0.append(r1)
            java.lang.String r1 = ", trailingText="
            r0.append(r1)
            java.lang.String r1 = r2.f19227e
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r2 = r2.f19228f
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
