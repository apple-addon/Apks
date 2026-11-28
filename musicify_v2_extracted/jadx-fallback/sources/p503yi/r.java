package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.C6951y f85786a;

    public r(p503yi.C6951y r1) {
            r0 = this;
            r0.<init>()
            r0.f85786a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            int r0 = p503yi.C6951y.f85798d
            yi.y r6 = r6.f85786a
            dj.b r0 = r6.A()
            java.lang.Object r1 = r6.f85800c
            java.lang.Object r1 = r1.getValue()
            yi.y$a r1 = (p503yi.C6951y.a) r1
            r1.getClass()
            vi.l<java.lang.Object>[] r2 = yi.E.a.f85648b
            r3 = 0
            r2 = r2[r3]
            yi.j0$a r1 = r1.f85649a
            java.lang.Object r1 = r1.invoke()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            Ji.j r1 = (Ji.j) r1
            qj.l r2 = r1.f9418a
            boolean r3 = r0.f56895c
            java.lang.Class<T> r6 = r6.f85799b
            if (r3 == 0) goto L3a
            java.lang.Class<kotlin.Metadata> r3 = kotlin.Metadata.class
            boolean r3 = r6.isAnnotationPresent(r3)
            if (r3 == 0) goto L3a
            Ei.e r2 = r2.b(r0)
            goto L40
        L3a:
            Ei.D r2 = r2.f74442b
            Ei.e r2 = Ei.C1087u.a(r2, r0)
        L40:
            if (r2 != 0) goto Lb3
            boolean r2 = r6.isSynthetic()
            if (r2 == 0) goto L4d
            Hi.q r6 = p503yi.C6951y.z(r0, r1)
            return r6
        L4d:
            Ji.f r2 = Ji.f.a.a(r6)
            if (r2 == 0) goto L5a
            Xi.a r2 = r2.f9413b
            if (r2 == 0) goto L5a
            Xi.a$a r2 = r2.f26433a
            goto L5b
        L5a:
            r2 = 0
        L5b:
            if (r2 != 0) goto L5f
            r3 = -1
            goto L67
        L5f:
            int[] r3 = p503yi.C6951y.b.f85812a
            int r4 = r2.ordinal()
            r3 = r3[r4]
        L67:
            r4 = 41
            java.lang.String r5 = " (kind = "
            switch(r3) {
                case -1: goto L96;
                case 0: goto L6e;
                case 1: goto L91;
                case 2: goto L91;
                case 3: goto L91;
                case 4: goto L91;
                case 5: goto L74;
                case 6: goto L96;
                default: goto L6e;
            }
        L6e:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L74:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown class: "
            r1.<init>(r3)
            r1.append(r6)
            r1.append(r5)
            r1.append(r2)
            r1.append(r4)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
        L91:
            Hi.q r6 = p503yi.C6951y.z(r0, r1)
            return r6
        L96:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unresolved class: "
            r1.<init>(r3)
            r1.append(r6)
            r1.append(r5)
            r1.append(r2)
            r1.append(r4)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
        Lb3:
            return r2
    }
}
