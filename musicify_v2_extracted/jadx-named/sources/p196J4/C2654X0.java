package p196J4;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C10604Y0;
import com.apple.android.music.common.C11510K;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p360R3.C4997t;
import p360R3.InterfaceC5003z;
import p911v6.C23670a;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2654X0 implements C2694e1.c, InterfaceC0540o, InterfaceC0873e, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8428a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8429b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8430c;

    public /* synthetic */ C2654X0(Object obj, int i10, Object obj2) {
        this.f8428a = i10;
        this.f8429b = obj;
        this.f8430c = obj2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        switch (this.f8428a) {
            case 1:
                InterfaceC5003z.a aVar = (InterfaceC5003z.a) this.f8429b;
                ((InterfaceC5003z) obj).mo3902l(aVar.f17055a, aVar.f17056b, (C4997t) this.f8430c);
                break;
            default:
                C11557O c11557o = (C11557O) this.f8429b;
                CollectionItemView collectionItemView = c11557o.f41786d;
                List<C23670a.a> list = (List) ((Map) obj).get(Long.valueOf(collectionItemView.getPersistentId()));
                if (list != null) {
                    for (C23670a.a aVar2 : list) {
                        C11510K c11510k = new C11510K();
                        long j10 = aVar2.f79155d;
                        c11510k.f41673a = j10;
                        c11510k.f41680h = c11557o.f41785c;
                        long j11 = aVar2.f79156e;
                        if (j11 != 0) {
                            c11510k.f41679g = j11;
                        } else {
                            c11510k.f41679g = j10;
                        }
                        collectionItemView.getId();
                        c11510k.f41675c = 1;
                        c11557o.f41787e.add(c11510k);
                    }
                }
                ((CountDownLatch) this.f8430c).countDown();
                break;
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        SearchLandingEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$11((List) this.f8429b, (SearchLandingEpoxyController) this.f8430c, (C10604Y0) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8429b;
        interfaceC2770r.mo4429e1(c2694e1.f8594c, i10, ((C25744w) this.f8430c).m32162d(c2694e1.m4354x0(), true));
    }
}
