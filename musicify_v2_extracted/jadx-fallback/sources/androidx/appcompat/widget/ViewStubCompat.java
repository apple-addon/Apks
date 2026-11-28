package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewStubCompat extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f29788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.LayoutInflater f29789d;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    public ViewStubCompat(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ViewStubCompat(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            r0 = 0
            r2.f29786a = r0
            int[] r1 = p191j.a.f59943C
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r1, r5, r0)
            r4 = 2
            r5 = -1
            int r4 = r3.getResourceId(r4, r5)
            r2.f29787b = r4
            r4 = 1
            int r1 = r3.getResourceId(r4, r0)
            r2.f29786a = r1
            int r5 = r3.getResourceId(r0, r5)
            r2.setId(r5)
            r3.recycle()
            r3 = 8
            r2.setVisibility(r3)
            r2.setWillNotDraw(r4)
            return
    }

    public final android.view.View a() {
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L4e
            int r1 = r4.f29786a
            if (r1 == 0) goto L46
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.LayoutInflater r1 = r4.f29789d
            if (r1 == 0) goto L13
            goto L1b
        L13:
            android.content.Context r1 = r4.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
        L1b:
            int r2 = r4.f29786a
            r3 = 0
            android.view.View r1 = r1.inflate(r2, r0, r3)
            int r2 = r4.f29787b
            r3 = -1
            if (r2 == r3) goto L2a
            r1.setId(r2)
        L2a:
            int r2 = r0.indexOfChild(r4)
            r0.removeViewInLayout(r4)
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            if (r3 == 0) goto L3b
            r0.addView(r1, r2, r3)
            goto L3e
        L3b:
            r0.addView(r1, r2)
        L3e:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r4.f29788c = r0
            return r1
        L46:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ViewStub must have a valid layoutResource"
            r4.<init>(r0)
            throw r4
        L4e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "ViewStub must have a non-null ViewGroup viewParent"
            r4.<init>(r0)
            throw r4
    }

    @Override // android.view.View
    public final void dispatchDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"MissingSuperCall"})
    public final void draw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    public int getInflatedId() {
            r0 = this;
            int r0 = r0.f29787b
            return r0
    }

    public android.view.LayoutInflater getLayoutInflater() {
            r0 = this;
            android.view.LayoutInflater r0 = r0.f29789d
            return r0
    }

    public int getLayoutResource() {
            r0 = this;
            int r0 = r0.f29786a
            return r0
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    public void setInflatedId(int r1) {
            r0 = this;
            r0.f29787b = r1
            return
    }

    public void setLayoutInflater(android.view.LayoutInflater r1) {
            r0 = this;
            r0.f29789d = r1
            return
    }

    public void setLayoutResource(int r1) {
            r0 = this;
            r0.f29786a = r1
            return
    }

    public void setOnInflateListener(androidx.appcompat.widget.ViewStubCompat.a r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
            r1 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r1.f29788c
            if (r0 == 0) goto L18
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L10
            r1.setVisibility(r2)
            return
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "setVisibility called on un-referenced view"
            r1.<init>(r2)
            throw r1
        L18:
            super.setVisibility(r2)
            if (r2 == 0) goto L22
            r0 = 4
            if (r2 != r0) goto L21
            goto L22
        L21:
            return
        L22:
            r1.a()
            return
    }
}
