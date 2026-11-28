package Ub;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p024b0.L0;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C7015c> f22598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map<String, L0> f22601d;

    public n(List<C7015c> list, int i10, int i11, Map<String, L0> map) {
        this.f22598a = list;
        this.f22599b = i10;
        this.f22600c = i11;
        this.f22601d = map;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p.f(this.f22598a, this.f22599b, this.f22600c, this.f22601d, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
