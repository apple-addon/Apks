package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f26072c;

    public o0(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f26070a = r1
            r0.f26071b = r2
            r0.f26072c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof X8.o0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            X8.o0 r5 = (X8.o0) r5
            java.lang.String r1 = r5.f26070a
            java.lang.String r3 = r4.f26070a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f26071b
            java.lang.String r3 = r5.f26071b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.f26072c
            java.lang.String r5 = r5.f26072c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f26070a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f26071b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r3 = r3.f26072c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GroupingExtras(groupingRootId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f26070a
            r0.append(r1)
            java.lang.String r1 = ", groupingRootUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f26071b
            r0.append(r1)
            java.lang.String r1 = ", headerTitle="
            r0.append(r1)
            java.lang.String r2 = r2.f26072c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
