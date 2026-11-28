package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p943x2.C24891m;
import p943x2.InterfaceC24890l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/common/views/NestedCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enabled", "", "setNestedScrollingEnabled", "(Z)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NestedCoordinatorLayout extends CoordinatorLayout implements InterfaceC24890l {

    /* JADX INFO: renamed from: d0 */
    public final C24891m f43609d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedCoordinatorLayout(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f43609d0 = new C24891m(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f43609d0.m31038a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f43609d0.m31039b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f43609d0.m31040c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f43609d0.m31041d(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f43609d0.m31043f(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f43609d0.f84724d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: j */
    public final void mo7162j(View target, int i10) {
        C19981l.m26525g(target, "target");
        super.mo7162j(target, i10);
        this.f43609d0.m31046i(i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: k */
    public final void mo7163k(View target, int i10, int i11, int[] consumed, int i12) {
        C19981l.m26525g(target, "target");
        C19981l.m26525g(consumed, "consumed");
        super.mo7163k(target, i10, i11, new int[]{0, 0}, i12);
        this.f43609d0.m31040c(i10, i11, i12, consumed, null);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p943x2.InterfaceC24893o
    /* JADX INFO: renamed from: m */
    public final void mo7164m(View target, int i10, int i11, int i12, int i13, int i14, int[] consumed) {
        C19981l.m26525g(target, "target");
        C19981l.m26525g(consumed, "consumed");
        super.mo7164m(target, i10, i11, i12, i13, i14, consumed);
        this.f43609d0.m31041d(i10, i11, i12, i13, null, i14, consumed);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: n */
    public final void mo7165n(View target, int i10, int i11, int i12, int i13, int i14) {
        C19981l.m26525g(target, "target");
        super.mo7165n(target, i10, i11, i12, i13, i14);
        this.f43609d0.m31041d(i10, i11, i12, i13, null, i14, null);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: o */
    public final boolean mo7166o(View child, View target, int i10, int i11) {
        C19981l.m26525g(child, "child");
        C19981l.m26525g(target, "target");
        return this.f43609d0.m31045h(i10, i11) || super.mo7166o(child, target, i10, i11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View target, float f10, float f11, boolean z10) {
        C19981l.m26525g(target, "target");
        super.onNestedFling(target, f10, f11, z10);
        return this.f43609d0.m31038a(f10, f11, z10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View target, float f10, float f11) {
        C19981l.m26525g(target, "target");
        return this.f43609d0.m31039b(f10, f11) || super.onNestedPreFling(target, f10, f11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View target, int i10, int i11, int[] consumed) {
        C19981l.m26525g(target, "target");
        C19981l.m26525g(consumed, "consumed");
        mo7163k(target, i10, i11, new int[]{0, 0}, 0);
        dispatchNestedPreScroll(i10, i11, consumed, null);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View target, int i10, int i11, int i12, int i13) {
        C19981l.m26525g(target, "target");
        mo7165n(target, i10, i11, i12, i13, 0);
        dispatchNestedScroll(i10, i11, i12, i13, null);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View child, View target, int i10) {
        C19981l.m26525g(child, "child");
        C19981l.m26525g(target, "target");
        return startNestedScroll(i10) || mo7166o(child, target, i10, 0);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View target) {
        C19981l.m26525g(target, "target");
        mo7162j(target, 0);
        stopNestedScroll();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean enabled) {
        this.f43609d0.m31044g(enabled);
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f43609d0.m31045h(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f43609d0.m31046i(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C19981l.m26525g(context, "context");
        this.f43609d0 = new C24891m(this);
        setNestedScrollingEnabled(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedCoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        this.f43609d0 = new C24891m(this);
        setNestedScrollingEnabled(true);
    }
}
