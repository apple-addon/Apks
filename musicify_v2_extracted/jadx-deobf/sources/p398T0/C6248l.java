package p398T0;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p108F.C1185L;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: T0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6248l extends C19980k implements InterfaceC21222a<Unit> {
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[LOOP:0: B:7:0x0023->B:17:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0111 A[LOOP:4: B:56:0x00e1->B:66:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0114 A[EDGE_INSN: B:74:0x0114->B:67:0x0114 BREAK  A[LOOP:0: B:7:0x0023->B:17:0x005a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0114 A[EDGE_INSN: B:92:0x0114->B:67:0x0114 BREAK  A[LOOP:4: B:56:0x00e1->B:66:0x0111], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        C20991b0 c20991b0;
        C6249m c6249m = (C6249m) this.receiver;
        C6255s c6255s = c6249m.f20982a;
        C6228J c6228jMo8562f = c6255s.mo8562f();
        C1185L<C6228J> c1185l = c6249m.f20984c;
        C1185L<InterfaceC6246j> c1185l2 = c6249m.f20985d;
        if (c6228jMo8562f == null) {
            Object[] objArr = c1185l2.f3565b;
            long[] jArr = c1185l2.f3564a;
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
                                ((InterfaceC6246j) objArr[(i10 << 3) + i12]).mo8547d(EnumC6226H.Inactive);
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
        } else if (c6228jMo8562f.f14548H) {
            if (c1185l.m2080a(c6228jMo8562f)) {
                c6228jMo8562f.m8516x2();
            }
            EnumC6226H enumC6226HMo8507H = c6228jMo8562f.mo8507H();
            if (!c6228jMo8562f.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c6228jMo8562f.f14549a;
            C20956E c20956eM27770g = C21008k.m27770g(c6228jMo8562f);
            int i13 = 0;
            while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 5120) != 0) {
                    for (InterfaceC4280i.c cVar2 = cVar; cVar2 != null; cVar2 = cVar2.f14553e) {
                        int i14 = cVar2.f14551c;
                        if ((i14 & 5120) != 0) {
                            if ((i14 & 1024) != 0) {
                                i13++;
                            }
                            if ((cVar2 instanceof InterfaceC6246j) && c1185l2.m2080a((InterfaceC6246j) cVar2)) {
                                if (i13 <= 1) {
                                    ((InterfaceC6246j) cVar2).mo8547d(enumC6226HMo8507H);
                                } else {
                                    ((InterfaceC6246j) cVar2).mo8547d(EnumC6226H.ActiveParent);
                                }
                                c1185l2.m2055l((InterfaceC6246j) cVar2);
                            }
                        }
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            Object[] objArr2 = c1185l2.f3565b;
            long[] jArr2 = c1185l2.f3564a;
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
                                ((InterfaceC6246j) objArr2[(i15 << 3) + i17]).mo8547d(EnumC6226H.Inactive);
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
        if (c6255s.mo8562f() == null || c6255s.f20990c.mo8507H() == EnumC6226H.Inactive) {
            c6255s.m8581z();
        }
        c1185l.m2048e();
        c1185l2.m2048e();
        c6249m.f20986e = false;
        return Unit.f64582a;
    }
}
