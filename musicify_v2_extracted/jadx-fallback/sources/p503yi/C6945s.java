package p503yi;

/* JADX INFO: renamed from: yi.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6945s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.AbstractC6333z f85787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p503yi.C6951y.a f85788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p503yi.C6951y f85789c;

    public C6945s(p426uj.AbstractC6333z r1, p503yi.C6951y.a r2, p503yi.C6951y r3) {
            r0 = this;
            r0.<init>()
            r0.f85787a = r1
            r0.f85788b = r2
            r0.f85789c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            uj.z r0 = r5.f85787a
            uj.Y r0 = r0.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L82
            r1 = r0
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            java.lang.Class r1 = p503yi.p0.k(r1)
            yi.y$a r2 = r5.f85788b
            if (r1 == 0) goto L66
            yi.y r5 = r5.f85789c
            java.lang.Class<T> r3 = r5.f85799b
            java.lang.Class r3 = r3.getSuperclass()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            java.lang.Class<T> r5 = r5.f85799b
            if (r3 == 0) goto L31
            java.lang.reflect.Type r5 = r5.getGenericSuperclass()
            kotlin.jvm.internal.l.d(r5)
            return r5
        L31:
            java.lang.Class[] r3 = r5.getInterfaces()
            java.lang.String r4 = "getInterfaces(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            int r1 = p042bi.n.Y(r3, r1)
            if (r1 < 0) goto L4a
            java.lang.reflect.Type[] r5 = r5.getGenericInterfaces()
            r5 = r5[r1]
            kotlin.jvm.internal.l.d(r5)
            return r5
        L4a:
            yi.h0 r5 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "No superclass of "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = " in Java reflection for "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            throw r5
        L66:
            yi.h0 r5 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported superclass of "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = ": "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            throw r5
        L82:
            yi.h0 r5 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Supertype not a class: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            throw r5
    }
}
