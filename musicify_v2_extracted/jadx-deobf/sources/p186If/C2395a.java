package p186If;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p784o.C20925d;

/* JADX INFO: renamed from: If.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2395a {

    /* JADX INFO: renamed from: a */
    public static final int[] f7710a = {R.attr.theme, com.apple.android.music.R.attr.theme};

    /* JADX INFO: renamed from: b */
    public static final int[] f7711b = {com.apple.android.music.R.attr.materialThemeOverlay};

    /* JADX INFO: renamed from: a */
    public static Context m3770a(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7711b, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z10 = (context instanceof C20925d) && ((C20925d) context).f67909a == resourceId;
        if (resourceId == 0 || z10) {
            return context;
        }
        C20925d c20925d = new C20925d(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f7710a);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            c20925d.getTheme().applyStyle(resourceId2, true);
        }
        return c20925d;
    }
}
