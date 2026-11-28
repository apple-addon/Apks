package G4;

import C3.C0994l;
import C3.d0;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import p509z3.C7049l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f4899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.M f4901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f4902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4903e;
    public long l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f4904f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f4905g = new v(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f4906h = new v(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f4907i = new v(34);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v f4908j = new v(39);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f4909k = new v(40);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4910m = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C3.K f4911n = new C3.K();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.M f4912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4916e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4917f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4918g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4919h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4920i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4921j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f4922k;
        public long l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f4923m;

        public a(Z3.M m10) {
            this.f4912a = m10;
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
        public final void a(int i10) {
            long j10 = this.l;
            if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
                long j11 = this.f4913b;
                long j12 = this.f4922k;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f4912a.e(j10, this.f4923m ? 1 : 0, i11, i10, null);
            }
        }
    }

    public p(F f10) {
        this.f4899a = f10;
    }

    public final void a(long j10, int i10, int i11, long j11) {
        a aVar = this.f4902d;
        boolean z10 = this.f4903e;
        if (aVar.f4921j && aVar.f4918g) {
            aVar.f4923m = aVar.f4914c;
            aVar.f4921j = false;
        } else if (aVar.f4919h || aVar.f4918g) {
            if (z10 && aVar.f4920i) {
                aVar.a(i10 + ((int) (j10 - aVar.f4913b)));
            }
            aVar.f4922k = aVar.f4913b;
            aVar.l = aVar.f4916e;
            aVar.f4923m = aVar.f4914c;
            aVar.f4920i = true;
        }
        boolean z11 = this.f4903e;
        D3.j jVar = this.f4899a.f4662c;
        if (!z11) {
            v vVar = this.f4905g;
            vVar.b(i11);
            v vVar2 = this.f4906h;
            vVar2.b(i11);
            v vVar3 = this.f4907i;
            vVar3.b(i11);
            if (vVar.f4989c && vVar2.f4989c && vVar3.f4989c) {
                String str = this.f4900b;
                int i12 = vVar.f4991e;
                byte[] bArr = new byte[vVar2.f4991e + i12 + vVar3.f4991e];
                System.arraycopy(vVar.f4990d, 0, bArr, 0, i12);
                System.arraycopy(vVar2.f4990d, 0, bArr, vVar.f4991e, vVar2.f4991e);
                System.arraycopy(vVar3.f4990d, 0, bArr, vVar.f4991e + vVar2.f4991e, vVar3.f4991e);
                String strA = null;
                D3.g.h hVarI = D3.g.i(vVar2.f4990d, 3, vVar2.f4991e, null);
                D3.g.c cVar = hVarI.f2583b;
                if (cVar != null) {
                    strA = C0994l.a(cVar.f2566a, cVar.f2567b, cVar.f2568c, cVar.f2569d, cVar.f2570e, cVar.f2571f);
                }
                z3.r.a aVar2 = new z3.r.a();
                aVar2.f86947a = str;
                aVar2.f86958m = p509z3.A.n("video/mp2t");
                aVar2.f86959n = p509z3.A.n(MimeTypes.VIDEO_H265);
                aVar2.f86956j = strA;
                aVar2.f86966u = hVarI.f2586e;
                aVar2.f86967v = hVarI.f2587f;
                aVar2.w = hVarI.f2588g;
                aVar2.f86968x = hVarI.f2589h;
                aVar2.f86929D = new C7049l(hVarI.f2592k, hVarI.l, hVarI.f2593m, hVarI.f2584c + 8, hVarI.f2585d + 8, null);
                aVar2.f86926A = hVarI.f2590i;
                aVar2.f86961p = hVarI.f2591j;
                aVar2.f86930E = hVarI.f2582a + 1;
                aVar2.f86962q = Collections.singletonList(bArr);
                p509z3.r rVar = new p509z3.r(aVar2);
                this.f4901c.f(rVar);
                int i13 = rVar.f86917q;
                F3.m.y(i13 != -1);
                jVar.c(i13);
                this.f4903e = true;
            }
        }
        v vVar4 = this.f4908j;
        boolean zB = vVar4.b(i11);
        C3.K k10 = this.f4911n;
        if (zB) {
            k10.L(vVar4.f4990d, D3.g.m(vVar4.f4990d, vVar4.f4991e));
            k10.O(5);
            jVar.a(j11, k10);
        }
        v vVar5 = this.f4909k;
        if (vVar5.b(i11)) {
            k10.L(vVar5.f4990d, D3.g.m(vVar5.f4990d, vVar5.f4991e));
            k10.O(5);
            jVar.a(j11, k10);
        }
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        int i10;
        p pVar = this;
        pVar.f4901c.getClass();
        int i11 = d0.f1720a;
        while (k10.a() > 0) {
            int i12 = k10.f1639b;
            int i13 = k10.f1640c;
            byte[] bArr = k10.f1638a;
            pVar.l += (long) k10.a();
            pVar.f4901c.b(k10.a(), k10);
            while (i12 < i13) {
                int iB = D3.g.b(bArr, i12, i13, pVar.f4904f);
                if (iB == i13) {
                    pVar.e(bArr, i12, i13);
                    return;
                }
                int i14 = (bArr[iB + 3] & 126) >> 1;
                if (iB <= 0 || bArr[iB - 1] != 0) {
                    i10 = 3;
                } else {
                    iB--;
                    i10 = 4;
                }
                int i15 = iB;
                int i16 = i15 - i12;
                if (i16 > 0) {
                    pVar.e(bArr, i12, i15);
                }
                int i17 = i13 - i15;
                long j10 = pVar.l - ((long) i17);
                pVar.a(j10, i17, i16 < 0 ? -i16 : 0, pVar.f4910m);
                pVar.f(j10, i17, i14, pVar.f4910m);
                i12 = i15 + i10;
                pVar = this;
            }
            pVar = this;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
        this.f4901c.getClass();
        int i10 = d0.f1720a;
        if (z10) {
            this.f4899a.f4662c.b(0);
            a(this.l, 0, 0, this.f4910m);
            f(this.l, 0, 48, this.f4910m);
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4900b = cVar.f4711e;
        cVar.b();
        Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 2);
        this.f4901c = mTrack;
        this.f4902d = new a(mTrack);
        this.f4899a.a(interfaceC2808p, cVar);
    }

    public final void e(byte[] bArr, int i10, int i11) {
        a aVar = this.f4902d;
        if (aVar.f4917f) {
            int i12 = aVar.f4915d;
            int i13 = (i10 + 2) - i12;
            if (i13 < i11) {
                aVar.f4918g = (bArr[i13] & 128) != 0;
                aVar.f4917f = false;
            } else {
                aVar.f4915d = (i11 - i10) + i12;
            }
        }
        if (!this.f4903e) {
            this.f4905g.a(bArr, i10, i11);
            this.f4906h.a(bArr, i10, i11);
            this.f4907i.a(bArr, i10, i11);
        }
        this.f4908j.a(bArr, i10, i11);
        this.f4909k.a(bArr, i10, i11);
    }

    public final void f(long j10, int i10, int i11, long j11) {
        a aVar = this.f4902d;
        boolean z10 = this.f4903e;
        aVar.f4918g = false;
        aVar.f4919h = false;
        aVar.f4916e = j11;
        aVar.f4915d = 0;
        aVar.f4913b = j10;
        if (i11 >= 32 && i11 != 40) {
            if (aVar.f4920i && !aVar.f4921j) {
                if (z10) {
                    aVar.a(i10);
                }
                aVar.f4920i = false;
            }
            if ((32 <= i11 && i11 <= 35) || i11 == 39) {
                aVar.f4919h = !aVar.f4921j;
                aVar.f4921j = true;
            }
        }
        boolean z11 = i11 >= 16 && i11 <= 21;
        aVar.f4914c = z11;
        aVar.f4917f = z11 || i11 <= 9;
        if (!this.f4903e) {
            this.f4905g.d(i11);
            this.f4906h.d(i11);
            this.f4907i.d(i11);
        }
        this.f4908j.d(i11);
        this.f4909k.d(i11);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4910m = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.l = 0L;
        this.f4910m = com.google.android.exoplayer2.C.TIME_UNSET;
        D3.g.a(this.f4904f);
        this.f4905g.c();
        this.f4906h.c();
        this.f4907i.c();
        this.f4908j.c();
        this.f4909k.c();
        this.f4899a.f4662c.b(0);
        a aVar = this.f4902d;
        if (aVar != null) {
            aVar.f4917f = false;
            aVar.f4918g = false;
            aVar.f4919h = false;
            aVar.f4920i = false;
            aVar.f4921j = false;
        }
    }
}
