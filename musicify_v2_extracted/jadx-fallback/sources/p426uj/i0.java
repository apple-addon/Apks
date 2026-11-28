package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {
    public static final p426uj.H a(p426uj.AbstractC6333z r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.o0 r0 = r3.K0()
            boolean r1 = r0 instanceof p426uj.H
            if (r1 == 0) goto L10
            uj.H r0 = (p426uj.H) r0
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L14
            return r0
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This is should be simple type: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final p426uj.H b(p426uj.H r7, java.util.List<? extends p426uj.d0> r8, p426uj.W r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "newArguments"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r9, r0)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L1c
            uj.W r0 = r7.U()
            if (r9 != r0) goto L1c
            return r7
        L1c:
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L27
            uj.H r7 = r7.P0(r9)
            return r7
        L27:
            boolean r0 = r7 instanceof wj.i
            if (r0 == 0) goto L46
            wj.i r7 = (wj.i) r7
            wj.i r0 = new wj.i
            java.lang.String[] r9 = r7.f82356g
            int r1 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r1)
            r6 = r9
            java.lang.String[] r6 = (java.lang.String[]) r6
            wj.g r2 = r7.f82352c
            uj.Y r1 = r7.f82351b
            wj.k r3 = r7.f82353d
            boolean r5 = r7.f82355f
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L46:
            r4 = r8
            uj.Y r8 = r7.n0()
            boolean r7 = r7.I0()
            r0 = 0
            uj.H r7 = p426uj.C.c(r9, r8, r4, r7, r0)
            return r7
    }

    public static p426uj.AbstractC6333z c(p426uj.AbstractC6333z r1, java.util.List r2, Fi.g r3, int r4) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            Fi.g r3 = r1.getAnnotations()
        L8:
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r1, r4)
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L19
            java.util.List r4 = r1.y()
            if (r2 != r4) goto L20
        L19:
            Fi.g r4 = r1.getAnnotations()
            if (r3 != r4) goto L20
            return r1
        L20:
            uj.W r4 = r1.U()
            boolean r0 = r3 instanceof Fi.o
            if (r0 == 0) goto L33
            r0 = r3
            Fi.o r0 = (Fi.o) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L33
            Fi.g$a$a r3 = Fi.g.a.f4448a
        L33:
            uj.W r3 = Gj.p.h(r4, r3)
            uj.o0 r1 = r1.K0()
            boolean r4 = r1 instanceof p426uj.AbstractC6327t
            if (r4 == 0) goto L52
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.H r4 = r1.f77077b
            uj.H r4 = b(r4, r2, r3)
            uj.H r1 = r1.f77078c
            uj.H r1 = b(r1, r2, r3)
            uj.o0 r1 = p426uj.C.a(r4, r1)
            return r1
        L52:
            boolean r4 = r1 instanceof p426uj.H
            if (r4 == 0) goto L5d
            uj.H r1 = (p426uj.H) r1
            uj.H r1 = b(r1, r2, r3)
            return r1
        L5d:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static /* synthetic */ p426uj.H d(p426uj.H r1, java.util.List r2, p426uj.W r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L8
            java.util.List r2 = r1.y()
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            uj.W r3 = r1.U()
        L10:
            uj.H r1 = b(r1, r2, r3)
            return r1
    }
}
