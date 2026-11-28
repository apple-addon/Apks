package Sb;

import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2246n2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Ba.C.d> f20333a;

    public C2246n2(List<Ba.C.d> list) {
        this.f20333a = list;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Ba.C.f988a.a(this.f20333a, null, null, null, interfaceC6988n2, 24576, 14);
        }
        return Unit.f62964a;
    }
}
