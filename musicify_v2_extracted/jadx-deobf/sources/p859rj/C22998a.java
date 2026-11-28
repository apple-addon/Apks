package p859rj;

import dj.C18164c;
import dj.C18165d;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p515Yi.C7996a;
import p515Yi.C7997b;
import p515Yi.C7998c;
import p515Yi.C8001f;
import p515Yi.C8003h;
import p515Yi.C8006k;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p515Yi.C8015t;
import p536Zi.C8345b;
import p626ej.AbstractC18320h;
import p626ej.C18318f;
import p820pj.C21670a;

/* JADX INFO: renamed from: rj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22998a extends C21670a {

    /* JADX INFO: renamed from: m */
    public static final C22998a f76875m;

    static {
        C18318f c18318f = new C18318f();
        C8345b.m10872a(c18318f);
        AbstractC18320h.f<C8006k, Integer> packageFqName = C8345b.f29001a;
        C19981l.m26524f(packageFqName, "packageFqName");
        AbstractC18320h.f<C7998c, List<C7996a>> constructorAnnotation = C8345b.f29003c;
        C19981l.m26524f(constructorAnnotation, "constructorAnnotation");
        AbstractC18320h.f<C7997b, List<C7996a>> classAnnotation = C8345b.f29002b;
        C19981l.m26524f(classAnnotation, "classAnnotation");
        AbstractC18320h.f<C8003h, List<C7996a>> functionAnnotation = C8345b.f29004d;
        C19981l.m26524f(functionAnnotation, "functionAnnotation");
        AbstractC18320h.f<C8008m, List<C7996a>> propertyAnnotation = C8345b.f29005e;
        C19981l.m26524f(propertyAnnotation, "propertyAnnotation");
        AbstractC18320h.f<C8008m, List<C7996a>> propertyGetterAnnotation = C8345b.f29006f;
        C19981l.m26524f(propertyGetterAnnotation, "propertyGetterAnnotation");
        AbstractC18320h.f<C8008m, List<C7996a>> propertySetterAnnotation = C8345b.f29007g;
        C19981l.m26524f(propertySetterAnnotation, "propertySetterAnnotation");
        AbstractC18320h.f<C8001f, List<C7996a>> enumEntryAnnotation = C8345b.f29009i;
        C19981l.m26524f(enumEntryAnnotation, "enumEntryAnnotation");
        AbstractC18320h.f<C8008m, C7996a.b.c> compileTimeValue = C8345b.f29008h;
        C19981l.m26524f(compileTimeValue, "compileTimeValue");
        AbstractC18320h.f<C8015t, List<C7996a>> parameterAnnotation = C8345b.f29010j;
        C19981l.m26524f(parameterAnnotation, "parameterAnnotation");
        AbstractC18320h.f<C8011p, List<C7996a>> typeAnnotation = C8345b.f29011k;
        C19981l.m26524f(typeAnnotation, "typeAnnotation");
        AbstractC18320h.f<C8013r, List<C7996a>> typeParameterAnnotation = C8345b.f29012l;
        C19981l.m26524f(typeParameterAnnotation, "typeParameterAnnotation");
        f76875m = new C22998a(c18318f, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* JADX INFO: renamed from: a */
    public static String m29331a(C18164c fqName) {
        String strM24185e;
        C19981l.m26525g(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        C18165d c18165d = fqName.f58406a;
        sb2.append(C1732w.m2971C(c18165d.f58409a, '.', '/'));
        sb2.append('/');
        if (c18165d.m24175c()) {
            strM24185e = "default-package";
        } else {
            strM24185e = c18165d.m24177f().m24185e();
            C19981l.m26524f(strM24185e, "asString(...)");
        }
        sb2.append(strM24185e.concat(".kotlin_builtins"));
        return sb2.toString();
    }
}
