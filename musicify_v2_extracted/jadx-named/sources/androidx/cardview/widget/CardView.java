package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import p065D.C0730a;
import p087E.C0911a;
import p087E.C0913c;
import p087E.InterfaceC0912b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public static final int[] f30399f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g */
    public static final C0911a f30400g = new C0911a(0);

    /* JADX INFO: renamed from: a */
    public boolean f30401a;

    /* JADX INFO: renamed from: b */
    public boolean f30402b;

    /* JADX INFO: renamed from: c */
    public final Rect f30403c;

    /* JADX INFO: renamed from: d */
    public final Rect f30404d;

    /* JADX INFO: renamed from: e */
    public final C8811a f30405e;

    /* JADX INFO: renamed from: androidx.cardview.widget.CardView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8811a implements InterfaceC0912b {

        /* JADX INFO: renamed from: a */
        public Drawable f30406a;

        public C8811a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m11444a(int i10, int i11, int i12, int i13) {
            CardView cardView = CardView.this;
            cardView.f30404d.set(i10, i11, i12, i13);
            Rect rect = cardView.f30403c;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }
    }

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C0913c) this.f30405e.f30406a).f3006h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f30403c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f30403c.left;
    }

    public int getContentPaddingRight() {
        return this.f30403c.right;
    }

    public int getContentPaddingTop() {
        return this.f30403c.top;
    }

    public float getMaxCardElevation() {
        return ((C0913c) this.f30405e.f30406a).f3003e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f30402b;
    }

    public float getRadius() {
        return ((C0913c) this.f30405e.f30406a).f2999a;
    }

    public boolean getUseCompatPadding() {
        return this.f30401a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C0913c c0913cM1574f = C0911a.m1574f(this.f30405e);
        if (colorStateList == null) {
            c0913cM1574f.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        c0913cM1574f.f3006h = colorStateList;
        c0913cM1574f.f3000b.setColor(colorStateList.getColorForState(c0913cM1574f.getState(), c0913cM1574f.f3006h.getDefaultColor()));
        c0913cM1574f.invalidateSelf();
    }

    public void setCardElevation(float f10) {
        CardView.this.setElevation(f10);
    }

    public void setMaxCardElevation(float f10) {
        f30400g.m1585j(this.f30405e, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        super.setMinimumWidth(i10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f30402b) {
            this.f30402b = z10;
            C0911a c0911a = f30400g;
            C8811a c8811a = this.f30405e;
            c0911a.m1585j(c8811a, ((C0913c) c8811a.f30406a).f3003e);
        }
    }

    public void setRadius(float f10) {
        C0913c c0913c = (C0913c) this.f30405e.f30406a;
        if (f10 == c0913c.f2999a) {
            return;
        }
        c0913c.f2999a = f10;
        c0913c.m1588b(null);
        c0913c.invalidateSelf();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setUseCompatPadding(boolean z10) {
        if (this.f30401a != z10) {
            this.f30401a = z10;
            C0911a c0911a = f30400g;
            C8811a c8811a = this.f30405e;
            c0911a.m1585j(c8811a, ((C0913c) c8811a.f30406a).f3003e);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i10) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f30403c = rect;
        this.f30404d = new Rect();
        C8811a c8811a = new C8811a();
        this.f30405e = c8811a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0730a.f2457a, i10, com.apple.android.music.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f30399f);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(com.apple.android.music.R.color.cardview_light_background);
            } else {
                color = getResources().getColor(com.apple.android.music.R.color.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f30401a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f30402b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        C0911a c0911a = f30400g;
        C0913c c0913c = new C0913c(colorStateListValueOf, dimension);
        c8811a.f30406a = c0913c;
        setBackgroundDrawable(c0913c);
        setClipToOutline(true);
        setElevation(dimension2);
        c0911a.m1585j(c8811a, dimension3);
    }

    public void setCardBackgroundColor(int i10) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i10);
        C0913c c0913cM1574f = C0911a.m1574f(this.f30405e);
        if (colorStateListValueOf == null) {
            c0913cM1574f.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        c0913cM1574f.f3006h = colorStateListValueOf;
        c0913cM1574f.f3000b.setColor(colorStateListValueOf.getColorForState(c0913cM1574f.getState(), c0913cM1574f.f3006h.getDefaultColor()));
        c0913cM1574f.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }
}
