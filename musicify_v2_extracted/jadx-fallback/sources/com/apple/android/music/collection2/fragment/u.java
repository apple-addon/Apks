package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f39810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f39811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f39812c;

    public u(java.lang.String r1, long r2, p507z1.X r4) {
            r0 = this;
            r0.<init>()
            r0.f39810a = r1
            r0.f39811b = r2
            r0.f39812c = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r25
            r21 = r26
            z0.n r21 = (p506z0.InterfaceC6988n) r21
            r1 = r27
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1e
            boolean r1 = r21.j()
            if (r1 != 0) goto L1a
            goto L1e
        L1a:
            r21.I()
            goto L47
        L1e:
            z1.X r1 = r0.f39812c
            java.lang.String r2 = r0.f39810a
            r23 = 0
            r24 = 131066(0x1fffa, float:1.83663E-40)
            r20 = r1
            r1 = 0
            long r3 = r0.f39811b
            r0 = r2
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L47:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
