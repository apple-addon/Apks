package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R3\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR3\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007`\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0012"}, d2 = {"Lp1/X;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", "LR1/b;", "Lo1/E;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "getHolderToLayoutNode", "()Ljava/util/HashMap;", "holderToLayoutNode", "b", "getLayoutNodeToHolder", "layoutNodeToHolder", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class X extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<R1.b, p291o1.E> f67868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap<p291o1.E, R1.b> f67869b;

    public X(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.setClipChildren(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f67868a = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f67869b = r1
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    public final java.util.HashMap<R1.b, p291o1.E> getHolderToLayoutNode() {
            r0 = this;
            java.util.HashMap<R1.b, o1.E> r0 = r0.f67868a
            return r0
    }

    public final java.util.HashMap<p291o1.E, R1.b> getLayoutNodeToHolder() {
            r0 = this;
            java.util.HashMap<o1.E, R1.b> r0 = r0.f67869b
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ android.view.ViewParent invalidateChildInParent(int[] r1, android.graphics.Rect r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @android.annotation.SuppressLint({"MissingSuperCall"})
    public final void onDescendantInvalidated(android.view.View r1, android.view.View r2) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            java.util.HashMap<R1.b, o1.E> r0 = r0.f67868a
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            R1.b r1 = (R1.b) r1
            int r2 = r1.getLeft()
            int r3 = r1.getTop()
            int r4 = r1.getRight()
            int r5 = r1.getBottom()
            r1.layout(r2, r3, r4, r5)
            goto Lc
        L2c:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            r1 = 0
            r2 = 1
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 != r3) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 != 0) goto L14
            java.lang.String r0 = "widthMeasureSpec should be EXACTLY"
            p234l1.a.a(r0)
        L14:
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            if (r0 != r3) goto L1b
            r1 = r2
        L1b:
            if (r1 != 0) goto L22
            java.lang.String r0 = "heightMeasureSpec should be EXACTLY"
            p234l1.a.a(r0)
        L22:
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            r4.setMeasuredDimension(r5, r6)
            java.util.HashMap<R1.b, o1.E> r4 = r4.f67868a
            java.util.Set r4 = r4.keySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L39:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L54
            java.lang.Object r5 = r4.next()
            R1.b r5 = (R1.b) r5
            int r6 = r5.f16319a0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == r0) goto L39
            int r1 = r5.f16321b0
            if (r1 != r0) goto L50
            goto L39
        L50:
            r5.measure(r6, r1)
            goto L39
        L54:
            return
    }

    @Override // android.view.View, android.view.ViewParent
    @android.annotation.SuppressLint({"MissingSuperCall"})
    public final void requestLayout() {
            r5 = this;
            r5.cleanupLayoutState(r5)
            int r0 = r5.getChildCount()
            r1 = 0
            r2 = r1
        L9:
            if (r2 >= r0) goto L26
            android.view.View r3 = r5.getChildAt(r2)
            java.util.HashMap<R1.b, o1.E> r4 = r5.f67868a
            java.lang.Object r4 = r4.get(r3)
            o1.E r4 = (p291o1.E) r4
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L23
            if (r4 == 0) goto L23
            r3 = 7
            p291o1.E.g0(r4, r1, r3)
        L23:
            int r2 = r2 + 1
            goto L9
        L26:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            r0 = 0
            return r0
    }
}
