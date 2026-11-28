package p464wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82342a = null;

        static {
                vi.s[] r0 = p445vi.s.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vi.s r1 = p445vi.s.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                vi.s r1 = p445vi.s.IN     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                vi.s r1 = p445vi.s.OUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                wi.c.a.f82342a = r0
                return
        }
    }

    public static final p503yi.e0 a(p503yi.C6951y r11, boolean r12) {
            bi.x r0 = p042bi.x.f36258a
            Ei.h r1 = r11.getDescriptor()
            if (r1 == 0) goto Ld7
            uj.Y r11 = r1.i()
            java.lang.String r1 = "getTypeConstructor(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            java.util.List r1 = r11.getParameters()
            java.lang.String r2 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            int r3 = r1.size()
            if (r3 != 0) goto Lba
            uj.W$a r1 = p426uj.W.f77019b
            r1.getClass()
            uj.W r1 = p426uj.W.f77020c
            yi.e0 r3 = new yi.e0
            java.util.List r4 = r11.getParameters()
            kotlin.jvm.internal.l.f(r4, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r0, r5)
            r2.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
            r5 = 0
        L40:
            boolean r6 = r0.hasNext()
            r7 = 0
            if (r6 == 0) goto Lb2
            java.lang.Object r6 = r0.next()
            int r8 = r5 + 1
            if (r5 < 0) goto Lae
            vi.r r6 = (p445vi.r) r6
            yi.e0 r9 = r6.f77889b
            if (r9 == 0) goto L57
            uj.z r7 = r9.f85726a
        L57:
            r9 = -1
            vi.s r6 = r6.f77888a
            if (r6 != 0) goto L5e
            r6 = r9
            goto L66
        L5e:
            int[] r10 = wi.c.a.f82342a
            int r6 = r6.ordinal()
            r6 = r10[r6]
        L66:
            if (r6 == r9) goto L98
            r5 = 1
            if (r6 == r5) goto L8d
            r5 = 2
            if (r6 == r5) goto L82
            r5 = 3
            if (r6 != r5) goto L7c
            uj.f0 r5 = new uj.f0
            uj.p0 r6 = p426uj.p0.OUT_VARIANCE
            kotlin.jvm.internal.l.d(r7)
            r5.<init>(r7, r6)
            goto La9
        L7c:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L82:
            uj.f0 r5 = new uj.f0
            uj.p0 r6 = p426uj.p0.IN_VARIANCE
            kotlin.jvm.internal.l.d(r7)
            r5.<init>(r7, r6)
            goto La9
        L8d:
            uj.f0 r5 = new uj.f0
            uj.p0 r6 = p426uj.p0.INVARIANT
            kotlin.jvm.internal.l.d(r7)
            r5.<init>(r7, r6)
            goto La9
        L98:
            uj.O r6 = new uj.O
            java.lang.Object r5 = r4.get(r5)
            java.lang.String r7 = "get(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            Ei.g0 r5 = (Ei.g0) r5
            r6.<init>(r5)
            r5 = r6
        La9:
            r2.add(r5)
            r5 = r8
            goto L40
        Lae:
            p042bi.o.z()
            throw r7
        Lb2:
            uj.H r11 = p426uj.C.c(r1, r11, r2, r12, r7)
            r3.<init>(r11, r7)
            return r3
        Lba:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Class declares "
            r12.<init>(r0)
            int r0 = r1.size()
            r12.append(r0)
            java.lang.String r0 = " type parameters, but 0 were provided."
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Ld7:
            yi.h0 r12 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot create type for an unsupported classifier: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = " ("
            r0.append(r11)
            java.lang.Class<yi.y> r11 = p503yi.C6951y.class
            r0.append(r11)
            r11 = 41
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            throw r12
    }
}
