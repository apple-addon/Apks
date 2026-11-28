package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi.U.a f85671a;

    public P(yi.U.a r1) {
            r0 = this;
            r0.<init>()
            r0.f85671a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            yi.U$a r11 = r11.f85671a
            r11.getClass()
            vi.l<java.lang.Object>[] r0 = yi.U.a.f85679g
            r1 = 0
            r0 = r0[r1]
            yi.j0$a r0 = r11.f85680c
            java.lang.Object r0 = r0.invoke()
            Ji.f r0 = (Ji.f) r0
            if (r0 == 0) goto L10b
            vi.l<java.lang.Object>[] r2 = yi.E.a.f85648b
            r1 = r2[r1]
            yi.j0$a r11 = r11.f85649a
            java.lang.Object r11 = r11.invoke()
            java.lang.String r1 = "getValue(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            Ji.j r11 = (Ji.j) r11
            Ji.a r11 = r11.f9419b
            java.util.concurrent.ConcurrentHashMap<dj.b, nj.l> r1 = r11.f9408c
            java.lang.Class<?> r2 = r0.f9412a
            dj.b r3 = Ki.C1633f.a(r2)
            java.lang.Object r4 = r1.get(r3)
            if (r4 != 0) goto L103
            dj.b r2 = Ki.C1633f.a(r2)
            Xi.a r4 = r0.f9413b
            Xi.a$a r5 = r4.f26433a
            Xi.a$a r6 = Xi.a.EnumC0281a.MULTIFILE_CLASS
            Wi.m r7 = r11.f9406a
            if (r5 != r6) goto La3
            r8 = 0
            if (r5 != r6) goto L49
            java.lang.String[] r4 = r4.f26435c
            goto L4a
        L49:
            r4 = r8
        L4a:
            if (r4 == 0) goto L50
            java.util.List r8 = p242la.C5335f0.d(r4)
        L50:
            if (r8 != 0) goto L54
            bi.x r8 = p042bi.x.f36258a
        L54:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r5 = r8.iterator()
        L5f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto La7
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            lj.b r6 = p249lj.b.c(r6)
            dj.c r8 = new dj.c
            r9 = 46
            java.lang.String r6 = r6.f64547a
            r10 = 47
            java.lang.String r6 = r6.replace(r10, r9)
            r8.<init>(r6)
            dj.b r6 = new dj.b
            dj.c r9 = r8.b()
            dj.d r8 = r8.f56897a
            dj.f r8 = r8.f()
            r6.<init>(r9, r8)
            qj.l r8 = r7.c()
            qj.m r8 = r8.f74443c
            cj.e r8 = Bf.d.d(r8)
            Ji.g r9 = r11.f9407b
            Wi.u r6 = Wi.t.a(r9, r6, r8)
            if (r6 == 0) goto L5f
            r4.add(r6)
            goto L5f
        La3:
            java.util.List r4 = Bd.c.l(r0)
        La7:
            Hi.u r11 = new Hi.u
            qj.l r5 = r7.c()
            Ei.D r5 = r5.f74442b
            dj.c r2 = r2.f56893a
            r11.<init>(r5, r2)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        Lbf:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Ld5
            java.lang.Object r6 = r4.next()
            Wi.u r6 = (Wi.u) r6
            sj.t r6 = r7.a(r11, r6)
            if (r6 == 0) goto Lbf
            r5.add(r6)
            goto Lbf
        Ld5:
            java.util.List r11 = p042bi.v.M0(r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "package "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = " ("
            r4.append(r2)
            r4.append(r0)
            r0 = 41
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            nj.l r11 = nj.b.a.a(r0, r11)
            java.lang.Object r0 = r1.putIfAbsent(r3, r11)
            if (r0 != 0) goto L102
            r4 = r11
            goto L103
        L102:
            r4 = r0
        L103:
            java.lang.String r11 = "getOrPut(...)"
            kotlin.jvm.internal.l.f(r4, r11)
            nj.l r4 = (p288nj.l) r4
            return r4
        L10b:
            nj.l$b r11 = nj.l.b.f66134b
            return r11
    }
}
