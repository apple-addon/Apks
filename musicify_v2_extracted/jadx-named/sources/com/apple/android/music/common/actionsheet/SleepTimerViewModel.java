package com.apple.android.music.common.actionsheet;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "event", "postEvent", "(I)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "container", "getContainer", "setContainer", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "eventsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getEventsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "setEventsLiveData", "(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SleepTimerViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final int CLOSE_DIALOG = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private MediaEntity container;
    private MediaEntity entity;
    private SingleLiveEventObservable<Integer> eventsLiveData = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.SleepTimerViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    public final MediaEntity getContainer() {
        return this.container;
    }

    public final MediaEntity getEntity() {
        return this.entity;
    }

    public final SingleLiveEventObservable<Integer> getEventsLiveData() {
        return this.eventsLiveData;
    }

    public final void parseArguments(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("mediaentity_item") : null;
        this.entity = serializable instanceof MediaEntity ? (MediaEntity) serializable : null;
        Serializable serializable2 = bundle != null ? bundle.getSerializable("mediaentity_container") : null;
        this.container = serializable2 instanceof MediaEntity ? (MediaEntity) serializable2 : null;
    }

    public final void postEvent(int event) {
        this.eventsLiveData.postEvent(Integer.valueOf(event));
    }

    public final void setContainer(MediaEntity mediaEntity) {
        this.container = mediaEntity;
    }

    public final void setEntity(MediaEntity mediaEntity) {
        this.entity = mediaEntity;
    }

    public final void setEventsLiveData(SingleLiveEventObservable<Integer> singleLiveEventObservable) {
        C19981l.m26525g(singleLiveEventObservable, "<set-?>");
        this.eventsLiveData = singleLiveEventObservable;
    }
}
