package Ub;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p024b0.L0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C7015c> f22593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map<String, L0> f22596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f22597e;

    public m(List<C7015c> list, int i10, int i11, Map<String, L0> map, InterfaceC6996r0 interfaceC6996r0) {
        this.f22593a = list;
        this.f22594b = i10;
        this.f22595c = i11;
        this.f22596d = map;
        this.f22597e = interfaceC6996r0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p.d(this.f22593a, this.f22597e.p(), this.f22594b, this.f22595c, this.f22596d, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
