package p236l3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p254m3.a f63417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.p f63418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p236l3.b f63419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p236l3.c f63420d;

    public f(p254m3.a r3, O1.p r4, p236l3.b r5, p236l3.c r6, int r7) {
            r2 = this;
            r0 = r7 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r7 & 4
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r7 = r7 & 16
            if (r7 == 0) goto L10
            r6 = r1
        L10:
            r2.<init>()
            r2.f63417a = r3
            r2.f63418b = r4
            r2.f63419c = r5
            r2.f63420d = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p236l3.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l3.f r5 = (p236l3.f) r5
            m3.a r1 = r5.f63417a
            m3.a r3 = r4.f63417a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            O1.p r1 = r4.f63418b
            O1.p r3 = r5.f63418b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            l3.b r1 = r4.f63419c
            l3.b r3 = r5.f63419c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            r5.getClass()
            r5.getClass()
            l3.c r4 = r4.f63420d
            l3.c r1 = r5.f63420d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 != 0) goto L3e
            return r2
        L3e:
            r5.getClass()
            return r0
    }

    public final int hashCode() {
            r4 = this;
            m3.a r0 = r4.f63417a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            r1 = 0
            O1.p r2 = r4.f63418b
            if (r2 == 0) goto L14
            long r2 = r2.f14410a
            int r2 = java.lang.Long.hashCode(r2)
            goto L15
        L14:
            r2 = r1
        L15:
            int r0 = r0 + r2
            int r0 = r0 * 31
            l3.b r2 = r4.f63419c
            if (r2 == 0) goto L23
            int r2 = r2.f63408a
            int r2 = java.lang.Integer.hashCode(r2)
            goto L24
        L23:
            r2 = r1
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            l3.c r4 = r4.f63420d
            if (r4 == 0) goto L31
            int r4 = r4.f63409a
            int r1 = java.lang.Integer.hashCode(r4)
        L31:
            int r0 = r0 + r1
            int r0 = r0 * 31
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextStyle(color="
            r0.<init>(r1)
            m3.a r1 = r2.f63417a
            r0.append(r1)
            java.lang.String r1 = ", fontSize="
            r0.append(r1)
            O1.p r1 = r2.f63418b
            r0.append(r1)
            java.lang.String r1 = ", fontWeight="
            r0.append(r1)
            l3.b r1 = r2.f63419c
            r0.append(r1)
            java.lang.String r1 = ", fontStyle=null, textDecoration=null, textAlign="
            r0.append(r1)
            l3.c r2 = r2.f63420d
            r0.append(r2)
            java.lang.String r2 = ", fontFamily=null)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
