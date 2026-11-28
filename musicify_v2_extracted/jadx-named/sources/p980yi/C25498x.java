package p980yi;

import bi.C10077p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25498x implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25499y.a f87699a;

    /* JADX INFO: renamed from: b */
    public final C25499y f87700b;

    public C25498x(C25499y.a aVar, C25499y c25499y) {
        this.f87699a = aVar;
        this.f87700b = c25499y;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List<InterfaceC1143g0> listMo1230n = this.f87699a.m31638b().mo1230n();
        C19981l.m26524f(listMo1230n, "getDeclaredTypeParameters(...)");
        List<InterfaceC1143g0> list = listMo1230n;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (InterfaceC1143g0 interfaceC1143g0 : list) {
            C19981l.m26522d(interfaceC1143g0);
            arrayList.add(new C25469f0(this.f87700b, interfaceC1143g0));
        }
        return arrayList;
    }
}
