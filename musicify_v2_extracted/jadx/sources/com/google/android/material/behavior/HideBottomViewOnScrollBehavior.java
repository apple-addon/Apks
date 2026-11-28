package com.google.android.material.behavior;

import Xe.b;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p404tf.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet<a> f54306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f54309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f54310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54313h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewPropertyAnimator f54314j;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();
    }

    public HideBottomViewOnScrollBehavior() {
        this.f54306a = new LinkedHashSet<>();
        this.f54311f = 0;
        this.f54312g = 2;
        this.f54313h = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        this.f54311f = v9.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v9.getLayoutParams()).bottomMargin;
        this.f54307b = k.c(v9.getContext(), R.attr.motionDurationLong2, BR.isFirst);
        this.f54308c = k.c(v9.getContext(), R.attr.motionDurationMedium4, BR.hideSeparatorItemAtPosition);
        this.f54309d = k.d(v9.getContext(), R.attr.motionEasingEmphasizedInterpolator, b.f26358d);
        this.f54310e = k.d(v9.getContext(), R.attr.motionEasingEmphasizedInterpolator, b.f26357c);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
        LinkedHashSet<a> linkedHashSet = this.f54306a;
        if (i10 > 0) {
            if (this.f54312g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f54314j;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f54312g = 1;
            Iterator<a> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f54314j = view.animate().translationY(this.f54311f + this.f54313h).setInterpolator(this.f54310e).setDuration(this.f54308c).setListener(new p017af.a(this));
            return;
        }
        if (i10 >= 0 || this.f54312g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f54314j;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f54312g = 2;
        Iterator<a> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        this.f54314j = view.animate().translationY(0).setInterpolator(this.f54309d).setDuration(this.f54307b).setListener(new p017af.a(this));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
        return i10 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f54306a = new LinkedHashSet<>();
        this.f54311f = 0;
        this.f54312g = 2;
        this.f54313h = 0;
    }
}
