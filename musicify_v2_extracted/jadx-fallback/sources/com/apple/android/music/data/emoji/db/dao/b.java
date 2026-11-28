package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42991c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f42989a = r2
            r0.f42990b = r1
            r0.f42991c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r23) {
            r22 = this;
            r0 = r22
            java.lang.Object r1 = r0.f42990b
            java.lang.Object r2 = r0.f42991c
            int r0 = r0.f42989a
            switch(r0) {
                case 0: goto L17e;
                case 1: goto L16d;
                default: goto Lb;
            }
        Lb:
            r3 = r23
            X0.c r3 = (X0.c) r3
            w0.F0 r2 = (p446w0.F0) r2
            S.T0 r0 = p446w0.C6416h1.f79178a
            float r0 = p446w0.U0.f78631a
            float r4 = r3.A1(r0)
            float r0 = r3.A1(r0)
            float r5 = p486y0.C6894n.f84651i
            float r13 = r3.A1(r5)
            float r5 = r0 - r13
            r6 = 2
            float r6 = (float) r6
            float r5 = r5 / r6
            long r7 = r3.c()
            r14 = 32
            long r7 = r7 >> r14
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            r8 = 7
            float r8 = (float) r8
            float r9 = r8 * r4
            float r7 = r7 - r9
            float r7 = r7 / r8
            w0.a4 r1 = (p446w0.C6370a4) r1
            long r8 = r1.f78900a
            long r10 = r8 >> r14
            int r10 = (int) r10
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r15
            int r8 = (int) r8
            long r11 = r1.f78901b
            r22 = r14
            r17 = r15
            long r14 = r11 >> r22
            int r9 = (int) r14
            long r11 = r11 & r17
            int r14 = (int) r11
            float r10 = (float) r10
            float r11 = r4 + r7
            float r10 = r10 * r11
            boolean r12 = r1.f78902c
            r15 = 0
            if (r12 == 0) goto L60
            float r12 = r4 / r6
            goto L61
        L60:
            r12 = r15
        L61:
            float r10 = r10 + r12
            float r7 = r7 / r6
            float r10 = r10 + r7
            float r12 = (float) r8
            float r12 = r12 * r0
            float r16 = r12 + r5
            float r9 = (float) r9
            float r9 = r9 * r11
            boolean r1 = r1.f78903d
            if (r1 == 0) goto L6f
            float r4 = r4 / r6
        L6f:
            float r9 = r9 + r4
            float r9 = r9 + r7
            float r1 = (float) r14
            float r1 = r1 * r0
            float r1 = r1 + r5
            O1.n r4 = r3.getLayoutDirection()
            O1.n r5 = O1.n.Rtl
            r19 = 1
            if (r4 != r5) goto L81
            r20 = r19
            goto L84
        L81:
            r4 = 0
            r20 = r4
        L84:
            if (r20 == 0) goto La0
            long r4 = r3.c()
            long r4 = r4 >> r22
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r10 = r4 - r10
            long r4 = r3.c()
            long r4 = r4 >> r22
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r9 = r4 - r9
        La0:
            r21 = r9
            int r4 = java.lang.Float.floatToRawIntBits(r10)
            long r4 = (long) r4
            int r6 = java.lang.Float.floatToRawIntBits(r16)
            long r6 = (long) r6
            long r4 = r4 << r22
            long r6 = r6 & r17
            long r6 = r6 | r4
            if (r8 != r14) goto Lb6
            float r4 = r21 - r10
            goto Lc6
        Lb6:
            if (r20 == 0) goto Lba
            float r4 = -r10
            goto Lc6
        Lba:
            long r4 = r3.c()
            long r4 = r4 >> r22
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r4 - r10
        Lc6:
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r9 = java.lang.Float.floatToRawIntBits(r13)
            long r9 = (long) r9
            long r4 = r4 << r22
            long r9 = r9 & r17
            long r4 = r4 | r9
            r12 = 120(0x78, float:1.68E-43)
            long r10 = r2.f78154v
            r2 = r8
            r8 = r4
            r4 = r10
            r11 = 0
            r10 = 0
            X0.e.u1(r3, r4, r6, r8, r10, r11, r12)
            if (r2 == r14) goto L167
            int r14 = r14 - r2
            int r14 = r14 + (-1)
        Le6:
            if (r14 <= 0) goto L11f
            float r2 = (float) r14
            float r2 = r2 * r0
            float r2 = r2 + r16
            int r6 = java.lang.Float.floatToRawIntBits(r15)
            long r6 = (long) r6
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r2
            long r6 = r6 << r22
            long r8 = r8 & r17
            long r6 = r6 | r8
            long r8 = r3.c()
            long r8 = r8 >> r22
            int r2 = (int) r8
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r13)
            long r10 = (long) r2
            long r8 = r8 << r22
            long r10 = r10 & r17
            long r8 = r8 | r10
            r10 = 0
            r12 = 120(0x78, float:1.68E-43)
            r11 = 0
            X0.e.u1(r3, r4, r6, r8, r10, r11, r12)
            int r14 = r14 + (-1)
            goto Le6
        L11f:
            O1.n r0 = r3.getLayoutDirection()
            O1.n r2 = O1.n.Ltr
            if (r0 != r2) goto L128
            goto L133
        L128:
            long r6 = r3.c()
            long r6 = r6 >> r22
            int r0 = (int) r6
            float r15 = java.lang.Float.intBitsToFloat(r0)
        L133:
            int r0 = java.lang.Float.floatToRawIntBits(r15)
            long r6 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            long r6 = r6 << r22
            long r0 = r0 & r17
            long r6 = r6 | r0
            if (r20 == 0) goto L151
            long r0 = r3.c()
            long r0 = r0 >> r22
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r21 = r21 - r0
        L151:
            int r0 = java.lang.Float.floatToRawIntBits(r21)
            long r0 = (long) r0
            int r2 = java.lang.Float.floatToRawIntBits(r13)
            long r8 = (long) r2
            long r0 = r0 << r22
            long r8 = r8 & r17
            long r8 = r8 | r0
            r10 = 0
            r12 = 120(0x78, float:1.68E-43)
            r11 = 0
            X0.e.u1(r3, r4, r6, r8, r10, r11, r12)
        L167:
            r3.Z1()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L16d:
            r0 = r23
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult r1 = (com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult) r1
            oi.l r2 = (p308oi.l) r2
            kotlin.Unit r0 = com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt.a(r1, r2, r0)
            return r0
        L17e:
            r0 = r23
            o5.a r0 = (p295o5.a) r0
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl r1 = (com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl) r1
            com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r2 = (com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed) r2
            long r0 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.b(r1, r2, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }
}
