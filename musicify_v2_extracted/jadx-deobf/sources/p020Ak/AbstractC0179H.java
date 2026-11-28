package p020Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import p042Bk.InterfaceC0434a;
import p042Bk.InterfaceC0435b;
import p042Bk.InterfaceC0436c;
import p042Bk.InterfaceC0437d;
import p042Bk.InterfaceC0438e;
import p042Bk.InterfaceC0439f;
import p042Bk.InterfaceC0440g;
import p042Bk.InterfaceC0441h;
import p042Bk.InterfaceC0442i;
import p042Bk.InterfaceC0443j;
import p042Bk.InterfaceC0444k;
import p042Bk.InterfaceC0445l;
import p042Bk.InterfaceC0446m;
import p042Bk.InterfaceC0447n;
import p042Bk.InterfaceC0448o;
import p042Bk.InterfaceC0449p;
import p042Bk.InterfaceC0450q;
import p042Bk.InterfaceC0451r;
import p042Bk.InterfaceC0452s;
import p042Bk.InterfaceC0453t;
import p042Bk.InterfaceC0454u;
import p042Bk.InterfaceC0455v;
import p042Bk.InterfaceC0457x;
import p042Bk.InterfaceC0458y;
import p118F9.C1364j;
import p195J3.C2460I;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19602w;
import p721jk.C19603x;
import p721jk.InterfaceC19584e;

