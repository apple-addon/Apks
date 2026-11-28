package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ni.s.a f13533a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ni.s.b f13534b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ni.s.c f13535c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.HashMap f13536d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r2, Ei.InterfaceC1082o r3, Ei.InterfaceC1078k r4) {
                r1 = this;
                if (r4 == 0) goto L7
                boolean r1 = Ni.s.c(r3, r4)
                return r1
            L7:
                r1 = 3
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r2 = 1
                r3 = 0
                r4 = 2
                java.lang.String r0 = "from"
                r1[r3] = r0
                java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1"
                r1[r2] = r3
                java.lang.String r2 = "isVisible"
                r1[r4] = r2
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>(r1)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                if (r3 == 0) goto L7
                boolean r0 = Ni.s.b(r1, r2, r3)
                return r0
            L7:
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                if (r3 == 0) goto L7
                boolean r0 = Ni.s.b(r1, r2, r3)
                return r0
            L7:
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
        }
    }

    static {
            Ni.s$a r0 = new Ni.s$a
            Ii.a r1 = Ii.a.f7826d
            r0.<init>(r1)
            Ni.s.f13533a = r0
            Ni.s$b r1 = new Ni.s$b
            Ii.c r2 = Ii.c.f7828d
            r1.<init>(r2)
            Ni.s.f13534b = r1
            Ni.s$c r2 = new Ni.s$c
            Ii.b r3 = Ii.b.f7827d
            r2.<init>(r3)
            Ni.s.f13535c = r2
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            Ni.s.f13536d = r3
            Ei.q0 r4 = r0.f3441a
            r3.put(r4, r0)
            Ei.q0 r0 = r1.f3441a
            r3.put(r0, r1)
            Ei.q0 r0 = r2.f3441a
            r3.put(r0, r2)
            return
    }

    public static /* synthetic */ void a(int r9) {
            r0 = 6
            r1 = 5
            if (r9 == r1) goto L9
            if (r9 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            r4 = 2
            if (r9 == r1) goto L13
            if (r9 == r0) goto L13
            r5 = r3
            goto L14
        L13:
            r5 = r4
        L14:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities"
            r7 = 0
            switch(r9) {
                case 1: goto L33;
                case 2: goto L2e;
                case 3: goto L29;
                case 4: goto L24;
                case 5: goto L21;
                case 6: goto L21;
                default: goto L1c;
            }
        L1c:
            java.lang.String r8 = "what"
            r5[r7] = r8
            goto L37
        L21:
            r5[r7] = r6
            goto L37
        L24:
            java.lang.String r8 = "visibility"
            r5[r7] = r8
            goto L37
        L29:
            java.lang.String r8 = "second"
            r5[r7] = r8
            goto L37
        L2e:
            java.lang.String r8 = "first"
            r5[r7] = r8
            goto L37
        L33:
            java.lang.String r8 = "from"
            r5[r7] = r8
        L37:
            java.lang.String r7 = "toDescriptorVisibility"
            r8 = 1
            if (r9 == r1) goto L41
            if (r9 == r0) goto L41
            r5[r8] = r6
            goto L43
        L41:
            r5[r8] = r7
        L43:
            if (r9 == r4) goto L56
            if (r9 == r3) goto L56
            r3 = 4
            if (r9 == r3) goto L53
            if (r9 == r1) goto L5a
            if (r9 == r0) goto L5a
            java.lang.String r3 = "isVisibleForProtectedAndPackage"
            r5[r4] = r3
            goto L5a
        L53:
            r5[r4] = r7
            goto L5a
        L56:
            java.lang.String r3 = "areInSamePackage"
            r5[r4] = r3
        L5a:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L68
            if (r9 == r0) goto L68
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L6d
        L68:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L6d:
            throw r9
    }

    public static boolean b(Ei.C1084q.b r2, Ei.InterfaceC1082o r3, Ei.InterfaceC1078k r4) {
            r0 = 1
            if (r4 == 0) goto L20
            int r1 = p151gj.h.f58874a
            boolean r1 = r3 instanceof Ei.InterfaceC1069b
            if (r1 == 0) goto L11
            r1 = r3
            Ei.b r1 = (Ei.InterfaceC1069b) r1
            Ei.b r1 = p151gj.h.t(r1)
            goto L12
        L11:
            r1 = r3
        L12:
            boolean r1 = c(r1, r4)
            if (r1 == 0) goto L19
            return r0
        L19:
            Ei.q$f r0 = Ei.C1084q.f3454c
            boolean r2 = r0.c(r2, r3, r4)
            return r2
        L20:
            a(r0)
            r2 = 0
            throw r2
    }

    public static boolean c(Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
            r0 = 0
            if (r2 == 0) goto L2e
            if (r3 == 0) goto L29
            java.lang.Class<Ei.I> r0 = Ei.I.class
            r1 = 0
            Ei.k r2 = p151gj.h.i(r2, r0, r1)
            Ei.I r2 = (Ei.I) r2
            Ei.k r3 = p151gj.h.i(r3, r0, r1)
            Ei.I r3 = (Ei.I) r3
            if (r3 == 0) goto L28
            if (r2 == 0) goto L28
            dj.c r2 = r2.c()
            dj.c r3 = r3.c()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L28
            r2 = 1
            return r2
        L28:
            return r1
        L29:
            r2 = 3
            a(r2)
            throw r0
        L2e:
            r2 = 2
            a(r2)
            throw r0
    }
}
