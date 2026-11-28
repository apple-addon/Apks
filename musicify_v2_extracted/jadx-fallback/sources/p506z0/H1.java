package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class H1<T> {
    public static final void a(p506z0.InterfaceC6988n r1, java.lang.Integer r2, p291o1.InterfaceC5563g.a.b r3) {
            boolean r0 = r1.g()
            if (r0 == 0) goto L9
            r1.a(r2, r3)
        L9:
            return
    }

    public static final void b(p506z0.InterfaceC6988n r3, p291o1.InterfaceC5563g.a.C0784a r4) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            Ca.c r1 = new Ca.c
            r2 = 1
            r1.<init>(r4, r2)
            r3.a(r0, r1)
            return
    }

    public static final void c(java.lang.Object r1, p308oi.p r2, p506z0.InterfaceC6988n r3) {
            boolean r0 = r3.g()
            if (r0 != 0) goto L12
            java.lang.Object r0 = r3.A()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L11
            goto L12
        L11:
            return
        L12:
            r3.t(r1)
            r3.a(r1, r2)
            return
    }
}
