package p980yi;

import ai.InterfaceC8534k;
import bi.C10075n;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25465d0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25467e0 f87624a;

    /* JADX INFO: renamed from: b */
    public final int f87625b;

    /* JADX INFO: renamed from: c */
    public final Object f87626c;

    public C25465d0(C25467e0 c25467e0, int i10, InterfaceC8534k interfaceC8534k) {
        this.f87624a = c25467e0;
        this.f87625b = i10;
        this.f87626c = interfaceC8534k;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C25467e0 c25467e0 = this.f87624a;
        Type typeMo26532b = c25467e0.mo26532b();
        if (typeMo26532b instanceof Class) {
            Class cls = (Class) typeMo26532b;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            C19981l.m26522d(componentType);
            return componentType;
        }
        boolean z10 = typeMo26532b instanceof GenericArrayType;
        int i10 = this.f87625b;
        if (z10) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeMo26532b).getGenericComponentType();
                C19981l.m26522d(genericComponentType);
                return genericComponentType;
            }
            throw new C25473h0("Array type has been queried for a non-0th argument: " + c25467e0);
        }
        if (!(typeMo26532b instanceof ParameterizedType)) {
            throw new C25473h0("Non-generic type has been queried for arguments: " + c25467e0);
        }
        Type type = (Type) ((List) this.f87626c.getValue()).get(i10);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        C19981l.m26524f(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) C10075n.m14359S(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            C19981l.m26524f(upperBounds, "getUpperBounds(...)");
            type2 = (Type) C10075n.m14357Q(upperBounds);
        }
        C19981l.m26522d(type2);
        return type2;
    }
}
