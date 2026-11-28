package p834qf;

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
import com.google.android.material.floatingactionbutton.C17631e;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p977yf.C25397a;

/* JADX INFO: renamed from: qf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22810f extends C17631e {

    /* JADX INFO: renamed from: N */
    public StateListAnimator f76040N;

    /* JADX INFO: renamed from: qf.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C0385g {
        @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: e */
    public final float mo22428e() {
        return this.f56304v.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: f */
    public final void mo22429f(Rect rect) {
        if (FloatingActionButton.this.f56254l) {
            super.mo22429f(rect);
            return;
        }
        if (this.f56288f) {
            FloatingActionButton floatingActionButton = this.f56304v;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i10 = this.f56293k;
            if (sizeDimension < i10) {
                int sizeDimension2 = (i10 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: g */
    public final void mo22430g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        C0388j c0388j = this.f56283a;
        c0388j.getClass();
        a aVar = new a(c0388j);
        this.f56284b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.f56284b.setTintMode(mode);
        }
        C0385g c0385g = this.f56284b;
        FloatingActionButton floatingActionButton = this.f56304v;
        c0385g.m665k(floatingActionButton.getContext());
        if (i10 > 0) {
            Context context = floatingActionButton.getContext();
            C0388j c0388j2 = this.f56283a;
            c0388j2.getClass();
            C22806b c22806b = new C22806b(c0388j2);
            int color = context.getColor(R.color.design_fab_stroke_top_outer_color);
            int color2 = context.getColor(R.color.design_fab_stroke_top_inner_color);
            int color3 = context.getColor(R.color.design_fab_stroke_end_inner_color);
            int color4 = context.getColor(R.color.design_fab_stroke_end_outer_color);
            c22806b.f76023i = color;
            c22806b.f76024j = color2;
            c22806b.f76025k = color3;
            c22806b.f76026l = color4;
            float f10 = i10;
            if (c22806b.f76022h != f10) {
                c22806b.f76022h = f10;
                c22806b.f76016b.setStrokeWidth(f10 * 1.3333f);
                c22806b.f76028n = true;
                c22806b.invalidateSelf();
            }
            if (colorStateList != null) {
                c22806b.f76027m = colorStateList.getColorForState(c22806b.getState(), c22806b.f76027m);
            }
            c22806b.f76030p = colorStateList;
            c22806b.f76028n = true;
            c22806b.invalidateSelf();
            this.f56286d = c22806b;
            C22806b c22806b2 = this.f56286d;
            c22806b2.getClass();
            C0385g c0385g2 = this.f56284b;
            c0385g2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{c22806b2, c0385g2});
        } else {
            this.f56286d = null;
            layerDrawable = this.f56284b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C25397a.m31413c(colorStateList2), layerDrawable, null);
        this.f56285c = rippleDrawable;
        this.f56287e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: i */
    public final void mo22432i() {
        m22440q();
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
    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: k */
    public final void mo22434k(float f10, float f11, float f12) {
        FloatingActionButton floatingActionButton = this.f56304v;
        if (floatingActionButton.getStateListAnimator() == this.f76040N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(C17631e.f56275H, m29129r(f10, f12));
            stateListAnimator.addState(C17631e.f56276I, m29129r(f10, f11));
            stateListAnimator.addState(C17631e.f56277J, m29129r(f10, f11));
            stateListAnimator.addState(C17631e.f56278K, m29129r(f10, f11));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(C17631e.f56270C);
            stateListAnimator.addState(C17631e.f56279L, animatorSet);
            stateListAnimator.addState(C17631e.f56280M, m29129r(0.0f, 0.0f));
            this.f76040N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (mo22438o()) {
            m22440q();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: m */
    public final void mo22436m(ColorStateList colorStateList) {
        Drawable drawable = this.f56285c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C25397a.m31413c(colorStateList));
        } else {
            super.mo22436m(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: o */
    public final boolean mo22438o() {
        if (FloatingActionButton.this.f56254l) {
            return true;
        }
        return this.f56288f && this.f56304v.getSizeDimension() < this.f56293k;
    }

    /* JADX INFO: renamed from: r */
    public final AnimatorSet m29129r(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f56304v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(C17631e.f56270C);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: h */
    public final void mo22431h() {
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: p */
    public final void mo22439p() {
    }

    @Override // com.google.android.material.floatingactionbutton.C17631e
    /* JADX INFO: renamed from: j */
    public final void mo22433j(int[] iArr) {
    }
}
