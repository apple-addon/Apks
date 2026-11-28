package J4;

import android.os.Handler;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X3 implements i4.f, Dh.g, com.airbnb.epoxy.e0, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8345b;

    public /* synthetic */ X3(Object obj, Object obj2) {
        this.f8344a = obj;
        this.f8345b = obj2;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        O7.c cVar = (O7.c) obj;
        O7.g gVar = (O7.g) this.f8344a;
        gVar.getClass();
        cVar.f14779a.size();
        LinkedList linkedList = cVar.f14780b;
        linkedList.size();
        LinkedList linkedList2 = cVar.f14781c;
        linkedList2.size();
        LinkedList linkedList3 = cVar.f14782d;
        linkedList3.size();
        LinkedList linkedList4 = cVar.f14779a;
        MediaLibrary mediaLibrary = (MediaLibrary) this.f8345b;
        return p522zh.m.n(mediaLibrary.q(linkedList4), mediaLibrary.q(linkedList), mediaLibrary.q(linkedList2), mediaLibrary.w(linkedList3, MediaLibrary.c.Screenshot, true), new L(gVar));
    }

    @Override // J4.i4.f
    public Object g(final G2 g10, final C1452q2.e eVar, int i10) {
        if (g10.p()) {
            return F9.i.e(-100);
        }
        Zf.q qVar = (Zf.q) ((i4.f) this.f8344a).g(g10, eVar, i10);
        final i4.c cVar = (i4.c) this.f8345b;
        return C3.d0.d0(qVar, new Zf.g() { // from class: J4.d4
            @Override // Zf.g
            public final Zf.q apply(Object obj) {
                final List list = (List) obj;
                final G2 g11 = g10;
                Handler handler = g11.l;
                final i4.c cVar2 = cVar;
                final C1452q2.e eVar2 = eVar;
                A2 a10 = new A2(g11, eVar2, new Runnable() { // from class: J4.h4
                    @Override // java.lang.Runnable
                    public final void run() {
                        G2 g12 = g11;
                        if (g12.p()) {
                            return;
                        }
                        cVar2.b(g12.f8095t, eVar2, list);
                    }
                });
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
        LibraryMainContentEpoxyController.buildBannerModel$lambda$45$lambda$42((Q7.e) this.f8344a, (LibraryMainContentEpoxyController) this.f8345b, (com.apple.android.music.M) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SearchLibraryTopHintsEpoxyController.buildModels$lambda$12$lambda$11((SearchLibraryTopHintsEpoxyController) this.f8344a, (MediaEntity) this.f8345b, (Fa.g) abstractC3245w, (Fa.c) obj, i10);
    }
}
