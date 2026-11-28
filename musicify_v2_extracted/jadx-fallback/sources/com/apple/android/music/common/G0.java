package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G0 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40458b;

    public /* synthetic */ G0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f40457a = r2
            r0.f40458b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f40458b
            int r2 = r2.f40457a
            switch(r2) {
                case 0: goto L25;
                default: goto L7;
            }
        L7:
            java.util.List r3 = (java.util.List) r3
            int r2 = com.apple.android.music.room.PaginatedPathRoomFragment.f48601j
            p7.a r2 = new p7.a
            kotlin.jvm.internal.l.d(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r1 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            java.lang.Object[] r3 = r3.toArray(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r3
            r1 = 0
            r2.<init>(r3, r1, r1)
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController r0 = (com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController) r0
            r0.updateViewController(r2)
            return
        L25:
            com.apple.android.music.common.T0 r3 = (com.apple.android.music.common.T0) r3
            int r2 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
            java.lang.String r2 = "result"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.common.SwipingAddDownloadStateButton r0 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r0
            boolean r2 = r0.isAttachedToWindow()
            if (r2 != 0) goto L37
            goto L48
        L37:
            T r2 = r3.f40704c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
            com.apple.android.music.common.U0 r3 = r3.f40702a
            if (r3 != r1) goto L48
            if (r2 == 0) goto L48
            r0.f40664a = r2
            r0.q(r2)
        L48:
            return
    }
}
