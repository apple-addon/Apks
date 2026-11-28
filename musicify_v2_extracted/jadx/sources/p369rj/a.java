package p369rj;

import Gj.w;
import Yi.c;
import Yi.k;
import Yi.m;
import Yi.p;
import Yi.r;
import Yi.t;
import Zi.b;
import java.util.List;
import kotlin.jvm.internal.l;
import p087dj.d;
import p109ej.f;
import p109ej.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p329pj.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f75149m;

    static {
        f fVar = new f();
        b.a(fVar);
        h.f<k, Integer> packageFqName = b.f28594a;
        l.f(packageFqName, "packageFqName");
        h.f<c, List<Yi.a>> constructorAnnotation = b.f28596c;
        l.f(constructorAnnotation, "constructorAnnotation");
        h.f<Yi.b, List<Yi.a>> classAnnotation = b.f28595b;
        l.f(classAnnotation, "classAnnotation");
        h.f<Yi.h, List<Yi.a>> functionAnnotation = b.f28597d;
        l.f(functionAnnotation, "functionAnnotation");
        h.f<m, List<Yi.a>> propertyAnnotation = b.f28598e;
        l.f(propertyAnnotation, "propertyAnnotation");
        h.f<m, List<Yi.a>> propertyGetterAnnotation = b.f28599f;
        l.f(propertyGetterAnnotation, "propertyGetterAnnotation");
        h.f<m, List<Yi.a>> propertySetterAnnotation = b.f28600g;
        l.f(propertySetterAnnotation, "propertySetterAnnotation");
        h.f<Yi.f, List<Yi.a>> enumEntryAnnotation = b.f28602i;
        l.f(enumEntryAnnotation, "enumEntryAnnotation");
        h.f<m, Yi.a.b.c> compileTimeValue = b.f28601h;
        l.f(compileTimeValue, "compileTimeValue");
        h.f<t, List<Yi.a>> parameterAnnotation = b.f28603j;
        l.f(parameterAnnotation, "parameterAnnotation");
        h.f<p, List<Yi.a>> typeAnnotation = b.f28604k;
        l.f(typeAnnotation, "typeAnnotation");
        h.f<r, List<Yi.a>> typeParameterAnnotation = b.l;
        l.f(typeParameterAnnotation, "typeParameterAnnotation");
        f75149m = new a(fVar, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public static String a(p087dj.c fqName) {
        String strE;
        l.g(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        d dVar = fqName.f56897a;
        sb2.append(w.C(dVar.f56900a, '.', '/'));
        sb2.append('/');
        if (dVar.c()) {
            strE = "default-package";
        } else {
            strE = dVar.f().e();
            l.f(strE, "asString(...)");
        }
        sb2.append(strE.concat(".kotlin_builtins"));
        return sb2.toString();
    }
}
