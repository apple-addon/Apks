package bh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p022B0.C0212c;
import p108F.C1184K;
import p215K2.InterfaceC3125i;
import p757m1.C20483M0;
import p757m1.C20488P;
import p786o1.C20956E;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: bh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10039a extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36711a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36712b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10039a(Object obj, int i10) {
        super(0);
        this.f36711a = i10;
        this.f36712b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[LOOP:0: B:9:0x002b->B:19:0x0061, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[SYNTHETIC] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f36711a) {
            case 0:
                return new C10046h((InterfaceC3125i) this.f36712b);
            default:
                C20488P c20488pM27029a = ((C20483M0) this.f36712b).m27029a();
                C20956E c20956e = c20488pM27029a.f66516a;
                if (c20488pM27029a.f66513H != ((C0212c.a) c20956e.m27557B()).f735a.f734c) {
                    C1184K<C20956E, C20488P.b> c1184k = c20488pM27029a.f66521f;
                    Object[] objArr = c1184k.f3559c;
                    long[] jArr = c1184k.f3557a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128) {
                                        ((C20488P.b) objArr[(i10 << 3) + i12]).f66534d = true;
                                    }
                                    j10 >>= 8;
                                }
                                if (i11 == 8) {
                                    if (i10 != length) {
                                        i10++;
                                    }
                                }
                            } else if (i10 != length) {
                                i10++;
                            }
                        }
                    }
                    if (c20956e.f68164j != null) {
                        if (!c20956e.f68165j0.f68203e) {
                            C20956E.m27552e0(c20956e, false, 7);
                        }
                    } else if (!c20956e.m27559D()) {
                        C20956E.m27553g0(c20956e, false, 7);
                    }
                }
                return Unit.f64582a;
        }
    }
}
