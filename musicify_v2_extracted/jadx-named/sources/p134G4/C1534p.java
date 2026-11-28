package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0534l;
import p069D3.C0779g;
import p069D3.C0782j;
import p112F3.C1255m;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25733l;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1534p implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final C1510F f4931a;

    /* JADX INFO: renamed from: b */
    public String f4932b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8183M f4933c;

    /* JADX INFO: renamed from: d */
    public a f4934d;

    /* JADX INFO: renamed from: e */
    public boolean f4935e;

    /* JADX INFO: renamed from: l */
    public long f4942l;

    /* JADX INFO: renamed from: f */
    public final boolean[] f4936f = new boolean[3];

    /* JADX INFO: renamed from: g */
    public final C1540v f4937g = new C1540v(32);

    /* JADX INFO: renamed from: h */
    public final C1540v f4938h = new C1540v(33);

    /* JADX INFO: renamed from: i */
    public final C1540v f4939i = new C1540v(34);

    /* JADX INFO: renamed from: j */
    public final C1540v f4940j = new C1540v(39);

    /* JADX INFO: renamed from: k */
    public final C1540v f4941k = new C1540v(40);

    /* JADX INFO: renamed from: m */
    public long f4943m = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: n */
    public final C0497K f4944n = new C0497K();

    /* JADX INFO: renamed from: G4.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8183M f4945a;

        /* JADX INFO: renamed from: b */
        public long f4946b;

        /* JADX INFO: renamed from: c */
        public boolean f4947c;

        /* JADX INFO: renamed from: d */
        public int f4948d;

        /* JADX INFO: renamed from: e */
        public long f4949e;

        /* JADX INFO: renamed from: f */
        public boolean f4950f;

        /* JADX INFO: renamed from: g */
        public boolean f4951g;

        /* JADX INFO: renamed from: h */
        public boolean f4952h;

        /* JADX INFO: renamed from: i */
        public boolean f4953i;

        /* JADX INFO: renamed from: j */
        public boolean f4954j;

        /* JADX INFO: renamed from: k */
        public long f4955k;

        /* JADX INFO: renamed from: l */
        public long f4956l;

        /* JADX INFO: renamed from: m */
        public boolean f4957m;

        public a(InterfaceC8183M interfaceC8183M) {
            this.f4945a = interfaceC8183M;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: a */
        public final void m2644a(int i10) {
            long j10 = this.f4956l;
            if (j10 != C16311C.TIME_UNSET) {
                long j11 = this.f4946b;
                long j12 = this.f4955k;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f4945a.mo5384e(j10, this.f4957m ? 1 : 0, i11, i10, null);
            }
        }
    }

    public C1534p(C1510F c1510f) {
        this.f4931a = c1510f;
    }

    /* JADX INFO: renamed from: a */
    public final void m2641a(long j10, int i10, int i11, long j11) {
        a aVar = this.f4934d;
        boolean z10 = this.f4935e;
        if (aVar.f4954j && aVar.f4951g) {
            aVar.f4957m = aVar.f4947c;
            aVar.f4954j = false;
        } else if (aVar.f4952h || aVar.f4951g) {
            if (z10 && aVar.f4953i) {
                aVar.m2644a(i10 + ((int) (j10 - aVar.f4946b)));
            }
            aVar.f4955k = aVar.f4946b;
            aVar.f4956l = aVar.f4949e;
            aVar.f4957m = aVar.f4947c;
            aVar.f4953i = true;
        }
        boolean z11 = this.f4935e;
        C0782j c0782j = this.f4931a.f4683c;
        if (!z11) {
            C1540v c1540v = this.f4937g;
            c1540v.m2649b(i11);
            C1540v c1540v2 = this.f4938h;
            c1540v2.m2649b(i11);
            C1540v c1540v3 = this.f4939i;
            c1540v3.m2649b(i11);
            if (c1540v.f5026c && c1540v2.f5026c && c1540v3.f5026c) {
                String str = this.f4932b;
                int i12 = c1540v.f5028e;
                byte[] bArr = new byte[c1540v2.f5028e + i12 + c1540v3.f5028e];
                System.arraycopy(c1540v.f5027d, 0, bArr, 0, i12);
                System.arraycopy(c1540v2.f5027d, 0, bArr, c1540v.f5028e, c1540v2.f5028e);
                System.arraycopy(c1540v3.f5027d, 0, bArr, c1540v.f5028e + c1540v2.f5028e, c1540v3.f5028e);
                String strM1031a = null;
                C0779g.h hVarM1418i = C0779g.m1418i(c1540v2.f5027d, 3, c1540v2.f5028e, null);
                C0779g.c cVar = hVarM1418i.f2582b;
                if (cVar != null) {
                    strM1031a = C0534l.m1031a(cVar.f2565a, cVar.f2566b, cVar.f2567c, cVar.f2568d, cVar.f2569e, cVar.f2570f);
                }
                C25739r.a aVar2 = new C25739r.a();
                aVar2.f88880a = str;
                aVar2.f88892m = C25700A.m32069n("video/mp2t");
                aVar2.f88893n = C25700A.m32069n(MimeTypes.VIDEO_H265);
                aVar2.f88889j = strM1031a;
                aVar2.f88900u = hVarM1418i.f2585e;
                aVar2.f88901v = hVarM1418i.f2586f;
                aVar2.f88902w = hVarM1418i.f2587g;
                aVar2.f88903x = hVarM1418i.f2588h;
                aVar2.f88862D = new C25733l(hVarM1418i.f2591k, hVarM1418i.f2592l, hVarM1418i.f2593m, hVarM1418i.f2583c + 8, hVarM1418i.f2584d + 8, null);
                aVar2.f88859A = hVarM1418i.f2589i;
                aVar2.f88895p = hVarM1418i.f2590j;
                aVar2.f88863E = hVarM1418i.f2581a + 1;
                aVar2.f88896q = Collections.singletonList(bArr);
                C25739r c25739r = new C25739r(aVar2);
                this.f4933c.mo5385f(c25739r);
                int i13 = c25739r.f88849q;
                C1255m.m2211y(i13 != -1);
                c0782j.m1436c(i13);
                this.f4935e = true;
            }
        }
        C1540v c1540v4 = this.f4940j;
        boolean zM2649b = c1540v4.m2649b(i11);
        C0497K c0497k = this.f4944n;
        if (zM2649b) {
            c0497k.m881L(c1540v4.f5027d, C0779g.m1422m(c1540v4.f5027d, c1540v4.f5028e));
            c0497k.m884O(5);
            c0782j.m1434a(j11, c0497k);
        }
        C1540v c1540v5 = this.f4941k;
        if (c1540v5.m2649b(i11)) {
            c0497k.m881L(c1540v5.f5027d, C0779g.m1422m(c1540v5.f5027d, c1540v5.f5028e));
            c0497k.m884O(5);
            c0782j.m1434a(j11, c0497k);
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        int i10;
        C1534p c1534p = this;
        c1534p.f4933c.getClass();
        int i11 = C0519d0.f1713a;
        while (c0497k.m885a() > 0) {
            int i12 = c0497k.f1632b;
            int i13 = c0497k.f1633c;
            byte[] bArr = c0497k.f1631a;
            c1534p.f4942l += (long) c0497k.m885a();
            c1534p.f4933c.mo7219b(c0497k.m885a(), c0497k);
            while (i12 < i13) {
                int iM1411b = C0779g.m1411b(bArr, i12, i13, c1534p.f4936f);
                if (iM1411b == i13) {
                    c1534p.m2642e(bArr, i12, i13);
                    return;
                }
                int i14 = (bArr[iM1411b + 3] & 126) >> 1;
                if (iM1411b <= 0 || bArr[iM1411b - 1] != 0) {
                    i10 = 3;
                } else {
                    iM1411b--;
                    i10 = 4;
                }
                int i15 = iM1411b;
                int i16 = i15 - i12;
                if (i16 > 0) {
                    c1534p.m2642e(bArr, i12, i15);
                }
                int i17 = i13 - i15;
                long j10 = c1534p.f4942l - ((long) i17);
                c1534p.m2641a(j10, i17, i16 < 0 ? -i16 : 0, c1534p.f4943m);
                c1534p.m2643f(j10, i17, i14, c1534p.f4943m);
                i12 = i15 + i10;
                c1534p = this;
            }
            c1534p = this;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
        this.f4933c.getClass();
        int i10 = C0519d0.f1713a;
        if (z10) {
            this.f4931a.f4683c.m1435b(0);
            m2641a(this.f4942l, 0, 0, this.f4943m);
            m2643f(this.f4942l, 0, 48, this.f4943m);
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4932b = cVar.f4733e;
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 2);
        this.f4933c = interfaceC8183MTrack;
        this.f4934d = new a(interfaceC8183MTrack);
        this.f4931a.m2605a(interfaceC8202p, cVar);
    }

    /* JADX INFO: renamed from: e */
    public final void m2642e(byte[] bArr, int i10, int i11) {
        a aVar = this.f4934d;
        if (aVar.f4950f) {
            int i12 = aVar.f4948d;
            int i13 = (i10 + 2) - i12;
            if (i13 < i11) {
                aVar.f4951g = (bArr[i13] & 128) != 0;
                aVar.f4950f = false;
            } else {
                aVar.f4948d = (i11 - i10) + i12;
            }
        }
        if (!this.f4935e) {
            this.f4937g.m2648a(bArr, i10, i11);
            this.f4938h.m2648a(bArr, i10, i11);
            this.f4939i.m2648a(bArr, i10, i11);
        }
        this.f4940j.m2648a(bArr, i10, i11);
        this.f4941k.m2648a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public final void m2643f(long j10, int i10, int i11, long j11) {
        a aVar = this.f4934d;
        boolean z10 = this.f4935e;
        aVar.f4951g = false;
        aVar.f4952h = false;
        aVar.f4949e = j11;
        aVar.f4948d = 0;
        aVar.f4946b = j10;
        if (i11 >= 32 && i11 != 40) {
            if (aVar.f4953i && !aVar.f4954j) {
                if (z10) {
                    aVar.m2644a(i10);
                }
                aVar.f4953i = false;
            }
            if ((32 <= i11 && i11 <= 35) || i11 == 39) {
                aVar.f4952h = !aVar.f4954j;
                aVar.f4954j = true;
            }
        }
        boolean z11 = i11 >= 16 && i11 <= 21;
        aVar.f4947c = z11;
        aVar.f4950f = z11 || i11 <= 9;
        if (!this.f4935e) {
            this.f4937g.m2651d(i11);
            this.f4938h.m2651d(i11);
            this.f4939i.m2651d(i11);
        }
        this.f4940j.m2651d(i11);
        this.f4941k.m2651d(i11);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4943m = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4942l = 0L;
        this.f4943m = C16311C.TIME_UNSET;
        C0779g.m1410a(this.f4936f);
        this.f4937g.m2650c();
        this.f4938h.m2650c();
        this.f4939i.m2650c();
        this.f4940j.m2650c();
        this.f4941k.m2650c();
        this.f4931a.f4683c.m1435b(0);
        a aVar = this.f4934d;
        if (aVar != null) {
            aVar.f4950f = false;
            aVar.f4951g = false;
            aVar.f4952h = false;
            aVar.f4953i = false;
            aVar.f4954j = false;
        }
    }
}
