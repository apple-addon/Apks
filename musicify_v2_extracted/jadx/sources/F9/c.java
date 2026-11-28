package F9;

import E1.M;
import Z2.B0;
import Z2.e1;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Objects;
import kotlin.Pair;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Dh.g, p326pg.d, Dh.e, ExtractorsFactory {
    public static String a(int i10, String str) {
        return str + i10;
    }

    public static Pair b(int i10, e1 e1Var) {
        return new Pair(e1Var, new B0(i10));
    }

    public static void d(int i10, int i11, int i12, int i13, int i14) {
        M.b(i10);
        M.b(i11);
        M.b(i12);
        M.b(i13);
        M.b(i14);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Objects.toString((SVMediaError) obj);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        CollectionItemView itemAtIndex = (lVar == null || lVar.getItemCount() <= 0) ? null : lVar.getItemAtIndex(0);
        if (lVar != null) {
            lVar.release();
        }
        return new com.apple.android.mediaservices.utils.b(itemAtIndex);
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseSessionsRegistrar.getComponents$lambda$1(vVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return AdtsExtractor.lambda$static$0();
    }
}
