package p231Ki;

import bi.C10077p;
import bi.C10085x;
import dj.C18164c;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6843d;
import p435Ui.InterfaceC6848i;
import p435Ui.InterfaceC6849j;

/* JADX INFO: renamed from: Ki.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3377v extends AbstractC3352G implements InterfaceC6849j {

    /* JADX INFO: renamed from: a */
    public final Type f11388a;

    /* JADX INFO: renamed from: b */
    public final AbstractC3379x f11389b;

    public C3377v(Type reflectType) {
        AbstractC3379x c3375t;
        C19981l.m26525g(reflectType, "reflectType");
        this.f11388a = reflectType;
        if (reflectType instanceof Class) {
            c3375t = new C3375t((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            c3375t = new C3353H((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            C19981l.m26523e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            c3375t = new C3375t((Class) rawType);
        }
        this.f11389b = c3375t;
    }

    @Override // p435Ui.InterfaceC6849j
    /* JADX INFO: renamed from: A */
    public final String mo5258A() {
        throw new UnsupportedOperationException("Type not found: " + this.f11388a);
    }

    @Override // p231Ki.AbstractC3352G
    /* JADX INFO: renamed from: H */
    public final Type mo5230H() {
        return this.f11388a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Ki.x, Ui.i] */
    @Override // p435Ui.InterfaceC6849j
    /* JADX INFO: renamed from: a */
    public final InterfaceC6848i mo5259a() {
        return this.f11389b;
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection<InterfaceC6840a> getAnnotations() {
        return C10085x.f36819a;
    }

    @Override // p435Ui.InterfaceC6849j
    /* JADX INFO: renamed from: n */
    public final boolean mo5260n() {
        Type type = this.f11388a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            C19981l.m26524f(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    @Override // p435Ui.InterfaceC6849j
    /* JADX INFO: renamed from: s */
    public final ArrayList mo5261s() {
        InterfaceC6843d c3366k;
        InterfaceC6843d c3350e;
        List<Type> listM5237c = C3361f.m5237c(this.f11388a);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM5237c, 10));
        for (Type type : listM5237c) {
            C19981l.m26525g(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    c3350e = new C3350E(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                        c3366k = new C3366k(type);
                    } else {
                        c3366k = type instanceof WildcardType ? new C3355J((WildcardType) type) : new C3377v(type);
                    }
                    c3350e = c3366k;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    c3366k = new C3366k(type);
                } else {
                    c3366k = new C3366k(type);
                }
                c3350e = c3366k;
            }
            arrayList.add(c3350e);
        }
        return arrayList;
    }

    @Override // p231Ki.AbstractC3352G, p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public final InterfaceC6840a mo5224x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        return null;
    }

    @Override // p435Ui.InterfaceC6849j
    /* JADX INFO: renamed from: z */
    public final String mo5262z() {
        return this.f11388a.toString();
    }
}
