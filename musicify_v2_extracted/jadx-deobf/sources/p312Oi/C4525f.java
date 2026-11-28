package p312Oi;

import bi.C10056H;
import bi.C10077p;
import bi.C10080s;
import bi.C10087z;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p127Fi.EnumC1450p;
import p127Fi.EnumC1451q;
import p435Ui.InterfaceC6852m;
import p699ij.C19222b;
import p699ij.C19230j;

/* JADX INFO: renamed from: Oi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4525f {

    /* JADX INFO: renamed from: a */
    public static final Object f15364a = C10056H.m14324s(new Pair("PACKAGE", EnumSet.noneOf(EnumC1451q.class)), new Pair("TYPE", EnumSet.of(EnumC1451q.CLASS, EnumC1451q.FILE)), new Pair("ANNOTATION_TYPE", EnumSet.of(EnumC1451q.ANNOTATION_CLASS)), new Pair("TYPE_PARAMETER", EnumSet.of(EnumC1451q.TYPE_PARAMETER)), new Pair("FIELD", EnumSet.of(EnumC1451q.FIELD)), new Pair("LOCAL_VARIABLE", EnumSet.of(EnumC1451q.LOCAL_VARIABLE)), new Pair("PARAMETER", EnumSet.of(EnumC1451q.VALUE_PARAMETER)), new Pair("CONSTRUCTOR", EnumSet.of(EnumC1451q.CONSTRUCTOR)), new Pair("METHOD", EnumSet.of(EnumC1451q.FUNCTION, EnumC1451q.PROPERTY_GETTER, EnumC1451q.PROPERTY_SETTER)), new Pair("TYPE_USE", EnumSet.of(EnumC1451q.TYPE)));

    /* JADX INFO: renamed from: b */
    public static final Object f15365b = C10056H.m14324s(new Pair("RUNTIME", EnumC1450p.RUNTIME), new Pair("CLASS", EnumC1450p.BINARY), new Pair("SOURCE", EnumC1450p.SOURCE));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static C19222b m6849a(List arguments) {
        C19981l.m26525g(arguments, "arguments");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof InterfaceC6852m) {
                arrayList.add(obj);
            }
        }
        ArrayList<EnumC1451q> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f15364a.get(((InterfaceC6852m) it.next()).mo5265d().m24185e());
            if (iterable == null) {
                iterable = C10087z.f36821a;
            }
            C10080s.m14400D(iterable, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        for (EnumC1451q enumC1451q : arrayList2) {
            C18164c topLevelFqName = C0428s.a.f1532u;
            C19981l.m26525g(topLevelFqName, "topLevelFqName");
            arrayList3.add(new C19230j(new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()), C18167f.m24182o(enumC1451q.name())));
        }
        return new C19222b(arrayList3, C4524e.f15363a);
    }
}
