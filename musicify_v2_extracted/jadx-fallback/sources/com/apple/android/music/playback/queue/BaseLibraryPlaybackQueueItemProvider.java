package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;", "Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;", "<init>", "()V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "waitForMediaLibraryToBeInstantiated", "waitForMediaLibraryToBeInitialized", "", "isSubscribedAndLoggedIn", "()Z", "waitForMediaLibraryToBeAvailable", "deleteCache", "release", "(Z)V", "waitForQueryResults", "LAh/b;", "libraryCreationDisposable", "LAh/b;", "stateObserverDisposable", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "catalogMetadata", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getCatalogMetadata", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setCatalogMetadata", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseLibraryPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private static final long serialVersionUID = 1;
    private com.apple.android.music.mediaapi.repository.MediaApiResponse catalogMetadata;
    private Ah.b libraryCreationDisposable;
    private Ah.b stateObserverDisposable;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "serialVersionUID", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.access$getTAG$cp()
                return r0
        }
    }





    static {
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$Companion r0 = new com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.Companion = r0
            r0 = 8
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.$stable = r0
            java.lang.String r0 = "BaseLibQueueItemProv"
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.TAG = r0
            return
    }

    public BaseLibraryPlaybackQueueItemProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public BaseLibraryPlaybackQueueItemProvider(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    public static final /* synthetic */ Ah.b access$getStateObserverDisposable$p(com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider r0) {
            Ah.b r0 = r0.stateObserverDisposable
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.TAG
            return r0
    }

    public static final /* synthetic */ void access$waitForMediaLibraryToBeInitialized(com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider r0) {
            r0.waitForMediaLibraryToBeInitialized()
            return
    }

    private final void waitForMediaLibraryToBeInitialized() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L7
            return
        L7:
            r1 = r0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            Oh.f r2 = Wh.a.f25062c
            Xh.c r1 = r1.f37786p
            Kh.p r1 = r1.i(r2)
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1 r2 = new com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1
            r2.<init>(r0, r3)
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$2 r0 = new com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$2
            r0.<init>(r3)
            Hh.i r0 = r1.j(r2, r0)
            r3.stateObserverDisposable = r0
            return
    }

    private final void waitForMediaLibraryToBeInstantiated() {
            r3 = this;
            Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
            Oh.f r1 = Wh.a.f25062c
            Kh.p r0 = r0.i(r1)
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1 r1 = new com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1
            r1.<init>(r3)
            com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$2 r2 = new com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$2
            r2.<init>(r3)
            Hh.i r0 = r0.j(r1, r2)
            r3.libraryCreationDisposable = r0
            return
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getCatalogMetadata() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.catalogMetadata
            return r0
    }

    public final boolean isSubscribedAndLoggedIn() {
            r0 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L13
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L13
            r0 = 1
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r1) {
            r0 = this;
            super.release(r1)
            Ah.b r1 = r0.stateObserverDisposable
            if (r1 == 0) goto La
            r1.dispose()
        La:
            Ah.b r0 = r0.libraryCreationDisposable
            if (r0 == 0) goto L11
            r0.dispose()
        L11:
            return
    }

    public final void setCatalogMetadata(com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            r0 = this;
            r0.catalogMetadata = r1
            return
    }

    public final void waitForMediaLibraryToBeAvailable() {
            r0 = this;
            r0.waitForMediaLibraryToBeInstantiated()
            return
    }

    public void waitForQueryResults() {
            r0 = this;
            return
    }
}
