package com.apple.android.music.commerce.fragments;

import ai.C8537n;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.utils.C15512O;
import com.apple.android.music.utils.C15532W;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.C4101g;
import p295O1.C4287a;
import p295O1.C4298l;
import p334Pj.C4677c;
import p476Wi.C7508v;
import p803oi.InterfaceC21237p;
import p920w0.C23958N2;
import p920w0.C24154n4;
import p920w0.EnumC24162o4;
import p931wb.C24670u;
import p941x0.C24810f0;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11327J implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41263b;

    public /* synthetic */ C11327J(Object obj, int i10) {
        this.f41262a = i10;
        this.f41263b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007c A[PHI: r11
      0x007c: PHI (r11v16 w0.o4) = (r11v14 w0.o4), (r11v15 w0.o4), (r11v17 w0.o4) binds: [B:22:0x008a, B:25:0x0093, B:17:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        EnumC24162o4 enumC24162o4;
        Object obj3 = this.f41263b;
        switch (this.f41262a) {
            case 0:
                InterfaceC25084d action = (InterfaceC25084d) obj;
                InterfaceC25084d.a result = (InterfaceC25084d.a) obj2;
                C19981l.m26525g(action, "action");
                C19981l.m26525g(result, "result");
                StorePageFragment storePageFragment = (StorePageFragment) obj3;
                if (result == InterfaceC25084d.a.Success) {
                    storePageFragment.toString();
                    InterfaceC25084d.c cVarType = action.type();
                    Objects.toString(cVarType);
                    if (cVarType == InterfaceC25084d.c.Purchase) {
                        WebViewModel webViewModelMo15664A1 = storePageFragment.mo15664A1();
                        String str = ((C24670u) action).f84128a;
                        webViewModelMo15664A1.setBuyParams(str);
                        storePageFragment.m15706L1();
                        storePageFragment.showLoader(false);
                        C4101g.m6221c(C0911a.m1575g(storePageFragment), null, null, new C11346Q(str, storePageFragment, null), 3);
                    } else if (cVarType == InterfaceC25084d.c.CreateAccount) {
                        storePageFragment.mo15667G1();
                        storePageFragment.mo15664A1().setAccountCreated(true);
                        storePageFragment.mo15664A1().getPageType();
                        storePageFragment.mo15664A1().getUrl();
                        storePageFragment.toString();
                        C4101g.m6221c(C0911a.m1575g(storePageFragment), null, null, new C11347S(storePageFragment, null), 3);
                        if (storePageFragment.isAdded()) {
                            C4677c c4677c = C15532W.f52575a;
                            C15532W.m19381a(C15512O.f52536a);
                            ((DialogConnectorViewModel) storePageFragment.f41327x.getValue()).cancelAction();
                        }
                    }
                } else {
                    storePageFragment.m15705K1();
                    storePageFragment.showLoader(false);
                }
                return Unit.f64582a;
            default:
                C4298l c4298l = (C4298l) obj;
                float fM6452g = C4287a.m6452g(((C4287a) obj2).f14574a);
                C7508v c7508v = new C7508v(2);
                EnumC24162o4 enumC24162o5 = EnumC24162o4.Hidden;
                c7508v.m9958b(enumC24162o5, fM6452g);
                C24154n4 c24154n4 = (C24154n4) obj3;
                if (((int) (c4298l.f14589a & 4294967295L)) > fM6452g / 2 && !c24154n4.f81233a) {
                    c7508v.m9958b(EnumC24162o4.PartiallyExpanded, fM6452g / 2.0f);
                }
                int i10 = (int) (c4298l.f14589a & 4294967295L);
                if (i10 != 0) {
                    c7508v.m9958b(EnumC24162o4.Expanded, Math.max(0.0f, fM6452g - i10));
                }
                Unit unit = Unit.f64582a;
                LinkedHashMap linkedHashMap = (LinkedHashMap) c7508v.f25487c;
                C24810f0 c24810f0 = new C24810f0(linkedHashMap);
                int i11 = C23958N2.b.f80212a[((EnumC24162o4) c24154n4.f81236d.f84563h.getValue()).ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        enumC24162o4 = EnumC24162o4.PartiallyExpanded;
                        if (linkedHashMap.containsKey(enumC24162o4)) {
                            enumC24162o5 = enumC24162o4;
                        } else {
                            enumC24162o4 = EnumC24162o4.Expanded;
                            if (linkedHashMap.containsKey(enumC24162o4)) {
                                enumC24162o5 = enumC24162o4;
                            }
                        }
                    } else {
                        if (i11 != 3) {
                            throw new C8537n();
                        }
                        enumC24162o4 = EnumC24162o4.Expanded;
                        if (linkedHashMap.containsKey(enumC24162o4)) {
                            enumC24162o5 = enumC24162o4;
                        }
                    }
                }
                return new Pair(c24810f0, enumC24162o5);
        }
    }
}
