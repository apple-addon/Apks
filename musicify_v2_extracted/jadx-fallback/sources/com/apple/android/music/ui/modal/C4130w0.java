package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4130w0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f51044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f51045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.T0 f51046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U.E, kotlin.Unit> f51047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U.E, kotlin.Unit> f51048e;

    public C4130w0(H0.h r1, float r2, S.T0 r3, p308oi.l r4, p308oi.l r5) {
            r0 = this;
            r0.<init>()
            r0.f51044a = r1
            r0.f51045b = r2
            r0.f51046c = r3
            r0.f51047d = r4
            r0.f51048e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r12 = this;
            S.A r13 = (S.A) r13
            r9 = r14
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            java.lang.String r15 = "$this$ModalBottomSheet"
            kotlin.jvm.internal.l.g(r13, r15)
            r13 = r14 & 17
            r14 = 16
            if (r13 != r14) goto L21
            boolean r13 = r9.j()
            if (r13 != 0) goto L1d
            goto L21
        L1d:
            r9.I()
            goto L7c
        L21:
            r13 = 0
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            H0.h r15 = r12.f51044a
            r15.invoke(r9, r14)
            O0.i$a r0 = O0.i.a.f14365a
            float r4 = com.apple.android.music.ui.modal.H.f50680a
            r1 = 0
            r5 = 7
            r2 = 0
            r3 = 0
            O0.i r0 = S.O0.j(r0, r1, r2, r3, r4, r5)
            S.e$k r14 = S.C2057e.f18731a
            float r14 = r12.f51045b
            S.e$j r3 = S.C2057e.g(r14)
            r14 = 3
            U.L r1 = U.O.a(r13, r9, r14)
            r13 = -54210796(0xfffffffffcc4cf14, float:-8.175122E36)
            r9.P(r13)
            oi.l<U.E, kotlin.Unit> r13 = r12.f51047d
            boolean r14 = r9.O(r13)
            oi.l<U.E, kotlin.Unit> r15 = r12.f51048e
            boolean r2 = r9.O(r15)
            r14 = r14 | r2
            java.lang.Object r2 = r9.A()
            if (r14 != 0) goto L61
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r14) goto L6a
        L61:
            U5.L r2 = new U5.L
            r14 = 2
            r2.<init>(r13, r14, r15)
            r9.t(r2)
        L6a:
            r8 = r2
            oi.l r8 = (p308oi.l) r8
            r9.J()
            S.T0 r2 = r12.f51046c
            r10 = 6
            r11 = 488(0x1e8, float:6.84E-43)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L7c:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
