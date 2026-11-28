package Re;

import F.C1093a;
import com.google.android.gms.internal.measurement.Z4;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.Q1 f18146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f18147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f18148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1093a f18149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1093a f18150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s4 f18151h;

    public u4() {
        throw null;
    }

    public u4(s4 s4Var, String str) {
        this.f18151h = s4Var;
        this.f18144a = str;
        this.f18145b = true;
        this.f18147d = new BitSet();
        this.f18148e = new BitSet();
        this.f18149f = new C1093a();
        this.f18150g = new C1093a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(AbstractC1901d abstractC1901d) {
        int iA = abstractC1901d.a();
        Boolean bool = abstractC1901d.f17792c;
        if (bool != null) {
            this.f18148e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = abstractC1901d.f17793d;
        if (bool2 != null) {
            this.f18147d.set(iA, bool2.booleanValue());
        }
        if (abstractC1901d.f17794e != null) {
            Integer numValueOf = Integer.valueOf(iA);
            C1093a c1093a = this.f18149f;
            Long l = (Long) c1093a.get(numValueOf);
            long jLongValue = abstractC1901d.f17794e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                c1093a.put(Integer.valueOf(iA), Long.valueOf(jLongValue));
            }
        }
        if (abstractC1901d.f17795f != null) {
            C1093a c1093a2 = this.f18150g;
            List arrayList = (List) c1093a2.get(Integer.valueOf(iA));
            if (arrayList == null) {
                arrayList = new ArrayList();
                c1093a2.put(Integer.valueOf(iA), arrayList);
            }
            if (abstractC1901d.g()) {
                arrayList.clear();
            }
            Z4.a();
            String str = this.f18144a;
            s4 s4Var = this.f18151h;
            C1931j c1931j = s4Var.f18141a.f17595g;
            S<Boolean> s10 = I.f17303D0;
            if (c1931j.r(str, s10) && abstractC1901d.f()) {
                arrayList.clear();
            }
            Z4.a();
            if (!s4Var.f18141a.f17595g.r(str, s10)) {
                arrayList.add(Long.valueOf(abstractC1901d.f17795f.longValue() / 1000));
                return;
            }
            long jLongValue2 = abstractC1901d.f17795f.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u4(s4 s4Var, String str, com.google.android.gms.internal.measurement.Q1 q2, BitSet bitSet, BitSet bitSet2, C1093a c1093a, C1093a c1093a2) {
        this.f18151h = s4Var;
        this.f18144a = str;
        this.f18147d = bitSet;
        this.f18148e = bitSet2;
        this.f18149f = c1093a;
        this.f18150g = new C1093a();
        for (Integer num : (C1093a.c) c1093a2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) c1093a2.get(num));
            this.f18150g.put(num, arrayList);
        }
        this.f18145b = false;
        this.f18146c = q2;
    }
}
