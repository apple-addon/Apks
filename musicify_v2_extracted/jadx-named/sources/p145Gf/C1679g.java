package p145Gf;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.textfield.C17690a;
import p059Cf.RunnableC0636h;
import p491Xe.C7829b;
import tf.C23338k;

/* JADX INFO: renamed from: Gf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1679g extends AbstractC1690r {

    /* JADX INFO: renamed from: e */
    public final int f5453e;

    /* JADX INFO: renamed from: f */
    public final int f5454f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f5455g;

    /* JADX INFO: renamed from: h */
    public final TimeInterpolator f5456h;

    /* JADX INFO: renamed from: i */
    public EditText f5457i;

    /* JADX INFO: renamed from: j */
    public final ViewOnClickListenerC1673a f5458j;

    /* JADX INFO: renamed from: k */
    public final ViewOnFocusChangeListenerC1674b f5459k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f5460l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f5461m;

    /* JADX WARN: Type inference failed for: r0v1, types: [Gf.b] */
    public C1679g(C17690a c17690a) {
        super(c17690a);
        this.f5458j = new ViewOnClickListenerC1673a(this, 0);
        this.f5459k = new View.OnFocusChangeListener() { // from class: Gf.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C1679g c1679g = this.f5447a;
                c1679g.m2810t(c1679g.m2811u());
            }
        };
        this.f5453e = C23338k.m29646c(c17690a.getContext(), R.attr.motionDurationShort3, 100);
        this.f5454f = C23338k.m29646c(c17690a.getContext(), R.attr.motionDurationShort3, C13449BR.friendsSetting);
        this.f5455g = C23338k.m29647d(c17690a.getContext(), R.attr.motionEasingLinearInterpolator, C7829b.f26708a);
        this.f5456h = C23338k.m29647d(c17690a.getContext(), R.attr.motionEasingEmphasizedInterpolator, C7829b.f26711d);
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: a */
    public final void mo2800a() {
        if (this.f5489b.f56750M != null) {
            return;
        }
        m2810t(m2811u());
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: c */
    public final int mo2801c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: d */
    public final int mo2802d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: e */
    public final View.OnFocusChangeListener mo2803e() {
        return this.f5459k;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo2804f() {
        return this.f5458j;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: g */
    public final View.OnFocusChangeListener mo2805g() {
        return this.f5459k;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: m */
    public final void mo2806m(EditText editText) {
        this.f5457i = editText;
        this.f5488a.setEndIconVisible(m2811u());
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: p */
    public final void mo2807p(boolean z10) {
        if (this.f5489b.f56750M == null) {
            return;
        }
        m2810t(z10);
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: r */
    public final void mo2808r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f5456h);
        valueAnimatorOfFloat.setDuration(this.f5454f);
        valueAnimatorOfFloat.addUpdateListener(new C1676d(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f5455g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f5453e;
        valueAnimatorOfFloat2.setDuration(i10);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1679g c1679g = this.f5448a;
                c1679g.getClass();
                c1679g.f5491d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f5460l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f5460l.addListener(new C1677e(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i10);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1679g c1679g = this.f5448a;
                c1679g.getClass();
                c1679g.f5491d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f5461m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new C1678f(this));
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: s */
    public final void mo2809s() {
        EditText editText = this.f5457i;
        if (editText != null) {
            editText.post(new RunnableC0636h(this, 1));
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2810t(boolean z10) {
        boolean z11 = this.f5489b.m22566d() == z10;
        if (z10 && !this.f5460l.isRunning()) {
            this.f5461m.cancel();
            this.f5460l.start();
            if (z11) {
                this.f5460l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f5460l.cancel();
        this.f5461m.start();
        if (z11) {
            this.f5461m.end();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m2811u() {
        EditText editText = this.f5457i;
        if (editText != null) {
            return (editText.hasFocus() || this.f5491d.hasFocus()) && this.f5457i.getText().length() > 0;
        }
        return false;
    }
}
