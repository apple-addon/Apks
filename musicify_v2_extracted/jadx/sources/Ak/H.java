package Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;
import jk.InterfaceC5166e;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H<T> {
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
    public static o b(G g10, Method method) {
        Method method2;
        Type genericReturnType;
        boolean z10;
        boolean z11;
        boolean zI;
        Type typeD;
        boolean z12;
        z<?> zVar;
        Annotation[][] annotationArr;
        int i10;
        z<?>[] zVarArr;
        int i11;
        String str;
        int i12;
        z<?> yVar;
        z<?> oVar;
        z<?> gVar;
        z<?> yVar2;
        int i13;
        ?? r10;
        int i14 = -1;
        int i15 = 0;
        ?? r11 = 1;
        ?? aVar = new D.a(g10, method);
        Annotation[] annotationArr2 = aVar.f603c;
        int length = annotationArr2.length;
        int i16 = 0;
        while (true) {
            Method method3 = aVar.f602b;
            String str2 = "HEAD";
            if (i16 >= length) {
                if (aVar.f613n == null) {
                    throw K.j(method3, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!aVar.f614o) {
                    if (aVar.f616q) {
                        throw K.j(method3, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (aVar.f615p) {
                        throw K.j(method3, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr3 = aVar.f604d;
                int length2 = annotationArr3.length;
                aVar.f621v = new z[length2];
                int i17 = length2 - 1;
                int i18 = 0;
                while (i18 < length2) {
                    z<?>[] zVarArr2 = aVar.f621v;
                    Type type = aVar.f605e[i18];
                    Annotation[] annotationArr4 = annotationArr3[i18];
                    int i19 = i18 == i17 ? 1 : i15;
                    if (annotationArr4 != null) {
                        int length3 = annotationArr4.length;
                        zVar = null;
                        while (true) {
                            annotationArr = annotationArr3;
                            if (i15 >= length3) {
                                break;
                            }
                            Annotation annotation = annotationArr4[i15];
                            int i20 = i15;
                            int i21 = length2;
                            if (annotation instanceof Bk.y) {
                                aVar.c(i18, type);
                                if (aVar.f612m) {
                                    throw K.k(method3, i18, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (aVar.f609i) {
                                    throw K.k(method3, i18, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (aVar.f610j) {
                                    throw K.k(method3, i18, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (aVar.f611k) {
                                    throw K.k(method3, i18, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (aVar.l) {
                                    throw K.k(method3, i18, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (aVar.f617r != null) {
                                    throw K.k(method3, i18, "@Url cannot be used with @%s URL", aVar.f613n);
                                }
                                aVar.f612m = true;
                                if (type != jk.u.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw K.k(method3, i18, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                yVar = new z.n(method3, i18);
                                i10 = i17;
                            } else {
                                i10 = i17;
                                boolean z13 = annotation instanceof Bk.s;
                                G g11 = aVar.f601a;
                                if (z13) {
                                    aVar.c(i18, type);
                                    if (aVar.f610j) {
                                        throw K.k(method3, i18, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (aVar.f611k) {
                                        throw K.k(method3, i18, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (aVar.l) {
                                        throw K.k(method3, i18, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (aVar.f612m) {
                                        throw K.k(method3, i18, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (aVar.f617r == null) {
                                        throw K.k(method3, i18, "@Path can only be used with relative url on @%s", aVar.f613n);
                                    }
                                    aVar.f609i = true;
                                    Bk.s sVar = (Bk.s) annotation;
                                    String strValue = sVar.value();
                                    if (!D.a.f600y.matcher(strValue).matches()) {
                                        throw K.k(method3, i18, "@Path parameter name must match %s. Found: %s", D.a.f599x.pattern(), strValue);
                                    }
                                    if (!aVar.f620u.contains(strValue)) {
                                        throw K.k(method3, i18, "URL \"%s\" does not contain \"{%s}\".", aVar.f617r, strValue);
                                    }
                                    g11.d(type, annotationArr4);
                                    yVar = new z.i(method3, i18, strValue, sVar.encoded());
                                } else {
                                    zVarArr = zVarArr2;
                                    i11 = i19;
                                    if (annotation instanceof Bk.t) {
                                        aVar.c(i18, type);
                                        Bk.t tVar = (Bk.t) annotation;
                                        String strValue2 = tVar.value();
                                        boolean zEncoded = tVar.encoded();
                                        i12 = length3;
                                        Class<?> clsE = K.e(type);
                                        str = str2;
                                        aVar.f610j = true;
                                        if (Iterable.class.isAssignableFrom(clsE)) {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw K.k(method3, i18, clsE.getSimpleName() + " must include generic type (e.g., " + clsE.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            g11.d(K.d(0, (ParameterizedType) type), annotationArr4);
                                            yVar2 = new x(new z.j(strValue2, zEncoded));
                                        } else if (clsE.isArray()) {
                                            g11.d(D.a.a(clsE.getComponentType()), annotationArr4);
                                            yVar2 = new y(new z.j(strValue2, zEncoded));
                                        } else {
                                            g11.d(type, annotationArr4);
                                            gVar = new z.j<>(strValue2, zEncoded);
                                            yVar = gVar;
                                        }
                                        yVar = yVar2;
                                    } else {
                                        str = str2;
                                        i12 = length3;
                                        if (annotation instanceof Bk.v) {
                                            aVar.c(i18, type);
                                            boolean zEncoded2 = ((Bk.v) annotation).encoded();
                                            Class<?> clsE2 = K.e(type);
                                            aVar.f611k = true;
                                            if (Iterable.class.isAssignableFrom(clsE2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw K.k(method3, i18, clsE2.getSimpleName() + " must include generic type (e.g., " + clsE2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                g11.d(K.d(0, (ParameterizedType) type), annotationArr4);
                                                yVar2 = new x(new z.l(zEncoded2));
                                            } else if (clsE2.isArray()) {
                                                g11.d(D.a.a(clsE2.getComponentType()), annotationArr4);
                                                yVar2 = new y(new z.l(zEncoded2));
                                            } else {
                                                g11.d(type, annotationArr4);
                                                gVar = new z.l<>(zEncoded2);
                                            }
                                            yVar = yVar2;
                                        } else if (annotation instanceof Bk.u) {
                                            aVar.c(i18, type);
                                            Class<?> clsE3 = K.e(type);
                                            aVar.l = true;
                                            if (!Map.class.isAssignableFrom(clsE3)) {
                                                throw K.k(method3, i18, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeF = K.f(type, clsE3);
                                            if (!(typeF instanceof ParameterizedType)) {
                                                throw K.k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeF;
                                            Type typeD2 = K.d(0, parameterizedType);
                                            if (String.class != typeD2) {
                                                throw K.k(method3, i18, "@QueryMap keys must be of type String: " + typeD2, new Object[0]);
                                            }
                                            g11.d(K.d(1, parameterizedType), annotationArr4);
                                            gVar = new z.k<>(i18, method3, ((Bk.u) annotation).encoded());
                                        } else if (annotation instanceof Bk.i) {
                                            aVar.c(i18, type);
                                            Bk.i iVar = (Bk.i) annotation;
                                            String strValue3 = iVar.value();
                                            Class<?> clsE4 = K.e(type);
                                            if (Iterable.class.isAssignableFrom(clsE4)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw K.k(method3, i18, clsE4.getSimpleName() + " must include generic type (e.g., " + clsE4.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                g11.d(K.d(0, (ParameterizedType) type), annotationArr4);
                                                yVar = new x(new z.d(strValue3, iVar.allowUnsafeNonAsciiValues()));
                                            } else if (clsE4.isArray()) {
                                                g11.d(D.a.a(clsE4.getComponentType()), annotationArr4);
                                                yVar = new y(new z.d(strValue3, iVar.allowUnsafeNonAsciiValues()));
                                            } else {
                                                g11.d(type, annotationArr4);
                                                gVar = new z.d<>(strValue3, iVar.allowUnsafeNonAsciiValues());
                                            }
                                        } else if (annotation instanceof Bk.j) {
                                            if (type == jk.t.class) {
                                                yVar = new z.f(method3, i18);
                                            } else {
                                                aVar.c(i18, type);
                                                Class<?> clsE5 = K.e(type);
                                                if (!Map.class.isAssignableFrom(clsE5)) {
                                                    throw K.k(method3, i18, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                }
                                                Type typeF2 = K.f(type, clsE5);
                                                if (!(typeF2 instanceof ParameterizedType)) {
                                                    throw K.k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType2 = (ParameterizedType) typeF2;
                                                Type typeD3 = K.d(0, parameterizedType2);
                                                if (String.class != typeD3) {
                                                    throw K.k(method3, i18, "@HeaderMap keys must be of type String: " + typeD3, new Object[0]);
                                                }
                                                g11.d(K.d(1, parameterizedType2), annotationArr4);
                                                yVar = new z.e<>(i18, method3, ((Bk.j) annotation).allowUnsafeNonAsciiValues());
                                            }
                                        } else if (annotation instanceof Bk.c) {
                                            aVar.c(i18, type);
                                            if (!aVar.f615p) {
                                                throw K.k(method3, i18, "@Field parameters can only be used with form encoding.", new Object[0]);
                                            }
                                            Bk.c cVar = (Bk.c) annotation;
                                            String strValue4 = cVar.value();
                                            boolean zEncoded3 = cVar.encoded();
                                            aVar.f606f = true;
                                            Class<?> clsE6 = K.e(type);
                                            if (Iterable.class.isAssignableFrom(clsE6)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw K.k(method3, i18, clsE6.getSimpleName() + " must include generic type (e.g., " + clsE6.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                g11.d(K.d(0, (ParameterizedType) type), annotationArr4);
                                                yVar = new x(new z.b(strValue4, zEncoded3));
                                            } else if (clsE6.isArray()) {
                                                g11.d(D.a.a(clsE6.getComponentType()), annotationArr4);
                                                yVar = new y(new z.b(strValue4, zEncoded3));
                                            } else {
                                                g11.d(type, annotationArr4);
                                                gVar = new z.b<>(strValue4, zEncoded3);
                                            }
                                        } else if (annotation instanceof Bk.d) {
                                            aVar.c(i18, type);
                                            if (!aVar.f615p) {
                                                throw K.k(method3, i18, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                            }
                                            Class<?> clsE7 = K.e(type);
                                            if (!Map.class.isAssignableFrom(clsE7)) {
                                                throw K.k(method3, i18, "@FieldMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeF3 = K.f(type, clsE7);
                                            if (!(typeF3 instanceof ParameterizedType)) {
                                                throw K.k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType3 = (ParameterizedType) typeF3;
                                            Type typeD4 = K.d(0, parameterizedType3);
                                            if (String.class != typeD4) {
                                                throw K.k(method3, i18, "@FieldMap keys must be of type String: " + typeD4, new Object[0]);
                                            }
                                            g11.d(K.d(1, parameterizedType3), annotationArr4);
                                            aVar.f606f = true;
                                            yVar = new z.c<>(i18, method3, ((Bk.d) annotation).encoded());
                                        } else if (annotation instanceof Bk.q) {
                                            aVar.c(i18, type);
                                            if (!aVar.f616q) {
                                                throw K.k(method3, i18, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                            Bk.q qVar = (Bk.q) annotation;
                                            aVar.f607g = true;
                                            String strValue5 = qVar.value();
                                            Class<?> clsE8 = K.e(type);
                                            if (strValue5.isEmpty()) {
                                                boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsE8);
                                                z.m mVar = z.m.f748a;
                                                if (zIsAssignableFrom) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw K.k(method3, i18, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    if (!jk.x.b.class.isAssignableFrom(K.e(K.d(0, (ParameterizedType) type)))) {
                                                        throw K.k(method3, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    yVar = new x(mVar);
                                                } else if (clsE8.isArray()) {
                                                    if (!jk.x.b.class.isAssignableFrom(clsE8.getComponentType())) {
                                                        throw K.k(method3, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    yVar = new y(mVar);
                                                } else {
                                                    if (!jk.x.b.class.isAssignableFrom(clsE8)) {
                                                        throw K.k(method3, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    yVar = mVar;
                                                }
                                            } else {
                                                jk.t tVarC = jk.t.b.c("Content-Disposition", F9.j.c("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", qVar.encoding());
                                                if (Iterable.class.isAssignableFrom(clsE8)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw K.k(method3, i18, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    Type typeD5 = K.d(0, (ParameterizedType) type);
                                                    if (jk.x.b.class.isAssignableFrom(K.e(typeD5))) {
                                                        throw K.k(method3, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    yVar = new x(new z.g(method3, i18, tVarC, g11.b(typeD5, annotationArr4, annotationArr2)));
                                                } else if (clsE8.isArray()) {
                                                    Class<?> clsA = D.a.a(clsE8.getComponentType());
                                                    if (jk.x.b.class.isAssignableFrom(clsA)) {
                                                        throw K.k(method3, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    yVar = new y(new z.g(method3, i18, tVarC, g11.b(clsA, annotationArr4, annotationArr2)));
                                                } else {
                                                    if (jk.x.b.class.isAssignableFrom(clsE8)) {
                                                        throw K.k(method3, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    gVar = new z.g<>(method3, i18, tVarC, g11.b(type, annotationArr4, annotationArr2));
                                                }
                                            }
                                        } else {
                                            if (annotation instanceof Bk.r) {
                                                aVar.c(i18, type);
                                                if (!aVar.f616q) {
                                                    throw K.k(method3, i18, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                aVar.f607g = true;
                                                Class<?> clsE9 = K.e(type);
                                                if (!Map.class.isAssignableFrom(clsE9)) {
                                                    throw K.k(method3, i18, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeF4 = K.f(type, clsE9);
                                                if (!(typeF4 instanceof ParameterizedType)) {
                                                    throw K.k(method3, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeF4;
                                                Type typeD6 = K.d(0, parameterizedType4);
                                                if (String.class != typeD6) {
                                                    throw K.k(method3, i18, "@PartMap keys must be of type String: " + typeD6, new Object[0]);
                                                }
                                                Type typeD7 = K.d(1, parameterizedType4);
                                                if (jk.x.b.class.isAssignableFrom(K.e(typeD7))) {
                                                    throw K.k(method3, i18, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                oVar = new z.h<>(method3, i18, g11.b(typeD7, annotationArr4, annotationArr2), ((Bk.r) annotation).encoding());
                                            } else if (annotation instanceof Bk.a) {
                                                aVar.c(i18, type);
                                                if (aVar.f615p || aVar.f616q) {
                                                    throw K.k(method3, i18, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (aVar.f608h) {
                                                    throw K.k(method3, i18, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    InterfaceC0954h<T, jk.C> interfaceC0954hB = g11.b(type, annotationArr4, annotationArr2);
                                                    aVar.f608h = true;
                                                    oVar = new z.a<>(method3, i18, interfaceC0954hB);
                                                } catch (RuntimeException e10) {
                                                    throw K.l(method3, e10, i18, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof Bk.x) {
                                                aVar.c(i18, type);
                                                Class<?> clsE10 = K.e(type);
                                                for (int i22 = i18 - 1; i22 >= 0; i22--) {
                                                    z<?> zVar2 = aVar.f621v[i22];
                                                    if ((zVar2 instanceof z.o) && ((z.o) zVar2).f751a.equals(clsE10)) {
                                                        StringBuilder sb2 = new StringBuilder("@Tag type ");
                                                        J3.I.b(clsE10, sb2, " is duplicate of ");
                                                        sb2.append(A.f572a.a(method3, i22));
                                                        sb2.append(" and would always overwrite its value.");
                                                        throw K.k(method3, i18, sb2.toString(), new Object[0]);
                                                    }
                                                }
                                                oVar = new z.o<>(clsE10);
                                            } else {
                                                yVar = null;
                                            }
                                            yVar = oVar;
                                        }
                                        yVar = gVar;
                                    }
                                }
                                if (yVar != null) {
                                    if (zVar == null) {
                                        throw K.k(method3, i18, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    zVar = yVar;
                                }
                                i15 = i20 + 1;
                                annotationArr3 = annotationArr;
                                i17 = i10;
                                length2 = i21;
                                length3 = i12;
                                zVarArr2 = zVarArr;
                                i19 = i11;
                                str2 = str;
                            }
                            str = str2;
                            zVarArr = zVarArr2;
                            i11 = i19;
                            i12 = length3;
                            if (yVar != null) {
                                if (zVar == null) {
                                    throw K.k(method3, i18, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                zVar = yVar;
                            }
                            i15 = i20 + 1;
                            annotationArr3 = annotationArr;
                            i17 = i10;
                            length2 = i21;
                            length3 = i12;
                            zVarArr2 = zVarArr;
                            i19 = i11;
                            str2 = str;
                        }
                    } else {
                        zVar = null;
                        annotationArr = annotationArr3;
                    }
                    int i23 = length2;
                    int i24 = i17;
                    String str3 = str2;
                    z<?>[] zVarArr3 = zVarArr2;
                    int i25 = i19;
                    if (zVar == null) {
                        if (i25 != 0) {
                            try {
                                if (K.e(type) == Continuation.class) {
                                    aVar.w = true;
                                    zVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw K.k(method3, i18, "No Retrofit annotation found.", new Object[0]);
                    }
                    zVarArr3[i18] = zVar;
                    i18++;
                    annotationArr3 = annotationArr;
                    i17 = i24;
                    length2 = i23;
                    str2 = str3;
                    i15 = 0;
                }
                String str4 = str2;
                if (aVar.f617r == null && !aVar.f612m) {
                    throw K.j(method3, null, "Missing either @%s URL or @Url parameter.", aVar.f613n);
                }
                boolean z14 = aVar.f615p;
                if (!z14 && !aVar.f616q && !aVar.f614o && aVar.f608h) {
                    throw K.j(method3, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z14 && !aVar.f606f) {
                    throw K.j(method3, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (aVar.f616q && !aVar.f607g) {
                    throw K.j(method3, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                D d10 = new D(aVar);
                Type genericReturnType2 = method.getGenericReturnType();
                if (K.g(genericReturnType2)) {
                    throw K.j(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw K.j(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z15 = d10.f598k;
                if (z15) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type type2 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (type2 instanceof WildcardType) {
                        type2 = ((WildcardType) type2).getLowerBounds()[0];
                    }
                    if (K.e(type2) == E.class && (type2 instanceof ParameterizedType)) {
                        typeD = K.d(0, (ParameterizedType) type2);
                        zI = false;
                        z12 = true;
                    } else {
                        if (K.e(type2) == InterfaceC0950d.class) {
                            throw K.j(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", K.d(0, (ParameterizedType) type2));
                        }
                        zI = K.i(type2);
                        typeD = type2;
                        z12 = false;
                    }
                    genericReturnType = new K.b(null, InterfaceC0950d.class, typeD);
                    if (!K.h(I.class, annotations)) {
                        Annotation[] annotationArr5 = new Annotation[annotations.length + 1];
                        annotationArr5[0] = J.f632a;
                        System.arraycopy(annotations, 0, annotationArr5, 1, annotations.length);
                        annotations = annotationArr5;
                    }
                    z10 = z12;
                    z11 = zI;
                    method2 = method;
                } else {
                    method2 = method;
                    genericReturnType = method2.getGenericReturnType();
                    z10 = false;
                    z11 = false;
                }
                try {
                    InterfaceC0951e<?, ?> interfaceC0951eA = g10.a(genericReturnType, annotations);
                    Type typeA = interfaceC0951eA.a();
                    if (typeA == jk.D.class) {
                        throw K.j(method2, null, "'" + K.e(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeA == E.class) {
                        throw K.j(method2, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (d10.f590c.equals(str4) && !Void.class.equals(typeA) && !K.i(typeA)) {
                        throw K.j(method2, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        InterfaceC0954h<jk.F, T> interfaceC0954hC = g10.c(typeA, method2.getAnnotations());
                        InterfaceC5166e.a aVar2 = g10.f627b;
                        if (z15) {
                            return z10 ? new o.c(d10, aVar2, interfaceC0954hC, interfaceC0951eA) : new o.b(d10, aVar2, interfaceC0954hC, interfaceC0951eA, z11);
                        }
                        return new o.a(d10, aVar2, interfaceC0954hC, interfaceC0951eA);
                    } catch (RuntimeException e11) {
                        throw K.j(method2, e11, "Unable to create converter for %s", typeA);
                    }
                } catch (RuntimeException e12) {
                    throw K.j(method2, e12, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr2[i16];
            if (annotation2 instanceof Bk.b) {
                aVar.b("DELETE", ((Bk.b) annotation2).value(), false);
            } else if (annotation2 instanceof Bk.f) {
                aVar.b("GET", ((Bk.f) annotation2).value(), false);
            } else if (annotation2 instanceof Bk.g) {
                aVar.b("HEAD", ((Bk.g) annotation2).value(), false);
            } else if (annotation2 instanceof Bk.n) {
                aVar.b("PATCH", ((Bk.n) annotation2).value(), r11);
            } else if (annotation2 instanceof Bk.o) {
                aVar.b("POST", ((Bk.o) annotation2).value(), r11);
            } else if (annotation2 instanceof Bk.p) {
                aVar.b("PUT", ((Bk.p) annotation2).value(), r11);
            } else if (annotation2 instanceof Bk.m) {
                aVar.b("OPTIONS", ((Bk.m) annotation2).value(), false);
            } else {
                if (annotation2 instanceof Bk.h) {
                    Bk.h hVar = (Bk.h) annotation2;
                    aVar.b(hVar.method(), hVar.path(), hVar.hasBody());
                } else if (annotation2 instanceof Bk.k) {
                    Bk.k kVar = (Bk.k) annotation2;
                    String[] strArrValue = kVar.value();
                    if (strArrValue.length == 0) {
                        throw K.j(method3, null, "@Headers annotation is empty.", new Object[0]);
                    }
                    boolean zAllowUnsafeNonAsciiValues = kVar.allowUnsafeNonAsciiValues();
                    jk.t.a aVar3 = new jk.t.a();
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
                                        Pattern pattern = jk.w.f61470e;
                                        aVar.f619t = jk.w.a.a(strTrim);
                                    } catch (IllegalArgumentException e13) {
                                        throw K.j(method3, e13, "Malformed content type: %s", strTrim);
                                    }
                                } else if (zAllowUnsafeNonAsciiValues) {
                                    aVar3.d(strSubstring, strTrim);
                                } else {
                                    aVar3.a(strSubstring, strTrim);
                                }
                                i26++;
                                r12 = r16 == true ? 1 : 0;
                                i14 = i27;
                            }
                        }
                        throw K.j(method3, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str5);
                    }
                    i13 = i14;
                    aVar.f618s = aVar3.e();
                    r10 = r12 == true ? 1 : 0;
                } else {
                    i13 = i14;
                    boolean z16 = r11 == true ? 1 : 0;
                    if (!(annotation2 instanceof Bk.l)) {
                        r10 = z16 ? 1 : 0;
                        if (!(annotation2 instanceof Bk.e)) {
                            continue;
                        } else {
                            if (aVar.f616q) {
                                throw K.j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                            }
                            aVar.f615p = r10;
                        }
                    } else {
                        if (aVar.f615p) {
                            throw K.j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        r10 = z16 ? 1 : 0;
                        aVar.f616q = r10;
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

    public abstract Object a(Object[] objArr, Object obj);
}
