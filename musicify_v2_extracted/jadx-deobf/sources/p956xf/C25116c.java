package p956xf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import p041Bj.C0433a;
import p742l2.C20117a;
import p821q.C21695X;

/* JADX INFO: renamed from: xf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25116c {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m31232a(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListM26662b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListM26662b = C20117a.m26662b(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListM26662b;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m31233b(Context context, C21695X c21695x, int i10) {
        int resourceId;
        ColorStateList colorStateListM26662b;
        TypedArray typedArray = c21695x.f70481b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListM26662b = C20117a.m26662b(context, resourceId)) == null) ? c21695x.m28381a(i10) : colorStateListM26662b;
    }

    /* JADX INFO: renamed from: c */
    public static int m31234c(Context context, TypedArray typedArray, int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i10, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m31235d(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableM810f;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableM810f = C0433a.m810f(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableM810f;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m31236e(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }
}
