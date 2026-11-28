package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import bj.C10088a;
import dj.C18163b;
import fj.C18499q;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19972c;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p084Di.C0892o;
import p1001zi.InterfaceC25939h;
import p106Ei.InterfaceC1123T;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1125V;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1132b;
import p122Fd.C1417d;
import p150H.C1787a;
import p168Hi.C1995T;
import p195J3.C2448C;
import p291Ni.C4038y;
import p552aj.InterfaceC8552c;
import p782nj.C20903r;
import p937wi.C24711b;
import p959xi.C25187a;
import sj.C23213d;
import sj.C23214e;
import sj.C23215f;
import vi.InterfaceC23818g;
import vi.InterfaceC23819h;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25459a0<V> extends AbstractC25488p<V> implements InterfaceC23823l<V> {

    /* JADX INFO: renamed from: y */
    public static final Object f87606y = new Object();

    /* JADX INFO: renamed from: g */
    public final AbstractC25437E f87607g;

    /* JADX INFO: renamed from: h */
    public final String f87608h;

    /* JADX INFO: renamed from: j */
    public final String f87609j;

    /* JADX INFO: renamed from: k */
    public final Object f87610k;

    /* JADX INFO: renamed from: l */
    public final Object f87611l;

    /* JADX INFO: renamed from: x */
    public final C25477j0.a<InterfaceC1124U> f87612x;

    /* JADX INFO: renamed from: yi.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<PropertyType, ReturnType> extends AbstractC25488p<ReturnType> implements InterfaceC23818g<ReturnType>, InterfaceC23823l.a<PropertyType> {
        @Override // vi.InterfaceC23818g
        public final boolean isExternal() {
            return mo31599v().isExternal();
        }

        @Override // vi.InterfaceC23818g
        public final boolean isInfix() {
            return mo31599v().isInfix();
        }

        @Override // vi.InterfaceC23818g
        public final boolean isInline() {
            return mo31599v().isInline();
        }

        @Override // vi.InterfaceC23818g
        public final boolean isOperator() {
            return mo31599v().isOperator();
        }

        @Override // vi.InterfaceC23814c
        public final boolean isSuspend() {
            return mo31599v().isSuspend();
        }

        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: o */
        public final AbstractC25437E mo31586o() {
            return mo31593w().f87607g;
        }

        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: p */
        public final InterfaceC25939h<?> mo31587p() {
            return null;
        }

        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: u */
        public final boolean mo31589u() {
            return mo31593w().mo31589u();
        }

        /* JADX INFO: renamed from: v */
        public abstract InterfaceC1123T mo31599v();

        /* JADX INFO: renamed from: w */
        public abstract AbstractC25459a0<PropertyType> mo31593w();
    }

    /* JADX INFO: renamed from: yi.a0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<V> extends a<V, V> implements InterfaceC23823l.b<V> {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f87613j = {C19965G.f64588a.mo26499g(new C19993x(b.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: g */
        public final C25477j0.a f87614g = C25477j0.m31609a(null, new C23213d(this, 1));

        /* JADX INFO: renamed from: h */
        public final Object f87615h = C8535l.m11030a(EnumC8536m.PUBLICATION, new C4038y(this, 2));

        public final boolean equals(Object obj) {
            return (obj instanceof b) && C19981l.m26521c(mo31593w(), ((b) obj).mo31593w());
        }

        @Override // vi.InterfaceC23814c
        public final String getName() {
            return C1787a.m3020f(new StringBuilder("<get-"), mo31593w().f87608h, '>');
        }

        public final int hashCode() {
            return mo31593w().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: n */
        public final InterfaceC25939h<?> mo31585n() {
            return (InterfaceC25939h) this.f87615h.getValue();
        }

        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: r */
        public final InterfaceC1132b mo31588r() {
            InterfaceC23823l<Object> interfaceC23823l = f87613j[0];
            Object objInvoke = this.f87614g.invoke();
            C19981l.m26524f(objInvoke, "getValue(...)");
            return (InterfaceC1125V) objInvoke;
        }

        public final String toString() {
            return "getter of " + mo31593w();
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: v */
        public final InterfaceC1123T mo31599v() {
            InterfaceC23823l<Object> interfaceC23823l = f87613j[0];
            Object objInvoke = this.f87614g.invoke();
            C19981l.m26524f(objInvoke, "getValue(...)");
            return (InterfaceC1125V) objInvoke;
        }
    }

    /* JADX INFO: renamed from: yi.a0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<V> extends a<V, Unit> implements InterfaceC23819h.a<V> {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f87616j = {C19965G.f64588a.mo26499g(new C19993x(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: g */
        public final C25477j0.a f87617g = C25477j0.m31609a(null, new C23214e(this, 1));

        /* JADX INFO: renamed from: h */
        public final Object f87618h = C8535l.m11030a(EnumC8536m.PUBLICATION, new C23215f(this, 1));

        public final boolean equals(Object obj) {
            return (obj instanceof c) && C19981l.m26521c(mo31593w(), ((c) obj).mo31593w());
        }

        @Override // vi.InterfaceC23814c
        public final String getName() {
            return C1787a.m3020f(new StringBuilder("<set-"), mo31593w().f87608h, '>');
        }

        public final int hashCode() {
            return mo31593w().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: n */
        public final InterfaceC25939h<?> mo31585n() {
            return (InterfaceC25939h) this.f87618h.getValue();
        }

        @Override // p980yi.AbstractC25488p
        /* JADX INFO: renamed from: r */
        public final InterfaceC1132b mo31588r() {
            InterfaceC23823l<Object> interfaceC23823l = f87616j[0];
            Object objInvoke = this.f87617g.invoke();
            C19981l.m26524f(objInvoke, "getValue(...)");
            return (InterfaceC1126W) objInvoke;
        }

        public final String toString() {
            return "setter of " + mo31593w();
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: v */
        public final InterfaceC1123T mo31599v() {
            InterfaceC23823l<Object> interfaceC23823l = f87616j[0];
            Object objInvoke = this.f87617g.invoke();
            C19981l.m26524f(objInvoke, "getValue(...)");
            return (InterfaceC1126W) objInvoke;
        }
    }

    public AbstractC25459a0(AbstractC25437E abstractC25437E, String str, String str2, C1995T c1995t, Object obj) {
        this.f87607g = abstractC25437E;
        this.f87608h = str;
        this.f87609j = str2;
        this.f87610k = obj;
        this.f87611l = C8535l.m11030a(EnumC8536m.PUBLICATION, new C20903r(this, 2));
        this.f87612x = C25477j0.m31609a(c1995t, new C0892o(this, 2));
    }

    public final boolean equals(Object obj) {
        AbstractC25459a0<?> abstractC25459a0M31624c = C25489p0.m31624c(obj);
        return abstractC25459a0M31624c != null && C19981l.m26521c(this.f87607g, abstractC25459a0M31624c.f87607g) && C19981l.m26521c(this.f87608h, abstractC25459a0M31624c.f87608h) && C19981l.m26521c(this.f87609j, abstractC25459a0M31624c.f87609j) && C19981l.m26521c(this.f87610k, abstractC25459a0M31624c.f87610k);
    }

    @Override // vi.InterfaceC23814c
    public final String getName() {
        return this.f87608h;
    }

    public final int hashCode() {
        return this.f87609j.hashCode() + C2448C.m3853a(this.f87607g.hashCode() * 31, 31, this.f87608h);
    }

    @Override // vi.InterfaceC23823l
    public final boolean isConst() {
        return mo31588r().isConst();
    }

    @Override // vi.InterfaceC23823l
    public final boolean isLateinit() {
        return mo31588r().mo1911x0();
    }

    @Override // vi.InterfaceC23814c
    public final boolean isSuspend() {
        return false;
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: n */
    public final InterfaceC25939h<?> mo31585n() {
        return mo31595y().mo31585n();
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: o */
    public final AbstractC25437E mo31586o() {
        return this.f87607g;
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: p */
    public final InterfaceC25939h<?> mo31587p() {
        mo31595y().getClass();
        return null;
    }

    public final String toString() {
        C18499q c18499q = C25483m0.f87671a;
        return C25483m0.m31614c(mo31588r());
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: u */
    public final boolean mo31589u() {
        return this.f87610k != AbstractC19972c.NO_RECEIVER;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: v */
    public final Member m31596v() {
        if (!mo31588r().mo1844C()) {
            return null;
        }
        C18163b c18163b = C25485n0.f87674a;
        AbstractC25480l abstractC25480lM31617b = C25485n0.m31617b(mo31588r());
        if (abstractC25480lM31617b instanceof AbstractC25480l.c) {
            AbstractC25480l.c cVar = (AbstractC25480l.c) abstractC25480lM31617b;
            C10088a.c cVar2 = cVar.f87663c;
            if ((cVar2.f36861b & 16) == 16) {
                C10088a.b bVar = cVar2.f36866g;
                int i10 = bVar.f36850b;
                if ((i10 & 1) != 1 || (i10 & 2) != 2) {
                    return null;
                }
                int i11 = bVar.f36851c;
                InterfaceC8552c interfaceC8552c = cVar.f87664d;
                return this.f87607g.m31576m(interfaceC8552c.mo11043c(i11), interfaceC8552c.mo11043c(bVar.f36852d));
            }
        }
        return (Field) this.f87611l.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final Object m31597w(Member member, Object obj) throws C24711b {
        Object objM31626e;
        try {
            Object obj2 = f87606y;
            if (obj == obj2 && mo31588r().mo1853O() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            if (mo31589u()) {
                objM31626e = C1417d.m2438c(this.f87610k, mo31588r());
            } else {
                objM31626e = obj;
            }
            if (objM31626e == obj2) {
                objM31626e = null;
            }
            if (!mo31589u()) {
                obj = null;
            }
            if (obj == obj2) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(C25187a.m31307a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objM31626e);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, new Object[0]);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objM31626e == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    C19981l.m26524f(cls, "get(...)");
                    objM31626e = C25489p0.m31626e(cls);
                }
                return method.invoke(null, objM31626e);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                C19981l.m26524f(cls2, "get(...)");
                obj = C25489p0.m31626e(cls2);
            }
            return method2.invoke(null, objM31626e, obj);
        } catch (IllegalAccessException e10) {
            throw new C24711b("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e10);
        }
    }

    @Override // p980yi.AbstractC25488p
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1124U mo31588r() {
        InterfaceC1124U interfaceC1124UInvoke = this.f87612x.invoke();
        C19981l.m26524f(interfaceC1124UInvoke, "invoke(...)");
        return interfaceC1124UInvoke;
    }

    /* JADX INFO: renamed from: y */
    public abstract b<V> mo31595y();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC25459a0(AbstractC25437E container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC25459a0(AbstractC25437E container, C1995T descriptor) {
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        String strM24185e = descriptor.getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        this(container, strM24185e, C25485n0.m31617b(descriptor).mo31611a(), descriptor, AbstractC19972c.NO_RECEIVER);
    }
}
