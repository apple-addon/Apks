package p084Di;

import bi.C10083v;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.InterfaceC0412c;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Di.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0883f implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C0883f f2922a = new C0883f();

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC1108D module = (InterfaceC1108D) obj;
        C0884g.a aVar = C0884g.f2923d;
        C19981l.m26525g(module, "module");
        List<InterfaceC1113I> listMo1839f0 = module.mo1817o0(C0884g.f2925f).mo1839f0();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listMo1839f0) {
            if (obj2 instanceof InterfaceC0412c) {
                arrayList.add(obj2);
            }
        }
        return (InterfaceC0412c) C10083v.m14446b0(arrayList);
    }
}
