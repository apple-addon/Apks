package p433v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends B {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AnimatorListenerAdapter implements p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f77305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f77306b = false;

        public a(View view) {
            this.f77305a = view;
        }

        @Override // v5.p.d
        public final void a() {
            float transitionAlpha;
            View view = this.f77305a;
            if (view.getVisibility() == 0) {
                x.a aVar = x.f77392a;
                transitionAlpha = view.getTransitionAlpha();
            } else {
                transitionAlpha = 0.0f;
            }
            view.setTag(R.id.transition_pause_alpha, Float.valueOf(transitionAlpha));
        }

        @Override // v5.p.d
        public final void d() {
            this.f77305a.setTag(R.id.transition_pause_alpha, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            x.a aVar = x.f77392a;
            this.f77305a.setTransitionAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            View view = this.f77305a;
            if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.f77306b = true;
                view.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            boolean z11 = this.f77306b;
            View view = this.f77305a;
            if (z11) {
                view.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            x.a aVar = x.f77392a;
            view.setTransitionAlpha(1.0f);
        }

        @Override // v5.p.d
        public final void b(p pVar) {
        }

        @Override // v5.p.d
        public final void c(p pVar) {
        }

        @Override // v5.p.d
        public final void e(p pVar) {
        }

        @Override // v5.p.d
        public final void f(p pVar) {
        }
    }

    public f(int i10) {
        this.f77235e0 = i10;
    }

    public static float O(v vVar, float f10) {
        Float f11;
        return (vVar == null || (f11 = (Float) vVar.f77385a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    public final ObjectAnimator N(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        x.a aVar = x.f77392a;
        view.setTransitionAlpha(f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, x.f77392a, f11);
        a aVar2 = new a(view);
        objectAnimatorOfFloat.addListener(aVar2);
        p().a(aVar2);
        return objectAnimatorOfFloat;
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        B.K(vVar);
        View view = vVar.f77386b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            if (view.getVisibility() == 0) {
                x.a aVar = x.f77392a;
                fValueOf = Float.valueOf(view.getTransitionAlpha());
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
        }
        vVar.f77385a.put("android:fade:transitionAlpha", fValueOf);
    }
}
