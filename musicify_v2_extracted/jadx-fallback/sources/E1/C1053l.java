package E1;

/* JADX INFO: renamed from: E1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1053l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E1.L f3135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E1.C1054m f3136b;

    public final E1.L a(java.util.List<? extends E1.InterfaceC1051j> r11) {
            r10 = this;
            r1 = 0
            r0 = r11
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Exception -> L6a
            int r0 = r0.size()     // Catch: java.lang.Exception -> L6a
            r2 = 0
            r3 = r1
        La:
            if (r2 >= r0) goto L21
            java.lang.Object r4 = r11.get(r2)     // Catch: java.lang.Exception -> L1e
            E1.j r4 = (E1.InterfaceC1051j) r4     // Catch: java.lang.Exception -> L1e
            E1.m r3 = r10.f3136b     // Catch: java.lang.Exception -> L1b
            r4.a(r3)     // Catch: java.lang.Exception -> L1b
            int r2 = r2 + 1
            r3 = r4
            goto La
        L1b:
            r0 = move-exception
            r1 = r4
            goto L6b
        L1e:
            r0 = move-exception
            r1 = r3
            goto L6b
        L21:
            E1.m r11 = r10.f3136b
            r11.getClass()
            z1.c r0 = new z1.c
            E1.C r11 = r11.f3137a
            java.lang.String r11 = r11.toString()
            r0.<init>(r11)
            E1.m r11 = r10.f3136b
            int r2 = r11.f3138b
            int r11 = r11.f3139c
            long r2 = Nj.C1727u0.d(r2, r11)
            z1.W r11 = new z1.W
            r11.<init>(r2)
            E1.L r4 = r10.f3135a
            long r4 = r4.f3072b
            boolean r4 = p507z1.W.h(r4)
            if (r4 != 0) goto L4b
            r1 = r11
        L4b:
            if (r1 == 0) goto L50
            long r1 = r1.f86329a
            goto L5c
        L50:
            int r11 = p507z1.W.f(r2)
            int r1 = p507z1.W.g(r2)
            long r1 = Nj.C1727u0.d(r11, r1)
        L5c:
            E1.m r11 = r10.f3136b
            z1.W r11 = r11.c()
            E1.L r3 = new E1.L
            r3.<init>(r0, r1, r11)
            r10.f3135a = r3
            return r3
        L6a:
            r0 = move-exception
        L6b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Error while applying EditCommand batch to buffer (length="
            r3.<init>(r5)
            E1.m r5 = r10.f3136b
            E1.C r5 = r5.f3137a
            int r5 = r5.a()
            r3.append(r5)
            java.lang.String r5 = ", composition="
            r3.append(r5)
            E1.m r5 = r10.f3136b
            z1.W r5 = r5.c()
            r3.append(r5)
            java.lang.String r5 = ", selection="
            r3.append(r5)
            E1.m r5 = r10.f3136b
            int r6 = r5.f3138b
            int r5 = r5.f3139c
            long r5 = Nj.C1727u0.d(r6, r5)
            java.lang.String r5 = p507z1.W.i(r5)
            r3.append(r5)
            java.lang.String r5 = "):"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r4.append(r3)
            r3 = 10
            r4.append(r3)
            r3 = r11
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            E1.k r8 = new E1.k
            r11 = 0
            r8.<init>(r1, r11, r10)
            r7 = 0
            r9 = 60
            java.lang.String r5 = "\n"
            r6 = 0
            p042bi.v.h0(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r10 = r4.toString()
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            r2.<init>(r10, r0)
            throw r2
    }
}
