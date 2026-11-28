package p371Re;

import com.google.android.gms.internal.measurement.C17044Q1;
import com.google.android.gms.internal.measurement.C17109Z4;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import p108F.C1199a;

/* JADX INFO: renamed from: Re.u4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5367u4 {

    /* JADX INFO: renamed from: a */
    public final String f18379a;

    /* JADX INFO: renamed from: b */
    public final boolean f18380b;

    /* JADX INFO: renamed from: c */
    public final C17044Q1 f18381c;

    /* JADX INFO: renamed from: d */
    public final BitSet f18382d;

    /* JADX INFO: renamed from: e */
    public final BitSet f18383e;

    /* JADX INFO: renamed from: f */
    public final C1199a f18384f;

    /* JADX INFO: renamed from: g */
    public final C1199a f18385g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C5355s4 f18386h;

    public C5367u4() {
        throw null;
    }

    public C5367u4(C5355s4 c5355s4, String str) {
        this.f18386h = c5355s4;
        this.f18379a = str;
        this.f18380b = true;
        this.f18382d = new BitSet();
        this.f18383e = new BitSet();
        this.f18384f = new C1199a();
        this.f18385g = new C1199a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m7966a(AbstractC5260d abstractC5260d) {
        int iMo7648a = abstractC5260d.mo7648a();
        Boolean bool = abstractC5260d.f18023c;
        if (bool != null) {
            this.f18383e.set(iMo7648a, bool.booleanValue());
        }
        Boolean bool2 = abstractC5260d.f18024d;
        if (bool2 != null) {
            this.f18382d.set(iMo7648a, bool2.booleanValue());
        }
        if (abstractC5260d.f18025e != null) {
            Integer numValueOf = Integer.valueOf(iMo7648a);
            C1199a c1199a = this.f18384f;
            Long l = (Long) c1199a.get(numValueOf);
            long jLongValue = abstractC5260d.f18025e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                c1199a.put(Integer.valueOf(iMo7648a), Long.valueOf(jLongValue));
            }
        }
        if (abstractC5260d.f18026f != null) {
            C1199a c1199a2 = this.f18385g;
            List arrayList = (List) c1199a2.get(Integer.valueOf(iMo7648a));
            if (arrayList == null) {
                arrayList = new ArrayList();
                c1199a2.put(Integer.valueOf(iMo7648a), arrayList);
            }
            if (abstractC5260d.mo7650g()) {
                arrayList.clear();
            }
            C17109Z4.m21390a();
            String str = this.f18379a;
            C5355s4 c5355s4 = this.f18386h;
            C5296j c5296j = c5355s4.f18376a.f17823g;
            C5202S<Boolean> c5202s = C5153I.f17524D0;
            if (c5296j.m7745r(str, c5202s) && abstractC5260d.mo7649f()) {
                arrayList.clear();
            }
            C17109Z4.m21390a();
            if (!c5355s4.f18376a.f17823g.m7745r(str, c5202s)) {
                arrayList.add(Long.valueOf(abstractC5260d.f18026f.longValue() / 1000));
                return;
            }
            long jLongValue2 = abstractC5260d.f18026f.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5367u4(C5355s4 c5355s4, String str, C17044Q1 c17044q1, BitSet bitSet, BitSet bitSet2, C1199a c1199a, C1199a c1199a2) {
        this.f18386h = c5355s4;
        this.f18379a = str;
        this.f18382d = bitSet;
        this.f18383e = bitSet2;
        this.f18384f = c1199a;
        this.f18385g = new C1199a();
        for (Integer num : (C1199a.c) c1199a2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) c1199a2.get(num));
            this.f18385g.put(num, arrayList);
        }
        this.f18380b = false;
        this.f18381c = c17044q1;
    }
}
