package p910v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.apple.android.music.R;

/* JADX INFO: renamed from: v5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23649f extends AbstractC23643B {

    /* JADX INFO: renamed from: v5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AnimatorListenerAdapter implements AbstractC23659p.d {

        /* JADX INFO: renamed from: a */
        public final View f79061a;

        /* JADX INFO: renamed from: b */
        public boolean f79062b = false;

        public a(View view) {
            this.f79061a = view;
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
            float transitionAlpha;
            View view = this.f79061a;
            if (view.getVisibility() == 0) {
                C23667x.a aVar = C23667x.f79149a;
                transitionAlpha = view.getTransitionAlpha();
            } else {
                transitionAlpha = 0.0f;
            }
            view.setTag(R.id.transition_pause_alpha, Float.valueOf(transitionAlpha));
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
            this.f79061a.setTag(R.id.transition_pause_alpha, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            C23667x.a aVar = C23667x.f79149a;
            this.f79061a.setTransitionAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            View view = this.f79061a;
            if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.f79062b = true;
                view.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            boolean z11 = this.f79062b;
            View view = this.f79061a;
            if (z11) {
                view.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            C23667x.a aVar = C23667x.f79149a;
            view.setTransitionAlpha(1.0f);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: b */
        public final void mo30001b(AbstractC23659p abstractC23659p) {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: c */
        public final void mo17451c(AbstractC23659p abstractC23659p) {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: f */
        public final void mo17324f(AbstractC23659p abstractC23659p) {
        }
    }

    public C23649f(int i10) {
        this.f78991e0 = i10;
    }

    /* JADX INFO: renamed from: O */
    public static float m29999O(C23665v c23665v, float f10) {
        Float f11;
        return (c23665v == null || (f11 = (Float) c23665v.f79142a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    /* JADX INFO: renamed from: N */
    public final ObjectAnimator m30000N(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        C23667x.a aVar = C23667x.f79149a;
        view.setTransitionAlpha(f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C23667x.f79149a, f11);
        a aVar2 = new a(view);
        objectAnimatorOfFloat.addListener(aVar2);
        m30027p().m30017a(aVar2);
        return objectAnimatorOfFloat;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        AbstractC23643B.m29988K(c23665v);
        View view = c23665v.f79143b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            if (view.getVisibility() == 0) {
                C23667x.a aVar = C23667x.f79149a;
                fValueOf = Float.valueOf(view.getTransitionAlpha());
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
        }
        c23665v.f79142a.put("android:fade:transitionAlpha", fValueOf);
    }
}
