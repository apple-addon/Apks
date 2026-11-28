package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/BelowAppBarBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BelowAppBarBehavior extends CoordinatorLayout.AbstractC8844c<View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BelowAppBarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C19981l.m26525g(context, "context");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: g */
    public final boolean mo11614g(CoordinatorLayout parent, View view, View view2) {
        C19981l.m26525g(parent, "parent");
        return view2 instanceof AppBarLayout;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: i */
    public final boolean mo11616i(CoordinatorLayout parent, View view, View dependency) {
        C19981l.m26525g(parent, "parent");
        C19981l.m26525g(dependency, "dependency");
        float y10 = dependency.getY() + dependency.getHeight();
        ViewGroup.LayoutParams layoutParams = dependency.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        view.setTranslationY(y10 + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
        return true;
    }
}
