package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit>> f64837a;

    public J(java.util.List<? extends p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>> r1) {
            r0 = this;
            r0.f64837a = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0 = r8 & 3
            r1 = 1
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = r3
        L12:
            r8 = r8 & r1
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto L6b
            java.util.List<oi.p<z0.n, java.lang.Integer, kotlin.Unit>> r6 = r6.f64837a
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r0 = r3
        L23:
            if (r0 >= r8) goto L6e
            java.lang.Object r1 = r6.get(r0)
            oi.p r1 = (p308oi.p) r1
            long r4 = r7.m()
            int r2 = java.lang.Long.hashCode(r4)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.g$a$f r4 = p291o1.InterfaceC5563g.a.f66768c
            z0.c r5 = r7.k()
            if (r5 == 0) goto L66
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L4d
            r7.H(r4)
            goto L50
        L4d:
            r7.r()
        L50:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r1.invoke(r7, r2)
            r7.u()
            int r0 = r0 + 1
            goto L23
        L66:
            Nj.K.g()
            r6 = 0
            throw r6
        L6b:
            r7.I()
        L6e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
