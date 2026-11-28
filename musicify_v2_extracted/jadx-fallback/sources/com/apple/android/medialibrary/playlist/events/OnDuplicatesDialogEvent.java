package com.apple.android.medialibrary.playlist.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class OnDuplicatesDialogEvent extends com.apple.android.medialibrary.playlist.events.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a f37807d;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(boolean r1);
    }

    public OnDuplicatesDialogEvent(int r2, int r3, com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a r4) {
            r1 = this;
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG
            r1.<init>(r0)
            r1.f37805b = r2
            r1.f37806c = r3
            r1.f37807d = r4
            return
    }
}
