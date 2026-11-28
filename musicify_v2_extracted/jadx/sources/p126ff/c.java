package p126ff;

import Bf.d;
import Bf.e;
import Bf.g;
import Bf.i;
import Bf.j;
import We.a;
import Xe.b;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.card.MaterialCardView;
import java.util.WeakHashMap;
import p404tf.k;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final double f58120y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f58121a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f58123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f58124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f58127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f58128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f58129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f58130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f58131k;
    public ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f58132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f58133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RippleDrawable f58134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f58135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f58136q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f58138s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f58139t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f58140u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f58141v;
    public final int w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f58122b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f58137r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f58142x = 0.0f;

    public c(MaterialCardView materialCardView, AttributeSet attributeSet, int i10) {
        this.f58121a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i10, R.style.Widget_MaterialComponents_CardView);
        this.f58123c = gVar;
        gVar.k(materialCardView.getContext());
        gVar.p();
        j.a aVarG = gVar.f1316a.f1329a.g();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, a.f25039h, i10, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            aVarG.c(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.f58124d = new g();
        h(aVarG.a());
        this.f58140u = k.d(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, b.f26355a);
        this.f58141v = k.c(materialCardView.getContext(), R.attr.motionDurationShort2, BR.negativeOptionDrawable);
        this.w = k.c(materialCardView.getContext(), R.attr.motionDurationShort1, BR.negativeOptionDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(d dVar, float f10) {
        if (dVar instanceof i) {
            return (float) ((1.0d - f58120y) * ((double) f10));
        }
        if (dVar instanceof e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        d dVar = this.f58132m.f1348a;
        g gVar = this.f58123c;
        return Math.max(Math.max(b(dVar, gVar.i()), b(this.f58132m.f1349b, gVar.f1316a.f1329a.f1353f.a(gVar.g()))), Math.max(b(this.f58132m.f1350c, gVar.f1316a.f1329a.f1354g.a(gVar.g())), b(this.f58132m.f1351d, gVar.f1316a.f1329a.f1355h.a(gVar.g()))));
    }

    public final LayerDrawable c() {
        if (this.f58134o == null) {
            this.f58136q = new g(this.f58132m);
            this.f58134o = new RippleDrawable(this.f58131k, null, this.f58136q);
        }
        if (this.f58135p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f58134o, this.f58124d, this.f58130j});
            this.f58135p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f58135p;
    }

    public final b d(Drawable drawable) {
        int iCeil;
        int i10;
        MaterialCardView materialCardView = this.f58121a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f));
            i10 = iCeil2;
        } else {
            iCeil = 0;
            i10 = 0;
        }
        return new b(drawable, iCeil, i10, iCeil, i10);
    }

    public final void e(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f58135p != null) {
            MaterialCardView materialCardView = this.f58121a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = this.f58127g;
            int i15 = (i14 & 8388613) == 8388613 ? ((i10 - this.f58125e) - this.f58126f) - iCeil2 : this.f58125e;
            int i16 = (i14 & 80) == 80 ? this.f58125e : ((i11 - this.f58125e) - this.f58126f) - iCeil;
            int i17 = (i14 & 8388613) == 8388613 ? this.f58125e : ((i10 - this.f58125e) - this.f58126f) - iCeil2;
            int i18 = (i14 & 80) == 80 ? ((i11 - this.f58125e) - this.f58126f) - iCeil : this.f58125e;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (materialCardView.getLayoutDirection() == 1) {
                i13 = i17;
                i12 = i15;
            } else {
                i12 = i17;
                i13 = i15;
            }
            this.f58135p.setLayerInset(2, i13, i18, i12, i16);
        }
    }

    public final void f(boolean z10, boolean z11) {
        Drawable drawable = this.f58130j;
        if (drawable != null) {
            if (!z11) {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f58142x = z10 ? 1.0f : 0.0f;
                return;
            }
            float f10 = z10 ? 1.0f : 0.0f;
            float f11 = z10 ? 1.0f - this.f58142x : this.f58142x;
            ValueAnimator valueAnimator = this.f58139t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f58139t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f58142x, f10);
            this.f58139t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ff.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    c cVar = this.f58119a;
                    cVar.getClass();
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    cVar.f58130j.setAlpha((int) (255.0f * fFloatValue));
                    cVar.f58142x = fFloatValue;
                }
            });
            this.f58139t.setInterpolator(this.f58140u);
            this.f58139t.setDuration((long) ((z10 ? this.f58141v : this.w) * f11));
            this.f58139t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f58130j = drawableMutate;
            drawableMutate.setTintList(this.l);
            f(this.f58121a.f54492k, false);
        } else {
            this.f58130j = null;
        }
        LayerDrawable layerDrawable = this.f58135p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f58130j);
        }
    }

    public final void h(j jVar) {
        this.f58132m = jVar;
        g gVar = this.f58123c;
        gVar.setShapeAppearanceModel(jVar);
        gVar.f1315Y = !gVar.f1316a.f1329a.f(gVar.g());
        g gVar2 = this.f58124d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(jVar);
        }
        g gVar3 = this.f58136q;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(jVar);
        }
    }

    public final boolean i() {
        MaterialCardView materialCardView = this.f58121a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        g gVar = this.f58123c;
        return gVar.f1316a.f1329a.f(gVar.g()) && materialCardView.getUseCompatPadding();
    }

    public final boolean j() {
        View view = this.f58121a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void k() {
        Drawable drawable = this.f58129i;
        Drawable drawableC = j() ? c() : this.f58124d;
        this.f58129i = drawableC;
        if (drawable != drawableC) {
            MaterialCardView materialCardView = this.f58121a;
            if (materialCardView.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
            } else {
                materialCardView.setForeground(d(drawableC));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final void l() {
        boolean z10;
        MaterialCardView materialCardView = this.f58121a;
        if (materialCardView.getPreventCornerOverlap()) {
            g gVar = this.f58123c;
            if (gVar.f1316a.f1329a.f(gVar.g())) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        float cardViewRadius = 0.0f;
        float fA = (z10 || i()) ? a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f58120y) * ((double) materialCardView.getCardViewRadius()));
        }
        int i10 = (int) (fA - cardViewRadius);
        Rect rect = this.f58122b;
        materialCardView.f29966c.set(rect.left + i10, rect.top + i10, rect.right + i10, rect.bottom + i10);
        CardView.f29963g.q(materialCardView.f29968e);
    }

    public final void m() {
        boolean z10 = this.f58137r;
        MaterialCardView materialCardView = this.f58121a;
        if (!z10) {
            materialCardView.setBackgroundInternal(d(this.f58123c));
        }
        materialCardView.setForeground(d(this.f58129i));
    }
}
