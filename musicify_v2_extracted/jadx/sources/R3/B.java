package R3;

import C3.d0;
import Uf.C2492s;
import Uf.a0;
import Uf.b0;
import Uf.l0;
import Uf.m0;
import com.apple.android.music.library3.W;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC1857g<Integer> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C7059w f16491s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC1871v[] f16492k;
    public final ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p509z3.M[] f16493m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<InterfaceC1871v> f16494n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final W f16495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long[][] f16497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f16498r;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends IOException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1871v.b f16499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1870u f16500b;

        public b(InterfaceC1871v.b bVar, InterfaceC1870u interfaceC1870u) {
            this.f16499a = bVar;
            this.f16500b = interfaceC1870u;
        }
    }

    static {
        C7059w.c.a aVar = new C7059w.c.a();
        m0 m0Var = m0.f22823g;
        Uf.E.b bVar = Uf.E.f22670b;
        l0 l0Var = l0.f22820e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f22820e;
        C7059w.f.a aVar2 = new C7059w.f.a();
        f16491s = new C7059w("MergingMediaSource", new C7059w.d(aVar), null, new C7059w.f(aVar2), p509z3.y.f87122L, C7059w.h.f87090d);
    }

    public B(InterfaceC1871v... interfaceC1871vArr) {
        W w = new W();
        this.f16492k = interfaceC1871vArr;
        this.f16495o = w;
        this.f16494n = new ArrayList<>(Arrays.asList(interfaceC1871vArr));
        this.f16496p = -1;
        this.l = new ArrayList(interfaceC1871vArr.length);
        for (int i10 = 0; i10 < interfaceC1871vArr.length; i10++) {
            this.l.add(new ArrayList());
        }
        this.f16493m = new p509z3.M[interfaceC1871vArr.length];
        this.f16497q = new long[0][];
        new HashMap();
        Fi.i.d(8, "expectedKeys");
        Fi.i.d(2, "expectedValuesPerKey");
        new b0(C2492s.b(8)).f22741g = new a0();
    }

    @Override // R3.InterfaceC1871v
    public final C7059w b() {
        InterfaceC1871v[] interfaceC1871vArr = this.f16492k;
        return interfaceC1871vArr.length > 0 ? interfaceC1871vArr[0].b() : f16491s;
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(C7059w c7059w) {
        InterfaceC1871v[] interfaceC1871vArr = this.f16492k;
        return interfaceC1871vArr.length > 0 && interfaceC1871vArr[0].g(c7059w);
    }

    @Override // R3.InterfaceC1871v
    public final InterfaceC1870u h(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        InterfaceC1871v[] interfaceC1871vArr = this.f16492k;
        int length = interfaceC1871vArr.length;
        InterfaceC1870u[] interfaceC1870uArr = new InterfaceC1870u[length];
        p509z3.M[] mArr = this.f16493m;
        int iB = mArr[0].b(bVar.f16825a);
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC1871v.b bVarA = bVar.a(mArr[i10].l(iB));
            interfaceC1870uArr[i10] = interfaceC1871vArr[i10].h(bVarA, bVar2, j10 - this.f16497q[iB][i10]);
            ((List) this.l.get(i10)).add(new b(bVarA, interfaceC1870uArr[i10]));
        }
        return new A(this.f16495o, this.f16497q[iB], interfaceC1870uArr);
    }

    @Override // R3.InterfaceC1871v
    public final void i(C7059w c7059w) {
        this.f16492k[0].i(c7059w);
    }

    @Override // R3.InterfaceC1871v
    public final void j(InterfaceC1870u interfaceC1870u) {
        A a10 = (A) interfaceC1870u;
        int i10 = 0;
        while (true) {
            InterfaceC1871v[] interfaceC1871vArr = this.f16492k;
            if (i10 >= interfaceC1871vArr.length) {
                return;
            }
            List list = (List) this.l.get(i10);
            boolean z10 = a10.f16481b[i10];
            InterfaceC1870u[] interfaceC1870uArr = a10.f16480a;
            InterfaceC1870u interfaceC1870u2 = z10 ? ((Q) interfaceC1870uArr[i10]).f16687a : interfaceC1870uArr[i10];
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (((b) list.get(i11)).f16500b.equals(interfaceC1870u2)) {
                    list.remove(i11);
                    break;
                }
            }
            interfaceC1871vArr[i10].j(a10.f16481b[i10] ? ((Q) interfaceC1870uArr[i10]).f16687a : interfaceC1870uArr[i10]);
            i10++;
        }
    }

    @Override // R3.AbstractC1857g, R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        a aVar = this.f16498r;
        if (aVar != null) {
            throw aVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C c10) {
        this.f16748j = c10;
        this.f16747i = d0.p(null);
        int i10 = 0;
        while (true) {
            InterfaceC1871v[] interfaceC1871vArr = this.f16492k;
            if (i10 >= interfaceC1871vArr.length) {
                return;
            }
            y(Integer.valueOf(i10), interfaceC1871vArr[i10]);
            i10++;
        }
    }

    @Override // R3.AbstractC1857g, R3.AbstractC1851a
    public final void t() {
        super.t();
        Arrays.fill(this.f16493m, (Object) null);
        this.f16496p = -1;
        this.f16498r = null;
        ArrayList<InterfaceC1871v> arrayList = this.f16494n;
        arrayList.clear();
        Collections.addAll(arrayList, this.f16492k);
    }

    @Override // R3.AbstractC1857g
    public final InterfaceC1871v.b u(Integer num, InterfaceC1871v.b bVar) {
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(num.intValue());
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((b) list.get(i10)).f16499a.equals(bVar)) {
                return ((b) ((List) arrayList.get(0)).get(i10)).f16499a;
            }
        }
        return null;
    }

    @Override // R3.AbstractC1857g
    public final void x(Object obj, AbstractC1851a abstractC1851a, p509z3.M m10) {
        Integer num = (Integer) obj;
        if (this.f16498r != null) {
            return;
        }
        if (this.f16496p == -1) {
            this.f16496p = m10.h();
        } else if (m10.h() != this.f16496p) {
            this.f16498r = new a();
            return;
        }
        int length = this.f16497q.length;
        p509z3.M[] mArr = this.f16493m;
        if (length == 0) {
            this.f16497q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f16496p, mArr.length);
        }
        ArrayList<InterfaceC1871v> arrayList = this.f16494n;
        arrayList.remove(abstractC1851a);
        mArr[num.intValue()] = m10;
        if (arrayList.isEmpty()) {
            s(mArr[0]);
        }
    }
}
