package p503yi;

/* JADX INFO: renamed from: yi.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6950x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.C6951y.a f85796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p503yi.C6951y f85797b;

    public C6950x(p503yi.C6951y.a r1, p503yi.C6951y r2) {
            r0 = this;
            r0.<init>()
            r0.f85796a = r1
            r0.f85797b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            yi.y$a r0 = r5.f85796a
            Ei.e r0 = r0.b()
            java.util.List r0 = r0.n()
            java.lang.String r1 = "getDeclaredTypeParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r0.next()
            Ei.g0 r2 = (Ei.g0) r2
            yi.f0 r3 = new yi.f0
            kotlin.jvm.internal.l.d(r2)
            yi.y r4 = r5.f85797b
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L20
        L3a:
            return r1
    }
}
