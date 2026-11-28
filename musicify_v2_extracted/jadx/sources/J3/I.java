package J3;

import C3.C1004w;
import C3.InterfaceC0997o;
import J4.n4;
import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import java.io.PrintWriter;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements C1004w.a, InterfaceC0997o, Dh.e, ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7869a;

    public /* synthetic */ I(int i10) {
        this.f7869a = i10;
    }

    public static void a(InterfaceC1721r0 interfaceC1721r0, String str) {
        interfaceC1721r0.a(new CancellationException(str));
    }

    public static void b(Class cls, StringBuilder sb2, String str) {
        sb2.append(cls.getName());
        sb2.append(str);
    }

    public static void c(StringBuilder sb2, int i10, String str, PrintWriter printWriter) {
        sb2.append(i10);
        sb2.append(str);
        printWriter.println(sb2.toString());
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) throws Throwable {
        switch (this.f7869a) {
            case 1:
                ((n4) obj).prepare();
                break;
            default:
                LibraryCollectionPlaybackQueueItemProvider.lambda$getErrorHandler$8((Throwable) obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return Mp4Extractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ I(InterfaceC1328b.a aVar, C4.f fVar) {
        this.f7869a = 0;
    }
}
