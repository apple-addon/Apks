package Ki;

import Ui.InterfaceC2500a;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends x implements Ui.d, Ui.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeVariable<?> f11219a;

    public H(TypeVariable<?> typeVariable) {
        kotlin.jvm.internal.l.g(typeVariable, "typeVariable");
        this.f11219a = typeVariable;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof H) {
            return kotlin.jvm.internal.l.c(this.f11219a, ((H) obj).f11219a);
        }
        return false;
    }

    @Override // Ui.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable<?> typeVariable = this.f11219a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? p042bi.x.f36258a : B3.h.k(declaredAnnotations);
    }

    @Override // Ui.s
    public final p087dj.f getName() {
        return p087dj.f.o(this.f11219a.getName());
    }

    @Override // Ui.x
    public final Collection getUpperBounds() {
        Type[] bounds = this.f11219a.getBounds();
        kotlin.jvm.internal.l.f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new v(type));
        }
        v vVar = (v) p042bi.v.B0(arrayList);
        Collection collection = arrayList;
        if (kotlin.jvm.internal.l.c(vVar != null ? vVar.f11262a : null, Object.class)) {
            collection = p042bi.x.f36258a;
        }
        return collection;
    }

    public final int hashCode() {
        return this.f11219a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        J3.I.b(H.class, sb2, ": ");
        sb2.append(this.f11219a);
        return sb2.toString();
    }

    @Override // Ui.d
    public final InterfaceC2500a x(p087dj.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.l.g(fqName, "fqName");
        TypeVariable<?> typeVariable = this.f11219a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return B3.h.j(declaredAnnotations, fqName);
    }
}
