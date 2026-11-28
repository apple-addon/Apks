package com.apple.android.music.connect.fragments;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p920w0.C24062c0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.connect.fragments.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12306c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ReportConcernFragment f44163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<Map.Entry<String, String>> f44164b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f44165c;

    /* JADX WARN: Multi-variable type inference failed */
    public C12306c(ReportConcernFragment reportConcernFragment, List<? extends Map.Entry<String, String>> list, int i10) {
        this.f44163a = reportConcernFragment;
        this.f44164b = list;
        this.f44165c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = ReportConcernFragment.f44140c;
            final ReportConcernFragment reportConcernFragment = this.f44163a;
            String str = (String) C21844b.m28510c(reportConcernFragment.m16234t1().getSelectedConcernFlow(), interfaceC25604n2).getValue();
            final List<Map.Entry<String, String>> list = this.f44164b;
            final int i11 = this.f44165c;
            boolean zM26521c = C19981l.m26521c(str, list.get(i11).getKey());
            interfaceC25604n2.mo31810P(-1396057677);
            boolean zMo31797C = interfaceC25604n2.mo31797C(reportConcernFragment) | interfaceC25604n2.mo31797C(list) | interfaceC25604n2.mo31815e(i11);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: com.apple.android.music.connect.fragments.b
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i12 = ReportConcernFragment.f44140c;
                        reportConcernFragment.m16234t1().notifyConcernSelected(zBooleanValue ? (String) ((Map.Entry) list.get(i11)).getKey() : null);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C24062c0.m30361a(zM26521c, (InterfaceC21233l) objMo31795A, null, false, null, interfaceC25604n2, 0, 60);
        }
        return Unit.f64582a;
    }
}
