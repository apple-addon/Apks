package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.U f85675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yi.U.a f85676b;

    public T(yi.U.a r1, p503yi.U r2) {
            r0 = this;
            r0.<init>()
            r0.f85675a = r2
            r0.f85676b = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            yi.U$a r0 = r3.f85676b
            r0.getClass()
            vi.l<java.lang.Object>[] r1 = yi.U.a.f85679g
            r2 = 1
            r1 = r1[r2]
            yi.j0$a r0 = r0.f85681d
            java.lang.Object r0 = r0.invoke()
            java.lang.String r1 = "getValue(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            nj.l r0 = (p288nj.l) r0
            yi.E$c r1 = yi.E.c.DECLARED
            yi.U r3 = r3.f85675a
            java.util.Collection r3 = r3.r(r0, r1)
            return r3
    }
}
