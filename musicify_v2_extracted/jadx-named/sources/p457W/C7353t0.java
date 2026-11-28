package p457W;

import bi.C10076o;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p214K1.C3080l;
import p743l3.C20120a;
import p743l3.C20125f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: W.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7353t0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24940a;

    public /* synthetic */ C7353t0(int i10) {
        this.f24940a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24940a) {
            case 0:
                Map<String, List<Object>> mapMo5329c = ((C7357v0) obj2).mo5329c();
                if (mapMo5329c.isEmpty()) {
                    return null;
                }
                return mapMo5329c;
            case 1:
                ((C20120a) obj).f25878b = (C20125f) obj2;
                return Unit.f64582a;
            default:
                C3080l c3080l = (C3080l) obj2;
                return C10076o.m14386p(Float.valueOf(c3080l.f9994a), Float.valueOf(c3080l.f9995b));
        }
    }
}
