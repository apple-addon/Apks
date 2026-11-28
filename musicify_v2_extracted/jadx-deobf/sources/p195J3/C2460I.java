package p195J3;

import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import java.io.PrintWriter;
import java.util.concurrent.CancellationException;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p048C4.C0558f;
import p083Dh.InterfaceC0873e;
import p196J4.C2751n4;
import p292Nj.InterfaceC4124r0;

/* JADX INFO: renamed from: J3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2460I implements C0549w.a, InterfaceC0540o, InterfaceC0873e, ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7958a;

    public /* synthetic */ C2460I(int i10) {
        this.f7958a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m3873a(InterfaceC4124r0 interfaceC4124r0, String str) {
        interfaceC4124r0.mo6132a(new CancellationException(str));
    }

    /* JADX INFO: renamed from: b */
    public static void m3874b(Class cls, StringBuilder sb2, String str) {
        sb2.append(cls.getName());
        sb2.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m3875c(StringBuilder sb2, int i10, String str, PrintWriter printWriter) {
        sb2.append(i10);
        sb2.append(str);
        printWriter.println(sb2.toString());
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) throws Throwable {
        switch (this.f7958a) {
            case 1:
                ((C2751n4) obj).prepare();
                break;
            default:
                LibraryCollectionPlaybackQueueItemProvider.lambda$getErrorHandler$8((Throwable) obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return Mp4Extractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C2460I(InterfaceC2489b.a aVar, C0558f c0558f) {
        this.f7958a = 0;
    }
}
