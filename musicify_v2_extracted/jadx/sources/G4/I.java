package G4;

import C3.C1004w;
import C3.InterfaceC0997o;
import C3.U;
import J3.InterfaceC1328b;
import J4.n4;
import Uf.l0;
import Z3.InterfaceC2806n;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Z3.r, C1004w.a, InterfaceC0997o, Dh.h, ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4674a;

    public /* synthetic */ I(int i10) {
        this.f4674a = i10;
    }

    public static String b(StringBuilder sb2, List list, String str) {
        sb2.append(list);
        sb2.append(str);
        return sb2.toString();
    }

    public static p445vi.j c(Class cls, String str, String str2, int i10, kotlin.jvm.internal.H h3) {
        return h3.e(new kotlin.jvm.internal.r(cls, str, str2, i10));
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).x();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return MatroskaExtractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f4674a) {
            case 1:
                ((InterfaceC1328b) obj).getClass();
                break;
            default:
                ((z3.F.c) obj).onVolumeChanged(0.0f);
                break;
        }
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        return LibraryCollectionPlaybackQueueItemProvider.lambda$listenForEntityChangeNotifications$5((p434v6.c) obj);
    }

    public /* synthetic */ I(InterfaceC1328b.a aVar, boolean z10) {
        this.f4674a = 1;
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        w4.n.a.C0861a c0861a = w4.n.a.f80233a;
        U u9 = new U(0L);
        Uf.E.b bVar = Uf.E.f22670b;
        return new InterfaceC2806n[]{new J(1, 1, c0861a, u9, new C1141i(0, l0.f22820e))};
    }
}
