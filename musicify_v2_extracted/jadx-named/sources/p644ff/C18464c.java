package p644ff;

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
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.card.MaterialCardView;
import java.util.WeakHashMap;
import p037Bf.C0382d;
import p037Bf.C0383e;
import p037Bf.C0385g;
import p037Bf.C0387i;
import p037Bf.C0388j;
import p472We.C7477a;
import p491Xe.C7829b;
import p943x2.C24861E;
import p943x2.C24873Q;
import tf.C23338k;

/* JADX INFO: renamed from: ff.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18464c {

    /* JADX INFO: renamed from: y */
    public static final double f59666y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    public final MaterialCardView f59667a;

    /* JADX INFO: renamed from: c */
    public final C0385g f59669c;

    /* JADX INFO: renamed from: d */
    public final C0385g f59670d;

    /* JADX INFO: renamed from: e */
    public int f59671e;

    /* JADX INFO: renamed from: f */
    public int f59672f;

    /* JADX INFO: renamed from: g */
    public int f59673g;

    /* JADX INFO: renamed from: h */
    public int f59674h;

    /* JADX INFO: renamed from: i */
    public Drawable f59675i;

    /* JADX INFO: renamed from: j */
    public Drawable f59676j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f59677k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f59678l;

    /* JADX INFO: renamed from: m */
    public C0388j f59679m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f59680n;

    /* JADX INFO: renamed from: o */
    public RippleDrawable f59681o;

    /* JADX INFO: renamed from: p */
    public LayerDrawable f59682p;

    /* JADX INFO: renamed from: q */
    public C0385g f59683q;

    /* JADX INFO: renamed from: s */
    public boolean f59685s;

    /* JADX INFO: renamed from: t */
    public ValueAnimator f59686t;

    /* JADX INFO: renamed from: u */
    public final TimeInterpolator f59687u;

    /* JADX INFO: renamed from: v */
    public final int f59688v;

    /* JADX INFO: renamed from: w */
    public final int f59689w;

    /* JADX INFO: renamed from: b */
    public final Rect f59668b = new Rect();

    /* JADX INFO: renamed from: r */
    public boolean f59684r = false;

    /* JADX INFO: renamed from: x */
    public float f59690x = 0.0f;

    public C18464c(MaterialCardView materialCardView, AttributeSet attributeSet, int i10) {
        this.f59667a = materialCardView;
        C0385g c0385g = new C0385g(materialCardView.getContext(), attributeSet, i10, R.style.Widget_MaterialComponents_CardView);
        this.f59669c = c0385g;
        c0385g.m665k(materialCardView.getContext());
        c0385g.m670p();
        C0388j.a aVarM682g = c0385g.f1299a.f1313a.m682g();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C7477a.f25374h, i10, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            aVarM682g.m685c(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.f59670d = new C0385g();
        m24604h(aVarM682g.m684a());
        this.f59687u = C23338k.m29647d(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, C7829b.f26708a);
        this.f59688v = C23338k.m29646c(materialCardView.getContext(), R.attr.motionDurationShort2, C13449BR.negativeOptionDrawable);
        this.f59689w = C23338k.m29646c(materialCardView.getContext(), R.attr.motionDurationShort1, C13449BR.negativeOptionDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    public static float m24597b(C0382d c0382d, float f10) {
        if (c0382d instanceof C0387i) {
            return (float) ((1.0d - f59666y) * ((double) f10));
        }
        if (c0382d instanceof C0383e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public final float m24598a() {
        C0382d c0382d = this.f59679m.f1333a;
        C0385g c0385g = this.f59669c;
        return Math.max(Math.max(m24597b(c0382d, c0385g.m663i()), m24597b(this.f59679m.f1334b, c0385g.f1299a.f1313a.f1338f.mo650a(c0385g.m661g()))), Math.max(m24597b(this.f59679m.f1335c, c0385g.f1299a.f1313a.f1339g.mo650a(c0385g.m661g())), m24597b(this.f59679m.f1336d, c0385g.f1299a.f1313a.f1340h.mo650a(c0385g.m661g()))));
    }

    /* JADX INFO: renamed from: c */
    public final LayerDrawable m24599c() {
        if (this.f59681o == null) {
            this.f59683q = new C0385g(this.f59679m);
            this.f59681o = new RippleDrawable(this.f59677k, null, this.f59683q);
        }
        if (this.f59682p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f59681o, this.f59670d, this.f59676j});
            this.f59682p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f59682p;
    }

    /* JADX INFO: renamed from: d */
    public final C18463b m24600d(Drawable drawable) {
        int iCeil;
        int i10;
        MaterialCardView materialCardView = this.f59667a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (m24605i() ? m24598a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (m24605i() ? m24598a() : 0.0f));
            i10 = iCeil2;
        } else {
            iCeil = 0;
            i10 = 0;
        }
        return new C18463b(drawable, iCeil, i10, iCeil, i10);
    }

    /* JADX INFO: renamed from: e */
    public final void m24601e(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f59682p != null) {
            MaterialCardView materialCardView = this.f59667a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (m24605i() ? m24598a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (m24605i() ? m24598a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = this.f59673g;
            int i15 = (i14 & 8388613) == 8388613 ? ((i10 - this.f59671e) - this.f59672f) - iCeil2 : this.f59671e;
            int i16 = (i14 & 80) == 80 ? this.f59671e : ((i11 - this.f59671e) - this.f59672f) - iCeil;
            int i17 = (i14 & 8388613) == 8388613 ? this.f59671e : ((i10 - this.f59671e) - this.f59672f) - iCeil2;
            int i18 = (i14 & 80) == 80 ? ((i11 - this.f59671e) - this.f59672f) - iCeil : this.f59671e;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (materialCardView.getLayoutDirection() == 1) {
                i13 = i17;
                i12 = i15;
            } else {
                i12 = i17;
                i13 = i15;
            }
            this.f59682p.setLayerInset(2, i13, i18, i12, i16);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24602f(boolean z10, boolean z11) {
        Drawable drawable = this.f59676j;
        if (drawable != null) {
            if (!z11) {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f59690x = z10 ? 1.0f : 0.0f;
                return;
            }
            float f10 = z10 ? 1.0f : 0.0f;
            float f11 = z10 ? 1.0f - this.f59690x : this.f59690x;
            ValueAnimator valueAnimator = this.f59686t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f59686t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f59690x, f10);
            this.f59686t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ff.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    C18464c c18464c = this.f59665a;
                    c18464c.getClass();
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    c18464c.f59676j.setAlpha((int) (255.0f * fFloatValue));
                    c18464c.f59690x = fFloatValue;
                }
            });
            this.f59686t.setInterpolator(this.f59687u);
            this.f59686t.setDuration((long) ((z10 ? this.f59688v : this.f59689w) * f11));
            this.f59686t.start();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24603g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f59676j = drawableMutate;
            drawableMutate.setTintList(this.f59678l);
            m24602f(this.f59667a.f55945k, false);
        } else {
            this.f59676j = null;
        }
        LayerDrawable layerDrawable = this.f59682p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f59676j);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m24604h(C0388j c0388j) {
        this.f59679m = c0388j;
        C0385g c0385g = this.f59669c;
        c0385g.setShapeAppearanceModel(c0388j);
        c0385g.f1298Y = !c0385g.f1299a.f1313a.m681f(c0385g.m661g());
        C0385g c0385g2 = this.f59670d;
        if (c0385g2 != null) {
            c0385g2.setShapeAppearanceModel(c0388j);
        }
        C0385g c0385g3 = this.f59683q;
        if (c0385g3 != null) {
            c0385g3.setShapeAppearanceModel(c0388j);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m24605i() {
        MaterialCardView materialCardView = this.f59667a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        C0385g c0385g = this.f59669c;
        return c0385g.f1299a.f1313a.m681f(c0385g.m661g()) && materialCardView.getUseCompatPadding();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m24606j() {
        View view = this.f59667a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* JADX INFO: renamed from: k */
    public final void m24607k() {
        Drawable drawable = this.f59675i;
        Drawable drawableM24599c = m24606j() ? m24599c() : this.f59670d;
        this.f59675i = drawableM24599c;
        if (drawable != drawableM24599c) {
            MaterialCardView materialCardView = this.f59667a;
            if (materialCardView.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableM24599c);
            } else {
                materialCardView.setForeground(m24600d(drawableM24599c));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: l */
    public final void m24608l() {
        boolean z10;
        MaterialCardView materialCardView = this.f59667a;
        if (materialCardView.getPreventCornerOverlap()) {
            C0385g c0385g = this.f59669c;
            if (c0385g.f1299a.f1313a.m681f(c0385g.m661g())) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        float cardViewRadius = 0.0f;
        float fM24598a = (z10 || m24605i()) ? m24598a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f59666y) * ((double) materialCardView.getCardViewRadius()));
        }
        int i10 = (int) (fM24598a - cardViewRadius);
        Rect rect = this.f59668b;
        materialCardView.f30403c.set(rect.left + i10, rect.top + i10, rect.right + i10, rect.bottom + i10);
        CardView.f30400g.m1586q(materialCardView.f30405e);
    }

    /* JADX INFO: renamed from: m */
    public final void m24609m() {
        boolean z10 = this.f59684r;
        MaterialCardView materialCardView = this.f59667a;
        if (!z10) {
            materialCardView.setBackgroundInternal(m24600d(this.f59669c));
        }
        materialCardView.setForeground(m24600d(this.f59675i));
    }
}
