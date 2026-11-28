package gk;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, java.util.Map] */
    public static r a(p308oi.l lVar) {
        AbstractC5005c.a from = AbstractC5005c.f58899d;
        kotlin.jvm.internal.l.g(from, "from");
        g gVar = new g();
        i iVar = from.f58900a;
        gVar.f58910a = iVar.f58921a;
        gVar.f58911b = iVar.f58925e;
        gVar.f58912c = iVar.f58922b;
        gVar.f58913d = iVar.f58923c;
        gVar.f58914e = iVar.f58924d;
        String str = iVar.f58926f;
        gVar.f58915f = str;
        gVar.f58916g = iVar.f58927g;
        gVar.f58917h = iVar.f58928h;
        gVar.f58918i = iVar.f58930j;
        gVar.f58919j = iVar.f58929i;
        gVar.f58920k = from.f58901b;
        lVar.invoke(gVar);
        if (gVar.f58914e) {
            if (!kotlin.jvm.internal.l.c(str, "    ")) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!kotlin.jvm.internal.l.c(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        i iVar2 = new i(gVar.f58910a, gVar.f58912c, gVar.f58913d, gVar.f58914e, gVar.f58911b, gVar.f58915f, gVar.f58916g, gVar.f58917h, gVar.f58919j, gVar.f58918i);
        ik.c module = gVar.f58920k;
        kotlin.jvm.internal.l.g(module, "module");
        r rVar = new r(iVar2, module);
        if (!module.equals(ik.f.f59933a)) {
            boolean z10 = iVar2.f58930j != EnumC5003a.NONE;
            for (Map.Entry entry : module.f59922b.entrySet()) {
                p445vi.d kClass = (p445vi.d) entry.getKey();
                ik.a aVar = (ik.a) entry.getValue();
                if (aVar instanceof ik.a.C0712a) {
                    kotlin.jvm.internal.l.e(kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    kotlin.jvm.internal.l.e(((ik.a.C0712a) aVar).f59917a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                } else {
                    if (!(aVar instanceof ik.a.b)) {
                        throw new p020ai.n();
                    }
                    p308oi.l<List<? extends p044bk.c<?>>, p044bk.c<?>> provider = ((ik.a.b) aVar).f59918a;
                    kotlin.jvm.internal.l.g(kClass, "kClass");
                    kotlin.jvm.internal.l.g(provider, "provider");
                }
            }
            for (Map.Entry entry2 : module.f59923c.entrySet()) {
                p445vi.d dVar = (p445vi.d) entry2.getKey();
                for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                    p445vi.d dVar2 = (p445vi.d) entry3.getKey();
                    p044bk.c cVar = (p044bk.c) entry3.getValue();
                    kotlin.jvm.internal.l.e(dVar, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    kotlin.jvm.internal.l.e(dVar2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    kotlin.jvm.internal.l.e(cVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                    p088dk.e descriptor = cVar.getDescriptor();
                    p088dk.i kind = descriptor.getKind();
                    if ((kind instanceof p088dk.c) || kotlin.jvm.internal.l.c(kind, dk.i.a.f56974a)) {
                        throw new IllegalArgumentException("Serializer for " + dVar2.i() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
                    }
                    if (z10 && (kotlin.jvm.internal.l.c(kind, dk.j.b.f56977a) || kotlin.jvm.internal.l.c(kind, dk.j.c.f56978a) || (kind instanceof p088dk.d) || (kind instanceof dk.i.b))) {
                        throw new IllegalArgumentException("Serializer for " + dVar2.i() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
                    }
                    if (z10) {
                        int iD = descriptor.d();
                        for (int i11 = 0; i11 < iD; i11++) {
                            String strE = descriptor.e(i11);
                            if (kotlin.jvm.internal.l.c(strE, iVar2.f58928h)) {
                                throw new IllegalArgumentException("Polymorphic serializer for " + dVar2 + " has property '" + strE + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                            }
                        }
                    }
                }
            }
            for (Map.Entry entry4 : module.f59924d.entrySet()) {
                p445vi.d dVar3 = (p445vi.d) entry4.getKey();
                p308oi.l lVar2 = (p308oi.l) entry4.getValue();
                kotlin.jvm.internal.l.e(dVar3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                kotlin.jvm.internal.l.e(lVar2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
                J.d(1, lVar2);
            }
            for (Map.Entry entry5 : module.f59926f.entrySet()) {
                p445vi.d dVar4 = (p445vi.d) entry5.getKey();
                p308oi.l lVar3 = (p308oi.l) entry5.getValue();
                kotlin.jvm.internal.l.e(dVar4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                kotlin.jvm.internal.l.e(lVar3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
                J.d(1, lVar3);
            }
        }
        return rVar;
    }
}
