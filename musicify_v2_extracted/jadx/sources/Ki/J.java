package Ki;

import Ui.InterfaceC2500a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends G implements Ui.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WildcardType f11224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p042bi.x f11225b = p042bi.x.f36258a;

    public J(WildcardType wildcardType) {
        this.f11224a = wildcardType;
    }

    @Override // Ui.A
    public final boolean E() {
        Type[] upperBounds = this.f11224a.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        return !kotlin.jvm.internal.l.c(p042bi.n.S(upperBounds), Object.class);
    }

    @Override // Ki.G
    public final Type H() {
        return this.f11224a;
    }

    @Override // Ui.d
    public final Collection<InterfaceC2500a> getAnnotations() {
        return this.f11225b;
    }

    @Override // Ui.A
    public final G m() {
        WildcardType wildcardType = this.f11224a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object objF0 = p042bi.n.f0(lowerBounds);
            kotlin.jvm.internal.l.f(objF0, "single(...)");
            Type type = (Type) objF0;
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new E(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                return new k(type);
            }
            return type instanceof WildcardType ? new J((WildcardType) type) : new v(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type type2 = (Type) p042bi.n.f0(upperBounds);
        if (kotlin.jvm.internal.l.c(type2, Object.class)) {
            return null;
        }
        kotlin.jvm.internal.l.d(type2);
        boolean z11 = type2 instanceof Class;
        if (z11) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new E(cls2);
            }
        }
        if ((type2 instanceof GenericArrayType) || (z11 && ((Class) type2).isArray())) {
            return new k(type2);
        }
        return type2 instanceof WildcardType ? new J((WildcardType) type2) : new v(type2);
    }
}
