package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"LV0/y;", "color", "LO0/i;", "modifier", "LO0/c;", "alignment", "Lm1/k;", "contentScale", "", "PrivacyIcon-euL9pac", "(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V", "PrivacyIcon", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyIconKt {
    /* JADX INFO: renamed from: PrivacyIcon-euL9pac, reason: not valid java name */
    public static final void m172PrivacyIconeuL9pac(long r17, O0.i r19, O0.c r20, p252m1.InterfaceC5453k r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r1 = r17
            r6 = r23
            r0 = -1246311646(0xffffffffb5b6cb22, float:-1.3619176E-6)
            r3 = r22
            z0.q r14 = r3.i(r0)
            r0 = r24 & 1
            if (r0 == 0) goto L14
            r0 = r6 | 6
            goto L24
        L14:
            r0 = r6 & 6
            if (r0 != 0) goto L23
            boolean r0 = r14.f(r1)
            if (r0 == 0) goto L20
            r0 = 4
            goto L21
        L20:
            r0 = 2
        L21:
            r0 = r0 | r6
            goto L24
        L23:
            r0 = r6
        L24:
            r3 = r24 & 2
            if (r3 == 0) goto L2d
            r0 = r0 | 48
        L2a:
            r4 = r19
            goto L3f
        L2d:
            r4 = r6 & 48
            if (r4 != 0) goto L2a
            r4 = r19
            boolean r5 = r14.O(r4)
            if (r5 == 0) goto L3c
            r5 = 32
            goto L3e
        L3c:
            r5 = 16
        L3e:
            r0 = r0 | r5
        L3f:
            r5 = r24 & 4
            if (r5 == 0) goto L48
            r0 = r0 | 384(0x180, float:5.38E-43)
        L45:
            r7 = r20
            goto L5a
        L48:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L45
            r7 = r20
            boolean r8 = r14.O(r7)
            if (r8 == 0) goto L57
            r8 = 256(0x100, float:3.59E-43)
            goto L59
        L57:
            r8 = 128(0x80, float:1.8E-43)
        L59:
            r0 = r0 | r8
        L5a:
            r8 = r24 & 8
            if (r8 == 0) goto L63
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L60:
            r9 = r21
            goto L75
        L63:
            r9 = r6 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L60
            r9 = r21
            boolean r10 = r14.O(r9)
            if (r10 == 0) goto L72
            r10 = 2048(0x800, float:2.87E-42)
            goto L74
        L72:
            r10 = 1024(0x400, float:1.435E-42)
        L74:
            r0 = r0 | r10
        L75:
            r10 = r0 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r10 != r11) goto L89
            boolean r10 = r14.j()
            if (r10 != 0) goto L82
            goto L89
        L82:
            r14.I()
            r3 = r4
            r4 = r7
            r5 = r9
            goto Lc6
        L89:
            if (r3 == 0) goto L8e
            O0.i$a r3 = O0.i.a.f14365a
            goto L8f
        L8e:
            r3 = r4
        L8f:
            if (r5 == 0) goto L95
            O0.e r4 = O0.c.a.f14343e
            r10 = r4
            goto L96
        L95:
            r10 = r7
        L96:
            if (r8 == 0) goto L9c
            m1.k$a$e r4 = p252m1.InterfaceC5453k.a.f64980b
            r11 = r4
            goto L9d
        L9c:
            r11 = r9
        L9d:
            int r4 = com.apple.applemediaservices.onboardingkit.assets.R.drawable.ic_privacy_icon
            r5 = 0
            Z0.c r7 = p411u1.c.a(r4, r14, r5)
            V0.r r13 = new V0.r
            r4 = 5
            r13.<init>(r1, r4)
            int r0 = r0 << 3
            r4 = r0 & 896(0x380, float:1.256E-42)
            r5 = 56
            r4 = r4 | r5
            r5 = r0 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r5
            r15 = r4 | r0
            java.lang.String r8 = "Privacy Icon"
            r12 = 0
            r16 = 32
            r9 = r3
            K.A0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r3 = r9
            r4 = r10
            r5 = r11
        Lc6:
            z0.S0 r8 = r14.a0()
            if (r8 == 0) goto Ld5
            com.apple.applemediaservices.onboardingkit.c r0 = new com.apple.applemediaservices.onboardingkit.c
            r7 = r24
            r0.<init>(r1, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        Ld5:
            return
    }

    private static final kotlin.Unit PrivacyIcon_euL9pac$lambda$0(long r8, O0.i r10, O0.c r11, p252m1.InterfaceC5453k r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            m172PrivacyIconeuL9pac(r0, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public static /* synthetic */ kotlin.Unit a(long r0, O0.i r2, O0.c r3, p252m1.InterfaceC5453k r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = PrivacyIcon_euL9pac$lambda$0(r0, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }
}
