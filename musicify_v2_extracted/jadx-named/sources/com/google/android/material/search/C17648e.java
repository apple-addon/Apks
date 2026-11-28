package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.C17648e;
import java.util.WeakHashMap;
import p047C3.C0496J;
import p150H.C1787a;
import p196J4.C2802w1;
import p491Xe.C7829b;
import p755m.C20419b;
import p787o2.C21040a;
import p788o3.C21044b;
import p855rf.C22957A;
import p855rf.C22965e;
import p855rf.C22966f;
import p855rf.C22970j;
import p855rf.C22976p;
import p855rf.C22977q;
import p855rf.C22985y;
import p943x2.C24861E;
import p943x2.C24873Q;
import tf.C23335h;

/* JADX INFO: renamed from: com.google.android.material.search.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17648e {

    /* JADX INFO: renamed from: a */
    public final SearchView f56444a;

    /* JADX INFO: renamed from: b */
    public final View f56445b;

    /* JADX INFO: renamed from: c */
    public final ClippableRoundedCornerLayout f56446c;

    /* JADX INFO: renamed from: d */
    public final FrameLayout f56447d;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f56448e;

    /* JADX INFO: renamed from: f */
    public final MaterialToolbar f56449f;

    /* JADX INFO: renamed from: g */
    public final Toolbar f56450g;

    /* JADX INFO: renamed from: h */
    public final TextView f56451h;

    /* JADX INFO: renamed from: i */
    public final EditText f56452i;

    /* JADX INFO: renamed from: j */
    public final ImageButton f56453j;

    /* JADX INFO: renamed from: k */
    public final View f56454k;

    /* JADX INFO: renamed from: l */
    public final TouchObserverFrameLayout f56455l;

    /* JADX INFO: renamed from: m */
    public final C23335h f56456m;

    /* JADX INFO: renamed from: n */
    public AnimatorSet f56457n;

    /* JADX INFO: renamed from: o */
    public SearchBar f56458o;

    /* JADX INFO: renamed from: com.google.android.material.search.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f56459a;

        public a(boolean z10) {
            this.f56459a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = this.f56459a ? 1.0f : 0.0f;
            C17648e c17648e = C17648e.this;
            C17648e.m22464a(c17648e, f10);
            ClippableRoundedCornerLayout clippableRoundedCornerLayout = c17648e.f56446c;
            clippableRoundedCornerLayout.f56353a = null;
            clippableRoundedCornerLayout.f56354b = 0.0f;
            clippableRoundedCornerLayout.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            C17648e.m22464a(C17648e.this, this.f56459a ? 0.0f : 1.0f);
        }
    }

    public C17648e(SearchView searchView) {
        this.f56444a = searchView;
        this.f56445b = searchView.f56417a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f56419b;
        this.f56446c = clippableRoundedCornerLayout;
        this.f56447d = searchView.f56425e;
        this.f56448e = searchView.f56427f;
        this.f56449f = searchView.f56429g;
        this.f56450g = searchView.f56431h;
        this.f56451h = searchView.f56433j;
        this.f56452i = searchView.f56434k;
        this.f56453j = searchView.f56435l;
        this.f56454k = searchView.f56436x;
        this.f56455l = searchView.f56437y;
        this.f56456m = new C23335h(clippableRoundedCornerLayout);
    }

    /* JADX INFO: renamed from: a */
    public static void m22464a(C17648e c17648e, float f10) {
        ActionMenuView actionMenuViewM29320a;
        c17648e.f56453j.setAlpha(f10);
        c17648e.f56454k.setAlpha(f10);
        c17648e.f56455l.setAlpha(f10);
        if (!c17648e.f56444a.f56420b0 || (actionMenuViewM29320a = C22985y.m29320a(c17648e.f56449f)) == null) {
            return;
        }
        actionMenuViewM29320a.setAlpha(f10);
    }

    /* JADX INFO: renamed from: b */
    public final void m22465b(AnimatorSet animatorSet) {
        ImageButton imageButtonM29321b = C22985y.m29321b(this.f56449f);
        if (imageButtonM29321b == null) {
            return;
        }
        Drawable drawableM27804b = C21040a.m27804b(imageButtonM29321b.getDrawable());
        if (!this.f56444a.f56418a0) {
            if (drawableM27804b instanceof C20419b) {
                ((C20419b) drawableM27804b).setProgress(1.0f);
            }
            if (drawableM27804b instanceof C22965e) {
                ((C22965e) drawableM27804b).m29306a(1.0f);
                return;
            }
            return;
        }
        if (drawableM27804b instanceof C20419b) {
            final C20419b c20419b = (C20419b) drawableM27804b;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf.h
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c20419b.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableM27804b instanceof C22965e) {
            final C22965e c22965e = (C22965e) drawableM27804b;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf.i
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c22965e.m29306a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AnimatorSet m22466c(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f56449f;
        ImageButton imageButtonM29321b = C22985y.m29321b(materialToolbar);
        if (imageButtonM29321b != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m22469f(imageButtonM29321b), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new C22970j(new C2802w1(), imageButtonM29321b));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m22470g(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(C22970j.m29307a(imageButtonM29321b));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewM29320a = C22985y.m29320a(materialToolbar);
        if (actionMenuViewM29320a != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(m22468e(actionMenuViewM29320a), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new C22970j(new C2802w1(), actionMenuViewM29320a));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(m22470g(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(C22970j.m29307a(actionMenuViewM29320a));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(C22977q.m29310a(z10, C7829b.f26709b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: d */
    public final AnimatorSet m22467d(boolean z10) {
        float f10;
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f56457n == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            m22465b(animatorSet2);
            animatorSet2.setDuration(z10 ? 300L : 250L);
            animatorSet2.setInterpolator(C22977q.m29310a(z10, C7829b.f26709b));
            animatorSet.playTogether(animatorSet2, m22466c(z10));
        }
        Interpolator interpolator = z10 ? C7829b.f26708a : C7829b.f26709b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C22977q.m29310a(z10, interpolator));
        valueAnimatorOfFloat.addUpdateListener(new C22970j(new C1787a(11), this.f56445b));
        C23335h c23335h = this.f56456m;
        Rect rect = c23335h.f78015j;
        Rect rectM29275a = c23335h.f78016k;
        SearchView searchView = this.f56444a;
        if (rect != null) {
            f10 = 0.0f;
        } else {
            f10 = 0.0f;
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f56446c;
        if (rectM29275a == null) {
            rectM29275a = C22957A.m29275a(clippableRoundedCornerLayout, this.f56458o);
        }
        final Rect rect2 = new Rect(rectM29275a);
        final float cornerSize = this.f56458o.getCornerSize();
        final float fMax = Math.max(clippableRoundedCornerLayout.getCornerRadius(), c23335h.m29640b());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C22976p(rect2), rectM29275a, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C17648e c17648e = this.f89463a;
                c17648e.getClass();
                float fM10265a = C7829b.m10265a(cornerSize, fMax, valueAnimator.getAnimatedFraction());
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = c17648e.f56446c;
                clippableRoundedCornerLayout2.getClass();
                Rect rect3 = rect2;
                clippableRoundedCornerLayout2.m22444a(rect3.left, rect3.top, rect3.right, rect3.bottom, fM10265a);
            }
        });
        valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
        C21044b c21044b = C7829b.f26709b;
        valueAnimatorOfObject.setInterpolator(C22977q.m29310a(z10, c21044b));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z10 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z10 ? 250L : 0L);
        LinearInterpolator linearInterpolator = C7829b.f26708a;
        valueAnimatorOfFloat2.setInterpolator(C22977q.m29310a(z10, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new C22970j(new C1787a(11), this.f56453j));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z10 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z10 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(C22977q.m29310a(z10, linearInterpolator));
        View view = this.f56454k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.f56455l;
        valueAnimatorOfFloat3.addUpdateListener(new C22970j(new C1787a(11), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, f10);
        valueAnimatorOfFloat4.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(C22977q.m29310a(z10, c21044b));
        valueAnimatorOfFloat4.addUpdateListener(C22970j.m29307a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(C22977q.m29310a(z10, c21044b));
        valueAnimatorOfFloat5.addUpdateListener(new C22970j(new C0496J(), touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        Animator animatorM22472i = m22472i(z10, false, this.f56447d);
        Toolbar toolbar = this.f56450g;
        Animator animatorM22472i2 = m22472i(z10, false, toolbar);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(C22977q.m29310a(z10, c21044b));
        if (searchView.f56420b0) {
            valueAnimatorOfFloat6.addUpdateListener(new C22966f(C22985y.m29320a(toolbar), C22985y.m29320a(this.f56449f)));
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animatorM22472i, animatorM22472i2, valueAnimatorOfFloat6, m22472i(z10, true, this.f56452i), m22472i(z10, true, this.f56451h));
        animatorSet.addListener(new a(z10));
        return animatorSet;
    }

    /* JADX INFO: renamed from: e */
    public final int m22468e(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        return C22957A.m29278d(this.f56458o) ? this.f56458o.getLeft() - marginEnd : (this.f56458o.getRight() - this.f56444a.getWidth()) + marginEnd;
    }

    /* JADX INFO: renamed from: f */
    public final int m22469f(View view) {
        int marginStart = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginStart();
        SearchBar searchBar = this.f56458o;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int paddingStart = searchBar.getPaddingStart();
        return C22957A.m29278d(this.f56458o) ? ((this.f56458o.getWidth() - this.f56458o.getRight()) + marginStart) - paddingStart : (this.f56458o.getLeft() - marginStart) + paddingStart;
    }

    /* JADX INFO: renamed from: g */
    public final int m22470g() {
        FrameLayout frameLayout = this.f56448e;
        return ((this.f56458o.getBottom() + this.f56458o.getTop()) / 2) - ((frameLayout.getBottom() + frameLayout.getTop()) / 2);
    }

    /* JADX INFO: renamed from: h */
    public final AnimatorSet m22471h(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f56446c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(C22970j.m29307a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        m22465b(animatorSet);
        animatorSet.setInterpolator(C22977q.m29310a(z10, C7829b.f26709b));
        animatorSet.setDuration(z10 ? 350L : 300L);
        return animatorSet;
    }

    /* JADX INFO: renamed from: i */
    public final AnimatorSet m22472i(boolean z10, boolean z11, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z11 ? m22469f(view) : m22468e(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new C22970j(new C2802w1(), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m22470g(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(C22970j.m29307a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(C22977q.m29310a(z10, C7829b.f26709b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: j */
    public final AnimatorSet m22473j() {
        SearchBar searchBar = this.f56458o;
        SearchView searchView = this.f56444a;
        if (searchBar != null) {
            if (searchView.m22455g()) {
                searchView.m22454f();
            }
            AnimatorSet animatorSetM22467d = m22467d(false);
            animatorSetM22467d.addListener(new C17645b(this));
            animatorSetM22467d.start();
            return animatorSetM22467d;
        }
        if (searchView.m22455g()) {
            searchView.m22454f();
        }
        AnimatorSet animatorSetM22471h = m22471h(false);
        animatorSetM22471h.addListener(new C17647d(this));
        animatorSetM22471h.start();
        return animatorSetM22471h;
    }
}
