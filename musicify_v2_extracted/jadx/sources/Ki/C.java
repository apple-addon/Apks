package Ki;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends B implements Ui.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f11214a;

    public C(Method member) {
        kotlin.jvm.internal.l.g(member, "member");
        this.f11214a = member;
    }

    @Override // Ui.q
    public final boolean F() {
        Object uVar;
        Object defaultValue = this.f11214a.getDefaultValue();
        Object obj = null;
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List<p445vi.d<? extends Object>> list = C1633f.f11240a;
            if (Enum.class.isAssignableFrom(cls)) {
                uVar = new y(null, (Enum) defaultValue);
            } else if (defaultValue instanceof Annotation) {
                uVar = new C1636i(null, (Annotation) defaultValue);
            } else if (defaultValue instanceof Object[]) {
                uVar = new C1637j(null, (Object[]) defaultValue);
            } else {
                uVar = defaultValue instanceof Class ? new u(null, (Class) defaultValue) : new A(null, defaultValue);
            }
            obj = uVar;
        }
        return obj != null;
    }

    @Override // Ki.B
    public final Member H() {
        return this.f11214a;
    }

    @Override // Ui.q
    public final List<Ui.z> g() {
        Method method = this.f11214a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        kotlin.jvm.internal.l.f(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        kotlin.jvm.internal.l.f(parameterAnnotations, "getParameterAnnotations(...)");
        return I(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // Ui.y
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f11214a.getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new H(typeVariable));
        }
        return arrayList;
    }

    @Override // Ui.q
    public final G y() {
        Type genericReturnType = this.f11214a.getGenericReturnType();
        kotlin.jvm.internal.l.f(genericReturnType, "getGenericReturnType(...)");
        boolean z10 = genericReturnType instanceof Class;
        if (z10) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new E(cls);
            }
        }
        if ((genericReturnType instanceof GenericArrayType) || (z10 && ((Class) genericReturnType).isArray())) {
            return new k(genericReturnType);
        }
        return genericReturnType instanceof WildcardType ? new J((WildcardType) genericReturnType) : new v(genericReturnType);
    }
}
