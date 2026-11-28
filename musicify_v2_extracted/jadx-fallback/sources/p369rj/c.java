package p369rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p348qj.p implements Bi.c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p369rj.c a(p087dj.c r10, p408tj.c r11, Ei.D r12, java.io.InputStream r13) {
                java.lang.String r0 = "fqName"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.String r0 = "module"
                kotlin.jvm.internal.l.g(r12, r0)
                Zi.a r0 = Zi.a.f28593f     // Catch: java.lang.Throwable -> L51
                Zi.a r0 = Zi.a.C0326a.a(r13)     // Catch: java.lang.Throwable -> L51
                java.lang.String r1 = "ourVersion"
                Zi.a r2 = Zi.a.f28593f     // Catch: java.lang.Throwable -> L51
                kotlin.jvm.internal.l.g(r2, r1)     // Catch: java.lang.Throwable -> L51
                int r1 = r0.f29133c     // Catch: java.lang.Throwable -> L51
                int r3 = r2.f29133c     // Catch: java.lang.Throwable -> L51
                int r4 = r2.f29132b     // Catch: java.lang.Throwable -> L51
                int r5 = r0.f29132b     // Catch: java.lang.Throwable -> L51
                if (r5 != 0) goto L26
                if (r4 != 0) goto L54
                if (r1 != r3) goto L54
                goto L2a
            L26:
                if (r5 != r4) goto L54
                if (r1 > r3) goto L54
            L2a:
                ej.f r1 = new ej.f     // Catch: java.lang.Throwable -> L51
                r1.<init>()     // Catch: java.lang.Throwable -> L51
                Zi.b.a(r1)     // Catch: java.lang.Throwable -> L51
                Yi.l$a r3 = Yi.l.l     // Catch: java.lang.Throwable -> L51
                r3.getClass()     // Catch: java.lang.Throwable -> L51
                ej.d r4 = new ej.d     // Catch: java.lang.Throwable -> L51
                r4.<init>(r13)     // Catch: java.lang.Throwable -> L51
                java.lang.Object r1 = r3.a(r4, r1)     // Catch: java.lang.Throwable -> L51
                ej.p r1 = (p109ej.p) r1     // Catch: java.lang.Throwable -> L51
                r3 = 0
                r4.a(r3)     // Catch: p109ej.j -> L4c java.lang.Throwable -> L51
                p109ej.b.b(r1)     // Catch: java.lang.Throwable -> L51
                Yi.l r1 = (Yi.l) r1     // Catch: java.lang.Throwable -> L51
                goto L55
            L4c:
                r0 = move-exception
                r10 = r0
                r10.f57396a = r1     // Catch: java.lang.Throwable -> L51
                throw r10     // Catch: java.lang.Throwable -> L51
            L51:
                r0 = move-exception
                r10 = r0
                goto L97
            L54:
                r1 = 0
            L55:
                kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Throwable -> L51
                r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L51
                r13.close()
                java.lang.Object r13 = r3.component1()
                r8 = r13
                Yi.l r8 = (Yi.l) r8
                java.lang.Object r13 = r3.component2()
                r9 = r13
                Zi.a r9 = (Zi.a) r9
                if (r8 == 0) goto L76
                rj.c r4 = new rj.c
                r5 = r10
                r6 = r11
                r7 = r12
                r4.<init>(r5, r6, r7, r8, r9)
                return r4
            L76:
                java.lang.UnsupportedOperationException r10 = new java.lang.UnsupportedOperationException
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r12 = "Kotlin built-in definition format version is not supported: expected "
                r11.<init>(r12)
                r11.append(r2)
                java.lang.String r12 = ", actual "
                r11.append(r12)
                r11.append(r9)
                java.lang.String r12 = ". Please update Kotlin"
                r11.append(r12)
                java.lang.String r11 = r11.toString()
                r10.<init>(r11)
                throw r10
            L97:
                throw r10     // Catch: java.lang.Throwable -> L98
            L98:
                r0 = move-exception
                r11 = r0
                Bd.c.g(r13, r10)
                throw r11
        }
    }

    @Override // Hi.P, Hi.AbstractC1219s
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "builtins package fragment for "
            r0.<init>(r1)
            dj.c r1 = r2.f6418e
            r0.append(r1)
            java.lang.String r1 = " from "
            r0.append(r1)
            Ei.D r2 = p232kj.d.j(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
