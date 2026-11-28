package Ri;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p503yi.AbstractC6943p;
import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18446b;

    public /* synthetic */ y(Object obj, int i10) {
        this.f18445a = i10;
        this.f18446b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18445a) {
            case 0:
                HashMap map = new HashMap();
                z zVar = (z) this.f18446b;
                zVar.getClass();
                for (Map.Entry entry : ((Map) D1.v.f(zVar.f18451k, z.f18447H[0])).entrySet()) {
                    String str = (String) entry.getKey();
                    Wi.u uVar = (Wi.u) entry.getValue();
                    p249lj.b bVarC = p249lj.b.c(str);
                    Xi.a aVarB = uVar.b();
                    int i10 = z.a.f18454a[aVarB.f26433a.ordinal()];
                    if (i10 == 1) {
                        String str2 = aVarB.f26433a == Xi.a.EnumC0281a.MULTIFILE_CLASS_PART ? aVarB.f26438f : null;
                        if (str2 != null) {
                            map.put(bVarC, p249lj.b.c(str2));
                        }
                    } else if (i10 == 2) {
                        map.put(bVarC, bVarC);
                    }
                }
                return map;
            default:
                C6951y.a aVar = (C6951y.a) this.f18446b;
                Collection<AbstractC6943p<?>> collectionA = aVar.a();
                p445vi.l<Object> lVar = C6951y.a.f85801n[10];
                Object objInvoke = aVar.f85808i.invoke();
                kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
                return p042bi.v.u0((Collection) objInvoke, collectionA);
        }
    }
}
