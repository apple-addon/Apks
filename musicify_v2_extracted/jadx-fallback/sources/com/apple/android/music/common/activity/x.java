package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements p308oi.l<P9.d, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41335a;

    public x(com.apple.android.music.common.activity.BaseActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f41335a = r1
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(P9.d r2) {
            r1 = this;
            P9.d r2 = (P9.d) r2
            if (r2 != 0) goto L7
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L7:
            int r0 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            java.lang.Object r2 = r2.f15331b
            java.util.Objects.toString(r2)
            boolean r0 = r2 instanceof com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
            com.apple.android.music.common.activity.BaseActivity r1 = r1.f41335a
            if (r0 == 0) goto L1a
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2 = (com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent) r2
            r1.onEventMainThread(r2)
            goto L2d
        L1a:
            boolean r0 = r2 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
            if (r0 == 0) goto L24
            com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2 = (com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent) r2
            r1.onEventMainThread(r2)
            goto L2d
        L24:
            boolean r0 = r2 instanceof com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
            if (r0 == 0) goto L2d
            com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2 = (com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent) r2
            r1.onEventMainThread(r2)
        L2d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
