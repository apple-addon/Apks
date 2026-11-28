package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;
import la.C20236f0;
import p048C4.C0558f;
import p108F.C1202b0;
import p207Jf.C2917b;
import p207Jf.C2918c;
import p279N5.C3874b0;
import p491Xe.C7829b;
import p491Xe.C7830c;
import p491Xe.C7831d;
import p491Xe.C7832e;
import p491Xe.C7835h;
import p491Xe.C7836i;
import p716jf.C19537a;
import p716jf.C19538b;
import p716jf.InterfaceC19541e;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c */
    public final Rect f56825c;

    /* JADX INFO: renamed from: d */
    public final RectF f56826d;

    /* JADX INFO: renamed from: e */
    public final RectF f56827e;

    /* JADX INFO: renamed from: f */
    public final int[] f56828f;

    /* JADX INFO: renamed from: g */
    public float f56829g;

    /* JADX INFO: renamed from: h */
    public float f56830h;

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17701a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f56831a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f56832b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f56833c;

        public C17701a(View view, View view2, boolean z10) {
            this.f56831a = z10;
            this.f56832b = view;
            this.f56833c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f56831a) {
                return;
            }
            this.f56832b.setVisibility(4);
            View view = this.f56833c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f56831a) {
                this.f56832b.setVisibility(0);
                View view = this.f56833c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17702b {

        /* JADX INFO: renamed from: a */
        public C7835h f56834a;

        /* JADX INFO: renamed from: b */
        public C0558f f56835b;
    }

    public FabTransformationBehavior() {
        this.f56825c = new Rect();
        this.f56826d = new RectF();
        this.f56827e = new RectF();
        this.f56828f = new int[2];
    }

    /* JADX INFO: renamed from: C */
    public static float m22590C(C17702b c17702b, C7836i c7836i, float f10) {
        long j10 = c7836i.f26722a;
        C7836i c7836iM10273f = c17702b.f56834a.m10273f("expansion");
        return C7829b.m10265a(f10, 0.0f, c7836i.m10277b().getInterpolation((((c7836iM10273f.f26722a + c7836iM10273f.f26723b) + 17) - j10) / c7836i.f26723b));
    }

    /* JADX INFO: renamed from: z */
    public static Pair m22591z(float f10, float f11, boolean z10, C17702b c17702b) {
        C7836i c7836iM10273f;
        C7836i c7836iM10273f2;
        if (f10 == 0.0f || f11 == 0.0f) {
            c7836iM10273f = c17702b.f56834a.m10273f("translationXLinear");
            c7836iM10273f2 = c17702b.f56834a.m10273f("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            c7836iM10273f = c17702b.f56834a.m10273f("translationXCurveDownwards");
            c7836iM10273f2 = c17702b.f56834a.m10273f("translationYCurveDownwards");
        } else {
            c7836iM10273f = c17702b.f56834a.m10273f("translationXCurveUpwards");
            c7836iM10273f2 = c17702b.f56834a.m10273f("translationYCurveUpwards");
        }
        return new Pair(c7836iM10273f, c7836iM10273f2);
    }

    /* JADX INFO: renamed from: A */
    public final float m22592A(View view, View view2, C0558f c0558f) {
        RectF rectF = this.f56826d;
        RectF rectF2 = this.f56827e;
        m22594D(view, rectF);
        rectF.offset(this.f56829g, this.f56830h);
        m22594D(view2, rectF2);
        c0558f.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    /* JADX INFO: renamed from: B */
    public final float m22593B(View view, View view2, C0558f c0558f) {
        RectF rectF = this.f56826d;
        RectF rectF2 = this.f56827e;
        m22594D(view, rectF);
        rectF.offset(this.f56829g, this.f56830h);
        m22594D(view2, rectF2);
        c0558f.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    /* JADX INFO: renamed from: D */
    public final void m22594D(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f56828f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* JADX INFO: renamed from: E */
    public abstract C17702b mo22595E(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: g */
    public final boolean mo11614g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: h */
    public final void mo11615h(CoordinatorLayout.C8847f c8847f) {
        if (c8847f.f30917h == 0) {
            c8847f.f30917h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0148  */
    /* JADX WARN: Code duplicated, block: B:99:0x034e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* JADX INFO: renamed from: y */
    public final AnimatorSet mo22589y(View view, View view2, boolean z10, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        float f10;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        long jMax;
        AnimatorSet animatorSetM25904a;
        int i10;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        C17702b c17702bMo22595E = mo22595E(view2.getContext(), z10);
        if (z10) {
            this.f56829g = view.getTranslationX();
            this.f56830h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        float fM30935d = C24861E.d.m30935d(view2) - C24861E.d.m30935d(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fM30935d);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM30935d);
        }
        c17702bMo22595E.f56834a.m10273f("elevation").m10276a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        RectF rectF = this.f56826d;
        float fM22592A = m22592A(view, view2, c17702bMo22595E.f56835b);
        float fM22593B = m22593B(view, view2, c17702bMo22595E.f56835b);
        Pair pairM22591z = m22591z(fM22592A, fM22593B, z10, c17702bMo22595E);
        C7836i c7836i = (C7836i) pairM22591z.first;
        C7836i c7836i2 = (C7836i) pairM22591z.second;
        RectF rectF2 = this.f56827e;
        Rect rect = this.f56825c;
        if (z10) {
            f10 = 0.0f;
            if (!z11) {
                view2.setTranslationX(-fM22592A);
                view2.setTranslationY(-fM22593B);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fM22590C = m22590C(c17702bMo22595E, c7836i, -fM22592A);
            float fM22590C2 = m22590C(c17702bMo22595E, c7836i2, -fM22593B);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            m22594D(view2, rectF2);
            rectF2.offset(fM22590C, fM22590C2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            f10 = 0.0f;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM22592A);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM22593B);
        }
        c7836i.m10276a(objectAnimatorOfFloat2);
        c7836i2.m10276a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fM22592A2 = m22592A(view, view2, c17702bMo22595E.f56835b);
        float fM22593B2 = m22593B(view, view2, c17702bMo22595E.f56835b);
        Pair pairM22591z2 = m22591z(fM22592A2, fM22593B2, z10, c17702bMo22595E);
        C7836i c7836i3 = (C7836i) pairM22591z2.first;
        C7836i c7836i4 = (C7836i) pairM22591z2.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fM22592A2 = this.f56829g;
        }
        float f11 = fM22593B2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM22592A2);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            f11 = this.f56830h;
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f11);
        c7836i3.m10276a(objectAnimatorOfFloat7);
        c7836i4.m10276a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z12 = view2 instanceof InterfaceC19541e;
        if (z12 && (view instanceof ImageView)) {
            InterfaceC19541e interfaceC19541e = (InterfaceC19541e) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, C7832e.f26715a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, C7832e.f26715a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new C17704a(view2));
                c17702bMo22595E.f56834a.m10273f("iconFade").m10276a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                C17705b c17705b = new C17705b(interfaceC19541e, drawable);
                arrayList = arrayList3;
                arrayList.add(c17705b);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z12) {
            InterfaceC19541e interfaceC19541e2 = (InterfaceC19541e) view2;
            C0558f c0558f = c17702bMo22595E.f56835b;
            m22594D(view, rectF);
            rectF.offset(this.f56829g, this.f56830h);
            m22594D(view2, rectF2);
            rectF2.offset(-m22592A(view, view2, c0558f), f10);
            float fCenterX = rectF.centerX() - rectF2.left;
            C0558f c0558f2 = c17702bMo22595E.f56835b;
            m22594D(view, rectF);
            rectF.offset(this.f56829g, this.f56830h);
            m22594D(view2, rectF2);
            rectF2.offset(0.0f, -m22593B(view, view2, c0558f2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (floatingActionButton.isLaidOut()) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.m22417k(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            C7836i c7836iM10273f = c17702bMo22595E.f56834a.m10273f("expansion");
            if (z10) {
                if (!z11) {
                    interfaceC19541e2.setRevealInfo(new InterfaceC19541e.d(fCenterX, fCenterY, fWidth2));
                }
                if (z11) {
                    fWidth2 = interfaceC19541e2.getRevealInfo().f62787c;
                }
                animatorSetM25904a = C19538b.m25904a(interfaceC19541e2, fCenterX, fCenterY, C20236f0.m26735q(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetM25904a.addListener(new C17706c(interfaceC19541e2));
                long j10 = c7836iM10273f.f26722a;
                int i11 = (int) fCenterX;
                int i12 = (int) fCenterY;
                if (j10 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i11, i12, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j10);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                interfaceC19541e2 = interfaceC19541e2;
            } else {
                float f12 = interfaceC19541e2.getRevealInfo().f62787c;
                AnimatorSet animatorSetM25904a2 = C19538b.m25904a(interfaceC19541e2, fCenterX, fCenterY, fWidth2);
                long j11 = c7836iM10273f.f26722a;
                int i13 = (int) fCenterX;
                int i14 = (int) fCenterY;
                if (j11 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, f12, f12);
                    jMax = 0;
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j11);
                    arrayList2.add(animatorCreateCircularReveal2);
                } else {
                    jMax = 0;
                }
                C1202b0<String, C7836i> c1202b0 = c17702bMo22595E.f56834a.f26720a;
                int i15 = c1202b0.f3600c;
                int i16 = 0;
                while (i16 < i15) {
                    C1202b0<String, C7836i> c1202b1 = c1202b0;
                    C7836i c7836iM2099l = c1202b0.m2099l(i16);
                    jMax = Math.max(jMax, c7836iM2099l.f26722a + c7836iM2099l.f26723b);
                    i16++;
                    i15 = i15;
                    c1202b0 = c1202b1;
                    animatorSetM25904a2 = animatorSetM25904a2;
                }
                AnimatorSet animatorSet = animatorSetM25904a2;
                long j12 = c7836iM10273f.f26722a + c7836iM10273f.f26723b;
                if (j12 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j12);
                    animatorCreateCircularReveal3.setDuration(jMax - j12);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSetM25904a = animatorSet;
            }
            c7836iM10273f.m10276a(animatorSetM25904a);
            arrayList2.add(animatorSetM25904a);
            arrayList.add(new C19537a(interfaceC19541e2));
        }
        if (z12) {
            InterfaceC19541e interfaceC19541e3 = (InterfaceC19541e) view2;
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            ColorStateList colorStateListM30933b = C24861E.d.m30933b(view);
            int colorForState = colorStateListM30933b != null ? colorStateListM30933b.getColorForState(view.getDrawableState(), colorStateListM30933b.getDefaultColor()) : 0;
            int i17 = 16777215 & colorForState;
            if (z10) {
                if (!z11) {
                    interfaceC19541e3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC19541e3, InterfaceC19541e.c.f62784a, i17);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC19541e3, InterfaceC19541e.c.f62784a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(C7830c.f26713a);
            c17702bMo22595E.f56834a.m10273f(TtmlNode.ATTR_TTS_COLOR).m10276a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        if (view2 instanceof ViewGroup) {
            boolean z13 = view2 instanceof InterfaceC19541e;
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof C2918c) || (view2 instanceof C2917b)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup == null) {
                i10 = 0;
            } else {
                if (z10) {
                    if (!z11) {
                        C7831d.f26714a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, C7831d.f26714a, 1.0f);
                } else {
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, C7831d.f26714a, 0.0f);
                }
                c17702bMo22595E.f56834a.m10273f("contentFade").m10276a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i10 = 0;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        C3874b0.m5964i(animatorSet2, arrayList2);
        animatorSet2.addListener(new C17701a(view2, view, z10));
        int size = arrayList.size();
        for (int i18 = i10; i18 < size; i18++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList.get(i18));
        }
        return animatorSet2;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56825c = new Rect();
        this.f56826d = new RectF();
        this.f56827e = new RectF();
        this.f56828f = new int[2];
    }
}
