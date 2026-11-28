package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import java.util.HashMap;
import java.util.WeakHashMap;
import p048C4.C0558f;
import p491Xe.C7835h;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: j */
    public HashMap f56840j;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* JADX INFO: renamed from: E */
    public final FabTransformationBehavior.C17702b mo22595E(Context context, boolean z10) {
        int i10 = z10 ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.C17702b c17702b = new FabTransformationBehavior.C17702b();
        c17702b.f56834a = C7835h.m10269b(context, i10);
        c17702b.f56835b = new C0558f(6);
        return c17702b;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: x */
    public final void mo22588x(View view, View view2, boolean z10, boolean z11) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                this.f56840j = new HashMap(childCount);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                boolean z12 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C8847f) && (((CoordinatorLayout.C8847f) childAt.getLayoutParams()).f30910a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z12) {
                    if (z10) {
                        this.f56840j.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                        childAt.setImportantForAccessibility(4);
                    } else {
                        HashMap map = this.f56840j;
                        if (map != null && map.containsKey(childAt)) {
                            int iIntValue = ((Integer) this.f56840j.get(childAt)).intValue();
                            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                            childAt.setImportantForAccessibility(iIntValue);
                        }
                    }
                }
            }
            if (!z10) {
                this.f56840j = null;
            }
        }
        super.mo22588x(view, view2, z10, z11);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
