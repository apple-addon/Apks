package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00028\u0000\"\n\b\u0000\u0010\u0019*\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/animation/LayoutTransition;", "transition", "", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", "listener", "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "Landroidx/fragment/app/o;", "F", "getFragment", "()Landroidx/fragment/app/o;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FragmentContainerView extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f30862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f30863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.View.OnApplyWindowInsetsListener f30864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30865d;

    public FragmentContainerView(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f30862a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f30863b = r2
            r2 = 1
            r1.f30865d = r2
            return
    }

    public FragmentContainerView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public FragmentContainerView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3, r4, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.f30862a = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.f30863b = r5
            r5 = 1
            r2.f30865d = r5
            if (r4 == 0) goto L5e
            java.lang.String r5 = r4.getClassAttribute()
            int[] r0 = V2.a.f23369b
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r1, r1)
            if (r5 != 0) goto L2f
            java.lang.String r5 = r3.getString(r1)
            java.lang.String r4 = "android:name"
            goto L31
        L2f:
            java.lang.String r4 = "class"
        L31:
            r3.recycle()
            if (r5 == 0) goto L5e
            boolean r2 = r2.isInEditMode()
            if (r2 == 0) goto L3d
            goto L5e
        L3d:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "FragmentContainerView must be within a FragmentActivity to use "
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r4 = "=\""
            r3.append(r4)
            r3.append(r5)
            r4 = 34
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L5e:
            return
    }

    public FragmentContainerView(android.content.Context r6, android.util.AttributeSet r7, androidx.fragment.app.G r8) {
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "fm"
            kotlin.jvm.internal.l.g(r8, r0)
            r5.<init>(r6, r7)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f30862a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f30863b = r0
            r0 = 1
            r5.f30865d = r0
            java.lang.String r1 = r7.getClassAttribute()
            int[] r2 = V2.a.f23369b
            r3 = 0
            android.content.res.TypedArray r2 = r6.obtainStyledAttributes(r7, r2, r3, r3)
            if (r1 != 0) goto L34
            java.lang.String r1 = r2.getString(r3)
        L34:
            java.lang.String r3 = r2.getString(r0)
            r2.recycle()
            int r2 = r5.getId()
            androidx.fragment.app.o r4 = r8.D(r2)
            if (r1 == 0) goto L94
            if (r4 != 0) goto L94
            r4 = -1
            if (r2 != r4) goto L61
            if (r3 == 0) goto L53
            java.lang.String r5 = " with tag "
            java.lang.String r5 = r5.concat(r3)
            goto L55
        L53:
            java.lang.String r5 = ""
        L55:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "FragmentContainerView must have an android:id to add Fragment "
            java.lang.String r5 = F9.j.c(r7, r1, r5)
            r6.<init>(r5)
            throw r6
        L61:
            androidx.fragment.app.x r4 = r8.K()
            r6.getClassLoader()
            androidx.fragment.app.o r1 = r4.a(r1)
            java.lang.String r4 = "fm.fragmentFactory.insta…ontext.classLoader, name)"
            kotlin.jvm.internal.l.f(r1, r4)
            r1.mFragmentId = r2
            r1.mContainerId = r2
            r1.mTag = r3
            r1.mFragmentManager = r8
            androidx.fragment.app.y<?> r2 = r8.f30901v
            r1.mHost = r2
            r2 = 0
            r1.onInflate(r6, r7, r2)
            androidx.fragment.app.a r6 = new androidx.fragment.app.a
            r6.<init>(r8)
            r6.f30993p = r0
            r1.mContainer = r5
            int r7 = r5.getId()
            r6.d(r7, r1, r3, r0)
            r6.j()
        L94:
            androidx.fragment.app.Q r6 = r8.f30883c
            java.util.ArrayList r6 = r6.d()
            java.util.Iterator r6 = r6.iterator()
        L9e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lc4
            java.lang.Object r7 = r6.next()
            androidx.fragment.app.O r7 = (androidx.fragment.app.O) r7
            androidx.fragment.app.o r8 = r7.f30964c
            int r0 = r8.mContainerId
            int r1 = r5.getId()
            if (r0 != r1) goto L9e
            android.view.View r0 = r8.mView
            if (r0 == 0) goto L9e
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L9e
            r8.mContainer = r5
            r7.a()
            goto L9e
        Lc4:
            return
    }

    public final void a(android.view.View r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f30863b
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Ld
            java.util.ArrayList r1 = r1.f30862a
            r1.add(r2)
        Ld:
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r3, int r4, android.view.ViewGroup.LayoutParams r5) {
            r2 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 2131362815(0x7f0a03ff, float:1.8345421E38)
            java.lang.Object r0 = r3.getTag(r0)
            boolean r1 = r0 instanceof androidx.fragment.app.ComponentCallbacksC2867o
            if (r1 == 0) goto L13
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L1a
            super.addView(r3, r4, r5)
            return
        L1a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Views added to a FragmentContainerView must be associated with a Fragment. View "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r3 = " is not associated with a Fragment."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final android.view.WindowInsets dispatchApplyWindowInsets(android.view.WindowInsets r5) {
            r4 = this;
            java.lang.String r0 = "insets"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
            x2.V r1 = p468x2.V.h(r0, r5)
            android.view.View$OnApplyWindowInsetsListener r2 = r4.f30864c
            if (r2 == 0) goto L1f
            kotlin.jvm.internal.l.d(r2)
            android.view.WindowInsets r1 = r2.onApplyWindowInsets(r4, r5)
            java.lang.String r2 = "onApplyWindowInsetsListe…lyWindowInsets(v, insets)"
            kotlin.jvm.internal.l.f(r1, r2)
            x2.V r0 = p468x2.V.h(r0, r1)
            goto L23
        L1f:
            x2.V r0 = p468x2.E.g(r4, r1)
        L23:
            java.lang.String r1 = "if (applyWindowInsetsLis…, insetsCompat)\n        }"
            kotlin.jvm.internal.l.f(r0, r1)
            x2.V$k r1 = r0.f82818a
            boolean r1 = r1.o()
            if (r1 != 0) goto L41
            int r1 = r4.getChildCount()
            r2 = 0
        L35:
            if (r2 >= r1) goto L41
            android.view.View r3 = r4.getChildAt(r2)
            p468x2.E.c(r3, r0)
            int r2 = r2 + 1
            goto L35
        L41:
            return r5
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r5) {
            r4 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r4.f30865d
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = r4.f30862a
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            android.view.View r1 = (android.view.View) r1
            long r2 = r4.getDrawingTime()
            super.drawChild(r5, r1, r2)
            goto Lf
        L23:
            super.dispatchDraw(r5)
            return
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(android.graphics.Canvas r3, android.view.View r4, long r5) {
            r2 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r2.f30865d
            if (r0 == 0) goto L1e
            java.util.ArrayList r0 = r2.f30862a
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1e
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto L1e
            r2 = 0
            return r2
        L1e:
            boolean r2 = super.drawChild(r3, r4, r5)
            return r2
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r0 = r1.f30863b
            r0.remove(r2)
            java.util.ArrayList r0 = r1.f30862a
            boolean r0 = r0.remove(r2)
            if (r0 == 0) goto L15
            r0 = 1
            r1.f30865d = r0
        L15:
            super.endViewTransition(r2)
            return
    }

    public final <F extends androidx.fragment.app.ComponentCallbacksC2867o> F getFragment() {
            r4 = this;
            androidx.fragment.app.o r0 = androidx.fragment.app.G.F(r4)
            if (r0 == 0) goto L32
            boolean r1 = r0.isAdded()
            if (r1 == 0) goto L11
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            goto L4f
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "The Fragment "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = " that owns View "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r4 = " has already been destroyed. Nested fragments should always use the child FragmentManager."
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
        L32:
            android.content.Context r0 = r4.getContext()
        L36:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L48
            boolean r1 = r0 instanceof androidx.fragment.app.ActivityC2871t
            if (r1 == 0) goto L41
            androidx.fragment.app.t r0 = (androidx.fragment.app.ActivityC2871t) r0
            goto L49
        L41:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto L36
        L48:
            r0 = 0
        L49:
            if (r0 == 0) goto L58
            androidx.fragment.app.H r0 = r0.M()
        L4f:
            int r4 = r4.getId()
            androidx.fragment.app.o r4 = r0.D(r4)
            return r4
        L58:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "View "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " is not within a subclass of FragmentActivity."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }

    @Override // android.view.View
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r1) {
            r0 = this;
            java.lang.String r0 = "insets"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
            r3 = this;
            int r0 = r3.getChildCount()
            int r0 = r0 + (-1)
        L6:
            r1 = -1
            if (r1 >= r0) goto L18
            android.view.View r1 = r3.getChildAt(r0)
            java.lang.String r2 = "view"
            kotlin.jvm.internal.l.f(r1, r2)
            r3.a(r1)
            int r0 = r0 + (-1)
            goto L6
        L18:
            super.removeAllViewsInLayout()
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.a(r2)
            super.removeView(r2)
            return
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int r3) {
            r2 = this;
            android.view.View r0 = r2.getChildAt(r3)
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.a(r0)
            super.removeViewAt(r3)
            return
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.a(r2)
            super.removeViewInLayout(r2)
            return
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int r5, int r6) {
            r4 = this;
            int r0 = r5 + r6
            r1 = r5
        L3:
            if (r1 >= r0) goto L14
            android.view.View r2 = r4.getChildAt(r1)
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.f(r2, r3)
            r4.a(r2)
            int r1 = r1 + 1
            goto L3
        L14:
            super.removeViews(r5, r6)
            return
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int r5, int r6) {
            r4 = this;
            int r0 = r5 + r6
            r1 = r5
        L3:
            if (r1 >= r0) goto L14
            android.view.View r2 = r4.getChildAt(r1)
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.f(r2, r3)
            r4.a(r2)
            int r1 = r1 + 1
            goto L3
        L14:
            super.removeViewsInLayout(r5, r6)
            return
    }

    public final void setDrawDisappearingViewsLast(boolean r1) {
            r0 = this;
            r0.f30865d = r1
            return
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(android.animation.LayoutTransition r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\"."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(android.view.View.OnApplyWindowInsetsListener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f30864c = r2
            return
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.ViewParent r0 = r2.getParent()
            if (r0 != r1) goto L10
            java.util.ArrayList r0 = r1.f30863b
            r0.add(r2)
        L10:
            super.startViewTransition(r2)
            return
    }
}
