package p344qf;

import Bf.g;
import Bf.j;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import com.apple.android.music.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.floatingactionbutton.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends e {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public StateListAnimator f74326N;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends g {
        @Override // Bf.g, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final float e() {
        return this.f54845v.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void f(Rect rect) {
        if (FloatingActionButton.this.l) {
            super.f(rect);
            return;
        }
        if (this.f54830f) {
            FloatingActionButton floatingActionButton = this.f54845v;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i10 = this.f54835k;
            if (sizeDimension < i10) {
                int sizeDimension2 = (i10 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        j jVar = this.f54825a;
        jVar.getClass();
        a aVar = new a(jVar);
        this.f54826b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.f54826b.setTintMode(mode);
        }
        g gVar = this.f54826b;
        FloatingActionButton floatingActionButton = this.f54845v;
        gVar.k(floatingActionButton.getContext());
        if (i10 > 0) {
            Context context = floatingActionButton.getContext();
            j jVar2 = this.f54825a;
            jVar2.getClass();
            b bVar = new b(jVar2);
            int color = context.getColor(R.color.design_fab_stroke_top_outer_color);
            int color2 = context.getColor(R.color.design_fab_stroke_top_inner_color);
            int color3 = context.getColor(R.color.design_fab_stroke_end_inner_color);
            int color4 = context.getColor(R.color.design_fab_stroke_end_outer_color);
            bVar.f74310i = color;
            bVar.f74311j = color2;
            bVar.f74312k = color3;
            bVar.l = color4;
            float f10 = i10;
            if (bVar.f74309h != f10) {
                bVar.f74309h = f10;
                bVar.f74303b.setStrokeWidth(f10 * 1.3333f);
                bVar.f74314n = true;
                bVar.invalidateSelf();
            }
            if (colorStateList != null) {
                bVar.f74313m = colorStateList.getColorForState(bVar.getState(), bVar.f74313m);
            }
            bVar.f74316p = colorStateList;
            bVar.f74314n = true;
            bVar.invalidateSelf();
            this.f54828d = bVar;
            b bVar2 = this.f54828d;
            bVar2.getClass();
            g gVar2 = this.f54826b;
            gVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{bVar2, gVar2});
        } else {
            this.f54828d = null;
            layerDrawable = this.f54826b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(p500yf.a.c(colorStateList2), layerDrawable, null);
        this.f54827c = rippleDrawable;
        this.f54829e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void i() {
        q();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.floatingactionbutton.e
    public final void k(float f10, float f11, float f12) {
        FloatingActionButton floatingActionButton = this.f54845v;
        if (floatingActionButton.getStateListAnimator() == this.f74326N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(e.f54817H, r(f10, f12));
            stateListAnimator.addState(e.f54818I, r(f10, f11));
            stateListAnimator.addState(e.f54819J, r(f10, f11));
            stateListAnimator.addState(e.f54820K, r(f10, f11));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(e.f54812C);
            stateListAnimator.addState(e.f54821L, animatorSet);
            stateListAnimator.addState(e.f54822M, r(0.0f, 0.0f));
            this.f74326N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            q();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void m(ColorStateList colorStateList) {
        Drawable drawable = this.f54827c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(p500yf.a.c(colorStateList));
        } else {
            super.m(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final boolean o() {
        if (FloatingActionButton.this.l) {
            return true;
        }
        return this.f54830f && this.f54845v.getSizeDimension() < this.f54835k;
    }

    public final AnimatorSet r(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f54845v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(e.f54812C);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void h() {
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void p() {
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void j(int[] iArr) {
    }
}
