package com.google.android.material.search;

import C3.J;
import H.C1151a;
import J4.C1480w1;
import Xe.b;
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
import com.google.android.material.search.e;
import java.util.WeakHashMap;
import p365rf.A;
import p365rf.f;
import p365rf.j;
import p365rf.p;
import p365rf.q;
import p365rf.y;
import p404tf.h;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchView f54981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f54982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClippableRoundedCornerLayout f54983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f54984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f54985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MaterialToolbar f54986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Toolbar f54987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f54988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EditText f54989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageButton f54990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f54991k;
    public final TouchObserverFrameLayout l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f54992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AnimatorSet f54993n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SearchBar f54994o;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f54995a;

        public a(boolean z10) {
            this.f54995a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = this.f54995a ? 1.0f : 0.0f;
            e eVar = e.this;
            e.a(eVar, f10);
            ClippableRoundedCornerLayout clippableRoundedCornerLayout = eVar.f54983c;
            clippableRoundedCornerLayout.f54892a = null;
            clippableRoundedCornerLayout.f54893b = 0.0f;
            clippableRoundedCornerLayout.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            e.a(e.this, this.f54995a ? 0.0f : 1.0f);
        }
    }

    public e(SearchView searchView) {
        this.f54981a = searchView;
        this.f54982b = searchView.f54955a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f54957b;
        this.f54983c = clippableRoundedCornerLayout;
        this.f54984d = searchView.f54963e;
        this.f54985e = searchView.f54965f;
        this.f54986f = searchView.f54967g;
        this.f54987g = searchView.f54969h;
        this.f54988h = searchView.f54971j;
        this.f54989i = searchView.f54972k;
        this.f54990j = searchView.l;
        this.f54991k = searchView.f54973x;
        this.l = searchView.f54974y;
        this.f54992m = new h(clippableRoundedCornerLayout);
    }

    public static void a(e eVar, float f10) {
        ActionMenuView actionMenuViewA;
        eVar.f54990j.setAlpha(f10);
        eVar.f54991k.setAlpha(f10);
        eVar.l.setAlpha(f10);
        if (!eVar.f54981a.f54958b0 || (actionMenuViewA = y.a(eVar.f54986f)) == null) {
            return;
        }
        actionMenuViewA.setAlpha(f10);
    }

    public final void b(AnimatorSet animatorSet) {
        ImageButton imageButtonB = y.b(this.f54986f);
        if (imageButtonB == null) {
            return;
        }
        Drawable drawableB = p292o2.a.b(imageButtonB.getDrawable());
        if (!this.f54981a.f54956a0) {
            if (drawableB instanceof p250m.b) {
                ((p250m.b) drawableB).setProgress(1.0f);
            }
            if (drawableB instanceof p365rf.e) {
                ((p365rf.e) drawableB).a(1.0f);
                return;
            }
            return;
        }
        if (drawableB instanceof p250m.b) {
            final p250m.b bVar = (p250m.b) drawableB;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf.h
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    bVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableB instanceof p365rf.e) {
            final p365rf.e eVar = (p365rf.e) drawableB;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf.i
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    eVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
    }

    public final AnimatorSet c(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f54986f;
        ImageButton imageButtonB = y.b(materialToolbar);
        if (imageButtonB != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f(imageButtonB), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new j(new C1480w1(), imageButtonB));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(g(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(j.a(imageButtonB));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewA = y.a(materialToolbar);
        if (actionMenuViewA != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(e(actionMenuViewA), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new j(new C1480w1(), actionMenuViewA));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(g(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(j.a(actionMenuViewA));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(q.a(z10, Xe.b.f26356b));
        return animatorSet;
    }

    public final AnimatorSet d(boolean z10) {
        float f10;
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f54993n == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            animatorSet2.setDuration(z10 ? 300L : 250L);
            animatorSet2.setInterpolator(q.a(z10, Xe.b.f26356b));
            animatorSet.playTogether(animatorSet2, c(z10));
        }
        Interpolator interpolator = z10 ? Xe.b.f26355a : Xe.b.f26356b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(q.a(z10, interpolator));
        valueAnimatorOfFloat.addUpdateListener(new j(new C1151a(11), this.f54982b));
        h hVar = this.f54992m;
        Rect rect = hVar.f76270j;
        Rect rectA = hVar.f76271k;
        SearchView searchView = this.f54981a;
        if (rect != null) {
            f10 = 0.0f;
        } else {
            f10 = 0.0f;
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f54983c;
        if (rectA == null) {
            rectA = A.a(clippableRoundedCornerLayout, this.f54994o);
        }
        final Rect rect2 = new Rect(rectA);
        final float cornerSize = this.f54994o.getCornerSize();
        final float fMax = Math.max(clippableRoundedCornerLayout.getCornerRadius(), hVar.b());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new p(rect2), rectA, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e eVar = this.f87512a;
                eVar.getClass();
                float fA = b.a(cornerSize, fMax, valueAnimator.getAnimatedFraction());
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = eVar.f54983c;
                clippableRoundedCornerLayout2.getClass();
                Rect rect3 = rect2;
                clippableRoundedCornerLayout2.a(rect3.left, rect3.top, rect3.right, rect3.bottom, fA);
            }
        });
        valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
        p293o3.b bVar = Xe.b.f26356b;
        valueAnimatorOfObject.setInterpolator(q.a(z10, bVar));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z10 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z10 ? 250L : 0L);
        LinearInterpolator linearInterpolator = Xe.b.f26355a;
        valueAnimatorOfFloat2.setInterpolator(q.a(z10, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new j(new C1151a(11), this.f54990j));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z10 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z10 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(q.a(z10, linearInterpolator));
        View view = this.f54991k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.l;
        valueAnimatorOfFloat3.addUpdateListener(new j(new C1151a(11), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, f10);
        valueAnimatorOfFloat4.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(q.a(z10, bVar));
        valueAnimatorOfFloat4.addUpdateListener(j.a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(q.a(z10, bVar));
        valueAnimatorOfFloat5.addUpdateListener(new j(new J(), touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        Animator animatorI = i(z10, false, this.f54984d);
        Toolbar toolbar = this.f54987g;
        Animator animatorI2 = i(z10, false, toolbar);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(q.a(z10, bVar));
        if (searchView.f54958b0) {
            valueAnimatorOfFloat6.addUpdateListener(new f(y.a(toolbar), y.a(this.f54986f)));
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animatorI, animatorI2, valueAnimatorOfFloat6, i(z10, true, this.f54989i), i(z10, true, this.f54988h));
        animatorSet.addListener(new a(z10));
        return animatorSet;
    }

    public final int e(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        return A.d(this.f54994o) ? this.f54994o.getLeft() - marginEnd : (this.f54994o.getRight() - this.f54981a.getWidth()) + marginEnd;
    }

    public final int f(View view) {
        int marginStart = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginStart();
        SearchBar searchBar = this.f54994o;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int paddingStart = searchBar.getPaddingStart();
        return A.d(this.f54994o) ? ((this.f54994o.getWidth() - this.f54994o.getRight()) + marginStart) - paddingStart : (this.f54994o.getLeft() - marginStart) + paddingStart;
    }

    public final int g() {
        FrameLayout frameLayout = this.f54985e;
        return ((this.f54994o.getBottom() + this.f54994o.getTop()) / 2) - ((frameLayout.getBottom() + frameLayout.getTop()) / 2);
    }

    public final AnimatorSet h(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f54983c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(j.a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        b(animatorSet);
        animatorSet.setInterpolator(q.a(z10, Xe.b.f26356b));
        animatorSet.setDuration(z10 ? 350L : 300L);
        return animatorSet;
    }

    public final AnimatorSet i(boolean z10, boolean z11, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z11 ? f(view) : e(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new j(new C1480w1(), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(g(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(j.a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(q.a(z10, Xe.b.f26356b));
        return animatorSet;
    }

    public final AnimatorSet j() {
        SearchBar searchBar = this.f54994o;
        SearchView searchView = this.f54981a;
        if (searchBar != null) {
            if (searchView.g()) {
                searchView.f();
            }
            AnimatorSet animatorSetD = d(false);
            animatorSetD.addListener(new b(this));
            animatorSetD.start();
            return animatorSetD;
        }
        if (searchView.g()) {
            searchView.f();
        }
        AnimatorSet animatorSetH = h(false);
        animatorSetH.addListener(new d(this));
        animatorSetH.start();
        return animatorSetH;
    }
}
