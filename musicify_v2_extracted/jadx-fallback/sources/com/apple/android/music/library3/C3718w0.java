package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3718w0 implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.H f44804a;

    public C3718w0(com.apple.android.music.library3.H r1) {
            r0 = this;
            r0.<init>()
            r0.f44804a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            S.b1 r0 = (S.InterfaceC2050b1) r0
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$Button"
            kotlin.jvm.internal.l.g(r0, r3)
            r0 = r2 & 17
            r2 = 16
            if (r0 != r2) goto L21
            boolean r0 = r1.j()
            if (r0 != 0) goto L24
        L21:
            r0 = r26
            goto L28
        L24:
            r1.I()
            goto L64
        L28:
            com.apple.android.music.library3.H r0 = r0.f44804a
            r2 = 2131100754(0x7f060452, float:1.7813898E38)
            long r3 = p411u1.a.a(r1, r2)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r1.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35710n
            z1.X r21 = r2.d(r1)
            r24 = 0
            r25 = 131066(0x1fffa, float:1.83663E-40)
            java.lang.String r0 = r0.f44344d
            r2 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r22 = r1
            r1 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L64:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
