package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.p586ui.modal.C15447l1;
import java.util.HashMap;
import kotlin.Unit;
import p151H0.C1853i;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p559b1.C9743d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21430a1;
import p920w0.C23957N1;
import p927w7.C24329I;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11019r1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40452a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40453b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40454c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40455d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f40456e;

    public /* synthetic */ C11019r1(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f40452a = i10;
        this.f40453b = obj;
        this.f40454c = obj2;
        this.f40455d = obj3;
        this.f40456e = obj4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f40454c;
        Object obj4 = this.f40453b;
        Object obj5 = this.f40456e;
        Object obj6 = this.f40455d;
        char c10 = 1;
        switch (this.f40452a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    HashMap<String, String> map = PlaylistEditFragment.f40032e;
                    PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj4;
                    boolean z10 = playlistEditFragment.m15517A1().getTitleToShow().getValue().length() > 0;
                    interfaceC25604n.mo31810P(-1070688350);
                    Object obj7 = (InterfaceC21430a1) obj3;
                    Object obj8 = (InterfaceC4052G) obj6;
                    Object obj9 = (InterfaceC21233l) obj5;
                    boolean zMo31809O = interfaceC25604n.mo31809O(obj7) | interfaceC25604n.mo31797C(playlistEditFragment) | interfaceC25604n.mo31797C(obj8) | interfaceC25604n.mo31809O(obj9);
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        Object c11016q1 = new C11016q1(obj7, playlistEditFragment, obj8, obj9, 0);
                        interfaceC25604n.mo31830t(c11016q1);
                        objMo31795A = c11016q1;
                    }
                    interfaceC25604n.mo31804J();
                    C24329I.m30538c(z10, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C23957N1.m30300b((InterfaceC21222a) obj4, (InterfaceC4280i) obj3, true, null, null, C1853i.m3073c(-1301085432, true, new C15447l1((C9743d) obj6, c10 == true ? 1 : 0, (String) obj5), interfaceC25604n2), interfaceC25604n2, 1572864, 56);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
