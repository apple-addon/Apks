package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends Ki.G implements Ui.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f11216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p042bi.x f11217b;

    public E(java.lang.Class<?> r1) {
            r0 = this;
            r0.<init>()
            r0.f11216a = r1
            bi.x r1 = p042bi.x.f36258a
            r0.f11217b = r1
            return
    }

    @Override // Ki.G
    public final java.lang.reflect.Type H() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11216a
            return r0
    }

    @Override // Ui.d
    public final java.util.Collection<Ui.InterfaceC2500a> getAnnotations() {
            r0 = this;
            bi.x r0 = r0.f11217b
            return r0
    }

    @Override // Ui.u
    public final Bi.p getType() {
            r1 = this;
            java.lang.Class r0 = java.lang.Void.TYPE
            java.lang.Class<?> r1 = r1.f11216a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.lang.String r1 = r1.getName()
            lj.c r1 = p249lj.c.g(r1)
            Bi.p r1 = r1.p()
            return r1
    }
}
