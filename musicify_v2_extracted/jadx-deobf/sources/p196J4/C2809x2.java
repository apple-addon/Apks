package p196J4;

import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.C13379n;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.model.CollectionItemView;
import java.util.Map;
import p047C3.C0519d0;
import p047C3.RunnableC0515b0;
import p083Dh.InterfaceC0873e;
import p118F9.C1363i;
import p343Q7.C4746e;
import p524Z6.C8236c;
import p524Z6.C8237d;
import p533Zf.C8302v;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.x2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2809x2 implements C2572G2.e, BinderC2721i4.f, InterfaceC10419e0, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f9212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9213b;

    public /* synthetic */ C2809x2(Object obj, Object obj2) {
        this.f9212a = obj;
        this.f9213b = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Map map = (Map) obj;
        int i10 = 0;
        while (true) {
            C8236c c8236c = (C8236c) this.f9212a;
            if (i10 >= c8236c.getItemCount()) {
                return;
            }
            CollectionItemView itemAtIndex = c8236c.getItemAtIndex(i10);
            if (map.containsKey(itemAtIndex.getId())) {
                CollectionItemView collectionItemView = (CollectionItemView) map.get(itemAtIndex.getId());
                itemAtIndex.setImageUrl(collectionItemView.getImageUrl());
                itemAtIndex.setTitle(collectionItemView.getTitle());
                ((C8237d) this.f9213b).m13534h(i10);
            }
            i10++;
        }
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4453d(i10, (C2781s4) this.f9212a, (InterfaceC25705F.a) this.f9213b);
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(final C2572G2 c2572g2, final C2767q2.e eVar, int i10) {
        if (c2572g2.m4226p()) {
            return C1363i.m2294e(-100);
        }
        InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) ((BinderC2721i4.f) this.f9212a).mo1488g(c2572g2, eVar, i10);
        final BinderC2721i4.d dVar = (BinderC2721i4.d) this.f9213b;
        return C0519d0.m989d0(interfaceFutureC8297q, new InterfaceC8287g() { // from class: J4.a4
            @Override // p533Zf.InterfaceC8287g
            public final InterfaceFutureC8297q apply(Object obj) {
                C2572G2 c2572g3 = c2572g2;
                Handler handler = c2572g3.f8179l;
                RunnableC2542A2 runnableC2542A2 = new RunnableC2542A2(c2572g3, eVar, new RunnableC2709g4(c2572g3, dVar, (C2767q2.f) obj, 0));
                C2799v4 c2799v4 = new C2799v4(0);
                int i11 = C0519d0.f1713a;
                C8302v c8302v = new C8302v();
                C0519d0.m974S(handler, new RunnableC0515b0(c8302v, runnableC2542A2, c2799v4));
                return c8302v;
            }
        });
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildBannerModel$lambda$36$lambda$33((C4746e) this.f9212a, (LibraryMainContentEpoxyController) this.f9213b, (C13379n) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }
}
