package p053C9;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.actionsheet.C11628M;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.RunnableC12099P;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.EnumC15621h;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p076Da.AbstractC0841a;
import p180I9.C2322d;
import p258M5.RunnableC3621I;
import p292Nj.C4054H;
import p295O1.C4298l;
import p315P0.InterfaceC4570p;
import p558b0.C9610J1;
import p558b0.C9735y0;
import p785o0.C20935e;
import p785o0.C20945o;
import p786o1.C21008k;
import p786o1.C21024s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p943x2.C24878W;
import p964y1.EnumC25271a;
import p984z0.C25641z0;
import p984z0.InterfaceC25617r0;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: C9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0595k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2015b;

    public /* synthetic */ C0595k(Object obj, int i10) {
        this.f2014a = i10;
        this.f2015b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        AppSearchResultsResponse appSearchResultsResponse;
        boolean z10 = false;
        Object obj2 = this.f2015b;
        switch (this.f2014a) {
            case 0:
                String type = (String) obj;
                C19981l.m26525g(type, "type");
                return Boolean.valueOf(((MediaEntity) obj2).shouldMergeRelationship(type));
            case 1:
                return BaseCollectionViewModel.result_delegate$lambda$5$lambda$4((BaseCollectionViewModel) obj2, (BaseCollectionViewModel.InterfaceC11228g) obj);
            case 2:
                Throwable th2 = (Throwable) obj;
                C2322d c2322d = (C2322d) obj2;
                if (C4054H.m6148g(c2322d.f7473a)) {
                    Objects.toString(th2);
                    C4054H.m6144c(c2322d.f7473a, "MediaApiPlaylistSessionImpl released.", null);
                }
                return Unit.f64582a;
            case 3:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                C24249H.m30468h((String) obj2, clearAndSetSemantics);
                return Unit.f64582a;
            case 4:
                Boolean boolMo6863b = ((InterfaceC4570p) obj).mo6863b();
                if (boolMo6863b != null) {
                    C24249H.m30477q((InterfaceC24253L) obj2, boolMo6863b.booleanValue() ? EnumC25271a.f86678On : EnumC25271a.Off);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 5:
                return new C9735y0((C21353p0) obj2);
            case 6:
                float fFloatValue = ((Float) obj).floatValue();
                C9610J1 c9610j1 = (C9610J1) obj2;
                C25641z0 c25641z0 = c9610j1.f34795a;
                float fMo31756a = c25641z0.mo31756a() + fFloatValue;
                C25641z0 c25641z1 = c9610j1.f34796b;
                if (fMo31756a > c25641z1.mo31756a()) {
                    fFloatValue = c25641z1.mo31756a() - c25641z0.mo31756a();
                } else if (fMo31756a < 0.0f) {
                    fFloatValue = -c25641z0.mo31756a();
                }
                c25641z0.mo31896o(c25641z0.mo31756a() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 7:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h(((PlaylistEditCoverFragment) obj2).getString(R.string.playlist_default_title), semantics);
                return Unit.f64582a;
            case 8:
                EnumC15621h enumC15621h = (EnumC15621h) obj;
                int i10 = MainActivity.f41689n1;
                MainActivity mainActivity = (MainActivity) obj2;
                C24878W c24878w = new C24878W(mainActivity.getWindow(), mainActivity.getWindow().getDecorView());
                if (enumC15621h == EnumC15621h.AUTO) {
                    Resources resources = mainActivity.getResources();
                    C19981l.m26524f(resources, "getResources(...)");
                    c24878w.m31023b(!ExtensionsKt.m19310p(resources));
                    Resources resources2 = mainActivity.getResources();
                    C19981l.m26524f(resources2, "getResources(...)");
                    c24878w.m31022a(!ExtensionsKt.m19310p(resources2));
                } else {
                    EnumC15621h enumC15621h2 = EnumC15621h.LIGHT;
                    c24878w.m31023b(enumC15621h == enumC15621h2);
                    c24878w.m31022a(enumC15621h == enumC15621h2);
                }
                return Unit.f64582a;
            case 9:
                new Handler(Looper.getMainLooper()).post(new RunnableC3621I((C11628M) obj2, 1));
                return Unit.f64582a;
            case 10:
                CustomTextView.C12051c c12051c = CustomTextView.f43435T;
                ((CustomTextView) obj2).m16117i();
                return Unit.f64582a;
            case 11:
                C11590T0 c11590t0 = (C11590T0) obj;
                int i11 = Search2LibraryFragment.f50250o0;
                C19981l.m26522d(c11590t0);
                Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) obj2;
                RecyclerView recyclerView = search2LibraryFragment.f2837T;
                if (recyclerView != null) {
                    recyclerView.getVisibility();
                }
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                int i12 = enumC11592U0 != null ? Search2LibraryFragment.C14684a.f50260a[enumC11592U0.ordinal()] : -1;
                if (i12 == 1) {
                    SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = search2LibraryFragment.f50254i0;
                    if (searchLibraryTopHintsEpoxyController != null ? C19981l.m26521c(searchLibraryTopHintsEpoxyController.isLibraryHintsEmpty(), Boolean.TRUE) : false) {
                        search2LibraryFragment.mo1498H1(AbstractC0841a.a.STORE);
                    }
                } else if (i12 == 2 || i12 == 3) {
                    search2LibraryFragment.m1493C1();
                    Search2PageResultsViewModel.C14648d c14648d = (Search2PageResultsViewModel.C14648d) c11590t0.f41892c;
                    SearchResultsResponse.SearchSectionResultResponse top = (c14648d == null || (appSearchResultsResponse = c14648d.f50175a) == null) ? null : appSearchResultsResponse.getTop();
                    List<MediaEntity> data = top != null ? top.getData() : null;
                    if (data == null || data.isEmpty()) {
                        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController2 = search2LibraryFragment.f50254i0;
                        if (searchLibraryTopHintsEpoxyController2 != null) {
                            searchLibraryTopHintsEpoxyController2.setData(null);
                        }
                        search2LibraryFragment.mo1496F1(AbstractC0841a.a.LIBRARY);
                    } else {
                        search2LibraryFragment.m1495E1(AbstractC0841a.a.LIBRARY);
                        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController3 = search2LibraryFragment.f50254i0;
                        if (searchLibraryTopHintsEpoxyController3 != null) {
                            searchLibraryTopHintsEpoxyController3.setData(top);
                        }
                        View view = search2LibraryFragment.getView();
                        if (view != null) {
                            view.post(new RunnableC12099P(search2LibraryFragment, 1));
                        }
                    }
                } else if (i12 == 4) {
                    search2LibraryFragment.m1497G1(null, AbstractC0841a.a.LIBRARY);
                }
                return Unit.f64582a;
            case 12:
                ((InterfaceC25617r0) obj2).mo31949f((int) (((C4298l) obj).f14589a & 4294967295L));
                return Unit.f64582a;
            case 13:
                C25672c c25672c = (C25672c) obj;
                C20945o c20945o = (C20945o) obj2;
                C20945o.a aVar = c20945o.f68084g0;
                C10085x c10085x = C10085x.f36819a;
                if (aVar == null) {
                    C20945o.a aVar2 = new C20945o.a(c20945o.f68068L, c25672c);
                    C20935e c20935e = new C20935e(c25672c, c20945o.f68069M, c20945o.f68070Q, c20945o.f68072U, c20945o.f68073V, c20945o.f68074W, c20945o.f68075X, c10085x);
                    c20935e.m27525d(c20945o.m27536s2().f67997j);
                    aVar2.f68088d = c20935e;
                    c20945o.f68084g0 = aVar2;
                } else if (!C19981l.m26521c(c25672c, aVar.f68086b)) {
                    aVar.f68086b = c25672c;
                    C20935e c20935e2 = aVar.f68088d;
                    if (c20935e2 != null) {
                        C25665X c25665x = c20945o.f68069M;
                        AbstractC0751f.a aVar3 = c20945o.f68070Q;
                        int i13 = c20945o.f68072U;
                        boolean z11 = c20945o.f68073V;
                        int i14 = c20945o.f68074W;
                        int i15 = c20945o.f68075X;
                        c20935e2.f67988a = c25672c;
                        boolean zM31997c = c25665x.m31997c(c20935e2.f67998k);
                        c20935e2.f67998k = c25665x;
                        if (!zM31997c) {
                            c20935e2.f68004q <<= 2;
                            c20935e2.f67999l = null;
                            c20935e2.f68001n = null;
                            c20935e2.f68003p = -1;
                            c20935e2.f68002o = -1;
                        }
                        c20935e2.f67989b = aVar3;
                        c20935e2.f67990c = i13;
                        c20935e2.f67991d = z11;
                        c20935e2.f67992e = i14;
                        c20935e2.f67993f = i15;
                        c20935e2.f67994g = c10085x;
                        c20935e2.f68004q = (c20935e2.f68004q << 2) | 2;
                        c20935e2.f67999l = null;
                        c20935e2.f68001n = null;
                        c20935e2.f68003p = -1;
                        c20935e2.f68002o = -1;
                    }
                }
                C21008k.m27770g(c20945o).m27572Q();
                C21008k.m27770g(c20945o).m27571P();
                C21024s.m27795a(c20945o);
                return Boolean.TRUE;
            default:
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
        }
    }
}
