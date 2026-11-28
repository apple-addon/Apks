package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f85073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f85074d;

    public v(int r2, long r3, long r5, java.lang.String r7) {
            r1 = this;
            java.lang.String r0 = "contentDescription"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f85071a = r3
            r1.f85072b = r2
            r1.f85073c = r5
            r1.f85074d = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L33
        L3:
            boolean r0 = r5 instanceof p493y7.v
            if (r0 != 0) goto L8
            goto L31
        L8:
            y7.v r5 = (p493y7.v) r5
            long r0 = r5.f85071a
            long r2 = r4.f85071a
            boolean r0 = V0.C2558y.c(r2, r0)
            if (r0 != 0) goto L15
            goto L31
        L15:
            int r0 = r4.f85072b
            int r1 = r5.f85072b
            if (r0 == r1) goto L1c
            goto L31
        L1c:
            long r0 = r4.f85073c
            long r2 = r5.f85073c
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L27
            goto L31
        L27:
            java.lang.String r4 = r4.f85074d
            java.lang.String r5 = r5.f85074d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L33
        L31:
            r4 = 0
            return r4
        L33:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f85071a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r4.f85072b
            int r0 = I.W.a(r2, r0, r1)
            long r2 = r4.f85073c
            int r0 = F9.h.b(r0, r1, r2)
            java.lang.String r4 = r4.f85074d
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f85071a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r4.f85073c
            java.lang.String r1 = V0.C2558y.i(r1)
            java.lang.String r2 = "SwipeActionVisuals(background="
            java.lang.String r3 = ", iconRes="
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            int r2 = r4.f85072b
            r0.append(r2)
            java.lang.String r2 = ", iconColor="
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = ", contentDescription="
            r0.append(r1)
            java.lang.String r4 = r4.f85074d
            java.lang.String r1 = ")"
            java.lang.String r4 = J3.B.a(r0, r4, r1)
            return r4
    }
}
