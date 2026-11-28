package p196J4;

import android.os.Handler;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.C10580M;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import java.util.LinkedList;
import java.util.List;
import p047C3.C0519d0;
import p047C3.RunnableC0515b0;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p118F9.C1363i;
import p119Fa.C1375c;
import p119Fa.C1379g;
import p301O7.C4402c;
import p301O7.C4406g;
import p343Q7.C4746e;
import p533Zf.C8302v;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.X3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2657X3 implements BinderC2721i4.f, InterfaceC0875g, InterfaceC10419e0, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8438b;

    public /* synthetic */ C2657X3(Object obj, Object obj2) {
        this.f8437a = obj;
        this.f8438b = obj2;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        C4402c c4402c = (C4402c) obj;
        C4406g c4406g = (C4406g) this.f8437a;
        c4406g.getClass();
        c4402c.f14968a.size();
        LinkedList linkedList = c4402c.f14969b;
        linkedList.size();
        LinkedList linkedList2 = c4402c.f14970c;
        linkedList2.size();
        LinkedList linkedList3 = c4402c.f14971d;
        linkedList3.size();
        LinkedList linkedList4 = c4402c.f14968a;
        MediaLibrary mediaLibrary = (MediaLibrary) this.f8438b;
        return AbstractC25927m.m32289n(mediaLibrary.mo15093q(linkedList4), mediaLibrary.mo15093q(linkedList), mediaLibrary.mo15093q(linkedList2), mediaLibrary.mo15099w(linkedList3, MediaLibrary.EnumC10498c.Screenshot, true), new C2594L(c4406g));
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(final C2572G2 c2572g2, final C2767q2.e eVar, int i10) {
        if (c2572g2.m4226p()) {
            return C1363i.m2294e(-100);
        }
        InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) ((BinderC2721i4.f) this.f8437a).mo1488g(c2572g2, eVar, i10);
        final BinderC2721i4.c cVar = (BinderC2721i4.c) this.f8438b;
        return C0519d0.m989d0(interfaceFutureC8297q, new InterfaceC8287g() { // from class: J4.d4
            @Override // p533Zf.InterfaceC8287g
            public final InterfaceFutureC8297q apply(Object obj) {
                final List list = (List) obj;
                final C2572G2 c2572g3 = c2572g2;
                Handler handler = c2572g3.f8179l;
                final BinderC2721i4.c cVar2 = cVar;
                final C2767q2.e eVar2 = eVar;
                RunnableC2542A2 runnableC2542A2 = new RunnableC2542A2(c2572g3, eVar2, new Runnable() { // from class: J4.h4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2572G2 c2572g4 = c2572g3;
                        if (c2572g4.m4226p()) {
                            return;
                        }
                        cVar2.mo2627b(c2572g4.f8187t, eVar2, list);
                    }
                });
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
        LibraryMainContentEpoxyController.buildBannerModel$lambda$45$lambda$42((C4746e) this.f8437a, (LibraryMainContentEpoxyController) this.f8438b, (C10580M) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SearchLibraryTopHintsEpoxyController.buildModels$lambda$12$lambda$11((SearchLibraryTopHintsEpoxyController) this.f8437a, (MediaEntity) this.f8438b, (C1379g) abstractC10469w, (C1375c) obj, i10);
    }
}
