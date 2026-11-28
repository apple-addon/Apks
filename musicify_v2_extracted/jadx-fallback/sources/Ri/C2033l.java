package Ri;

/* JADX INFO: renamed from: Ri.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2033l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18401b;

    public /* synthetic */ C2033l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18400a = r2
            r0.f18401b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            r0 = 0
            java.lang.Object r1 = r13.f18401b
            int r13 = r13.f18400a
            switch(r13) {
                case 0: goto L10b;
                case 1: goto L41;
                case 2: goto L21;
                default: goto L8;
            }
        L8:
            yi.e0 r13 = new yi.e0
            yi.p r1 = (p503yi.AbstractC6943p) r1
            Ei.b r0 = r1.r()
            uj.z r0 = r0.getReturnType()
            kotlin.jvm.internal.l.d(r0)
            Bi.q r2 = new Bi.q
            r3 = 3
            r2.<init>(r1, r3)
            r13.<init>(r0, r2)
            return r13
        L21:
            sj.q r1 = (p388sj.q) r1
            java.util.Set r13 = r1.n()
            if (r13 != 0) goto L2a
            goto L40
        L2a:
            java.util.Set r0 = r1.m()
            sj.q$a r1 = r1.f75757c
            java.util.Set r1 = r1.e()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r1)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r13)
        L40:
            return r0
        L41:
            fj.q r1 = (p130fj.q) r1
            r1.getClass()
            fj.w r13 = r1.f58197d
            r13.getClass()
            fj.w r1 = new fj.w
            r1.<init>()
            java.lang.Class<fj.w> r2 = p130fj.w.class
            java.lang.reflect.Field[] r3 = r2.getDeclaredFields()
            kotlin.jvm.internal.b r3 = D1.c.s(r3)
        L5a:
            boolean r4 = r3.hasNext()
            r5 = 1
            if (r4 == 0) goto Le6
            java.lang.Object r4 = r3.next()
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
            int r6 = r4.getModifiers()
            r6 = r6 & 8
            if (r6 != 0) goto L5a
            r4.setAccessible(r5)
            java.lang.Object r6 = r4.get(r13)
            boolean r7 = r6 instanceof p368ri.a
            if (r7 == 0) goto L7d
            ri.a r6 = (p368ri.a) r6
            goto L7e
        L7d:
            r6 = r0
        L7e:
            if (r6 != 0) goto L81
            goto L5a
        L81:
            java.lang.String r7 = r4.getName()
            java.lang.String r8 = "getName(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.String r9 = "is"
            r10 = 0
            Gj.w.E(r7, r9, r10)
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            vi.d r7 = r7.b(r2)
            java.lang.String r9 = r4.getName()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "get"
            r11.<init>(r12)
            java.lang.String r12 = r4.getName()
            kotlin.jvm.internal.l.f(r12, r8)
            int r8 = r12.length()
            if (r8 <= 0) goto Lce
            char r8 = r12.charAt(r10)
            char r8 = java.lang.Character.toUpperCase(r8)
            java.lang.String r5 = r12.substring(r5)
            java.lang.String r10 = "substring(...)"
            kotlin.jvm.internal.l.f(r5, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            r10.append(r5)
            java.lang.String r12 = r10.toString()
        Lce:
            r11.append(r12)
            java.lang.String r5 = r11.toString()
            kotlin.jvm.internal.x r8 = new kotlin.jvm.internal.x
            r8.<init>(r7, r9, r5)
            V r5 = r6.f75148a
            fj.v r6 = new fj.v
            r6.<init>(r5, r1)
            r4.set(r1, r6)
            goto L5a
        Le6:
            int r13 = p130fj.q.f58196f
            java.util.Set r13 = r1.h()
            dj.c r0 = Bi.s.a.f1537p
            dj.c r2 = Bi.s.a.f1538q
            dj.c[] r0 = new p087dj.c[]{r0, r2}
            java.util.List r0 = p042bi.o.t(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashSet r13 = p042bi.L.u(r13, r0)
            r1.l(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            r1.f58231a = r5
            fj.q r13 = new fj.q
            r13.<init>(r1)
            return r13
        L10b:
            Ri.n r1 = (Ri.C2035n) r1
            Ui.g r13 = r1.f18415h
            java.util.ArrayList r13 = r13.getTypeParameters()
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r13, r2)
            r0.<init>(r2)
            java.util.Iterator r13 = r13.iterator()
        L122:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto L15f
            java.lang.Object r2 = r13.next()
            Ui.x r2 = (Ui.x) r2
            Qi.i r3 = r1.f18417k
            Qi.k r3 = r3.f15908b
            Ei.g0 r3 = r3.a(r2)
            if (r3 == 0) goto L13c
            r0.add(r3)
            goto L122
        L13c:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Parameter "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r2 = " surely belongs to class "
            r0.append(r2)
            Ui.g r1 = r1.f18415h
            r0.append(r1)
            java.lang.String r1 = ", so it must be resolved"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        L15f:
            return r0
    }
}
