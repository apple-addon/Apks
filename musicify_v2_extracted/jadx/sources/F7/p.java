package F7;

import I.R0;
import J3.C1344j;
import android.net.Uri;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.utils.O;
import com.apple.android.music.utils.W;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import p242la.C5382v0;
import p291o1.C5567i;
import p446w0.A3;
import p446w0.C3;
import p446w0.C6520w1;
import p446w0.C6527x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4014b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f4013a = i10;
        this.f4014b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        androidx.fragment.app.G childFragmentManager;
        O4.G gF;
        androidx.fragment.app.G childFragmentManager2;
        Object obj = this.f4014b;
        switch (this.f4013a) {
            case 0:
                return BaseCollectionViewModel.trackListFlow_delegate$lambda$15((BaseCollectionViewModel) obj);
            case 1:
                O4.E e10 = (O4.E) obj;
                e10.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) e10.f14613g.getValue()).booleanValue()) {
                    String str = e10.f14607a;
                    kotlin.jvm.internal.l.d(str);
                    Uri uri = Uri.parse(str);
                    kotlin.jvm.internal.l.f(uri, "parse(...)");
                    for (String str2 : uri.getQueryParameterNames()) {
                        StringBuilder sb2 = new StringBuilder();
                        List<String> queryParameters = uri.getQueryParameters(str2);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(C1344j.e("Query parameter ", str2, " must only be present once in ", str, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str3 = (String) p042bi.v.d0(queryParameters);
                        if (str3 == null) {
                            e10.f14615i = true;
                            str3 = str2;
                        }
                        O4.E.a aVar = new O4.E.a();
                        int i10 = 0;
                        for (Gj.k kVarB = O4.E.f14602r.b(str3); kVarB != null; kVarB = kVarB.next()) {
                            Gj.h hVarE = kVarB.f5557c.e(1);
                            kotlin.jvm.internal.l.d(hVarE);
                            aVar.f14623b.add(hVarE.f5553a);
                            if (kVarB.a().f76976a > i10) {
                                String strSubstring = str3.substring(i10, kVarB.a().f76976a);
                                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                                String strQuote = Pattern.quote(strSubstring);
                                kotlin.jvm.internal.l.f(strQuote, "quote(...)");
                                sb2.append(strQuote);
                            }
                            sb2.append("([\\s\\S]+?)?");
                            i10 = kVarB.a().f76977b + 1;
                        }
                        if (i10 < str3.length()) {
                            String strSubstring2 = str3.substring(i10);
                            kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
                            String strQuote2 = Pattern.quote(strSubstring2);
                            kotlin.jvm.internal.l.f(strQuote2, "quote(...)");
                            sb2.append(strQuote2);
                        }
                        sb2.append("$");
                        String string = sb2.toString();
                        kotlin.jvm.internal.l.f(string, "toString(...)");
                        aVar.f14622a = O4.E.f(string);
                        linkedHashMap.put(str2, aVar);
                    }
                }
                return linkedHashMap;
            case 2:
                Pj.c cVar = W.f51194a;
                W.a(O.f51156a);
                ((DialogConnectorViewModel) obj).cancelAction();
                return Unit.f62964a;
            case 3:
                ComponentCallbacksC2867o componentCallbacksC2867o = ((MusicContentFragment) obj).getChildFragmentManager().f30903y;
                ComponentCallbacksC2867o componentCallbacksC2867oD = (componentCallbacksC2867o == null || (childFragmentManager2 = componentCallbacksC2867o.getChildFragmentManager()) == null) ? null : childFragmentManager2.D(R.id.nested_nav_host_fragment);
                NavHostFragment navHostFragment = componentCallbacksC2867oD instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC2867oD : null;
                O4.J jD1 = navHostFragment != null ? navHostFragment.d1() : null;
                M9.p.f12358a.getClass();
                if (p042bi.v.T(M9.p.f12359b, (jD1 == null || (gF = jD1.f14735b.f()) == null) ? null : Integer.valueOf(gF.f14633b.f16919e))) {
                    ComponentCallbacksC2867o componentCallbacksC2867o2 = (componentCallbacksC2867oD == null || (childFragmentManager = componentCallbacksC2867oD.getChildFragmentManager()) == null) ? null : childFragmentManager.f30903y;
                    BaseActivityFragment baseActivityFragment = componentCallbacksC2867o2 instanceof BaseActivityFragment ? (BaseActivityFragment) componentCallbacksC2867o2 : null;
                    if (baseActivityFragment != null) {
                        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new MusicContentFragment.k(new MusicContentFragment.j(baseActivityFragment)));
                        ((BaseActivityFragmentViewModel) a0.a(baseActivityFragment, kotlin.jvm.internal.G.f62970a.b(BaseActivityFragmentViewModel.class), new MusicContentFragment.l(kVarA), new MusicContentFragment.m(kVarA), new MusicContentFragment.n(baseActivityFragment, kVarA)).getValue()).notifyEvent(1);
                    }
                } else if (jD1 != null) {
                    jD1.e(R.id.action_pop_to_root, null, null, null);
                }
                return Unit.f62964a;
            case 4:
                return A.b.e("Error toggling follow for ", ((p079db.g) obj).f56715a);
            case 5:
                p308oi.a<Unit> aVar2 = ((C5382v0) obj).f64201j;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                return Unit.f62964a;
            case 6:
                C6527x1 c6527x1 = (C6527x1) obj;
                if (((A3) C5567i.a(c6527x1, C3.f78021a)) == null) {
                    p428v0.a aVar3 = c6527x1.f79961W;
                    if (aVar3 != null) {
                        c6527x1.s2(aVar3);
                    }
                    c6527x1.f79961W = null;
                } else if (c6527x1.f79961W == null) {
                    C6520w1 c6520w1 = new C6520w1(c6527x1);
                    O4.z zVar = new O4.z(c6527x1, 7);
                    R0<Float> r10 = p428v0.g.f77116a;
                    p428v0.a aVar4 = new p428v0.a(c6527x1.f79957Q, c6527x1.f79958T, c6527x1.f79959U, c6520w1, zVar);
                    c6527x1.r2(aVar4);
                    c6527x1.f79961W = aVar4;
                }
                return Unit.f62964a;
            default:
                int i11 = MilestoneFullScreenFragment.f48385c;
                ((MilestoneFullScreenFragment) obj).dismissAlertDialog();
                return Unit.f62964a;
        }
    }
}
