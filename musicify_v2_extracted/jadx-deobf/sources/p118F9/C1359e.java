package p118F9;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p589ts.TsExtractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Objects;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p614e4.C18237b;
import p877t4.C23272g;
import p924w4.InterfaceC24308n;
import p987z3.C25747z;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1359e implements InterfaceC0875g, C0549w.a, InterfaceC21642d, InterfaceC0873e, ExtractorsFactory, InterfaceC8204r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4134a;

    public /* synthetic */ C1359e(int i10) {
        this.f4134a = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Objects.toString((Throwable) obj);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
            abstractC10525l.getItemAtIndex(0);
            return new C10530b(abstractC10525l);
        }
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        return new C10530b(null);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseSessionsRegistrar.getComponents$lambda$3(c21660v);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors, reason: collision with other method in class */
    public Extractor[] mo32310createExtractors() {
        return TsExtractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1359e(InterfaceC2489b.a aVar, C25747z c25747z) {
        this.f4134a = 1;
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        switch (this.f4134a) {
            case 5:
                return new InterfaceC8200n[]{new C18237b()};
            default:
                return new InterfaceC8200n[]{new C23272g(InterfaceC24308n.a.f82060a, 16)};
        }
    }
}
