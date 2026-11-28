package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f42649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Paint f42651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Paint f42652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f42653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f42655h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.common.views.q0.c f42656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.common.views.r0.a f42657k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements com.apple.android.music.common.views.q0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f42658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f42659b;

        @Override // com.apple.android.music.common.views.q0.c
        public final int a(int r2) {
                r1 = this;
                int[] r1 = r1.f42658a
                int r0 = r1.length
                int r2 = r2 % r0
                r1 = r1[r2]
                return r1
        }

        @Override // com.apple.android.music.common.views.q0.c
        public final int b(int r2) {
                r1 = this;
                int[] r1 = r1.f42659b
                int r0 = r1.length
                int r2 = r2 % r0
                r1 = r1[r2]
                return r1
        }
    }

    public r0(android.content.Context r9, android.util.AttributeSet r10) {
            r8 = this;
            r8.<init>(r9, r10)
            r0 = 0
            r8.setWillNotDraw(r0)
            android.content.res.Resources r1 = r8.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r9.getTheme()
            r4 = 16842800(0x1010030, float:2.3693693E-38)
            r5 = 1
            r3.resolveAttribute(r4, r2, r5)
            int r2 = r2.data
            int r3 = android.graphics.Color.red(r2)
            int r4 = android.graphics.Color.green(r2)
            int r5 = android.graphics.Color.blue(r2)
            r6 = 38
            int r3 = android.graphics.Color.argb(r6, r3, r4, r5)
            com.apple.android.music.common.views.r0$a r4 = new com.apple.android.music.common.views.r0$a
            r4.<init>()
            r8.f42657k = r4
            r5 = -13388315(0xffffffffff33b5e5, float:-2.3887626E38)
            int[] r5 = new int[]{r5}
            r4.f42658a = r5
            int r5 = android.graphics.Color.red(r2)
            int r6 = android.graphics.Color.green(r2)
            int r2 = android.graphics.Color.blue(r2)
            r7 = 32
            int r2 = android.graphics.Color.argb(r7, r5, r6, r2)
            int[] r2 = new int[]{r2}
            r4.f42659b = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r1
            int r2 = (int) r2
            r8.f42648a = r2
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r8.f42649b = r4
            r4.setColor(r3)
            r3 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r3
            int r1 = (int) r1
            r8.f42650c = r1
            if (r10 == 0) goto L85
            int[] r1 = com.apple.android.music.P0.f38155t
            android.content.res.TypedArray r9 = r9.obtainStyledAttributes(r10, r1)
            float r10 = r9.getDimension(r0, r3)
            int r10 = (int) r10
            r8.f42650c = r10
            r9.recycle()
        L85:
            android.graphics.Paint r9 = new android.graphics.Paint
            r9.<init>()
            r8.f42651d = r9
            int r10 = r8.f42650c
            float r10 = (float) r10
            r9.setStrokeWidth(r10)
            r9 = 1056964608(0x3f000000, float:0.5)
            r8.f42653f = r9
            android.graphics.Paint r9 = new android.graphics.Paint
            r9.<init>()
            r8.f42652e = r9
            float r8 = (float) r2
            r9.setStrokeWidth(r8)
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(android.graphics.Canvas r20) {
            r19 = this;
            r0 = r19
            int r1 = r0.getHeight()
            int r2 = r0.getChildCount()
            r3 = 0
            float r4 = r0.f42653f
            float r4 = java.lang.Math.max(r3, r4)
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = java.lang.Math.min(r4, r5)
            float r10 = (float) r1
            float r4 = r4 * r10
            int r4 = (int) r4
            com.apple.android.music.common.views.q0$c r6 = r0.f42656j
            if (r6 == 0) goto L20
        L1e:
            r12 = r6
            goto L23
        L20:
            com.apple.android.music.common.views.r0$a r6 = r0.f42657k
            goto L1e
        L23:
            if (r2 <= 0) goto Lbb
            int r6 = r0.f42654g
            android.view.View r6 = r0.getChildAt(r6)
            int r7 = r6.getLeft()
            int r6 = r6.getRight()
            int r8 = r0.f42654g
            int r8 = r12.a(r8)
            float r9 = r0.f42655h
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 <= 0) goto Laa
            int r3 = r0.f42654g
            int r9 = r0.getChildCount()
            int r9 = r9 + (-1)
            if (r3 >= r9) goto Laa
            int r3 = r0.f42654g
            int r3 = r3 + 1
            int r3 = r12.a(r3)
            if (r8 == r3) goto L85
            float r9 = r0.f42655h
            float r11 = r5 - r9
            int r13 = android.graphics.Color.red(r3)
            float r13 = (float) r13
            float r13 = r13 * r9
            int r14 = android.graphics.Color.red(r8)
            float r14 = (float) r14
            float r14 = r14 * r11
            float r14 = r14 + r13
            int r13 = android.graphics.Color.green(r3)
            float r13 = (float) r13
            float r13 = r13 * r9
            int r15 = android.graphics.Color.green(r8)
            float r15 = (float) r15
            float r15 = r15 * r11
            float r15 = r15 + r13
            int r3 = android.graphics.Color.blue(r3)
            float r3 = (float) r3
            float r3 = r3 * r9
            int r8 = android.graphics.Color.blue(r8)
            float r8 = (float) r8
            float r8 = r8 * r11
            float r8 = r8 + r3
            int r3 = (int) r14
            int r9 = (int) r15
            int r8 = (int) r8
            int r8 = android.graphics.Color.rgb(r3, r9, r8)
        L85:
            int r3 = r0.f42654g
            int r3 = r3 + 1
            android.view.View r3 = r0.getChildAt(r3)
            float r9 = r0.f42655h
            int r11 = r3.getLeft()
            float r11 = (float) r11
            float r9 = r9 * r11
            float r11 = r0.f42655h
            float r13 = r5 - r11
            float r7 = (float) r7
            float r13 = r13 * r7
            float r13 = r13 + r9
            int r7 = (int) r13
            int r3 = r3.getRight()
            float r3 = (float) r3
            float r11 = r11 * r3
            float r3 = r0.f42655h
            float r5 = r5 - r3
            float r3 = (float) r6
            float r5 = r5 * r3
            float r5 = r5 + r11
            int r6 = (int) r5
        Laa:
            android.graphics.Paint r11 = r0.f42651d
            r11.setColor(r8)
            float r7 = (float) r7
            int r3 = r0.f42650c
            int r3 = r1 - r3
            float r8 = (float) r3
            float r9 = (float) r6
            r6 = r20
            r6.drawRect(r7, r8, r9, r10, r11)
        Lbb:
            int r3 = r0.f42648a
            int r3 = r1 - r3
            float r8 = (float) r3
            int r3 = r0.getWidth()
            float r9 = (float) r3
            android.graphics.Paint r11 = r0.f42649b
            r7 = 0
            r6 = r20
            r6.drawRect(r7, r8, r9, r10, r11)
            int r1 = r1 - r4
            int r1 = r1 / 2
            r3 = 0
        Ld1:
            int r5 = r2 + (-1)
            if (r3 >= r5) goto Lfe
            android.view.View r5 = r0.getChildAt(r3)
            android.graphics.Paint r6 = r0.f42652e
            int r7 = r12.b(r3)
            r6.setColor(r7)
            int r7 = r5.getRight()
            float r14 = (float) r7
            float r15 = (float) r1
            int r5 = r5.getRight()
            float r5 = (float) r5
            int r7 = r1 + r4
            float r7 = (float) r7
            r13 = r20
            r16 = r5
            r18 = r6
            r17 = r7
            r13.drawLine(r14, r15, r16, r17, r18)
            int r3 = r3 + 1
            goto Ld1
        Lfe:
            return
    }
}
