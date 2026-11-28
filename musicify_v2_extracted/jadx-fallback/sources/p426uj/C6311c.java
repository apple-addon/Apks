package p426uj;

/* JADX INFO: renamed from: uj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6311c {
    public static boolean a(p426uj.X r7, p484xj.g r8, uj.X.b r9) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "supertypesPolicy"
            kotlin.jvm.internal.l.g(r9, r0)
            vj.b r0 = r7.f77023c
            boolean r1 = r0.M(r8)
            r2 = 1
            if (r1 == 0) goto L19
            boolean r1 = r0.g0(r8)
            if (r1 == 0) goto L1f
        L19:
            boolean r1 = r0.a0(r8)
            if (r1 == 0) goto L20
        L1f:
            return r2
        L20:
            r7.b()
            java.util.ArrayDeque<xj.g> r1 = r7.f77027g
            kotlin.jvm.internal.l.d(r1)
            Dj.e r3 = r7.f77028h
            kotlin.jvm.internal.l.d(r3)
            r1.push(r8)
        L30:
            boolean r8 = r1.isEmpty()
            if (r8 != 0) goto L92
            java.lang.Object r8 = r1.pop()
            xj.g r8 = (p484xj.g) r8
            kotlin.jvm.internal.l.d(r8)
            boolean r4 = r3.add(r8)
            if (r4 == 0) goto L30
            boolean r4 = r0.g0(r8)
            if (r4 == 0) goto L4e
            uj.X$b$c r4 = uj.X.b.c.f77030a
            goto L4f
        L4e:
            r4 = r9
        L4f:
            uj.X$b$c r5 = uj.X.b.c.f77030a
            boolean r5 = kotlin.jvm.internal.l.c(r4, r5)
            if (r5 != 0) goto L58
            goto L59
        L58:
            r4 = 0
        L59:
            if (r4 != 0) goto L5c
            goto L30
        L5c:
            uj.Y r8 = r0.z(r8)
            java.util.Collection r8 = r0.n(r8)
            java.util.Iterator r8 = r8.iterator()
        L68:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L30
            java.lang.Object r5 = r8.next()
            xj.f r5 = (p484xj.f) r5
            xj.g r5 = r4.a(r7, r5)
            boolean r6 = r0.M(r5)
            if (r6 == 0) goto L84
            boolean r6 = r0.g0(r5)
            if (r6 == 0) goto L8a
        L84:
            boolean r6 = r0.a0(r5)
            if (r6 == 0) goto L8e
        L8a:
            r7.a()
            return r2
        L8e:
            r1.add(r5)
            goto L68
        L92:
            r7.a()
            r7 = 0
            return r7
    }

    public static boolean b(p426uj.X r2, p484xj.g r3, p484xj.k r4) {
            vj.b r0 = r2.f77023c
            boolean r1 = r0.x(r3)
            if (r1 == 0) goto L9
            goto L1b
        L9:
            boolean r1 = r0.g0(r3)
            if (r1 == 0) goto L11
            r2 = 0
            return r2
        L11:
            boolean r2 = r2.f77022b
            if (r2 == 0) goto L1d
            boolean r2 = r0.c0(r3)
            if (r2 == 0) goto L1d
        L1b:
            r2 = 1
            return r2
        L1d:
            uj.Y r2 = r0.z(r3)
            boolean r2 = r0.Z(r2, r4)
            return r2
    }
}
