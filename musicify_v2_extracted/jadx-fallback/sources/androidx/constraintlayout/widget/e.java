package androidx.constraintlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.View f30432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30433c;

    public e(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = -1
            r1.f30431a = r2
            r2 = 0
            r1.f30432b = r2
            r0 = 4
            r1.f30433c = r0
            r1.a(r2)
            return
    }

    public e(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = -1
            r0.f30431a = r1
            r1 = 0
            r0.f30432b = r1
            r1 = 4
            r0.f30433c = r1
            r0.a(r2)
            return
    }

    public e(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = -1
            r0.f30431a = r1
            r1 = 0
            r0.f30432b = r1
            r1 = 4
            r0.f30433c = r1
            r0.a(r2)
            return
    }

    public final void a(android.util.AttributeSet r5) {
            r4 = this;
            int r0 = r4.f30433c
            super.setVisibility(r0)
            r0 = -1
            r4.f30431a = r0
            if (r5 == 0) goto L3b
            android.content.Context r0 = r4.getContext()
            int[] r1 = p134g2.d.f58508c
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r1)
            int r0 = r5.getIndexCount()
            r1 = 0
        L19:
            if (r1 >= r0) goto L38
            int r2 = r5.getIndex(r1)
            if (r2 != 0) goto L2a
            int r3 = r4.f30431a
            int r2 = r5.getResourceId(r2, r3)
            r4.f30431a = r2
            goto L35
        L2a:
            r3 = 1
            if (r2 != r3) goto L35
            int r3 = r4.f30433c
            int r2 = r5.getInt(r2, r3)
            r4.f30433c = r2
        L35:
            int r1 = r1 + 1
            goto L19
        L38:
            r5.recycle()
        L3b:
            return
    }

    public android.view.View getContent() {
            r0 = this;
            android.view.View r0 = r0.f30432b
            return r0
    }

    public int getEmptyVisibility() {
            r0 = this;
            int r0 = r0.f30433c
            return r0
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r7) {
            r6 = this;
            boolean r6 = r6.isInEditMode()
            if (r6 == 0) goto L68
            r6 = 223(0xdf, float:3.12E-43)
            r7.drawRGB(r6, r6, r6)
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r0 = 255(0xff, float:3.57E-43)
            r1 = 210(0xd2, float:2.94E-43)
            r6.setARGB(r0, r1, r1, r1)
            android.graphics.Paint$Align r0 = android.graphics.Paint.Align.CENTER
            r6.setTextAlign(r0)
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            r1 = 0
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1)
            r6.setTypeface(r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r7.getClipBounds(r0)
            int r2 = r0.height()
            float r2 = (float) r2
            r6.setTextSize(r2)
            int r2 = r0.height()
            int r3 = r0.width()
            android.graphics.Paint$Align r4 = android.graphics.Paint.Align.LEFT
            r6.setTextAlign(r4)
            r4 = 1
            java.lang.String r5 = "?"
            r6.getTextBounds(r5, r1, r4, r0)
            float r1 = (float) r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r3
            int r4 = r0.width()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r1 = r1 - r4
            int r4 = r0.left
            float r4 = (float) r4
            float r1 = r1 - r4
            float r2 = (float) r2
            float r2 = r2 / r3
            int r4 = r0.height()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r4 = r4 + r2
            int r0 = r0.bottom
            float r0 = (float) r0
            float r4 = r4 - r0
            r7.drawText(r5, r1, r4, r6)
        L68:
            return
    }

    public void setContentId(int r3) {
            r2 = this;
            int r0 = r2.f30431a
            if (r0 != r3) goto L5
            goto L30
        L5:
            android.view.View r0 = r2.f30432b
            if (r0 == 0) goto L1a
            r1 = 0
            r0.setVisibility(r1)
            android.view.View r0 = r2.f30432b
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            r0.f30233f0 = r1
            r0 = 0
            r2.f30432b = r0
        L1a:
            r2.f30431a = r3
            r0 = -1
            if (r3 == r0) goto L30
            android.view.ViewParent r2 = r2.getParent()
            android.view.View r2 = (android.view.View) r2
            android.view.View r2 = r2.findViewById(r3)
            if (r2 == 0) goto L30
            r3 = 8
            r2.setVisibility(r3)
        L30:
            return
    }

    public void setEmptyVisibility(int r1) {
            r0 = this;
            r0.f30433c = r1
            return
    }
}
