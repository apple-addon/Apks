package p426uj;

import Ei.InterfaceC1075h;
import java.util.List;
import p308oi.l;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f76992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f76993b;

    public A(Y y10, List list, W w, boolean z10) {
        this.f76992a = y10;
        this.f76993b = list;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        g refiner = (g) obj;
        kotlin.jvm.internal.l.g(refiner, "refiner");
        InterfaceC1075h interfaceC1075hD = this.f76992a.d();
        if (interfaceC1075hD != null) {
            refiner.f(interfaceC1075hD);
        }
        return null;
    }
}
