package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z2.G0 f27640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p135g3.C4987a.C0691a f27642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p135g3.C4987a.b f27643d;

    public F(Z2.G0 r1, int r2, p135g3.C4987a.C0691a r3, p135g3.C4987a.b r4) {
            r0 = this;
            r0.<init>()
            r0.f27640a = r1
            r0.f27641b = r2
            r0.f27642c = r3
            r0.f27643d = r4
            return
    }

    public /* synthetic */ F(Z2.G0 r3, int r4, p135g3.C4987a.C0691a r5, p135g3.C4987a.b r6, int r7) {
            r2 = this;
            r0 = r7 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r5 = r1
        L6:
            r7 = r7 & 8
            if (r7 == 0) goto Lb
            r6 = r1
        Lb:
            r2.<init>(r3, r4, r5, r6)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Z2.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.F r5 = (Z2.F) r5
            Z2.G0 r1 = r5.f27640a
            Z2.G0 r3 = r4.f27640a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f27641b
            int r3 = r5.f27641b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            g3.a$a r1 = r4.f27642c
            g3.a$a r3 = r5.f27642c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L25
            return r2
        L25:
            g3.a$b r4 = r4.f27643d
            g3.a$b r5 = r5.f27643d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L30
            return r2
        L30:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            Z2.G0 r0 = r4.f27640a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r4.f27641b
            int r0 = I.W.a(r2, r0, r1)
            r2 = 0
            g3.a$a r3 = r4.f27642c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1c
        L16:
            int r3 = r3.f58554a
            int r3 = java.lang.Integer.hashCode(r3)
        L1c:
            int r0 = r0 + r3
            int r0 = r0 * r1
            g3.a$b r4 = r4.f27643d
            if (r4 != 0) goto L23
            goto L29
        L23:
            int r4 = r4.f58555a
            int r2 = java.lang.Integer.hashCode(r4)
        L29:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContainerSelector(type="
            r0.<init>(r1)
            Z2.G0 r1 = r2.f27640a
            r0.append(r1)
            java.lang.String r1 = ", numChildren="
            r0.append(r1)
            int r1 = r2.f27641b
            r0.append(r1)
            java.lang.String r1 = ", horizontalAlignment="
            r0.append(r1)
            g3.a$a r1 = r2.f27642c
            r0.append(r1)
            java.lang.String r1 = ", verticalAlignment="
            r0.append(r1)
            g3.a$b r2 = r2.f27643d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
