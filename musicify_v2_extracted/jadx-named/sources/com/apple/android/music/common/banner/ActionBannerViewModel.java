package com.apple.android.music.common.banner;

import ai.C8535l;
import ai.InterfaceC8534k;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4746e;
import p343Q7.C4747f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\t¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "LQ7/e;", "getActionBannerLiveResult", "()Landroidx/lifecycle/H;", "banner", "", "postActionBanner", "(LQ7/e;)V", "dismissBanner", "()V", "", "isVisible", "notifySortBubbleTipVisible", "(Z)V", "Landroidx/lifecycle/MutableLiveData;", "actionBannerResult$delegate", "Lai/k;", "getActionBannerResult", "()Landroidx/lifecycle/MutableLiveData;", "actionBannerResult", "sortBubbleTipVisibilityLiveData", "Landroidx/lifecycle/MutableLiveData;", "getSortBubbleTipVisibilityLiveResult", "sortBubbleTipVisibilityLiveResult", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ActionBannerViewModel extends AndroidViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: actionBannerResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k actionBannerResult;
    private final MutableLiveData<Boolean> sortBubbleTipVisibilityLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBannerViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.actionBannerResult = C8535l.m11031b(new C4747f(0));
        this.sortBubbleTipVisibilityLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData actionBannerResult_delegate$lambda$0() {
        return new MutableLiveData();
    }

    private final MutableLiveData<C4746e> getActionBannerResult() {
        return (MutableLiveData) this.actionBannerResult.getValue();
    }

    public final void dismissBanner() {
        ExtensionsKt.m19318x(getActionBannerResult(), null);
    }

    public final AbstractC9138H<C4746e> getActionBannerLiveResult() {
        return getActionBannerResult();
    }

    public final AbstractC9138H<Boolean> getSortBubbleTipVisibilityLiveResult() {
        return this.sortBubbleTipVisibilityLiveData;
    }

    public final void notifySortBubbleTipVisible(boolean isVisible) {
        ExtensionsKt.m19318x(this.sortBubbleTipVisibilityLiveData, Boolean.valueOf(isVisible));
    }

    public final void postActionBanner(C4746e banner) {
        C19981l.m26525g(banner, "banner");
        ExtensionsKt.m19318x(getActionBannerResult(), banner);
    }
}
