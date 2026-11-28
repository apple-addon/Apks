package p503yi;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.k;
import p042bi.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f85721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f85723c;

    public d0(e0 e0Var, int i10, k kVar) {
        this.f85721a = e0Var;
        this.f85722b = i10;
        this.f85723c = kVar;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        e0 e0Var = this.f85721a;
        Type typeB = e0Var.b();
        if (typeB instanceof Class) {
            Class cls = (Class) typeB;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            l.d(componentType);
            return componentType;
        }
        boolean z10 = typeB instanceof GenericArrayType;
        int i10 = this.f85722b;
        if (z10) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeB).getGenericComponentType();
                l.d(genericComponentType);
                return genericComponentType;
            }
            throw new h0("Array type has been queried for a non-0th argument: " + e0Var);
        }
        if (!(typeB instanceof ParameterizedType)) {
            throw new h0("Non-generic type has been queried for arguments: " + e0Var);
        }
        Type type = (Type) ((List) this.f85723c.getValue()).get(i10);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        l.f(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) n.S(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            l.f(upperBounds, "getUpperBounds(...)");
            type2 = (Type) n.Q(upperBounds);
        }
        l.d(type2);
        return type2;
    }
}
