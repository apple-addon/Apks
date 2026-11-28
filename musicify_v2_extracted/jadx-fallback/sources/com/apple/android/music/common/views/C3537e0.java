package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3537e0 extends com.apple.android.music.common.views.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.Bitmap f42578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Bitmap f42579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.Paint f42580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.Paint f42581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42582f;

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void a(android.graphics.Canvas r4) {
            r3 = this;
            android.graphics.Bitmap r0 = r3.f42578b
            r1 = 0
            if (r0 == 0) goto L12
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto L12
            android.graphics.Bitmap r0 = r3.f42578b
            android.graphics.Paint r2 = r3.f42580d
            r4.drawBitmap(r0, r1, r1, r2)
        L12:
            android.graphics.Bitmap r0 = r3.f42579c
            if (r0 == 0) goto L23
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto L23
            android.graphics.Bitmap r0 = r3.f42579c
            android.graphics.Paint r3 = r3.f42581e
            r4.drawBitmap(r0, r1, r1, r3)
        L23:
            return
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void d(int r20, int r21) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            android.graphics.Bitmap r3 = r0.f42578b
            if (r3 == 0) goto L10
            android.graphics.Bitmap r3 = r0.f42579c
            if (r3 != 0) goto Lf
            goto L10
        Lf:
            return
        L10:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
            r0.f42578b = r4
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
            r0.f42579c = r3
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r4 = 1050924810(0x3ea3d70a, float:0.32)
            int r10 = com.apple.android.music.utils.F.e(r4, r3)
            android.graphics.LinearGradient r5 = new android.graphics.LinearGradient
            int r3 = r1 / 2
            float r6 = (float) r3
            int r3 = r0.f42582f
            float r9 = (float) r3
            android.graphics.Shader$TileMode r12 = android.graphics.Shader.TileMode.CLAMP
            r7 = 0
            r11 = 0
            r8 = r6
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r3 = r5
            android.graphics.LinearGradient r5 = new android.graphics.LinearGradient
            float r7 = (float) r2
            int r4 = r0.f42582f
            int r2 = r2 - r4
            float r9 = (float) r2
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r17 = r7
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r0.f42580d = r2
            r2.setShader(r3)
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r0.f42581e = r2
            r2.setShader(r5)
            android.graphics.Canvas r13 = new android.graphics.Canvas
            android.graphics.Bitmap r2 = r0.f42578b
            r13.<init>(r2)
            float r1 = (float) r1
            android.graphics.Paint r2 = r0.f42580d
            r14 = 0
            r15 = 0
            r16 = r1
            r18 = r2
            r13.drawRect(r14, r15, r16, r17, r18)
            android.graphics.Bitmap r1 = r0.f42579c
            r13.setBitmap(r1)
            android.graphics.Paint r0 = r0.f42581e
            r18 = r0
            r13.drawRect(r14, r15, r16, r17, r18)
            return
    }
}
