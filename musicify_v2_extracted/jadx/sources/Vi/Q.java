package Vi;

import Hi.C1209h;
import Ri.C2032k;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2611h f24268a = new C2611h(EnumC2614k.NULLABLE, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2611h f24269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2611h f24270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f24271d;

    static {
        EnumC2614k enumC2614k = EnumC2614k.NOT_NULL;
        f24269b = new C2611h(enumC2614k, false);
        f24270c = new C2611h(enumC2614k, true);
        String strConcat = "java/lang/".concat("Object");
        String strConcat2 = "java/util/function/".concat("Predicate");
        String strConcat3 = "java/util/function/".concat("Function");
        String strConcat4 = "java/util/function/".concat("Consumer");
        String strConcat5 = "java/util/function/".concat("BiFunction");
        String strConcat6 = "java/util/function/".concat("BiConsumer");
        String strConcat7 = "java/util/function/".concat("UnaryOperator");
        String strConcat8 = "java/util/".concat("stream/Stream");
        String strConcat9 = "java/util/".concat("Optional");
        Z z10 = new Z();
        new Z.a(z10, "java/util/".concat("Iterator")).a("forEachRemaining", null, new C2616m(strConcat4));
        new Z.a(z10, "java/lang/".concat("Iterable")).a("spliterator", null, new C2624v());
        Z.a aVar = new Z.a(z10, "java/util/".concat("Collection"));
        aVar.a("removeIf", null, new Ei.G(strConcat2, 2));
        aVar.a("stream", null, new Ri.G(strConcat8, 1));
        aVar.a("parallelStream", null, new L(strConcat8));
        Z.a aVar2 = new Z.a(z10, "java/util/".concat("List"));
        aVar2.a("replaceAll", null, new M(strConcat7));
        aVar2.a("addFirst", "2.1", new N(strConcat, 0));
        aVar2.a("addLast", "2.1", new Ri.O(strConcat, 1));
        aVar2.a("removeFirst", "2.1", new O(strConcat));
        aVar2.a("removeLast", "2.1", new P(strConcat));
        Z.a aVar3 = new Z.a(z10, "java/util/".concat("LinkedList"));
        aVar3.a("addFirst", "2.1", new C2617n(strConcat, 0));
        aVar3.a("addLast", "2.1", new C2618o(strConcat));
        aVar3.a("removeFirst", "2.1", new C2619p(strConcat, 0));
        aVar3.a("removeLast", "2.1", new Ki.n(strConcat, 1));
        Z.a aVar4 = new Z.a(z10, "java/util/".concat("LinkedHashSet"));
        aVar4.a("addFirst", "2.2", new C2620q(strConcat));
        aVar4.a("addLast", "2.2", new r(strConcat));
        aVar4.a("removeFirst", "2.2", new C2032k(strConcat, 1));
        aVar4.a("removeLast", "2.2", new C2621s(strConcat, 0));
        aVar4.a("getFirst", "2.2", new C2622t(strConcat, 0));
        aVar4.a("getLast", "2.2", new C2623u(strConcat, 0));
        Z.a aVar5 = new Z.a(z10, "java/util/".concat("Map"));
        aVar5.a("forEach", null, new Bi.l(strConcat6, 1));
        aVar5.a("putIfAbsent", null, new Qi.e(strConcat, 1));
        aVar5.a("replace", null, new C2625w(strConcat));
        aVar5.a("replace", null, new C2626x(strConcat));
        aVar5.a("replaceAll", null, new C2627y(strConcat5, 0));
        aVar5.a("compute", null, new C2628z(strConcat, strConcat5));
        aVar5.a("computeIfAbsent", null, new A(strConcat, strConcat3));
        aVar5.a("computeIfPresent", null, new B(strConcat, strConcat5));
        aVar5.a("merge", null, new C(strConcat, strConcat5));
        Z.a aVar6 = new Z.a(z10, "java/util/".concat("LinkedHashMap"));
        aVar6.a("putFirst", "2.2", new Ei.F(strConcat, 1));
        aVar6.a("putLast", "2.2", new C1209h(strConcat, 1));
        Z.a aVar7 = new Z.a(z10, strConcat9);
        aVar7.a("empty", null, new Ei.L(strConcat9, 1));
        aVar7.a("of", null, new D(strConcat, strConcat9));
        aVar7.a("ofNullable", null, new Ri.B(strConcat, 1, strConcat9));
        aVar7.a("get", null, new E(strConcat, 0));
        aVar7.a("ifPresent", null, new F(strConcat4, 0));
        new Z.a(z10, "java/lang/".concat("ref/Reference")).a("get", null, new G(strConcat, 0));
        new Z.a(z10, strConcat2).a("test", null, new H(strConcat, 0));
        new Z.a(z10, "java/util/function/".concat("BiPredicate")).a("test", null, new Ri.F(strConcat, 2));
        new Z.a(z10, strConcat4).a("accept", null, new Hi.L(strConcat, 2));
        new Z.a(z10, strConcat6).a("accept", null, new I(strConcat));
        new Z.a(z10, strConcat3).a("apply", null, new J(strConcat, 0));
        new Z.a(z10, strConcat5).a("apply", null, new K(strConcat, 0));
        new Z.a(z10, "java/util/function/".concat("Supplier")).a("get", null, new Ri.J(strConcat, 1));
        f24271d = z10.f24282a;
    }
}
