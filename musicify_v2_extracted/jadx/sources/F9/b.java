package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import Nj.C1699g;
import Nj.Y;
import Z2.B0;
import Z2.C2789y;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.services.DownloadManagerMigrationStepService;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.Ac4Extractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Objects;
import kotlin.Pair;
import p202ja.H;
import p202ja.J;
import p291o1.InterfaceC5563g;
import p326pg.v;
import p506z0.C6994q;
import p509z3.C7059w;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Dh.g, C1004w.a, Dh.e, p326pg.d, ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4117a;

    public /* synthetic */ b(int i10) {
        this.f4117a = i10;
    }

    public static Pair a(int i10, C2789y c2789y) {
        return new Pair(c2789y, new B0(i10));
    }

    public static void b(int i10, C6994q c6994q, int i11, InterfaceC5563g.a.b bVar) {
        c6994q.t(Integer.valueOf(i10));
        c6994q.a(Integer.valueOf(i11), bVar);
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        SVMediaError sVMediaError = (SVMediaError) obj;
        int i10 = DownloadManagerMigrationStepService.f49216c;
        if (sVMediaError.code() == SVMediaError.a.NoError) {
            J j10 = J.f60481a;
            Xj.c cVar = Y.f13596a;
            C1699g.d(Xj.b.f26480b, new H(true, null));
        } else {
            Objects.toString(sVMediaError.code());
            J j11 = J.f60481a;
            Xj.c cVar2 = Y.f13596a;
            C1699g.d(Xj.b.f26480b, new H(false, null));
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        CollectionItemView itemAtIndex = (lVar == null || lVar.getItemCount() <= 0) ? null : lVar.getItemAtIndex(0);
        if (lVar != null) {
            lVar.release();
        }
        return Long.valueOf(itemAtIndex != null ? itemAtIndex.getPersistentId() : 0L);
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseSessionsRegistrar.getComponents$lambda$0(vVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return Ac4Extractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f4117a) {
            case 1:
                ((F.c) obj).onRenderedFirstFrame();
                break;
            case 2:
                ((InterfaceC1328b) obj).getClass();
                break;
            default:
                ((InterfaceC1328b) obj).getClass();
                break;
        }
    }

    public /* synthetic */ b(InterfaceC1328b.a aVar, Exception exc) {
        this.f4117a = 2;
    }

    public /* synthetic */ b(InterfaceC1328b.a aVar, C7059w c7059w, int i10) {
        this.f4117a = 3;
    }
}
