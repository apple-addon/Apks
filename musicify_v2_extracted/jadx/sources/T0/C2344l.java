package T0;

import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p291o1.C5554b0;
import p291o1.C5571k;

/* JADX INFO: renamed from: T0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2344l extends C5267k implements p308oi.a<Unit> {
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[LOOP:0: B:7:0x0023->B:17:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0111 A[LOOP:4: B:56:0x00e1->B:66:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0114 A[EDGE_INSN: B:74:0x0114->B:67:0x0114 BREAK  A[LOOP:0: B:7:0x0023->B:17:0x005a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0114 A[EDGE_INSN: B:92:0x0114->B:67:0x0114 BREAK  A[LOOP:4: B:56:0x00e1->B:66:0x0111], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p308oi.a
    public final Unit invoke() {
        C5554b0 c5554b0;
        C2345m c2345m = (C2345m) this.receiver;
        C2350s c2350s = c2345m.f20720a;
        J jF = c2350s.f();
        F.L<J> l = c2345m.f20722c;
        F.L<InterfaceC2342j> l10 = c2345m.f20723d;
        if (jF == null) {
            Object[] objArr = l10.f3555b;
            long[] jArr = l10.f3554a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((j10 & 255) < 128) {
                                ((InterfaceC2342j) objArr[(i10 << 3) + i12]).d(H.Inactive);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        } else if (jF.f14366H) {
            if (l.a(jF)) {
                jF.x2();
            }
            H H9 = jF.H();
            if (!jF.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar = jF.f14367a;
            p291o1.E eG = C5571k.g(jF);
            int i13 = 0;
            while (eG != null) {
                if ((eG.f66494i0.f66680f.f14370d & 5120) != 0) {
                    for (O0.i.c cVar2 = cVar; cVar2 != null; cVar2 = cVar2.f14371e) {
                        int i14 = cVar2.f14369c;
                        if ((i14 & 5120) != 0) {
                            if ((i14 & 1024) != 0) {
                                i13++;
                            }
                            if ((cVar2 instanceof InterfaceC2342j) && l10.a((InterfaceC2342j) cVar2)) {
                                if (i13 <= 1) {
                                    ((InterfaceC2342j) cVar2).d(H9);
                                } else {
                                    ((InterfaceC2342j) cVar2).d(H.ActiveParent);
                                }
                                l10.l((InterfaceC2342j) cVar2);
                            }
                        }
                    }
                }
                eG = eG.H();
                cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
            }
            Object[] objArr2 = l10.f3555b;
            long[] jArr2 = l10.f3554a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr2[i15];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i15 != length2) {
                            break;
                            break;
                        }
                        i15++;
                    } else {
                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & 255) < 128) {
                                ((InterfaceC2342j) objArr2[(i15 << 3) + i17]).d(H.Inactive);
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        }
                        if (i15 != length2) {
                            break;
                        }
                        i15++;
                    }
                }
            }
        }
        if (c2350s.f() == null || c2350s.f20728c.H() == H.Inactive) {
            c2350s.z();
        }
        l.e();
        l10.e();
        c2345m.f20724e = false;
        return Unit.f62964a;
    }
}
