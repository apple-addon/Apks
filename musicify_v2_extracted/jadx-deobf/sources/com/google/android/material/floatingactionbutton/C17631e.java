package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Property;
import android.view.View;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p177I6.C2282P;
import p279N5.C3874b0;
import p491Xe.C7829b;
import p491Xe.C7833f;
import p491Xe.C7834g;
import p491Xe.C7835h;
import p649g1.C18623c;
import p788o3.C21043a;
import p834qf.C22806b;
import p834qf.C22810f;
import p834qf.ViewTreeObserverOnPreDrawListenerC22809e;
import p855rf.C22979s;
import p977yf.C25397a;
import tf.C23338k;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17631e {

    /* JADX INFO: renamed from: C */
    public static final C21043a f56270C = C7829b.f26710c;

    /* JADX INFO: renamed from: D */
    public static final int f56271D = R.attr.motionDurationLong2;

    /* JADX INFO: renamed from: E */
    public static final int f56272E = R.attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: F */
    public static final int f56273F = R.attr.motionDurationMedium1;

    /* JADX INFO: renamed from: G */
    public static final int f56274G = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* JADX INFO: renamed from: H */
    public static final int[] f56275H = {android.R.attr.state_pressed, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: I */
    public static final int[] f56276I = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: J */
    public static final int[] f56277J = {android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: K */
    public static final int[] f56278K = {android.R.attr.state_hovered, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: L */
    public static final int[] f56279L = {android.R.attr.state_enabled};

    /* JADX INFO: renamed from: M */
    public static final int[] f56280M = new int[0];

    /* JADX INFO: renamed from: B */
    public ViewTreeObserverOnPreDrawListenerC22809e f56282B;

    /* JADX INFO: renamed from: a */
    public C0388j f56283a;

    /* JADX INFO: renamed from: b */
    public C0385g f56284b;

    /* JADX INFO: renamed from: c */
    public Drawable f56285c;

    /* JADX INFO: renamed from: d */
    public C22806b f56286d;

    /* JADX INFO: renamed from: e */
    public LayerDrawable f56287e;

    /* JADX INFO: renamed from: f */
    public boolean f56288f;

    /* JADX INFO: renamed from: h */
    public float f56290h;

    /* JADX INFO: renamed from: i */
    public float f56291i;

    /* JADX INFO: renamed from: j */
    public float f56292j;

    /* JADX INFO: renamed from: k */
    public int f56293k;

    /* JADX INFO: renamed from: l */
    public Animator f56294l;

    /* JADX INFO: renamed from: m */
    public C7835h f56295m;

    /* JADX INFO: renamed from: n */
    public C7835h f56296n;

    /* JADX INFO: renamed from: o */
    public float f56297o;

    /* JADX INFO: renamed from: q */
    public int f56299q;

    /* JADX INFO: renamed from: s */
    public ArrayList<Animator.AnimatorListener> f56301s;

    /* JADX INFO: renamed from: t */
    public ArrayList<Animator.AnimatorListener> f56302t;

    /* JADX INFO: renamed from: u */
    public ArrayList<f> f56303u;

    /* JADX INFO: renamed from: v */
    public final FloatingActionButton f56304v;

    /* JADX INFO: renamed from: w */
    public final FloatingActionButton.C17625b f56305w;

    /* JADX INFO: renamed from: g */
    public boolean f56289g = true;

    /* JADX INFO: renamed from: p */
    public float f56298p = 1.0f;

    /* JADX INFO: renamed from: r */
    public int f56300r = 0;

    /* JADX INFO: renamed from: x */
    public final Rect f56306x = new Rect();

    /* JADX INFO: renamed from: y */
    public final RectF f56307y = new RectF();

    /* JADX INFO: renamed from: z */
    public final RectF f56308z = new RectF();

    /* JADX INFO: renamed from: A */
    public final Matrix f56281A = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C7834g {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            C17631e.this.f56298p = f10;
            float[] fArr = this.f26717a;
            matrix.getValues(fArr);
            float[] fArr2 = this.f26718b;
            matrix2.getValues(fArr2);
            for (int i10 = 0; i10 < 9; i10++) {
                float f11 = fArr2[i10];
                float f12 = fArr[i10];
                fArr2[i10] = C2282P.m3637a(f11, f12, f10, f12);
            }
            Matrix matrix3 = this.f26719c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f56310a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f56311b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f56312c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f56313d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ float f56314e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ float f56315f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ float f56316g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Matrix f56317h;

        public b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f56310a = f10;
            this.f56311b = f11;
            this.f56312c = f12;
            this.f56313d = f13;
            this.f56314e = f14;
            this.f56315f = f15;
            this.f56316g = f16;
            this.f56317h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C17631e c17631e = C17631e.this;
            c17631e.f56304v.setAlpha(C7829b.m10266b(this.f56310a, this.f56311b, 0.0f, 0.2f, fFloatValue));
            FloatingActionButton floatingActionButton = c17631e.f56304v;
            float f10 = this.f56312c;
            float f11 = this.f56313d;
            floatingActionButton.setScaleX(C7829b.m10265a(f10, f11, fFloatValue));
            c17631e.f56304v.setScaleY(C7829b.m10265a(this.f56314e, f11, fFloatValue));
            float f12 = this.f56315f;
            float f13 = this.f56316g;
            c17631e.f56298p = C7829b.m10265a(f12, f13, fFloatValue);
            float fM10265a = C7829b.m10265a(f12, f13, fFloatValue);
            Matrix matrix = this.f56317h;
            c17631e.m22425a(fM10265a, matrix);
            c17631e.f56304v.setImageMatrix(matrix);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends h {
        @Override // com.google.android.material.floatingactionbutton.C17631e.h
        /* JADX INFO: renamed from: a */
        public final float mo22441a() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends h {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C22810f f56319e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C22810f c22810f) {
            super(c22810f);
            this.f56319e = c22810f;
        }

        @Override // com.google.android.material.floatingactionbutton.C17631e.h
        /* JADX INFO: renamed from: a */
        public final float mo22441a() {
            C22810f c22810f = this.f56319e;
            return c22810f.f56290h + c22810f.f56291i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends h {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C22810f f56320e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C22810f c22810f) {
            super(c22810f);
            this.f56320e = c22810f;
        }

        @Override // com.google.android.material.floatingactionbutton.C17631e.h
        /* JADX INFO: renamed from: a */
        public final float mo22441a() {
            C22810f c22810f = this.f56320e;
            return c22810f.f56290h + c22810f.f56292j;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo22422a();

        /* JADX INFO: renamed from: b */
        void mo22423b();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends h {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C22810f f56321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C22810f c22810f) {
            super(c22810f);
            this.f56321e = c22810f;
        }

        @Override // com.google.android.material.floatingactionbutton.C17631e.h
        /* JADX INFO: renamed from: a */
        public final float mo22441a() {
            return this.f56321e.f56290h;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public boolean f56322a;

        /* JADX INFO: renamed from: b */
        public float f56323b;

        /* JADX INFO: renamed from: c */
        public float f56324c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C22810f f56325d;

        public h(C22810f c22810f) {
            this.f56325d = c22810f;
        }

        /* JADX INFO: renamed from: a */
        public abstract float mo22441a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = (int) this.f56324c;
            C0385g c0385g = this.f56325d.f56284b;
            if (c0385g != null) {
                c0385g.m666l(f10);
            }
            this.f56322a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z10 = this.f56322a;
            C22810f c22810f = this.f56325d;
            if (!z10) {
                C0385g c0385g = c22810f.f56284b;
                this.f56323b = c0385g == null ? 0.0f : c0385g.f1299a.f1325m;
                this.f56324c = mo22441a();
                this.f56322a = true;
            }
            float f10 = this.f56323b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f56324c - f10)) + f10);
            C0385g c0385g2 = c22810f.f56284b;
            if (c0385g2 != null) {
                c0385g2.m666l(animatedFraction);
            }
        }
    }

    public C17631e(FloatingActionButton floatingActionButton, FloatingActionButton.C17625b c17625b) {
        this.f56304v = floatingActionButton;
        this.f56305w = c17625b;
        C22979s c22979s = new C22979s();
        C22810f c22810f = (C22810f) this;
        c22979s.m29311a(f56275H, m22424d(new e(c22810f)));
        c22979s.m29311a(f56276I, m22424d(new d(c22810f)));
        c22979s.m29311a(f56277J, m22424d(new d(c22810f)));
        c22979s.m29311a(f56278K, m22424d(new d(c22810f)));
        c22979s.m29311a(f56279L, m22424d(new g(c22810f)));
        c22979s.m29311a(f56280M, m22424d(new c(c22810f)));
        this.f56297o = floatingActionButton.getRotation();
    }

    /* JADX INFO: renamed from: d */
    public static ValueAnimator m22424d(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f56270C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* JADX INFO: renamed from: a */
    public final void m22425a(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f56304v.getDrawable();
        if (drawable == null || this.f56299q == 0) {
            return;
        }
        RectF rectF = this.f56307y;
        RectF rectF2 = this.f56308z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float f11 = this.f56299q;
        rectF2.set(0.0f, 0.0f, f11, f11);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f12 = this.f56299q / 2.0f;
        matrix.postScale(f10, f10, f12, f12);
    }

    /* JADX INFO: renamed from: b */
    public final AnimatorSet m22426b(C7835h c7835h, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f56304v;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        c7835h.m10273f("opacity").m10276a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        c7835h.m10273f("scale").m10276a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        c7835h.m10273f("scale").m10276a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f56281A;
        m22425a(f12, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new C7833f(), new a(), new Matrix(matrix));
        c7835h.m10273f("iconScale").m10276a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C3874b0.m5964i(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: c */
    public final AnimatorSet m22427c(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f56304v;
        valueAnimatorOfFloat.addUpdateListener(new b(floatingActionButton.getAlpha(), f10, floatingActionButton.getScaleX(), f11, floatingActionButton.getScaleY(), this.f56298p, f12, new Matrix(this.f56281A)));
        arrayList.add(valueAnimatorOfFloat);
        C3874b0.m5964i(animatorSet, arrayList);
        animatorSet.setDuration(C23338k.m29646c(floatingActionButton.getContext(), i10, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(C23338k.m29647d(floatingActionButton.getContext(), i11, C7829b.f26709b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: e */
    public float mo22428e() {
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public void mo22429f(Rect rect) {
        int iMax = this.f56288f ? Math.max((this.f56293k - this.f56304v.getSizeDimension()) / 2, 0) : 0;
        float fMo22428e = this.f56289g ? mo22428e() + this.f56292j : 0.0f;
        int iMax2 = Math.max(iMax, (int) Math.ceil(fMo22428e));
        int iMax3 = Math.max(iMax, (int) Math.ceil(fMo22428e * 1.5f));
        rect.set(iMax2, iMax3, iMax2, iMax3);
    }

    /* JADX INFO: renamed from: g */
    public void mo22430g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public void mo22431h() {
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public void mo22432i() {
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public void mo22433j(int[] iArr) {
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public void mo22434k(float f10, float f11, float f12) {
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final void m22435l() {
        ArrayList<f> arrayList = this.f56303u;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo22422a();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void mo22436m(ColorStateList colorStateList) {
        Drawable drawable = this.f56285c;
        if (drawable != null) {
            drawable.setTintList(C25397a.m31413c(colorStateList));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m22437n(C0388j c0388j) {
        this.f56283a = c0388j;
        C0385g c0385g = this.f56284b;
        if (c0385g != null) {
            c0385g.setShapeAppearanceModel(c0388j);
        }
        Object obj = this.f56285c;
        if (obj instanceof InterfaceC0392n) {
            ((InterfaceC0392n) obj).setShapeAppearanceModel(c0388j);
        }
        C22806b c22806b = this.f56286d;
        if (c22806b != null) {
            c22806b.f76029o = c0388j;
            c22806b.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean mo22438o() {
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public void mo22439p() {
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final void m22440q() {
        Rect rect = this.f56306x;
        mo22429f(rect);
        C18623c.m24751f(this.f56287e, "Didn't initialize content background");
        boolean zMo22438o = mo22438o();
        FloatingActionButton.C17625b c17625b = this.f56305w;
        if (zMo22438o) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f56287e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f56287e;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                c17625b.getClass();
            }
        }
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.f56255x.set(i10, i11, i12, i13);
        int i14 = floatingActionButton.f56252j;
        floatingActionButton.setPadding(i10 + i14, i11 + i14, i12 + i14, i13 + i14);
    }
}
