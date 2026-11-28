package com.google.android.material.behavior;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class HideBottomViewOnScrollBehavior<V extends android.view.View> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashSet<com.google.android.material.behavior.HideBottomViewOnScrollBehavior.a> f54306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.animation.TimeInterpolator f54309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.animation.TimeInterpolator f54310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54313h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.ViewPropertyAnimator f54314j;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();
    }

    public HideBottomViewOnScrollBehavior() {
            r2 = this;
            r2.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r2.f54306a = r0
            r0 = 0
            r2.f54311f = r0
            r1 = 2
            r2.f54312g = r1
            r2.f54313h = r0
            return
    }

    public HideBottomViewOnScrollBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f54306a = r1
            r1 = 0
            r0.f54311f = r1
            r2 = 2
            r0.f54312g = r2
            r0.f54313h = r1
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, int r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r4 = r3.getMeasuredHeight()
            int r2 = r2.bottomMargin
            int r4 = r4 + r2
            r1.f54311f = r4
            android.content.Context r2 = r3.getContext()
            r4 = 2130969604(0x7f040404, float:1.7547895E38)
            r0 = 225(0xe1, float:3.15E-43)
            int r2 = p404tf.k.c(r2, r4, r0)
            r1.f54307b = r2
            android.content.Context r2 = r3.getContext()
            r4 = 2130969610(0x7f04040a, float:1.7547907E38)
            r0 = 175(0xaf, float:2.45E-43)
            int r2 = p404tf.k.c(r2, r4, r0)
            r1.f54308c = r2
            android.content.Context r2 = r3.getContext()
            o3.c r4 = Xe.b.f26358d
            r0 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r2 = p404tf.k.d(r2, r0, r4)
            r1.f54309d = r2
            android.content.Context r2 = r3.getContext()
            o3.a r3 = Xe.b.f26357c
            android.animation.TimeInterpolator r2 = p404tf.k.d(r2, r0, r3)
            r1.f54310e = r2
            r1 = 0
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, int r3, int r4, int r5, int[] r6) {
            r0 = this;
            java.util.LinkedHashSet<com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a> r1 = r0.f54306a
            if (r3 <= 0) goto L52
            int r3 = r0.f54312g
            r4 = 1
            if (r3 != r4) goto Lb
            goto L9c
        Lb:
            android.view.ViewPropertyAnimator r3 = r0.f54314j
            if (r3 == 0) goto L15
            r3.cancel()
            r2.clearAnimation()
        L15:
            r0.f54312g = r4
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r1.next()
            com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a r3 = (com.google.android.material.behavior.HideBottomViewOnScrollBehavior.a) r3
            r3.a()
            goto L1b
        L2b:
            int r1 = r0.f54311f
            int r3 = r0.f54313h
            int r1 = r1 + r3
            int r3 = r0.f54308c
            long r3 = (long) r3
            android.animation.TimeInterpolator r5 = r0.f54310e
            android.view.ViewPropertyAnimator r2 = r2.animate()
            float r1 = (float) r1
            android.view.ViewPropertyAnimator r1 = r2.translationY(r1)
            android.view.ViewPropertyAnimator r1 = r1.setInterpolator(r5)
            android.view.ViewPropertyAnimator r1 = r1.setDuration(r3)
            af.a r2 = new af.a
            r2.<init>(r0)
            android.view.ViewPropertyAnimator r1 = r1.setListener(r2)
            r0.f54314j = r1
            return
        L52:
            if (r3 >= 0) goto L9c
            int r3 = r0.f54312g
            r4 = 2
            if (r3 != r4) goto L5a
            goto L9c
        L5a:
            android.view.ViewPropertyAnimator r3 = r0.f54314j
            if (r3 == 0) goto L64
            r3.cancel()
            r2.clearAnimation()
        L64:
            r0.f54312g = r4
            java.util.Iterator r1 = r1.iterator()
        L6a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L7a
            java.lang.Object r3 = r1.next()
            com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a r3 = (com.google.android.material.behavior.HideBottomViewOnScrollBehavior.a) r3
            r3.a()
            goto L6a
        L7a:
            int r1 = r0.f54307b
            long r3 = (long) r1
            android.animation.TimeInterpolator r1 = r0.f54309d
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r5 = 0
            float r5 = (float) r5
            android.view.ViewPropertyAnimator r2 = r2.translationY(r5)
            android.view.ViewPropertyAnimator r1 = r2.setInterpolator(r1)
            android.view.ViewPropertyAnimator r1 = r1.setDuration(r3)
            af.a r2 = new af.a
            r2.<init>(r0)
            android.view.ViewPropertyAnimator r1 = r1.setListener(r2)
            r0.f54314j = r1
        L9c:
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean u(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3, android.view.View r4, int r5, int r6) {
            r0 = this;
            r0 = 2
            if (r5 != r0) goto L5
            r0 = 1
            return r0
        L5:
            r0 = 0
            return r0
    }
}
