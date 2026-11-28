package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends Ki.x implements Ui.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f11215a;

    public D(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11215a = r2
            return
    }

    @Override // Ui.t
    public final void B(p308oi.l r1) {
            r0 = this;
            return
    }

    @Override // Ui.t
    public final p087dj.c c() {
            r0 = this;
            dj.c r0 = r0.f11215a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ki.D
            if (r0 == 0) goto L12
            Ki.D r2 = (Ki.D) r2
            dj.c r2 = r2.f11215a
            dj.c r1 = r1.f11215a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // Ui.d
    public final /* bridge */ /* synthetic */ java.util.Collection getAnnotations() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public final int hashCode() {
            r0 = this;
            dj.c r0 = r0.f11215a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Ki.D> r1 = Ki.D.class
            java.lang.String r2 = ": "
            J3.I.b(r1, r0, r2)
            dj.c r3 = r3.f11215a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // Ui.d
    public final Ui.InterfaceC2500a x(p087dj.c r1) {
            r0 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }
}
