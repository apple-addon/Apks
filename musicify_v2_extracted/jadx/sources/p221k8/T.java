package p221k8;

import Ba.C;
import java.util.List;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C.d> f62172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f62173b;

    public T(List<C.d> list, a<Unit> aVar) {
        this.f62172a = list;
        this.f62173b = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C.f988a.a(this.f62172a, this.f62173b, null, null, interfaceC6988n2, 24576, 12);
        }
        return Unit.f62964a;
    }
}
