package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import Z3.InterfaceC2806n;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Objects;
import p326pg.v;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Dh.g, C1004w.a, p326pg.d, Dh.e, ExtractorsFactory, Z3.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4119a;

    public /* synthetic */ e(int i10) {
        this.f4119a = i10;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Objects.toString((Throwable) obj);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        if (lVar != null && lVar.getItemCount() > 0) {
            lVar.getItemAtIndex(0);
            return new com.apple.android.mediaservices.utils.b(lVar);
        }
        if (lVar != null) {
            lVar.release();
        }
        return new com.apple.android.mediaservices.utils.b(null);
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseSessionsRegistrar.getComponents$lambda$3(vVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors, reason: collision with other method in class */
    public Extractor[] mo2createExtractors() {
        return TsExtractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ e(InterfaceC1328b.a aVar, z zVar) {
        this.f4119a = 1;
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        switch (this.f4119a) {
            case 5:
                return new InterfaceC2806n[]{new p094e4.b()};
            default:
                return new InterfaceC2806n[]{new p394t4.g(w4.n.a.f80233a, 16)};
        }
    }
}
