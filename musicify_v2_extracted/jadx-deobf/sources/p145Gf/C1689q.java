package p145Gf;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12960X0;
import com.google.android.material.textfield.C17690a;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p046C2.C0475a;
import p491Xe.C7829b;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;
import p965y2.InterfaceC25275d;
import tf.C23338k;

/* JADX INFO: renamed from: Gf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1689q extends AbstractC1690r {

    /* JADX INFO: renamed from: e */
    public final int f5474e;

    /* JADX INFO: renamed from: f */
    public final int f5475f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f5476g;

    /* JADX INFO: renamed from: h */
    public AutoCompleteTextView f5477h;

    /* JADX INFO: renamed from: i */
    public final ViewOnClickListenerC1685m f5478i;

    /* JADX INFO: renamed from: j */
    public final ViewOnFocusChangeListenerC1686n f5479j;

    /* JADX INFO: renamed from: k */
    public final C0475a f5480k;

    /* JADX INFO: renamed from: l */
    public boolean f5481l;

    /* JADX INFO: renamed from: m */
    public boolean f5482m;

    /* JADX INFO: renamed from: n */
    public boolean f5483n;

    /* JADX INFO: renamed from: o */
    public long f5484o;

    /* JADX INFO: renamed from: p */
    public AccessibilityManager f5485p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f5486q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f5487r;

    /* JADX WARN: Type inference failed for: r0v1, types: [Gf.n] */
    public C1689q(C17690a c17690a) {
        super(c17690a);
        this.f5478i = new ViewOnClickListenerC1685m(this, 0);
        this.f5479j = new View.OnFocusChangeListener() { // from class: Gf.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C1689q c1689q = this.f5470a;
                c1689q.f5481l = z10;
                c1689q.m2823q();
                if (z10) {
                    return;
                }
                c1689q.m2819t(false);
                c1689q.f5482m = false;
            }
        };
        this.f5480k = new C0475a(this, 2);
        this.f5484o = Long.MAX_VALUE;
        this.f5475f = C23338k.m29646c(c17690a.getContext(), R.attr.motionDurationShort3, 67);
        this.f5474e = C23338k.m29646c(c17690a.getContext(), R.attr.motionDurationShort3, 50);
        this.f5476g = C23338k.m29647d(c17690a.getContext(), R.attr.motionEasingLinearInterpolator, C7829b.f26708a);
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: a */
    public final void mo2800a() {
        if (this.f5485p.isTouchExplorationEnabled() && C12960X0.m16705f(this.f5477h) && !this.f5491d.hasFocus()) {
            this.f5477h.dismissDropDown();
        }
        this.f5477h.post(new RunnableC1687o(this, 0));
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: c */
    public final int mo2801c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: d */
    public final int mo2802d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: e */
    public final View.OnFocusChangeListener mo2803e() {
        return this.f5479j;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo2804f() {
        return this.f5478i;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: h */
    public final InterfaceC25275d mo2813h() {
        return this.f5480k;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: i */
    public final boolean mo2814i(int i10) {
        return i10 != 0;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: j */
    public final boolean mo2815j() {
        return this.f5481l;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: l */
    public final boolean mo2816l() {
        return this.f5483n;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: m */
    public final void mo2806m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f5477h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: Gf.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C1689q c1689q = this.f5466a;
                c1689q.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - c1689q.f5484o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        c1689q.f5482m = false;
                    }
                    c1689q.m2820u();
                    c1689q.f5482m = true;
                    c1689q.f5484o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.f5477h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: Gf.l
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C1689q c1689q = this.f5467a;
                c1689q.f5482m = true;
                c1689q.f5484o = System.currentTimeMillis();
                c1689q.m2819t(false);
            }
        });
        this.f5477h.setThreshold(0);
        TextInputLayout textInputLayout = this.f5488a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!C12960X0.m16705f(editText) && this.f5485p.isTouchExplorationEnabled()) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            this.f5491d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: n */
    public final void mo2817n(C25281j c25281j) {
        if (!C12960X0.m16705f(this.f5477h)) {
            c25281j.m31342h(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // p145Gf.AbstractC1690r
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: o */
    public final void mo2818o(AccessibilityEvent accessibilityEvent) {
        if (!this.f5485p.isEnabled() || C12960X0.m16705f(this.f5477h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f5483n && !this.f5477h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            m2820u();
            this.f5482m = true;
            this.f5484o = System.currentTimeMillis();
        }
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: r */
    public final void mo2808r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f5476g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f5475f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1689q c1689q = this.f5465a;
                c1689q.getClass();
                c1689q.f5491d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f5487r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f5474e);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1689q c1689q = this.f5465a;
                c1689q.getClass();
                c1689q.f5491d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f5486q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new C1688p(this));
        this.f5485p = (AccessibilityManager) this.f5490c.getSystemService("accessibility");
    }

    @Override // p145Gf.AbstractC1690r
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: s */
    public final void mo2809s() {
        AutoCompleteTextView autoCompleteTextView = this.f5477h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f5477h.setOnDismissListener(null);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2819t(boolean z10) {
        if (this.f5483n != z10) {
            this.f5483n = z10;
            this.f5487r.cancel();
            this.f5486q.start();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m2820u() {
        if (this.f5477h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f5484o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f5482m = false;
        }
        if (this.f5482m) {
            this.f5482m = false;
            return;
        }
        m2819t(!this.f5483n);
        if (!this.f5483n) {
            this.f5477h.dismissDropDown();
        } else {
            this.f5477h.requestFocus();
            this.f5477h.showDropDown();
        }
    }
}
