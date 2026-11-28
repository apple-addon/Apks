package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f44623a;

    public f1(p268mh.C5525w r1) {
            r0 = this;
            r0.<init>()
            r0.f44623a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            U.d r9 = (U.InterfaceC2404d) r9
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            java.lang.String r11 = "$this$item"
            kotlin.jvm.internal.l.g(r9, r11)
            r9 = r10 & 17
            r10 = 16
            if (r9 != r10) goto L21
            boolean r9 = r5.j()
            if (r9 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L44
        L21:
            O0.i$a r9 = O0.i.a.f14365a
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r10 = r5.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            r11 = 0
            r0 = 2
            O0.i r0 = S.O0.h(r9, r10, r11, r0)
            r9 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r1 = O1.q.s(r5, r9)
            r6 = 3456(0xd80, float:4.843E-42)
            r7 = 0
            r2 = 0
            r3 = 1
            mh.w r4 = r8.f44623a
            Sb.T3.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L44:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
