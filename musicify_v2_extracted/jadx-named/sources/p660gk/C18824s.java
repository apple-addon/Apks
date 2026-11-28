package p660gk;

import ai.C8537n;
import dk.AbstractC18175c;
import dk.AbstractC18176d;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p700ik.AbstractC19247a;
import p700ik.C19249c;
import p700ik.C19252f;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: gk.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18824s {
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static C18823r m25077a(InterfaceC21233l interfaceC21233l) {
        AbstractC18808c.a from = AbstractC18808c.f60459d;
        C19981l.m26525g(from, "from");
        C18812g c18812g = new C18812g();
        C18814i c18814i = from.f60460a;
        c18812g.f60470a = c18814i.f60481a;
        c18812g.f60471b = c18814i.f60485e;
        c18812g.f60472c = c18814i.f60482b;
        c18812g.f60473d = c18814i.f60483c;
        c18812g.f60474e = c18814i.f60484d;
        String str = c18814i.f60486f;
        c18812g.f60475f = str;
        c18812g.f60476g = c18814i.f60487g;
        c18812g.f60477h = c18814i.f60488h;
        c18812g.f60478i = c18814i.f60490j;
        c18812g.f60479j = c18814i.f60489i;
        c18812g.f60480k = from.f60461b;
        interfaceC21233l.invoke(c18812g);
        if (c18812g.f60474e) {
            if (!C19981l.m26521c(str, "    ")) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!C19981l.m26521c(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        C18814i c18814i2 = new C18814i(c18812g.f60470a, c18812g.f60472c, c18812g.f60473d, c18812g.f60474e, c18812g.f60471b, c18812g.f60475f, c18812g.f60476g, c18812g.f60477h, c18812g.f60479j, c18812g.f60478i);
        C19249c module = c18812g.f60480k;
        C19981l.m26525g(module, "module");
        C18823r c18823r = new C18823r(c18814i2, module);
        if (!module.equals(C19252f.f61501a)) {
            boolean z10 = c18814i2.f60490j != EnumC18806a.NONE;
            for (Map.Entry entry : module.f61490b.entrySet()) {
                InterfaceC23815d kClass = (InterfaceC23815d) entry.getKey();
                AbstractC19247a abstractC19247a = (AbstractC19247a) entry.getValue();
                if (abstractC19247a instanceof AbstractC19247a.a) {
                    C19981l.m26523e(kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    C19981l.m26523e(((AbstractC19247a.a) abstractC19247a).f61485a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                } else {
                    if (!(abstractC19247a instanceof AbstractC19247a.b)) {
                        throw new C8537n();
                    }
                    InterfaceC21233l<List<? extends InterfaceC10091c<?>>, InterfaceC10091c<?>> provider = ((AbstractC19247a.b) abstractC19247a).f61486a;
                    C19981l.m26525g(kClass, "kClass");
                    C19981l.m26525g(provider, "provider");
                }
            }
            for (Map.Entry entry2 : module.f61491c.entrySet()) {
                InterfaceC23815d interfaceC23815d = (InterfaceC23815d) entry2.getKey();
                for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                    InterfaceC23815d interfaceC23815d2 = (InterfaceC23815d) entry3.getKey();
                    InterfaceC10091c interfaceC10091c = (InterfaceC10091c) entry3.getValue();
                    C19981l.m26523e(interfaceC23815d, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    C19981l.m26523e(interfaceC23815d2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    C19981l.m26523e(interfaceC10091c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                    InterfaceC18177e descriptor = interfaceC10091c.getDescriptor();
                    AbstractC18181i kind = descriptor.getKind();
                    if ((kind instanceof AbstractC18175c) || C19981l.m26521c(kind, AbstractC18181i.a.f58486a)) {
                        throw new IllegalArgumentException("Serializer for " + interfaceC23815d2.mo26515i() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
                    }
                    if (z10 && (C19981l.m26521c(kind, AbstractC18182j.b.f58489a) || C19981l.m26521c(kind, AbstractC18182j.c.f58490a) || (kind instanceof AbstractC18176d) || (kind instanceof AbstractC18181i.b))) {
                        throw new IllegalArgumentException("Serializer for " + interfaceC23815d2.mo26515i() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
                    }
                    if (z10) {
                        int iMo24197d = descriptor.mo24197d();
                        for (int i11 = 0; i11 < iMo24197d; i11++) {
                            String strMo24198e = descriptor.mo24198e(i11);
                            if (C19981l.m26521c(strMo24198e, c18814i2.f60488h)) {
                                throw new IllegalArgumentException("Polymorphic serializer for " + interfaceC23815d2 + " has property '" + strMo24198e + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                            }
                        }
                    }
                }
            }
            for (Map.Entry entry4 : module.f61492d.entrySet()) {
                InterfaceC23815d interfaceC23815d3 = (InterfaceC23815d) entry4.getKey();
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) entry4.getValue();
                C19981l.m26523e(interfaceC23815d3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                C19981l.m26523e(interfaceC21233l2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
                C19968J.m26506d(1, interfaceC21233l2);
            }
            for (Map.Entry entry5 : module.f61494f.entrySet()) {
                InterfaceC23815d interfaceC23815d4 = (InterfaceC23815d) entry5.getKey();
                InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) entry5.getValue();
                C19981l.m26523e(interfaceC23815d4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                C19981l.m26523e(interfaceC21233l3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
                C19968J.m26506d(1, interfaceC21233l3);
            }
        }
        return c18823r;
    }
}
