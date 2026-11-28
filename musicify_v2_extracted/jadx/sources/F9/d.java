package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import Z2.E0;
import Z2.l1;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.services.MediaTransferService;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import p042bi.G;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Dh.g, C1004w.a, Dh.e, p326pg.d, ExtractorsFactory, Tf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4118a;

    public /* synthetic */ d(int i10) {
        this.f4118a = i10;
    }

    public static Map a(String str, String str2) {
        return G.o(new Pair(str, str2));
    }

    public static Pair b(E0 e10, E0 e11, Integer num) {
        return new Pair(new l1(e10, e11), num);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.music.download.g gVar = MediaTransferService.f49219e;
        Objects.toString((SVMediaError) obj);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        switch (this.f4118a) {
            case 0:
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
                CollectionItemView itemAtIndex = (lVar == null || lVar.getItemCount() <= 0) ? null : lVar.getItemAtIndex(0);
                if (lVar != null) {
                    lVar.release();
                }
                return Long.valueOf(itemAtIndex != null ? itemAtIndex.getPersistentId() : 0L);
            default:
                return (p394t4.l) obj;
        }
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseSessionsRegistrar.getComponents$lambda$2(vVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return PsExtractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ d(InterfaceC1328b.a aVar, boolean z10, int i10) {
        this.f4118a = 1;
    }
}
