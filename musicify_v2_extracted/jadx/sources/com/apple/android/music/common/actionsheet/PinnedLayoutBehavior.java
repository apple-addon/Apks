package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PinnedLayoutBehavior extends CoordinatorLayout.c<LinearLayout> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f40840b;

    public PinnedLayoutBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return ((LinearLayout) view).getVisibility() != 8 && (view2 instanceof RecyclerView) && view2.getId() == R.id.action_sheet_list;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        LinearLayout linearLayout = (LinearLayout) view;
        RecyclerView recyclerView = (RecyclerView) view2;
        if (recyclerView.getChildCount() > 0) {
            int height = recyclerView.getChildAt(0).getHeight() + recyclerView.getTop();
            int top = linearLayout.getTop();
            if (height > top) {
                WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                linearLayout.setY(height);
                return true;
            }
            int i10 = this.f40839a;
            if (top > i10 && height <= i10) {
                WeakHashMap<View, p468x2.Q> weakHashMap2 = p468x2.E.f82782a;
                linearLayout.setY(height);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10) {
        LinearLayout linearLayout = (LinearLayout) view;
        if (linearLayout.getVisibility() == 8) {
            return false;
        }
        coordinatorLayout.q(linearLayout, i10);
        int height = coordinatorLayout.getHeight() - linearLayout.getHeight();
        this.f40839a = height;
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        linearLayout.setY(height);
        if (!this.f40840b) {
            RecyclerView recyclerView = (RecyclerView) coordinatorLayout.findViewById(R.id.action_sheet_list);
            int height2 = linearLayout.getHeight();
            Context context = recyclerView.getContext();
            int i11 = f1.g().heightPixels;
            int i12 = f1.i(context);
            int iD = f1.d(context);
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new K(recyclerView, height2, (i11 - i12) - iD, iD));
            coordinatorLayout.postOnAnimation(new L(recyclerView, height2));
            this.f40840b = true;
        }
        return true;
    }

    public PinnedLayoutBehavior(Context context, AttributeSet attributeSet) {
    }
}
