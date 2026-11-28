package com.apple.android.music.common;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/common/SystemBarsAwareViewModel;", "Landroidx/lifecycle/AndroidViewModel;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "liveStatusBarHeight", "Landroidx/lifecycle/MutableLiveData;", "", "getLiveStatusBarHeight", "()Landroidx/lifecycle/MutableLiveData;", "liveNavBarHeight", "getLiveNavBarHeight", "liveNavTabsHeight", "getLiveNavTabsHeight", "liveMiniPlayerHeight", "getLiveMiniPlayerHeight", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class SystemBarsAwareViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<Integer> liveMiniPlayerHeight;
    private final MutableLiveData<Integer> liveNavBarHeight;
    private final MutableLiveData<Integer> liveNavTabsHeight;
    private final MutableLiveData<Integer> liveStatusBarHeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarsAwareViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.liveStatusBarHeight = new MutableLiveData<>();
        this.liveNavBarHeight = new MutableLiveData<>();
        this.liveNavTabsHeight = new MutableLiveData<>();
        this.liveMiniPlayerHeight = new MutableLiveData<>(0);
    }

    public final MutableLiveData<Integer> getLiveMiniPlayerHeight() {
        return this.liveMiniPlayerHeight;
    }

    public final MutableLiveData<Integer> getLiveNavBarHeight() {
        return this.liveNavBarHeight;
    }

    public final MutableLiveData<Integer> getLiveNavTabsHeight() {
        return this.liveNavTabsHeight;
    }

    public final MutableLiveData<Integer> getLiveStatusBarHeight() {
        return this.liveStatusBarHeight;
    }
}
