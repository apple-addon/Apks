package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G9.b f5145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G9.f f5146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G9.e f5147c;

    public a() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r1, r0)
            return
    }

    public /* synthetic */ a(G9.b r3, G9.f r4, int r5) {
            r2 = this;
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r1
        Lb:
            r2.<init>(r3, r4, r1)
            return
    }

    public a(G9.b r1, G9.f r2, G9.e r3) {
            r0 = this;
            r0.<init>()
            r0.f5145a = r1
            r0.f5146b = r2
            r0.f5147c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof G9.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G9.a r5 = (G9.a) r5
            G9.b r1 = r5.f5145a
            G9.b r3 = r4.f5145a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            G9.f r1 = r4.f5146b
            G9.f r3 = r5.f5146b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            G9.e r4 = r4.f5147c
            G9.e r5 = r5.f5147c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            G9.b r1 = r3.f5145a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            G9.f r2 = r3.f5146b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            G9.e r3 = r3.f5147c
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
            java.lang.String r1 = "AnthemData(anthemError="
            r0.<init>(r1)
            G9.b r1 = r2.f5145a
            r0.append(r1)
            java.lang.String r1 = ", anthemSafetyMessage="
            r0.append(r1)
            G9.f r1 = r2.f5146b
            r0.append(r1)
            java.lang.String r1 = ", anthemRevisionData="
            r0.append(r1)
            G9.e r2 = r2.f5147c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
