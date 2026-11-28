package com.apple.android.music.common.banner;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "LQ7/e;", "getActionBannerLiveResult", "()Landroidx/lifecycle/H;", "banner", "", "postActionBanner", "(LQ7/e;)V", "dismissBanner", "()V", "", "isVisible", "notifySortBubbleTipVisible", "(Z)V", "Landroidx/lifecycle/MutableLiveData;", "actionBannerResult$delegate", "Lai/k;", "getActionBannerResult", "()Landroidx/lifecycle/MutableLiveData;", "actionBannerResult", "sortBubbleTipVisibilityLiveData", "Landroidx/lifecycle/MutableLiveData;", "getSortBubbleTipVisibilityLiveResult", "sortBubbleTipVisibilityLiveResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionBannerViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final p020ai.k actionBannerResult$delegate;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> sortBubbleTipVisibilityLiveData;

    public ActionBannerViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            Q7.f r2 = new Q7.f
            r0 = 0
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.actionBannerResult$delegate = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.sortBubbleTipVisibilityLiveData = r2
            return
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData a() {
            androidx.lifecycle.MutableLiveData r0 = actionBannerResult_delegate$lambda$0()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData actionBannerResult_delegate$lambda$0() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<Q7.e> getActionBannerResult() {
            r0 = this;
            ai.k r0 = r0.actionBannerResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    public final void dismissBanner() {
            r1 = this;
            androidx.lifecycle.MutableLiveData r1 = r1.getActionBannerResult()
            r0 = 0
            com.apple.android.music.utils.ExtensionsKt.x(r1, r0)
            return
    }

    public final androidx.lifecycle.H<Q7.e> getActionBannerLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getActionBannerResult()
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getSortBubbleTipVisibilityLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.sortBubbleTipVisibilityLiveData
            return r0
    }

    public final void notifySortBubbleTipVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.sortBubbleTipVisibilityLiveData
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void postActionBanner(Q7.e r2) {
            r1 = this;
            java.lang.String r0 = "banner"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData r1 = r1.getActionBannerResult()
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }
}
