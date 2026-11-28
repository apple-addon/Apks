package p980yi;

import bi.C10075n;
import java.lang.reflect.Type;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: yi.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25493s implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final AbstractC23607z f87690a;

    /* JADX INFO: renamed from: b */
    public final C25499y.a f87691b;

    /* JADX INFO: renamed from: c */
    public final C25499y f87692c;

    public C25493s(AbstractC23607z abstractC23607z, C25499y.a aVar, C25499y c25499y) {
        this.f87690a = abstractC23607z;
        this.f87691b = aVar;
        this.f87692c = c25499y;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC1144h interfaceC1144hMo1235d = this.f87690a.mo25157n0().mo1235d();
        if (!(interfaceC1144hMo1235d instanceof InterfaceC1138e)) {
            throw new C25473h0("Supertype not a class: " + interfaceC1144hMo1235d);
        }
        Class<?> clsM31632k = C25489p0.m31632k((InterfaceC1138e) interfaceC1144hMo1235d);
        C25499y.a aVar = this.f87691b;
        if (clsM31632k == null) {
            throw new C25473h0("Unsupported superclass of " + aVar + ": " + interfaceC1144hMo1235d);
        }
        C25499y c25499y = this.f87692c;
        boolean zM26521c = C19981l.m26521c(c25499y.f87702b.getSuperclass(), clsM31632k);
        Class<T> cls = c25499y.f87702b;
        if (zM26521c) {
            Type genericSuperclass = cls.getGenericSuperclass();
            C19981l.m26522d(genericSuperclass);
            return genericSuperclass;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        C19981l.m26524f(interfaces, "getInterfaces(...)");
        int iM14365Y = C10075n.m14365Y(interfaces, clsM31632k);
        if (iM14365Y >= 0) {
            Type type = cls.getGenericInterfaces()[iM14365Y];
            C19981l.m26522d(type);
            return type;
        }
        throw new C25473h0("No superclass of " + aVar + " in Java reflection for " + interfaceC1144hMo1235d);
    }
}
