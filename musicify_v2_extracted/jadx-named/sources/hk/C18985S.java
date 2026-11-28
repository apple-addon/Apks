package hk;

import dk.AbstractC18175c;
import dk.AbstractC18176d;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import fk.C18538a0;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p150H.C1787a;
import p569bk.C10095g;
import p569bk.InterfaceC10098j;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.EnumC18806a;
import p660gk.InterfaceC18813h;

/* JADX INFO: renamed from: hk.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18985S {

    /* JADX INFO: renamed from: hk.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60863a;

        static {
            int[] iArr = new int[EnumC18806a.values().length];
            try {
                iArr[EnumC18806a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18806a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18806a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60863a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m25184a(InterfaceC10098j interfaceC10098j, InterfaceC10098j interfaceC10098j2, String str) {
        if (interfaceC10098j instanceof C10095g) {
            InterfaceC18177e descriptor = interfaceC10098j2.getDescriptor();
            C19981l.m26525g(descriptor, "<this>");
            if (C18538a0.m24718a(descriptor).contains(str)) {
                StringBuilder sbM226b = C0087m.m226b("Sealed class '", interfaceC10098j2.getDescriptor().mo24201h(), "' cannot be serialized as base class '", ((C10095g) interfaceC10098j).getDescriptor().mo24201h(), "' because it has property name that conflicts with JSON class discriminator '");
                sbM226b.append(str);
                sbM226b.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                throw new IllegalStateException(sbM226b.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m25185b(AbstractC18181i kind) {
        C19981l.m26525g(kind, "kind");
        if (kind instanceof AbstractC18181i.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof AbstractC18176d) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof AbstractC18175c) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m25186c(InterfaceC18177e interfaceC18177e, AbstractC18808c json) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(json, "json");
        for (Annotation annotation : interfaceC18177e.getAnnotations()) {
            if (annotation instanceof InterfaceC18813h) {
                return ((InterfaceC18813h) annotation).discriminator();
            }
        }
        return json.f60460a.f60488h;
    }

    /* JADX INFO: renamed from: d */
    public static final void m25187d(AbstractC18817l element, String str) {
        C19981l.m26525g(element, "element");
        StringBuilder sbM3022h = C1787a.m3022h("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        sbM3022h.append(C19965G.f64588a.mo26494b(element.getClass()).mo26515i());
        sbM3022h.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new C19017w(sbM3022h.toString());
    }
}
