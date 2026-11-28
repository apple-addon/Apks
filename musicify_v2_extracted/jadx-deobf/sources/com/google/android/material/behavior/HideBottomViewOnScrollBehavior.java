package com.google.android.material.behavior;

import af.C8512a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p491Xe.C7829b;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC8844c<V> {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet<InterfaceC17544a> f55754a;

    /* JADX INFO: renamed from: b */
    public int f55755b;

    /* JADX INFO: renamed from: c */
    public int f55756c;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f55757d;

    /* JADX INFO: renamed from: e */
    public TimeInterpolator f55758e;

    /* JADX INFO: renamed from: f */
    public int f55759f;

    /* JADX INFO: renamed from: g */
    public int f55760g;

    /* JADX INFO: renamed from: h */
    public int f55761h;

    /* JADX INFO: renamed from: j */
    public ViewPropertyAnimator f55762j;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17544a {
        /* JADX INFO: renamed from: a */
        void m22210a();
    }

    public HideBottomViewOnScrollBehavior() {
        this.f55754a = new LinkedHashSet<>();
        this.f55759f = 0;
        this.f55760g = 2;
        this.f55761h = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        this.f55759f = v9.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v9.getLayoutParams()).bottomMargin;
        this.f55755b = C23338k.m29646c(v9.getContext(), R.attr.motionDurationLong2, C13449BR.isFirst);
        this.f55756c = C23338k.m29646c(v9.getContext(), R.attr.motionDurationMedium4, C13449BR.hideSeparatorItemAtPosition);
        this.f55757d = C23338k.m29647d(v9.getContext(), R.attr.motionEasingEmphasizedInterpolator, C7829b.f26711d);
        this.f55758e = C23338k.m29647d(v9.getContext(), R.attr.motionEasingEmphasizedInterpolator, C7829b.f26710c);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: q */
    public final void mo11621q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
        LinkedHashSet<InterfaceC17544a> linkedHashSet = this.f55754a;
        if (i10 > 0) {
            if (this.f55760g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f55762j;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f55760g = 1;
            Iterator<InterfaceC17544a> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                it.next().m22210a();
            }
            this.f55762j = view.animate().translationY(this.f55759f + this.f55761h).setInterpolator(this.f55758e).setDuration(this.f55756c).setListener(new C8512a(this));
            return;
        }
        if (i10 >= 0 || this.f55760g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f55762j;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f55760g = 2;
        Iterator<InterfaceC17544a> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            it2.next().m22210a();
        }
        this.f55762j = view.animate().translationY(0).setInterpolator(this.f55757d).setDuration(this.f55755b).setListener(new C8512a(this));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: u */
    public boolean mo11625u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
        return i10 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55754a = new LinkedHashSet<>();
        this.f55759f = 0;
        this.f55760g = 2;
        this.f55761h = 0;
    }
}
