package C9;

import M5.I;
import Nj.H;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.actionsheet.M;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.P;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p024b0.C3058y0;
import p024b0.J1;
import p291o1.C5571k;
import p291o1.C5583s;
import p311p0.p0;
import p447w1.L;
import p468x2.W;
import p506z0.C7012z0;
import p506z0.InterfaceC6996r0;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2018b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f2017a = i10;
        this.f2018b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        AppSearchResultsResponse appSearchResultsResponse;
        boolean z10 = false;
        Object obj2 = this.f2018b;
        switch (this.f2017a) {
            case 0:
                String type = (String) obj;
                kotlin.jvm.internal.l.g(type, "type");
                return Boolean.valueOf(((MediaEntity) obj2).shouldMergeRelationship(type));
            case 1:
                return BaseCollectionViewModel.result_delegate$lambda$5$lambda$4((BaseCollectionViewModel) obj2, (BaseCollectionViewModel.g) obj);
            case 2:
                Throwable th2 = (Throwable) obj;
                I9.d dVar = (I9.d) obj2;
                if (H.g(dVar.f7396a)) {
                    Objects.toString(th2);
                    H.c(dVar.f7396a, "MediaApiPlaylistSessionImpl released.", null);
                }
                return Unit.f62964a;
            case 3:
                L clearAndSetSemantics = (L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                p447w1.H.h((String) obj2, clearAndSetSemantics);
                return Unit.f62964a;
            case 4:
                Boolean boolB = ((P0.p) obj).b();
                if (boolB != null) {
                    p447w1.H.q((L) obj2, boolB.booleanValue() ? p487y1.a.On : p487y1.a.Off);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 5:
                return new C3058y0((p0) obj2);
            case 6:
                float fFloatValue = ((Float) obj).floatValue();
                J1 j10 = (J1) obj2;
                C7012z0 c7012z0 = j10.f34272a;
                float fA = c7012z0.a() + fFloatValue;
                C7012z0 c7012z1 = j10.f34273b;
                if (fA > c7012z1.a()) {
                    fFloatValue = c7012z1.a() - c7012z0.a();
                } else if (fA < 0.0f) {
                    fFloatValue = -c7012z0.a();
                }
                c7012z0.o(c7012z0.a() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 7:
                L semantics = (L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h(((PlaylistEditCoverFragment) obj2).getString(R.string.playlist_default_title), semantics);
                return Unit.f62964a;
            case 8:
                com.apple.android.music.viewmodel.h hVar = (com.apple.android.music.viewmodel.h) obj;
                int i10 = MainActivity.f40503n1;
                MainActivity mainActivity = (MainActivity) obj2;
                W w = new W(mainActivity.getWindow(), mainActivity.getWindow().getDecorView());
                if (hVar == com.apple.android.music.viewmodel.h.AUTO) {
                    Resources resources = mainActivity.getResources();
                    kotlin.jvm.internal.l.f(resources, "getResources(...)");
                    w.b(!ExtensionsKt.p(resources));
                    Resources resources2 = mainActivity.getResources();
                    kotlin.jvm.internal.l.f(resources2, "getResources(...)");
                    w.a(!ExtensionsKt.p(resources2));
                } else {
                    com.apple.android.music.viewmodel.h hVar2 = com.apple.android.music.viewmodel.h.LIGHT;
                    w.b(hVar == hVar2);
                    w.a(hVar == hVar2);
                }
                return Unit.f62964a;
            case 9:
                new Handler(Looper.getMainLooper()).post(new I((M) obj2, 1));
                return Unit.f62964a;
            case 10:
                CustomTextView.c cVar = CustomTextView.f42238T;
                ((CustomTextView) obj2).i();
                return Unit.f62964a;
            case 11:
                T0 t9 = (T0) obj;
                int i11 = Search2LibraryFragment.f48885o0;
                kotlin.jvm.internal.l.d(t9);
                Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) obj2;
                RecyclerView recyclerView = search2LibraryFragment.f2835T;
                if (recyclerView != null) {
                    recyclerView.getVisibility();
                }
                U0 u9 = t9.f40702a;
                int i12 = u9 != null ? Search2LibraryFragment.a.f48895a[u9.ordinal()] : -1;
                if (i12 == 1) {
                    SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = search2LibraryFragment.f48889i0;
                    if (searchLibraryTopHintsEpoxyController != null ? kotlin.jvm.internal.l.c(searchLibraryTopHintsEpoxyController.isLibraryHintsEmpty(), Boolean.TRUE) : false) {
                        search2LibraryFragment.H1(Da.a.EnumC0030a.STORE);
                    }
                } else if (i12 == 2 || i12 == 3) {
                    search2LibraryFragment.C1();
                    Search2PageResultsViewModel.d dVar2 = (Search2PageResultsViewModel.d) t9.f40704c;
                    SearchResultsResponse.SearchSectionResultResponse top = (dVar2 == null || (appSearchResultsResponse = dVar2.f48812a) == null) ? null : appSearchResultsResponse.getTop();
                    List<MediaEntity> data = top != null ? top.getData() : null;
                    if (data == null || data.isEmpty()) {
                        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController2 = search2LibraryFragment.f48889i0;
                        if (searchLibraryTopHintsEpoxyController2 != null) {
                            searchLibraryTopHintsEpoxyController2.setData(null);
                        }
                        search2LibraryFragment.F1(Da.a.EnumC0030a.LIBRARY);
                    } else {
                        search2LibraryFragment.E1(Da.a.EnumC0030a.LIBRARY);
                        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController3 = search2LibraryFragment.f48889i0;
                        if (searchLibraryTopHintsEpoxyController3 != null) {
                            searchLibraryTopHintsEpoxyController3.setData(top);
                        }
                        View view = search2LibraryFragment.getView();
                        if (view != null) {
                            view.post(new P(search2LibraryFragment, 1));
                        }
                    }
                } else if (i12 == 4) {
                    search2LibraryFragment.G1(null, Da.a.EnumC0030a.LIBRARY);
                }
                return Unit.f62964a;
            case 12:
                ((InterfaceC6996r0) obj2).f((int) (((O1.l) obj).f14406a & 4294967295L));
                return Unit.f62964a;
            case 13:
                C7015c c7015c = (C7015c) obj;
                p290o0.o oVar = (p290o0.o) obj2;
                o0.o.a aVar = oVar.f66415g0;
                p042bi.x xVar = p042bi.x.f36258a;
                if (aVar == null) {
                    o0.o.a aVar2 = new o0.o.a(oVar.f66399L, c7015c);
                    p290o0.e eVar = new p290o0.e(c7015c, oVar.f66400M, oVar.f66401Q, oVar.f66403U, oVar.f66404V, oVar.f66405W, oVar.f66406X, xVar);
                    eVar.d(oVar.s2().f66332j);
                    aVar2.f66419d = eVar;
                    oVar.f66415g0 = aVar2;
                } else if (!kotlin.jvm.internal.l.c(c7015c, aVar.f66417b)) {
                    aVar.f66417b = c7015c;
                    p290o0.e eVar2 = aVar.f66419d;
                    if (eVar2 != null) {
                        X x10 = oVar.f66400M;
                        D1.f.a aVar3 = oVar.f66401Q;
                        int i13 = oVar.f66403U;
                        boolean z11 = oVar.f66404V;
                        int i14 = oVar.f66405W;
                        int i15 = oVar.f66406X;
                        eVar2.f66323a = c7015c;
                        boolean zC = x10.c(eVar2.f66333k);
                        eVar2.f66333k = x10;
                        if (!zC) {
                            eVar2.f66338q <<= 2;
                            eVar2.l = null;
                            eVar2.f66335n = null;
                            eVar2.f66337p = -1;
                            eVar2.f66336o = -1;
                        }
                        eVar2.f66324b = aVar3;
                        eVar2.f66325c = i13;
                        eVar2.f66326d = z11;
                        eVar2.f66327e = i14;
                        eVar2.f66328f = i15;
                        eVar2.f66329g = xVar;
                        eVar2.f66338q = (eVar2.f66338q << 2) | 2;
                        eVar2.l = null;
                        eVar2.f66335n = null;
                        eVar2.f66337p = -1;
                        eVar2.f66336o = -1;
                    }
                }
                C5571k.g(oVar).Q();
                C5571k.g(oVar).P();
                C5583s.a(oVar);
                return Boolean.TRUE;
            default:
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
        }
    }
}
