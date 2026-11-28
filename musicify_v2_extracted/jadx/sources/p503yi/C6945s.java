package p503yi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import java.lang.reflect.Type;
import kotlin.jvm.internal.l;
import p042bi.n;
import p308oi.a;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: yi.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6945s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC6333z f85787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6951y.a f85788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6951y f85789c;

    public C6945s(AbstractC6333z abstractC6333z, C6951y.a aVar, C6951y c6951y) {
        this.f85787a = abstractC6333z;
        this.f85788b = aVar;
        this.f85789c = c6951y;
    }

    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC1075h interfaceC1075hD = this.f85787a.n0().d();
        if (!(interfaceC1075hD instanceof InterfaceC1072e)) {
            throw new h0("Supertype not a class: " + interfaceC1075hD);
        }
        Class<?> clsK = p0.k((InterfaceC1072e) interfaceC1075hD);
        C6951y.a aVar = this.f85788b;
        if (clsK == null) {
            throw new h0("Unsupported superclass of " + aVar + ": " + interfaceC1075hD);
        }
        C6951y c6951y = this.f85789c;
        boolean zC = l.c(c6951y.f85799b.getSuperclass(), clsK);
        Class<T> cls = c6951y.f85799b;
        if (zC) {
            Type genericSuperclass = cls.getGenericSuperclass();
            l.d(genericSuperclass);
            return genericSuperclass;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        l.f(interfaces, "getInterfaces(...)");
        int iY = n.Y(interfaces, clsK);
        if (iY >= 0) {
            Type type = cls.getGenericInterfaces()[iY];
            l.d(type);
            return type;
        }
        throw new h0("No superclass of " + aVar + " in Java reflection for " + interfaceC1075hD);
    }
}
