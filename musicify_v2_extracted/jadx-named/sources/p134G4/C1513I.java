package p134G4;

import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import java.util.List;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19987r;
import p047C3.C0506U;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0876h;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p911v6.C23672c;
import p924w4.InterfaceC24308n;
import p987z3.InterfaceC25705F;
import vi.InterfaceC23821j;

/* JADX INFO: renamed from: G4.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1513I implements InterfaceC8204r, C0549w.a, InterfaceC0540o, InterfaceC0876h, ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4695a;

    public /* synthetic */ C1513I(int i10) {
        this.f4695a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static String m2608b(StringBuilder sb2, List list, String str) {
        sb2.append(list);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC23821j m2609c(Class cls, String str, String str2, int i10, C19966H c19966h) {
        return c19966h.mo26497e(new C19987r(cls, str, str2, i10));
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).mo4136x();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return MatroskaExtractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f4695a) {
            case 1:
                ((InterfaceC2489b) obj).getClass();
                break;
            default:
                ((InterfaceC25705F.c) obj).onVolumeChanged(0.0f);
                break;
        }
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        return LibraryCollectionPlaybackQueueItemProvider.lambda$listenForEntityChangeNotifications$5((C23672c) obj);
    }

    public /* synthetic */ C1513I(InterfaceC2489b.a aVar, boolean z10) {
        this.f4695a = 1;
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        InterfaceC24308n.a.C26279a c26279a = InterfaceC24308n.a.f82060a;
        C0506U c0506u = new C0506U(0L);
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return new InterfaceC8200n[]{new C1514J(1, 1, c26279a, c0506u, new C1527i(0, C6809l0.f23112e))};
    }
}
