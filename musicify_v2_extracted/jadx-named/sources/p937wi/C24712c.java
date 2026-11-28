package p937wi;

import ai.C8537n;
import bi.C10076o;
import bi.C10077p;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23554O;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p980yi.C25467e0;
import p980yi.C25473h0;
import p980yi.C25499y;
import vi.C23829r;
import vi.EnumC23830s;

/* JADX INFO: renamed from: wi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24712c {

    /* JADX INFO: renamed from: wi.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f84186a;

        static {
            int[] iArr = new int[EnumC23830s.values().length];
            try {
                iArr[EnumC23830s.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23830s.f79655IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23830s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f84186a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C25467e0 m30707a(C25499y c25499y, boolean z10) {
        InterfaceC23572d0 c23554o;
        C10085x c10085x = C10085x.f36819a;
        InterfaceC1144h descriptor = c25499y.getDescriptor();
        if (descriptor == null) {
            throw new C25473h0("Cannot create type for an unsupported classifier: " + c25499y + " (" + C25499y.class + ')');
        }
        InterfaceC23563Y interfaceC23563YMo1227i = descriptor.mo1227i();
        C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
        List<InterfaceC1143g0> parameters = interfaceC23563YMo1227i.getParameters();
        C19981l.m26524f(parameters, "getParameters(...)");
        if (parameters.size() != 0) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but 0 were provided.");
        }
        C23561W.f78775b.getClass();
        C23561W c23561w = C23561W.f78776c;
        List<InterfaceC1143g0> parameters2 = interfaceC23563YMo1227i.getParameters();
        C19981l.m26524f(parameters2, "getParameters(...)");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c10085x, 10));
        Iterator<E> it = c10085x.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                return new C25467e0(C23542C.m29870c(c23561w, interfaceC23563YMo1227i, arrayList, z10, null), null);
            }
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C23829r c23829r = (C23829r) next;
            C25467e0 c25467e0 = c23829r.f79653b;
            AbstractC23607z abstractC23607z = c25467e0 != null ? c25467e0.f87629a : null;
            EnumC23830s enumC23830s = c23829r.f79652a;
            int i12 = enumC23830s == null ? -1 : a.f84186a[enumC23830s.ordinal()];
            if (i12 == -1) {
                InterfaceC1143g0 interfaceC1143g0 = parameters2.get(i10);
                C19981l.m26524f(interfaceC1143g0, "get(...)");
                c23554o = new C23554O(interfaceC1143g0);
            } else if (i12 == 1) {
                EnumC23596p0 enumC23596p0 = EnumC23596p0.INVARIANT;
                C19981l.m26522d(abstractC23607z);
                c23554o = new C23576f0(abstractC23607z, enumC23596p0);
            } else if (i12 == 2) {
                EnumC23596p0 enumC23596p1 = EnumC23596p0.IN_VARIANCE;
                C19981l.m26522d(abstractC23607z);
                c23554o = new C23576f0(abstractC23607z, enumC23596p1);
            } else {
                if (i12 != 3) {
                    throw new C8537n();
                }
                EnumC23596p0 enumC23596p2 = EnumC23596p0.OUT_VARIANCE;
                C19981l.m26522d(abstractC23607z);
                c23554o = new C23576f0(abstractC23607z, enumC23596p2);
            }
            arrayList.add(c23554o);
            i10 = i11;
        }
    }
}
