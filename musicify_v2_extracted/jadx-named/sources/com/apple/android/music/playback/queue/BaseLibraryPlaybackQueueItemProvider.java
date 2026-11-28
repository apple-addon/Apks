package com.apple.android.music.playback.queue;

import android.os.Parcel;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p347Qb.C4777a;
import p475Wh.C7482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;", "Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;", "<init>", "()V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "waitForMediaLibraryToBeInstantiated", "waitForMediaLibraryToBeInitialized", "", "isSubscribedAndLoggedIn", "()Z", "waitForMediaLibraryToBeAvailable", "deleteCache", "release", "(Z)V", "waitForQueryResults", "LAh/b;", "libraryCreationDisposable", "LAh/b;", "stateObserverDisposable", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "catalogMetadata", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getCatalogMetadata", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setCatalogMetadata", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BaseLibraryPlaybackQueueItemProvider extends BasePlaybackQueueItemProvider {
    private static final long serialVersionUID = 1;
    private MediaApiResponse catalogMetadata;
    private InterfaceC0136b libraryCreationDisposable;
    private InterfaceC0136b stateObserverDisposable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "BaseLibQueueItemProv";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "serialVersionUID", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final String getTAG() {
            return BaseLibraryPlaybackQueueItemProvider.TAG;
        }

        private Companion() {
        }
    }

    public BaseLibraryPlaybackQueueItemProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void waitForMediaLibraryToBeInitialized() {
        final MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        this.stateObserverDisposable = ((C10503a) mediaLibraryM15114d0).f38380p.m32278i(C7482a.f25399c).m32279j(new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.waitForMediaLibraryToBeInitialized.1
            @Override // p083Dh.InterfaceC0873e
            public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) {
                C19981l.m26525g(mediaLibraryState, "mediaLibraryState");
                boolean zMo15094r = mediaLibraryM15114d0.mo15094r();
                BaseLibraryPlaybackQueueItemProvider.INSTANCE.getTAG();
                mediaLibraryState.toString();
                if (zMo15094r) {
                    this.waitForQueryResults();
                    InterfaceC0136b interfaceC0136b = this.stateObserverDisposable;
                    if (interfaceC0136b != null) {
                        interfaceC0136b.dispose();
                        return;
                    }
                    return;
                }
                if (MediaLibrary.MediaLibraryState.ERROR == mediaLibraryState) {
                    this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("Media library encountered an error"))).sendToTarget();
                    InterfaceC0136b interfaceC0136b2 = this.stateObserverDisposable;
                    if (interfaceC0136b2 != null) {
                        interfaceC0136b2.dispose();
                    }
                }
            }
        }, new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.waitForMediaLibraryToBeInitialized.2
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Throwable th2) {
                BaseLibraryPlaybackQueueItemProvider.this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("ERROR Invalid Media library State", th2))).sendToTarget();
            }
        });
    }

    private final void waitForMediaLibraryToBeInstantiated() {
        this.libraryCreationDisposable = C10503a.f38360F.m32278i(C7482a.f25399c).m32279j(new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.waitForMediaLibraryToBeInstantiated.1
            @Override // p083Dh.InterfaceC0873e
            public /* bridge */ /* synthetic */ void accept(Object obj) {
                accept(((Boolean) obj).booleanValue());
            }

            public final void accept(boolean z10) {
                BaseLibraryPlaybackQueueItemProvider.INSTANCE.getTAG();
                if (z10) {
                    BaseLibraryPlaybackQueueItemProvider.this.waitForMediaLibraryToBeInitialized();
                } else {
                    BaseLibraryPlaybackQueueItemProvider.this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("ERROR Invalid Media library Instance"))).sendToTarget();
                }
            }
        }, new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider.waitForMediaLibraryToBeInstantiated.2
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Throwable th2) {
                BaseLibraryPlaybackQueueItemProvider.this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("ERROR Invalid Media library Instance", th2))).sendToTarget();
            }
        });
    }

    public final MediaApiResponse getCatalogMetadata() {
        return this.catalogMetadata;
    }

    public final boolean isSubscribedAndLoggedIn() {
        if (!C0001b.m7g()) {
            return false;
        }
        C4777a.f15977a.getClass();
        return C4777a.m7054h();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean deleteCache) {
        super.release(deleteCache);
        InterfaceC0136b interfaceC0136b = this.stateObserverDisposable;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        InterfaceC0136b interfaceC0136b2 = this.libraryCreationDisposable;
        if (interfaceC0136b2 != null) {
            interfaceC0136b2.dispose();
        }
    }

    public final void setCatalogMetadata(MediaApiResponse mediaApiResponse) {
        this.catalogMetadata = mediaApiResponse;
    }

    public final void waitForMediaLibraryToBeAvailable() {
        waitForMediaLibraryToBeInstantiated();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLibraryPlaybackQueueItemProvider(Parcel source) {
        super(source);
        C19981l.m26525g(source, "source");
    }

    public void waitForQueryResults() {
    }
}
