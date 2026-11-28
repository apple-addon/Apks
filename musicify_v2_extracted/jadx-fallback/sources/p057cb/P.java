package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P extends Zb.f {
    public P() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r17, int r18, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r19, W8.d r20, boolean r21, java.lang.String r22, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r23, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r24, boolean r25, p506z0.InterfaceC6988n r26, int r27) {
            r16 = this;
            r2 = r18
            r3 = r19
            r7 = r23
            r8 = r24
            r10 = r26
            java.lang.String r0 = "modifier"
            r1 = r17
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "gridType"
            r4 = r20
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 190187465(0xb5607c9, float:4.1220758E-32)
            r10.P(r0)
            java.lang.Object r0 = p042bi.v.e0(r18, r19)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 != 0) goto L39
            r10.J()
            return
        L39:
            java.lang.String r5 = r0.getType()
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.SOCIAL_PROFILES
            java.lang.String r6 = r6.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L133
            r4 = 497076861(0x1da0ca7d, float:4.2561015E-21)
            r10.P(r4)
            r4 = -399598894(0xffffffffe82e9ad2, float:-3.2981908E24)
            r10.P(r4)
            java.lang.Object r4 = r10.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L61
            Q.l r4 = H4.b.b(r10)
        L61:
            Q.k r4 = (Q.k) r4
            r10.J()
            r6 = -399601420(0xffffffffe82e90f4, float:-3.2974627E24)
            r10.P(r6)
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r27 & r6
            r9 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 ^ r9
            r11 = 8388608(0x800000, float:1.1754944E-38)
            r12 = 0
            r13 = 1
            if (r6 <= r11) goto L7f
            boolean r6 = r10.O(r8)
            if (r6 != 0) goto L83
        L7f:
            r6 = r27 & r9
            if (r6 != r11) goto L85
        L83:
            r6 = r13
            goto L86
        L85:
            r6 = r12
        L86:
            r9 = r27 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r11 = 32
            if (r9 <= r11) goto L94
            boolean r14 = r10.e(r2)
            if (r14 != 0) goto L98
        L94:
            r14 = r27 & 48
            if (r14 != r11) goto L9a
        L98:
            r14 = r13
            goto L9b
        L9a:
            r14 = r12
        L9b:
            r6 = r6 | r14
            boolean r14 = r10.C(r3)
            r6 = r6 | r14
            java.lang.Object r14 = r10.A()
            if (r6 != 0) goto La9
            if (r14 != r5) goto Lb1
        La9:
            cb.N r14 = new cb.N
            r14.<init>(r2, r3, r8)
            r10.t(r14)
        Lb1:
            oi.a r14 = (p308oi.a) r14
            r10.J()
            r6 = -399604810(0xffffffffe82e83b6, float:-3.2964856E24)
            r10.P(r6)
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r27 & r6
            r8 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 ^ r8
            r15 = 1048576(0x100000, float:1.469368E-39)
            if (r6 <= r15) goto Lcd
            boolean r6 = r10.O(r7)
            if (r6 != 0) goto Ld1
        Lcd:
            r6 = r27 & r8
            if (r6 != r15) goto Ld3
        Ld1:
            r6 = r13
            goto Ld4
        Ld3:
            r6 = r12
        Ld4:
            if (r9 <= r11) goto Ldc
            boolean r8 = r10.e(r2)
            if (r8 != 0) goto Le0
        Ldc:
            r8 = r27 & 48
            if (r8 != r11) goto Le1
        Le0:
            r12 = r13
        Le1:
            r6 = r6 | r12
            boolean r8 = r10.C(r3)
            r6 = r6 | r8
            java.lang.Object r8 = r10.A()
            if (r6 != 0) goto Lef
            if (r8 != r5) goto Lf7
        Lef:
            cb.O r8 = new cb.O
            r8.<init>(r7, r2, r3)
            r10.t(r8)
        Lf7:
            oi.a r8 = (p308oi.a) r8
            r10.J()
            r2 = 0
            r3 = 0
            r5 = 444(0x1bc, float:6.22E-43)
            r18 = r1
            r20 = r2
            r21 = r3
            r19 = r4
            r24 = r5
            r23 = r8
            r22 = r14
            O0.i r1 = K.U.d(r18, r19, r20, r21, r22, r23, r24)
            java.lang.String r2 = r0.getTitle()
            if (r2 != 0) goto L11a
            java.lang.String r2 = ""
        L11a:
            java.lang.String r0 = r0.getImageUrl()
            r3 = 0
            r4 = 0
            r18 = r0
            r16 = r1
            r17 = r2
            r21 = r3
            r19 = r4
            r20 = r10
            Vb.u0.a(r16, r17, r18, r19, r20, r21)
            r10.J()
            goto L14e
        L133:
            r0 = 497636752(0x1da95590, float:4.4822397E-21)
            r10.P(r0)
            r0 = 2147483646(0x7ffffffe, float:NaN)
            r11 = r27 & r0
            r0 = r16
            r1 = r17
            r5 = r21
            r6 = r22
            r9 = r25
            super.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r26.J()
        L14e:
            r26.J()
            return
    }
}
