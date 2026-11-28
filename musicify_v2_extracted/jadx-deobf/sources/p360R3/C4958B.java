package p360R3;

import com.apple.android.music.library3.C12957W;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p047C3.C0519d0;
import p112F3.InterfaceC1241C;
import p127Fi.C1443i;
import p434Uf.AbstractC6765E;
import p434Uf.C6787a0;
import p434Uf.C6789b0;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p434Uf.C6822s;
import p441V3.InterfaceC7028b;
import p987z3.AbstractC25712M;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: R3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4958B extends AbstractC4984g<Integer> {

    /* JADX INFO: renamed from: s */
    public static final C25744w f16692s;

    /* JADX INFO: renamed from: k */
    public final InterfaceC4999v[] f16693k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f16694l;

    /* JADX INFO: renamed from: m */
    public final AbstractC25712M[] f16695m;

    /* JADX INFO: renamed from: n */
    public final ArrayList<InterfaceC4999v> f16696n;

    /* JADX INFO: renamed from: o */
    public final C12957W f16697o;

    /* JADX INFO: renamed from: p */
    public int f16698p;

    /* JADX INFO: renamed from: q */
    public long[][] f16699q;

    /* JADX INFO: renamed from: r */
    public a f16700r;

    /* JADX INFO: renamed from: R3.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends IOException {
    }

    /* JADX INFO: renamed from: R3.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4999v.b f16701a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4998u f16702b;

        public b(InterfaceC4999v.b bVar, InterfaceC4998u interfaceC4998u) {
            this.f16701a = bVar;
            this.f16702b = interfaceC4998u;
        }
    }

    static {
        C25744w.c.a aVar = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        C25744w.f.a aVar2 = new C25744w.f.a();
        f16692s = new C25744w("MergingMediaSource", new C25744w.d(aVar), null, new C25744w.f(aVar2), C25746y.f89063L, C25744w.h.f89030d);
    }

    public C4958B(InterfaceC4999v... interfaceC4999vArr) {
        C12957W c12957w = new C12957W();
        this.f16693k = interfaceC4999vArr;
        this.f16697o = c12957w;
        this.f16696n = new ArrayList<>(Arrays.asList(interfaceC4999vArr));
        this.f16698p = -1;
        this.f16694l = new ArrayList(interfaceC4999vArr.length);
        for (int i10 = 0; i10 < interfaceC4999vArr.length; i10++) {
            this.f16694l.add(new ArrayList());
        }
        this.f16695m = new AbstractC25712M[interfaceC4999vArr.length];
        this.f16699q = new long[0][];
        new HashMap();
        C1443i.m2484d(8, "expectedKeys");
        C1443i.m2484d(2, "expectedValuesPerKey");
        new C6789b0(C6822s.m9206b(8)).f23033g = new C6787a0();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: b */
    public final C25744w mo7198b() {
        InterfaceC4999v[] interfaceC4999vArr = this.f16693k;
        return interfaceC4999vArr.length > 0 ? interfaceC4999vArr[0].mo7198b() : f16692s;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: g */
    public final boolean mo7199g(C25744w c25744w) {
        InterfaceC4999v[] interfaceC4999vArr = this.f16693k;
        return interfaceC4999vArr.length > 0 && interfaceC4999vArr[0].mo7199g(c25744w);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: h */
    public final InterfaceC4998u mo7200h(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        InterfaceC4999v[] interfaceC4999vArr = this.f16693k;
        int length = interfaceC4999vArr.length;
        InterfaceC4998u[] interfaceC4998uArr = new InterfaceC4998u[length];
        AbstractC25712M[] abstractC25712MArr = this.f16695m;
        int iMo3564b = abstractC25712MArr[0].mo3564b(bVar.f17038a);
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC4999v.b bVarM7292a = bVar.m7292a(abstractC25712MArr[i10].mo3570l(iMo3564b));
            interfaceC4998uArr[i10] = interfaceC4999vArr[i10].mo7200h(bVarM7292a, interfaceC7028b, j10 - this.f16699q[iMo3564b][i10]);
            ((List) this.f16694l.get(i10)).add(new b(bVarM7292a, interfaceC4998uArr[i10]));
        }
        return new C4957A(this.f16697o, this.f16699q[iMo3564b], interfaceC4998uArr);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: i */
    public final void mo7201i(C25744w c25744w) {
        this.f16693k[0].mo7201i(c25744w);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: j */
    public final void mo7202j(InterfaceC4998u interfaceC4998u) {
        C4957A c4957a = (C4957A) interfaceC4998u;
        int i10 = 0;
        while (true) {
            InterfaceC4999v[] interfaceC4999vArr = this.f16693k;
            if (i10 >= interfaceC4999vArr.length) {
                return;
            }
            List list = (List) this.f16694l.get(i10);
            boolean z10 = c4957a.f16682b[i10];
            InterfaceC4998u[] interfaceC4998uArr = c4957a.f16681a;
            InterfaceC4998u interfaceC4998u2 = z10 ? ((C4973Q) interfaceC4998uArr[i10]).f16897a : interfaceC4998uArr[i10];
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (((b) list.get(i11)).f16702b.equals(interfaceC4998u2)) {
                    list.remove(i11);
                    break;
                }
            }
            interfaceC4999vArr[i10].mo7202j(c4957a.f16682b[i10] ? ((C4973Q) interfaceC4998uArr[i10]).f16897a : interfaceC4998uArr[i10]);
            i10++;
        }
    }

    @Override // p360R3.AbstractC4984g, p360R3.InterfaceC4999v
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        a aVar = this.f16700r;
        if (aVar != null) {
            throw aVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: r */
    public final void mo7203r(InterfaceC1241C interfaceC1241C) {
        this.f16960j = interfaceC1241C;
        this.f16959i = C0519d0.m1002p(null);
        int i10 = 0;
        while (true) {
            InterfaceC4999v[] interfaceC4999vArr = this.f16693k;
            if (i10 >= interfaceC4999vArr.length) {
                return;
            }
            m7280y(Integer.valueOf(i10), interfaceC4999vArr[i10]);
            i10++;
        }
    }

    @Override // p360R3.AbstractC4984g, p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public final void mo7204t() {
        super.mo7204t();
        Arrays.fill(this.f16695m, (Object) null);
        this.f16698p = -1;
        this.f16700r = null;
        ArrayList<InterfaceC4999v> arrayList = this.f16696n;
        arrayList.clear();
        Collections.addAll(arrayList, this.f16693k);
    }

    @Override // p360R3.AbstractC4984g
    /* JADX INFO: renamed from: u */
    public final InterfaceC4999v.b mo7205u(Integer num, InterfaceC4999v.b bVar) {
        ArrayList arrayList = this.f16694l;
        List list = (List) arrayList.get(num.intValue());
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((b) list.get(i10)).f16701a.equals(bVar)) {
                return ((b) ((List) arrayList.get(0)).get(i10)).f16701a;
            }
        }
        return null;
    }

    @Override // p360R3.AbstractC4984g
    /* JADX INFO: renamed from: x */
    public final void mo7206x(Object obj, AbstractC4978a abstractC4978a, AbstractC25712M abstractC25712M) {
        Integer num = (Integer) obj;
        if (this.f16700r != null) {
            return;
        }
        if (this.f16698p == -1) {
            this.f16698p = abstractC25712M.mo3617h();
        } else if (abstractC25712M.mo3617h() != this.f16698p) {
            this.f16700r = new a();
            return;
        }
        int length = this.f16699q.length;
        AbstractC25712M[] abstractC25712MArr = this.f16695m;
        if (length == 0) {
            this.f16699q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f16698p, abstractC25712MArr.length);
        }
        ArrayList<InterfaceC4999v> arrayList = this.f16696n;
        arrayList.remove(abstractC4978a);
        abstractC25712MArr[num.intValue()] = abstractC25712M;
        if (arrayList.isEmpty()) {
            m7275s(abstractC25712MArr[0]);
        }
    }
}
