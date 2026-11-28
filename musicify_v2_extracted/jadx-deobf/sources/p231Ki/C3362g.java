package p231Ki;

import dj.C18163b;
import dj.C18167f;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p195J3.C2460I;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6841b;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ki.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3362g extends AbstractC3379x implements InterfaceC6840a {

    /* JADX INFO: renamed from: a */
    public final Annotation f11370a;

    public C3362g(Annotation annotation) {
        C19981l.m26525g(annotation, "annotation");
        this.f11370a = annotation;
    }

    @Override // p435Ui.InterfaceC6840a
    /* JADX INFO: renamed from: e */
    public final C18163b mo5239e() {
        return C3361f.m5235a(C20883a.m27451h(C20883a.m27449f(this.f11370a)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3362g) {
            return this.f11370a == ((C3362g) obj).f11370a;
        }
        return false;
    }

    @Override // p435Ui.InterfaceC6840a
    public final ArrayList getArguments() throws IllegalAccessException, InvocationTargetException {
        InterfaceC6841b c3376u;
        Annotation annotation = this.f11370a;
        Method[] declaredMethods = C20883a.m27451h(C20883a.m27449f(annotation)).getDeclaredMethods();
        C19981l.m26524f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, new Object[0]);
            C19981l.m26524f(objInvoke, "invoke(...)");
            C18167f c18167fM24182o = C18167f.m24182o(method.getName());
            Class<?> cls = objInvoke.getClass();
            List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
            if (Enum.class.isAssignableFrom(cls)) {
                c3376u = new C3380y(c18167fM24182o, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                c3376u = new C3364i(c18167fM24182o, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                c3376u = new C3365j(c18167fM24182o, (Object[]) objInvoke);
            } else {
                c3376u = objInvoke instanceof Class ? new C3376u(c18167fM24182o, (Class) objInvoke) : new C3346A(c18167fM24182o, objInvoke);
            }
            arrayList.add(c3376u);
        }
        return arrayList;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f11370a);
    }

    @Override // p435Ui.InterfaceC6840a
    /* JADX INFO: renamed from: p */
    public final C3375t mo5240p() {
        return new C3375t(C20883a.m27451h(C20883a.m27449f(this.f11370a)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2460I.m3874b(C3362g.class, sb2, ": ");
        sb2.append(this.f11370a);
        return sb2.toString();
    }
}
