package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f28139c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28141b;

    static {
            java.lang.String r0 = "^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            Z3.z.f28139c = r0
            return
    }

    public z() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f28140a = r0
            r1.f28141b = r0
            return
    }

    public final boolean a(java.lang.String r5) {
            r4 = this;
            java.util.regex.Pattern r0 = Z3.z.f28139c
            java.util.regex.Matcher r5 = r0.matcher(r5)
            boolean r0 = r5.find()
            if (r0 == 0) goto L2b
            r0 = 1
            java.lang.String r1 = r5.group(r0)     // Catch: java.lang.NumberFormatException -> L2b
            int r2 = C3.d0.f1720a     // Catch: java.lang.NumberFormatException -> L2b
            r2 = 16
            int r1 = java.lang.Integer.parseInt(r1, r2)     // Catch: java.lang.NumberFormatException -> L2b
            r3 = 2
            java.lang.String r5 = r5.group(r3)     // Catch: java.lang.NumberFormatException -> L2b
            int r5 = java.lang.Integer.parseInt(r5, r2)     // Catch: java.lang.NumberFormatException -> L2b
            if (r1 > 0) goto L26
            if (r5 <= 0) goto L2b
        L26:
            r4.f28140a = r1     // Catch: java.lang.NumberFormatException -> L2b
            r4.f28141b = r5     // Catch: java.lang.NumberFormatException -> L2b
            return r0
        L2b:
            r4 = 0
            return r4
    }

    public final void b(p509z3.z r10) {
            r9 = this;
            r0 = 0
            r1 = 0
            r10.getClass()
            Uf.E$b r2 = Uf.E.f22670b
            Uf.E$a r2 = new Uf.E$a
            r2.<init>()
            z3.z$a[] r3 = r10.f87227a
            int r4 = r3.length
            r5 = r1
        L10:
            if (r5 >= r4) goto L3d
            r6 = r3[r5]
            java.lang.Class r7 = r6.getClass()
            java.lang.Class<n4.e> r8 = p274n4.e.class
            boolean r7 = r8.isAssignableFrom(r7)
            if (r7 == 0) goto L34
            java.lang.Object r6 = r8.cast(r6)
            z3.z$a r6 = (z3.z.a) r6
            r7 = r6
            n4.e r7 = (p274n4.e) r7
            java.lang.String r7 = r7.f65697c
            java.lang.String r8 = "iTunSMPB"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L34
            goto L35
        L34:
            r6 = r0
        L35:
            if (r6 == 0) goto L3a
            r2.c(r6)
        L3a:
            int r5 = r5 + 1
            goto L10
        L3d:
            Uf.l0 r2 = r2.g()
            Uf.E$b r2 = r2.B(r1)
        L45:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5a
            java.lang.Object r3 = r2.next()
            n4.e r3 = (p274n4.e) r3
            java.lang.String r3 = r3.f65698d
            boolean r3 = r9.a(r3)
            if (r3 == 0) goto L45
            goto Laf
        L5a:
            Z3.y r2 = new Z3.y
            r2.<init>()
            java.lang.Class<n4.j> r3 = p274n4.j.class
            r10.getClass()
            Uf.E$b r4 = Uf.E.f22670b
            Uf.E$a r4 = new Uf.E$a
            r4.<init>()
            z3.z$a[] r10 = r10.f87227a
            int r5 = r10.length
            r6 = r1
        L6f:
            if (r6 >= r5) goto L93
            r7 = r10[r6]
            java.lang.Class r8 = r7.getClass()
            boolean r8 = r3.isAssignableFrom(r8)
            if (r8 == 0) goto L8a
            java.lang.Object r7 = r3.cast(r7)
            z3.z$a r7 = (z3.z.a) r7
            boolean r8 = r2.apply(r7)
            if (r8 == 0) goto L8a
            goto L8b
        L8a:
            r7 = r0
        L8b:
            if (r7 == 0) goto L90
            r4.c(r7)
        L90:
            int r6 = r6 + 1
            goto L6f
        L93:
            Uf.l0 r10 = r4.g()
            Uf.E$b r10 = r10.B(r1)
        L9b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r10.next()
            n4.j r0 = (p274n4.j) r0
            java.lang.String r0 = r0.f65712d
            boolean r0 = r9.a(r0)
            if (r0 == 0) goto L9b
        Laf:
            return
    }
}
