package Gf;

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
import com.apple.android.music.library3.X0;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f5434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f5435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f5436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f5437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2.a f5438k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5440n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5441o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f5442p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f5443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f5444r;

    /* JADX WARN: Type inference failed for: r0v1, types: [Gf.n] */
    public q(com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f5436i = new m(this, 0);
        this.f5437j = new View.OnFocusChangeListener() { // from class: Gf.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                q qVar = this.f5428a;
                qVar.l = z10;
                qVar.q();
                if (z10) {
                    return;
                }
                qVar.t(false);
                qVar.f5439m = false;
            }
        };
        this.f5438k = new C2.a(this, 2);
        this.f5441o = Long.MAX_VALUE;
        this.f5433f = p404tf.k.c(aVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f5432e = p404tf.k.c(aVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f5434g = p404tf.k.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, Xe.b.f26355a);
    }

    @Override // Gf.r
    public final void a() {
        if (this.f5442p.isTouchExplorationEnabled() && X0.f(this.f5435h) && !this.f5448d.hasFocus()) {
            this.f5435h.dismissDropDown();
        }
        this.f5435h.post(new o(this, 0));
    }

    @Override // Gf.r
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // Gf.r
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // Gf.r
    public final View.OnFocusChangeListener e() {
        return this.f5437j;
    }

    @Override // Gf.r
    public final View.OnClickListener f() {
        return this.f5436i;
    }

    @Override // Gf.r
    public final p488y2.d h() {
        return this.f5438k;
    }

    @Override // Gf.r
    public final boolean i(int i10) {
        return i10 != 0;
    }

    @Override // Gf.r
    public final boolean j() {
        return this.l;
    }

    @Override // Gf.r
    public final boolean l() {
        return this.f5440n;
    }

    @Override // Gf.r
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f5435h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: Gf.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                q qVar = this.f5424a;
                qVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - qVar.f5441o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        qVar.f5439m = false;
                    }
                    qVar.u();
                    qVar.f5439m = true;
                    qVar.f5441o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.f5435h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: Gf.l
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                q qVar = this.f5425a;
                qVar.f5439m = true;
                qVar.f5441o = System.currentTimeMillis();
                qVar.t(false);
            }
        });
        this.f5435h.setThreshold(0);
        TextInputLayout textInputLayout = this.f5445a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!X0.f(editText) && this.f5442p.isTouchExplorationEnabled()) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            this.f5448d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // Gf.r
    public final void n(p488y2.j jVar) {
        if (!X0.f(this.f5435h)) {
            jVar.h(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // Gf.r
    @SuppressLint({"WrongConstant"})
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (!this.f5442p.isEnabled() || X0.f(this.f5435h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f5440n && !this.f5435h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            u();
            this.f5439m = true;
            this.f5441o = System.currentTimeMillis();
        }
    }

    @Override // Gf.r
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f5434g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f5433f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q qVar = this.f5423a;
                qVar.getClass();
                qVar.f5448d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f5444r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f5432e);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Gf.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q qVar = this.f5423a;
                qVar.getClass();
                qVar.f5448d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f5443q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new p(this));
        this.f5442p = (AccessibilityManager) this.f5447c.getSystemService("accessibility");
    }

    @Override // Gf.r
    @SuppressLint({"ClickableViewAccessibility"})
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f5435h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f5435h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z10) {
        if (this.f5440n != z10) {
            this.f5440n = z10;
            this.f5444r.cancel();
            this.f5443q.start();
        }
    }

    public final void u() {
        if (this.f5435h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f5441o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f5439m = false;
        }
        if (this.f5439m) {
            this.f5439m = false;
            return;
        }
        t(!this.f5440n);
        if (!this.f5440n) {
            this.f5435h.dismissDropDown();
        } else {
            this.f5435h.requestFocus();
            this.f5435h.showDropDown();
        }
    }
}
