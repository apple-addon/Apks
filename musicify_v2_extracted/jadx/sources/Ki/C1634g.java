package Ki;

import Ui.InterfaceC2500a;
import Ui.InterfaceC2501b;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ki.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1634g extends x implements InterfaceC2500a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Annotation f11244a;

    public C1634g(Annotation annotation) {
        kotlin.jvm.internal.l.g(annotation, "annotation");
        this.f11244a = annotation;
    }

    @Override // Ui.InterfaceC2500a
    public final p087dj.b e() {
        return C1633f.a(p287ni.a.h(p287ni.a.f(this.f11244a)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1634g) {
            return this.f11244a == ((C1634g) obj).f11244a;
        }
        return false;
    }

    @Override // Ui.InterfaceC2500a
    public final ArrayList getArguments() throws IllegalAccessException, InvocationTargetException {
        InterfaceC2501b uVar;
        Annotation annotation = this.f11244a;
        Method[] declaredMethods = p287ni.a.h(p287ni.a.f(annotation)).getDeclaredMethods();
        kotlin.jvm.internal.l.f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, new Object[0]);
            kotlin.jvm.internal.l.f(objInvoke, "invoke(...)");
            p087dj.f fVarO = p087dj.f.o(method.getName());
            Class<?> cls = objInvoke.getClass();
            List<p445vi.d<? extends Object>> list = C1633f.f11240a;
            if (Enum.class.isAssignableFrom(cls)) {
                uVar = new y(fVarO, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                uVar = new C1636i(fVarO, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                uVar = new C1637j(fVarO, (Object[]) objInvoke);
            } else {
                uVar = objInvoke instanceof Class ? new u(fVarO, (Class) objInvoke) : new A(fVarO, objInvoke);
            }
            arrayList.add(uVar);
        }
        return arrayList;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f11244a);
    }

    @Override // Ui.InterfaceC2500a
    public final t p() {
        return new t(p287ni.a.h(p287ni.a.f(this.f11244a)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        J3.I.b(C1634g.class, sb2, ": ");
        sb2.append(this.f11244a);
        return sb2.toString();
    }
}
