package Oi;

import Fi.p;
import Fi.q;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p042bi.H;
import p042bi.s;
import p042bi.z;
import p190ij.C5079b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f15175a = H.s(new Pair("PACKAGE", EnumSet.noneOf(q.class)), new Pair("TYPE", EnumSet.of(q.CLASS, q.FILE)), new Pair("ANNOTATION_TYPE", EnumSet.of(q.ANNOTATION_CLASS)), new Pair("TYPE_PARAMETER", EnumSet.of(q.TYPE_PARAMETER)), new Pair("FIELD", EnumSet.of(q.FIELD)), new Pair("LOCAL_VARIABLE", EnumSet.of(q.LOCAL_VARIABLE)), new Pair("PARAMETER", EnumSet.of(q.VALUE_PARAMETER)), new Pair("CONSTRUCTOR", EnumSet.of(q.CONSTRUCTOR)), new Pair("METHOD", EnumSet.of(q.FUNCTION, q.PROPERTY_GETTER, q.PROPERTY_SETTER)), new Pair("TYPE_USE", EnumSet.of(q.TYPE)));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f15176b = H.s(new Pair("RUNTIME", p.RUNTIME), new Pair("CLASS", p.BINARY), new Pair("SOURCE", p.SOURCE));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public static C5079b a(List arguments) {
        kotlin.jvm.internal.l.g(arguments, "arguments");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof Ui.m) {
                arrayList.add(obj);
            }
        }
        ArrayList<q> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f15175a.get(((Ui.m) it.next()).d().e());
            if (iterable == null) {
                iterable = z.f36260a;
            }
            s.D(iterable, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        for (q qVar : arrayList2) {
            p087dj.c topLevelFqName = Bi.s.a.f1542u;
            kotlin.jvm.internal.l.g(topLevelFqName, "topLevelFqName");
            arrayList3.add(new p190ij.j(new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()), p087dj.f.o(qVar.name())));
        }
        return new C5079b(arrayList3, e.f15174a);
    }
}
