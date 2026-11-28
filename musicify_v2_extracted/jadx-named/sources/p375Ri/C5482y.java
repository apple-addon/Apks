package p375Ri;

import bi.C10083v;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p476Wi.InterfaceC7507u;
import p495Xi.C7849a;
import p754lj.C20408b;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25488p;
import p980yi.C25499y;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5482y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18685a;

    /* JADX INFO: renamed from: b */
    public final Object f18686b;

    public /* synthetic */ C5482y(Object obj, int i10) {
        this.f18685a = i10;
        this.f18686b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18685a) {
            case 0:
                HashMap map = new HashMap();
                C5483z c5483z = (C5483z) this.f18686b;
                c5483z.getClass();
                for (Map.Entry entry : ((Map) C0767v.m1395f(c5483z.f18691k, C5483z.f18687H[0])).entrySet()) {
                    String str = (String) entry.getKey();
                    InterfaceC7507u interfaceC7507u = (InterfaceC7507u) entry.getValue();
                    C20408b c20408bM26898c = C20408b.m26898c(str);
                    C7849a c7849aMo4766b = interfaceC7507u.mo4766b();
                    int i10 = C5483z.a.f18695a[c7849aMo4766b.f26786a.ordinal()];
                    if (i10 == 1) {
                        String str2 = c7849aMo4766b.f26786a == C7849a.a.MULTIFILE_CLASS_PART ? c7849aMo4766b.f26791f : null;
                        if (str2 != null) {
                            map.put(c20408bM26898c, C20408b.m26898c(str2));
                        }
                    } else if (i10 == 2) {
                        map.put(c20408bM26898c, c20408bM26898c);
                    }
                }
                return map;
            default:
                C25499y.a aVar = (C25499y.a) this.f18686b;
                Collection<AbstractC25488p<?>> collectionM31637a = aVar.m31637a();
                InterfaceC23823l<Object> interfaceC23823l = C25499y.a.f87704n[10];
                Object objInvoke = aVar.f87711i.invoke();
                C19981l.m26524f(objInvoke, "getValue(...)");
                return C10083v.m14465u0((Collection) objInvoke, collectionM31637a);
        }
    }
}
