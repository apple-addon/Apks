package p903uj;

import ai.C8537n;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p127Fi.C1449o;
import p127Fi.InterfaceC1441g;
import p149Gj.C1725p;
import p938wj.C24721i;

/* JADX INFO: renamed from: uj.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23582i0 {
    /* JADX INFO: renamed from: a */
    public static final AbstractC23547H m29927a(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        AbstractC23547H abstractC23547H = abstractC23594o0Mo29958K0 instanceof AbstractC23547H ? (AbstractC23547H) abstractC23594o0Mo29958K0 : null;
        if (abstractC23547H != null) {
            return abstractC23547H;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC23607z).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC23547H m29928b(AbstractC23547H abstractC23547H, List<? extends InterfaceC23572d0> newArguments, C23561W newAttributes) {
        C19981l.m26525g(abstractC23547H, "<this>");
        C19981l.m26525g(newArguments, "newArguments");
        C19981l.m26525g(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == abstractC23547H.mo25156U()) {
            return abstractC23547H;
        }
        if (newArguments.isEmpty()) {
            return abstractC23547H.mo8495N0(newAttributes);
        }
        if (!(abstractC23547H instanceof C24721i)) {
            return C23542C.m29870c(newAttributes, abstractC23547H.mo25157n0(), newArguments, abstractC23547H.mo9719I0(), null);
        }
        C24721i c24721i = (C24721i) abstractC23547H;
        String[] strArr = c24721i.f84200g;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new C24721i(c24721i.f84195b, c24721i.f84196c, c24721i.f84197d, newArguments, c24721i.f84199f, strArr2);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC23607z m29929c(AbstractC23607z abstractC23607z, List list, InterfaceC1441g interfaceC1441g, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC1441g = abstractC23607z.getAnnotations();
        }
        C19981l.m26525g(abstractC23607z, "<this>");
        if ((list.isEmpty() || list == abstractC23607z.mo25158y()) && interfaceC1441g == abstractC23607z.getAnnotations()) {
            return abstractC23607z;
        }
        C23561W c23561wMo25156U = abstractC23607z.mo25156U();
        if ((interfaceC1441g instanceof C1449o) && ((C1449o) interfaceC1441g).isEmpty()) {
            interfaceC1441g = InterfaceC1441g.a.f4468a;
        }
        C23561W c23561wM2948h = C1725p.m2948h(c23561wMo25156U, interfaceC1441g);
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
            AbstractC23601t abstractC23601t = (AbstractC23601t) abstractC23594o0Mo29958K0;
            return C23542C.m29868a(m29928b(abstractC23601t.f78833b, list, c23561wM2948h), m29928b(abstractC23601t.f78834c, list, c23561wM2948h));
        }
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23547H) {
            return m29928b((AbstractC23547H) abstractC23594o0Mo29958K0, list, c23561wM2948h);
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ AbstractC23547H m29930d(AbstractC23547H abstractC23547H, List list, C23561W c23561w, int i10) {
        if ((i10 & 1) != 0) {
            list = abstractC23547H.mo25158y();
        }
        if ((i10 & 2) != 0) {
            c23561w = abstractC23547H.mo25156U();
        }
        return m29928b(abstractC23547H, list, c23561w);
    }
}
