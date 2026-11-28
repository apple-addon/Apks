package W;

import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24618a;

    public /* synthetic */ t0(int i10) {
        this.f24618a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24618a) {
            case 0:
                Map<String, List<Object>> mapC = ((v0) obj2).c();
                if (mapC.isEmpty()) {
                    return null;
                }
                return mapC;
            case 1:
                ((p236l3.a) obj).f25533b = (p236l3.f) obj2;
                return Unit.f62964a;
            default:
                K1.l lVar = (K1.l) obj2;
                return p042bi.o.p(Float.valueOf(lVar.f9882a), Float.valueOf(lVar.f9883b));
        }
    }
}
