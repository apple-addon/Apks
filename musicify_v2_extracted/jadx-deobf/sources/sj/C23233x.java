package sj;

import ai.C8537n;
import bi.C10077p;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.C0426q;
import p106Ei.InterfaceC1139e0;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC2010e;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p552aj.C8556g;
import p738kj.C19955d;
import p838qj.C22835F;
import p838qj.C22838I;
import p838qj.C22856l;
import p838qj.C22858n;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import tj.C23360c;

/* JADX INFO: renamed from: sj.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23233x extends AbstractC2010e {

    /* JADX INFO: renamed from: l */
    public final C22858n f77534l;

    /* JADX INFO: renamed from: x */
    public final C8013r f77535x;

    /* JADX INFO: renamed from: y */
    public final C23210a f77536y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23233x(C22858n c10, C8013r c8013r, int i10) {
        EnumC23596p0 enumC23596p0;
        C19981l.m26525g(c10, "c");
        C22856l c22856l = c10.f76176a;
        C23360c c23360c = c22856l.f76155a;
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        C18167f c18167fM29144b = C22835F.m29144b(c10.f76177b, c8013r.f27744e);
        C8013r.c cVar = c8013r.f27746g;
        C19981l.m26524f(cVar, "getVariance(...)");
        int i11 = C22838I.a.f76117c[cVar.ordinal()];
        if (i11 == 1) {
            enumC23596p0 = EnumC23596p0.IN_VARIANCE;
        } else if (i11 == 2) {
            enumC23596p0 = EnumC23596p0.OUT_VARIANCE;
        } else {
            if (i11 != 3) {
                throw new C8537n();
            }
            enumC23596p0 = EnumC23596p0.INVARIANT;
        }
        EnumC23596p0 enumC23596p1 = enumC23596p0;
        super(c23360c, c10.f76178c, c25963a, c18167fM29144b, enumC23596p1, c8013r.f27745f, i10, InterfaceC1139e0.a.f3444a);
        this.f77534l = c10;
        this.f77535x = c8013r;
        this.f77536y = new C23210a(c22856l.f76155a, new C0426q(this, 1));
    }

    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: N0 */
    public final void mo3327N0(AbstractC23607z type) {
        C19981l.m26525g(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: O0 */
    public final List<AbstractC23607z> mo3328O0() {
        C22858n c22858n = this.f77534l;
        C8556g c8556g = c22858n.f76179d;
        C8013r c8013r = this.f77535x;
        C19981l.m26525g(c8013r, "<this>");
        List<C8011p> list = c8013r.f27747h;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = c8013r.f27748j;
            C19981l.m26524f(list2, "getUpperBoundIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(C10077p.m14397A(list3, 10));
            for (Integer num : list3) {
                C19981l.m26522d(num);
                arrayList.add(c8556g.m11052a(num.intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            return C0354c.m568l(C19955d.m26451e(this).m782n());
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(c22858n.f76183h.m29156g((C8011p) it.next()));
        }
        return arrayList2;
    }

    @Override // p064Ck.C0681b0, p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return this.f77536y;
    }
}
