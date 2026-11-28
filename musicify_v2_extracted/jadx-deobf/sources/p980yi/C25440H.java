package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10075n;
import fj.C18499q;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC19972c;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import kotlin.jvm.internal.InterfaceC19978i;
import la.C20236f0;
import p1001zi.AbstractC25940i;
import p1001zi.InterfaceC25939h;
import p106Ei.C1162q;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p122Fd.C1417d;
import p149Gj.C1727r;
import p258M5.C3624c;
import p273N.C3774d;
import p294O0.InterfaceC4280i;
import p659gj.C18789h;
import p659gj.C18791j;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21223b;
import p803oi.InterfaceC21224c;
import p803oi.InterfaceC21225d;
import p803oi.InterfaceC21226e;
import p803oi.InterfaceC21227f;
import p803oi.InterfaceC21228g;
import p803oi.InterfaceC21229h;
import p803oi.InterfaceC21230i;
import p803oi.InterfaceC21231j;
import p803oi.InterfaceC21232k;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21234m;
import p803oi.InterfaceC21235n;
import p803oi.InterfaceC21236o;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p803oi.InterfaceC21240s;
import p803oi.InterfaceC21241t;
import p803oi.InterfaceC21242u;
import p803oi.InterfaceC21243v;
import p803oi.InterfaceC21244w;
import p903uj.AbstractC23607z;
import p903uj.C23568b0;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25440H extends AbstractC25488p<Object> implements InterfaceC19978i<Object>, InterfaceC23818g<Object>, InterfaceC21222a, InterfaceC21233l, InterfaceC21223b, InterfaceC21224c, InterfaceC21225d, InterfaceC21226e, InterfaceC21227f, InterfaceC21228g, InterfaceC21229h, InterfaceC21230i, InterfaceC21231j, InterfaceC21232k, InterfaceC21237p, InterfaceC21234m, InterfaceC21235n, InterfaceC21236o, InterfaceC21238q, InterfaceC21239r, InterfaceC21240s, InterfaceC21241t, InterfaceC21242u, InterfaceC21243v, InterfaceC21244w {

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f87556y = {C19965G.f64588a.mo26499g(new C19993x(C25440H.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: g */
    public final AbstractC25437E f87557g;

    /* JADX INFO: renamed from: h */
    public final String f87558h;

    /* JADX INFO: renamed from: j */
    public final Object f87559j;

    /* JADX INFO: renamed from: k */
    public final C25477j0.a f87560k;

    /* JADX INFO: renamed from: l */
    public final Object f87561l;

    /* JADX INFO: renamed from: x */
    public final Object f87562x;

    public C25440H(AbstractC25437E abstractC25437E, String str, String str2, InterfaceC1168v interfaceC1168v, Object obj) {
        this.f87557g = abstractC25437E;
        this.f87558h = str2;
        this.f87559j = obj;
        this.f87560k = C25477j0.m31609a(interfaceC1168v, new C25438F(this, str));
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87561l = C8535l.m11030a(enumC8536m, new C25439G(this));
        this.f87562x = C8535l.m11030a(enumC8536m, new C23568b0(this, 1));
    }

    public final boolean equals(Object obj) {
        C25440H c25440hM31623b = C25489p0.m31623b(obj);
        return c25440hM31623b != null && C19981l.m26521c(this.f87557g, c25440hM31623b.f87557g) && getName().equals(c25440hM31623b.getName()) && C19981l.m26521c(this.f87558h, c25440hM31623b.f87558h) && C19981l.m26521c(this.f87559j, c25440hM31623b.f87559j);
    }

    @Override // kotlin.jvm.internal.InterfaceC19978i
    public final int getArity() {
        return C1727r.m2956f(mo31585n());
    }

    @Override // vi.InterfaceC23814c
    public final String getName() {
        String strM24185e = mo31588r().getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return strM24185e;
    }

    public final int hashCode() {
        return this.f87558h.hashCode() + ((getName().hashCode() + (this.f87557g.hashCode() * 31)) * 31);
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // vi.InterfaceC23818g
    public final boolean isExternal() {
        return mo31588r().isExternal();
    }

    @Override // vi.InterfaceC23818g
    public final boolean isInfix() {
        return mo31588r().isInfix();
    }

    @Override // vi.InterfaceC23818g
    public final boolean isInline() {
        return mo31588r().isInline();
    }

    @Override // vi.InterfaceC23818g
    public final boolean isOperator() {
        return mo31588r().isOperator();
    }

    @Override // vi.InterfaceC23814c
    public final boolean isSuspend() {
        return mo31588r().isSuspend();
    }

    @Override // p803oi.InterfaceC21243v
    /* JADX INFO: renamed from: j */
    public final Object mo3069j(String str, Boolean bool, C3774d c3774d, Object obj, Object obj2, InterfaceC25604n interfaceC25604n, Integer num) {
        return call(InterfaceC4280i.a.f14547a, str, bool, c3774d, obj, obj2, interfaceC25604n, num);
    }

    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Object mo3070k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: n */
    public final InterfaceC25939h<?> mo31585n() {
        return (InterfaceC25939h) this.f87561l.getValue();
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: o */
    public final AbstractC25437E mo31586o() {
        return this.f87557g;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: p */
    public final InterfaceC25939h<?> mo31587p() {
        return (InterfaceC25939h) this.f87562x.getValue();
    }

    public final String toString() {
        C18499q c18499q = C25483m0.f87671a;
        return C25483m0.m31613b(mo31588r());
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: u */
    public final boolean mo31589u() {
        return this.f87559j != AbstractC19972c.NO_RECEIVER;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC25940i<Constructor<?>> m31590v(Constructor<?> constructor, InterfaceC1168v interfaceC1168v, boolean z10) {
        Object obj = this.f87559j;
        Class<?> cls = null;
        if (!z10) {
            InterfaceC1136d interfaceC1136d = interfaceC1168v instanceof InterfaceC1136d ? (InterfaceC1136d) interfaceC1168v : null;
            if (interfaceC1136d != null && !C1162q.m1920e(interfaceC1136d.getVisibility())) {
                InterfaceC1138e interfaceC1138eMo1878b0 = interfaceC1136d.mo1878b0();
                C19981l.m26524f(interfaceC1138eMo1878b0, "getConstructedClass(...)");
                if (!C18791j.m24950f(interfaceC1138eMo1878b0) && !C18789h.m24941q(interfaceC1136d.mo1878b0())) {
                    List<InterfaceC1157n0> listMo1855g = interfaceC1136d.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    List<InterfaceC1157n0> list = listMo1855g;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            AbstractC23607z type = ((InterfaceC1157n0) it.next()).getType();
                            C19981l.m26524f(type, "getType(...)");
                            if (C3624c.m5635f(type)) {
                                if (mo31589u()) {
                                    return new AbstractC25940i.a(constructor, C1417d.m2438c(obj, mo31588r()));
                                }
                                C19981l.m26525g(constructor, "constructor");
                                Class<?> declaringClass = constructor.getDeclaringClass();
                                C19981l.m26524f(declaringClass, "getDeclaringClass(...)");
                                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                C19981l.m26524f(genericParameterTypes, "getGenericParameterTypes(...)");
                                return new AbstractC25940i.b(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : C20236f0.m26732n(genericParameterTypes, 0, genericParameterTypes.length - 1)));
                            }
                        }
                    }
                }
            }
        }
        if (mo31589u()) {
            return new AbstractC25940i.c(constructor, C1417d.m2438c(obj, mo31588r()));
        }
        C19981l.m26525g(constructor, "constructor");
        Class<?> declaringClass2 = constructor.getDeclaringClass();
        C19981l.m26524f(declaringClass2, "getDeclaringClass(...)");
        Class<?> declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        if (declaringClass4 != null && !Modifier.isStatic(declaringClass3.getModifiers())) {
            cls = declaringClass4;
        }
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        C19981l.m26524f(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new AbstractC25940i.d(constructor, declaringClass2, cls, genericParameterTypes2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX INFO: renamed from: w */
    public final AbstractC25940i.g m31591w(Method method, boolean z10) {
        AbstractC23607z type;
        if (!mo31589u()) {
            return new AbstractC25940i.g.C26312g(method);
        }
        InterfaceC1127X interfaceC1127XMo1852L = mo31588r().mo1852L();
        Object objM2438c = this.f87559j;
        if (interfaceC1127XMo1852L == null || (type = interfaceC1127XMo1852L.getType()) == null || !C18791j.m24947c(type)) {
            objM2438c = C1417d.m2438c(objM2438c, mo31588r());
        } else {
            Class<?>[] parameterTypes = method.getParameterTypes();
            C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) C10075n.m14359S(parameterTypes);
            if (cls == null || !cls.isInterface()) {
                objM2438c = C1417d.m2438c(objM2438c, mo31588r());
            }
        }
        return new AbstractC25940i.g.c(method, z10, objM2438c);
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1168v mo31588r() {
        InterfaceC23823l<Object> interfaceC23823l = f87556y[0];
        Object objInvoke = this.f87560k.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        return (InterfaceC1168v) objInvoke;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C25440H(AbstractC25437E container, InterfaceC1168v descriptor) {
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        String strM24185e = descriptor.getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        this(container, strM24185e, C25485n0.m31618c(descriptor).mo31608a(), descriptor, AbstractC19972c.NO_RECEIVER);
    }
}
