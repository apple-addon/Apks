package Gf;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f5414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f5415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f5416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewOnClickListenerC1148a f5417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f5418k;
    public AnimatorSet l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f5419m;

    /* JADX WARN: Type inference failed for: r0v1, types: [Gf.b] */
    public g(com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f5417j = new ViewOnClickListenerC1148a(this, 0);
        this.f5418k = new View.OnFocusChangeListener() { // from class: Gf.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                g gVar = this.f5406a;
                gVar.t(gVar.u());
            }
        };
        this.f5412e = p404tf.k.c(aVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f5413f = p404tf.k.c(aVar.getContext(), R.attr.motionDurationShort3, BR.friendsSetting);
        this.f5414g = p404tf.k.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, Xe.b.f26355a);
        this.f5415h = p404tf.k.d(aVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, Xe.b.f26358d);
    }

    @Override // Gf.r
    public final void a() {
        if (this.f5446b.f55279M != null) {
            return;
        }
        t(u());
    }

    @Override // Gf.r
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // Gf.r
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // Gf.r
    public final View.OnFocusChangeListener e() {
        return this.f5418k;
    }

    @Override // Gf.r
    public final View.OnClickListener f() {
        return this.f5417j;
    }

    @Override // Gf.r
    public final View.OnFocusChangeListener g() {
        return this.f5418k;
    }

    @Override // Gf.r
    public final void m(EditText editText) {
        this.f5416i = editText;
        this.f5445a.setEndIconVisible(u());
    }

    @Override // Gf.r
    public final void p(boolean z10) {
        if (this.f5446b.f55279M == null) {
            return;
        }
        t(z10);
    }

    @Override // Gf.r
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f5415h);
        valueAnimatorOfFloat.setDuration(this.f5413f);
        valueAnimatorOfFloat.addUpdateListener(new d(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f5414g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f5412e;
        valueAnimatorOfFloat2.setDuration(i10);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g gVar = this.f5407a;
                gVar.getClass();
                gVar.f5448d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.l.addListener(new e(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i10);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g gVar = this.f5407a;
                gVar.getClass();
                gVar.f5448d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f5419m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new f(this));
    }

    @Override // Gf.r
    public final void s() {
        EditText editText = this.f5416i;
        if (editText != null) {
            editText.post(new Cf.h(this, 1));
        }
    }

    public final void t(boolean z10) {
        boolean z11 = this.f5446b.d() == z10;
        if (z10 && !this.l.isRunning()) {
            this.f5419m.cancel();
            this.l.start();
            if (z11) {
                this.l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.l.cancel();
        this.f5419m.start();
        if (z11) {
            this.f5419m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.f5416i;
        if (editText != null) {
            return (editText.hasFocus() || this.f5448d.hasFocus()) && this.f5416i.getText().length() > 0;
        }
        return false;
    }
}
