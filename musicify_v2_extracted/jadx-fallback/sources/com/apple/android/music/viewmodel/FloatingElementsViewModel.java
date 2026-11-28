package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b+\u0010'R\"\u0010-\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010#R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010'R\"\u00100\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010#R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010'R\"\u00103\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010#R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b5\u0010'R\"\u00106\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00150\u00150!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010#R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150$8\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010'R\"\u00109\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00190\u00190!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010#R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00190$8\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b;\u0010'¨\u0006<"}, d2 = {"Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "isVisible", "", "setPageTitleVisible", "(Z)V", "setTopGradientVisible", "setBottomGradientVisible", "", "getDefaultGradientBaseColor", "()I", "bgColor", "setContainerGradientsBaseColor", "(I)V", "setContainerTopGradientOverlayColor", "setContainerBottomGradientOverlayColor", "LBa/l0;", "colorScheme", "setFloatingElementColorScheme", "(LBa/l0;)V", "Lcom/apple/android/music/viewmodel/h;", "appearance", "setSystemBarAppearance", "(Lcom/apple/android/music/viewmodel/h;)V", "Lm7/c;", "scheme", "propagate", "(Lm7/c;)V", "Landroidx/lifecycle/MutableLiveData;", "livePageTitleVisible", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "isPageTitleVisible", "Landroidx/lifecycle/H;", "()Landroidx/lifecycle/H;", "liveTopGradientVisible", "isTopGradientVisible", "liveBottomGradientVisible", "isBottomGradientVisible", "kotlin.jvm.PlatformType", "liveContainerGradientsBaseColor", "containerGradientsBaseColor", "getContainerGradientsBaseColor", "liveContainerTopGradientOverlayColor", "containerTopGradientOverlayColor", "getContainerTopGradientOverlayColor", "liveContainerBottomGradientOverlayColor", "containerBottomGradientOverlayColor", "getContainerBottomGradientOverlayColor", "liveFloatingElementColorScheme", "floatingElementColorScheme", "getFloatingElementColorScheme", "liveSystemBarAppearance", "systemBarAppearance", "getSystemBarAppearance", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatingElementsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.H<java.lang.Integer> containerBottomGradientOverlayColor;
    private final androidx.lifecycle.H<java.lang.Integer> containerGradientsBaseColor;
    private final androidx.lifecycle.H<java.lang.Integer> containerTopGradientOverlayColor;
    private final androidx.lifecycle.H<Ba.l0> floatingElementColorScheme;
    private final androidx.lifecycle.H<java.lang.Boolean> isBottomGradientVisible;
    private final androidx.lifecycle.H<java.lang.Boolean> isPageTitleVisible;
    private final androidx.lifecycle.H<java.lang.Boolean> isTopGradientVisible;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> liveBottomGradientVisible;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveContainerBottomGradientOverlayColor;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveContainerGradientsBaseColor;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveContainerTopGradientOverlayColor;
    private final androidx.lifecycle.MutableLiveData<Ba.l0> liveFloatingElementColorScheme;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> livePageTitleVisible;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.viewmodel.h> liveSystemBarAppearance;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> liveTopGradientVisible;
    private final androidx.lifecycle.H<com.apple.android.music.viewmodel.h> systemBarAppearance;

    public FloatingElementsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.livePageTitleVisible = r2
            r1.isPageTitleVisible = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.<init>(r0)
            r1.liveTopGradientVisible = r2
            r1.isTopGradientVisible = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>(r0)
            r1.liveBottomGradientVisible = r2
            r1.isBottomGradientVisible = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            int r0 = r1.getDefaultGradientBaseColor()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0)
            r1.liveContainerGradientsBaseColor = r2
            r1.containerGradientsBaseColor = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0)
            r1.liveContainerTopGradientOverlayColor = r2
            r1.containerTopGradientOverlayColor = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>(r0)
            r1.liveContainerBottomGradientOverlayColor = r2
            r1.containerBottomGradientOverlayColor = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            Ba.l0 r0 = Ba.l0.f1160c
            r2.<init>(r0)
            r1.liveFloatingElementColorScheme = r2
            r1.floatingElementColorScheme = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.viewmodel.h r0 = com.apple.android.music.viewmodel.h.AUTO
            r2.<init>(r0)
            r1.liveSystemBarAppearance = r2
            r1.systemBarAppearance = r2
            return
    }

    public static /* synthetic */ int a(p258m7.c r0) {
            int r0 = propagate$lambda$0(r0)
            return r0
    }

    private static final int propagate$lambda$0(p258m7.c r0) {
            int r0 = r0.b()
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Integer> getContainerBottomGradientOverlayColor() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r0.containerBottomGradientOverlayColor
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Integer> getContainerGradientsBaseColor() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r0.containerGradientsBaseColor
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Integer> getContainerTopGradientOverlayColor() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r0.containerTopGradientOverlayColor
            return r0
    }

    public final int getDefaultGradientBaseColor() {
            r1 = this;
            android.content.Context r1 = com.apple.android.music.U.a()
            r0 = 2131099697(0x7f060031, float:1.7811755E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    public final androidx.lifecycle.H<Ba.l0> getFloatingElementColorScheme() {
            r0 = this;
            androidx.lifecycle.H<Ba.l0> r0 = r0.floatingElementColorScheme
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.viewmodel.h> getSystemBarAppearance() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.viewmodel.h> r0 = r0.systemBarAppearance
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> isBottomGradientVisible() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.isBottomGradientVisible
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> isPageTitleVisible() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.isPageTitleVisible
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> isTopGradientVisible() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.isTopGradientVisible
            return r0
    }

    public final void propagate(p258m7.c r5) {
            r4 = this;
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.b()
            r4.setContainerGradientsBaseColor(r0)
            Ba.l0 r0 = new Ba.l0
            boolean r1 = r5.d()
            I.A0 r2 = new I.A0
            r3 = 13
            r2.<init>(r5, r3)
            r0.<init>(r2, r1)
            r4.setFloatingElementColorScheme(r0)
            boolean r5 = r5.d()
            if (r5 == 0) goto L28
            com.apple.android.music.viewmodel.h r5 = com.apple.android.music.viewmodel.h.DARK
            goto L2a
        L28:
            com.apple.android.music.viewmodel.h r5 = com.apple.android.music.viewmodel.h.LIGHT
        L2a:
            r4.setSystemBarAppearance(r5)
            return
    }

    public final void setBottomGradientVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.liveBottomGradientVisible
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setContainerBottomGradientOverlayColor(int r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveContainerBottomGradientOverlayColor
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setContainerGradientsBaseColor(int r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveContainerGradientsBaseColor
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setContainerTopGradientOverlayColor(int r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveContainerTopGradientOverlayColor
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setFloatingElementColorScheme(Ba.l0 r2) {
            r1 = this;
            java.lang.String r0 = "colorScheme"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<Ba.l0> r1 = r1.liveFloatingElementColorScheme
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }

    public final void setPageTitleVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.livePageTitleVisible
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setSystemBarAppearance(com.apple.android.music.viewmodel.h r2) {
            r1 = this;
            java.lang.String r0 = "appearance"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.viewmodel.h> r1 = r1.liveSystemBarAppearance
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }

    public final void setTopGradientVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.liveTopGradientVisible
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }
}
