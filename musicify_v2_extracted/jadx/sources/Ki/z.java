package Ki;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends B implements Ui.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f11266a;

    public z(Field member) {
        kotlin.jvm.internal.l.g(member, "member");
        this.f11266a = member;
    }

    @Override // Ui.n
    public final boolean C() {
        return this.f11266a.isEnumConstant();
    }

    @Override // Ki.B
    public final Member H() {
        return this.f11266a;
    }

    @Override // Ui.n
    public final Ui.w getType() {
        Type genericType = this.f11266a.getGenericType();
        kotlin.jvm.internal.l.f(genericType, "getGenericType(...)");
        boolean z10 = genericType instanceof Class;
        if (z10) {
            Class cls = (Class) genericType;
            if (cls.isPrimitive()) {
                return new E(cls);
            }
        }
        if ((genericType instanceof GenericArrayType) || (z10 && ((Class) genericType).isArray())) {
            return new k(genericType);
        }
        return genericType instanceof WildcardType ? new J((WildcardType) genericType) : new v(genericType);
    }
}
