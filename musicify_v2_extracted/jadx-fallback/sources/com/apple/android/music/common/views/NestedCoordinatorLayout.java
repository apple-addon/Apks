package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/common/views/NestedCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enabled", "", "setNestedScrollingEnabled", "(Z)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NestedCoordinatorLayout extends androidx.coordinatorlayout.widget.CoordinatorLayout implements p468x2.InterfaceC6768l {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p468x2.C6769m f42409d0;

    public NestedCoordinatorLayout(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            x2.m r2 = new x2.m
            r2.<init>(r1)
            r1.f42409d0 = r2
            r2 = 1
            r1.setNestedScrollingEnabled(r2)
            return
    }

    public NestedCoordinatorLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            x2.m r2 = new x2.m
            r2.<init>(r1)
            r1.f42409d0 = r2
            r2 = 1
            r1.setNestedScrollingEnabled(r2)
            return
    }

    public NestedCoordinatorLayout(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            x2.m r2 = new x2.m
            r2.<init>(r1)
            r1.f42409d0 = r2
            r2 = 1
            r1.setNestedScrollingEnabled(r2)
            return
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float r1, float r2, boolean r3) {
            r0 = this;
            x2.m r0 = r0.f42409d0
            boolean r0 = r0.a(r1, r2, r3)
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float r1, float r2) {
            r0 = this;
            x2.m r0 = r0.f42409d0
            boolean r0 = r0.b(r1, r2)
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10) {
            r6 = this;
            r3 = 0
            x2.m r0 = r6.f42409d0
            r1 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            boolean r6 = r0.c(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int r9, int r10, int r11, int r12, int[] r13) {
            r8 = this;
            r6 = 0
            r7 = 0
            x2.m r0 = r8.f42409d0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            boolean r8 = r0.d(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
            r1 = this;
            r0 = 0
            x2.m r1 = r1.f42409d0
            boolean r1 = r1.f(r0)
            return r1
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
            r0 = this;
            x2.m r0 = r0.f42409d0
            boolean r0 = r0.f82875d
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p468x2.InterfaceC6770n
    public final void j(android.view.View r2, int r3) {
            r1 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r2, r0)
            super.j(r2, r3)
            x2.m r1 = r1.f42409d0
            r1.i(r3)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p468x2.InterfaceC6770n
    public final void k(android.view.View r8, int r9, int r10, int[] r11, int r12) {
            r7 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "consumed"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 0
            int[] r5 = new int[]{r0, r0}
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            super.k(r2, r3, r4, r5, r6)
            r8 = r3
            r9 = r4
            r10 = r6
            x2.m r7 = r1.f42409d0
            r12 = 0
            r7.c(r8, r9, r10, r11, r12)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p468x2.InterfaceC6771o
    public final void m(android.view.View r2, int r3, int r4, int r5, int r6, int r7, int[] r8) {
            r1 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "consumed"
            kotlin.jvm.internal.l.g(r8, r0)
            super.m(r2, r3, r4, r5, r6, r7, r8)
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = 0
            x2.m r1 = r1.f42409d0
            r1.d(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p468x2.InterfaceC6770n
    public final void n(android.view.View r9, int r10, int r11, int r12, int r13, int r14) {
            r8 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r9, r0)
            super.n(r9, r10, r11, r12, r13, r14)
            r7 = 0
            x2.m r0 = r8.f42409d0
            r5 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r14
            r0.d(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, p468x2.InterfaceC6770n
    public final boolean o(android.view.View r2, android.view.View r3, int r4, int r5) {
            r1 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r2 = super.o(r2, r3, r4, r5)
            x2.m r1 = r1.f42409d0
            boolean r1 = r1.h(r4, r5)
            if (r1 != 0) goto L1b
            if (r2 == 0) goto L19
            goto L1b
        L19:
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(android.view.View r2, float r3, float r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onNestedFling(r2, r3, r4, r5)
            x2.m r1 = r1.f42409d0
            boolean r1 = r1.a(r3, r4, r5)
            if (r1 != 0) goto L12
            r1 = 0
            return r1
        L12:
            r1 = 1
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(android.view.View r2, float r3, float r4) {
            r1 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = super.onNestedPreFling(r2, r3, r4)
            x2.m r1 = r1.f42409d0
            boolean r1 = r1.b(r3, r4)
            if (r1 != 0) goto L16
            if (r2 == 0) goto L14
            goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(android.view.View r8, int r9, int r10, int[] r11) {
            r7 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "consumed"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 0
            int[] r5 = new int[]{r0, r0}
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r1.k(r2, r3, r4, r5, r6)
            r7 = 0
            r1.dispatchNestedPreScroll(r3, r4, r11, r7)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(android.view.View r9, int r10, int r11, int r12, int r13) {
            r8 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r9, r0)
            r7 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.n(r2, r3, r4, r5, r6, r7)
            r9 = r3
            r10 = r4
            r11 = r5
            r12 = r6
            r13 = 0
            r8.dispatchNestedScroll(r9, r10, r11, r12, r13)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            boolean r2 = r1.o(r2, r3, r4, r0)
            boolean r1 = r1.startNestedScroll(r4)
            if (r1 != 0) goto L19
            if (r2 == 0) goto L18
            goto L19
        L18:
            return r0
        L19:
            r1 = 1
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.j(r2, r0)
            r1.stopNestedScroll()
            return
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r1) {
            r0 = this;
            x2.m r0 = r0.f42409d0
            r0.g(r1)
            return
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int r2) {
            r1 = this;
            r0 = 0
            x2.m r1 = r1.f42409d0
            boolean r1 = r1.h(r2, r0)
            return r1
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
            r1 = this;
            r0 = 0
            x2.m r1 = r1.f42409d0
            r1.i(r0)
            return
    }
}
