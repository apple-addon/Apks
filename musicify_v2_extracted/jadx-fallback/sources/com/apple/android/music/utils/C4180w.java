package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4180w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f51458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f51459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.text.TextPaint f51460c;

    /* JADX INFO: renamed from: com.apple.android.music.utils.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f51461a;

        public a(android.widget.TextView r1) {
                r0 = this;
                r0.<init>()
                r0.f51461a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                android.widget.TextView r0 = r0.f51461a
                r0.requestLayout()
                return
        }
    }

    public C4180w(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f51459b = r1
            r0.f51458a = r2
            android.text.TextPaint r1 = new android.text.TextPaint
            r1.<init>()
            r0.f51460c = r1
            return
    }

    public static float a(java.lang.CharSequence r11, android.text.TextPaint r12, int r13, int r14, float r15, float r16) {
            float r0 = r16 - r15
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L9
            return r15
        L9:
            float r0 = r15 + r16
            float r9 = r0 / r2
            r12.setTextSize(r9)
            r10 = 1
            if (r14 <= r10) goto L23
            android.text.StaticLayout r0 = new android.text.StaticLayout
            android.text.Layout$Alignment r4 = android.text.Layout.Alignment.ALIGN_NORMAL
            r7 = 1
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r1 = r11
            r2 = r12
            r3 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L21:
            r6 = r0
            goto L25
        L23:
            r0 = 0
            goto L21
        L25:
            if (r6 == 0) goto L2b
            int r10 = r6.getLineCount()
        L2b:
            if (r10 <= r14) goto L38
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r9
            float r0 = a(r0, r1, r2, r3, r4, r5)
            return r0
        L38:
            r4 = r9
            if (r10 >= r14) goto L46
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r16
            float r0 = a(r0, r1, r2, r3, r4, r5)
            return r0
        L46:
            r0 = 0
            if (r6 != 0) goto L53
            int r2 = r11.length()
            float r0 = r12.measureText(r11, r0, r2)
            r6 = r0
            goto L67
        L53:
            int r2 = r6.getLineCount()
            r5 = 0
        L58:
            if (r0 >= r2) goto L66
            float r7 = r6.getLineWidth(r0)
            int r8 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r8 <= 0) goto L63
            r5 = r7
        L63:
            int r0 = r0 + 1
            goto L58
        L66:
            r6 = r5
        L67:
            float r7 = (float) r13
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 <= 0) goto L77
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r4
            r4 = r15
            float r0 = a(r0, r1, r2, r3, r4, r5)
            return r0
        L77:
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 >= 0) goto L86
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r16
            float r0 = a(r0, r1, r2, r3, r4, r5)
            return r0
        L86:
            return r4
    }

    public final boolean b(android.widget.TextView r14) {
            r13 = this;
            android.text.method.TransformationMethod r0 = r14.getTransformationMethod()
            boolean r0 = r0 instanceof android.text.method.SingleLineTransformationMethod
            r1 = 1
            if (r0 == 0) goto Lb
            r0 = r1
            goto Lf
        Lb:
            int r0 = r14.getMaxLines()
        Lf:
            r2 = 0
            if (r0 > 0) goto L13
            goto L5f
        L13:
            int r3 = r14.getWidth()
            int r4 = r14.getCompoundPaddingLeft()
            int r3 = r3 - r4
            int r4 = r14.getCompoundPaddingRight()
            int r8 = r3 - r4
            if (r8 > 0) goto L25
            goto L5f
        L25:
            java.lang.CharSequence r3 = r14.getText()
            android.text.method.TransformationMethod r4 = r14.getTransformationMethod()
            if (r4 == 0) goto L33
            java.lang.CharSequence r3 = r4.getTransformation(r3, r14)
        L33:
            r6 = r3
            android.text.TextPaint r7 = r13.f51460c
            android.text.TextPaint r13 = r14.getPaint()
            r7.set(r13)
            if (r0 != r1) goto L4d
            int r13 = r6.length()
            float r13 = r7.measureText(r6, r2, r13)
            float r14 = (float) r8
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r13 <= 0) goto L5f
            goto L5e
        L4d:
            android.text.StaticLayout r5 = new android.text.StaticLayout
            android.text.Layout$Alignment r9 = android.text.Layout.Alignment.ALIGN_NORMAL
            r11 = 0
            r12 = 1
            r10 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            int r13 = r5.getLineCount()
            if (r13 <= r0) goto L5f
        L5e:
            return r1
        L5f:
            return r2
    }

    public final void c(android.widget.TextView r8) {
            r7 = this;
            android.text.method.TransformationMethod r0 = r8.getTransformationMethod()
            boolean r0 = r0 instanceof android.text.method.SingleLineTransformationMethod
            if (r0 == 0) goto Lb
            r0 = 1
        L9:
            r4 = r0
            goto L10
        Lb:
            int r0 = r8.getMaxLines()
            goto L9
        L10:
            int r0 = r8.getWidth()
            int r1 = r8.getCompoundPaddingLeft()
            int r0 = r0 - r1
            int r1 = r8.getCompoundPaddingRight()
            int r3 = r0 - r1
            java.lang.CharSequence r0 = r8.getText()
            android.text.method.TransformationMethod r1 = r8.getTransformationMethod()
            if (r1 == 0) goto L2d
            java.lang.CharSequence r0 = r1.getTransformation(r0, r8)
        L2d:
            r1 = r0
            boolean r0 = r7.b(r8)
            if (r0 == 0) goto L52
            android.text.TextPaint r2 = r7.f51460c
            float r5 = r7.f51459b
            float r6 = r7.f51458a
            float r7 = a(r1, r2, r3, r4, r5, r6)
            float r0 = r8.getTextSize()
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto L52
            r0 = 0
            r8.setTextSize(r0, r7)
            com.apple.android.music.utils.w$a r7 = new com.apple.android.music.utils.w$a
            r7.<init>(r8)
            r8.post(r7)
        L52:
            return
    }
}
