package Ki;

import Ui.InterfaceC2500a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends G implements Ui.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f11262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f11263b;

    public v(Type reflectType) {
        x tVar;
        kotlin.jvm.internal.l.g(reflectType, "reflectType");
        this.f11262a = reflectType;
        if (reflectType instanceof Class) {
            tVar = new t((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            tVar = new H((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            kotlin.jvm.internal.l.e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            tVar = new t((Class) rawType);
        }
        this.f11263b = tVar;
    }

    @Override // Ui.j
    public final String A() {
        throw new UnsupportedOperationException("Type not found: " + this.f11262a);
    }

    @Override // Ki.G
    public final Type H() {
        return this.f11262a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Ki.x, Ui.i] */
    @Override // Ui.j
    public final Ui.i a() {
        return this.f11263b;
    }

    @Override // Ui.d
    public final Collection<InterfaceC2500a> getAnnotations() {
        return p042bi.x.f36258a;
    }

    @Override // Ui.j
    public final boolean n() {
        Type type = this.f11262a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    @Override // Ui.j
    public final ArrayList s() {
        Ui.d kVar;
        Ui.d e10;
        List<Type> listC = C1633f.c(this.f11262a);
        ArrayList arrayList = new ArrayList(p042bi.p.A(listC, 10));
        for (Type type : listC) {
            kotlin.jvm.internal.l.g(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    e10 = new E(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                        kVar = new k(type);
                    } else {
                        kVar = type instanceof WildcardType ? new J((WildcardType) type) : new v(type);
                    }
                    e10 = kVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    kVar = new k(type);
                } else {
                    kVar = new k(type);
                }
                e10 = kVar;
            }
            arrayList.add(e10);
        }
        return arrayList;
    }

    @Override // Ki.G, Ui.d
    public final InterfaceC2500a x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return null;
    }

    @Override // Ui.j
    public final String z() {
        return this.f11262a.toString();
    }
}
