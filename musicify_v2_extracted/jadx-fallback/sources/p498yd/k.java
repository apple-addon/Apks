package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p164hd.I {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p478xd.c f85230b;

    public k(java.lang.Class<?> r1, p478xd.c r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f85230b = r2
            return
    }

    @Override // p164hd.I, p164hd.G
    public final boolean a(p164hd.G<?> r4) {
            r3 = this;
            java.lang.Class r0 = r4.getClass()
            java.lang.Class<yd.k> r1 = p498yd.k.class
            r2 = 0
            if (r0 != r1) goto L19
            yd.k r4 = (p498yd.k) r4
            java.lang.Class<?> r0 = r3.f59193a
            java.lang.Class<?> r1 = r4.f59193a
            if (r1 != r0) goto L19
            xd.c r4 = r4.f85230b
            xd.c r3 = r3.f85230b
            if (r4 != r3) goto L19
            r3 = 1
            return r3
        L19:
            return r2
    }

    @Override // p164hd.G
    public final p498yd.k b(java.lang.Class r2) {
            r1 = this;
            java.lang.Class<?> r0 = r1.f59193a
            if (r2 != r0) goto L5
            return r1
        L5:
            yd.k r0 = new yd.k
            xd.c r1 = r1.f85230b
            r0.<init>(r2, r1)
            return r0
    }

    @Override // p164hd.G
    public final java.lang.Object c(java.lang.Object r4) {
            r3 = this;
            xd.c r3 = r3.f85230b
            java.lang.reflect.Method r0 = r3.f83798j     // Catch: java.lang.Exception -> L13 java.lang.RuntimeException -> L38
            if (r0 != 0) goto Ld
            java.lang.reflect.Field r0 = r3.f83799k     // Catch: java.lang.Exception -> L13 java.lang.RuntimeException -> L38
            java.lang.Object r3 = r0.get(r4)     // Catch: java.lang.Exception -> L13 java.lang.RuntimeException -> L38
            return r3
        Ld:
            r1 = 0
            java.lang.Object r3 = r0.invoke(r4, r1)     // Catch: java.lang.Exception -> L13 java.lang.RuntimeException -> L38
            return r3
        L13:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Problem accessing property '"
            r1.<init>(r2)
            jd.e r3 = r3.f83792c
            java.lang.String r3 = r3.f61106a
            r1.append(r3)
            java.lang.String r3 = "': "
            r1.append(r3)
            java.lang.String r3 = r4.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3, r4)
            throw r0
        L38:
            r3 = move-exception
            throw r3
    }

    @Override // p164hd.G
    public final p498yd.k e() {
            r0 = this;
            return r0
    }
}
