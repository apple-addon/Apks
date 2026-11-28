package p330q;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5722a extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.AbstractC5722a.C0807a f68790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f68791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.widget.ActionMenuView f68792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.appcompat.widget.a f68793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p468x2.Q f68795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68797h;

    /* JADX INFO: renamed from: q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0807a implements p468x2.S {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f68798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f68799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p330q.AbstractC5722a f68800c;

        public C0807a(p330q.AbstractC5722a r1) {
                r0 = this;
                r0.<init>()
                r0.f68800c = r1
                r1 = 0
                r0.f68798a = r1
                return
        }

        @Override // p468x2.S
        public final void b() {
                r2 = this;
                boolean r0 = r2.f68798a
                if (r0 == 0) goto L5
                return
            L5:
                q.a r0 = r2.f68800c
                r1 = 0
                r0.f68795f = r1
                int r2 = r2.f68799b
                p330q.AbstractC5722a.b(r0, r2)
                return
        }

        @Override // p468x2.S
        public final void c() {
                r1 = this;
                r0 = 1
                r1.f68798a = r0
                return
        }

        @Override // p468x2.S
        public final void d() {
                r1 = this;
                q.a r0 = r1.f68800c
                p330q.AbstractC5722a.a(r0)
                r0 = 0
                r1.f68798a = r0
                return
        }
    }

    public AbstractC5722a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public AbstractC5722a(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            q.a$a r4 = new q.a$a
            r4.<init>(r2)
            r2.f68790a = r4
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            android.content.res.Resources$Theme r5 = r3.getTheme()
            r0 = 2130968583(0x7f040007, float:1.7545824E38)
            r1 = 1
            boolean r5 = r5.resolveAttribute(r0, r4, r1)
            if (r5 == 0) goto L2b
            int r5 = r4.resourceId
            if (r5 == 0) goto L2b
            android.view.ContextThemeWrapper r5 = new android.view.ContextThemeWrapper
            int r4 = r4.resourceId
            r5.<init>(r3, r4)
            r2.f68791b = r5
            return
        L2b:
            r2.f68791b = r3
            return
    }

    public static /* synthetic */ void a(p330q.AbstractC5722a r1) {
            r0 = 0
            super.setVisibility(r0)
            return
    }

    public static /* synthetic */ void b(p330q.AbstractC5722a r0, int r1) {
            super.setVisibility(r1)
            return
    }

    public static int c(android.view.View r1, int r2, int r3) {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r1.measure(r0, r3)
            int r1 = r1.getMeasuredWidth()
            int r2 = r2 - r1
            r1 = 0
            int r1 = java.lang.Math.max(r1, r2)
            return r1
    }

    public static int d(int r3, int r4, int r5, android.view.View r6, boolean r7) {
            int r0 = r6.getMeasuredWidth()
            int r1 = r6.getMeasuredHeight()
            r2 = 2
            int r4 = G3.f.a(r5, r1, r2, r4)
            if (r7 == 0) goto L16
            int r5 = r3 - r0
            int r1 = r1 + r4
            r6.layout(r5, r4, r3, r1)
            goto L1c
        L16:
            int r5 = r3 + r0
            int r1 = r1 + r4
            r6.layout(r3, r4, r5, r1)
        L1c:
            if (r7 == 0) goto L20
            int r3 = -r0
            return r3
        L20:
            return r0
    }

    public final p468x2.Q e(int r4, long r5) {
            r3 = this;
            x2.Q r0 = r3.f68795f
            if (r0 == 0) goto L7
            r0.b()
        L7:
            q.a$a r0 = r3.f68790a
            r1 = 0
            if (r4 != 0) goto L2b
            int r2 = r3.getVisibility()
            if (r2 == 0) goto L15
            r3.setAlpha(r1)
        L15:
            x2.Q r3 = p468x2.E.b(r3)
            r1 = 1065353216(0x3f800000, float:1.0)
            r3.a(r1)
            r3.c(r5)
            q.a r5 = r0.f68800c
            r5.f68795f = r3
            r0.f68799b = r4
            r3.d(r0)
            return r3
        L2b:
            x2.Q r3 = p468x2.E.b(r3)
            r3.a(r1)
            r3.c(r5)
            q.a r5 = r0.f68800c
            r5.f68795f = r3
            r0.f68799b = r4
            r3.d(r0)
            return r3
    }

    public int getAnimatedVisibility() {
            r1 = this;
            x2.Q r0 = r1.f68795f
            if (r0 == 0) goto L9
            q.a$a r1 = r1.f68790a
            int r1 = r1.f68799b
            return r1
        L9:
            int r1 = r1.getVisibility()
            return r1
    }

    public int getContentHeight() {
            r0 = this;
            int r0 = r0.f68794e
            return r0
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r5) {
            r4 = this;
            super.onConfigurationChanged(r5)
            android.content.Context r5 = r4.getContext()
            int[] r0 = p191j.a.f59944a
            r1 = 0
            r2 = 2130968586(0x7f04000a, float:1.754583E38)
            r3 = 0
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r1, r0, r2, r3)
            r0 = 13
            int r0 = r5.getLayoutDimension(r0, r3)
            r4.setContentHeight(r0)
            r5.recycle()
            androidx.appcompat.widget.a r4 = r4.f68793d
            if (r4 == 0) goto L36
            android.content.Context r5 = r4.f29372b
            o.a r5 = p289o.a.a(r5)
            int r5 = r5.b()
            r4.f29793Q = r5
            androidx.appcompat.view.menu.f r4 = r4.f29373c
            if (r4 == 0) goto L36
            r5 = 1
            r4.p(r5)
        L36:
            return
    }

    @Override // android.view.View
    public final boolean onHoverEvent(android.view.MotionEvent r6) {
            r5 = this;
            int r0 = r6.getActionMasked()
            r1 = 0
            r2 = 9
            if (r0 != r2) goto Lb
            r5.f68797h = r1
        Lb:
            boolean r3 = r5.f68797h
            r4 = 1
            if (r3 != 0) goto L1a
            boolean r6 = super.onHoverEvent(r6)
            if (r0 != r2) goto L1a
            if (r6 != 0) goto L1a
            r5.f68797h = r4
        L1a:
            r6 = 10
            if (r0 == r6) goto L23
            r6 = 3
            if (r0 != r6) goto L22
            goto L23
        L22:
            return r4
        L23:
            r5.f68797h = r1
            return r4
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            int r0 = r5.getActionMasked()
            r1 = 0
            if (r0 != 0) goto L9
            r4.f68796g = r1
        L9:
            boolean r2 = r4.f68796g
            r3 = 1
            if (r2 != 0) goto L18
            boolean r5 = super.onTouchEvent(r5)
            if (r0 != 0) goto L18
            if (r5 != 0) goto L18
            r4.f68796g = r3
        L18:
            if (r0 == r3) goto L1f
            r5 = 3
            if (r0 != r5) goto L1e
            goto L1f
        L1e:
            return r3
        L1f:
            r4.f68796g = r1
            return r3
    }

    public void setContentHeight(int r1) {
            r0 = this;
            r0.f68794e = r1
            r0.requestLayout()
            return
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
            r1 = this;
            int r0 = r1.getVisibility()
            if (r2 == r0) goto L10
            x2.Q r0 = r1.f68795f
            if (r0 == 0) goto Ld
            r0.b()
        Ld:
            super.setVisibility(r2)
        L10:
            return
    }
}
