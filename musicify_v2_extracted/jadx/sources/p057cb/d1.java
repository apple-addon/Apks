package p057cb;

import E1.M;
import F7.C1127f;
import I.E0;
import J3.C1366x;
import K.C1565w;
import K.U;
import Kf.f;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import S.Z;
import S.w1;
import S.x1;
import Sa.G;
import Sb.C2293u1;
import Sb.W3;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.S;
import V0.a0;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import p011a9.j;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.r;
import p446w0.C1;
import p446w0.C6522w3;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36961a;

        public a(String str) {
            this.f36961a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                X xD = ((g) interfaceC6988n2.y(n.f17010e)).l.d(interfaceC6988n2);
                long j10 = ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35623J;
                S5.b(this.f36961a, O0.h(i.a.f14365a, C.f36674b, 0.0f, 2), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, xD, interfaceC6988n2, 48, 24576, 114680);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f36962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p013ab.b f36963b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(l<? super String, Unit> lVar, p013ab.b bVar) {
            this.f36962a = lVar;
            this.f36963b = bVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f36962a.invoke(this.f36963b.f28939a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z f36964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f36965b;

        public c(Z z10, List list) {
            this.f36964a = z10;
            this.f36965b = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            return this.f36964a.invoke(this.f36965b.get(num.intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f36966a;

        public d(List list) {
            this.f36966a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f36966a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f36967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Set f36968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l f36969c;

        public e(List list, Set set, l lVar) {
            this.f36967a = list;
            this.f36968b = set;
            this.f36969c = lVar;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                p013ab.b bVar = (p013ab.b) this.f36967a.get(iIntValue);
                interfaceC6988n2.P(454948491);
                boolean zContains = this.f36968b.contains(bVar.f28939a);
                interfaceC6988n2.P(-1786434099);
                l lVar = this.f36969c;
                boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(bVar);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new b(lVar, bVar);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                d1.a(bVar, zContains, (p308oi.a) objA, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final p013ab.b bVar, final boolean z10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.b bVar2;
        InterfaceC5563g.a.d dVar;
        ?? r10;
        InterfaceC5563g.a.e eVar;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1305024950);
        int i11 = i10 | (c6994qI.O(bVar) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(aVar) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            i.a aVar2 = i.a.f14365a;
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar3 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar3);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            i iVarE = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(1084349430);
            boolean z11 = (i11 & 896) == 256;
            Object objA = c6994qI.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new W3(1, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarG = O0.g(U.c(iVarE, false, null, null, (p308oi.a) objA, 15), M.f(c6994qI, R.dimen.margin_24), C.f36677e);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar2, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar3, c6994qI, c0784a2);
            H1.c(iVarC2, dVar2, c6994qI);
            float f10 = C.f36676d;
            i iVarF = f.f(C2062f1.n(aVar2, f10), ((p036bc.f) c6994qI.y(n.f17011f)).f35681f);
            E1 e10 = n.f17009d;
            i iVarB = C1565w.b(iVarF, ((p036bc.a) c6994qI.y(e10)).f35665x, a0.f23213a);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(iVarB, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar2, c6994qI);
            H1.c(j0T3, eVar2, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar3, c6994qI, c0784a2);
            H1.c(iVarC3, dVar2, c6994qI);
            c6994qI.P(1482229992);
            String str = bVar.f28942d;
            if (str != null) {
                InterfaceC5453k.a.C0769a c0769a = InterfaceC5453k.a.f64979a;
                i iVarD = C2062f1.d(aVar2, 1.0f);
                cVar = cVar2;
                bVar2 = bVar3;
                c0784a = c0784a2;
                dVar = dVar2;
                r10 = 0;
                eVar = eVar2;
                Y5.r.b(str, null, iVarD, c0769a, null, c6994qI, 1573296, 4024);
            } else {
                cVar = cVar2;
                c0784a = c0784a2;
                bVar2 = bVar3;
                dVar = dVar2;
                r10 = 0;
                eVar = eVar2;
            }
            c6994qI.Y(r10);
            c6994qI.Y(true);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarH = O0.h(new C2100x0(1.0f, true), M.f(c6994qI, R.dimen.default_padding), 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, aVar3, c6994qI, r10);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            i iVarC4 = h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T4, eVar, c6994qI);
            InterfaceC5563g.a.b bVar4 = bVar2;
            InterfaceC5563g.a.C0784a c0784a3 = c0784a;
            C1366x.f(iHashCode4, c6994qI, bVar4, c6994qI, c0784a3);
            InterfaceC5563g.a.d dVar3 = dVar;
            H1.c(iVarC4, dVar3, c6994qI);
            E1 e11 = n.f17010e;
            InterfaceC5563g.a.e eVar3 = eVar;
            S5.b(bVar.f28940b, null, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994qI.y(e11)).f35713q.d(c6994qI), c6994qI, 0, 24960, 110586);
            C6994q c6994q2 = c6994qI;
            c6994q2.P(1482257606);
            String str2 = bVar.f28941c;
            C6994q c6994q3 = c6994q2;
            if (str2 != null) {
                c6994q3 = c6994q2;
                if (str2.length() != 0) {
                    S5.b(bVar.f28941c, null, ((p036bc.a) c6994q2.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994q2.y(e11)).w.d(c6994q2), c6994q2, 0, 24960, 110586);
                    c6994q3 = c6994q2;
                }
            }
            c6994q3.Y(false);
            c6994q3.Y(true);
            long j10 = ((p036bc.a) c6994q3.y(e10)).f35667z;
            i iVarD1 = C2062f1.n(aVar2, C.f36678f).d1(z10 ? C1565w.b(aVar2, j10, p003a0.h.f28635a) : K.E.a(C.f36680h, j10, aVar2, p003a0.h.f28635a));
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode5 = Long.hashCode(c6994q3.f86140T);
            J0 j0T5 = c6994q3.T();
            i iVarC5 = h.c(iVarD1, c6994q3);
            c6994q3.G();
            if (c6994q3.f86139S) {
                c6994q3.H(aVar4);
            } else {
                c6994q3.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994q3);
            H1.c(j0T5, eVar3, c6994q3);
            C1366x.f(iHashCode5, c6994q3, bVar4, c6994q3, c0784a3);
            H1.c(iVarC5, dVar3, c6994q3);
            c6994q3.P(1482288454);
            if (z10) {
                R1.c(p371s0.a.a(), null, C2062f1.n(aVar2, C.f36679g), ((p036bc.a) c6994q3.y(e10)).f35658p, c6994q3, BR.textColorOverride, 0);
            }
            c6994q3.Y(false);
            c6994q3.Y(true);
            c6994q3.Y(true);
            C6994q c6994q4 = c6994q3;
            C1.a(O0.j(aVar2, M.f(c6994q3, R.dimen.default_padding) + M.f(c6994q3, R.dimen.margin_24) + f10, 0.0f, 0.0f, 0.0f, 14), 0.0f, ((p036bc.a) c6994q3.y(e10)).f35620G, c6994q4, 0, 2);
            C6994q c6994q5 = c6994q4;
            c6994q5.Y(true);
            c6994q = c6994q5;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, aVar, i10) { // from class: cb.c1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36946b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f36947c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    d1.a(this.f36945a, this.f36946b, this.f36947c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(int i10, i iVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1484019044);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.C(aVar) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            i iVarF = O0.f(iVar, M.f(c6994qI, R.dimen.larger_margin));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarF, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar3 = i.a.f14365a;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994qI);
            String strS = q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_title);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35703f.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(strS, null, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131066);
            M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            S5.b(q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_body), null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 0, 131066);
            M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            String strS2 = q.s(c6994qI, R.string.connection_loss_btn_text);
            X xD2 = ((g) c6994qI.y(e10)).f35716t.d(c6994qI);
            long jA = p411u1.a.a(c6994qI, R.color.color_primary);
            c6994qI.P(-486551385);
            boolean z10 = (i12 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new a1(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            S5.b(strS2, U.c(aVar3, false, null, null, (p308oi.a) objA, 15), jA, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, c6994qI, 0, 0, 131064);
            c6994q = c6994qI;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994q);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b1(aVar, iVar, i10);
        }
    }

    public static final void c(final List<p013ab.b> playlists, final Set<String> set, final String checkAllLabel, final boolean z10, final boolean z11, final p308oi.a<Unit> onBackClick, final p308oi.a<Unit> onCheckAllToggle, l<? super String, Unit> onTogglePlaylist, final p308oi.a<Unit> onNextClick, final p308oi.a<Unit> onRetry, InterfaceC6988n interfaceC6988n, final int i10) {
        S sH;
        l<? super String, Unit> lVar;
        boolean z12;
        C6994q c6994q;
        boolean z13;
        kotlin.jvm.internal.l.g(playlists, "playlists");
        kotlin.jvm.internal.l.g(checkAllLabel, "checkAllLabel");
        kotlin.jvm.internal.l.g(onBackClick, "onBackClick");
        kotlin.jvm.internal.l.g(onCheckAllToggle, "onCheckAllToggle");
        kotlin.jvm.internal.l.g(onTogglePlaylist, "onTogglePlaylist");
        kotlin.jvm.internal.l.g(onNextClick, "onNextClick");
        kotlin.jvm.internal.l.g(onRetry, "onRetry");
        C6994q c6994qI = interfaceC6988n.i(-1137479533);
        int i11 = i10 | (c6994qI.C(playlists) ? 4 : 2) | (c6994qI.C(set) ? 32 : 16) | (c6994qI.O(checkAllLabel) ? 256 : 128) | (c6994qI.c(z10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onBackClick) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onCheckAllToggle) ? 1048576 : 524288) | (c6994qI.C(onTogglePlaylist) ? 8388608 : 4194304) | (c6994qI.C(onNextClick) ? 67108864 : 33554432) | (c6994qI.C(onRetry) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            lVar = onTogglePlaylist;
            c6994q = c6994qI;
        } else {
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarD2 = C2062f1.d(aVar, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            i iVarJ = O0.j(iVarD2, 0.0f, 0.0f, 0.0f, x1.b(w1.a.c(c6994qI).f18873g, c6994qI).a(), 7);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            i iVarE = C2062f1.e(aVar, 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(iVarE, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            Ba.C c10 = Ba.C.f988a;
            float f10 = C.f36673a;
            T0 t9 = new T0(f10, f10, f10, f10);
            E1 e10 = n.f17008c;
            c10.f(C2062f1.n(aVar, ((p036bc.l) c6994qI.y(e10)).f35834t), t9, q.s(c6994qI, R.string.navigate_up), p350r0.a.a(), null, onBackClick, c6994qI, (i11 & 458752) | 1572912, 16);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f, true), c6994qI);
            c10.e(C2062f1.b(aVar, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35834t, 1), O0.b(0.0f, 0.0f, 16, 0.0f, 11), onCheckAllToggle, null, H0.i.c(248293442, true, new a(checkAllLabel), c6994qI), c6994qI, ((i11 >> 12) & 896) | 221232, 8);
            c6994qI.Y(true);
            String strS = q.s(c6994qI, R.string.amf_setup_playlist);
            E1 e11 = n.f17010e;
            X xD = ((g) c6994qI.y(e11)).f35699b.d(c6994qI);
            E1 e12 = n.f17009d;
            float f11 = 0.0f;
            S5.b(strS, O0.j(C2062f1.e(aVar, 1.0f), M.f(c6994qI, R.dimen.margin_24), 0.0f, M.f(c6994qI, R.dimen.margin_24), C.f36675c, 2), ((p036bc.a) c6994qI.y(e12)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11) {
                c6994qI.P(2096495983);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                b(14 & (i11 >> 27), C2062f1.e(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), onRetry, c6994qI);
                z12 = false;
                c6994qI.Y(false);
                c0784a = c0784a;
                bVar = bVar;
                lVar = onTogglePlaylist;
            } else {
                c6994qI.P(2096778455);
                L lA = O.a(0, c6994qI, 3);
                c6994qI.P(483281296);
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C4.f.f(new C1127f(lA, 7));
                    c6994qI.t(objA);
                }
                D1 d10 = (D1) objA;
                c6994qI.Y(false);
                boolean zBooleanValue = ((Boolean) d10.getValue()).booleanValue();
                c6994qI.P(483288966);
                boolean zC = c6994qI.c(zBooleanValue);
                Object objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    if (((Boolean) d10.getValue()).booleanValue()) {
                        Float fValueOf = Float.valueOf(0.0f);
                        long j10 = C2558y.f23310h;
                        Pair pair = new Pair(fValueOf, new C2558y(j10));
                        Float fValueOf2 = Float.valueOf(0.08f);
                        long j11 = C2558y.f23304b;
                        f11 = 0.0f;
                        sH = AbstractC2555v.a.h(new Pair[]{pair, new Pair(fValueOf2, new C2558y(j11)), new Pair(Float.valueOf(0.85f), new C2558y(j11)), new Pair(Float.valueOf((float) r0), new C2558y(j10))}, 0.0f, 0.0f, 14);
                    } else {
                        Float fValueOf3 = Float.valueOf(0.0f);
                        long j12 = C2558y.f23304b;
                        f11 = 0.0f;
                        sH = AbstractC2555v.a.h(new Pair[]{new Pair(fValueOf3, new C2558y(j12)), new Pair(Float.valueOf(0.85f), new C2558y(j12)), new Pair(Float.valueOf((float) r0), new C2558y(C2558y.f23310h))}, 0.0f, 0.0f, 14);
                    }
                    objA2 = sH;
                    c6994qI.t(objA2);
                } else {
                    c0784a = c0784a;
                    bVar = bVar;
                }
                AbstractC2555v abstractC2555v = (AbstractC2555v) objA2;
                c6994qI.Y(false);
                T0 t0B = O0.b(f11, f11, f11, 32, 7);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                i iVarC4 = V0.L.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
                c6994qI.P(483319753);
                boolean zO = c6994qI.O(abstractC2555v);
                Object objA3 = c6994qI.A();
                if (zO || objA3 == c0912a) {
                    objA3 = new E0(abstractC2555v, 3);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                i iVarC5 = S0.l.c(iVarC4, (l) objA3);
                c6994qI.P(483325505);
                boolean zC2 = c6994qI.C(playlists) | c6994qI.C(set) | ((i11 & 29360128) == 8388608);
                Object objA4 = c6994qI.A();
                if (zC2 || objA4 == c0912a) {
                    lVar = onTogglePlaylist;
                    objA4 = new j(playlists, set, lVar, 1);
                    c6994qI.t(objA4);
                } else {
                    lVar = onTogglePlaylist;
                }
                z12 = false;
                c6994qI.Y(false);
                C2403c.a(iVarC5, lA, t0B, null, null, null, false, null, (l) objA4, c6994qI, BR.showDescription, 504);
                c6994qI.Y(false);
            }
            boolean z14 = z12;
            C2293u1.a(q.s(c6994qI, R.string.done), onNextClick, C2062f1.e(O0.f(aVar, M.f(c6994qI, R.dimen.default_padding)), 1.0f), null, ((p036bc.a) c6994qI.y(e12)).l, ((p036bc.a) c6994qI.y(e12)).f35623J, ((g) c6994qI.y(e11)).l, false, c6994qI, (i11 >> 21) & 112, BR.explanation);
            c6994q = c6994qI;
            c6994q.Y(true);
            c6994q.P(1384184691);
            if (z10) {
                i iVarB = C1565w.b(C2062f1.d(aVar, 1.0f), p411u1.a.a(c6994q, R.color.translucent_dark_30), a0.f23213a);
                c6994q.P(1384191634);
                Object objA5 = c6994q.A();
                if (objA5 == c0912a) {
                    objA5 = new G(2);
                    c6994q.t(objA5);
                }
                c6994q.Y(z14);
                i iVarC6 = U.c(iVarB, false, null, null, (p308oi.a) objA5, 14);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, z14);
                int iHashCode4 = Long.hashCode(c6994q.f86140T);
                J0 j0T4 = c6994q.T();
                i iVarC7 = h.c(iVarC6, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994q);
                H1.c(j0T4, eVar, c6994q);
                C1366x.f(iHashCode4, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC7, dVar, c6994q);
                C6522w3.a(null, C2558y.f23307e, 0.0f, 0L, 0, 0.0f, c6994q, 48, 61);
                z13 = true;
                c6994q.Y(true);
            } else {
                z13 = true;
            }
            c6994q.Y(z14);
            c6994q.Y(z13);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final l<? super String, Unit> lVar2 = lVar;
            s0A0.f85921d = new p(playlists, set, checkAllLabel, z10, z11, onBackClick, onCheckAllToggle, lVar2, onNextClick, onRetry, i10) { // from class: cb.Z0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f36879a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Set f36880b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f36881c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f36882d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f36883e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ a f36884f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ a f36885g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ l f36886h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ a f36887j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ a f36888k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    Set set2 = this.f36880b;
                    a aVar3 = this.f36887j;
                    a aVar4 = this.f36888k;
                    d1.c(this.f36879a, set2, this.f36881c, this.f36882d, this.f36883e, this.f36884f, this.f36885g, this.f36886h, aVar3, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
