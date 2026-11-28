package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "event", "postEvent", "(I)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "container", "getContainer", "setContainer", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "eventsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getEventsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "setEventsLiveData", "(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SleepTimerViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private static final int CLOSE_DIALOG = 0;
    public static final com.apple.android.music.common.actionsheet.SleepTimerViewModel.a Companion = null;
    private com.apple.android.music.mediaapi.models.MediaEntity container;
    private com.apple.android.music.mediaapi.models.MediaEntity entity;
    private com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> eventsLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.common.actionsheet.SleepTimerViewModel$a r0 = new com.apple.android.music.common.actionsheet.SleepTimerViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel.Companion = r0
            return
    }

    public SleepTimerViewModel() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.eventsLiveData = r0
            return
    }

    public static final /* synthetic */ int access$getCLOSE_DIALOG$cp() {
            int r0 = com.apple.android.music.common.actionsheet.SleepTimerViewModel.CLOSE_DIALOG
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getContainer() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.container
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getEntity() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.entity
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> getEventsLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.eventsLiveData
            return r0
    }

    public final void parseArguments(android.os.Bundle r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto La
            java.lang.String r1 = "mediaentity_item"
            java.io.Serializable r1 = r4.getSerializable(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.MediaEntity
            if (r2 == 0) goto L12
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L13
        L12:
            r1 = r0
        L13:
            r3.entity = r1
            if (r4 == 0) goto L1e
            java.lang.String r1 = "mediaentity_container"
            java.io.Serializable r4 = r4.getSerializable(r1)
            goto L1f
        L1e:
            r4 = r0
        L1f:
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.MediaEntity
            if (r1 == 0) goto L26
            r0 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
        L26:
            r3.container = r0
            return
    }

    public final void postEvent(int r1) {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.eventsLiveData
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.postEvent(r1)
            return
    }

    public final void setContainer(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.container = r1
            return
    }

    public final void setEntity(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.entity = r1
            return
    }

    public final void setEventsLiveData(com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.eventsLiveData = r2
            return
    }
}
