package p195J3;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p360R3.C4965I;

/* JADX INFO: renamed from: J3.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2452E implements C0549w.a, InterfaceC0540o, InterfaceC10411b0, InterfaceC0873e, ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7955a;

    public /* synthetic */ C2452E(int i10) {
        this.f7955a = i10;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        switch (this.f7955a) {
            case 1:
                ((C4965I.b) obj).f16846b.release();
                break;
            case 2:
            default:
                LibraryCollectionPlaybackQueueItemProvider.lambda$prefetchRemainingCloudAlbumIds$2((Throwable) obj);
                break;
            case 3:
                int i10 = LibraryActivityFragment.f45004j;
                break;
            case 4:
                C19981l.m26525g((Boolean) obj, "it");
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return FlacExtractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }

    public /* synthetic */ C2452E(InterfaceC2489b.a aVar, long j10) {
        this.f7955a = 0;
    }
}
