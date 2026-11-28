package p493y7;

import C4.f;
import Ck.z0;
import D7.d;
import D7.g;
import D7.h;
import D7.n;
import D7.o;
import D7.q;
import D7.r;
import D7.u;
import I.C1260q0;
import N5.T;
import O0.i;
import Sb.A5;
import Sb.B5;
import Sb.C2332z5;
import Sb.J5;
import Wb.C2667a;
import Wb.s;
import androidx.work.impl.utils.b;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3939j;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p042bi.x;
import p308oi.l;
import p308oi.p;
import p411u1.c;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: renamed from: y7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6916m {

    /* JADX INFO: renamed from: y7.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f85009a;

        public a(v vVar) {
            this.f85009a = vVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                v vVar = this.f85009a;
                R1.b(c.a(vVar.f85072b, interfaceC6988n2, 0), vVar.f85074d, null, vVar.f85073c, interfaceC6988n2, 8, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x038f  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:203:0x03b7  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final i iVar, final h item, final u state, final A5 divider, final s swipeCoordinator, final C2332z5 colors, final B5 layoutSpec, final int i10, final boolean z10, final q qVar, final r rVar, final l onEvent, final p onLibraryAction, final p onQueueAction, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        J5 j10;
        P p8;
        x xVar;
        n nVar;
        int i13;
        boolean z11;
        List<C2667a> list;
        C6994q c6994q;
        List<C2667a> list2;
        Object membership;
        List list3;
        List listL;
        boolean z12;
        boolean zO;
        Object objA;
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(divider, "divider");
        kotlin.jvm.internal.l.g(swipeCoordinator, "swipeCoordinator");
        kotlin.jvm.internal.l.g(colors, "colors");
        kotlin.jvm.internal.l.g(layoutSpec, "layoutSpec");
        kotlin.jvm.internal.l.g(onEvent, "onEvent");
        kotlin.jvm.internal.l.g(onLibraryAction, "onLibraryAction");
        kotlin.jvm.internal.l.g(onQueueAction, "onQueueAction");
        C6994q c6994qI = interfaceC6988n.i(-826364087);
        if ((i11 & 6) == 0) {
            i12 = i11 | (c6994qI.O(iVar) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(item) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(state) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(divider) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.O(swipeCoordinator) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.O(colors) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.O(layoutSpec) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= c6994qI.e(i10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c6994qI.c(z10) ? 67108864 : 33554432;
        }
        if ((i11 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.O(qVar) ? 536870912 : 268435456;
        }
        int i14 = i12;
        int i15 = (c6994qI.O(rVar) ? 4 : 2) | (c6994qI.C(onEvent) ? 32 : 16) | (c6994qI.C(onLibraryAction) ? 256 : 128) | (c6994qI.C(onQueueAction) ? 2048 : 1024);
        if ((i14 & 306783379) == 306783378 && (i15 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            n nVar2 = item.f2693c;
            String str = nVar2.f2711a;
            c6994qI.P(-1378435243);
            boolean zO2 = c6994qI.O(str);
            Object objA2 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO2 || objA2 == c0912a) {
                objA2 = f.f(new z0(rVar, 6, nVar2));
                c6994qI.t(objA2);
            }
            D1 d10 = (D1) objA2;
            Object objD = J3.C.d(-1378430576, c6994qI, false);
            if (objD == c0912a) {
                objD = f.f(new C1260q0(rVar, 15));
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            F aVar = ((Boolean) ((D1) objD).getValue()).booleanValue() ? new F.a(((Boolean) d10.getValue()).booleanValue()) : F.c.f84906a;
            c6994qI.P(-1378422160);
            boolean zO3 = c6994qI.O(item.f2691a);
            Object objA3 = c6994qI.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = f.f(new b(qVar, 5, item));
                c6994qI.t(objA3);
            }
            D1 d11 = (D1) objA3;
            c6994qI.Y(false);
            boolean z13 = nVar2.f2718h && !z10;
            if (item.f2692b) {
                j10 = J5.Highlighted;
            } else if ((aVar instanceof F.a) && ((F.a) aVar).f84904a) {
                j10 = J5.Selected;
            } else {
                if (aVar instanceof F.b) {
                    ((F.b) aVar).getClass();
                }
                j10 = J5.Regular;
            }
            Q q2 = new Q(aVar, ((Boolean) d11.getValue()).booleanValue(), j10);
            boolean z14 = state instanceof u.a;
            if (z14) {
                u.a aVar2 = (u.a) state;
                boolean z15 = aVar2.f2750e;
                boolean z16 = !z15 || aVar2.f2751f || z13;
                boolean z17 = aVar instanceof F.c;
                p8 = new P(z16, z17 && !z16, z17 ? true : z15);
            } else {
                p8 = new P(z13, false, false);
            }
            c6994qI.P(-1378395232);
            x xVar2 = x.f36258a;
            boolean z18 = p8.f84939b;
            if (z18) {
                int i16 = (i15 >> 3) & 896;
                xVar = xVar2;
                c6994qI.P(-119303898);
                D7.f queue = (D7.f) qVar.f2739b.getValue();
                kotlin.jvm.internal.l.g(queue, "queue");
                p064ci.b bVarI = Bd.c.i();
                if (queue.f2688b) {
                    bVarI.add(g.a.f2689a);
                }
                if (queue.f2687a) {
                    bVarI.add(g.b.f2690a);
                }
                nVar = nVar2;
                i13 = 2;
                List<C2667a> listB = b(nVar, Bd.c.d(bVarI), C6915l.f85008a, onQueueAction, c6994qI, (i16 << 3) & 7168);
                z11 = false;
                c6994qI.Y(false);
                list = listB;
            } else {
                xVar = xVar2;
                nVar = nVar2;
                i13 = 2;
                z11 = false;
                list = xVar;
            }
            c6994qI.Y(z11);
            c6994qI.P(-1378389402);
            if (z18) {
                int i17 = (i15 & 896) | ((i14 >> 3) & 112);
                c6994qI.P(1105100606);
                if (z14) {
                    u.a aVar3 = (u.a) state;
                    if (aVar3.f2747b != null) {
                        o.f2721a.getClass();
                        membership = o.b.f2726d;
                    } else {
                        membership = aVar3.f2746a;
                    }
                } else {
                    if (!state.equals(u.b.f2752a)) {
                        throw new p020ai.n();
                    }
                    membership = o.c.f2730b;
                }
                kotlin.jvm.internal.l.g(membership, "membership");
                if (membership.equals(o.c.f2730b)) {
                    listL = Bd.c.l(d.a.f2681a);
                } else {
                    if (!(membership instanceof o.a)) {
                        throw new p020ai.n();
                    }
                    D7.i.c cVar = D7.i.c.f2699a;
                    D7.i iVar2 = ((o.a) membership).f2722b;
                    if (kotlin.jvm.internal.l.c(iVar2, cVar)) {
                        d[] dVarArr = new d[i13];
                        dVarArr[0] = d.C0028d.f2684a;
                        dVarArr[1] = d.b.f2682a;
                        listL = p042bi.o.t(dVarArr);
                    } else {
                        if (kotlin.jvm.internal.l.c(iVar2, D7.i.a.f2697a)) {
                            listL = Bd.c.l(d.C0028d.f2684a);
                        } else {
                            if (!kotlin.jvm.internal.l.c(iVar2, D7.i.f.f2702a) && !kotlin.jvm.internal.l.c(iVar2, D7.i.b.f2698a) && !kotlin.jvm.internal.l.c(iVar2, D7.i.e.f2701a) && !kotlin.jvm.internal.l.c(iVar2, D7.i.d.f2700a)) {
                                throw new p020ai.n();
                            }
                            list3 = xVar;
                        }
                        c6994qI.P(-691468988);
                        if (list3.isEmpty()) {
                            c6994qI.P(-691467754);
                            zO = c6994qI.O(membership);
                            objA = c6994qI.A();
                            if (zO || objA == c0912a) {
                                objA = new T(membership, 12);
                                c6994qI.t(objA);
                            }
                            p308oi.a message = (p308oi.a) objA;
                            z12 = false;
                            c6994qI.Y(false);
                            kotlin.jvm.internal.l.g(message, "message");
                        } else {
                            z12 = false;
                        }
                        c6994qI.Y(z12);
                        List<C2667a> listB2 = b(nVar, list3, C6914k.f85007a, onLibraryAction, c6994qI, (i17 << 3) & 7168);
                        c6994q = c6994qI;
                        c6994q.Y(z12);
                        list2 = listB2;
                    }
                }
                list3 = listL;
                c6994qI.P(-691468988);
                if (list3.isEmpty()) {
                    c6994qI.P(-691467754);
                    zO = c6994qI.O(membership);
                    objA = c6994qI.A();
                    if (zO) {
                        objA = new T(membership, 12);
                        c6994qI.t(objA);
                    } else {
                        objA = new T(membership, 12);
                        c6994qI.t(objA);
                    }
                    p308oi.a message2 = (p308oi.a) objA;
                    z12 = false;
                    c6994qI.Y(false);
                    kotlin.jvm.internal.l.g(message2, "message");
                } else {
                    z12 = false;
                }
                c6994qI.Y(z12);
                List<C2667a> listB3 = b(nVar, list3, C6914k.f85007a, onLibraryAction, c6994qI, (i17 << 3) & 7168);
                c6994q = c6994qI;
                c6994q.Y(z12);
                list2 = listB3;
            } else {
                c6994q = c6994qI;
                list2 = xVar;
            }
            c6994q.Y(false);
            P p10 = p8;
            c6994qI = c6994q;
            Wb.r.b(null, i10, swipeCoordinator, list, list2, p10.f84939b, null, H0.i.c(-1711819755, true, new C6913j(nVar, iVar, state, q2, p10, item, colors, layoutSpec, divider, onEvent), c6994q), c6994qI, ((i14 >> 18) & 112) | 12582912 | ((i14 >> 6) & 896));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: y7.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    q qVar2 = qVar;
                    r rVar2 = rVar;
                    p pVar = onLibraryAction;
                    p pVar2 = onQueueAction;
                    C6916m.a(iVar, item, state, divider, swipeCoordinator, colors, layoutSpec, i10, z10, qVar2, rVar2, onEvent, pVar, pVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098 A[LOOP:1: B:23:0x008a->B:27:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[SYNTHETIC] */
    public static final <K> List<C2667a> b(n nVar, List<? extends K> list, p308oi.q<? super K, ? super InterfaceC6988n, ? super Integer, v> qVar, p<? super n, ? super K, Unit> pVar, InterfaceC6988n interfaceC6988n, int i10) {
        ArrayList arrayList;
        int i11;
        Object obj;
        interfaceC6988n.P(1878900587);
        if (list.isEmpty()) {
            x xVar = x.f36258a;
            interfaceC6988n.J();
            return xVar;
        }
        interfaceC6988n.P(-1194314207);
        List<? extends K> list2 = list;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(qVar.invoke((Object) it.next(), interfaceC6988n, Integer.valueOf((i10 >> 3) & 112)));
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0J = f.j(pVar, interfaceC6988n);
        interfaceC6988n.P(-1194310495);
        int i12 = 0;
        boolean zO = interfaceC6988n.O(list) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(nVar)) || (i10 & 6) == 4) | interfaceC6988n.O(arrayList2);
        Object objA = interfaceC6988n.A();
        if (zO) {
            arrayList = new ArrayList(p042bi.p.A(list2, 10));
            for (Object obj2 : list2) {
                i11 = i12 + 1;
                if (i12 >= 0) {
                    p042bi.o.z();
                    throw null;
                }
                v vVar = (v) arrayList2.get(i12);
                arrayList.add(new C2667a(vVar.f85071a, new H0.h(-483055670, new a(vVar), true), new C3939j(nVar, obj2, interfaceC7000t0J, 1)));
                i12 = i11;
            }
            interfaceC6988n.t(arrayList);
            obj = arrayList;
        } else {
            obj = objA;
            if (objA == InterfaceC6988n.a.f86081a) {
                arrayList = new ArrayList(p042bi.p.A(list2, 10));
                while (r10.hasNext()) {
                    i11 = i12 + 1;
                    if (i12 >= 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    v vVar2 = (v) arrayList2.get(i12);
                    arrayList.add(new C2667a(vVar2.f85071a, new H0.h(-483055670, new a(vVar2), true), new C3939j(nVar, obj2, interfaceC7000t0J, 1)));
                    i12 = i11;
                }
                interfaceC6988n.t(arrayList);
                obj = arrayList;
            }
        }
        List<C2667a> list3 = (List) obj;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return list3;
    }
}
