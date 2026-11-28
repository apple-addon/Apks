package p903uj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1144h;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23540A implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23563Y f78748a;

    /* JADX INFO: renamed from: b */
    public final List f78749b;

    public C23540A(InterfaceC23563Y interfaceC23563Y, List list, C23561W c23561w, boolean z10) {
        this.f78748a = interfaceC23563Y;
        this.f78749b = list;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        AbstractC23843g refiner = (AbstractC23843g) obj;
        C19981l.m26525g(refiner, "refiner");
        InterfaceC1144h interfaceC1144hMo1235d = this.f78748a.mo1235d();
        if (interfaceC1144hMo1235d != null) {
            refiner.mo30240f(interfaceC1144hMo1235d);
        }
        return null;
    }
}
