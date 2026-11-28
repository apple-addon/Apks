package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageUtilKt {
    public static final java.lang.Object a(android.content.Context r18, int r19, int r20, java.util.List r21, p150gi.c r22) {
            r0 = r22
            r1 = 2
            boolean r2 = r0 instanceof com.apple.android.music.common.coil.i
            if (r2 == 0) goto L16
            r2 = r0
            com.apple.android.music.common.coil.i r2 = (com.apple.android.music.common.coil.i) r2
            int r3 = r2.f41393e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f41393e = r3
            goto L1b
        L16:
            com.apple.android.music.common.coil.i r2 = new com.apple.android.music.common.coil.i
            r2.<init>(r0)
        L1b:
            java.lang.Object r0 = r2.f41392d
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f41393e
            r5 = 1
            if (r4 == 0) goto L41
            if (r4 == r5) goto L3a
            if (r4 != r1) goto L32
            int r3 = r2.f41391c
            int r2 = r2.f41390b
            p020ai.r.b(r0)
            r13 = r2
            r14 = r3
            goto L90
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            android.content.Context r1 = r2.f41389a
            p020ai.r.b(r0)
            r15 = r1
            goto L69
        L41:
            p020ai.r.b(r0)
            int r0 = r21.size()
            r4 = 4
            if (r0 >= r4) goto L70
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.common.coil.j r6 = new com.apple.android.music.common.coil.j
            r11 = 0
            r9 = r18
            r7 = r19
            r8 = r20
            r10 = r21
            r6.<init>(r7, r8, r9, r10, r11)
            r15 = r9
            r2.f41389a = r15
            r2.f41393e = r5
            java.lang.Object r0 = Nj.C1699g.f(r0, r6, r2)
            if (r0 != r3) goto L69
            goto L8f
        L69:
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            android.graphics.Bitmap r0 = c(r15, r0)
            return r0
        L70:
            r15 = r18
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.common.coil.k r12 = new com.apple.android.music.common.coil.k
            r17 = 0
            r13 = r19
            r14 = r20
            r16 = r21
            r12.<init>(r13, r14, r15, r16, r17)
            r2.f41390b = r13
            r2.f41391c = r14
            r2.f41393e = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r12, r2)
            if (r0 != r3) goto L90
        L8f:
            return r3
        L90:
            java.util.List r0 = (java.util.List) r0
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r13, r14, r2)
            android.graphics.Canvas r4 = new android.graphics.Canvas
            r4.<init>(r3)
            r6 = 0
            java.lang.Object r7 = r0.get(r6)
            android.graphics.drawable.Drawable r7 = (android.graphics.drawable.Drawable) r7
            r8 = 0
            if (r7 == 0) goto Lb7
            int r9 = r13 / 2
            int r10 = r14 / 2
            android.graphics.Bitmap r7 = p292o2.b.a(r7, r9, r10, r2)
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>(r6, r6, r9, r10)
            r4.drawBitmap(r7, r8, r11, r8)
        Lb7:
            java.lang.Object r5 = r0.get(r5)
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            if (r5 == 0) goto Lcf
            int r7 = r13 / 2
            int r9 = r14 / 2
            android.graphics.Bitmap r5 = p292o2.b.a(r5, r7, r9, r2)
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>(r7, r6, r13, r9)
            r4.drawBitmap(r5, r8, r10, r8)
        Lcf:
            java.lang.Object r5 = r0.get(r1)
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            if (r5 == 0) goto Le7
            int r7 = r13 / 2
            int r9 = r14 / 2
            android.graphics.Bitmap r5 = p292o2.b.a(r5, r7, r9, r2)
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>(r6, r9, r7, r14)
            r4.drawBitmap(r5, r8, r10, r8)
        Le7:
            r5 = 3
            java.lang.Object r0 = r0.get(r5)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            if (r0 == 0) goto L100
            int r5 = r13 / 2
            int r1 = r14 / 2
            android.graphics.Bitmap r0 = p292o2.b.a(r0, r5, r1, r2)
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>(r5, r1, r13, r14)
            r4.drawBitmap(r0, r8, r2, r8)
        L100:
            return r3
    }

    public static final void b(android.content.Context r9, com.apple.android.music.mediaapi.models.MediaEntity r10, p506z0.InterfaceC7000t0 r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1
            r1 = 4
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "bitmap"
            kotlin.jvm.internal.l.g(r11, r2)
            r2 = -1298645191(0xffffffffb2983f39, float:-1.772388E-8)
            z0.q r12 = r12.i(r2)
            boolean r2 = r12.C(r9)
            if (r2 == 0) goto L1b
            r2 = r1
            goto L1c
        L1b:
            r2 = 2
        L1c:
            r2 = r2 | r13
            boolean r3 = r12.C(r10)
            if (r3 == 0) goto L26
            r3 = 32
            goto L28
        L26:
            r3 = 16
        L28:
            r2 = r2 | r3
            boolean r3 = r12.O(r11)
            r4 = 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L33
            r3 = r4
            goto L35
        L33:
            r3 = 128(0x80, float:1.8E-43)
        L35:
            r2 = r2 | r3
            r3 = r2 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r5) goto L48
            boolean r3 = r12.j()
            if (r3 != 0) goto L43
            goto L48
        L43:
            r12.I()
            goto L10d
        L48:
            java.lang.String r3 = r10.getId()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r5 = 201049838(0xbfbc6ee, float:9.6981E-32)
            r12.P(r5)
            java.lang.Object r5 = r12.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r6) goto L66
            Sa.A r5 = new Sa.A
            r5.<init>(r0)
            r12.t(r5)
        L66:
            oi.a r5 = (p308oi.a) r5
            r7 = 0
            r12.Y(r7)
            r8 = 48
            java.lang.Object r3 = L0.d.d(r3, r5, r12, r8)
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r5 = r3.getValue()
            java.util.List r5 = (java.util.List) r5
            boolean r5 = r5.isEmpty()
            r8 = 0
            if (r5 == 0) goto Ld4
            r0 = 1937674900(0x737e9294, float:2.0169317E31)
            r12.P(r0)
            com.apple.android.music.model.CollectionItemView r0 = r10.toCollectionItemView(r8, r7)
            if (r0 != 0) goto L8e
            goto Ld0
        L8e:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r2 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r2.<init>(r0)
            com.apple.android.music.common.N r0 = com.apple.android.music.common.N.INSTANCE
            r0.w(r2)
            androidx.lifecycle.H r0 = r2.getLiveImageUrls()
            z0.O0<androidx.lifecycle.C> r4 = p333q3.c.f69365a
            java.lang.Object r4 = r12.y(r4)
            androidx.lifecycle.C r4 = (androidx.lifecycle.C) r4
            r5 = 1610032914(0x5ff72712, float:3.5618446E19)
            r12.P(r5)
            boolean r5 = r12.O(r3)
            java.lang.Object r8 = r12.A()
            if (r5 != 0) goto Lb6
            if (r8 != r6) goto Lc3
        Lb6:
            I.t0 r5 = new I.t0
            r5.<init>(r3, r1)
            com.apple.android.music.common.coil.ImageUtilKt$sam$androidx_lifecycle_Observer$0 r8 = new com.apple.android.music.common.coil.ImageUtilKt$sam$androidx_lifecycle_Observer$0
            r8.<init>(r5)
            r12.t(r8)
        Lc3:
            androidx.lifecycle.K r8 = (androidx.lifecycle.K) r8
            r12.Y(r7)
            r0.observe(r4, r8)
            r2.notifyInitialImageUrl()
            kotlin.Unit r0 = kotlin.Unit.f62964a
        Ld0:
            r12.Y(r7)
            goto L10d
        Ld4:
            r1 = 1938197591(0x73868c57, float:2.1320014E31)
            r12.P(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r5 = 201070790(0xbfc18c6, float:9.7104144E-32)
            r12.P(r5)
            r2 = r2 & 896(0x380, float:1.256E-42)
            if (r2 != r4) goto Le7
            goto Le8
        Le7:
            r0 = r7
        Le8:
            boolean r2 = r12.C(r9)
            r0 = r0 | r2
            boolean r2 = r12.O(r3)
            r0 = r0 | r2
            java.lang.Object r2 = r12.A()
            if (r0 != 0) goto Lfa
            if (r2 != r6) goto L102
        Lfa:
            com.apple.android.music.common.coil.h r2 = new com.apple.android.music.common.coil.h
            r2.<init>(r9, r8, r11, r3)
            r12.t(r2)
        L102:
            oi.p r2 = (p308oi.p) r2
            r12.Y(r7)
            p506z0.V.g(r1, r2, r12)
            r12.Y(r7)
        L10d:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto L11a
            com.apple.android.music.common.coil.g r0 = new com.apple.android.music.common.coil.g
            r0.<init>(r9, r10, r11, r13)
            r12.f85921d = r0
        L11a:
            return
    }

    public static final android.graphics.Bitmap c(android.content.Context r4, android.graphics.drawable.Drawable r5) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 != 0) goto L9
            r4 = 0
            return r4
        L9:
            int r4 = r5.getIntrinsicWidth()
            int r0 = r5.getIntrinsicHeight()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r4)
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            r3 = 0
            r5.setBounds(r3, r3, r1, r2)
            r5.draw(r0)
            return r4
    }
}
