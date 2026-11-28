package p231Ki;

import bi.C10085x;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p435Ui.InterfaceC6850k;
import p435Ui.InterfaceC6865z;

/* JADX INFO: renamed from: Ki.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3378w extends AbstractC3347B implements InterfaceC6850k {

    /* JADX INFO: renamed from: a */
    public final Constructor<?> f11390a;

    public C3378w(Constructor<?> member) {
        C19981l.m26525g(member, "member");
        this.f11390a = member;
    }

    @Override // p231Ki.AbstractC3347B
    /* JADX INFO: renamed from: H */
    public final Member mo5221H() {
        return this.f11390a;
    }

    @Override // p435Ui.InterfaceC6850k
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC6865z> mo5263g() {
        Constructor<?> constructor = this.f11390a;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        C19981l.m26522d(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return C10085x.f36819a;
        }
        Class<?> declaringClass = constructor.getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) C20236f0.m26732n(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
        if (parameterAnnotations.length >= genericParameterTypes.length) {
            if (parameterAnnotations.length > genericParameterTypes.length) {
                parameterAnnotations = (Annotation[][]) C20236f0.m26732n(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
            }
            return m5222I(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
        }
        throw new IllegalStateException("Illegal generic signature: " + constructor);
    }

    @Override // p435Ui.InterfaceC6864y
    public final ArrayList getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = this.f11390a.getTypeParameters();
        C19981l.m26524f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new C3353H(typeVariable));
        }
        return arrayList;
    }
}