/* JADX INFO: renamed from: Ak.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0179H<T> {
    /* JADX WARN: Code duplicated, block: B:387:0x08f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:388:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:576:0x090d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r2v101, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v103, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v115, types: [int] */
    /* JADX WARN: Type inference failed for: r2v117 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r5v0, types: [Ak.D$a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static AbstractC0197o m355b(C0178G c0178g, Method method) {
        Method method2;
        Type genericReturnType;
        boolean z10;
        boolean z11;
        boolean zM365i;
        Type typeM360d;
        boolean z12;
        AbstractC0208z<?> abstractC0208z;
        Annotation[][] annotationArr;
        int i10;
        AbstractC0208z<?>[] abstractC0208zArr;
        int i11;
        String str;
        int i12;
        AbstractC0208z<?> c0207y;
        AbstractC0208z<?> oVar;
        AbstractC0208z<?> gVar;
        AbstractC0208z<?> c0207y2;
        int i13;
        ?? r10;
        int i14 = -1;
        int i15 = 0;
        ?? r11 = 1;
        ?? aVar = new C0175D.a(c0178g, method);
        Annotation[] annotationArr2 = aVar.f578c;
        int length = annotationArr2.length;
        int i16 = 0;
        while (true) {
            Method method3 = aVar.f577b;
            String str2 = "HEAD";
            if (i16 >= length) {
                if (aVar.f589n == null) {
                    throw C0182K.m366j(method3, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!aVar.f590o) {
                    if (aVar.f592q) {
                        throw C0182K.m366j(method3, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (aVar.f591p) {
                        throw C0182K.m366j(method3, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr3 = aVar.f579d;
                int length2 = annotationArr3.length;
                aVar.f597v = new AbstractC0208z[length2];
                int i17 = length2 - 1;
                int i18 = 0;
                while (i18 < length2) {
                    AbstractC0208z<?>[] abstractC0208zArr2 = aVar.f597v;
                    Type type = aVar.f580e[i18];
                    Annotation[] annotationArr4 = annotationArr3[i18];
                    int i19 = i18 == i17 ? 1 : i15;
                    if (annotationArr4 != null) {
                        int length3 = annotationArr4.length;
                        abstractC0208z = null;
                        while (true) {
                            annotationArr = annotationArr3;
                            if (i15 >= length3) {
                                break;
                            }
                            Annotation annotation = annotationArr4[i15];
                            int i20 = i15;
                            int i21 = length2;
                            if (annotation instanceof InterfaceC0458y) {
                                aVar.m350c(i18, type);
                                if (aVar.f588m) {
                                    throw C0182K.m367k(method3, i18, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (aVar.f584i) {
                                    throw C0182K.m367k(method3, i18, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (aVar.f585j) {
                                    throw C0182K.m367k(method3, i18, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (aVar.f586k) {
                                    throw C0182K.m367k(method3, i18, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (aVar.f587l) {
                                    throw C0182K.m367k(method3, i18, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (aVar.f593r != null) {
                                    throw C0182K.m367k(method3, i18, "@Url cannot be used with @%s URL", aVar.f589n);
                                }
                                aVar.f588m = true;
                                if (type != C19600u.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw C0182K.m367k(method3, i18, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                c0207y = new AbstractC0208z.n(method3, i18);
                                i10 = i17;
                            } else {
                                i10 = i17;
                                boolean z13 = annotation instanceof InterfaceC0452s;
                                C0178G c0178g2 = aVar.f576a;
                                if (z13) {
                                    aVar.m350c(i18, type);
                                    if (aVar.f585j) {
                                        throw C0182K.m367k(method3, i18, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (aVar.f586k) {
                                        throw C0182K.m367k(method3, i18, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (aVar.f587l) {
                                        throw C0182K.m367k(method3, i18, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (aVar.f588m) {
                                        throw C0182K.m367k(method3, i18, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (aVar.f593r == null) {
                                        throw C0182K.m367k(method3, i18, "@Path can only be used with relative url on @%s", aVar.f589n);
                                    }
                                    aVar.f584i = true;
                                    InterfaceC0452s interfaceC0452s = (InterfaceC0452s) annotation;
                                    String strValue = interfaceC0452s.value();
                                    if (!C0175D.a.f575y.matcher(strValue).matches()) {
                                        throw C0182K.m367k(method3, i18, "@Path parameter name must match %s. Found: %s", C0175D.a.f574x.pattern(), strValue);
                                    }
                                    if (!aVar.f596u.contains(strValue)) {
                                        throw C0182K.m367k(method3, i18, "URL \"%s\" does not contain \"{%s}\".", aVar.f593r, strValue);
                                    }
                                    c0178g2.m354d(type, annotationArr4);
                                    c0207y = new AbstractC0208z.i(method3, i18, strValue, interfaceC0452s.encoded());
                                } else {
                                    abstractC0208zArr = abstractC0208zArr2;
                                    i11 = i19;
                                    if (annotation instanceof InterfaceC0453t) {
                                        aVar.m350c(i18, type);
                                        InterfaceC0453t interfaceC0453t = (InterfaceC0453t) annotation;
                                        String strValue2 = interfaceC0453t.value();
                                        boolean zEncoded = interfaceC0453t.encoded();
                                        i12 = length3;
                                        Class<?> clsM361e = C0182K.m361e(type);
                                        str = str2;
                                        aVar.f585j = true;
                                        if (Iterable.class.isAssignableFrom(clsM361e)) {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw C0182K.m367k(method3, i18, clsM361e.getSimpleName() + " must include generic type (e.g., " + clsM361e.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            c0178g2.m354d(C0182K.m360d(0, (ParameterizedType) type), annotationArr4);
                                            c0207y2 = new C0206x(new AbstractC0208z.j(strValue2, zEncoded));
                                        } else if (clsM361e.isArray()) {
                                            c0178g2.m354d(C0175D.a.m348a(clsM361e.getComponentType()), annotationArr4);
                                            c0207y2 = new C0207y(new AbstractC0208z.j(strValue2, zEncoded));
                                        } else {
                                            c0178g2.m354d(type, annotationArr4);
                                            gVar = new AbstractC0208z.j<>(strValue2, zEncoded);
                                            c0207y = gVar;
                                        }
                                        c0207y = c0207y2;
                                    } else {
                                        str = str2;
                                        i12 = length3;
                                        if (annotation instanceof InterfaceC0455v) {
                                            aVar.m350c(i18, type);
                                            boolean zEncoded2 = ((InterfaceC0455v) annotation).encoded();
                                            Class<?> clsM361e2 = C0182K.m361e(type);
                                            aVar.f586k = true;
                                            if (Iterable.class.isAssignableFrom(clsM361e2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw C0182K.m367k(method3, i18, clsM361e2.getSimpleName() + " must include generic type (e.g., " + clsM361e2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                c0178g2.m354d(C0182K.m360d(0, (ParameterizedType) type), annotationArr4);
                                                c0207y2 = new C0206x(new AbstractC0208z.l(zEncoded2));
                                            } else if (clsM361e2.isArray()) {
                                                c0178g2.m354d(C0175D.a.m348a(clsM361e2.getComponentType()), annotationArr4);
                                                c0207y2 = new C0207y(new AbstractC0208z.l(zEncoded2));
                                            } else {
                                                c0178g2.m354d(type, annotationArr4);
                                                gVar = new AbstractC0208z.l<>(zEncoded2);
                                            }
                                            c0207y = c0207y2;
                                        } else if (annotation instanceof InterfaceC0454u) {
                                            aVar.m350c(i18, type);
                                            Class<?> clsM361e3 = C0182K.m361e(type);
                                            aVar.f587l = true;
                                            if (!Map.class.isAssignableFrom(clsM361e3)) {
                                                throw C0182K.m367k(method3, i18, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeM362f = C0182K.m362f(type, clsM361e3);
                                            if (!(typeM362f instanceof ParameterizedType)) {
                                                throw C0182K.m367k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeM362f;
                                            Type typeM360d2 = C0182K.m360d(0, parameterizedType);
                                            if (String.class != typeM360d2) {
                                                throw C0182K.m367k(method3, i18, "@QueryMap keys must be of type String: " + typeM360d2, new Object[0]);
                                            }
                                            c0178g2.m354d(C0182K.m360d(1, parameterizedType), annotationArr4);
                                            gVar = new AbstractC0208z.k<>(i18, method3, ((InterfaceC0454u) annotation).encoded());
                                        } else if (annotation instanceof InterfaceC0442i) {
                                            aVar.m350c(i18, type);
                                            InterfaceC0442i interfaceC0442i = (InterfaceC0442i) annotation;
                                            String strValue3 = interfaceC0442i.value();
                                            Class<?> clsM361e4 = C0182K.m361e(type);
                                            if (Iterable.class.isAssignableFrom(clsM361e4)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw C0182K.m367k(method3, i18, clsM361e4.getSimpleName() + " must include generic type (e.g., " + clsM361e4.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                c0178g2.m354d(C0182K.m360d(0, (ParameterizedType) type), annotationArr4);
                                                c0207y = new C0206x(new AbstractC0208z.d(strValue3, interfaceC0442i.allowUnsafeNonAsciiValues()));
                                            } else if (clsM361e4.isArray()) {
                                                c0178g2.m354d(C0175D.a.m348a(clsM361e4.getComponentType()), annotationArr4);
                                                c0207y = new C0207y(new AbstractC0208z.d(strValue3, interfaceC0442i.allowUnsafeNonAsciiValues()));
                                            } else {
                                                c0178g2.m354d(type, annotationArr4);
                                                gVar = new AbstractC0208z.d<>(strValue3, interfaceC0442i.allowUnsafeNonAsciiValues());
                                            }
                                        } else if (annotation instanceof InterfaceC0443j) {
                                            if (type == C19599t.class) {
                                                c0207y = new AbstractC0208z.f(method3, i18);
                                            } else {
                                                aVar.m350c(i18, type);
                                                Class<?> clsM361e5 = C0182K.m361e(type);
                                                if (!Map.class.isAssignableFrom(clsM361e5)) {
                                                    throw C0182K.m367k(method3, i18, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                }
                                                Type typeM362f2 = C0182K.m362f(type, clsM361e5);
                                                if (!(typeM362f2 instanceof ParameterizedType)) {
                                                    throw C0182K.m367k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType2 = (ParameterizedType) typeM362f2;
                                                Type typeM360d3 = C0182K.m360d(0, parameterizedType2);
                                                if (String.class != typeM360d3) {
                                                    throw C0182K.m367k(method3, i18, "@HeaderMap keys must be of type String: " + typeM360d3, new Object[0]);
                                                }
                                                c0178g2.m354d(C0182K.m360d(1, parameterizedType2), annotationArr4);
                                                c0207y = new AbstractC0208z.e<>(i18, method3, ((InterfaceC0443j) annotation).allowUnsafeNonAsciiValues());
                                            }
                                        } else if (annotation instanceof InterfaceC0436c) {
                                            aVar.m350c(i18, type);
                                            if (!aVar.f591p) {
                                                throw C0182K.m367k(method3, i18, "@Field parameters can only be used with form encoding.", new Object[0]);
                                            }
                                            InterfaceC0436c interfaceC0436c = (InterfaceC0436c) annotation;
                                            String strValue4 = interfaceC0436c.value();
                                            boolean zEncoded3 = interfaceC0436c.encoded();
                                            aVar.f581f = true;
                                            Class<?> clsM361e6 = C0182K.m361e(type);
                                            if (Iterable.class.isAssignableFrom(clsM361e6)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw C0182K.m367k(method3, i18, clsM361e6.getSimpleName() + " must include generic type (e.g., " + clsM361e6.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                c0178g2.m354d(C0182K.m360d(0, (ParameterizedType) type), annotationArr4);
                                                c0207y = new C0206x(new AbstractC0208z.b(strValue4, zEncoded3));
                                            } else if (clsM361e6.isArray()) {
                                                c0178g2.m354d(C0175D.a.m348a(clsM361e6.getComponentType()), annotationArr4);
                                                c0207y = new C0207y(new AbstractC0208z.b(strValue4, zEncoded3));
                                            } else {
                                                c0178g2.m354d(type, annotationArr4);
                                                gVar = new AbstractC0208z.b<>(strValue4, zEncoded3);
                                            }
                                        } else if (annotation instanceof InterfaceC0437d) {
                                            aVar.m350c(i18, type);
                                            if (!aVar.f591p) {
                                                throw C0182K.m367k(method3, i18, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                            }
                                            Class<?> clsM361e7 = C0182K.m361e(type);
                                            if (!Map.class.isAssignableFrom(clsM361e7)) {
                                                throw C0182K.m367k(method3, i18, "@FieldMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeM362f3 = C0182K.m362f(type, clsM361e7);
                                            if (!(typeM362f3 instanceof ParameterizedType)) {
                                                throw C0182K.m367k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType3 = (ParameterizedType) typeM362f3;
                                            Type typeM360d4 = C0182K.m360d(0, parameterizedType3);
                                            if (String.class != typeM360d4) {
                                                throw C0182K.m367k(method3, i18, "@FieldMap keys must be of type String: " + typeM360d4, new Object[0]);
                                            }
                                            c0178g2.m354d(C0182K.m360d(1, parameterizedType3), annotationArr4);
                                            aVar.f581f = true;
                                            c0207y = new AbstractC0208z.c<>(i18, method3, ((InterfaceC0437d) annotation).encoded());
                                        } else if (annotation instanceof InterfaceC0450q) {
                                            aVar.m350c(i18, type);
                                            if (!aVar.f592q) {
                                                throw C0182K.m367k(method3, i18, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                            InterfaceC0450q interfaceC0450q = (InterfaceC0450q) annotation;
                                            aVar.f582g = true;
                                            String strValue5 = interfaceC0450q.value();
                                            Class<?> clsM361e8 = C0182K.m361e(type);
                                            if (strValue5.isEmpty()) {
                                                boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsM361e8);
                                                AbstractC0208z.m mVar = AbstractC0208z.m.f725a;
                                                if (zIsAssignableFrom) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw C0182K.m367k(method3, i18, clsM361e8.getSimpleName() + " must include generic type (e.g., " + clsM361e8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    if (!C19603x.b.class.isAssignableFrom(C0182K.m361e(C0182K.m360d(0, (ParameterizedType) type)))) {
                                                        throw C0182K.m367k(method3, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    c0207y = new C0206x(mVar);
                                                } else if (clsM361e8.isArray()) {
                                                    if (!C19603x.b.class.isAssignableFrom(clsM361e8.getComponentType())) {
                                                        throw C0182K.m367k(method3, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    c0207y = new C0207y(mVar);
                                                } else {
                                                    if (!C19603x.b.class.isAssignableFrom(clsM361e8)) {
                                                        throw C0182K.m367k(method3, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    c0207y = mVar;
                                                }
                                            } else {
                                                C19599t c19599tM26037c = C19599t.b.m26037c("Content-Disposition", C1364j.m2297c("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", interfaceC0450q.encoding());
                                                if (Iterable.class.isAssignableFrom(clsM361e8)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw C0182K.m367k(method3, i18, clsM361e8.getSimpleName() + " must include generic type (e.g., " + clsM361e8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    Type typeM360d5 = C0182K.m360d(0, (ParameterizedType) type);
                                                    if (C19603x.b.class.isAssignableFrom(C0182K.m361e(typeM360d5))) {
                                                        throw C0182K.m367k(method3, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    c0207y = new C0206x(new AbstractC0208z.g(method3, i18, c19599tM26037c, c0178g2.m352b(typeM360d5, annotationArr4, annotationArr2)));
                                                } else if (clsM361e8.isArray()) {
                                                    Class<?> clsM348a = C0175D.a.m348a(clsM361e8.getComponentType());
                                                    if (C19603x.b.class.isAssignableFrom(clsM348a)) {
                                                        throw C0182K.m367k(method3, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    c0207y = new C0207y(new AbstractC0208z.g(method3, i18, c19599tM26037c, c0178g2.m352b(clsM348a, annotationArr4, annotationArr2)));
                                                } else {
                                                    if (C19603x.b.class.isAssignableFrom(clsM361e8)) {
                                                        throw C0182K.m367k(method3, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    gVar = new AbstractC0208z.g<>(method3, i18, c19599tM26037c, c0178g2.m352b(type, annotationArr4, annotationArr2));
                                                }
                                            }
                                        } else {
                                            if (annotation instanceof InterfaceC0451r) {
                                                aVar.m350c(i18, type);
                                                if (!aVar.f592q) {
                                                    throw C0182K.m367k(method3, i18, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                aVar.f582g = true;
                                                Class<?> clsM361e9 = C0182K.m361e(type);
                                                if (!Map.class.isAssignableFrom(clsM361e9)) {
                                                    throw C0182K.m367k(method3, i18, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeM362f4 = C0182K.m362f(type, clsM361e9);
                                                if (!(typeM362f4 instanceof ParameterizedType)) {
                                                    throw C0182K.m367k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeM362f4;
                                                Type typeM360d6 = C0182K.m360d(0, parameterizedType4);
                                                if (String.class != typeM360d6) {
                                                    throw C0182K.m367k(method3, i18, "@PartMap keys must be of type String: " + typeM360d6, new Object[0]);
                                                }
                                                Type typeM360d7 = C0182K.m360d(1, parameterizedType4);
                                                if (C19603x.b.class.isAssignableFrom(C0182K.m361e(typeM360d7))) {
                                                    throw C0182K.m367k(method3, i18, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                oVar = new AbstractC0208z.h<>(method3, i18, c0178g2.m352b(typeM360d7, annotationArr4, annotationArr2), ((InterfaceC0451r) annotation).encoding());
                                            } else if (annotation instanceof InterfaceC0434a) {
                                                aVar.m350c(i18, type);
                                                if (aVar.f591p || aVar.f592q) {
                                                    throw C0182K.m367k(method3, i18, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (aVar.f583h) {
                                                    throw C0182K.m367k(method3, i18, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    InterfaceC0190h<T, AbstractC19574C> interfaceC0190hM352b = c0178g2.m352b(type, annotationArr4, annotationArr2);
                                                    aVar.f583h = true;
                                                    oVar = new AbstractC0208z.a<>(method3, i18, interfaceC0190hM352b);
                                                } catch (RuntimeException e10) {
                                                    throw C0182K.m368l(method3, e10, i18, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof InterfaceC0457x) {
                                                aVar.m350c(i18, type);
                                                Class<?> clsM361e10 = C0182K.m361e(type);
                                                for (int i22 = i18 - 1; i22 >= 0; i22--) {
                                                    AbstractC0208z<?> abstractC0208z2 = aVar.f597v[i22];
                                                    if ((abstractC0208z2 instanceof AbstractC0208z.o) && ((AbstractC0208z.o) abstractC0208z2).f728a.equals(clsM361e10)) {
                                                        StringBuilder sb2 = new StringBuilder("@Tag type ");
                                                        C2460I.m3874b(clsM361e10, sb2, " is duplicate of ");
                                                        sb2.append(C0172A.f546a.mo338a(method3, i22));
                                                        sb2.append(" and would always overwrite its value.");
                                                        throw C0182K.m367k(method3, i18, sb2.toString(), new Object[0]);
                                                    }
                                                }
                                                oVar = new AbstractC0208z.o<>(clsM361e10);
                                            } else {
                                                c0207y = null;
                                            }
                                            c0207y = oVar;
                                        }
                                        c0207y = gVar;
                                    }
                                }
                                if (c0207y != null) {
                                    if (abstractC0208z == null) {
                                        throw C0182K.m367k(method3, i18, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    abstractC0208z = c0207y;
                                }
                                i15 = i20 + 1;
                                annotationArr3 = annotationArr;
                                i17 = i10;
                                length2 = i21;
                                length3 = i12;
                                abstractC0208zArr2 = abstractC0208zArr;
                                i19 = i11;
                                str2 = str;
                            }
                            str = str2;
                            abstractC0208zArr = abstractC0208zArr2;
                            i11 = i19;
                            i12 = length3;
                            if (c0207y != null) {
                                if (abstractC0208z == null) {
                                    throw C0182K.m367k(method3, i18, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                abstractC0208z = c0207y;
                            }
                            i15 = i20 + 1;
                            annotationArr3 = annotationArr;
                            i17 = i10;
                            length2 = i21;
                            length3 = i12;
                            abstractC0208zArr2 = abstractC0208zArr;
                            i19 = i11;
                            str2 = str;
                        }
                    } else {
                        abstractC0208z = null;
                        annotationArr = annotationArr3;
                    }
                    int i23 = length2;
                    int i24 = i17;
                    String str3 = str2;
                    AbstractC0208z<?>[] abstractC0208zArr3 = abstractC0208zArr2;
                    int i25 = i19;
                    if (abstractC0208z == null) {
                        if (i25 != 0) {
                            try {
                                if (C0182K.m361e(type) == Continuation.class) {
                                    aVar.f598w = true;
                                    abstractC0208z = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw C0182K.m367k(method3, i18, "No Retrofit annotation found.", new Object[0]);
                    }
                    abstractC0208zArr3[i18] = abstractC0208z;
                    i18++;
                    annotationArr3 = annotationArr;
                    i17 = i24;
                    length2 = i23;
                    str2 = str3;
                    i15 = 0;
                }
                String str4 = str2;
                if (aVar.f593r == null && !aVar.f588m) {
                    throw C0182K.m366j(method3, null, "Missing either @%s URL or @Url parameter.", aVar.f589n);
                }
                boolean z14 = aVar.f591p;
                if (!z14 && !aVar.f592q && !aVar.f590o && aVar.f583h) {
                    throw C0182K.m366j(method3, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z14 && !aVar.f581f) {
                    throw C0182K.m366j(method3, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (aVar.f592q && !aVar.f582g) {
                    throw C0182K.m366j(method3, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                C0175D c0175d = new C0175D(aVar);
                Type genericReturnType2 = method.getGenericReturnType();
                if (C0182K.m363g(genericReturnType2)) {
                    throw C0182K.m366j(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw C0182K.m366j(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z15 = c0175d.f573k;
                if (z15) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type type2 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (type2 instanceof WildcardType) {
                        type2 = ((WildcardType) type2).getLowerBounds()[0];
                    }
                    if (C0182K.m361e(type2) == C0176E.class && (type2 instanceof ParameterizedType)) {
                        typeM360d = C0182K.m360d(0, (ParameterizedType) type2);
                        zM365i = false;
                        z12 = true;
                    } else {
                        if (C0182K.m361e(type2) == InterfaceC0186d.class) {
                            throw C0182K.m366j(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", C0182K.m360d(0, (ParameterizedType) type2));
                        }
                        zM365i = C0182K.m365i(type2);
                        typeM360d = type2;
                        z12 = false;
                    }
                    genericReturnType = new C0182K.b(null, InterfaceC0186d.class, typeM360d);
                    if (!C0182K.m364h(InterfaceC0180I.class, annotations)) {
                        Annotation[] annotationArr5 = new Annotation[annotations.length + 1];
                        annotationArr5[0] = C0181J.f609a;
                        System.arraycopy(annotations, 0, annotationArr5, 1, annotations.length);
                        annotations = annotationArr5;
                    }
                    z10 = z12;
                    z11 = zM365i;
                    method2 = method;
                } else {
                    method2 = method;
                    genericReturnType = method2.getGenericReturnType();
                    z10 = false;
                    z11 = false;
                }
                try {
                    InterfaceC0187e<?, ?> interfaceC0187eM351a = c0178g.m351a(genericReturnType, annotations);
                    Type typeMo380a = interfaceC0187eM351a.mo380a();
                    if (typeMo380a == C19575D.class) {
                        throw C0182K.m366j(method2, null, "'" + C0182K.m361e(typeMo380a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeMo380a == C0176E.class) {
                        throw C0182K.m366j(method2, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (c0175d.f565c.equals(str4) && !Void.class.equals(typeMo380a) && !C0182K.m365i(typeMo380a)) {
                        throw C0182K.m366j(method2, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        InterfaceC0190h<AbstractC19577F, T> interfaceC0190hM353c = c0178g.m353c(typeMo380a, method2.getAnnotations());
                        InterfaceC19584e.a aVar2 = c0178g.f604b;
                        if (z15) {
                            return z10 ? new AbstractC0197o.c(c0175d, aVar2, interfaceC0190hM353c, interfaceC0187eM351a) : new AbstractC0197o.b(c0175d, aVar2, interfaceC0190hM353c, interfaceC0187eM351a, z11);
                        }
                        return new AbstractC0197o.a(c0175d, aVar2, interfaceC0190hM353c, interfaceC0187eM351a);
                    } catch (RuntimeException e11) {
                        throw C0182K.m366j(method2, e11, "Unable to create converter for %s", typeMo380a);
                    }
                } catch (RuntimeException e12) {
                    throw C0182K.m366j(method2, e12, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr2[i16];
            if (annotation2 instanceof InterfaceC0435b) {
                aVar.m349b("DELETE", ((InterfaceC0435b) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC0439f) {
                aVar.m349b("GET", ((InterfaceC0439f) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC0440g) {
                aVar.m349b("HEAD", ((InterfaceC0440g) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC0447n) {
                aVar.m349b("PATCH", ((InterfaceC0447n) annotation2).value(), r11);
            } else if (annotation2 instanceof InterfaceC0448o) {
                aVar.m349b("POST", ((InterfaceC0448o) annotation2).value(), r11);
            } else if (annotation2 instanceof InterfaceC0449p) {
                aVar.m349b("PUT", ((InterfaceC0449p) annotation2).value(), r11);
            } else if (annotation2 instanceof InterfaceC0446m) {
                aVar.m349b("OPTIONS", ((InterfaceC0446m) annotation2).value(), false);
            } else {
                if (annotation2 instanceof InterfaceC0441h) {
                    InterfaceC0441h interfaceC0441h = (InterfaceC0441h) annotation2;
                    aVar.m349b(interfaceC0441h.method(), interfaceC0441h.path(), interfaceC0441h.hasBody());
                } else if (annotation2 instanceof InterfaceC0444k) {
                    InterfaceC0444k interfaceC0444k = (InterfaceC0444k) annotation2;
                    String[] strArrValue = interfaceC0444k.value();
                    if (strArrValue.length == 0) {
                        throw C0182K.m366j(method3, null, "@Headers annotation is empty.", new Object[0]);
                    }
                    boolean zAllowUnsafeNonAsciiValues = interfaceC0444k.allowUnsafeNonAsciiValues();
                    C19599t.a aVar3 = new C19599t.a();
                    int length4 = strArrValue.length;
                    int i26 = 0;
                    ?? r12 = r11;
                    while (i26 < length4) {
                        ?? r16 = r12;
                        String str5 = strArrValue[i26];
                        int iIndexOf = str5.indexOf(58);
                        if (iIndexOf != i14 && iIndexOf != 0) {
                            int i27 = i14;
                            if (iIndexOf != str5.length() - 1) {
                                String strSubstring = str5.substring(0, iIndexOf);
                                String strTrim = str5.substring(iIndexOf + 1).trim();
                                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                                    try {
                                        Pattern pattern = C19602w.f63065e;
                                        aVar.f595t = C19602w.a.m26062a(strTrim);
                                    } catch (IllegalArgumentException e13) {
                                        throw C0182K.m366j(method3, e13, "Malformed content type: %s", strTrim);
                                    }
                                } else if (zAllowUnsafeNonAsciiValues) {
                                    aVar3.m26031d(strSubstring, strTrim);
                                } else {
                                    aVar3.m26028a(strSubstring, strTrim);
                                }
                                i26++;
                                r12 = r16 == true ? 1 : 0;
                                i14 = i27;
                            }
                        }
                        throw C0182K.m366j(method3, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str5);
                    }
                    i13 = i14;
                    aVar.f594s = aVar3.m26032e();
                    r10 = r12 == true ? 1 : 0;
                } else {
                    i13 = i14;
                    boolean z16 = r11 == true ? 1 : 0;
                    if (!(annotation2 instanceof InterfaceC0445l)) {
                        r10 = z16 ? 1 : 0;
                        if (!(annotation2 instanceof InterfaceC0438e)) {
                            continue;
                        } else {
                            if (aVar.f592q) {
                                throw C0182K.m366j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                            }
                            aVar.f591p = r10;
                        }
                    } else {
                        if (aVar.f591p) {
                            throw C0182K.m366j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        r10 = z16 ? 1 : 0;
                        aVar.f592q = r10;
                    }
                }
                i16 += r10;
                r11 = r10;
                i14 = i13;
            }
            i13 = i14;
            r10 = r11 == true ? 1 : 0;
            i16 += r10;
            r11 = r10;
            i14 = i13;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo356a(Object[] objArr, Object obj);
}
