package p821q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p041Bj.C0433a;
import p742l2.C20117a;
import p758m2.C20565g;

/* JADX INFO: renamed from: q.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21695X {

    /* JADX INFO: renamed from: a */
    public final Context f70480a;

    /* JADX INFO: renamed from: b */
    public final TypedArray f70481b;

    /* JADX INFO: renamed from: c */
    public TypedValue f70482c;

    public C21695X(Context context, TypedArray typedArray) {
        this.f70480a = context;
        this.f70481b = typedArray;
    }

    /* JADX INFO: renamed from: e */
    public static C21695X m28379e(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C21695X(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: f */
    public static C21695X m28380f(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        return new C21695X(context, context.obtainStyledAttributes(attributeSet, iArr, i10, 0));
    }

    /* JADX INFO: renamed from: a */
    public final ColorStateList m28381a(int i10) {
        int resourceId;
        ColorStateList colorStateListM26662b;
        TypedArray typedArray = this.f70481b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListM26662b = C20117a.m26662b(this.f70480a, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListM26662b;
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m28382b(int i10) {
        int resourceId;
        TypedArray typedArray = this.f70481b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) ? typedArray.getDrawable(i10) : C0433a.m810f(this.f70480a, resourceId);
    }

    /* JADX INFO: renamed from: c */
    public final Drawable m28383c(int i10) {
        int resourceId;
        Drawable drawableM28364c;
        if (!this.f70481b.hasValue(i10) || (resourceId = this.f70481b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        C21712j c21712jM28406a = C21712j.m28406a();
        Context context = this.f70480a;
        synchronized (c21712jM28406a) {
            drawableM28364c = c21712jM28406a.f70535a.m28364c(resourceId, context, true);
        }
        return drawableM28364c;
    }

    /* JADX INFO: renamed from: d */
    public final Typeface m28384d(int i10, int i11, C21727y.a aVar) {
        int resourceId = this.f70481b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f70482c == null) {
            this.f70482c = new TypedValue();
        }
        TypedValue typedValue = this.f70482c;
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        Context context = this.f70480a;
        if (context.isRestricted()) {
            return null;
        }
        return C20565g.m27113b(context, resourceId, typedValue, i11, aVar, true, false);
    }

    /* JADX INFO: renamed from: g */
    public final void m28385g() {
        this.f70481b.recycle();
    }
}
