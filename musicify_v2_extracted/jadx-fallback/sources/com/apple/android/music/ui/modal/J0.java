package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f50703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f50704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f50705c;

    public J0(H0.h r1, float r2, p308oi.a r3) {
            r0 = this;
            r0.<init>()
            r0.f50703a = r1
            r0.f50704b = r2
            r0.f50705c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            S.A r7 = (S.A) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$BottomSheetScaffold"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L22
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L22
        L1d:
            r4.I()
            goto L9f
        L22:
            O0.i$a r7 = O0.i.a.f14365a
            java.util.WeakHashMap<android.view.View, S.w1> r8 = S.w1.f18866x
            S.w1 r8 = S.w1.a.c(r4)
            S.b r8 = r8.f18871e
            S.m0 r8 = S.x1.b(r8, r4)
            O0.i r7 = S.O0.e(r7, r8)
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            r0 = 0
            S.z r8 = S.C2099x.a(r8, r9, r4, r0)
            long r0 = r4.m()
            int r9 = java.lang.Long.hashCode(r0)
            z0.J0 r0 = r4.q()
            O0.i r7 = O0.h.c(r7, r4)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r4.k()
            if (r2 == 0) goto La2
            r4.G()
            boolean r2 = r4.g()
            if (r2 == 0) goto L67
            r4.H(r1)
            goto L6a
        L67:
            r4.r()
        L6a:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r1, r4)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r8, r4)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r4)
            S.B r1 = S.B.f18549a
            O1.f r2 = new O1.f
            float r7 = r6.f50704b
            r2.<init>(r7)
            r7 = 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            H0.h r0 = r6.f50703a
            oi.a<kotlin.Unit> r3 = r6.f50705c
            r0.k(r1, r2, r3, r4, r5)
            r4.u()
        L9f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        La2:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
