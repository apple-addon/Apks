package com.apple.android.music.playback.queue;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45796b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f45795a = i10;
        this.f45796b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f45795a;
        Object obj = this.f45796b;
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
