package com.apple.android.music.collection.mediaapi.fragment;

import Ba.C0977u;
import S.C2062f1;
import S.C2076l;
import Sb.N2;
import T0.InterfaceC2347o;
import Ta.C2388m;
import Ta.C2389n;
import Ta.C2392q;
import V0.C2558y;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4117p0;
import com.apple.android.music.ui.modal.C4135z;
import com.apple.android.music.ui.modal.EnumC4126u0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p057cb.C3159e0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.InterfaceC5645a1;
import p506z0.C6967e1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3290i1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f39165H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39166L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Nj.G f39167M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39168Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39169T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39170U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39171V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f39172W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f39173X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ float f39174Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f39176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2392q f39178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ta.r f39179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2389n f39180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2388m f39181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f39182h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5645a1 f39183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2347o f39184k;
    public final /* synthetic */ boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<p337q7.l> f39186y;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39187a;

        static {
            int[] iArr = new int[EnumC4126u0.values().length];
            try {
                iArr[EnumC4126u0.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4126u0.HALF_EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4126u0.COLLAPSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39187a = iArr;
        }
    }

    public C3290i1(PlaylistEditFragment playlistEditFragment, com.apple.android.music.ui.modal.Y0 y10, InterfaceC6996r0 interfaceC6996r0, C2392q c2392q, Ta.r rVar, C2389n c2389n, C2388m c2388m, float f10, InterfaceC5645a1 interfaceC5645a1, InterfaceC2347o interfaceC2347o, boolean z10, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, int i10, InterfaceC6996r0 interfaceC6996r1, Nj.G g10, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4, InterfaceC7000t0 interfaceC7000t5, int i11, int i12, float f11) {
        this.f39175a = playlistEditFragment;
        this.f39176b = y10;
        this.f39177c = interfaceC6996r0;
        this.f39178d = c2392q;
        this.f39179e = rVar;
        this.f39180f = c2389n;
        this.f39181g = c2388m;
        this.f39182h = f10;
        this.f39183j = interfaceC5645a1;
        this.f39184k = interfaceC2347o;
        this.l = z10;
        this.f39185x = interfaceC7000t0;
        this.f39186y = interfaceC7000t1;
        this.f39165H = i10;
        this.f39166L = interfaceC6996r1;
        this.f39167M = g10;
        this.f39168Q = interfaceC7000t2;
        this.f39169T = interfaceC7000t3;
        this.f39170U = interfaceC7000t4;
        this.f39171V = interfaceC7000t5;
        this.f39172W = i11;
        this.f39173X = i12;
        this.f39174Y = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        p337q7.k kVar;
        Object obj;
        O0.i.a aVar;
        int i10;
        InterfaceC6988n interfaceC6988n2;
        int i11 = 3;
        int i12 = 1;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q = interfaceC6988n3.q();
            O0.i iVarC = O0.h.c(aVar2, interfaceC6988n3);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n3.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar3);
            } else {
                interfaceC6988n3.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n3);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
            p506z0.H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
            interfaceC6988n3.P(-336425900);
            Object objA = interfaceC6988n3.A();
            Object obj2 = InterfaceC6988n.a.f86081a;
            if (objA == obj2) {
                objA = new p506z0.A0(-1);
                interfaceC6988n3.t(objA);
            }
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA;
            interfaceC6988n3.J();
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f39185x;
            boolean zBooleanValue = interfaceC7000t0.getValue().booleanValue();
            InterfaceC7000t0<p337q7.l> interfaceC7000t1 = this.f39186y;
            p337q7.l value = interfaceC7000t1.getValue();
            int iP = interfaceC6996r0.p();
            interfaceC6988n3.P(-336415622);
            Object objA2 = interfaceC6988n3.A();
            if (objA2 == obj2) {
                objA2 = new U5.J(interfaceC7000t0, i12, interfaceC7000t1);
                interfaceC6988n3.t(objA2);
            }
            p308oi.l lVar = (p308oi.l) objA2;
            Object objC = A.b.c(interfaceC6988n3, -336407590);
            if (objC == obj2) {
                objC = new O.f1(interfaceC7000t1, i12);
                interfaceC6988n3.t(objC);
            }
            p308oi.l lVar2 = (p308oi.l) objC;
            Object objC2 = A.b.c(interfaceC6988n3, -336404032);
            if (objC2 == obj2) {
                objC2 = new O.g1(interfaceC6996r0, 2);
                interfaceC6988n3.t(objC2);
            }
            p308oi.l lVar3 = (p308oi.l) objC2;
            interfaceC6988n3.J();
            PlaylistEditFragment playlistEditFragment = this.f39175a;
            playlistEditFragment.getClass();
            interfaceC6988n3.P(-1650696875);
            Object objA3 = interfaceC6988n3.A();
            if (objA3 == obj2) {
                p506z0.S s10 = p506z0.V.f85954a;
                Object c6967e1 = new C6967e1(interfaceC6988n3.p());
                interfaceC6988n3.t(c6967e1);
                objA3 = c6967e1;
            }
            Nj.G g10 = (Nj.G) objA3;
            interfaceC6988n3.P(1440225549);
            Object objA4 = interfaceC6988n3.A();
            if (objA4 == obj2) {
                objA4 = new J0(g10, playlistEditFragment, lVar);
                interfaceC6988n3.t(objA4);
            }
            p308oi.p pVar = (p308oi.p) objA4;
            Object objC3 = A.b.c(interfaceC6988n3, 1440236808);
            if (objC3 == obj2) {
                objC3 = new K.I(g10, i11, playlistEditFragment);
                interfaceC6988n3.t(objC3);
            }
            p308oi.l lVar4 = (p308oi.l) objC3;
            Object objC4 = A.b.c(interfaceC6988n3, 1440262450);
            if (objC4 == obj2) {
                objC4 = new K0(g10, playlistEditFragment, lVar2);
                interfaceC6988n3.t(objC4);
            }
            p308oi.p pVar2 = (p308oi.p) objC4;
            Object objC5 = A.b.c(interfaceC6988n3, 1440273677);
            if (objC5 == obj2) {
                objC5 = new N2(playlistEditFragment, i11);
                interfaceC6988n3.t(objC5);
            }
            interfaceC6988n3.J();
            p337q7.k kVar2 = new p337q7.k(zBooleanValue, value, pVar, lVar4, (p308oi.l) objC5, pVar2, iP, lVar3);
            Object objC6 = A.b.c(interfaceC6988n3, -336396236);
            if (objC6 == obj2) {
                objC6 = new p506z0.A0(-1);
                interfaceC6988n3.t(objC6);
            }
            InterfaceC6996r0 interfaceC6996r1 = (InterfaceC6996r0) objC6;
            interfaceC6988n3.J();
            interfaceC6988n3.P(-336393797);
            if (interfaceC6996r1.p() >= 0) {
                int iP2 = interfaceC6996r1.p();
                interfaceC6988n3.P(-336384125);
                Object objA5 = interfaceC6988n3.A();
                if (objA5 == obj2) {
                    objA5 = new O4.B(interfaceC6996r1, 6);
                    interfaceC6988n3.t(objA5);
                }
                interfaceC6988n3.J();
                playlistEditFragment.t1(kVar2, iP2, (p308oi.a) objA5, interfaceC6988n3, BR.showDescription);
                kVar = kVar2;
            } else {
                kVar = kVar2;
            }
            interfaceC6988n3.J();
            com.apple.android.music.ui.modal.O0 o0ShowModalSheet = playlistEditFragment.showModalSheet();
            interfaceC6988n3.P(-336377060);
            boolean zC = interfaceC6988n3.C(playlistEditFragment);
            Object objA6 = interfaceC6988n3.A();
            if (zC || objA6 == obj2) {
                objA6 = new C3278e1(playlistEditFragment, interfaceC6996r1, null);
                interfaceC6988n3.t(objA6);
            }
            interfaceC6988n3.J();
            p506z0.V.g(o0ShowModalSheet, (p308oi.p) objA6, interfaceC6988n3);
            interfaceC6988n3.P(-336363586);
            com.apple.android.music.ui.modal.Y0 y10 = this.f39176b;
            boolean zO = interfaceC6988n3.O(y10) | interfaceC6988n3.C(playlistEditFragment);
            Object objA7 = interfaceC6988n3.A();
            if (zO || objA7 == obj2) {
                objA7 = new Sb.X(y10, i12, playlistEditFragment);
                interfaceC6988n3.t(objA7);
            }
            interfaceC6988n3.J();
            interfaceC6988n3.D((p308oi.a) objA7);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(playlistEditFragment.A1().getRationaleState(), interfaceC6988n3);
            InterfaceC6996r0 interfaceC6996r2 = this.f39177c;
            float fV = ExtensionsKt.v(interfaceC6988n3, interfaceC6996r2.p());
            interfaceC6988n3.P(-336325552);
            boolean zO2 = interfaceC6988n3.O(interfaceC7000t0C);
            Object objA8 = interfaceC6988n3.A();
            if (zO2 || objA8 == obj2) {
                objA8 = new C3159e0(interfaceC7000t0C, 1);
                interfaceC6988n3.t(objA8);
            }
            interfaceC6988n3.J();
            Ta.j0.e(fV, (p308oi.a) objA8, this.f39178d, this.f39179e, this.f39180f, this.f39181g, interfaceC6988n3, 0);
            interfaceC6988n3.P(-336311884);
            Object objA9 = interfaceC6988n3.A();
            if (objA9 == obj2) {
                objA9 = C4.f.h(Boolean.FALSE);
                interfaceC6988n3.t(objA9);
            }
            InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) objA9;
            interfaceC6988n3.J();
            interfaceC6988n3.P(-336308352);
            boolean zC2 = interfaceC6988n3.C(playlistEditFragment);
            Object objA10 = interfaceC6988n3.A();
            if (zC2 || objA10 == obj2) {
                objA10 = new C0977u(playlistEditFragment, i12, interfaceC7000t2);
                interfaceC6988n3.t(objA10);
            }
            interfaceC6988n3.J();
            p110f.d.a(true, (p308oi.a) objA10, interfaceC6988n3, 6, 0);
            interfaceC6988n3.P(-336295207);
            if (((Boolean) interfaceC7000t2.getValue()).booleanValue()) {
                String dismissDialogTitle = playlistEditFragment.A1().getDismissDialogTitle();
                String string = playlistEditFragment.getString(R.string.exitplaylist_message);
                String string2 = playlistEditFragment.getString(R.string.exitplaylist_confirm_button);
                interfaceC6988n3.P(-336278711);
                Object objA11 = interfaceC6988n3.A();
                if (objA11 == obj2) {
                    objA11 = new W0(interfaceC7000t2, 0);
                    interfaceC6988n3.t(objA11);
                }
                p308oi.a aVar4 = (p308oi.a) objA11;
                interfaceC6988n3.J();
                interfaceC6988n3.P(-336276051);
                boolean zC3 = interfaceC6988n3.C(playlistEditFragment);
                Object objA12 = interfaceC6988n3.A();
                if (zC3 || objA12 == obj2) {
                    objA12 = new F7.G(playlistEditFragment, 1, interfaceC7000t2);
                    interfaceC6988n3.t(objA12);
                }
                interfaceC6988n3.J();
                InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                obj = obj2;
                i10 = 2;
                aVar = aVar2;
                C4135z.a(dismissDialogTitle, string, string2, false, true, aVar4, (p308oi.a) objA12, null, interfaceC6988n4, 1794048, BR.isUsedInSwipingLists);
                interfaceC6988n2 = interfaceC6988n4;
            } else {
                obj = obj2;
                aVar = aVar2;
                i10 = 2;
                interfaceC6988n2 = interfaceC6988n3;
            }
            Object objC7 = A.b.c(interfaceC6988n2, -336263045);
            if (objC7 == obj) {
                objC7 = C4.f.h(new Pair(Integer.valueOf((int) r7), -1));
                interfaceC6988n2.t(objC7);
            }
            InterfaceC7000t0 interfaceC7000t3 = (InterfaceC7000t0) objC7;
            interfaceC6988n2.J();
            O0.i iVarD = C2062f1.d(S.O0.h(aVar, this.f39182h, 0.0f, i10), 1.0f);
            Unit unit = Unit.f62964a;
            interfaceC6988n2.P(-336252372);
            InterfaceC5645a1 interfaceC5645a1 = this.f39183j;
            boolean zO3 = interfaceC6988n2.O(interfaceC5645a1);
            InterfaceC2347o interfaceC2347o = this.f39184k;
            boolean zC4 = zO3 | interfaceC6988n2.C(interfaceC2347o);
            Object objA13 = interfaceC6988n2.A();
            if (zC4 || objA13 == obj) {
                objA13 = new C3281f1(interfaceC5645a1, interfaceC2347o);
                interfaceC6988n2.t(objA13);
            }
            interfaceC6988n2.J();
            O0.i iVarB = p173i1.M.b(iVarD, unit, (PointerInputEventHandler) objA13);
            interfaceC6988n2.P(-336241728);
            boolean z10 = this.l;
            long j10 = z10 ? ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35659q : C2558y.f23310h;
            interfaceC6988n2.J();
            long j11 = C2558y.f23310h;
            H0.h hVarC = H0.i.c(-1267899917, true, new C3287h1(playlistEditFragment, z10, this.f39165H, interfaceC6996r2, interfaceC7000t0, y10, this.f39166L), interfaceC6988n2);
            InterfaceC7000t0 interfaceC7000t4 = this.f39170U;
            InterfaceC6988n interfaceC6988n5 = interfaceC6988n2;
            C4117p0.a(iVarB, y10.f50829a, j10, hVarC, j11, H0.i.c(-1541737115, true, new Y0(playlistEditFragment, this.f39167M, interfaceC7000t0, this.f39168Q, this.f39169T, interfaceC7000t4, interfaceC6996r2, interfaceC7000t1, this.f39171V, interfaceC7000t2), interfaceC6988n2), H0.i.c(-1412190167, true, new C3275d1(interfaceC6996r2, playlistEditFragment, this.f39172W, this.f39173X, kVar, interfaceC2347o, this.f39174Y, z10, y10, interfaceC7000t4, interfaceC7000t0, interfaceC7000t3, interfaceC6996r1), interfaceC6988n2), interfaceC6988n5, 1797120);
            interfaceC6988n5.u();
        }
        return Unit.f62964a;
    }
}
