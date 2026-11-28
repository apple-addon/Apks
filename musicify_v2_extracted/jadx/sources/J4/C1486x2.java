package J4;

import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3830n;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.model.CollectionItemView;
import java.util.Map;

/* JADX INFO: renamed from: J4.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1486x2 implements G2.e, i4.f, com.airbnb.epoxy.e0, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f9102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9103b;

    public /* synthetic */ C1486x2(Object obj, Object obj2) {
        this.f9102a = obj;
        this.f9103b = obj2;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Map map = (Map) obj;
        int i10 = 0;
        while (true) {
            Z6.c cVar = (Z6.c) this.f9102a;
            if (i10 >= cVar.getItemCount()) {
                return;
            }
            CollectionItemView itemAtIndex = cVar.getItemAtIndex(i10);
            if (map.containsKey(itemAtIndex.getId())) {
                CollectionItemView collectionItemView = (CollectionItemView) map.get(itemAtIndex.getId());
                itemAtIndex.setImageUrl(collectionItemView.getImageUrl());
                itemAtIndex.setTitle(collectionItemView.getTitle());
                ((Z6.d) this.f9103b).h(i10);
            }
            i10++;
        }
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.d(i10, (s4) this.f9102a, (z3.F.a) this.f9103b);
    }

    @Override // J4.i4.f
    public Object g(final G2 g10, final C1452q2.e eVar, int i10) {
        if (g10.p()) {
            return F9.i.e(-100);
        }
        Zf.q qVar = (Zf.q) ((i4.f) this.f9102a).g(g10, eVar, i10);
        final i4.d dVar = (i4.d) this.f9103b;
        return C3.d0.d0(qVar, new Zf.g() { // from class: J4.a4
            @Override // Zf.g
            public final Zf.q apply(Object obj) {
                G2 g11 = g10;
                Handler handler = g11.l;
                A2 a10 = new A2(g11, eVar, new g4(g11, dVar, (C1452q2.f) obj, 0));
                v4 v4Var = new v4(0);
                int i11 = C3.d0.f1720a;
                Zf.v vVar = new Zf.v();
                C3.d0.S(handler, new C3.b0(vVar, a10, v4Var));
                return vVar;
            }
        });
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildBannerModel$lambda$36$lambda$33((Q7.e) this.f9102a, (LibraryMainContentEpoxyController) this.f9103b, (C3830n) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }
}
