package p231Ki;

import bi.C10083v;
import bi.C10085x;
import dj.C18164c;
import dj.C18167f;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p195J3.C2460I;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6843d;
import p435Ui.InterfaceC6863x;

/* JADX INFO: renamed from: Ki.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3353H extends AbstractC3379x implements InterfaceC6843d, InterfaceC6863x {

    /* JADX INFO: renamed from: a */
    public final TypeVariable<?> f11345a;

    public C3353H(TypeVariable<?> typeVariable) {
        C19981l.m26525g(typeVariable, "typeVariable");
        this.f11345a = typeVariable;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3353H) {
            return C19981l.m26521c(this.f11345a, ((C3353H) obj).f11345a);
        }
        return false;
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable<?> typeVariable = this.f11345a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? C10085x.f36819a : C0236h.m490k(declaredAnnotations);
    }

    @Override // p435Ui.InterfaceC6858s
    public final C18167f getName() {
        return C18167f.m24182o(this.f11345a.getName());
    }

    @Override // p435Ui.InterfaceC6863x
    public final Collection getUpperBounds() {
        Type[] bounds = this.f11345a.getBounds();
        C19981l.m26524f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new C3377v(type));
        }
        C3377v c3377v = (C3377v) C10083v.m14415B0(arrayList);
        Collection collection = arrayList;
        if (C19981l.m26521c(c3377v != null ? c3377v.f11388a : null, Object.class)) {
            collection = C10085x.f36819a;
        }
        return collection;
    }

    public final int hashCode() {
        return this.f11345a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2460I.m3874b(C3353H.class, sb2, ": ");
        sb2.append(this.f11345a);
        return sb2.toString();
    }

    @Override // p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public final InterfaceC6840a mo5224x(C18164c fqName) {
        Annotation[] declaredAnnotations;
        C19981l.m26525g(fqName, "fqName");
        TypeVariable<?> typeVariable = this.f11345a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return C0236h.m489j(declaredAnnotations, fqName);
    }
}
