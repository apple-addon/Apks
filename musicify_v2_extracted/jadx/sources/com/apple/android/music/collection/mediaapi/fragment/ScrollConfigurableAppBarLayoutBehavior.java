package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ScrollConfigurableAppBarLayoutBehavior;", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollConfigurableAppBarLayoutBehavior extends AppBarLayout.Behavior {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f38998L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollConfigurableAppBarLayoutBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.l.g(context, "context");
        this.f38998L = true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* JADX INFO: renamed from: K */
    public final boolean u(CoordinatorLayout parent, AppBarLayout appBarLayout, View directTargetChild, View target, int i10, int i11) {
        kotlin.jvm.internal.l.g(parent, "parent");
        kotlin.jvm.internal.l.g(directTargetChild, "directTargetChild");
        kotlin.jvm.internal.l.g(target, "target");
        return this.f38998L;
    }

    @Override // Ye.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(CoordinatorLayout parent, View view, MotionEvent ev) {
        AppBarLayout child = (AppBarLayout) view;
        kotlin.jvm.internal.l.g(parent, "parent");
        kotlin.jvm.internal.l.g(child, "child");
        kotlin.jvm.internal.l.g(ev, "ev");
        if (this.f38998L) {
            return super.w(parent, child, ev);
        }
        return false;
    }
}
