package p503yi;

/* JADX INFO: renamed from: yi.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6947u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.C6951y f85791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p503yi.C6951y.a f85792b;

    public C6947u(p503yi.C6951y.a r1, p503yi.C6951y r2) {
            r0 = this;
            r0.<init>()
            r0.f85791a = r2
            r0.f85792b = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            yi.y r0 = r3.f85791a
            java.lang.Class<T> r1 = r0.f85799b
            boolean r1 = r1.isAnonymousClass()
            if (r1 == 0) goto Lc
            r3 = 0
            return r3
        Lc:
            dj.b r1 = r0.A()
            boolean r2 = r1.f56895c
            if (r2 == 0) goto L62
            yi.y$a r3 = r3.f85792b
            r3.getClass()
            java.lang.Class<T> r3 = r0.f85799b
            java.lang.String r0 = r3.getSimpleName()
            java.lang.reflect.Method r1 = r3.getEnclosingMethod()
            r2 = 36
            if (r1 == 0) goto L3f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r1 = r1.getName()
            r3.append(r1)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = Gj.A.e0(r0, r3)
            return r3
        L3f:
            java.lang.reflect.Constructor r3 = r3.getEnclosingConstructor()
            if (r3 == 0) goto L5d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r3.getName()
            r1.append(r3)
            r1.append(r2)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = Gj.A.e0(r0, r3)
            return r3
        L5d:
            java.lang.String r3 = Gj.A.d0(r2, r0, r0)
            return r3
        L62:
            dj.f r3 = r1.f()
            java.lang.String r3 = r3.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }
}
