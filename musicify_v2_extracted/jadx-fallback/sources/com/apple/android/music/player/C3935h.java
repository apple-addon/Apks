package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3935h implements p308oi.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.CustomTextView f46939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f46940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float[] f46941c;

    public /* synthetic */ C3935h(com.apple.android.music.common.views.CustomTextView r1, float r2, float[] r3) {
            r0 = this;
            r0.<init>()
            r0.f46939a = r1
            r0.f46940b = r2
            r0.f46941c = r3
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
            r3 = this;
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0 = 1
            float r0 = (float) r0
            float r4 = r4 - r0
            float r4 = r4 * r6
            float r4 = r4 + r0
            com.apple.android.music.common.views.CustomTextView r1 = r3.f46939a
            r1.setScaleX(r4)
            r1.setScaleY(r4)
            float r5 = (float) r5
            float r6 = r6 * r5
            int r5 = p347qi.a.b(r6)
            r6 = 255(0xff, float:3.57E-43)
            int r5 = android.graphics.Color.argb(r5, r6, r6, r6)
            r6 = 0
            float r2 = r3.f46940b
            r1.setShadowLayer(r2, r6, r6, r5)
            float r4 = r4 - r0
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            android.text.TextPaint r6 = r1.getPaint()
            java.lang.CharSequence r0 = r1.getText()
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            r2 = 0
            r6.getTextBounds(r0, r2, r1, r5)
            int r5 = r5.width()
            float r5 = (float) r5
            float r4 = r4 * r5
            r5 = 2
            float r5 = (float) r5
            float r4 = r4 / r5
            float[] r3 = r3.f46941c
            r3[r7] = r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
