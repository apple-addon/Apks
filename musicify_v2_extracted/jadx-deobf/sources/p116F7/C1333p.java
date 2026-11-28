package p116F7;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.net.Uri;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.navigation.fragment.NavHostFragment;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.utils.C15512O;
import com.apple.android.music.utils.C15532W;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import la.C20292v0;
import p000A.C0001b;
import p149Gj.C1717h;
import p149Gj.C1720k;
import p170I.C2075R0;
import p195J3.C2505j;
import p262M9.C3671p;
import p298O4.C4348E;
import p298O4.C4350G;
import p298O4.C4353J;
import p298O4.C4393z;
import p334Pj.C4677c;
import p602db.C18081g;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p905v0.C23611a;
import p905v0.C23617g;
import p920w0.C23868A3;
import p920w0.C23882C3;
import p920w0.C24216w1;
import p920w0.C24223x1;

/* JADX INFO: renamed from: F7.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1333p implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4027b;

    public /* synthetic */ C1333p(Object obj, int i10) {
        this.f4026a = i10;
        this.f4027b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        AbstractC8989G childFragmentManager;
        C4350G c4350gM7307f;
        AbstractC8989G childFragmentManager2;
        Object obj = this.f4027b;
        switch (this.f4026a) {
            case 0:
                return BaseCollectionViewModel.trackListFlow_delegate$lambda$15((BaseCollectionViewModel) obj);
            case 1:
                C4348E c4348e = (C4348E) obj;
                c4348e.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) c4348e.f14799g.getValue()).booleanValue()) {
                    String str = c4348e.f14793a;
                    C19981l.m26522d(str);
                    Uri uri = Uri.parse(str);
                    C19981l.m26524f(uri, "parse(...)");
                    for (String str2 : uri.getQueryParameterNames()) {
                        StringBuilder sb2 = new StringBuilder();
                        List<String> queryParameters = uri.getQueryParameters(str2);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(C2505j.m3999e("Query parameter ", str2, " must only be present once in ", str, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str3 = (String) C10083v.m14448d0(queryParameters);
                        if (str3 == null) {
                            c4348e.f14801i = true;
                            str3 = str2;
                        }
                        C4348E.a aVar = new C4348E.a();
                        int i10 = 0;
                        for (C1720k c1720kM2936b = C4348E.f14788r.m2936b(str3); c1720kM2936b != null; c1720kM2936b = c1720kM2936b.next()) {
                            C1717h c1717hM2933e = c1720kM2936b.f5603c.m2933e(1);
                            C19981l.m26522d(c1717hM2933e);
                            aVar.f14810b.add(c1717hM2933e.f5599a);
                            if (c1720kM2936b.mo2931a().f78732a > i10) {
                                String strSubstring = str3.substring(i10, c1720kM2936b.mo2931a().f78732a);
                                C19981l.m26524f(strSubstring, "substring(...)");
                                String strQuote = Pattern.quote(strSubstring);
                                C19981l.m26524f(strQuote, "quote(...)");
                                sb2.append(strQuote);
                            }
                            sb2.append("([\\s\\S]+?)?");
                            i10 = c1720kM2936b.mo2931a().f78733b + 1;
                        }
                        if (i10 < str3.length()) {
                            String strSubstring2 = str3.substring(i10);
                            C19981l.m26524f(strSubstring2, "substring(...)");
                            String strQuote2 = Pattern.quote(strSubstring2);
                            C19981l.m26524f(strQuote2, "quote(...)");
                            sb2.append(strQuote2);
                        }
                        sb2.append("$");
                        String string = sb2.toString();
                        C19981l.m26524f(string, "toString(...)");
                        aVar.f14809a = C4348E.m6655f(string);
                        linkedHashMap.put(str2, aVar);
                    }
                }
                return linkedHashMap;
            case 2:
                C4677c c4677c = C15532W.f52575a;
                C15532W.m19381a(C15512O.f52536a);
                ((DialogConnectorViewModel) obj).cancelAction();
                return Unit.f64582a;
            case 3:
                ComponentCallbacksC9028o componentCallbacksC9028o = ((MusicContentFragment) obj).getChildFragmentManager().f31362y;
                ComponentCallbacksC9028o componentCallbacksC9028oM12157D = (componentCallbacksC9028o == null || (childFragmentManager2 = componentCallbacksC9028o.getChildFragmentManager()) == null) ? null : childFragmentManager2.m12157D(R.id.nested_nav_host_fragment);
                NavHostFragment navHostFragment = componentCallbacksC9028oM12157D instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC9028oM12157D : null;
                C4353J c4353jM13112d1 = navHostFragment != null ? navHostFragment.m13112d1() : null;
                C3671p.f12510a.getClass();
                if (C10083v.m14436T(C3671p.f12511b, (c4353jM13112d1 == null || (c4350gM7307f = c4353jM13112d1.f14923b.m7307f()) == null) ? null : Integer.valueOf(c4350gM7307f.f14820b.f17135e))) {
                    ComponentCallbacksC9028o componentCallbacksC9028o2 = (componentCallbacksC9028oM12157D == null || (childFragmentManager = componentCallbacksC9028oM12157D.getChildFragmentManager()) == null) ? null : childFragmentManager.f31362y;
                    BaseActivityFragment baseActivityFragment = componentCallbacksC9028o2 instanceof BaseActivityFragment ? (BaseActivityFragment) componentCallbacksC9028o2 : null;
                    if (baseActivityFragment != null) {
                        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new MusicContentFragment.C11862k(new MusicContentFragment.C11861j(baseActivityFragment)));
                        ((BaseActivityFragmentViewModel) C9009a0.m12306a(baseActivityFragment, C19965G.f64588a.mo26494b(BaseActivityFragmentViewModel.class), new MusicContentFragment.C11863l(interfaceC8534kM11030a), new MusicContentFragment.C11864m(interfaceC8534kM11030a), new MusicContentFragment.C11865n(baseActivityFragment, interfaceC8534kM11030a)).getValue()).notifyEvent(1);
                    }
                } else if (c4353jM13112d1 != null) {
                    c4353jM13112d1.m6720e(R.id.action_pop_to_root, null, null, null);
                }
                return Unit.f64582a;
            case 4:
                return C0001b.m5e("Error toggling follow for ", ((C18081g) obj).f58221a);
            case 5:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65839j;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 6:
                C24223x1 c24223x1 = (C24223x1) obj;
                if (((C23868A3) C21004i.m27763a(c24223x1, C23882C3.f79788a)) == null) {
                    C23611a c23611a = c24223x1.f81782W;
                    if (c23611a != null) {
                        c24223x1.m27775s2(c23611a);
                    }
                    c24223x1.f81782W = null;
                } else if (c24223x1.f81782W == null) {
                    C24216w1 c24216w1 = new C24216w1(c24223x1);
                    C4393z c4393z = new C4393z(c24223x1, 7);
                    C2075R0<Float> c2075r0 = C23617g.f78872a;
                    C23611a c23611a2 = new C23611a(c24223x1.f81778Q, c24223x1.f81779T, c24223x1.f81780U, c24216w1, c4393z);
                    c24223x1.m27774r2(c23611a2);
                    c24223x1.f81782W = c23611a2;
                }
                return Unit.f64582a;
            default:
                int i11 = MilestoneFullScreenFragment.f49743c;
                ((MilestoneFullScreenFragment) obj).dismissAlertDialog();
                return Unit.f64582a;
        }
    }
}
