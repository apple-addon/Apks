package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class W implements Re.Q {
    public static kotlin.coroutines.Continuation b(kotlin.coroutines.Continuation r2, kotlin.coroutines.Continuation r3, p308oi.p r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof p150gi.a
            if (r0 == 0) goto L10
            gi.a r4 = (p150gi.a) r4
            kotlin.coroutines.Continuation r2 = r4.create(r2, r3)
            return r2
        L10:
            ei.e r0 = r3.getContext()
            ei.f r1 = p108ei.f.f57341a
            if (r0 != r1) goto L1e
            fi.b r0 = new fi.b
            r0.<init>(r3, r2, r4)
            return r0
        L1e:
            fi.c r1 = new fi.c
            r1.<init>(r3, r0, r4, r2)
            return r1
    }

    public static kotlin.coroutines.Continuation c(kotlin.coroutines.Continuation r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof p150gi.c
            if (r0 == 0) goto Ld
            r0 = r1
            gi.c r0 = (p150gi.c) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L18
            kotlin.coroutines.Continuation r0 = r0.intercepted()
            if (r0 != 0) goto L17
            goto L18
        L17:
            return r0
        L18:
            return r1
    }

    public static final Ck.u0 d(O.e1 r7, p308oi.a r8, p506z0.InterfaceC6988n r9) {
            java.lang.String r0 = "scrollableState"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "pixelAmountProvider"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 996643712(0x3b679380, float:0.003533572)
            r9.P(r0)
            java.lang.Object r0 = r9.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L27
            z0.S r0 = p506z0.V.f85954a
            ei.e r0 = r9.p()
            z0.e1 r2 = new z0.e1
            r2.<init>(r0)
            r9.t(r2)
            r0 = r2
        L27:
            Nj.G r0 = (Nj.G) r0
            z0.t0 r8 = C4.f.j(r8, r9)
            r2 = 100
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            z0.t0 r4 = C4.f.j(r4, r9)
            r5 = 1852585201(0x6e6c34f1, float:1.8275616E28)
            r9.P(r5)
            boolean r5 = r9.O(r7)
            boolean r6 = r9.O(r0)
            r5 = r5 | r6
            boolean r2 = r9.f(r2)
            r2 = r2 | r5
            java.lang.Object r3 = r9.A()
            if (r2 != 0) goto L53
            if (r3 != r1) goto L61
        L53:
            Ck.u0 r3 = new Ck.u0
            Ck.z0 r1 = new Ck.z0
            r2 = 0
            r1.<init>(r8, r2, r4)
            r3.<init>(r7, r0, r1)
            r9.t(r3)
        L61:
            Ck.u0 r3 = (Ck.u0) r3
            r9.J()
            r9.J()
            return r3
    }

    public static java.lang.Object e(p308oi.p r2, java.lang.Object r3, kotlin.coroutines.Continuation r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            ei.e r0 = r4.getContext()
            ei.f r1 = p108ei.f.f57341a
            if (r0 != r1) goto L13
            fi.d r0 = new fi.d
            r0.<init>(r4)
            goto L19
        L13:
            fi.e r1 = new fi.e
            r1.<init>(r4, r0)
            r0 = r1
        L19:
            r4 = 2
            kotlin.jvm.internal.J.d(r4, r2)
            java.lang.Object r2 = r2.invoke(r3, r0)
            return r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.e()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
