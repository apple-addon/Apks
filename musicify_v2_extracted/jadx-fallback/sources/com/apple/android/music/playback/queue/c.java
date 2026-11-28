package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45796b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f45795a = r2
            r0.f45796b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f45795a
            java.lang.Object r1 = r1.f45796b
            switch(r0) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            com.google.firebase.messaging.FirebaseMessaging r1 = (com.google.firebase.messaging.FirebaseMessaging) r1
            com.google.firebase.messaging.FirebaseMessaging.c(r1)
            return
        Ld:
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r1 = (com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.i(r1)
            return
    }
}
