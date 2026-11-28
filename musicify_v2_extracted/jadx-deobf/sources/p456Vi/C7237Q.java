package p456Vi;

import java.util.LinkedHashMap;
import p040Bi.C0421l;
import p106Ei.C1110F;
import p106Ei.C1111G;
import p106Ei.C1116L;
import p168Hi.C1988L;
import p168Hi.C2016h;
import p231Ki.C3369n;
import p354Qi.C4815e;
import p375Ri.C5438B;
import p375Ri.C5442F;
import p375Ri.C5443G;
import p375Ri.C5446J;
import p375Ri.C5451O;
import p375Ri.C5468k;

/* JADX INFO: renamed from: Vi.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7237Q {

    /* JADX INFO: renamed from: a */
    public static final C7257h f24587a = new C7257h(EnumC7260k.NULLABLE, false);

    /* JADX INFO: renamed from: b */
    public static final C7257h f24588b;

    /* JADX INFO: renamed from: c */
    public static final C7257h f24589c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f24590d;

    static {
        EnumC7260k enumC7260k = EnumC7260k.NOT_NULL;
        f24588b = new C7257h(enumC7260k, false);
        f24589c = new C7257h(enumC7260k, true);
        String strConcat = "java/lang/".concat("Object");
        String strConcat2 = "java/util/function/".concat("Predicate");
        String strConcat3 = "java/util/function/".concat("Function");
        String strConcat4 = "java/util/function/".concat("Consumer");
        String strConcat5 = "java/util/function/".concat("BiFunction");
        String strConcat6 = "java/util/function/".concat("BiConsumer");
        String strConcat7 = "java/util/function/".concat("UnaryOperator");
        String strConcat8 = "java/util/".concat("stream/Stream");
        String strConcat9 = "java/util/".concat("Optional");
        C7245Z c7245z = new C7245Z();
        new C7245Z.a(c7245z, "java/util/".concat("Iterator")).m9706a("forEachRemaining", null, new C7262m(strConcat4));
        new C7245Z.a(c7245z, "java/lang/".concat("Iterable")).m9706a("spliterator", null, new C7271v());
        C7245Z.a aVar = new C7245Z.a(c7245z, "java/util/".concat("Collection"));
        aVar.m9706a("removeIf", null, new C1111G(strConcat2, 2));
        aVar.m9706a("stream", null, new C5443G(strConcat8, 1));
        aVar.m9706a("parallelStream", null, new C7232L(strConcat8));
        C7245Z.a aVar2 = new C7245Z.a(c7245z, "java/util/".concat("List"));
        aVar2.m9706a("replaceAll", null, new C7233M(strConcat7));
        aVar2.m9706a("addFirst", "2.1", new C7234N(strConcat, 0));
        aVar2.m9706a("addLast", "2.1", new C5451O(strConcat, 1));
        aVar2.m9706a("removeFirst", "2.1", new C7235O(strConcat));
        aVar2.m9706a("removeLast", "2.1", new C7236P(strConcat));
        C7245Z.a aVar3 = new C7245Z.a(c7245z, "java/util/".concat("LinkedList"));
        aVar3.m9706a("addFirst", "2.1", new C7263n(strConcat, 0));
        aVar3.m9706a("addLast", "2.1", new C7264o(strConcat));
        aVar3.m9706a("removeFirst", "2.1", new C7265p(strConcat, 0));
        aVar3.m9706a("removeLast", "2.1", new C3369n(strConcat, 1));
        C7245Z.a aVar4 = new C7245Z.a(c7245z, "java/util/".concat("LinkedHashSet"));
        aVar4.m9706a("addFirst", "2.2", new C7266q(strConcat));
        aVar4.m9706a("addLast", "2.2", new C7267r(strConcat));
        aVar4.m9706a("removeFirst", "2.2", new C5468k(strConcat, 1));
        aVar4.m9706a("removeLast", "2.2", new C7268s(strConcat, 0));
        aVar4.m9706a("getFirst", "2.2", new C7269t(strConcat, 0));
        aVar4.m9706a("getLast", "2.2", new C7270u(strConcat, 0));
        C7245Z.a aVar5 = new C7245Z.a(c7245z, "java/util/".concat("Map"));
        aVar5.m9706a("forEach", null, new C0421l(strConcat6, 1));
        aVar5.m9706a("putIfAbsent", null, new C4815e(strConcat, 1));
        aVar5.m9706a("replace", null, new C7272w(strConcat));
        aVar5.m9706a("replace", null, new C7273x(strConcat));
        aVar5.m9706a("replaceAll", null, new C7274y(strConcat5, 0));
        aVar5.m9706a("compute", null, new C7275z(strConcat, strConcat5));
        aVar5.m9706a("computeIfAbsent", null, new C7221A(strConcat, strConcat3));
        aVar5.m9706a("computeIfPresent", null, new C7222B(strConcat, strConcat5));
        aVar5.m9706a("merge", null, new C7223C(strConcat, strConcat5));
        C7245Z.a aVar6 = new C7245Z.a(c7245z, "java/util/".concat("LinkedHashMap"));
        aVar6.m9706a("putFirst", "2.2", new C1110F(strConcat, 1));
        aVar6.m9706a("putLast", "2.2", new C2016h(strConcat, 1));
        C7245Z.a aVar7 = new C7245Z.a(c7245z, strConcat9);
        aVar7.m9706a("empty", null, new C1116L(strConcat9, 1));
        aVar7.m9706a("of", null, new C7224D(strConcat, strConcat9));
        aVar7.m9706a("ofNullable", null, new C5438B(strConcat, 1, strConcat9));
        aVar7.m9706a("get", null, new C7225E(strConcat, 0));
        aVar7.m9706a("ifPresent", null, new C7226F(strConcat4, 0));
        new C7245Z.a(c7245z, "java/lang/".concat("ref/Reference")).m9706a("get", null, new C7227G(strConcat, 0));
        new C7245Z.a(c7245z, strConcat2).m9706a("test", null, new C7228H(strConcat, 0));
        new C7245Z.a(c7245z, "java/util/function/".concat("BiPredicate")).m9706a("test", null, new C5442F(strConcat, 2));
        new C7245Z.a(c7245z, strConcat4).m9706a("accept", null, new C1988L(strConcat, 2));
        new C7245Z.a(c7245z, strConcat6).m9706a("accept", null, new C7229I(strConcat));
        new C7245Z.a(c7245z, strConcat3).m9706a("apply", null, new C7230J(strConcat, 0));
        new C7245Z.a(c7245z, strConcat5).m9706a("apply", null, new C7231K(strConcat, 0));
        new C7245Z.a(c7245z, "java/util/function/".concat("Supplier")).m9706a("get", null, new C5446J(strConcat, 1));
        f24590d = c7245z.f24601a;
    }
}
