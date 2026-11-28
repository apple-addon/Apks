package T0;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: T0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2343k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f20718a = new int[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Rect f20719b = new Rect();

    public static final U0.d a(View view, View view2) {
        int[] iArr = f20718a;
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view2.getLocationInWindow(iArr);
        int i12 = iArr[0];
        float f10 = i11 - iArr[1];
        Rect rect = f20719b;
        view.getFocusedRect(rect);
        float f11 = (i10 - i12) + rect.left;
        return new U0.d(f11, rect.top + f10, rect.width() + f11, f10 + rect.top + rect.height());
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof androidx.compose.ui.platform.a) {
            return ((androidx.compose.ui.platform.a) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i10) {
        if (i10 == 5) {
            return 33;
        }
        if (i10 == 6) {
            return 130;
        }
        if (i10 == 3) {
            return 17;
        }
        if (i10 == 4) {
            return 66;
        }
        if (i10 == 1) {
            return 2;
        }
        return i10 == 2 ? 1 : null;
    }

    public static final C2339g d(int i10) {
        if (i10 == 1) {
            return new C2339g(2);
        }
        if (i10 == 2) {
            return new C2339g(1);
        }
        if (i10 == 17) {
            return new C2339g(3);
        }
        if (i10 == 33) {
            return new C2339g(5);
        }
        if (i10 == 66) {
            return new C2339g(4);
        }
        if (i10 != 130) {
            return null;
        }
        return new C2339g(6);
    }
}
