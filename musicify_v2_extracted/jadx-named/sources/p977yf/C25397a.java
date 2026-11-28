package p977yf;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.StateSet;
import p771n2.C20727a;

/* JADX INFO: renamed from: yf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25397a {

    /* JADX INFO: renamed from: a */
    public static final int[] f87156a = {R.attr.state_pressed};

    /* JADX INFO: renamed from: b */
    public static final int[] f87157b = {R.attr.state_focused};

    /* JADX INFO: renamed from: c */
    public static final int[] f87158c = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: d */
    public static final int[] f87159d = {R.attr.state_selected};

    /* JADX INFO: renamed from: a */
    public static ColorStateList m31411a(ColorStateList colorStateList) {
        int[] iArr = f87157b;
        return new ColorStateList(new int[][]{f87159d, iArr, StateSet.NOTHING}, new int[]{m31412b(colorStateList, f87158c), m31412b(colorStateList, iArr), m31412b(colorStateList, f87156a)});
    }

    /* JADX INFO: renamed from: b */
    public static int m31412b(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return C20727a.m27293i(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m31413c(ColorStateList colorStateList) {
        return colorStateList != null ? colorStateList : ColorStateList.valueOf(0);
    }
}
