package p970y7;

import ai.C8537n;
import androidx.work.impl.utils.C9558b;
import bi.C10076o;
import bi.C10077p;
import bi.C10085x;
import ci.C10359b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13827j;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p048C4.C0558f;
import p064Ck.C0729z0;
import p073D7.C0800f;
import p073D7.C0802h;
import p073D7.C0808n;
import p073D7.C0811q;
import p073D7.C0812r;
import p073D7.InterfaceC0798d;
import p073D7.InterfaceC0801g;
import p073D7.InterfaceC0803i;
import p073D7.InterfaceC0809o;
import p073D7.InterfaceC0815u;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2141q0;
import p195J3.C2448C;
import p279N5.C3864T;
import p294O0.InterfaceC4280i;
import p389Sb.C6191z5;
import p389Sb.EnumC5891J5;
import p389Sb.InterfaceC5828A5;
import p389Sb.InterfaceC5835B5;
import p469Wb.C7438a;
import p469Wb.C7455r;
import p469Wb.C7456s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: y7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25319m {

    /* JADX INFO: renamed from: y7.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25328v f86897a;

        public a(C25328v c25328v) {
            this.f86897a = c25328v;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25328v c25328v = this.f86897a;
                C23984R1.m30321b(C23398c.m29691a(c25328v.f86964b, interfaceC25604n2, 0), c25328v.f86966d, null, c25328v.f86965c, interfaceC25604n2, 8, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x038f  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:203:0x03b7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m31375a(final InterfaceC4280i interfaceC4280i, final C0802h item, final InterfaceC0815u state, final InterfaceC5828A5 divider, final C7456s swipeCoordinator, final C6191z5 colors, final InterfaceC5835B5 layoutSpec, final int i10, final boolean z10, final C0811q c0811q, final C0812r c0812r, final InterfaceC21233l onEvent, final InterfaceC21237p onLibraryAction, final InterfaceC21237p onQueueAction, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        EnumC5891J5 enumC5891J5;
        C25305P c25305p;
        C10085x c10085x;
        C0808n c0808n;
        int i13;
        boolean z11;
        List<C7438a> list;
        C25613q c25613q;
        List<C7438a> list2;
        Object membership;
        List list3;
        List listM568l;
        boolean z12;
        boolean zMo31809O;
        Object objMo31795A;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(divider, "divider");
        C19981l.m26525g(swipeCoordinator, "swipeCoordinator");
        C19981l.m26525g(colors, "colors");
        C19981l.m26525g(layoutSpec, "layoutSpec");
        C19981l.m26525g(onEvent, "onEvent");
        C19981l.m26525g(onLibraryAction, "onLibraryAction");
        C19981l.m26525g(onQueueAction, "onQueueAction");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-826364087);
        if ((i11 & 6) == 0) {
            i12 = i11 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(item) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(state) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(divider) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(swipeCoordinator) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(colors) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(layoutSpec) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 67108864 : 33554432;
        }
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c0811q) ? 536870912 : 268435456;
        }
        int i14 = i12;
        int i15 = (c25613qMo31819i.mo31809O(c0812r) ? 4 : 2) | (c25613qMo31819i.mo31797C(onEvent) ? 32 : 16) | (c25613qMo31819i.mo31797C(onLibraryAction) ? 256 : 128) | (c25613qMo31819i.mo31797C(onQueueAction) ? 2048 : 1024);
        if ((i14 & 306783379) == 306783378 && (i15 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C0808n c0808n2 = item.f2695c;
            String str = c0808n2.f2713a;
            c25613qMo31819i.mo31810P(-1378435243);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(str);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1091f(new C0729z0(c0812r, 6, c0808n2));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A2;
            Object objM3855d = C2448C.m3855d(-1378430576, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1091f(new C2141q0(c0812r, 15));
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25295F aVar = ((Boolean) ((InterfaceC25516D1) objM3855d).getValue()).booleanValue() ? new InterfaceC25295F.a(((Boolean) interfaceC25516D1.getValue()).booleanValue()) : InterfaceC25295F.c.f86792a;
            c25613qMo31819i.mo31810P(-1378422160);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(item.f2693a);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = C0558f.m1091f(new C9558b(c0811q, 5, item));
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC25516D1 interfaceC25516D2 = (InterfaceC25516D1) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            boolean z13 = c0808n2.f2720h && !z10;
            if (item.f2694b) {
                enumC5891J5 = EnumC5891J5.Highlighted;
            } else if ((aVar instanceof InterfaceC25295F.a) && ((InterfaceC25295F.a) aVar).f86790a) {
                enumC5891J5 = EnumC5891J5.Selected;
            } else {
                if (aVar instanceof InterfaceC25295F.b) {
                    ((InterfaceC25295F.b) aVar).getClass();
                }
                enumC5891J5 = EnumC5891J5.Regular;
            }
            C25306Q c25306q = new C25306Q(aVar, ((Boolean) interfaceC25516D2.getValue()).booleanValue(), enumC5891J5);
            boolean z14 = state instanceof InterfaceC0815u.a;
            if (z14) {
                InterfaceC0815u.a aVar2 = (InterfaceC0815u.a) state;
                boolean z15 = aVar2.f2752e;
                boolean z16 = !z15 || aVar2.f2753f || z13;
                boolean z17 = aVar instanceof InterfaceC25295F.c;
                c25305p = new C25305P(z16, z17 && !z16, z17 ? true : z15);
            } else {
                c25305p = new C25305P(z13, false, false);
            }
            c25613qMo31819i.mo31810P(-1378395232);
            C10085x c10085x2 = C10085x.f36819a;
            boolean z18 = c25305p.f86826b;
            if (z18) {
                int i16 = (i15 >> 3) & 896;
                c10085x = c10085x2;
                c25613qMo31819i.mo31810P(-119303898);
                C0800f queue = (C0800f) c0811q.f2741b.getValue();
                C19981l.m26525g(queue, "queue");
                C10359b c10359bM565i = C0354c.m565i();
                if (queue.f2690b) {
                    c10359bM565i.add(InterfaceC0801g.a.f2691a);
                }
                if (queue.f2689a) {
                    c10359bM565i.add(InterfaceC0801g.b.f2692a);
                }
                c0808n = c0808n2;
                i13 = 2;
                List<C7438a> listM31376b = m31376b(c0808n, C0354c.m560d(c10359bM565i), C25318l.f86896a, onQueueAction, c25613qMo31819i, (i16 << 3) & 7168);
                z11 = false;
                c25613qMo31819i.m31917Y(false);
                list = listM31376b;
            } else {
                c10085x = c10085x2;
                c0808n = c0808n2;
                i13 = 2;
                z11 = false;
                list = c10085x;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.mo31810P(-1378389402);
            if (z18) {
                int i17 = (i15 & 896) | ((i14 >> 3) & 112);
                c25613qMo31819i.mo31810P(1105100606);
                if (z14) {
                    InterfaceC0815u.a aVar3 = (InterfaceC0815u.a) state;
                    if (aVar3.f2749b != null) {
                        InterfaceC0809o.f2723a.getClass();
                        membership = InterfaceC0809o.b.f2728d;
                    } else {
                        membership = aVar3.f2748a;
                    }
                } else {
                    if (!state.equals(InterfaceC0815u.b.f2754a)) {
                        throw new C8537n();
                    }
                    membership = InterfaceC0809o.c.f2732b;
                }
                C19981l.m26525g(membership, "membership");
                if (membership.equals(InterfaceC0809o.c.f2732b)) {
                    listM568l = C0354c.m568l(InterfaceC0798d.a.f2683a);
                } else {
                    if (!(membership instanceof InterfaceC0809o.a)) {
                        throw new C8537n();
                    }
                    InterfaceC0803i.c cVar = InterfaceC0803i.c.f2701a;
                    InterfaceC0803i interfaceC0803i = ((InterfaceC0809o.a) membership).f2724b;
                    if (C19981l.m26521c(interfaceC0803i, cVar)) {
                        InterfaceC0798d[] interfaceC0798dArr = new InterfaceC0798d[i13];
                        interfaceC0798dArr[0] = InterfaceC0798d.d.f2686a;
                        interfaceC0798dArr[1] = InterfaceC0798d.b.f2684a;
                        listM568l = C10076o.m14390t(interfaceC0798dArr);
                    } else {
                        if (C19981l.m26521c(interfaceC0803i, InterfaceC0803i.a.f2699a)) {
                            listM568l = C0354c.m568l(InterfaceC0798d.d.f2686a);
                        } else {
                            if (!C19981l.m26521c(interfaceC0803i, InterfaceC0803i.f.f2704a) && !C19981l.m26521c(interfaceC0803i, InterfaceC0803i.b.f2700a) && !C19981l.m26521c(interfaceC0803i, InterfaceC0803i.e.f2703a) && !C19981l.m26521c(interfaceC0803i, InterfaceC0803i.d.f2702a)) {
                                throw new C8537n();
                            }
                            list3 = c10085x;
                        }
                        c25613qMo31819i.mo31810P(-691468988);
                        if (list3.isEmpty()) {
                            c25613qMo31819i.mo31810P(-691467754);
                            zMo31809O = c25613qMo31819i.mo31809O(membership);
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (zMo31809O || objMo31795A == c26305a) {
                                objMo31795A = new C3864T(membership, 12);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            InterfaceC21222a message = (InterfaceC21222a) objMo31795A;
                            z12 = false;
                            c25613qMo31819i.m31917Y(false);
                            C19981l.m26525g(message, "message");
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.m31917Y(z12);
                        List<C7438a> listM31376b2 = m31376b(c0808n, list3, C25317k.f86895a, onLibraryAction, c25613qMo31819i, (i17 << 3) & 7168);
                        c25613q = c25613qMo31819i;
                        c25613q.m31917Y(z12);
                        list2 = listM31376b2;
                    }
                }
                list3 = listM568l;
                c25613qMo31819i.mo31810P(-691468988);
                if (list3.isEmpty()) {
                    c25613qMo31819i.mo31810P(-691467754);
                    zMo31809O = c25613qMo31819i.mo31809O(membership);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C3864T(membership, 12);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3864T(membership, 12);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21222a message2 = (InterfaceC21222a) objMo31795A;
                    z12 = false;
                    c25613qMo31819i.m31917Y(false);
                    C19981l.m26525g(message2, "message");
                } else {
                    z12 = false;
                }
                c25613qMo31819i.m31917Y(z12);
                List<C7438a> listM31376b3 = m31376b(c0808n, list3, C25317k.f86895a, onLibraryAction, c25613qMo31819i, (i17 << 3) & 7168);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(z12);
                list2 = listM31376b3;
            } else {
                c25613q = c25613qMo31819i;
                list2 = c10085x;
            }
            c25613q.m31917Y(false);
            C25305P c25305p2 = c25305p;
            c25613qMo31819i = c25613q;
            C7455r.m9890b(null, i10, swipeCoordinator, list, list2, c25305p2.f86826b, null, C1853i.m3073c(-1711819755, true, new C25316j(c0808n, interfaceC4280i, state, c25306q, c25305p2, item, colors, layoutSpec, divider, onEvent), c25613q), c25613qMo31819i, ((i14 >> 18) & 112) | 12582912 | ((i14 >> 6) & 896));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: y7.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C0811q c0811q2 = c0811q;
                    C0812r c0812r2 = c0812r;
                    InterfaceC21237p interfaceC21237p = onLibraryAction;
                    InterfaceC21237p interfaceC21237p2 = onQueueAction;
                    C25319m.m31375a(interfaceC4280i, item, state, divider, swipeCoordinator, colors, layoutSpec, i10, z10, c0811q2, c0812r2, onEvent, interfaceC21237p, interfaceC21237p2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098 A[LOOP:1: B:23:0x008a->B:27:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final <K> List<C7438a> m31376b(C0808n c0808n, List<? extends K> list, InterfaceC21238q<? super K, ? super InterfaceC25604n, ? super Integer, C25328v> interfaceC21238q, InterfaceC21237p<? super C0808n, ? super K, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10) {
        ArrayList arrayList;
        int i11;
        Object obj;
        interfaceC25604n.mo31810P(1878900587);
        if (list.isEmpty()) {
            C10085x c10085x = C10085x.f36819a;
            interfaceC25604n.mo31804J();
            return c10085x;
        }
        interfaceC25604n.mo31810P(-1194314207);
        List<? extends K> list2 = list;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(interfaceC21238q.invoke((Object) it.next(), interfaceC25604n, Integer.valueOf((i10 >> 3) & 112)));
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21237p, interfaceC25604n);
        interfaceC25604n.mo31810P(-1194310495);
        int i12 = 0;
        boolean zMo31809O = interfaceC25604n.mo31809O(list) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(c0808n)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(arrayList2);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O) {
            arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            for (Object obj2 : list2) {
                i11 = i12 + 1;
                if (i12 >= 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C25328v c25328v = (C25328v) arrayList2.get(i12);
                arrayList.add(new C7438a(c25328v.f86963a, new C1852h(-483055670, new a(c25328v), true), new C13827j(c0808n, obj2, interfaceC25623t0M1095j, 1)));
                i12 = i11;
            }
            interfaceC25604n.mo31830t(arrayList);
            obj = arrayList;
        } else {
            obj = objMo31795A;
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                while (r10.hasNext()) {
                    i11 = i12 + 1;
                    if (i12 >= 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    C25328v c25328v2 = (C25328v) arrayList2.get(i12);
                    arrayList.add(new C7438a(c25328v2.f86963a, new C1852h(-483055670, new a(c25328v2), true), new C13827j(c0808n, obj2, interfaceC25623t0M1095j, 1)));
                    i12 = i11;
                }
                interfaceC25604n.mo31830t(arrayList);
                obj = arrayList;
            }
        }
        List<C7438a> list3 = (List) obj;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return list3;
    }
}
