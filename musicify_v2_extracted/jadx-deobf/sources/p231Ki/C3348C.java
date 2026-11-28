package p231Ki;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6865z;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ki.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3348C extends AbstractC3347B implements InterfaceC6856q {

    /* JADX INFO: renamed from: a */
    public final Method f11340a;

    public C3348C(Method member) {
        C19981l.m26525g(member, "member");
        this.f11340a = member;
    }

    @Override // p435Ui.InterfaceC6856q
    /* JADX INFO: renamed from: F */
    public final boolean mo5225F() {
        Object c3376u;
        Object defaultValue = this.f11340a.getDefaultValue();
        Object obj = null;
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
            if (Enum.class.isAssignableFrom(cls)) {
                c3376u = new C3380y(null, (Enum) defaultValue);
            } else if (defaultValue instanceof Annotation) {
                c3376u = new C3364i(null, (Annotation) defaultValue);
            } else if (defaultValue instanceof Object[]) {
                c3376u = new C3365j(null, (Object[]) defaultValue);
            } else {
                c3376u = defaultValue instanceof Class ? new C3376u(null, (Class) defaultValue) : new C3346A(null, defaultValue);
            }
            obj = c3376u;
        }
        return obj != null;
    }

    @Override // p231Ki.AbstractC3347B
    /* JADX INFO: renamed from: H */
    public final Member mo5221H() {
        return this.f11340a;
    }

    @Override // p435Ui.InterfaceC6856q
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC6865z> mo5226g() {
        Method method = this.f11340a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        C19981l.m26524f(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        C19981l.m26524f(parameterAnnotations, "getParameterAnnotations(...)");
        return m5222I(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // p435Ui.InterfaceC6864y
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f11340a.getTypeParameters();
        C19981l.m26524f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new C3353H(typeVariable));
        }
        return arrayList;
    }

    @Override // p435Ui.InterfaceC6856q
    /* JADX INFO: renamed from: y */
    public final AbstractC3352G mo5227y() {
        Type genericReturnType = this.f11340a.getGenericReturnType();
        C19981l.m26524f(genericReturnType, "getGenericReturnType(...)");
        boolean z10 = genericReturnType instanceof Class;
        if (z10) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new C3350E(cls);
            }
        }
        if ((genericReturnType instanceof GenericArrayType) || (z10 && ((Class) genericReturnType).isArray())) {
            return new C3366k(genericReturnType);
        }
        return genericReturnType instanceof WildcardType ? new C3355J((WildcardType) genericReturnType) : new C3377v(genericReturnType);
    }
}
