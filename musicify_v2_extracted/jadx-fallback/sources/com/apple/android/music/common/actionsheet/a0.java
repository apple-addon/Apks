package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0 implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f40915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40917d;

    public /* synthetic */ a0(int r1, java.io.Serializable r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f40914a = r1
            r0.f40915b = r2
            r0.f40916c = r3
            r0.f40917d = r4
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r13, java.lang.Object r14, int r15) {
            r12 = this;
            int r0 = r12.f40914a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            r4 = r13
            q7.c r4 = (p337q7.c) r4
            r5 = r14
            q7.a r5 = (p337q7.a) r5
            java.io.Serializable r13 = r12.f40915b
            r1 = r13
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            java.lang.Object r13 = r12.f40916c
            r2 = r13
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r2
            java.lang.Object r12 = r12.f40917d
            r3 = r12
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            r6 = r15
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.h(r1, r2, r3, r4, r5, r6)
            return
        L1f:
            r6 = r15
            r9 = r13
            com.apple.android.music.s0 r9 = (com.apple.android.music.C4061s0) r9
            r10 = r14
            com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
            java.io.Serializable r13 = r12.f40915b
            com.apple.android.music.common.actionsheet.d0$a r13 = (com.apple.android.music.common.actionsheet.d0.a) r13
            java.lang.Object r14 = r12.f40916c
            r7 = r14
            com.apple.android.music.playback.SleepTimer r7 = (com.apple.android.music.playback.SleepTimer) r7
            java.lang.Object r12 = r12.f40917d
            r8 = r12
            com.apple.android.music.common.actionsheet.SleepTimerEpoxyController r8 = (com.apple.android.music.common.actionsheet.SleepTimerEpoxyController) r8
            r11 = r6
            r6 = r13
            com.apple.android.music.common.actionsheet.SleepTimerEpoxyController.a(r6, r7, r8, r9, r10, r11)
            return
    }
}
