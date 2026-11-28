package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.util.TypedValue f29598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.util.TypedValue f29599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.util.TypedValue f29600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.util.TypedValue f29601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.util.TypedValue f29602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.util.TypedValue f29603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Rect f29604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.widget.ContentFrameLayout.a f29605h;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    public ContentFrameLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ContentFrameLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ContentFrameLayout(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f29604g = r1
            return
    }

    public android.util.TypedValue getFixedHeightMajor() {
            r1 = this;
            android.util.TypedValue r0 = r1.f29602e
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f29602e = r0
        Lb:
            android.util.TypedValue r1 = r1.f29602e
            return r1
    }

    public android.util.TypedValue getFixedHeightMinor() {
            r1 = this;
            android.util.TypedValue r0 = r1.f29603f
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f29603f = r0
        Lb:
            android.util.TypedValue r1 = r1.f29603f
            return r1
    }

    public android.util.TypedValue getFixedWidthMajor() {
            r1 = this;
            android.util.TypedValue r0 = r1.f29600c
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f29600c = r0
        Lb:
            android.util.TypedValue r1 = r1.f29600c
            return r1
    }

    public android.util.TypedValue getFixedWidthMinor() {
            r1 = this;
            android.util.TypedValue r0 = r1.f29601d
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f29601d = r0
        Lb:
            android.util.TypedValue r1 = r1.f29601d
            return r1
    }

    public android.util.TypedValue getMinWidthMajor() {
            r1 = this;
            android.util.TypedValue r0 = r1.f29598a
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f29598a = r0
        Lb:
            android.util.TypedValue r1 = r1.f29598a
            return r1
    }

    public android.util.TypedValue getMinWidthMinor() {
            r1 = this;
            android.util.TypedValue r0 = r1.f29599b
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f29599b = r0
        Lb:
            android.util.TypedValue r1 = r1.f29599b
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            androidx.appcompat.widget.ContentFrameLayout$a r0 = r0.f29605h
            if (r0 == 0) goto La
            r0.getClass()
        La:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            androidx.appcompat.widget.ContentFrameLayout$a r2 = r2.f29605h
            if (r2 == 0) goto L45
            k.j r2 = (p212k.j) r2
            k.h r2 = r2.f61655a
            q.D r0 = r2.f61583T
            if (r0 == 0) goto L12
            r0.l()
        L12:
            android.widget.PopupWindow r0 = r2.f61588Y
            if (r0 == 0) goto L31
            android.view.Window r0 = r2.f61614x
            android.view.View r0 = r0.getDecorView()
            k.k r1 = r2.f61589Z
            r0.removeCallbacks(r1)
            android.widget.PopupWindow r0 = r2.f61588Y
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L2e
            android.widget.PopupWindow r0 = r2.f61588Y     // Catch: java.lang.IllegalArgumentException -> L2e
            r0.dismiss()     // Catch: java.lang.IllegalArgumentException -> L2e
        L2e:
            r0 = 0
            r2.f61588Y = r0
        L31:
            x2.Q r0 = r2.f61590a0
            if (r0 == 0) goto L38
            r0.b()
        L38:
            r0 = 0
            k.h$m r2 = r2.F(r0)
            androidx.appcompat.view.menu.f r2 = r2.f61645h
            if (r2 == 0) goto L45
            r0 = 1
            r2.c(r0)
        L45:
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r17, int r18) {
            r16 = this;
            r0 = r16
            android.content.Context r1 = r0.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r2 = r1.widthPixels
            int r3 = r1.heightPixels
            r4 = 1
            r5 = 0
            if (r2 >= r3) goto L18
            r2 = r4
            goto L19
        L18:
            r2 = r5
        L19:
            int r3 = android.view.View.MeasureSpec.getMode(r17)
            int r6 = android.view.View.MeasureSpec.getMode(r18)
            android.graphics.Rect r7 = r0.f29604g
            r8 = 6
            r9 = 5
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            r11 = 1073741824(0x40000000, float:2.0)
            if (r3 != r10) goto L62
            if (r2 == 0) goto L30
            android.util.TypedValue r12 = r0.f29601d
            goto L32
        L30:
            android.util.TypedValue r12 = r0.f29600c
        L32:
            if (r12 == 0) goto L62
            int r13 = r12.type
            if (r13 == 0) goto L62
            if (r13 != r9) goto L40
            float r12 = r12.getDimension(r1)
        L3e:
            int r12 = (int) r12
            goto L4c
        L40:
            if (r13 != r8) goto L4b
            int r13 = r1.widthPixels
            float r14 = (float) r13
            float r13 = (float) r13
            float r12 = r12.getFraction(r14, r13)
            goto L3e
        L4b:
            r12 = r5
        L4c:
            if (r12 <= 0) goto L62
            int r13 = r7.left
            int r14 = r7.right
            int r13 = r13 + r14
            int r12 = r12 - r13
            int r13 = android.view.View.MeasureSpec.getSize(r17)
            int r12 = java.lang.Math.min(r12, r13)
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r11)
            r13 = r4
            goto L65
        L62:
            r12 = r17
            r13 = r5
        L65:
            if (r6 != r10) goto L9d
            if (r2 == 0) goto L6c
            android.util.TypedValue r6 = r0.f29602e
            goto L6e
        L6c:
            android.util.TypedValue r6 = r0.f29603f
        L6e:
            if (r6 == 0) goto L9d
            int r14 = r6.type
            if (r14 == 0) goto L9d
            if (r14 != r9) goto L7c
            float r6 = r6.getDimension(r1)
        L7a:
            int r6 = (int) r6
            goto L88
        L7c:
            if (r14 != r8) goto L87
            int r14 = r1.heightPixels
            float r15 = (float) r14
            float r14 = (float) r14
            float r6 = r6.getFraction(r15, r14)
            goto L7a
        L87:
            r6 = r5
        L88:
            if (r6 <= 0) goto L9d
            int r14 = r7.top
            int r15 = r7.bottom
            int r14 = r14 + r15
            int r6 = r6 - r14
            int r14 = android.view.View.MeasureSpec.getSize(r18)
            int r6 = java.lang.Math.min(r6, r14)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r11)
            goto L9f
        L9d:
            r6 = r18
        L9f:
            super.onMeasure(r12, r6)
            int r12 = r0.getMeasuredWidth()
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r11)
            if (r13 != 0) goto Lde
            if (r3 != r10) goto Lde
            if (r2 == 0) goto Lb3
            android.util.TypedValue r2 = r0.f29599b
            goto Lb5
        Lb3:
            android.util.TypedValue r2 = r0.f29598a
        Lb5:
            if (r2 == 0) goto Lde
            int r3 = r2.type
            if (r3 == 0) goto Lde
            if (r3 != r9) goto Lc3
            float r1 = r2.getDimension(r1)
        Lc1:
            int r1 = (int) r1
            goto Lcf
        Lc3:
            if (r3 != r8) goto Lce
            int r1 = r1.widthPixels
            float r3 = (float) r1
            float r1 = (float) r1
            float r1 = r2.getFraction(r3, r1)
            goto Lc1
        Lce:
            r1 = r5
        Lcf:
            if (r1 <= 0) goto Ld7
            int r2 = r7.left
            int r3 = r7.right
            int r2 = r2 + r3
            int r1 = r1 - r2
        Ld7:
            if (r12 >= r1) goto Lde
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r11)
            goto Ldf
        Lde:
            r4 = r5
        Ldf:
            if (r4 == 0) goto Le4
            super.onMeasure(r14, r6)
        Le4:
            return
    }

    public void setAttachListener(androidx.appcompat.widget.ContentFrameLayout.a r1) {
            r0 = this;
            r0.f29605h = r1
            return
    }
}
