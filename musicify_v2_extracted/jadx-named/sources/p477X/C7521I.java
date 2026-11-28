package p477X;

import android.os.Trace;
import bi.C10073l;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1175B;
import p108F.C1217l;
import p129G.C1477b;
import p170I.C2083V0;
import p253M0.AbstractC3574g;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p294O0.C4276e;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p314P.InterfaceC4554o;
import p356R.C4907d;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p457W.C7311X;
import p457W.C7346q;
import p457W.InterfaceC7309V;
import p757m1.InterfaceC20485N0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p869s7.C23116x;
import p902ui.C23535f;
import p902ui.C23539j;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: X.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7521I implements InterfaceC7309V {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7541d f25505a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC4150D0 f25506b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5559T0 f25507c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f25508d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC7551n f25509e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC23824m f25510f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21222a<Integer> f25511g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C4276e.b f25512h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f25513i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC4554o.a f25514j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC4052G f25515k;

    public C7521I(C7541d c7541d, EnumC4150D0 enumC4150D0, C5559T0 c5559t0, float f10, InterfaceC7551n interfaceC7551n, InterfaceC23824m interfaceC23824m, InterfaceC21222a interfaceC21222a, C4276e.b bVar, int i10, InterfaceC4554o.a aVar, InterfaceC4052G interfaceC4052G) {
        this.f25505a = c7541d;
        this.f25506b = enumC4150D0;
        this.f25507c = c5559t0;
        this.f25508d = f10;
        this.f25509e = interfaceC7551n;
        this.f25510f = interfaceC23824m;
        this.f25511g = interfaceC21222a;
        this.f25512h = bVar;
        this.f25513i = i10;
        this.f25514j = aVar;
        this.f25515k = interfaceC4052G;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x042a A[LOOP:7: B:157:0x03fd->B:161:0x042a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x0446  */
    /* JADX WARN: Code duplicated, block: B:167:0x0465  */
    /* JADX WARN: Code duplicated, block: B:169:0x0473 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0475  */
    /* JADX WARN: Code duplicated, block: B:172:0x0491  */
    /* JADX WARN: Code duplicated, block: B:175:0x049e  */
    /* JADX WARN: Code duplicated, block: B:176:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:179:0x04af A[LOOP:9: B:178:0x04ad->B:179:0x04af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:184:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:187:0x04fe A[LOOP:10: B:183:0x04db->B:187:0x04fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x050c  */
    /* JADX WARN: Code duplicated, block: B:192:0x051b  */
    /* JADX WARN: Code duplicated, block: B:194:0x052b  */
    /* JADX WARN: Code duplicated, block: B:196:0x052f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0531  */
    /* JADX WARN: Code duplicated, block: B:199:0x0558  */
    /* JADX WARN: Code duplicated, block: B:201:0x0569  */
    /* JADX WARN: Code duplicated, block: B:205:0x0593  */
    /* JADX WARN: Code duplicated, block: B:208:0x05a1 A[LOOP:12: B:207:0x059f->B:208:0x05a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:219:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:221:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:224:0x05db  */
    /* JADX WARN: Code duplicated, block: B:227:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:229:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:232:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:233:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:238:0x0614  */
    /* JADX WARN: Code duplicated, block: B:241:0x0633  */
    /* JADX WARN: Code duplicated, block: B:246:0x0640  */
    /* JADX WARN: Code duplicated, block: B:249:0x0650 A[LOOP:13: B:248:0x064e->B:249:0x0650, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:252:0x0674  */
    /* JADX WARN: Code duplicated, block: B:253:0x0681  */
    /* JADX WARN: Code duplicated, block: B:264:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:266:0x06de A[LOOP:19: B:265:0x06dc->B:266:0x06de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:269:0x06fc A[LOOP:20: B:268:0x06fa->B:269:0x06fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:272:0x0714 A[LOOP:21: B:271:0x0712->B:272:0x0714, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:274:0x0727  */
    /* JADX WARN: Code duplicated, block: B:276:0x072b  */
    /* JADX WARN: Code duplicated, block: B:278:0x073b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0756  */
    /* JADX WARN: Code duplicated, block: B:282:0x0762  */
    /* JADX WARN: Code duplicated, block: B:286:0x0772  */
    /* JADX WARN: Code duplicated, block: B:287:0x0775  */
    /* JADX WARN: Code duplicated, block: B:289:0x0785  */
    /* JADX WARN: Code duplicated, block: B:291:0x079e  */
    /* JADX WARN: Code duplicated, block: B:296:0x07af  */
    /* JADX WARN: Code duplicated, block: B:298:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:300:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:305:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:306:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:308:0x080a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0823  */
    /* JADX WARN: Code duplicated, block: B:314:0x0829 A[LOOP:15: B:309:0x080c->B:314:0x0829, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:316:0x082e  */
    /* JADX WARN: Code duplicated, block: B:319:0x0838  */
    /* JADX WARN: Code duplicated, block: B:321:0x083d  */
    /* JADX WARN: Code duplicated, block: B:323:0x0841  */
    /* JADX WARN: Code duplicated, block: B:324:0x0844  */
    /* JADX WARN: Code duplicated, block: B:331:0x087e  */
    /* JADX WARN: Code duplicated, block: B:374:0x0442 A[EDGE_INSN: B:374:0x0442->B:162:0x0442 BREAK  A[LOOP:7: B:157:0x03fd->B:161:0x042a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x050a A[EDGE_INSN: B:379:0x050a->B:188:0x050a BREAK  A[LOOP:10: B:183:0x04db->B:187:0x04fe], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x082c A[EDGE_INSN: B:387:0x082c->B:315:0x082c BREAK  A[LOOP:15: B:309:0x080c->B:314:0x0829], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x07db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x07a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x0765 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x0765 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v75, types: [java.lang.Object, java.util.List] */
    @Override // p457W.InterfaceC7309V
    /* JADX INFO: renamed from: a */
    public final InterfaceC20510b0 mo8792a(C7311X c7311x, long j10) {
        C4276e.b bVar;
        int i10;
        int i11;
        int i12;
        int i13;
        long j11;
        int i14;
        C7549l c7549l;
        int iMax;
        int i15;
        int i16;
        int i17;
        int i18;
        C10073l c10073l;
        int i19;
        long j12;
        int i20;
        C7549l c7549l2;
        int i21;
        int i22;
        ArrayList arrayList;
        int size;
        int i23;
        List list;
        List list2;
        int size2;
        int iMax2;
        int i24;
        int iMin;
        int i25;
        int i26;
        int i27;
        List list3;
        int i28;
        List arrayList2;
        int size3;
        int i29;
        float f10;
        int i30;
        int i31;
        List list4;
        int size4;
        int iMax3;
        int i32;
        boolean z10;
        EnumC4150D0 enumC4150D0;
        int i33;
        int iM6465g;
        int iM6464f;
        int i34;
        int i35;
        boolean z11;
        int i36;
        ArrayList arrayList3;
        int i37;
        InterfaceC20485N0 interfaceC20485N0;
        C10073l c10073l2;
        ArrayList arrayList4;
        int size5;
        int i38;
        int i39;
        int iMo1339d;
        int i40;
        int i41;
        int size6;
        int i42;
        ArrayList arrayList5;
        int size7;
        int i43;
        Object obj;
        C7549l c7549l3;
        ?? arrayList6;
        int size8;
        int i44;
        Object obj2;
        ArrayList arrayList7;
        int size9;
        int i45;
        ?? r10;
        Object obj3;
        ?? r11;
        Object obj4;
        float f11;
        int iM14389s;
        Object obj5;
        Object obj6;
        int i46;
        Object obj7;
        float f12;
        C7549l c7549l4;
        int i47;
        int i48;
        int i49;
        float fM29859g;
        boolean z12;
        C7522J c7522j;
        C7541d c7541d;
        InterfaceC20485N0 interfaceC20485N1;
        C7311X c7311x2;
        int iMo1339d2;
        int[] iArr;
        int i50;
        int[] iArr2;
        C5584e.j jVar;
        int[] iArr3;
        int i51;
        int iIntValue;
        int i52;
        long j13;
        int i53;
        ArrayList arrayList8;
        ArrayList arrayList9;
        int i54;
        int iIntValue2;
        ArrayList arrayList10;
        ArrayList arrayList11;
        int i55;
        boolean z13;
        int i56;
        boolean z14;
        C7521I c7521i = this;
        C7541d c7541d2 = c7521i.f25505a;
        c7541d2.f25565E.getValue();
        EnumC4150D0 enumC4150D1 = EnumC4150D0.Vertical;
        EnumC4150D0 enumC4150D2 = c7521i.f25506b;
        boolean z15 = enumC4150D2 == enumC4150D1;
        C23116x.m29405c(j10, z15 ? enumC4150D1 : EnumC4150D0.Horizontal);
        C5559T0 c5559t0 = c7521i.f25507c;
        InterfaceC20485N0 interfaceC20485N2 = c7311x.f24765b;
        int iMo6324x0 = z15 ? interfaceC20485N2.mo6324x0(c5559t0.mo8155c(interfaceC20485N2.getLayoutDirection())) : interfaceC20485N2.mo6324x0(C5550O0.m8146d(c5559t0, interfaceC20485N2.getLayoutDirection()));
        int iMo6324x1 = z15 ? interfaceC20485N2.mo6324x0(c5559t0.mo8154b(interfaceC20485N2.getLayoutDirection())) : interfaceC20485N2.mo6324x0(C5550O0.m8145c(c5559t0, interfaceC20485N2.getLayoutDirection()));
        int iMo6324x2 = interfaceC20485N2.mo6324x0(c5559t0.f18912c);
        int iMo6324x3 = interfaceC20485N2.mo6324x0(c5559t0.f18914e) + iMo6324x2;
        int i57 = iMo6324x0 + iMo6324x1;
        int i58 = z15 ? iMo6324x3 : i57;
        if (z15) {
            iMo6324x1 = iMo6324x2;
        } else if (!z15) {
            iMo6324x1 = iMo6324x0;
        }
        int i59 = i58 - iMo6324x1;
        boolean z16 = z15;
        long jM6467i = C4288b.m6467i(-i57, -iMo6324x3, j10);
        c7541d2.f25586q = c7311x;
        int iMo6324x4 = interfaceC20485N2.mo6324x0(c7521i.f25508d);
        int iM6452g = z16 ? C4287a.m6452g(j10) - iMo6324x3 : C4287a.m6453h(j10) - i57;
        long j14 = jM6467i;
        long j15 = (((long) iMo6324x0) << 32) | (((long) iMo6324x2) & 4294967295L);
        int iMo8333a = c7521i.f25509e.mo8333a(c7311x, iM6452g);
        int i60 = iMo8333a < 0 ? 0 : iMo8333a;
        long j16 = j15;
        c7541d2.f25562B = C4288b.m6460b(enumC4150D2 == enumC4150D1 ? C4287a.m6453h(j14) : i60, enumC4150D2 != enumC4150D1 ? C4287a.m6452g(j14) : i60, 5);
        C7518F c7518f = (C7518F) c7521i.f25510f.invoke();
        InterfaceC4554o.a aVar = c7521i.f25514j;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            int iM9983l = c7541d2.m9983l();
            C7525M c7525m = c7541d2.f25573d;
            int i61 = i60;
            int iM2536j = C1477b.m2536j(iM9983l, c7518f, c7525m.f25542e);
            if (iM9983l != iM2536j) {
                c7525m.f25539b.mo31949f(iM2536j);
                c7525m.f25543f.m9776d(iM9983l);
            }
            c7541d2.m9983l();
            float fM9984m = c7541d2.m9984m();
            c7541d2.mo9986o();
            aVar.getClass();
            float f13 = 0;
            int i62 = i61 + iMo6324x4;
            int iM29134b = C22829a.m29134b(f13 - (i62 * fM9984m));
            Unit unit = Unit.f64582a;
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            List<Integer> listM9795a = C7346q.m9795a(c7518f, c7541d2.f25563C, c7541d2.f25593x);
            C1175B c1175b = C1217l.f3654a;
            float f14 = f13;
            C1175B c1175b2 = new C1175B();
            int iIntValue3 = c7521i.f25511g.invoke().intValue();
            if (iMo6324x1 < 0) {
                C4907d.m7139a("negative beforeContentPadding");
            }
            if (i59 < 0) {
                C4907d.m7139a("negative afterContentPadding");
            }
            int i63 = iM6452g;
            int i64 = i62 < 0 ? 0 : i62;
            List<Integer> list5 = listM9795a;
            int i65 = c7521i.f25513i;
            int i66 = i65 > iIntValue3 ? iIntValue3 : i65;
            EnumC4150D0 enumC4150D3 = c7521i.f25506b;
            EnumC4150D0 enumC4150D4 = enumC4150D3;
            long jM6460b = C4288b.m6460b(enumC4150D3 == enumC4150D1 ? C4287a.m6453h(j14) : i61, enumC4150D3 != enumC4150D1 ? C4287a.m6452g(j14) : i61, 5);
            List list6 = C10085x.f36819a;
            C10086y c10086y = C10086y.f36820a;
            long j17 = jM6460b;
            InterfaceC4554o.a aVar2 = c7521i.f25514j;
            InterfaceC4052G interfaceC4052G = c7521i.f25515k;
            if (iIntValue3 <= 0) {
                c7522j = new C7522J(i61, iMo6324x4, i59, enumC4150D4, -iMo6324x1, i63 + i59, i66, aVar2, interfaceC20485N2.mo9770G0(C4288b.m6465g(C4287a.m6455j(j14) + i57, j10), C4288b.m6464f(C4287a.m6454i(j14) + iMo6324x3, j10), c10086y, new C2083V0(3)), interfaceC4052G, c7311x, j17);
                c7311x2 = c7311x;
                c7541d = c7541d2;
                interfaceC20485N1 = interfaceC20485N2;
            } else {
                C7541d c7541d3 = c7541d2;
                InterfaceC20485N0 interfaceC20485N3 = interfaceC20485N2;
                int i67 = iMo6324x4;
                int i68 = i66;
                while (iM2536j > 0 && iM29134b > 0) {
                    iM2536j--;
                    iM29134b -= i64;
                }
                int i69 = iM29134b * (-1);
                if (iM2536j >= iIntValue3) {
                    iM2536j = iIntValue3 - 1;
                    i69 = 0;
                }
                boolean z17 = true;
                C10073l c10073l3 = new C10073l();
                int i70 = i69;
                int i71 = -iMo6324x1;
                int i72 = i71 + (i67 < 0 ? i67 : 0);
                int i73 = iIntValue3;
                int i74 = i70 + i72;
                int i75 = i64;
                int iMax4 = 0;
                while (true) {
                    bVar = c7521i.f25512h;
                    if (i74 >= 0 || iM2536j <= 0) {
                        break;
                    }
                    int i76 = iM2536j - 1;
                    int i77 = i67;
                    int i78 = i68;
                    EnumC4150D0 enumC4150D5 = enumC4150D4;
                    long j18 = j17;
                    int i79 = i62;
                    long j19 = j16;
                    int i80 = i61;
                    C7549l c7549lM9974a = C7520H.m9974a(c7311x, i76, j18, c7518f, j19, enumC4150D5, bVar, interfaceC20485N3.getLayoutDirection(), i80, c1175b2);
                    j17 = j18;
                    c10073l3.add(0, c7549lM9974a);
                    iMax4 = Math.max(iMax4, c7549lM9974a.f25664i);
                    i74 += i75;
                    i73 = i73;
                    iM2536j = i76;
                    enumC4150D4 = enumC4150D5;
                    i61 = i80;
                    f14 = f14;
                    interfaceC20485N3 = interfaceC20485N3;
                    c7541d3 = c7541d3;
                    iMo6324x1 = iMo6324x1;
                    i67 = i77;
                    list5 = list5;
                    i68 = i78;
                    c7521i = this;
                    j16 = j19;
                    i62 = i79;
                    j14 = j14;
                    c7518f = c7518f;
                    c10086y = c10086y;
                }
                C7541d c7541d4 = c7541d3;
                int i81 = i67;
                C10086y c10086y2 = c10086y;
                C7518F c7518f2 = c7518f;
                int i82 = i68;
                C4276e.b bVar2 = bVar;
                int i83 = iMo6324x1;
                long j20 = j14;
                int i84 = i61;
                List<Integer> list7 = list5;
                int i85 = i73;
                int i86 = i62;
                float f15 = f14;
                long j21 = j16;
                EnumC4150D0 enumC4150D6 = enumC4150D4;
                InterfaceC20485N0 interfaceC20485N4 = interfaceC20485N3;
                if (i74 < i72) {
                    i74 = i72;
                }
                int i87 = i74 - i72;
                int i88 = i63 + i59;
                int i89 = i88 < 0 ? 0 : i88;
                int i90 = i72;
                int i91 = -i87;
                int i92 = iM2536j;
                boolean z18 = false;
                int i93 = 0;
                while (i93 < c10073l3.f36811c) {
                    if (i91 >= i89) {
                        c10073l3.mo1340e(i93);
                        Unit unit2 = Unit.f64582a;
                        i56 = i93;
                        z14 = true;
                    } else {
                        i92++;
                        i91 += i75;
                        i56 = i93 + 1;
                        z14 = z18;
                    }
                    z18 = z14;
                    i93 = i56;
                }
                int i94 = i87;
                int iMax5 = iMax4;
                int i95 = i92;
                boolean z19 = z18;
                int i96 = i91;
                int i97 = iM2536j;
                while (i95 < i85 && (i96 < i89 || i96 <= 0 || c10073l3.isEmpty())) {
                    int i98 = i85;
                    int i99 = i89;
                    C1175B c1175b3 = c1175b2;
                    boolean z20 = z19;
                    int i100 = i90;
                    int i101 = iMax5;
                    int i102 = i95;
                    long j22 = j17;
                    C7549l c7549lM9974a2 = C7520H.m9974a(c7311x, i102, j22, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b3);
                    int i103 = i98 - 1;
                    i96 += i102 == i103 ? i84 : i75;
                    if (i96 > i100 || i102 == i103) {
                        iMax5 = Math.max(i101, c7549lM9974a2.f25664i);
                        c10073l3.addLast(c7549lM9974a2);
                        z13 = z20;
                    } else {
                        i94 -= i75;
                        Unit unit3 = Unit.f64582a;
                        i97 = i102 + 1;
                        iMax5 = i101;
                        z13 = true;
                    }
                    j17 = j22;
                    c1175b2 = c1175b3;
                    i90 = i100;
                    i89 = i99;
                    i95 = i102 + 1;
                    z19 = z13;
                    i85 = i98;
                }
                if (i96 < i63) {
                    int i104 = i63 - i96;
                    int i105 = i96 + i104;
                    int i106 = i94 - i104;
                    int i107 = i83;
                    while (i106 < i107 && i97 > 0) {
                        int i108 = i97 - 1;
                        int i109 = i107;
                        C7549l c7549lM9974a3 = C7520H.m9974a(c7311x, i108, j17, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2);
                        c10073l3.add(0, c7549lM9974a3);
                        iMax5 = Math.max(iMax5, c7549lM9974a3.f25664i);
                        i97 = i108;
                        i107 = i109;
                        i106 += i75;
                        i95 = i95;
                        i105 = i105;
                    }
                    int i110 = i106;
                    i10 = i107;
                    int i111 = i105;
                    i11 = i95;
                    if (i110 < 0) {
                        i12 = i111 + i110;
                        i13 = 0;
                    } else {
                        i12 = i111;
                        i13 = i110;
                    }
                } else {
                    int i112 = i96;
                    i10 = i83;
                    i11 = i95;
                    i12 = i112;
                    i13 = i94;
                }
                if (i13 < 0) {
                    C4907d.m7139a("invalid currentFirstPageScrollOffset");
                }
                int i113 = -i13;
                C7549l c7549l5 = (C7549l) c10073l3.first();
                int i114 = iMax5;
                int i115 = i81;
                int i116 = i12;
                if (i10 > 0 || i115 < 0) {
                    int iMo1339d3 = c10073l3.mo1339d();
                    j11 = j17;
                    int i117 = 0;
                    while (true) {
                        if (i117 < iMo1339d3 && i13 != 0) {
                            i14 = i75;
                            if (i14 > i13) {
                                break;
                            }
                            int i118 = iMo1339d3;
                            if (i117 == C10076o.m14389s(c10073l3)) {
                                break;
                            }
                            i13 -= i14;
                            i117++;
                            c7549l5 = (C7549l) c10073l3.get(i117);
                            i75 = i14;
                            iMo1339d3 = i118;
                        }
                    }
                    c7549l = c7549l5;
                    int i119 = i13;
                    iMax = Math.max(0, i97 - i82);
                    i15 = i97 - 1;
                    if (iMax <= i15) {
                        arrayList10 = null;
                        while (true) {
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                            }
                            i19 = i11;
                            arrayList11 = arrayList10;
                            i17 = i113;
                            i16 = i14;
                            i18 = i115;
                            c10073l = c10073l3;
                            i20 = i82;
                            c7549l2 = c7549l;
                            int i120 = i63;
                            i22 = iMax;
                            i55 = i15;
                            j12 = j11;
                            i21 = i120;
                            arrayList11.add(C7520H.m9974a(c7311x, i55, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                            if (i55 != i22) {
                                break;
                            }
                            int i121 = i55 - 1;
                            i82 = i20;
                            iMax = i22;
                            i113 = i17;
                            i63 = i21;
                            i115 = i18;
                            j11 = j12;
                            arrayList10 = arrayList11;
                            i11 = i19;
                            i14 = i16;
                            i15 = i121;
                            c7549l = c7549l2;
                            c10073l3 = c10073l;
                        }
                        arrayList = arrayList11;
                    } else {
                        i16 = i14;
                        i17 = i113;
                        i18 = i115;
                        c10073l = c10073l3;
                        i19 = i11;
                        j12 = j11;
                        i20 = i82;
                        c7549l2 = c7549l;
                        i21 = i63;
                        i22 = iMax;
                        arrayList = null;
                    }
                    List<Integer> list8 = list7;
                    size = list8.size();
                    i23 = 0;
                    while (i23 < size) {
                        int i122 = size;
                        iIntValue2 = list7.get(i23).intValue();
                        if (iIntValue2 >= i22) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            ArrayList arrayList12 = arrayList;
                            arrayList12.add(C7520H.m9974a(c7311x, iIntValue2, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                            arrayList = arrayList12;
                        }
                        i23++;
                        size = i122;
                        i22 = i22;
                    }
                    if (arrayList == null) {
                        list = list6;
                    } else {
                        list = arrayList;
                    }
                    list2 = list;
                    iMax2 = i114;
                    i24 = 0;
                    for (size2 = list2.size(); i24 < size2; size2 = size2) {
                        iMax2 = Math.max(iMax2, ((C7549l) list.get(i24)).f25664i);
                        i24++;
                    }
                    int i123 = ((C7549l) c10073l.last()).f25656a;
                    iMin = Math.min(i20, (i85 - i123) - 1) + i123;
                    i25 = i123 + 1;
                    if (i25 <= iMin) {
                        arrayList8 = null;
                        while (true) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            i27 = i20;
                            arrayList9 = arrayList8;
                            list3 = list;
                            i28 = iMin;
                            i26 = iMax2;
                            i54 = i25;
                            arrayList9.add(C7520H.m9974a(c7311x, i54, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                            if (i54 != i28) {
                                break;
                            }
                            i25 = i54 + 1;
                            iMin = i28;
                            iMax2 = i26;
                            list = list3;
                            arrayList8 = arrayList9;
                            i20 = i27;
                        }
                        arrayList2 = arrayList9;
                    } else {
                        i26 = iMax2;
                        i27 = i20;
                        list3 = list;
                        i28 = iMin;
                        arrayList2 = null;
                    }
                    size3 = list8.size();
                    i29 = 0;
                    while (i29 < size3) {
                        iIntValue = list7.get(i29).intValue();
                        int i124 = i29;
                        if (i28 + 1 <= iIntValue) {
                            i53 = i85;
                            if (iIntValue < i53) {
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                int i125 = i28;
                                List list9 = arrayList2;
                                i28 = i125;
                                size3 = size3;
                                i52 = i53;
                                j13 = j12;
                                list9.add(C7520H.m9974a(c7311x, iIntValue, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                                arrayList2 = list9;
                            } else {
                                i52 = i53;
                            }
                            i29 = i124 + 1;
                            i28 = i28;
                            i85 = i52;
                            size3 = size3;
                            long j23 = j13;
                            i86 = i86;
                            f15 = f15;
                            bVar2 = bVar2;
                            j12 = j23;
                        } else {
                            i52 = i85;
                        }
                        j13 = j12;
                        i29 = i124 + 1;
                        i28 = i28;
                        i85 = i52;
                        size3 = size3;
                        long j24 = j13;
                        i86 = i86;
                        f15 = f15;
                        bVar2 = bVar2;
                        j12 = j24;
                    }
                    f10 = f15;
                    i30 = i85;
                    long j25 = j12;
                    i31 = i86;
                    if (arrayList2 == null) {
                        arrayList2 = list6;
                    }
                    list4 = arrayList2;
                    size4 = list4.size();
                    iMax3 = i26;
                    for (i32 = 0; i32 < size4; i32++) {
                        iMax3 = Math.max(iMax3, ((C7549l) arrayList2.get(i32)).f25664i);
                    }
                    if (!C19981l.m26521c(c7549l2, c10073l.first()) && list3.isEmpty() && arrayList2.isEmpty()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    enumC4150D0 = EnumC4150D0.Vertical;
                    if (enumC4150D6 == enumC4150D0) {
                        i33 = iMax3;
                    } else {
                        i33 = i116;
                    }
                    iM6465g = C4288b.m6465g(i33, j20);
                    if (enumC4150D6 == enumC4150D0) {
                        iMax3 = i116;
                    }
                    iM6464f = C4288b.m6464f(iMax3, j20);
                    if (enumC4150D6 == enumC4150D0) {
                        i34 = iM6464f;
                    } else {
                        i34 = iM6465g;
                    }
                    i35 = i21;
                    if (i116 < Math.min(i34, i35)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11 || i17 == 0) {
                        i36 = i17;
                    } else {
                        StringBuilder sb2 = new StringBuilder("non-zero pagesScrollOffset=");
                        i36 = i17;
                        sb2.append(i36);
                        C4907d.m7141c(sb2.toString());
                    }
                    i37 = i36;
                    arrayList3 = new ArrayList(arrayList2.size() + list3.size() + c10073l.mo1339d());
                    if (z11) {
                        if (list3.isEmpty() || !arrayList2.isEmpty()) {
                            C4907d.m7139a("No extra pages");
                        }
                        iMo1339d2 = c10073l.mo1339d();
                        iArr = new int[iMo1339d2];
                        arrayList4 = arrayList3;
                        for (i50 = 0; i50 < iMo1339d2; i50++) {
                            iArr[i50] = i84;
                        }
                        iArr2 = new int[iMo1339d2];
                        int i126 = i18;
                        interfaceC20485N0 = interfaceC20485N4;
                        i18 = i126;
                        jVar = new C5584e.j(interfaceC20485N4.mo6322q1(i126), false, null);
                        if (enumC4150D6 == EnumC4150D0.Vertical) {
                            jVar.mo8188b(c7311x, i34, iArr, iArr2);
                            iArr3 = iArr2;
                        } else {
                            iArr3 = iArr2;
                            jVar.mo8187c(c7311x, i34, iArr, EnumC4300n.Ltr, iArr3);
                        }
                        C23535f c23535fM14360T = C10075n.m14360T(iArr3);
                        int i127 = c23535fM14360T.f78732a;
                        int i128 = c23535fM14360T.f78733b;
                        i51 = c23535fM14360T.f78734c;
                        if ((i51 <= 0 && i127 <= i128) || (i51 < 0 && i128 <= i127)) {
                            while (true) {
                                int i129 = iArr3[i127];
                                c10073l2 = c10073l;
                                int i130 = i51;
                                C7549l c7549l6 = (C7549l) c10073l2.get(i127);
                                c7549l6.m9999c(i129, iM6465g, iM6464f);
                                arrayList4.add(c7549l6);
                                if (i127 == i128) {
                                    break;
                                }
                                i127 += i130;
                                c10073l = c10073l2;
                                i51 = i130;
                            }
                        }
                    } else {
                        interfaceC20485N0 = interfaceC20485N4;
                        enumC4150D6 = enumC4150D6;
                        c10073l2 = c10073l;
                        arrayList4 = arrayList3;
                        size5 = list2.size();
                        i38 = i37;
                        for (i39 = 0; i39 < size5; i39++) {
                            C7549l c7549l7 = (C7549l) list3.get(i39);
                            i38 -= i31;
                            c7549l7.m9999c(i38, iM6465g, iM6464f);
                            arrayList4.add(c7549l7);
                        }
                        iMo1339d = c10073l2.mo1339d();
                        i40 = i37;
                        for (i41 = 0; i41 < iMo1339d; i41++) {
                            C7549l c7549l8 = (C7549l) c10073l2.get(i41);
                            c7549l8.m9999c(i40, iM6465g, iM6464f);
                            arrayList4.add(c7549l8);
                            i40 += i31;
                        }
                        size6 = list4.size();
                        for (i42 = 0; i42 < size6; i42++) {
                            C7549l c7549l9 = (C7549l) arrayList2.get(i42);
                            c7549l9.m9999c(i40, iM6465g, iM6464f);
                            arrayList4.add(c7549l9);
                            i40 += i31;
                        }
                    }
                    if (z10) {
                        arrayList5 = arrayList4;
                    } else {
                        arrayList5 = new ArrayList(arrayList4.size());
                        size7 = arrayList4.size();
                        i43 = 0;
                        while (i43 < size7) {
                            obj = arrayList4.get(i43);
                            int i131 = size7;
                            c7549l3 = (C7549l) obj;
                            int i132 = i43;
                            List list10 = list3;
                            if (c7549l3.f25656a >= ((C7549l) c10073l2.first()).f25656a) {
                                if (c7549l3.f25656a <= ((C7549l) c10073l2.last()).f25656a) {
                                    arrayList5.add(obj);
                                }
                            }
                            i43 = i132 + 1;
                            size7 = i131;
                            list3 = list10;
                        }
                    }
                    if (list3.isEmpty()) {
                        arrayList6 = list6;
                    } else {
                        arrayList6 = new ArrayList(arrayList4.size());
                        size8 = arrayList4.size();
                        i44 = 0;
                        while (i44 < size8) {
                            obj2 = arrayList4.get(i44);
                            int i133 = size8;
                            int i134 = i44;
                            if (((C7549l) obj2).f25656a < ((C7549l) c10073l2.first()).f25656a) {
                                arrayList6.add(obj2);
                            }
                            i44 = i134 + 1;
                            size8 = i133;
                        }
                    }
                    r11 = arrayList6;
                    if (!arrayList2.isEmpty()) {
                        arrayList7 = new ArrayList(arrayList4.size());
                        size9 = arrayList4.size();
                        i45 = 0;
                        r10 = arrayList6;
                        while (i45 < size9) {
                            obj3 = arrayList4.get(i45);
                            ?? r23 = r10;
                            int i135 = size9;
                            if (((C7549l) obj3).f25656a > ((C7549l) c10073l2.last()).f25656a) {
                                arrayList7.add(obj3);
                            }
                            i45++;
                            r10 = r23;
                            size9 = i135;
                        }
                        list6 = arrayList7;
                        r11 = r10;
                    }
                    ?? r24 = r11;
                    if (arrayList5.isEmpty()) {
                        obj5 = null;
                    } else {
                        obj4 = arrayList5.get(0);
                        int i136 = ((C7549l) obj4).f25666k;
                        aVar2.getClass();
                        f11 = -Math.abs(i136 - f10);
                        iM14389s = C10076o.m14389s(arrayList5);
                        if (1 <= iM14389s) {
                            obj6 = obj4;
                            i46 = 1;
                            while (true) {
                                obj7 = arrayList5.get(i46);
                                f12 = -Math.abs(((C7549l) obj7).f25666k - f10);
                                if (Float.compare(f11, f12) < 0) {
                                    obj6 = obj7;
                                    f11 = f12;
                                }
                                z17 = true;
                                if (i46 != iM14389s) {
                                    break;
                                }
                                i46++;
                            }
                            obj5 = obj6;
                        } else {
                            z17 = true;
                            obj5 = obj4;
                        }
                    }
                    c7549l4 = (C7549l) obj5;
                    aVar2.getClass();
                    if (c7549l4 != null) {
                        i47 = c7549l4.f25666k;
                    } else {
                        i47 = 0;
                    }
                    i48 = i16;
                    if (i48 == 0) {
                        fM29859g = 0.0f;
                        i49 = 0;
                    } else {
                        i49 = 0;
                        fM29859g = C23539j.m29859g((0 - i47) / i48, -0.5f, 0.5f);
                    }
                    InterfaceC20510b0 interfaceC20510b0Mo9770G0 = interfaceC20485N0.mo9770G0(C4288b.m6465g(iM6465g + i57, j10), C4288b.m6464f(iM6464f + iMo6324x3, j10), c10086y2, new C7519G(c7541d4.f25564D, i49, arrayList4));
                    if (i19 >= i30 || i116 > i35) {
                        z12 = z17;
                    } else {
                        z12 = false;
                    }
                    c7541d = c7541d4;
                    interfaceC20485N1 = interfaceC20485N0;
                    c7522j = new C7522J(arrayList5, i84, i18, i59, enumC4150D6, i71, i88, i27, c7549l2, c7549l4, fM29859g, i119, z12, aVar2, interfaceC20510b0Mo9770G0, z19, r24, list6, interfaceC4052G, c7311x, j25);
                    c7311x2 = c7311x;
                } else {
                    j11 = j17;
                }
                i14 = i75;
                c7549l = c7549l5;
                int i1110 = i13;
                iMax = Math.max(0, i97 - i82);
                i15 = i97 - 1;
                if (iMax <= i15) {
                    arrayList10 = null;
                    while (true) {
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                        }
                        i19 = i11;
                        arrayList11 = arrayList10;
                        i17 = i113;
                        i16 = i14;
                        i18 = i115;
                        c10073l = c10073l3;
                        i20 = i82;
                        c7549l2 = c7549l;
                        int i1210 = i63;
                        i22 = iMax;
                        i55 = i15;
                        j12 = j11;
                        i21 = i1210;
                        arrayList11.add(C7520H.m9974a(c7311x, i55, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                        if (i55 != i22) {
                            break;
                            break;
                        }
                        int i1211 = i55 - 1;
                        i82 = i20;
                        iMax = i22;
                        i113 = i17;
                        i63 = i21;
                        i115 = i18;
                        j11 = j12;
                        arrayList10 = arrayList11;
                        i11 = i19;
                        i14 = i16;
                        i15 = i1211;
                        c7549l = c7549l2;
                        c10073l3 = c10073l;
                    }
                    arrayList = arrayList11;
                } else {
                    i16 = i14;
                    i17 = i113;
                    i18 = i115;
                    c10073l = c10073l3;
                    i19 = i11;
                    j12 = j11;
                    i20 = i82;
                    c7549l2 = c7549l;
                    i21 = i63;
                    i22 = iMax;
                    arrayList = null;
                }
                List<Integer> list11 = list7;
                size = list11.size();
                i23 = 0;
                while (i23 < size) {
                    int i1212 = size;
                    iIntValue2 = list7.get(i23).intValue();
                    if (iIntValue2 >= i22) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        ArrayList arrayList13 = arrayList;
                        arrayList13.add(C7520H.m9974a(c7311x, iIntValue2, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                        arrayList = arrayList13;
                    }
                    i23++;
                    size = i1212;
                    i22 = i22;
                }
                if (arrayList == null) {
                    list = list6;
                } else {
                    list = arrayList;
                }
                list2 = list;
                iMax2 = i114;
                i24 = 0;
                while (i24 < size2) {
                    iMax2 = Math.max(iMax2, ((C7549l) list.get(i24)).f25664i);
                    i24++;
                }
                int i1213 = ((C7549l) c10073l.last()).f25656a;
                iMin = Math.min(i20, (i85 - i1213) - 1) + i1213;
                i25 = i1213 + 1;
                if (i25 <= iMin) {
                    arrayList8 = null;
                    while (true) {
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                        }
                        i27 = i20;
                        arrayList9 = arrayList8;
                        list3 = list;
                        i28 = iMin;
                        i26 = iMax2;
                        i54 = i25;
                        arrayList9.add(C7520H.m9974a(c7311x, i54, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                        if (i54 != i28) {
                            break;
                            break;
                        }
                        i25 = i54 + 1;
                        iMin = i28;
                        iMax2 = i26;
                        list = list3;
                        arrayList8 = arrayList9;
                        i20 = i27;
                    }
                    arrayList2 = arrayList9;
                } else {
                    i26 = iMax2;
                    i27 = i20;
                    list3 = list;
                    i28 = iMin;
                    arrayList2 = null;
                }
                size3 = list11.size();
                i29 = 0;
                while (i29 < size3) {
                    iIntValue = list7.get(i29).intValue();
                    int i1214 = i29;
                    if (i28 + 1 <= iIntValue) {
                        i53 = i85;
                        if (iIntValue < i53) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            int i1215 = i28;
                            List list12 = arrayList2;
                            i28 = i1215;
                            size3 = size3;
                            i52 = i53;
                            j13 = j12;
                            list12.add(C7520H.m9974a(c7311x, iIntValue, j12, c7518f2, j21, enumC4150D6, bVar2, interfaceC20485N4.getLayoutDirection(), i84, c1175b2));
                            arrayList2 = list12;
                        } else {
                            i52 = i53;
                        }
                        i29 = i1214 + 1;
                        i28 = i28;
                        i85 = i52;
                        size3 = size3;
                        long j26 = j13;
                        i86 = i86;
                        f15 = f15;
                        bVar2 = bVar2;
                        j12 = j26;
                    } else {
                        i52 = i85;
                    }
                    j13 = j12;
                    i29 = i1214 + 1;
                    i28 = i28;
                    i85 = i52;
                    size3 = size3;
                    long j27 = j13;
                    i86 = i86;
                    f15 = f15;
                    bVar2 = bVar2;
                    j12 = j27;
                }
                f10 = f15;
                i30 = i85;
                long j28 = j12;
                i31 = i86;
                if (arrayList2 == null) {
                    arrayList2 = list6;
                }
                list4 = arrayList2;
                size4 = list4.size();
                iMax3 = i26;
                while (i32 < size4) {
                    iMax3 = Math.max(iMax3, ((C7549l) arrayList2.get(i32)).f25664i);
                }
                if (!C19981l.m26521c(c7549l2, c10073l.first())) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                enumC4150D0 = EnumC4150D0.Vertical;
                if (enumC4150D6 == enumC4150D0) {
                    i33 = iMax3;
                } else {
                    i33 = i116;
                }
                iM6465g = C4288b.m6465g(i33, j20);
                if (enumC4150D6 == enumC4150D0) {
                    iMax3 = i116;
                }
                iM6464f = C4288b.m6464f(iMax3, j20);
                if (enumC4150D6 == enumC4150D0) {
                    i34 = iM6464f;
                } else {
                    i34 = iM6465g;
                }
                i35 = i21;
                if (i116 < Math.min(i34, i35)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    i36 = i17;
                } else {
                    i36 = i17;
                }
                i37 = i36;
                arrayList3 = new ArrayList(arrayList2.size() + list3.size() + c10073l.mo1339d());
                if (z11) {
                    if (list3.isEmpty()) {
                        C4907d.m7139a("No extra pages");
                    } else {
                        C4907d.m7139a("No extra pages");
                    }
                    iMo1339d2 = c10073l.mo1339d();
                    iArr = new int[iMo1339d2];
                    arrayList4 = arrayList3;
                    while (i50 < iMo1339d2) {
                        iArr[i50] = i84;
                    }
                    iArr2 = new int[iMo1339d2];
                    int i1216 = i18;
                    interfaceC20485N0 = interfaceC20485N4;
                    i18 = i1216;
                    jVar = new C5584e.j(interfaceC20485N4.mo6322q1(i1216), false, null);
                    if (enumC4150D6 == EnumC4150D0.Vertical) {
                        jVar.mo8188b(c7311x, i34, iArr, iArr2);
                        iArr3 = iArr2;
                    } else {
                        iArr3 = iArr2;
                        jVar.mo8187c(c7311x, i34, iArr, EnumC4300n.Ltr, iArr3);
                    }
                    C23535f c23535fM14360T2 = C10075n.m14360T(iArr3);
                    int i1217 = c23535fM14360T2.f78732a;
                    int i1218 = c23535fM14360T2.f78733b;
                    i51 = c23535fM14360T2.f78734c;
                    c10073l2 = i51 <= 0 ? c10073l : c10073l;
                } else {
                    interfaceC20485N0 = interfaceC20485N4;
                    enumC4150D6 = enumC4150D6;
                    c10073l2 = c10073l;
                    arrayList4 = arrayList3;
                    size5 = list2.size();
                    i38 = i37;
                    while (i39 < size5) {
                        C7549l c7549l10 = (C7549l) list3.get(i39);
                        i38 -= i31;
                        c7549l10.m9999c(i38, iM6465g, iM6464f);
                        arrayList4.add(c7549l10);
                    }
                    iMo1339d = c10073l2.mo1339d();
                    i40 = i37;
                    while (i41 < iMo1339d) {
                        C7549l c7549l11 = (C7549l) c10073l2.get(i41);
                        c7549l11.m9999c(i40, iM6465g, iM6464f);
                        arrayList4.add(c7549l11);
                        i40 += i31;
                    }
                    size6 = list4.size();
                    while (i42 < size6) {
                        C7549l c7549l12 = (C7549l) arrayList2.get(i42);
                        c7549l12.m9999c(i40, iM6465g, iM6464f);
                        arrayList4.add(c7549l12);
                        i40 += i31;
                    }
                }
                if (z10) {
                    arrayList5 = arrayList4;
                } else {
                    arrayList5 = new ArrayList(arrayList4.size());
                    size7 = arrayList4.size();
                    i43 = 0;
                    while (i43 < size7) {
                        obj = arrayList4.get(i43);
                        int i137 = size7;
                        c7549l3 = (C7549l) obj;
                        int i138 = i43;
                        List list13 = list3;
                        if (c7549l3.f25656a >= ((C7549l) c10073l2.first()).f25656a) {
                            if (c7549l3.f25656a <= ((C7549l) c10073l2.last()).f25656a) {
                                arrayList5.add(obj);
                            }
                        }
                        i43 = i138 + 1;
                        size7 = i137;
                        list3 = list13;
                    }
                }
                if (list3.isEmpty()) {
                    arrayList6 = list6;
                } else {
                    arrayList6 = new ArrayList(arrayList4.size());
                    size8 = arrayList4.size();
                    i44 = 0;
                    while (i44 < size8) {
                        obj2 = arrayList4.get(i44);
                        int i139 = size8;
                        int i1310 = i44;
                        if (((C7549l) obj2).f25656a < ((C7549l) c10073l2.first()).f25656a) {
                            arrayList6.add(obj2);
                        }
                        i44 = i1310 + 1;
                        size8 = i139;
                    }
                }
                r11 = arrayList6;
                if (!arrayList2.isEmpty()) {
                    arrayList7 = new ArrayList(arrayList4.size());
                    size9 = arrayList4.size();
                    i45 = 0;
                    r10 = arrayList6;
                    while (i45 < size9) {
                        obj3 = arrayList4.get(i45);
                        ?? r25 = r10;
                        int i1311 = size9;
                        if (((C7549l) obj3).f25656a > ((C7549l) c10073l2.last()).f25656a) {
                            arrayList7.add(obj3);
                        }
                        i45++;
                        r10 = r25;
                        size9 = i1311;
                    }
                    list6 = arrayList7;
                    r11 = r10;
                }
                ?? r26 = r11;
                if (arrayList5.isEmpty()) {
                    obj5 = null;
                } else {
                    obj4 = arrayList5.get(0);
                    int i1312 = ((C7549l) obj4).f25666k;
                    aVar2.getClass();
                    f11 = -Math.abs(i1312 - f10);
                    iM14389s = C10076o.m14389s(arrayList5);
                    if (1 <= iM14389s) {
                        obj6 = obj4;
                        i46 = 1;
                        while (true) {
                            obj7 = arrayList5.get(i46);
                            f12 = -Math.abs(((C7549l) obj7).f25666k - f10);
                            if (Float.compare(f11, f12) < 0) {
                                obj6 = obj7;
                                f11 = f12;
                            }
                            z17 = true;
                            if (i46 != iM14389s) {
                                break;
                                break;
                            }
                            i46++;
                        }
                        obj5 = obj6;
                    } else {
                        z17 = true;
                        obj5 = obj4;
                    }
                }
                c7549l4 = (C7549l) obj5;
                aVar2.getClass();
                if (c7549l4 != null) {
                    i47 = c7549l4.f25666k;
                } else {
                    i47 = 0;
                }
                i48 = i16;
                if (i48 == 0) {
                    fM29859g = 0.0f;
                    i49 = 0;
                } else {
                    i49 = 0;
                    fM29859g = C23539j.m29859g((0 - i47) / i48, -0.5f, 0.5f);
                }
                InterfaceC20510b0 interfaceC20510b0Mo9770G1 = interfaceC20485N0.mo9770G0(C4288b.m6465g(iM6465g + i57, j10), C4288b.m6464f(iM6464f + iMo6324x3, j10), c10086y2, new C7519G(c7541d4.f25564D, i49, arrayList4));
                if (i19 >= i30) {
                    z12 = z17;
                } else {
                    z12 = z17;
                }
                c7541d = c7541d4;
                interfaceC20485N1 = interfaceC20485N0;
                c7522j = new C7522J(arrayList5, i84, i18, i59, enumC4150D6, i71, i88, i27, c7549l2, c7549l4, fM29859g, i1110, z12, aVar2, interfaceC20510b0Mo9770G1, z19, r26, list6, interfaceC4052G, c7311x, j28);
                c7311x2 = c7311x;
            }
            C7541d c7541d5 = c7541d;
            c7541d5.m9980h(c7522j, interfaceC20485N1.mo9773k0(), false);
            C7554q c7554q = c7541d5.f25592w;
            ?? r12 = c7522j.f25516a;
            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
            try {
                if (c7554q.m9781a() && !((Collection) r12).isEmpty()) {
                    int index = ((InterfaceC7550m) C10083v.m14446b0(r12)).getIndex();
                    int index2 = ((InterfaceC7550m) C10083v.m14456l0(r12)).getIndex();
                    for (int i140 = c7554q.f24806c; i140 < index; i140++) {
                        c7311x2.m9771b(i140);
                    }
                    int i141 = index2 + 1;
                    int i142 = c7554q.f24807d;
                    if (i141 <= i142) {
                        while (true) {
                            c7311x2.m9771b(i141);
                            if (i141 == i142) {
                                break;
                            }
                            i141++;
                        }
                    }
                }
                Unit unit4 = Unit.f64582a;
                return c7522j;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }
}
