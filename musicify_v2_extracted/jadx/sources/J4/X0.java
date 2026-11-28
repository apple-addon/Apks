package J4;

import C3.InterfaceC0997o;
import R3.C1869t;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements C1391e1.c, InterfaceC0997o, Dh.e, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8337c;

    public /* synthetic */ X0(Object obj, int i10, Object obj2) {
        this.f8335a = i10;
        this.f8336b = obj;
        this.f8337c = obj2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        switch (this.f8335a) {
            case 1:
                R3.z.a aVar = (R3.z.a) this.f8336b;
                ((R3.z) obj).l(aVar.f16842a, aVar.f16843b, (C1869t) this.f8337c);
                break;
            default:
                com.apple.android.music.common.O o10 = (com.apple.android.music.common.O) this.f8336b;
                CollectionItemView collectionItemView = o10.f40600d;
                List<p434v6.a.C0853a> list = (List) ((Map) obj).get(Long.valueOf(collectionItemView.getPersistentId()));
                if (list != null) {
                    for (p434v6.a.C0853a c0853a : list) {
                        com.apple.android.music.common.K k10 = new com.apple.android.music.common.K();
                        long j10 = c0853a.f77398d;
                        k10.f40487a = j10;
                        k10.f40494h = o10.f40599c;
                        long j11 = c0853a.f77399e;
                        if (j11 != 0) {
                            k10.f40493g = j11;
                        } else {
                            k10.f40493g = j10;
                        }
                        collectionItemView.getId();
                        k10.f40489c = 1;
                        o10.f40601e.add(k10);
                    }
                }
                ((CountDownLatch) this.f8337c).countDown();
                break;
        }
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        SearchLandingEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$11((List) this.f8336b, (SearchLandingEpoxyController) this.f8337c, (com.apple.android.music.Y0) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8336b;
        rVar.e1(c1391e1.f8499c, i10, ((C7059w) this.f8337c).d(c1391e1.x0(), true));
    }
}
