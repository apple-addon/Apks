package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/common/SystemBarsAwareViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "liveStatusBarHeight", "Landroidx/lifecycle/MutableLiveData;", "", "getLiveStatusBarHeight", "()Landroidx/lifecycle/MutableLiveData;", "liveNavBarHeight", "getLiveNavBarHeight", "liveNavTabsHeight", "getLiveNavTabsHeight", "liveMiniPlayerHeight", "getLiveMiniPlayerHeight", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SystemBarsAwareViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveMiniPlayerHeight;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveNavBarHeight;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveNavTabsHeight;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> liveStatusBarHeight;

    public SystemBarsAwareViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.liveStatusBarHeight = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.liveNavBarHeight = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.liveNavTabsHeight = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0)
            r1.liveMiniPlayerHeight = r2
            return
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getLiveMiniPlayerHeight() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveMiniPlayerHeight
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getLiveNavBarHeight() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveNavBarHeight
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getLiveNavTabsHeight() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveNavTabsHeight
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getLiveStatusBarHeight() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.liveStatusBarHeight
            return r0
    }
}
