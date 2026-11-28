package com.google.android.material.floatingactionbutton;

import Bf.j;
import Bf.n;
import I6.P;
import N5.b0;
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
import p365rf.s;
import p404tf.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final p293o3.a f54812C = Xe.b.f26357c;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f54813D = R.attr.motionDurationLong2;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f54814E = R.attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f54815F = R.attr.motionDurationMedium1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f54816G = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int[] f54817H = {android.R.attr.state_pressed, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int[] f54818I = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final int[] f54819J = {android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final int[] f54820K = {android.R.attr.state_hovered, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int[] f54821L = {android.R.attr.state_enabled};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final int[] f54822M = new int[0];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p344qf.e f54824B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f54825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bf.g f54826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f54827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p344qf.b f54828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f54829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54830f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f54832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f54833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f54834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f54835k;
    public Animator l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Xe.h f54836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Xe.h f54837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f54838o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f54840q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f54842s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f54843t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<f> f54844u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FloatingActionButton f54845v;
    public final FloatingActionButton.b w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f54831g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f54839p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f54841r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f54846x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f54847y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f54848z = new RectF();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Matrix f54823A = new Matrix();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Xe.g {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            e.this.f54839p = f10;
            float[] fArr = this.f26364a;
            matrix.getValues(fArr);
            float[] fArr2 = this.f26365b;
            matrix2.getValues(fArr2);
            for (int i10 = 0; i10 < 9; i10++) {
                float f11 = fArr2[i10];
                float f12 = fArr[i10];
                fArr2[i10] = P.a(f11, f12, f10, f12);
            }
            Matrix matrix3 = this.f26366c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f54850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f54851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f54852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f54853d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f54854e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f54855f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ float f54856g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Matrix f54857h;

        public b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f54850a = f10;
            this.f54851b = f11;
            this.f54852c = f12;
            this.f54853d = f13;
            this.f54854e = f14;
            this.f54855f = f15;
            this.f54856g = f16;
            this.f54857h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            e eVar = e.this;
            eVar.f54845v.setAlpha(Xe.b.b(this.f54850a, this.f54851b, 0.0f, 0.2f, fFloatValue));
            FloatingActionButton floatingActionButton = eVar.f54845v;
            float f10 = this.f54852c;
            float f11 = this.f54853d;
            floatingActionButton.setScaleX(Xe.b.a(f10, f11, fFloatValue));
            eVar.f54845v.setScaleY(Xe.b.a(this.f54854e, f11, fFloatValue));
            float f12 = this.f54855f;
            float f13 = this.f54856g;
            eVar.f54839p = Xe.b.a(f12, f13, fFloatValue);
            float fA = Xe.b.a(f12, f13, fFloatValue);
            Matrix matrix = this.f54857h;
            eVar.a(fA, matrix);
            eVar.f54845v.setImageMatrix(matrix);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends h {
        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54859e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p344qf.f fVar) {
            super(fVar);
            this.f54859e = fVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
            p344qf.f fVar = this.f54859e;
            return fVar.f54832h + fVar.f54833i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0636e extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54860e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0636e(p344qf.f fVar) {
            super(fVar);
            this.f54860e = fVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
            p344qf.f fVar = this.f54860e;
            return fVar.f54832h + fVar.f54834j;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54861e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p344qf.f fVar) {
            super(fVar);
            this.f54861e = fVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
            return this.f54861e.f54832h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f54862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f54863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f54864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54865d;

        public h(p344qf.f fVar) {
            this.f54865d = fVar;
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = (int) this.f54864c;
            Bf.g gVar = this.f54865d.f54826b;
            if (gVar != null) {
                gVar.l(f10);
            }
            this.f54862a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z10 = this.f54862a;
            p344qf.f fVar = this.f54865d;
            if (!z10) {
                Bf.g gVar = fVar.f54826b;
                this.f54863b = gVar == null ? 0.0f : gVar.f1316a.f1340m;
                this.f54864c = a();
                this.f54862a = true;
            }
            float f10 = this.f54863b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f54864c - f10)) + f10);
            Bf.g gVar2 = fVar.f54826b;
            if (gVar2 != null) {
                gVar2.l(animatedFraction);
            }
        }
    }

    public e(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        this.f54845v = floatingActionButton;
        this.w = bVar;
        s sVar = new s();
        p344qf.f fVar = (p344qf.f) this;
        sVar.a(f54817H, d(new C0636e(fVar)));
        sVar.a(f54818I, d(new d(fVar)));
        sVar.a(f54819J, d(new d(fVar)));
        sVar.a(f54820K, d(new d(fVar)));
        sVar.a(f54821L, d(new g(fVar)));
        sVar.a(f54822M, d(new c(fVar)));
        this.f54838o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f54812C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f54845v.getDrawable();
        if (drawable == null || this.f54840q == 0) {
            return;
        }
        RectF rectF = this.f54847y;
        RectF rectF2 = this.f54848z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float f11 = this.f54840q;
        rectF2.set(0.0f, 0.0f, f11, f11);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f12 = this.f54840q / 2.0f;
        matrix.postScale(f10, f10, f12, f12);
    }

    public final AnimatorSet b(Xe.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f54845v;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        hVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        hVar.f("scale").a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        hVar.f("scale").a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f54823A;
        a(f12, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new Xe.f(), new a(), new Matrix(matrix));
        hVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        b0.i(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f54845v;
        valueAnimatorOfFloat.addUpdateListener(new b(floatingActionButton.getAlpha(), f10, floatingActionButton.getScaleX(), f11, floatingActionButton.getScaleY(), this.f54839p, f12, new Matrix(this.f54823A)));
        arrayList.add(valueAnimatorOfFloat);
        b0.i(animatorSet, arrayList);
        animatorSet.setDuration(k.c(floatingActionButton.getContext(), i10, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(k.d(floatingActionButton.getContext(), i11, Xe.b.f26356b));
        return animatorSet;
    }

    public float e() {
        throw null;
    }

    public void f(Rect rect) {
        int iMax = this.f54830f ? Math.max((this.f54835k - this.f54845v.getSizeDimension()) / 2, 0) : 0;
        float fE = this.f54831g ? e() + this.f54834j : 0.0f;
        int iMax2 = Math.max(iMax, (int) Math.ceil(fE));
        int iMax3 = Math.max(iMax, (int) Math.ceil(fE * 1.5f));
        rect.set(iMax2, iMax3, iMax2, iMax3);
    }

    public void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i() {
        throw null;
    }

    public void j(int[] iArr) {
        throw null;
    }

    public void k(float f10, float f11, float f12) {
        throw null;
    }

    public final void l() {
        ArrayList<f> arrayList = this.f54844u;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void m(ColorStateList colorStateList) {
        Drawable drawable = this.f54827c;
        if (drawable != null) {
            drawable.setTintList(p500yf.a.c(colorStateList));
        }
    }

    public final void n(j jVar) {
        this.f54825a = jVar;
        Bf.g gVar = this.f54826b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(jVar);
        }
        Object obj = this.f54827c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(jVar);
        }
        p344qf.b bVar = this.f54828d;
        if (bVar != null) {
            bVar.f74315o = jVar;
            bVar.invalidateSelf();
        }
    }

    public boolean o() {
        throw null;
    }

    public void p() {
        throw null;
    }

    public final void q() {
        Rect rect = this.f54846x;
        f(rect);
        p133g1.c.f(this.f54829e, "Didn't initialize content background");
        boolean zO = o();
        FloatingActionButton.b bVar = this.w;
        if (zO) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f54829e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f54829e;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                bVar.getClass();
            }
        }
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.f54797x.set(i10, i11, i12, i13);
        int i14 = floatingActionButton.f54795j;
        floatingActionButton.setPadding(i10 + i14, i11 + i14, i12 + i14, i13 + i14);
    }
}
