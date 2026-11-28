package hk;

import H.C1151a;
import fk.C4956a0;
import gk.AbstractC5005c;
import gk.EnumC5003a;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59301a;

        static {
            int[] iArr = new int[EnumC5003a.values().length];
            try {
                iArr[EnumC5003a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5003a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5003a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59301a = iArr;
        }
    }

    public static final void a(p044bk.j jVar, p044bk.j jVar2, String str) {
        if (jVar instanceof p044bk.g) {
            p088dk.e descriptor = jVar2.getDescriptor();
            kotlin.jvm.internal.l.g(descriptor, "<this>");
            if (C4956a0.a(descriptor).contains(str)) {
                StringBuilder sbB = A6.m.b("Sealed class '", jVar2.getDescriptor().h(), "' cannot be serialized as base class '", ((p044bk.g) jVar).getDescriptor().h(), "' because it has property name that conflicts with JSON class discriminator '");
                sbB.append(str);
                sbB.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                throw new IllegalStateException(sbB.toString().toString());
            }
        }
    }

    public static final void b(p088dk.i kind) {
        kotlin.jvm.internal.l.g(kind, "kind");
        if (kind instanceof dk.i.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof p088dk.d) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof p088dk.c) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String c(p088dk.e eVar, AbstractC5005c json) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(json, "json");
        for (Annotation annotation : eVar.getAnnotations()) {
            if (annotation instanceof gk.h) {
                return ((gk.h) annotation).discriminator();
            }
        }
        return json.f58900a.f58928h;
    }

    public static final void d(gk.l element, String str) {
        kotlin.jvm.internal.l.g(element, "element");
        StringBuilder sbH = C1151a.h("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        sbH.append(kotlin.jvm.internal.G.f62970a.b(element.getClass()).i());
        sbH.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new C5040w(sbH.toString());
    }
}
