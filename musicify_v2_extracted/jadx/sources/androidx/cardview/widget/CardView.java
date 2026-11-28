package androidx.cardview.widget;

import E.b;
import E.c;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f29962f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final E.a f29963g = new E.a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f29966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f29967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f29968e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f29969a;

        public a() {
        }

        public final void a(int i10, int i11, int i12, int i13) {
            CardView cardView = CardView.this;
            cardView.f29967d.set(i10, i11, i12, i13);
            Rect rect = cardView.f29966c;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }
    }

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((c) this.f29968e.f29969a).f3003h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f29966c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f29966c.left;
    }

    public int getContentPaddingRight() {
        return this.f29966c.right;
    }

    public int getContentPaddingTop() {
        return this.f29966c.top;
    }

    public float getMaxCardElevation() {
        return ((c) this.f29968e.f29969a).f3000e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f29965b;
    }

    public float getRadius() {
        return ((c) this.f29968e.f29969a).f2996a;
    }

    public boolean getUseCompatPadding() {
        return this.f29964a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        c cVarF = E.a.f(this.f29968e);
        if (colorStateList == null) {
            cVarF.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        cVarF.f3003h = colorStateList;
        cVarF.f2997b.setColor(colorStateList.getColorForState(cVarF.getState(), cVarF.f3003h.getDefaultColor()));
        cVarF.invalidateSelf();
    }

    public void setCardElevation(float f10) {
        CardView.this.setElevation(f10);
    }

    public void setMaxCardElevation(float f10) {
        f29963g.j(this.f29968e, f10);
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
        if (z10 != this.f29965b) {
            this.f29965b = z10;
            E.a aVar = f29963g;
            a aVar2 = this.f29968e;
            aVar.j(aVar2, ((c) aVar2.f29969a).f3000e);
        }
    }

    public void setRadius(float f10) {
        c cVar = (c) this.f29968e.f29969a;
        if (f10 == cVar.f2996a) {
            return;
        }
        cVar.f2996a = f10;
        cVar.b(null);
        cVar.invalidateSelf();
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
        if (this.f29964a != z10) {
            this.f29964a = z10;
            E.a aVar = f29963g;
            a aVar2 = this.f29968e;
            aVar.j(aVar2, ((c) aVar2.f29969a).f3000e);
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
        this.f29966c = rect;
        this.f29967d = new Rect();
        a aVar = new a();
        this.f29968e = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D.a.f2458a, i10, com.apple.android.music.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f29962f);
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
        this.f29964a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f29965b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        E.a aVar2 = f29963g;
        c cVar = new c(colorStateListValueOf, dimension);
        aVar.f29969a = cVar;
        setBackgroundDrawable(cVar);
        setClipToOutline(true);
        setElevation(dimension2);
        aVar2.j(aVar, dimension3);
    }

    public void setCardBackgroundColor(int i10) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i10);
        c cVarF = E.a.f(this.f29968e);
        if (colorStateListValueOf == null) {
            cVarF.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        cVarF.f3003h = colorStateListValueOf;
        cVarF.f2997b.setColor(colorStateListValueOf.getColorForState(cVarF.getState(), cVarF.f3003h.getDefaultColor()));
        cVarF.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }
}
