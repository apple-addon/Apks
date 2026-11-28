package p231Ki;

import bi.C10085x;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6845f;

/* JADX INFO: renamed from: Ki.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3366k extends AbstractC3352G implements InterfaceC6845f {

    /* JADX INFO: renamed from: a */
    public final Type f11374a;

    /* JADX INFO: renamed from: b */
    public final AbstractC3352G f11375b;

    /* JADX INFO: renamed from: c */
    public final C10085x f11376c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3366k(Type type) {
        AbstractC3352G c3350e;
        AbstractC3352G c3350e2;
        this.f11374a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    C19981l.m26524f(componentType, "getComponentType(...)");
                    c3350e = componentType.isPrimitive() ? new C3350E(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new C3366k(componentType) : componentType instanceof WildcardType ? new C3355J((WildcardType) componentType) : new C3377v(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        C19981l.m26524f(genericComponentType, "getGenericComponentType(...)");
        boolean z10 = genericComponentType instanceof Class;
        if (z10) {
            Class cls2 = (Class) genericComponentType;
            c3350e2 = cls2.isPrimitive() ? new C3350E(cls2) : c3350e2;
            this.f11375b = c3350e2;
            this.f11376c = C10085x.f36819a;
        }
        c3350e = ((genericComponentType instanceof GenericArrayType) || (z10 && ((Class) genericComponentType).isArray())) ? new C3366k(genericComponentType) : genericComponentType instanceof WildcardType ? new C3355J((WildcardType) genericComponentType) : new C3377v(genericComponentType);
        c3350e2 = c3350e;
        this.f11375b = c3350e2;
        this.f11376c = C10085x.f36819a;
    }

    @Override // p231Ki.AbstractC3352G
    /* JADX INFO: renamed from: H */
    public final Type mo5230H() {
        return this.f11374a;
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection<InterfaceC6840a> getAnnotations() {
        return this.f11376c;
    }

    @Override // p435Ui.InterfaceC6845f
    /* JADX INFO: renamed from: u */
    public final AbstractC3352G mo5242u() {
        return this.f11375b;
    }
}
