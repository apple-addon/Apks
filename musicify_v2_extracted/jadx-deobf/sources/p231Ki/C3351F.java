package p231Ki;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6861v;
import p435Ui.InterfaceC6862w;

/* JADX INFO: renamed from: Ki.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3351F extends AbstractC3347B implements InterfaceC6861v {

    /* JADX INFO: renamed from: a */
    public final Object f11344a;

    public C3351F(Object recordComponent) {
        C19981l.m26525g(recordComponent, "recordComponent");
        this.f11344a = recordComponent;
    }

    @Override // p231Ki.AbstractC3347B
    /* JADX INFO: renamed from: H */
    public final Member mo5221H() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f11344a;
        C19981l.m26525g(recordComponent, "recordComponent");
        C3356a.a aVar = C3356a.f11352a;
        Method method = null;
        if (aVar == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                aVar = new C3356a.a(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                aVar = new C3356a.a(null, null);
            }
            C3356a.f11352a = aVar;
        }
        Method method2 = aVar.f11354b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, new Object[0]);
            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // p435Ui.InterfaceC6861v
    public final InterfaceC6862w getType() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f11344a;
        C19981l.m26525g(recordComponent, "recordComponent");
        C3356a.a aVar = C3356a.f11352a;
        Class cls = null;
        if (aVar == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                aVar = new C3356a.a(cls2.getMethod("getType", new Class[0]), cls2.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                aVar = new C3356a.a(null, null);
            }
            C3356a.f11352a = aVar;
        }
        Method method = aVar.f11353a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, new Object[0]);
            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new C3377v(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
