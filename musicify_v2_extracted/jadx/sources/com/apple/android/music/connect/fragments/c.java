package com.apple.android.music.connect.fragments;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p446w0.C6380c0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReportConcernFragment f42955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Map.Entry<String, String>> f42956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42957c;

    /* JADX WARN: Multi-variable type inference failed */
    public c(ReportConcernFragment reportConcernFragment, List<? extends Map.Entry<String, String>> list, int i10) {
        this.f42955a = reportConcernFragment;
        this.f42956b = list;
        this.f42957c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = ReportConcernFragment.f42932c;
            final ReportConcernFragment reportConcernFragment = this.f42955a;
            String str = (String) p333q3.b.c(reportConcernFragment.t1().getSelectedConcernFlow(), interfaceC6988n2).getValue();
            final List<Map.Entry<String, String>> list = this.f42956b;
            final int i11 = this.f42957c;
            boolean zC = l.c(str, list.get(i11).getKey());
            interfaceC6988n2.P(-1396057677);
            boolean zC2 = interfaceC6988n2.C(reportConcernFragment) | interfaceC6988n2.C(list) | interfaceC6988n2.e(i11);
            Object objA = interfaceC6988n2.A();
            if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: com.apple.android.music.connect.fragments.b
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i12 = ReportConcernFragment.f42932c;
                        reportConcernFragment.t1().notifyConcernSelected(zBooleanValue ? (String) ((Map.Entry) list.get(i11)).getKey() : null);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            C6380c0.a(zC, (p308oi.l) objA, null, false, null, interfaceC6988n2, 0, 60);
        }
        return Unit.f62964a;
    }
}
