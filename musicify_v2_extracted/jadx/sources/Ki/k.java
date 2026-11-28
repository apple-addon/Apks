package Ki;

import Ui.InterfaceC2500a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends G implements Ui.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f11248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f11249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p042bi.x f11250c;

    /* JADX WARN: Multi-variable type inference failed */
    public k(Type type) {
        G e10;
        G e11;
        this.f11248a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    kotlin.jvm.internal.l.f(componentType, "getComponentType(...)");
                    e10 = componentType.isPrimitive() ? new E(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new k(componentType) : componentType instanceof WildcardType ? new J((WildcardType) componentType) : new v(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        kotlin.jvm.internal.l.f(genericComponentType, "getGenericComponentType(...)");
        boolean z10 = genericComponentType instanceof Class;
        if (z10) {
            Class cls2 = (Class) genericComponentType;
            e11 = cls2.isPrimitive() ? new E(cls2) : e11;
            this.f11249b = e11;
            this.f11250c = p042bi.x.f36258a;
        }
        e10 = ((genericComponentType instanceof GenericArrayType) || (z10 && ((Class) genericComponentType).isArray())) ? new k(genericComponentType) : genericComponentType instanceof WildcardType ? new J((WildcardType) genericComponentType) : new v(genericComponentType);
        e11 = e10;
        this.f11249b = e11;
        this.f11250c = p042bi.x.f36258a;
    }

    @Override // Ki.G
    public final Type H() {
        return this.f11248a;
    }

    @Override // Ui.d
    public final Collection<InterfaceC2500a> getAnnotations() {
        return this.f11250c;
    }

    @Override // Ui.f
    public final G u() {
        return this.f11249b;
    }
}
