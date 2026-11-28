package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;", "Lcom/airbnb/epoxy/r;", "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "viewModel", "Landroid/content/Context;", "context", "<init>", "(Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;Landroid/content/Context;)V", "", "isSkipEntity", "()Z", "", "buildModels", "()V", "", "Lcom/apple/android/music/common/actionsheet/d0$a;", "options", "setData", "([Lcom/apple/android/music/common/actionsheet/d0$a;)V", "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "Landroid/content/Context;", "", "TAG", "Ljava/lang/String;", "sleepTimerOptions", "[Lcom/apple/android/music/common/actionsheet/d0$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SleepTimerEpoxyController extends com.airbnb.epoxy.r {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final android.content.Context context;
    private com.apple.android.music.common.actionsheet.d0.a[] sleepTimerOptions;
    private final com.apple.android.music.common.actionsheet.SleepTimerViewModel viewModel;

    public SleepTimerEpoxyController(com.apple.android.music.common.actionsheet.SleepTimerViewModel r2, android.content.Context r3) {
            r1 = this;
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.viewModel = r2
            r1.context = r3
            java.lang.String r2 = "SleepTimerEpoxyController"
            r1.TAG = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.actionsheet.d0.a r0, com.apple.android.music.playback.SleepTimer r1, com.apple.android.music.common.actionsheet.SleepTimerEpoxyController r2, com.apple.android.music.C4061s0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildModels$lambda$4$lambda$3$lambda$2(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.common.actionsheet.d0.a r0, com.apple.android.music.playback.SleepTimer r1, com.apple.android.music.common.actionsheet.SleepTimerEpoxyController r2, android.view.View r3) {
            buildModels$lambda$4$lambda$3$lambda$2$lambda$1(r0, r1, r2, r3)
            return
    }

    private static final void buildModels$lambda$4$lambda$3$lambda$2(com.apple.android.music.common.actionsheet.d0.a r0, com.apple.android.music.playback.SleepTimer r1, com.apple.android.music.common.actionsheet.SleepTimerEpoxyController r2, com.apple.android.music.C4061s0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            androidx.databinding.ViewDataBinding r3 = r4.f37500a
            android.view.View r3 = r3.f30564d
            com.apple.android.music.common.actionsheet.Z r4 = new com.apple.android.music.common.actionsheet.Z
            r4.<init>(r0, r1, r2)
            r3.setOnClickListener(r4)
            return
    }

    private static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(com.apple.android.music.common.actionsheet.d0.a r9, com.apple.android.music.playback.SleepTimer r10, com.apple.android.music.common.actionsheet.SleepTimerEpoxyController r11, android.view.View r12) {
            com.apple.android.music.common.actionsheet.d0$a r10 = r10.getCurrentlySelectedOption()
            if (r9 == r10) goto L16
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r10 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.getEntity()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r12 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r12.getContainer()
            r9.s(r10, r12)
            goto L18
        L16:
            java.lang.String r10 = r11.TAG
        L18:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r10 = r11.viewModel
            com.apple.android.music.common.actionsheet.SleepTimerViewModel$a r12 = com.apple.android.music.common.actionsheet.SleepTimerViewModel.Companion
            r12.getClass()
            int r12 = com.apple.android.music.common.actionsheet.SleepTimerViewModel.access$getCLOSE_DIALOG$cp()
            r10.postEvent(r12)
            android.content.Context r10 = r11.context
            N8.q r10 = com.apple.android.music.metrics.b.p(r10)
            java.lang.String r12 = "getMetricsProvider(...)"
            kotlin.jvm.internal.l.f(r10, r12)
            android.content.Context r0 = r11.context
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r11 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r11.getContainer()
            java.lang.String r3 = r9.p(r11)
            java.lang.String r7 = r10.getMetricPageContext()
            r5 = 0
            r6 = 0
            r4 = 0
            java.lang.String r8 = "sleepTimer"
            com.apple.android.music.metrics.b.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    private final boolean isSkipEntity() {
            r4 = this;
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r0 = r4.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getEntity()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L4e
            int r0 = r0.getContentType()
            r3 = 9
            if (r0 != r3) goto L4e
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r4 = r4.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getEntity()
            boolean r0 = r4 instanceof com.apple.android.music.mediaapi.models.RadioStation
            r3 = 0
            if (r0 == 0) goto L20
            com.apple.android.music.mediaapi.models.RadioStation r4 = (com.apple.android.music.mediaapi.models.RadioStation) r4
            goto L21
        L20:
            r4 = r3
        L21:
            if (r4 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r4.getAttributes()
        L27:
            if (r3 == 0) goto L6e
            r3.getStreamingRadioSubType()
            java.lang.String r4 = r3.getStreamingRadioSubType()
            if (r4 == 0) goto L3f
            java.lang.String r4 = "EPISODE"
            java.lang.String r0 = r3.getStreamingRadioSubType()
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L3f
            return r2
        L3f:
            java.lang.Integer r4 = r3.getTrackNumber()
            if (r4 != 0) goto L46
            goto L4d
        L46:
            int r4 = r4.intValue()
            r0 = -1
            if (r4 == r0) goto L6e
        L4d:
            return r2
        L4e:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r0 = r4.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getEntity()
            if (r0 == 0) goto L5d
            int r0 = r0.getContentType()
            if (r0 != r1) goto L5d
            goto L6d
        L5d:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r4 = r4.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getEntity()
            if (r4 == 0) goto L6e
            int r4 = r4.getContentType()
            r0 = 27
            if (r4 != r0) goto L6e
        L6d:
            return r2
        L6e:
            return r1
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
            r11 = this;
            r0 = 0
            r1 = 1
            com.apple.android.music.playback.SleepTimer$Companion r2 = com.apple.android.music.playback.SleepTimer.Companion
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.music.playback.SleepTimer r2 = r2.getInstance(r3)
            com.apple.android.music.t0 r3 = new com.apple.android.music.t0
            r3.<init>()
            java.lang.String r4 = "timerVal_title"
            r3.p(r4)
            android.content.Context r4 = r11.context
            r5 = 2132019745(0x7f140a21, float:1.9677834E38)
            java.lang.String r4 = r4.getString(r5)
            r3.t()
            r3.f50597k = r4
            r11.add(r3)
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getEntity()
            if (r3 == 0) goto L34
            r3.getTitle()
        L34:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getEntity()
            if (r3 == 0) goto L3f
            r3.getContentType()
        L3f:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getContainer()
            if (r3 == 0) goto L4a
            r3.getTitle()
        L4a:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getContainer()
            if (r3 == 0) goto L55
            r3.getContentType()
        L55:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getContainer()
            if (r3 == 0) goto L66
            int r3 = r3.getContentType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L67
        L66:
            r3 = 0
        L67:
            if (r3 == 0) goto L8a
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getContainer()
            if (r3 == 0) goto L79
            int r3 = r3.getContentType()
            r4 = 4
            if (r3 != r4) goto L79
            goto L88
        L79:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r3 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getContainer()
            if (r3 == 0) goto L8a
            int r3 = r3.getContentType()
            r4 = 3
            if (r3 != r4) goto L8a
        L88:
            r3 = r0
            goto L8b
        L8a:
            r3 = r1
        L8b:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r4 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getContainer()
            if (r4 == 0) goto L96
            r4.getContentType()
        L96:
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r4 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getEntity()
            if (r4 == 0) goto La1
            r4.getContentType()
        La1:
            boolean r4 = r11.isSkipEntity()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r5 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.getEntity()
            if (r5 == 0) goto Lb0
            r5.getContentType()
        Lb0:
            com.apple.android.music.common.actionsheet.d0$a[] r5 = r11.sleepTimerOptions
            if (r5 == 0) goto L106
            int r6 = r5.length
            r7 = r0
        Lb6:
            if (r7 >= r6) goto L106
            r8 = r5[r7]
            if (r3 == 0) goto Lc1
            com.apple.android.music.common.actionsheet.d0$a r9 = com.apple.android.music.common.actionsheet.d0.a.END_OF_CONTAINER
            if (r8 != r9) goto Lc1
            goto L104
        Lc1:
            if (r4 == 0) goto Lc8
            com.apple.android.music.common.actionsheet.d0$a r9 = com.apple.android.music.common.actionsheet.d0.a.END_OF_ITEM
            if (r8 != r9) goto Lc8
            goto L104
        Lc8:
            com.apple.android.music.s0 r9 = new com.apple.android.music.s0
            r9.<init>()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r10 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.getContainer()
            java.lang.String r10 = r8.r(r10)
            r9.t()
            r9.l = r10
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r10 = r11.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.getContainer()
            java.lang.String r10 = r8.r(r10)
            r9.p(r10)
            com.apple.android.music.common.actionsheet.d0$a r10 = r2.getCurrentlySelectedOption()
            if (r8 != r10) goto Lf1
            r10 = r1
            goto Lf2
        Lf1:
            r10 = r0
        Lf2:
            r9.t()
            r9.f48701x = r10
            com.apple.android.music.common.actionsheet.a0 r10 = new com.apple.android.music.common.actionsheet.a0
            r10.<init>(r0, r8, r2, r11)
            r9.t()
            r9.f48700k = r10
            r11.add(r9)
        L104:
            int r7 = r7 + r1
            goto Lb6
        L106:
            return
    }

    public final com.apple.android.music.common.actionsheet.SleepTimerViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r0 = r0.viewModel
            return r0
    }

    public final void setData(com.apple.android.music.common.actionsheet.d0.a[] r1) {
            r0 = this;
            r0.sleepTimerOptions = r1
            r0.requestModelBuild()
            return
    }
}
