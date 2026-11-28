package p231Ki;

import bi.C10075n;
import bi.C10085x;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6838A;
import p435Ui.InterfaceC6840a;

/* JADX INFO: renamed from: Ki.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3355J extends AbstractC3352G implements InterfaceC6838A {

    /* JADX INFO: renamed from: a */
    public final WildcardType f11350a;

    /* JADX INFO: renamed from: b */
    public final C10085x f11351b = C10085x.f36819a;

    public C3355J(WildcardType wildcardType) {
        this.f11350a = wildcardType;
    }

    @Override // p435Ui.InterfaceC6838A
    /* JADX INFO: renamed from: E */
    public final boolean mo5232E() {
        Type[] upperBounds = this.f11350a.getUpperBounds();
        C19981l.m26524f(upperBounds, "getUpperBounds(...)");
        return !C19981l.m26521c(C10075n.m14359S(upperBounds), Object.class);
    }

    @Override // p231Ki.AbstractC3352G
    /* JADX INFO: renamed from: H */
    public final Type mo5230H() {
        return this.f11350a;
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection<InterfaceC6840a> getAnnotations() {
        return this.f11351b;
    }

    @Override // p435Ui.InterfaceC6838A
    /* JADX INFO: renamed from: m */
    public final AbstractC3352G mo5233m() {
        WildcardType wildcardType = this.f11350a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object objM14372f0 = C10075n.m14372f0(lowerBounds);
            C19981l.m26524f(objM14372f0, "single(...)");
            Type type = (Type) objM14372f0;
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C3350E(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                return new C3366k(type);
            }
            return type instanceof WildcardType ? new C3355J((WildcardType) type) : new C3377v(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type type2 = (Type) C10075n.m14372f0(upperBounds);
        if (C19981l.m26521c(type2, Object.class)) {
            return null;
        }
        C19981l.m26522d(type2);
        boolean z11 = type2 instanceof Class;
        if (z11) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new C3350E(cls2);
            }
        }
        if ((type2 instanceof GenericArrayType) || (z11 && ((Class) type2).isArray())) {
            return new C3366k(type2);
        }
        return type2 instanceof WildcardType ? new C3355J((WildcardType) type2) : new C3377v(type2);
    }
}
