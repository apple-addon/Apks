package Gf;

import N5.b0;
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
import com.apple.android.music.playback.BR;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f5449A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f5450B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f5454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f5455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f5456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f5457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f5458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f5459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f5461k;
    public AnimatorSet l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f5462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5463n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5464o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f5465p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5466q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p330q.A f5467r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f5468s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5469t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5470u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f5471v;
    public CharSequence w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5472x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p330q.A f5473y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5474z;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f5475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f5476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f5478d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f5475a = i10;
            this.f5476b = textView;
            this.f5477c = i11;
            this.f5478d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            p330q.A a10;
            int i10 = this.f5475a;
            t tVar = t.this;
            tVar.f5463n = i10;
            tVar.l = null;
            TextView textView = this.f5476b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f5477c == 1 && (a10 = tVar.f5467r) != null) {
                    a10.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f5478d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.f5478d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
            }
        }
    }

    public t(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f5457g = context;
        this.f5458h = textInputLayout;
        this.f5462m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f5451a = p404tf.k.c(context, R.attr.motionDurationShort4, BR.isDividerVisible);
        this.f5452b = p404tf.k.c(context, R.attr.motionDurationMedium4, BR.hiddenOnSocialProfile);
        this.f5453c = p404tf.k.c(context, R.attr.motionDurationShort4, BR.hiddenOnSocialProfile);
        this.f5454d = p404tf.k.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, Xe.b.f26358d);
        LinearInterpolator linearInterpolator = Xe.b.f26355a;
        this.f5455e = p404tf.k.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f5456f = p404tf.k.d(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(p330q.A a10, int i10) {
        if (this.f5459i == null && this.f5461k == null) {
            Context context = this.f5457g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f5459i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f5459i;
            TextInputLayout textInputLayout = this.f5458h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f5461k = new FrameLayout(context);
            this.f5459i.addView(this.f5461k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i10 == 0 || i10 == 1) {
            this.f5461k.setVisibility(0);
            this.f5461k.addView(a10);
        } else {
            this.f5459i.addView(a10, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f5459i.setVisibility(0);
        this.f5460j++;
    }

    public final void b() {
        if (this.f5459i != null) {
            TextInputLayout textInputLayout = this.f5458h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f5457g;
                boolean zE = p480xf.c.e(context);
                LinearLayout linearLayout = this.f5459i;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                int paddingStart = editText.getPaddingStart();
                if (zE) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zE) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zE) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z10, p330q.A a10, int i10, int i11, int i12) {
        if (a10 == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            boolean z11 = i12 == i10;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(a10, (Property<p330q.A, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
            int i13 = this.f5453c;
            objectAnimatorOfFloat.setDuration(z11 ? this.f5452b : i13);
            objectAnimatorOfFloat.setInterpolator(z11 ? this.f5455e : this.f5456f);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorOfFloat.setStartDelay(i13);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(a10, (Property<p330q.A, Float>) View.TRANSLATION_Y, -this.f5462m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f5451a);
            objectAnimatorOfFloat2.setInterpolator(this.f5454d);
            objectAnimatorOfFloat2.setStartDelay(i13);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i10) {
        if (i10 == 1) {
            return this.f5467r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f5473y;
    }

    public final void f() {
        this.f5465p = null;
        c();
        if (this.f5463n == 1) {
            if (!this.f5472x || TextUtils.isEmpty(this.w)) {
                this.f5464o = 0;
            } else {
                this.f5464o = 2;
            }
        }
        i(this.f5463n, this.f5464o, h(this.f5467r, ""));
    }

    public final void g(p330q.A a10, int i10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f5459i;
        if (linearLayout == null) {
            return;
        }
        if ((i10 == 0 || i10 == 1) && (frameLayout = this.f5461k) != null) {
            frameLayout.removeView(a10);
        } else {
            linearLayout.removeView(a10);
        }
        int i11 = this.f5460j - 1;
        this.f5460j = i11;
        LinearLayout linearLayout2 = this.f5459i;
        if (i11 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(p330q.A a10, CharSequence charSequence) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        TextInputLayout textInputLayout = this.f5458h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f5464o == this.f5463n && a10 != null && TextUtils.equals(a10.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i10, int i11, boolean z10) {
        TextView textViewE;
        TextView textViewE2;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f5472x, this.f5473y, 2, i10, i11);
            d(arrayList, this.f5466q, this.f5467r, 1, i10, i11);
            b0.i(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, e(i10), i10, e(i11)));
            animatorSet.start();
        } else if (i10 != i11) {
            if (i11 != 0 && (textViewE2 = e(i11)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i10 != 0 && (textViewE = e(i10)) != null) {
                textViewE.setVisibility(4);
                if (i10 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f5463n = i11;
        }
        TextInputLayout textInputLayout = this.f5458h;
        textInputLayout.r();
        textInputLayout.u(z10, false);
        textInputLayout.x();
    }
}
