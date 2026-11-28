package com.apple.android.music.commerce.fragments;

import Nj.C1699g;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.commerce.WebViewModel;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.EnumC6468o4;
import p446w0.N2;
import p466x0.C6733f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40083b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f40082a = i10;
        this.f40083b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007c A[PHI: r11
      0x007c: PHI (r11v16 w0.o4) = (r11v14 w0.o4), (r11v15 w0.o4), (r11v17 w0.o4) binds: [B:22:0x008a, B:25:0x0093, B:17:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        EnumC6468o4 enumC6468o4;
        Object obj3 = this.f40083b;
        switch (this.f40082a) {
            case 0:
                p476xb.d action = (p476xb.d) obj;
                xb.d.a result = (xb.d.a) obj2;
                kotlin.jvm.internal.l.g(action, "action");
                kotlin.jvm.internal.l.g(result, "result");
                StorePageFragment storePageFragment = (StorePageFragment) obj3;
                if (result == xb.d.a.Success) {
                    storePageFragment.toString();
                    xb.d.c cVarType = action.type();
                    Objects.toString(cVarType);
                    if (cVarType == xb.d.c.Purchase) {
                        WebViewModel webViewModelA1 = storePageFragment.A1();
                        String str = ((p457wb.u) action).f82284a;
                        webViewModelA1.setBuyParams(str);
                        storePageFragment.L1();
                        storePageFragment.showLoader(false);
                        C1699g.c(E.a.g(storePageFragment), null, null, new Q(str, storePageFragment, null), 3);
                    } else if (cVarType == xb.d.c.CreateAccount) {
                        storePageFragment.G1();
                        storePageFragment.A1().setAccountCreated(true);
                        storePageFragment.A1().getPageType();
                        storePageFragment.A1().getUrl();
                        storePageFragment.toString();
                        C1699g.c(E.a.g(storePageFragment), null, null, new S(storePageFragment, null), 3);
                        if (storePageFragment.isAdded()) {
                            Pj.c cVar = com.apple.android.music.utils.W.f51194a;
                            com.apple.android.music.utils.W.a(com.apple.android.music.utils.O.f51156a);
                            ((DialogConnectorViewModel) storePageFragment.f40145x.getValue()).cancelAction();
                        }
                    }
                } else {
                    storePageFragment.K1();
                    storePageFragment.showLoader(false);
                }
                return Unit.f62964a;
            default:
                O1.l lVar = (O1.l) obj;
                float fG = O1.a.g(((O1.a) obj2).f14391a);
                Wi.v vVar = new Wi.v(2);
                EnumC6468o4 enumC6468o5 = EnumC6468o4.Hidden;
                vVar.b(enumC6468o5, fG);
                C6461n4 c6461n4 = (C6461n4) obj3;
                if (((int) (lVar.f14406a & 4294967295L)) > fG / 2 && !c6461n4.f79429a) {
                    vVar.b(EnumC6468o4.PartiallyExpanded, fG / 2.0f);
                }
                int i10 = (int) (lVar.f14406a & 4294967295L);
                if (i10 != 0) {
                    vVar.b(EnumC6468o4.Expanded, Math.max(0.0f, fG - i10));
                }
                Unit unit = Unit.f62964a;
                LinkedHashMap linkedHashMap = (LinkedHashMap) vVar.f25150c;
                C6733f0 c6733f0 = new C6733f0(linkedHashMap);
                int i11 = N2.b.f78433a[((EnumC6468o4) c6461n4.f79432d.f82716h.getValue()).ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        enumC6468o4 = EnumC6468o4.PartiallyExpanded;
                        if (linkedHashMap.containsKey(enumC6468o4)) {
                            enumC6468o5 = enumC6468o4;
                        } else {
                            enumC6468o4 = EnumC6468o4.Expanded;
                            if (linkedHashMap.containsKey(enumC6468o4)) {
                                enumC6468o5 = enumC6468o4;
                            }
                        }
                    } else {
                        if (i11 != 3) {
                            throw new p020ai.n();
                        }
                        enumC6468o4 = EnumC6468o4.Expanded;
                        if (linkedHashMap.containsKey(enumC6468o4)) {
                            enumC6468o5 = enumC6468o4;
                        }
                    }
                }
                return new Pair(c6733f0, enumC6468o5);
        }
    }
}
