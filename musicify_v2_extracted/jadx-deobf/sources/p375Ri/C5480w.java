package p375Ri;

import bi.C10056H;
import bi.C10083v;
import bi.C10084w;
import dj.C18163b;
import dj.C18164c;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p476Wi.C7506t;
import p476Wi.InterfaceC7507u;
import p754lj.C20408b;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25488p;
import p980yi.C25499y;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5480w implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18681a;

    /* JADX INFO: renamed from: b */
    public final Object f18682b;

    public /* synthetic */ C5480w(Object obj, int i10) {
        this.f18681a = i10;
        this.f18682b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18681a) {
            case 0:
                C5483z c5483z = (C5483z) this.f18682b;
                c5483z.f18689h.f16106a.f16082l.mo9963a(c5483z.f6477e.f58406a.f58409a);
                ArrayList arrayList = new ArrayList();
                C10084w c10084w = C10084w.f36818a;
                while (c10084w.hasNext()) {
                    String str = (String) c10084w.next();
                    C18164c c18164c = new C18164c(C20408b.m26898c(str).f66193a.replace('/', '.'));
                    InterfaceC7507u interfaceC7507uM9957a = C7506t.m9957a(c5483z.f18689h.f16106a.f16073c, new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f()), c5483z.f18690j);
                    Pair pair = interfaceC7507uM9957a != null ? new Pair(str, interfaceC7507uM9957a) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return C10056H.m14330y(arrayList);
            default:
                C25499y.a aVar = (C25499y.a) this.f18682b;
                Collection<AbstractC25488p<?>> collectionM31637a = aVar.m31637a();
                InterfaceC23823l<Object> interfaceC23823l = C25499y.a.f87704n[11];
                Object objInvoke = aVar.f87712j.invoke();
                C19981l.m26524f(objInvoke, "getValue(...)");
                return C10083v.m14465u0((Collection) objInvoke, collectionM31637a);
        }
    }
}
