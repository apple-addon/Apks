package p980yi;

import bi.C10083v;
import bi.C10085x;
import dj.C18163b;
import dj.C18164c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p037Bf.C0382d;
import p106Ei.InterfaceC1108D;
import p168Hi.C2029u;
import p210Ji.C2929a;
import p210Ji.C2934f;
import p210Ji.C2938j;
import p231Ki.C3361f;
import p476Wi.C7499m;
import p476Wi.C7506t;
import p476Wi.InterfaceC7507u;
import p495Xi.C7849a;
import p754lj.C20408b;
import p782nj.C20887b;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import sj.C23229t;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25448P implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25452U.a f87573a;

    public C25448P(C25452U.a aVar) {
        this.f87573a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        ?? M568l;
        C25452U.a aVar = this.f87573a;
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = C25452U.a.f87581g[0];
        C2934f c2934f = (C2934f) aVar.f87582c.invoke();
        if (c2934f == null) {
            return InterfaceC20897l.b.f67795b;
        }
        InterfaceC23823l<Object> interfaceC23823l2 = AbstractC25437E.a.f87549b[0];
        Object objInvoke = aVar.f87550a.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        C2929a c2929a = ((C2938j) objInvoke).f9531b;
        ConcurrentHashMap<C18163b, InterfaceC20897l> concurrentHashMap = c2929a.f9520c;
        Class<?> cls = c2934f.f9524a;
        C18163b c18163bM5235a = C3361f.m5235a(cls);
        InterfaceC20897l interfaceC20897l = concurrentHashMap.get(c18163bM5235a);
        if (interfaceC20897l == null) {
            C18163b c18163bM5235a2 = C3361f.m5235a(cls);
            C7849a c7849a = c2934f.f9525b;
            C7849a.a aVar2 = c7849a.f26786a;
            C7849a.a aVar3 = C7849a.a.MULTIFILE_CLASS;
            C7499m c7499m = c2929a.f9518a;
            if (aVar2 == aVar3) {
                String[] strArr = aVar2 == aVar3 ? c7849a.f26788c : null;
                List listM26722d = strArr != null ? C20236f0.m26722d(strArr) : null;
                if (listM26722d == null) {
                    listM26722d = C10085x.f36819a;
                }
                M568l = new ArrayList();
                Iterator it = listM26722d.iterator();
                while (it.hasNext()) {
                    C18164c c18164c = new C18164c(C20408b.m26898c((String) it.next()).f66193a.replace('/', '.'));
                    InterfaceC7507u interfaceC7507uM9957a = C7506t.m9957a(c2929a.f9519b, new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f()), C0382d.m653d(c7499m.m9948c().f76157c));
                    if (interfaceC7507uM9957a != null) {
                        M568l.add(interfaceC7507uM9957a);
                    }
                }
            } else {
                M568l = C0354c.m568l(c2934f);
            }
            InterfaceC1108D interfaceC1108D = c7499m.m9948c().f76156b;
            C18164c c18164c2 = c18163bM5235a2.f58402a;
            C2029u c2029u = new C2029u(interfaceC1108D, c18164c2);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((Iterable) M568l).iterator();
            while (it2.hasNext()) {
                C23229t c23229tM9946a = c7499m.m9946a(c2029u, (InterfaceC7507u) it2.next());
                if (c23229tM9946a != null) {
                    arrayList.add(c23229tM9946a);
                }
            }
            InterfaceC20897l interfaceC20897lM27458a = C20887b.a.m27458a("package " + c18164c2 + " (" + c2934f + ')', C10083v.m14426M0(arrayList));
            InterfaceC20897l interfaceC20897lPutIfAbsent = concurrentHashMap.putIfAbsent(c18163bM5235a, interfaceC20897lM27458a);
            interfaceC20897l = interfaceC20897lPutIfAbsent == null ? interfaceC20897lM27458a : interfaceC20897lPutIfAbsent;
        }
        C19981l.m26524f(interfaceC20897l, "getOrPut(...)");
        return interfaceC20897l;
    }
}
