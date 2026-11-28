package p437V;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import p234L0.C3428u;
import p253M0.AbstractC3574g;
import p293O.EnumC4150D0;
import p295O1.C4287a;
import p457W.C7325f0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: V.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6921W {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6924Z f23371a;

    public C6921W(C6924Z c6924z) {
        this.f23371a = c6924z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final ArrayList m9314a(final int i10) {
        boolean z10 = true;
        ArrayList arrayList = new ArrayList();
        C6924Z c6924z = this.f23371a;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        final ArrayList arrayList2 = null;
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            final C6907H c6907h = c6924z.f23377b ? c6924z.f23378c : (C6907H) c6924z.f23380e.getValue();
            if (c6907h != null) {
                final C19962D c19962d = new C19962D();
                c19962d.f64585a = 1;
                final List<Pair<Integer, C4287a>> listInvoke = c6907h.f23292k.invoke(Integer.valueOf(i10));
                int size = listInvoke.size();
                int i11 = 0;
                while (i11 < size) {
                    Pair<Integer, C4287a> pair = listInvoke.get(i11);
                    C7325f0 c7325f0 = c6924z.f23390o;
                    int iIntValue = pair.getFirst().intValue();
                    boolean z11 = z10;
                    long j10 = pair.getSecond().f14574a;
                    C3428u c3428u = C6924Z.f23375w;
                    arrayList = arrayList;
                    arrayList.add(c7325f0.m9783a(iIntValue, j10, false, new InterfaceC21233l(arrayList2, c19962d, listInvoke, i10, c6907h) { // from class: V.V

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ ArrayList f23367a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C19962D f23368b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ List f23369c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ C6907H f23370d;

                        {
                            this.f23370d = c6907h;
                        }

                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            C7325f0.c cVar = (C7325f0.c) obj;
                            int iMo9742b = cVar.mo9742b();
                            int iMo9741a = 0;
                            for (int i12 = 0; i12 < iMo9742b; i12++) {
                                iMo9741a += (int) (this.f23370d.f23298q == EnumC4150D0.Vertical ? cVar.mo9741a(i12) & 4294967295L : cVar.mo9741a(i12) >> 32);
                            }
                            ArrayList arrayList3 = this.f23367a;
                            if (arrayList3 != null) {
                                arrayList3.add(Integer.valueOf(iMo9741a));
                            }
                            C19962D c19962d2 = this.f23368b;
                            if (c19962d2.f64585a != this.f23369c.size()) {
                                c19962d2.f64585a++;
                            }
                            return Unit.f64582a;
                        }
                    }));
                    i11++;
                    z10 = z11;
                }
                Unit unit = Unit.f64582a;
            }
            return arrayList;
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }
}
