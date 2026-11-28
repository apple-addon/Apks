package p382S4;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: S4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5733b {
    /* JADX INFO: renamed from: a */
    public static final BottomSheetBehavior<?> m8293a(View view) {
        C19981l.m26525g(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C8847f) {
            CoordinatorLayout.AbstractC8844c abstractC8844c = ((CoordinatorLayout.C8847f) layoutParams).f30910a;
            if (abstractC8844c instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) abstractC8844c;
            }
            return null;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return m8293a((View) parent);
        }
        return null;
    }
}
