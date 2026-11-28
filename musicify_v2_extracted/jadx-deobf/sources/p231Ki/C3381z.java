package p231Ki;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6853n;
import p435Ui.InterfaceC6862w;

/* JADX INFO: renamed from: Ki.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3381z extends AbstractC3347B implements InterfaceC6853n {

    /* JADX INFO: renamed from: a */
    public final Field f11392a;

    public C3381z(Field member) {
        C19981l.m26525g(member, "member");
        this.f11392a = member;
    }

    @Override // p435Ui.InterfaceC6853n
    /* JADX INFO: renamed from: C */
    public final boolean mo5266C() {
        return this.f11392a.isEnumConstant();
    }

    @Override // p231Ki.AbstractC3347B
    /* JADX INFO: renamed from: H */
    public final Member mo5221H() {
        return this.f11392a;
    }

    @Override // p435Ui.InterfaceC6853n
    public final InterfaceC6862w getType() {
        Type genericType = this.f11392a.getGenericType();
        C19981l.m26524f(genericType, "getGenericType(...)");
        boolean z10 = genericType instanceof Class;
        if (z10) {
            Class cls = (Class) genericType;
            if (cls.isPrimitive()) {
                return new C3350E(cls);
            }
        }
        if ((genericType instanceof GenericArrayType) || (z10 && ((Class) genericType).isArray())) {
            return new C3366k(genericType);
        }
        return genericType instanceof WildcardType ? new C3355J((WildcardType) genericType) : new C3377v(genericType);
    }
}
