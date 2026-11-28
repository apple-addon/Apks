package p041bh;

import B0.c;
import F.K;
import K2.InterfaceC1581i;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p252m1.M0;
import p252m1.P;
import p291o1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36151b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, int i10) {
        super(0);
        this.f36150a = i10;
        this.f36151b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[LOOP:0: B:9:0x002b->B:19:0x0061, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[SYNTHETIC] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36150a) {
            case 0:
                return new h((InterfaceC1581i) this.f36151b);
            default:
                P pA = ((M0) this.f36151b).a();
                E e10 = pA.f64866a;
                if (pA.f64863H != ((c.a) e10.B()).f758a.f757c) {
                    K<E, P.b> k10 = pA.f64871f;
                    Object[] objArr = k10.f3549c;
                    long[] jArr = k10.f3547a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128) {
                                        ((P.b) objArr[(i10 << 3) + i12]).f64883d = true;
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
                    if (e10.f66495j != null) {
                        if (!e10.f66496j0.f66533e) {
                            E.e0(e10, false, 7);
                        }
                    } else if (!e10.D()) {
                        E.g0(e10, false, 7);
                    }
                }
                return Unit.f62964a;
        }
    }
}
