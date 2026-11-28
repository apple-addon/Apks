package com.apple.android.music.playback.queue;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: renamed from: com.apple.android.music.playback.queue.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC13570c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f47056b;

    public /* synthetic */ RunnableC13570c(Object obj, int i10) {
        this.f47055a = i10;
        this.f47056b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f47055a;
        Object obj = this.f47056b;
        switch (i10) {
            case 0:
                ((LibraryCollectionPlaybackQueueItemProvider) obj).lambda$prefetchRemainingCloudAlbumIds$3();
                break;
            default:
                ((FirebaseMessaging) obj).lambda$new$2();
                break;
        }
    }
}
