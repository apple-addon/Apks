package p118F9;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.services.DownloadManagerMigrationStepService;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p589ts.Ac4Extractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Objects;
import kotlin.Pair;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p520Z2.C8052B0;
import p520Z2.C8167y;
import p712ja.C19379H;
import p712ja.C19383J;
import p786o1.InterfaceC21000g;
import p984z0.C25613q;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1356b implements InterfaceC0875g, C0549w.a, InterfaceC0873e, InterfaceC21642d, ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4132a;

    public /* synthetic */ C1356b(int i10) {
        this.f4132a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static Pair m2280a(int i10, C8167y c8167y) {
        return new Pair(c8167y, new C8052B0(i10));
    }

    /* JADX INFO: renamed from: b */
    public static void m2281b(int i10, C25613q c25613q, int i11, InterfaceC21000g.a.b bVar) {
        c25613q.mo31830t(Integer.valueOf(i10));
        c25613q.mo31811a(Integer.valueOf(i11), bVar);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        SVMediaError sVMediaError = (SVMediaError) obj;
        int i10 = DownloadManagerMigrationStepService.f50584c;
        if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
            C19383J c19383j = C19383J.f62054a;
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6222d(ExecutorC7857b.f26834b, new C19379H(true, null));
        } else {
            Objects.toString(sVMediaError.code());
            C19383J c19383j2 = C19383J.f62054a;
            C7858c c7858c2 = C4087Y.f13770a;
            C4101g.m6222d(ExecutorC7857b.f26834b, new C19379H(false, null));
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        CollectionItemView itemAtIndex = (abstractC10525l == null || abstractC10525l.getItemCount() <= 0) ? null : abstractC10525l.getItemAtIndex(0);
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        return Long.valueOf(itemAtIndex != null ? itemAtIndex.getPersistentId() : 0L);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseSessionsRegistrar.getComponents$lambda$0(c21660v);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return Ac4Extractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f4132a) {
            case 1:
                ((InterfaceC25705F.c) obj).onRenderedFirstFrame();
                break;
            case 2:
                ((InterfaceC2489b) obj).getClass();
                break;
            default:
                ((InterfaceC2489b) obj).getClass();
                break;
        }
    }

    public /* synthetic */ C1356b(InterfaceC2489b.a aVar, Exception exc) {
        this.f4132a = 2;
    }

    public /* synthetic */ C1356b(InterfaceC2489b.a aVar, C25744w c25744w, int i10) {
        this.f4132a = 3;
    }
}
