package V;

import O.D0;
import W.C2640f0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f23076a;

    public W(Z z10) {
        this.f23076a = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList a(final int i10) {
        boolean z10 = true;
        ArrayList arrayList = new ArrayList();
        Z z11 = this.f23076a;
        M0.g gVarA = M0.g.a.a();
        final ArrayList arrayList2 = null;
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            final H h3 = z11.f23081b ? z11.f23082c : (H) z11.f23084e.getValue();
            if (h3 != null) {
                final kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
                d10.f62967a = 1;
                final List<Pair<Integer, O1.a>> listInvoke = h3.f23000k.invoke(Integer.valueOf(i10));
                int size = listInvoke.size();
                int i11 = 0;
                while (i11 < size) {
                    Pair<Integer, O1.a> pair = listInvoke.get(i11);
                    C2640f0 c2640f0 = z11.f23093o;
                    int iIntValue = pair.getFirst().intValue();
                    boolean z12 = z10;
                    long j10 = pair.getSecond().f14391a;
                    L0.u uVar = Z.w;
                    arrayList = arrayList;
                    arrayList.add(c2640f0.a(iIntValue, j10, false, new p308oi.l(arrayList2, d10, listInvoke, i10, h3) { // from class: V.V

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ ArrayList f23072a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ kotlin.jvm.internal.D f23073b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ List f23074c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ H f23075d;

                        {
                            this.f23075d = h3;
                        }

                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            C2640f0.c cVar = (C2640f0.c) obj;
                            int iB = cVar.b();
                            int iA = 0;
                            for (int i12 = 0; i12 < iB; i12++) {
                                iA += (int) (this.f23075d.f23005q == D0.Vertical ? cVar.a(i12) & 4294967295L : cVar.a(i12) >> 32);
                            }
                            ArrayList arrayList3 = this.f23072a;
                            if (arrayList3 != null) {
                                arrayList3.add(Integer.valueOf(iA));
                            }
                            kotlin.jvm.internal.D d11 = this.f23073b;
                            if (d11.f62967a != this.f23074c.size()) {
                                d11.f62967a++;
                            }
                            return Unit.f62964a;
                        }
                    }));
                    i11++;
                    z10 = z12;
                }
                Unit unit = Unit.f62964a;
            }
            return arrayList;
        } finally {
            M0.g.a.d(gVarA, gVarB, lVarE);
        }
    }
}
