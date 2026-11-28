package p477X;

import ai.C8531h;
import java.util.List;
import p293O.EnumC4150D0;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p295O1.EnumC4300n;
import p356R.C4907d;
import p757m1.AbstractC20556y0;

/* JADX INFO: renamed from: X.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7549l implements InterfaceC7550m {

    /* JADX INFO: renamed from: a */
    public final int f25656a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC20556y0> f25657b;

    /* JADX INFO: renamed from: c */
    public final long f25658c;

    /* JADX INFO: renamed from: d */
    public final Object f25659d;

    /* JADX INFO: renamed from: e */
    public final C4276e.a f25660e;

    /* JADX INFO: renamed from: f */
    public final C4276e.b f25661f;

    /* JADX INFO: renamed from: g */
    public final EnumC4300n f25662g;

    /* JADX INFO: renamed from: h */
    public final boolean f25663h;

    /* JADX INFO: renamed from: i */
    public final int f25664i;

    /* JADX INFO: renamed from: j */
    public final int[] f25665j;

    /* JADX INFO: renamed from: k */
    public int f25666k;

    /* JADX INFO: renamed from: l */
    public int f25667l;

    public C7549l() {
        throw null;
    }

    public C7549l(int i10, int i11, List list, long j10, Object obj, EnumC4150D0 enumC4150D0, C4276e.b bVar, EnumC4300n enumC4300n) {
        C4276e.a aVar = InterfaceC4274c.a.f14533n;
        this.f25656a = i10;
        this.f25657b = list;
        this.f25658c = j10;
        this.f25659d = obj;
        this.f25660e = aVar;
        this.f25661f = bVar;
        this.f25662g = enumC4300n;
        this.f25663h = enumC4150D0 == EnumC4150D0.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) list.get(i12);
            iMax = Math.max(iMax, !this.f25663h ? abstractC20556y0.f66671b : abstractC20556y0.f66670a);
        }
        this.f25664i = iMax;
        this.f25665j = new int[this.f25657b.size() * 2];
        this.f25667l = Integer.MIN_VALUE;
    }

    @Override // p477X.InterfaceC7550m
    /* JADX INFO: renamed from: a */
    public final int mo9997a() {
        return this.f25666k;
    }

    /* JADX INFO: renamed from: b */
    public final void m9998b(int i10) {
        this.f25666k += i10;
        int[] iArr = this.f25665j;
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z10 = this.f25663h;
            if ((z10 && i11 % 2 == 1) || (!z10 && i11 % 2 == 0)) {
                iArr[i11] = iArr[i11] + i10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9999c(int i10, int i11, int i12) {
        int i13;
        this.f25666k = i10;
        boolean z10 = this.f25663h;
        this.f25667l = z10 ? i12 : i11;
        List<AbstractC20556y0> list = this.f25657b;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC20556y0 abstractC20556y0 = list.get(i14);
            int i15 = i14 * 2;
            int[] iArr = this.f25665j;
            if (z10) {
                C4276e.a aVar = this.f25660e;
                if (aVar == null) {
                    C4907d.m7140b("null horizontalAlignment");
                    throw new C8531h();
                }
                iArr[i15] = aVar.mo6429a(abstractC20556y0.f66670a, i11, this.f25662g);
                iArr[i15 + 1] = i10;
                i13 = abstractC20556y0.f66671b;
            } else {
                iArr[i15] = i10;
                int i16 = i15 + 1;
                C4276e.b bVar = this.f25661f;
                if (bVar == null) {
                    C4907d.m7140b("null verticalAlignment");
                    throw new C8531h();
                }
                iArr[i16] = bVar.mo6430a(abstractC20556y0.f66671b, i12);
                i13 = abstractC20556y0.f66670a;
            }
            i10 += i13;
        }
    }

    @Override // p477X.InterfaceC7550m
    public final int getIndex() {
        return this.f25656a;
    }
}
