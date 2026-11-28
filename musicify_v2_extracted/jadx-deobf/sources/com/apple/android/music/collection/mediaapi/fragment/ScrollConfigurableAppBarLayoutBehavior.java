package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ScrollConfigurableAppBarLayoutBehavior;", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ScrollConfigurableAppBarLayoutBehavior extends AppBarLayout.Behavior {

    /* JADX INFO: renamed from: L */
    public boolean f40173L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollConfigurableAppBarLayoutBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C19981l.m26525g(context, "context");
        this.f40173L = true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: K */
    public final boolean mo11625u(CoordinatorLayout parent, AppBarLayout appBarLayout, View directTargetChild, View target, int i10, int i11) {
        C19981l.m26525g(parent, "parent");
        C19981l.m26525g(directTargetChild, "directTargetChild");
        C19981l.m26525g(target, "target");
        return this.f40173L;
    }

    @Override // p511Ye.AbstractC7986d, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: w */
    public final boolean mo10435w(CoordinatorLayout parent, View view, MotionEvent ev) {
        AppBarLayout child = (AppBarLayout) view;
        C19981l.m26525g(parent, "parent");
        C19981l.m26525g(child, "child");
        C19981l.m26525g(ev, "ev");
        if (this.f40173L) {
            return super.mo10435w(parent, child, ev);
        }
        return false;
    }
}
