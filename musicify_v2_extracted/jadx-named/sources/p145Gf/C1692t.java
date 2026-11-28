package p145Gf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p279N5.C3874b0;
import p491Xe.C7829b;
import p821q.C21673A;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import tf.C23338k;

/* JADX INFO: renamed from: Gf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1692t {

    /* JADX INFO: renamed from: A */
    public ColorStateList f5492A;

    /* JADX INFO: renamed from: B */
    public Typeface f5493B;

    /* JADX INFO: renamed from: a */
    public final int f5494a;

    /* JADX INFO: renamed from: b */
    public final int f5495b;

    /* JADX INFO: renamed from: c */
    public final int f5496c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f5497d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f5498e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f5499f;

    /* JADX INFO: renamed from: g */
    public final Context f5500g;

    /* JADX INFO: renamed from: h */
    public final TextInputLayout f5501h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f5502i;

    /* JADX INFO: renamed from: j */
    public int f5503j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f5504k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f5505l;

    /* JADX INFO: renamed from: m */
    public final float f5506m;

    /* JADX INFO: renamed from: n */
    public int f5507n;

    /* JADX INFO: renamed from: o */
    public int f5508o;

    /* JADX INFO: renamed from: p */
    public CharSequence f5509p;

    /* JADX INFO: renamed from: q */
    public boolean f5510q;

    /* JADX INFO: renamed from: r */
    public C21673A f5511r;

    /* JADX INFO: renamed from: s */
    public CharSequence f5512s;

    /* JADX INFO: renamed from: t */
    public int f5513t;

    /* JADX INFO: renamed from: u */
    public int f5514u;

    /* JADX INFO: renamed from: v */
    public ColorStateList f5515v;

    /* JADX INFO: renamed from: w */
    public CharSequence f5516w;

    /* JADX INFO: renamed from: x */
    public boolean f5517x;

    /* JADX INFO: renamed from: y */
    public C21673A f5518y;

    /* JADX INFO: renamed from: z */
    public int f5519z;

    /* JADX INFO: renamed from: Gf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f5520a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextView f5521b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f5522c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ TextView f5523d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f5520a = i10;
            this.f5521b = textView;
            this.f5522c = i11;
            this.f5523d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C21673A c21673a;
            int i10 = this.f5520a;
            C1692t c1692t = C1692t.this;
            c1692t.f5507n = i10;
            c1692t.f5505l = null;
            TextView textView = this.f5521b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f5522c == 1 && (c21673a = c1692t.f5511r) != null) {
                    c21673a.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f5523d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.f5523d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
            }
        }
    }

    public C1692t(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f5500g = context;
        this.f5501h = textInputLayout;
        this.f5506m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f5494a = C23338k.m29646c(context, R.attr.motionDurationShort4, C13449BR.isDividerVisible);
        this.f5495b = C23338k.m29646c(context, R.attr.motionDurationMedium4, C13449BR.hiddenOnSocialProfile);
        this.f5496c = C23338k.m29646c(context, R.attr.motionDurationShort4, C13449BR.hiddenOnSocialProfile);
        this.f5497d = C23338k.m29647d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, C7829b.f26711d);
        LinearInterpolator linearInterpolator = C7829b.f26708a;
        this.f5498e = C23338k.m29647d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f5499f = C23338k.m29647d(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    /* JADX INFO: renamed from: a */
    public final void m2828a(C21673A c21673a, int i10) {
        if (this.f5502i == null && this.f5504k == null) {
            Context context = this.f5500g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f5502i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f5502i;
            TextInputLayout textInputLayout = this.f5501h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f5504k = new FrameLayout(context);
            this.f5502i.addView(this.f5504k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                m2829b();
            }
        }
        if (i10 == 0 || i10 == 1) {
            this.f5504k.setVisibility(0);
            this.f5504k.addView(c21673a);
        } else {
            this.f5502i.addView(c21673a, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f5502i.setVisibility(0);
        this.f5503j++;
    }

    /* JADX INFO: renamed from: b */
    public final void m2829b() {
        if (this.f5502i != null) {
            TextInputLayout textInputLayout = this.f5501h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f5500g;
                boolean zM31236e = C25116c.m31236e(context);
                LinearLayout linearLayout = this.f5502i;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                int paddingStart = editText.getPaddingStart();
                if (zM31236e) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zM31236e) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zM31236e) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2830c() {
        AnimatorSet animatorSet = this.f5505l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2831d(ArrayList arrayList, boolean z10, C21673A c21673a, int i10, int i11, int i12) {
        if (c21673a == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            boolean z11 = i12 == i10;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c21673a, (Property<C21673A, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
            int i13 = this.f5496c;
            objectAnimatorOfFloat.setDuration(z11 ? this.f5495b : i13);
            objectAnimatorOfFloat.setInterpolator(z11 ? this.f5498e : this.f5499f);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorOfFloat.setStartDelay(i13);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c21673a, (Property<C21673A, Float>) View.TRANSLATION_Y, -this.f5506m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f5494a);
            objectAnimatorOfFloat2.setInterpolator(this.f5497d);
            objectAnimatorOfFloat2.setStartDelay(i13);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final TextView m2832e(int i10) {
        if (i10 == 1) {
            return this.f5511r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f5518y;
    }

    /* JADX INFO: renamed from: f */
    public final void m2833f() {
        this.f5509p = null;
        m2830c();
        if (this.f5507n == 1) {
            if (!this.f5517x || TextUtils.isEmpty(this.f5516w)) {
                this.f5508o = 0;
            } else {
                this.f5508o = 2;
            }
        }
        m2836i(this.f5507n, this.f5508o, m2835h(this.f5511r, ""));
    }

    /* JADX INFO: renamed from: g */
    public final void m2834g(C21673A c21673a, int i10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f5502i;
        if (linearLayout == null) {
            return;
        }
        if ((i10 == 0 || i10 == 1) && (frameLayout = this.f5504k) != null) {
            frameLayout.removeView(c21673a);
        } else {
            linearLayout.removeView(c21673a);
        }
        int i11 = this.f5503j - 1;
        this.f5503j = i11;
        LinearLayout linearLayout2 = this.f5502i;
        if (i11 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2835h(C21673A c21673a, CharSequence charSequence) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        TextInputLayout textInputLayout = this.f5501h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f5508o == this.f5507n && c21673a != null && TextUtils.equals(c21673a.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m2836i(int i10, int i11, boolean z10) {
        TextView textViewM2832e;
        TextView textViewM2832e2;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f5505l = animatorSet;
            ArrayList arrayList = new ArrayList();
            m2831d(arrayList, this.f5517x, this.f5518y, 2, i10, i11);
            m2831d(arrayList, this.f5510q, this.f5511r, 1, i10, i11);
            C3874b0.m5964i(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, m2832e(i10), i10, m2832e(i11)));
            animatorSet.start();
        } else if (i10 != i11) {
            if (i11 != 0 && (textViewM2832e2 = m2832e(i11)) != null) {
                textViewM2832e2.setVisibility(0);
                textViewM2832e2.setAlpha(1.0f);
            }
            if (i10 != 0 && (textViewM2832e = m2832e(i10)) != null) {
                textViewM2832e.setVisibility(4);
                if (i10 == 1) {
                    textViewM2832e.setText((CharSequence) null);
                }
            }
            this.f5507n = i11;
        }
        TextInputLayout textInputLayout = this.f5501h;
        textInputLayout.m22554r();
        textInputLayout.m22557u(z10, false);
        textInputLayout.m22560x();
    }
}
