package p174I3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p360R3.InterfaceC4968L;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: I3.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2249v0 extends AbstractC2206a {

    /* JADX INFO: renamed from: h */
    public final int f7241h;

    /* JADX INFO: renamed from: i */
    public final int f7242i;

    /* JADX INFO: renamed from: j */
    public final int[] f7243j;

    /* JADX INFO: renamed from: k */
    public final int[] f7244k;

    /* JADX INFO: renamed from: l */
    public final AbstractC25712M[] f7245l;

    /* JADX INFO: renamed from: m */
    public final Object[] f7246m;

    /* JADX INFO: renamed from: n */
    public final HashMap<Object, Integer> f7247n;

    public C2249v0(AbstractC25712M[] abstractC25712MArr, Object[] objArr, InterfaceC4968L interfaceC4968L) {
        super(interfaceC4968L);
        int length = abstractC25712MArr.length;
        this.f7245l = abstractC25712MArr;
        this.f7243j = new int[length];
        this.f7244k = new int[length];
        this.f7246m = objArr;
        this.f7247n = new HashMap<>();
        int length2 = abstractC25712MArr.length;
        int i10 = 0;
        int iMo3618o = 0;
        int iMo3617h = 0;
        int i11 = 0;
        while (i10 < length2) {
            AbstractC25712M abstractC25712M = abstractC25712MArr[i10];
            this.f7245l[i11] = abstractC25712M;
            this.f7244k[i11] = iMo3618o;
            this.f7243j[i11] = iMo3617h;
            iMo3618o += abstractC25712M.mo3618o();
            iMo3617h += this.f7245l[i11].mo3617h();
            this.f7247n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f7241h = iMo3618o;
        this.f7242i = iMo3617h;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: h */
    public final int mo3617h() {
        return this.f7242i;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: o */
    public final int mo3618o() {
        return this.f7241h;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2249v0(ArrayList arrayList, InterfaceC4968L interfaceC4968L) {
        AbstractC25712M[] abstractC25712MArr = new AbstractC25712M[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            abstractC25712MArr[i11] = ((InterfaceC2219g0) it.next()).mo3595a();
            i11++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i10] = ((InterfaceC2219g0) it2.next()).getUid();
            i10++;
        }
        this(abstractC25712MArr, objArr, interfaceC4968L);
    }
}
