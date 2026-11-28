package p503yi;

/* JADX INFO: renamed from: yi.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6949w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.C6951y.a f85794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p503yi.C6951y f85795b;

    public C6949w(p503yi.C6951y.a r1, p503yi.C6951y r2) {
            r0 = this;
            r0.<init>()
            r0.f85794a = r1
            r0.f85795b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            yi.y$a r0 = r4.f85794a
            Ei.e r0 = r0.b()
            Ei.f r1 = r0.getKind()
            Ei.f r2 = Ei.EnumC1073f.OBJECT
            r3 = 0
            if (r1 == r2) goto L10
            return r3
        L10:
            boolean r1 = r0.Z()
            yi.y r4 = r4.f85795b
            if (r1 == 0) goto L33
            java.util.LinkedHashSet r1 = Bi.d.f1451a
            boolean r1 = Bi.e.i(r0)
            if (r1 != 0) goto L33
            java.lang.Class<T> r4 = r4.f85799b
            java.lang.Class r4 = r4.getEnclosingClass()
            dj.f r0 = r0.getName()
            java.lang.String r0 = r0.e()
            java.lang.reflect.Field r4 = r4.getDeclaredField(r0)
            goto L3b
        L33:
            java.lang.Class<T> r4 = r4.f85799b
            java.lang.String r0 = "INSTANCE"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r0)
        L3b:
            java.lang.Object r4 = r4.get(r3)
            java.lang.String r0 = "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl"
            kotlin.jvm.internal.l.e(r4, r0)
            return r4
    }
}
