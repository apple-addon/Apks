package J3;

import C3.C1004w;
import C3.InterfaceC0997o;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements C1004w.a, InterfaceC0997o, com.airbnb.epoxy.b0, Dh.e, ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7866a;

    public /* synthetic */ E(int i10) {
        this.f7866a = i10;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        switch (this.f7866a) {
            case 1:
                ((R3.I.b) obj).f16639b.release();
                break;
            case 2:
            default:
                LibraryCollectionPlaybackQueueItemProvider.lambda$prefetchRemainingCloudAlbumIds$2((Throwable) obj);
                break;
            case 3:
                int i10 = LibraryActivityFragment.f43778j;
                break;
            case 4:
                kotlin.jvm.internal.l.g((Boolean) obj, "it");
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return FlacExtractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }

    public /* synthetic */ E(InterfaceC1328b.a aVar, long j10) {
        this.f7866a = 0;
    }
}
