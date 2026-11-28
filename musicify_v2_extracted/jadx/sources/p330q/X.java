package p330q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p235l2.a;
import p253m2.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f68786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f68787c;

    public X(Context context, TypedArray typedArray) {
        this.f68785a = context;
        this.f68786b = typedArray;
    }

    public static X e(Context context, AttributeSet attributeSet, int[] iArr) {
        return new X(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static X f(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        return new X(context, context.obtainStyledAttributes(attributeSet, iArr, i10, 0));
    }

    public final ColorStateList a(int i10) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = this.f68786b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListB = a.b(this.f68785a, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListB;
    }

    public final Drawable b(int i10) {
        int resourceId;
        TypedArray typedArray = this.f68786b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) ? typedArray.getDrawable(i10) : Bj.a.f(this.f68785a, resourceId);
    }

    public final Drawable c(int i10) {
        int resourceId;
        Drawable drawableC;
        if (!this.f68786b.hasValue(i10) || (resourceId = this.f68786b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        C5731j c5731jA = C5731j.a();
        Context context = this.f68785a;
        synchronized (c5731jA) {
            drawableC = c5731jA.f68840a.c(resourceId, context, true);
        }
        return drawableC;
    }

    public final Typeface d(int i10, int i11, C5745y.a aVar) {
        int resourceId = this.f68786b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f68787c == null) {
            this.f68787c = new TypedValue();
        }
        TypedValue typedValue = this.f68787c;
        ThreadLocal<TypedValue> threadLocal = g.f65057a;
        Context context = this.f68785a;
        if (context.isRestricted()) {
            return null;
        }
        return g.b(context, resourceId, typedValue, i11, aVar, true, false);
    }

    public final void g() {
        this.f68786b.recycle();
    }
}
