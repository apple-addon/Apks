package com.google.android.material.transformation;

import C4.f;
import F.b0;
import Xe.d;
import Xe.h;
import Xe.i;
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
import p207jf.e;
import p242la.C5335f0;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f55352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f55353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f55354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f55355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f55356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f55357h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f55358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f55359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f55360c;

        public a(View view, View view2, boolean z10) {
            this.f55358a = z10;
            this.f55359b = view;
            this.f55360c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f55358a) {
                return;
            }
            this.f55359b.setVisibility(4);
            View view = this.f55360c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f55358a) {
                this.f55359b.setVisibility(0);
                View view = this.f55360c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f55361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f55362b;
    }

    public FabTransformationBehavior() {
        this.f55352c = new Rect();
        this.f55353d = new RectF();
        this.f55354e = new RectF();
        this.f55355f = new int[2];
    }

    public static float C(b bVar, i iVar, float f10) {
        long j10 = iVar.f26369a;
        i iVarF = bVar.f55361a.f("expansion");
        return Xe.b.a(f10, 0.0f, iVar.b().getInterpolation((((iVarF.f26369a + iVarF.f26370b) + 17) - j10) / iVar.f26370b));
    }

    public static Pair z(float f10, float f11, boolean z10, b bVar) {
        i iVarF;
        i iVarF2;
        if (f10 == 0.0f || f11 == 0.0f) {
            iVarF = bVar.f55361a.f("translationXLinear");
            iVarF2 = bVar.f55361a.f("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            iVarF = bVar.f55361a.f("translationXCurveDownwards");
            iVarF2 = bVar.f55361a.f("translationYCurveDownwards");
        } else {
            iVarF = bVar.f55361a.f("translationXCurveUpwards");
            iVarF2 = bVar.f55361a.f("translationYCurveUpwards");
        }
        return new Pair(iVarF, iVarF2);
    }

    public final float A(View view, View view2, f fVar) {
        RectF rectF = this.f55353d;
        RectF rectF2 = this.f55354e;
        D(view, rectF);
        rectF.offset(this.f55356g, this.f55357h);
        D(view2, rectF2);
        fVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float B(View view, View view2, f fVar) {
        RectF rectF = this.f55353d;
        RectF rectF2 = this.f55354e;
        D(view, rectF);
        rectF.offset(this.f55356g, this.f55357h);
        D(view2, rectF2);
        fVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void D(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f55355f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b E(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void h(CoordinatorLayout.f fVar) {
        if (fVar.f30466h == 0) {
            fVar.f30466h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0148  */
    /* JADX WARN: Code duplicated, block: B:99:0x034e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet y(View view, View view2, boolean z10, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        float f10;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        long jMax;
        AnimatorSet animatorSetA;
        int i10;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarE = E(view2.getContext(), z10);
        if (z10) {
            this.f55356g = view.getTranslationX();
            this.f55357h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        float fD = E.d.d(view2) - E.d.d(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fD);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fD);
        }
        bVarE.f55361a.f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        RectF rectF = this.f55353d;
        float fA = A(view, view2, bVarE.f55362b);
        float fB = B(view, view2, bVarE.f55362b);
        Pair pairZ = z(fA, fB, z10, bVarE);
        i iVar = (i) pairZ.first;
        i iVar2 = (i) pairZ.second;
        RectF rectF2 = this.f55354e;
        Rect rect = this.f55352c;
        if (z10) {
            f10 = 0.0f;
            if (!z11) {
                view2.setTranslationX(-fA);
                view2.setTranslationY(-fB);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fC = C(bVarE, iVar, -fA);
            float fC2 = C(bVarE, iVar2, -fB);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            D(view2, rectF2);
            rectF2.offset(fC, fC2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            f10 = 0.0f;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fA);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fB);
        }
        iVar.a(objectAnimatorOfFloat2);
        iVar2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fA2 = A(view, view2, bVarE.f55362b);
        float fB2 = B(view, view2, bVarE.f55362b);
        Pair pairZ2 = z(fA2, fB2, z10, bVarE);
        i iVar3 = (i) pairZ2.first;
        i iVar4 = (i) pairZ2.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fA2 = this.f55356g;
        }
        float f11 = fB2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fA2);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            f11 = this.f55357h;
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f11);
        iVar3.a(objectAnimatorOfFloat7);
        iVar4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z12 = view2 instanceof e;
        if (z12 && (view instanceof ImageView)) {
            e eVar = (e) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, Xe.e.f26362a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, Xe.e.f26362a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(view2));
                bVarE.f55361a.f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar = new com.google.android.material.transformation.b(eVar, drawable);
                arrayList = arrayList3;
                arrayList.add(bVar);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z12) {
            e eVar2 = (e) view2;
            f fVar = bVarE.f55362b;
            D(view, rectF);
            rectF.offset(this.f55356g, this.f55357h);
            D(view2, rectF2);
            rectF2.offset(-A(view, view2, fVar), f10);
            float fCenterX = rectF.centerX() - rectF2.left;
            f fVar2 = bVarE.f55362b;
            D(view, rectF);
            rectF.offset(this.f55356g, this.f55357h);
            D(view2, rectF2);
            rectF2.offset(0.0f, -B(view, view2, fVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (floatingActionButton.isLaidOut()) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.k(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            i iVarF = bVarE.f55361a.f("expansion");
            if (z10) {
                if (!z11) {
                    eVar2.setRevealInfo(new e.d(fCenterX, fCenterY, fWidth2));
                }
                if (z11) {
                    fWidth2 = eVar2.getRevealInfo().f61198c;
                }
                animatorSetA = p207jf.b.a(eVar2, fCenterX, fCenterY, C5335f0.q(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetA.addListener(new c(eVar2));
                long j10 = iVarF.f26369a;
                int i11 = (int) fCenterX;
                int i12 = (int) fCenterY;
                if (j10 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i11, i12, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j10);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                eVar2 = eVar2;
            } else {
                float f12 = eVar2.getRevealInfo().f61198c;
                AnimatorSet animatorSetA2 = p207jf.b.a(eVar2, fCenterX, fCenterY, fWidth2);
                long j11 = iVarF.f26369a;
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
                b0<String, i> b0Var = bVarE.f55361a.f26367a;
                int i15 = b0Var.f3590c;
                int i16 = 0;
                while (i16 < i15) {
                    b0<String, i> b0Var2 = b0Var;
                    i iVarL = b0Var.l(i16);
                    jMax = Math.max(jMax, iVarL.f26369a + iVarL.f26370b);
                    i16++;
                    i15 = i15;
                    b0Var = b0Var2;
                    animatorSetA2 = animatorSetA2;
                }
                AnimatorSet animatorSet = animatorSetA2;
                long j12 = iVarF.f26369a + iVarF.f26370b;
                if (j12 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j12);
                    animatorCreateCircularReveal3.setDuration(jMax - j12);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSetA = animatorSet;
            }
            iVarF.a(animatorSetA);
            arrayList2.add(animatorSetA);
            arrayList.add(new p207jf.a(eVar2));
        }
        if (z12) {
            e eVar3 = (e) view2;
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            ColorStateList colorStateListB = E.d.b(view);
            int colorForState = colorStateListB != null ? colorStateListB.getColorForState(view.getDrawableState(), colorStateListB.getDefaultColor()) : 0;
            int i17 = 16777215 & colorForState;
            if (z10) {
                if (!z11) {
                    eVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, e.c.f61195a, i17);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, e.c.f61195a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(Xe.c.f26360a);
            bVarE.f55361a.f(TtmlNode.ATTR_TTS_COLOR).a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        if (view2 instanceof ViewGroup) {
            boolean z13 = view2 instanceof e;
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof Jf.c) || (view2 instanceof Jf.b)) {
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
                        d.f26361a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, d.f26361a, 1.0f);
                } else {
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, d.f26361a, 0.0f);
                }
                bVarE.f55361a.f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i10 = 0;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        N5.b0.i(animatorSet2, arrayList2);
        animatorSet2.addListener(new a(view2, view, z10));
        int size = arrayList.size();
        for (int i18 = i10; i18 < size; i18++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList.get(i18));
        }
        return animatorSet2;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55352c = new Rect();
        this.f55353d = new RectF();
        this.f55354e = new RectF();
        this.f55355f = new int[2];
    }
}
