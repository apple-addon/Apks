package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PinnedLayoutBehavior extends CoordinatorLayout.AbstractC8844c<LinearLayout> {

    /* JADX INFO: renamed from: a */
    public int f42029a;

    /* JADX INFO: renamed from: b */
    public boolean f42030b;

    public PinnedLayoutBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: g */
    public final boolean mo11614g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return ((LinearLayout) view).getVisibility() != 8 && (view2 instanceof RecyclerView) && view2.getId() == R.id.action_sheet_list;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: i */
    public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        LinearLayout linearLayout = (LinearLayout) view;
        RecyclerView recyclerView = (RecyclerView) view2;
        if (recyclerView.getChildCount() > 0) {
            int height = recyclerView.getChildAt(0).getHeight() + recyclerView.getTop();
            int top = linearLayout.getTop();
            if (height > top) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                linearLayout.setY(height);
                return true;
            }
            int i10 = this.f42029a;
            if (top > i10 && height <= i10) {
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                linearLayout.setY(height);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public final boolean mo10441m(CoordinatorLayout coordinatorLayout, View view, int i10) {
        LinearLayout linearLayout = (LinearLayout) view;
        if (linearLayout.getVisibility() == 8) {
            return false;
        }
        coordinatorLayout.m11605q(linearLayout, i10);
        int height = coordinatorLayout.getHeight() - linearLayout.getHeight();
        this.f42029a = height;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        linearLayout.setY(height);
        if (!this.f42030b) {
            RecyclerView recyclerView = (RecyclerView) coordinatorLayout.findViewById(R.id.action_sheet_list);
            int height2 = linearLayout.getHeight();
            Context context = recyclerView.getContext();
            int i11 = C15557f1.m19403g().heightPixels;
            int iM19405i = C15557f1.m19405i(context);
            int iM19400d = C15557f1.m19400d(context);
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC11626K(recyclerView, height2, (i11 - iM19405i) - iM19400d, iM19400d));
            coordinatorLayout.postOnAnimation(new RunnableC11627L(recyclerView, height2));
            this.f42030b = true;
        }
        return true;
    }

    public PinnedLayoutBehavior(Context context, AttributeSet attributeSet) {
    }
}
