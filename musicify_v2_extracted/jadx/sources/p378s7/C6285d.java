package p378s7;

import Ba.C;
import java.util.List;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: s7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6285d implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C.d> f75359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f75360b;

    public C6285d(List list, a aVar) {
        this.f75359a = list;
        this.f75360b = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C.f988a.a(this.f75359a, this.f75360b, null, null, interfaceC6988n2, 24576, 0);
        }
        return Unit.f62964a;
    }
}
