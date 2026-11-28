package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f50803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50804b;

    public V0(java.lang.String r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f50803a = r1
            r0.f50804b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r6 = r10
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            r10 = r10 & 3
            r11 = 2
            if (r10 != r11) goto L19
            boolean r10 = r6.j()
            if (r10 != 0) goto L15
            goto L19
        L15:
            r6.I()
            goto L51
        L19:
            boolean r10 = r9.f50804b
            if (r10 == 0) goto L32
            r10 = -1918268564(0xffffffff8da98b6c, float:-1.0448994E-30)
            r6.P(r10)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r10 = r6.y(r10)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35651h
            r6.J()
        L30:
            r3 = r10
            goto L46
        L32:
            r10 = -1918186352(0xffffffff8daacc90, float:-1.05263055E-30)
            r6.P(r10)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r10 = r6.y(r10)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35667z
            r6.J()
            goto L30
        L46:
            java.lang.String r1 = r9.f50803a
            r7 = 0
            r8 = 21
            r0 = 0
            r2 = 0
            r5 = 0
            p014ac.e.a(r0, r1, r2, r3, r5, r6, r7, r8)
        L51:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
