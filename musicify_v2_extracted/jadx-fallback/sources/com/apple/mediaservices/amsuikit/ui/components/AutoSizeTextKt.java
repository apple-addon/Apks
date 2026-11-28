package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aO\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "text", "Lz1/X;", "baseStyle", "", "fontScale", "", "linesBeforeScaling", "LO0/i;", "modifier", "LK1/h;", "textAlign", "LV0/y;", "color", "", "AutoSizeText-Xh_q3k0", "(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V", "AutoSizeText", "AutoSizeTextPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AutoSizeTextKt {
    /* JADX INFO: renamed from: AutoSizeText-Xh_q3k0, reason: not valid java name */
    public static final void m419AutoSizeTextXh_q3k0(java.lang.String r16, p507z1.X r17, float r18, int r19, O0.i r20, K1.h r21, long r22, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r1 = r16
            r2 = r17
            r9 = r25
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "baseStyle"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1727057986(0xffffffff990f2fbe, float:-7.402568E-24)
            r3 = r24
            z0.q r10 = r3.i(r0)
            r0 = r26 & 1
            if (r0 == 0) goto L20
            r0 = r9 | 6
            goto L30
        L20:
            r0 = r9 & 6
            if (r0 != 0) goto L2f
            boolean r0 = r10.O(r1)
            if (r0 == 0) goto L2c
            r0 = 4
            goto L2d
        L2c:
            r0 = 2
        L2d:
            r0 = r0 | r9
            goto L30
        L2f:
            r0 = r9
        L30:
            r3 = r26 & 2
            if (r3 == 0) goto L37
            r0 = r0 | 48
            goto L47
        L37:
            r3 = r9 & 48
            if (r3 != 0) goto L47
            boolean r3 = r10.O(r2)
            if (r3 == 0) goto L44
            r3 = 32
            goto L46
        L44:
            r3 = 16
        L46:
            r0 = r0 | r3
        L47:
            r3 = r26 & 4
            if (r3 == 0) goto L50
            r0 = r0 | 384(0x180, float:5.38E-43)
        L4d:
            r3 = r18
            goto L62
        L50:
            r3 = r9 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4d
            r3 = r18
            boolean r4 = r10.d(r3)
            if (r4 == 0) goto L5f
            r4 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r4 = 128(0x80, float:1.8E-43)
        L61:
            r0 = r0 | r4
        L62:
            r4 = r26 & 8
            if (r4 == 0) goto L6b
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L68:
            r4 = r19
            goto L7d
        L6b:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L68
            r4 = r19
            boolean r5 = r10.e(r4)
            if (r5 == 0) goto L7a
            r5 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r5 = 1024(0x400, float:1.435E-42)
        L7c:
            r0 = r0 | r5
        L7d:
            r5 = r26 & 16
            if (r5 == 0) goto L86
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L83:
            r6 = r20
            goto L98
        L86:
            r6 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L83
            r6 = r20
            boolean r7 = r10.O(r6)
            if (r7 == 0) goto L95
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r7 = 8192(0x2000, float:1.148E-41)
        L97:
            r0 = r0 | r7
        L98:
            r7 = r26 & 32
            r8 = 196608(0x30000, float:2.75506E-40)
            if (r7 == 0) goto La2
            r0 = r0 | r8
        L9f:
            r8 = r21
            goto Lb3
        La2:
            r8 = r8 & r9
            if (r8 != 0) goto L9f
            r8 = r21
            boolean r11 = r10.O(r8)
            if (r11 == 0) goto Lb0
            r11 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r11 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r0 = r0 | r11
        Lb3:
            r11 = r26 & 64
            r12 = 1572864(0x180000, float:2.204052E-39)
            if (r11 == 0) goto Lbe
            r0 = r0 | r12
        Lba:
            r12 = r22
        Lbc:
            r14 = r0
            goto Ld0
        Lbe:
            r12 = r12 & r9
            if (r12 != 0) goto Lba
            r12 = r22
            boolean r14 = r10.f(r12)
            if (r14 == 0) goto Lcc
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Lce
        Lcc:
            r14 = 524288(0x80000, float:7.34684E-40)
        Lce:
            r0 = r0 | r14
            goto Lbc
        Ld0:
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r14
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r15) goto Le8
            boolean r0 = r10.j()
            if (r0 != 0) goto Le0
            goto Le8
        Le0:
            r10.I()
            r5 = r6
            r4 = r10
        Le5:
            r6 = r8
            r7 = r12
            goto L117
        Le8:
            if (r5 == 0) goto Lee
            O0.i$a r0 = O0.i.a.f14365a
            r5 = r0
            goto Lef
        Lee:
            r5 = r6
        Lef:
            if (r7 == 0) goto Lf3
            r0 = 0
            r8 = r0
        Lf3:
            if (r11 == 0) goto Lf8
            long r6 = V0.C2558y.f23311i
            goto Lf9
        Lf8:
            r6 = r12
        Lf9:
            com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1 r0 = new com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
            r0.<init>(r1, r2, r3, r4, r5, r6, r8)
            r12 = r6
            r1 = 2129364244(0x7eeb8514, float:1.5652978E38)
            r2 = 1
            H0.h r3 = H0.i.c(r1, r2, r0, r10)
            int r0 = r14 >> 12
            r0 = r0 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r6 = 6
            r2 = 0
            r1 = r5
            r4 = r10
            r5 = r0
            S.C2093u.a(r1, r2, r3, r4, r5, r6)
            r5 = r1
            goto Le5
        L117:
            z0.S0 r11 = r4.a0()
            if (r11 == 0) goto L12e
            com.apple.mediaservices.amsuikit.ui.components.o r0 = new com.apple.mediaservices.amsuikit.ui.components.o
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r10 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r10)
            r11.f85921d = r0
        L12e:
            return
    }

    private static final void AutoSizeTextPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1880345472(0x7013cb80, float:1.8296125E29)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt r12 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt.INSTANCE
            oi.p r8 = r12.m423getLambda$983237316$AMSUIKit_release()
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L28:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L35
            com.apple.mediaservices.amsuikit.ui.components.p r0 = new com.apple.mediaservices.amsuikit.ui.components.p
            r0.<init>(r13)
            r12.f85921d = r0
        L35:
            return
    }

    private static final kotlin.Unit AutoSizeTextPreview$lambda$1(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            AutoSizeTextPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit AutoSizeText_Xh_q3k0$lambda$0(java.lang.String r12, p507z1.X r13, float r14, int r15, O0.i r16, K1.h r17, long r18, int r20, int r21, p506z0.InterfaceC6988n r22, int r23) {
            r0 = r20 | 1
            int r10 = com.apple.android.music.library3.librarypin.o.m(r0)
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r11 = r21
            r9 = r22
            m419AutoSizeTextXh_q3k0(r1, r2, r3, r4, r5, r6, r7, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    public static /* synthetic */ kotlin.Unit a(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = AutoSizeTextPreview$lambda$1(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.String r0, p507z1.X r1, float r2, int r3, O0.i r4, K1.h r5, long r6, int r8, int r9, p506z0.InterfaceC6988n r10, int r11) {
            kotlin.Unit r0 = AutoSizeText_Xh_q3k0$lambda$0(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            return r0
    }
}
