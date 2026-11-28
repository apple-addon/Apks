package p057cb;

import A.b;
import C4.f;
import E1.M;
import I.W;
import J3.C1366x;
import K.C1565w;
import K.U;
import O0.h;
import O0.i;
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
import S.w1;
import S.x1;
import Sa.C2141o;
import Sa.C2145t;
import Sa.Y;
import Sb.A2;
import Sb.C2288t3;
import Sb.C2293u1;
import Sb.C2301v2;
import Sb.EnumC2295u3;
import U.C2403c;
import U.InterfaceC2404d;
import U.O;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.a0;
import X0.c;
import X0.e;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p308oi.r;
import p312p1.C5675o0;
import p446w0.C1;
import p446w0.C6522w3;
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
public final class L {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ab.a.b f36744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ D1<Boolean> f36745b;

        public a(ab.a.b bVar, D1 d10) {
            this.f36744a = bVar;
            this.f36745b = d10;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            InterfaceC2404d stickyHeader = interfaceC2404d;
            num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num2.intValue();
            l.g(stickyHeader, "$this$stickyHeader");
            if ((iIntValue & 129) == 128 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                L.b(this.f36744a.f28938a, this.f36745b.getValue().booleanValue(), null, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p013ab.a.C0333a f36746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f36747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f36748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p013ab.a.C0333a, Unit> f36749d;

        public b(p013ab.a.C0333a c0333a, boolean z10, boolean z11, p308oi.l lVar) {
            this.f36746a = c0333a;
            this.f36747b = z10;
            this.f36748c = z11;
            this.f36749d = lVar;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                boolean z10 = !this.f36748c;
                interfaceC6988n2.P(-85953851);
                p308oi.l<p013ab.a.C0333a, Unit> lVar = this.f36749d;
                boolean zO = interfaceC6988n2.O(lVar);
                p013ab.a.C0333a c0333a = this.f36746a;
                boolean zO2 = zO | interfaceC6988n2.O(c0333a);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Y(lVar, c0333a, 1);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                L.a(c0333a, this.f36747b, z10, (p308oi.a) objA, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36750a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36750a = iArr;
        }
    }

    public static final void a(final p013ab.a.C0333a c0333a, final boolean z10, final boolean z11, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1714419470);
        int i11 = i10 | (c6994qI.O(c0333a) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.c(z11) ? 256 : 128) | (c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            i iVarH = O0.h(C2062f1.e(aVar2, 1.0f), M.f(c6994qI, R.dimen.margin_24), 0.0f, 2);
            c6994qI.P(1913602822);
            float f10 = z10 ? M.f(c6994qI, R.dimen.default_padding) : M.f36761j;
            c6994qI.Y(false);
            i iVarJ = O0.j(iVarH, 0.0f, f10, 0.0f, M.f36762k, 5);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            String str = c0333a.f28932c;
            if (str.length() == 0) {
                str = c0333a.f28933d;
            }
            String strB = str != null ? p055c9.c.b(str) : null;
            if (strB == null) {
                strB = "";
            }
            float f11 = M.l;
            C2301v2.a(strB, c0333a.f28935f, f11, null, c6994qI, BR.showDescription);
            M.c(C2062f1.s(aVar2, M.f(c6994qI, R.dimen.default_padding)), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35713q.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(c0333a.f28932c, null, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, xD, c6994qI, 0, 24576, 114682);
            c6994qI = c6994qI;
            c6994qI.P(-2070956961);
            String str2 = c0333a.f28934e;
            if (str2 != null && str2.length() != 0) {
                S5.b(c0333a.f28934e, null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((g) c6994qI.y(e10)).w.d(c6994qI), c6994qI, 0, 24576, 114682);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            M.c(C2062f1.s(aVar2, M.f(c6994qI, R.dimen.default_padding)), c6994qI);
            c(c0333a.f28936g, aVar, c6994qI, (i11 >> 6) & 112);
            c6994qI.Y(true);
            if (z11) {
                C1.a(O0.j(aVar2, M.f(c6994qI, R.dimen.default_padding) + M.f(c6994qI, R.dimen.margin_24) + f11, 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 10), M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(e11)).f35620G, c6994qI, 0, 0);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, z11, aVar, i10) { // from class: cb.K

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36731b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f36732c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f36733d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z12 = this.f36732c;
                    a aVar4 = this.f36733d;
                    L.a(this.f36730a, this.f36731b, z12, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String str, final boolean z10, i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z11;
        final i.a aVar2;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1485714588);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16) | BR.showDescription;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c6994q = c6994qI;
        } else {
            i.a aVar3 = i.a.f14365a;
            E1 e10 = n.f17009d;
            final long j10 = ((p036bc.a) c6994qI.y(e10)).f35659q;
            E1 e11 = C5675o0.f67966h;
            final float fA1 = ((O1.c) c6994qI.y(e11)).A1(M.f36757f);
            final float fA2 = ((O1.c) c6994qI.y(e11)).A1(M.f36758g);
            i iVarE = C2062f1.e(aVar3, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            Locale locale = Locale.getDefault();
            l.f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            l.f(upperCase, "toUpperCase(...)");
            X xD = ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI);
            long j11 = ((p036bc.a) c6994qI.y(e10)).f35614A;
            i iVarC2 = V0.L.c(C2062f1.e(aVar3, 1.0f), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 520191);
            c6994qI.P(2042280863);
            boolean zD = ((i11 & 112) == 32) | c6994qI.d(fA1) | c6994qI.f(j10) | c6994qI.d(fA2);
            Object objA = c6994qI.A();
            if (zD || objA == InterfaceC6988n.a.f86081a) {
                z11 = false;
                p308oi.l lVar = new p308oi.l() { // from class: cb.I
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        c drawWithContent = (c) obj;
                        l.g(drawWithContent, "$this$drawWithContent");
                        drawWithContent.Z1();
                        if (z10) {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.c() & 4294967295L)) - fA1;
                            long j12 = j10;
                            List listT = p042bi.o.t(new C2558y(j12), new C2558y(C2558y.b(j12, 0.0f)));
                            float f10 = fA2;
                            e.J1(drawWithContent, AbstractC2555v.a.g(listT, fIntBitsToFloat, fIntBitsToFloat + f10, 8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), 0.0f, null, null, 0, 120);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar);
                objA = lVar;
            } else {
                z11 = false;
            }
            c6994qI.Y(z11);
            aVar2 = aVar3;
            S5.b(upperCase, O0.j(O0.h(C1565w.b(S0.l.c(iVarC2, (p308oi.l) objA), j10, a0.f23213a), M.f(c6994qI, R.dimen.margin_24), 0.0f, 2), 0.0f, M.f36759h, 0.0f, M.f36760i, 5), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, z10, aVar2, i10) { // from class: cb.J

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36725a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36726b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i.a f36727c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z12 = this.f36726b;
                    i.a aVar5 = this.f36727c;
                    L.b(this.f36725a, z12, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(SocialProfileStatus socialProfileStatus, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        String strC;
        EnumC2295u3 enumC2295u3;
        p308oi.a<Unit> aVar2;
        C6994q c6994qI = interfaceC6988n.i(-860369649);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(socialProfileStatus) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            int[] iArr = c.f36750a;
            int i12 = iArr[socialProfileStatus.ordinal()];
            if (i12 == 1) {
                strC = W.c(c6994qI, -266316167, R.string.social_profile_state_following, c6994qI, false);
            } else if (i12 != 2) {
                strC = i12 != 3 ? W.c(c6994qI, -266306947, R.string.social_profile_state_not_following, c6994qI, false) : W.c(c6994qI, -266309162, R.string.social_profile_state_invite, c6994qI, false);
            } else {
                strC = W.c(c6994qI, -266312576, R.string.social_profile_state_follow_requested, c6994qI, false);
            }
            int i13 = iArr[socialProfileStatus.ordinal()];
            if (i13 != 1) {
                enumC2295u3 = i13 != 2 ? EnumC2295u3.Filled : EnumC2295u3.OutlinedSecondary;
            } else {
                enumC2295u3 = EnumC2295u3.OutlinedKey;
            }
            String str = strC;
            aVar2 = aVar;
            C2288t3.a(str, aVar2, null, false, 0L, enumC2295u3, c6994qI, i11 & 112, 28);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new D(socialProfileStatus, aVar2, i10);
        }
    }

    public static final void d(int i10, i iVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n) {
        int i11;
        p308oi.a aVar2;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1410874115);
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
            aVar2 = aVar;
        } else {
            i iVarF = O0.f(C1565w.b(iVar, p411u1.a.a(c6994qI, R.color.background_color), a0.f23213a), M.f(c6994qI, R.dimen.larger_margin));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarF, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar4 = i.a.f14365a;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994qI);
            String strS = O1.q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_title);
            E1 e10 = n.f17010e;
            S5.b(strS, C2062f1.e(aVar4, 1.0f), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35703f.d(c6994qI), c6994qI, 48, 0, 130040);
            M.c(C2062f1.f(aVar4, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            S5.b(O1.q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_body), O0.h(C2062f1.e(aVar4, 1.0f), M.f(c6994qI, R.dimen.larger_margin), 0.0f, 2), p411u1.a.a(c6994qI, R.color.system_gray), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 0, 130040);
            M.c(C2062f1.f(aVar4, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            String strS2 = O1.q.s(c6994qI, R.string.connection_loss_btn_text);
            X xD = ((g) c6994qI.y(e10)).f35716t.d(c6994qI);
            long jA = p411u1.a.a(c6994qI, R.color.color_primary);
            i iVarH = O0.h(C2062f1.e(aVar4, 1.0f), M.f(c6994qI, R.dimen.larger_margin), 0.0f, 2);
            c6994qI.P(-463921889);
            boolean z10 = (i12 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                aVar2 = aVar;
                objA = new C2145t(aVar2, 2);
                c6994qI.t(objA);
            } else {
                aVar2 = aVar;
            }
            c6994qI.Y(false);
            S5.b(strS2, U.c(iVarH, false, null, null, (p308oi.a) objA, 15), jA, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 130040);
            c6994q = c6994qI;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994q);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new H(aVar2, iVar, i10);
        }
    }

    public static final void e(final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final List<? extends p013ab.a> contactItems, final p308oi.a<Unit> onBackClick, final p308oi.a<Unit> onNextClick, final p308oi.a<Unit> onRetry, final p308oi.l<? super p013ab.a.C0333a, Unit> onFollowClick, InterfaceC6988n interfaceC6988n, final int i10) {
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.b bVar;
        boolean z15;
        X xD;
        int i11;
        i.a aVar;
        boolean z16;
        boolean z17;
        l.g(contactItems, "contactItems");
        l.g(onBackClick, "onBackClick");
        l.g(onNextClick, "onNextClick");
        l.g(onRetry, "onRetry");
        l.g(onFollowClick, "onFollowClick");
        C6994q c6994qI = interfaceC6988n.i(-1653331802);
        int i12 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.c(z11) ? 32 : 16) | (c6994qI.c(z12) ? 256 : 128) | (c6994qI.c(z13) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z14) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(contactItems) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onBackClick) ? 1048576 : 524288) | (c6994qI.C(onNextClick) ? 8388608 : 4194304) | (c6994qI.C(onRetry) ? 67108864 : 33554432) | (c6994qI.C(onFollowClick) ? 536870912 : 268435456);
        if ((i12 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            i iVarD = C2062f1.d(aVar2, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarD2 = C2062f1.d(aVar2, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            i iVarJ = O0.j(iVarD2, 0.0f, 0.0f, 0.0f, x1.b(w1.a.c(c6994qI).f18873g, c6994qI).a(), 7);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a2);
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(-280434178);
            if (z10) {
                Ba.C c10 = Ba.C.f988a;
                float f10 = M.f36752a;
                T0 t9 = new T0(f10, f10, f10, f10);
                c0784a = c0784a2;
                bVar = bVar2;
                z15 = false;
                c10.f(C2062f1.n(aVar2, ((p036bc.l) c6994qI.y(n.f17008c)).f35834t), t9, O1.q.s(c6994qI, R.string.navigate_up), p350r0.a.a(), null, onBackClick, c6994qI, ((i12 >> 3) & 458752) | 1572912, 16);
            } else {
                c0784a = c0784a2;
                bVar = bVar2;
                z15 = false;
            }
            c6994qI.Y(z15);
            String strS = O1.q.s(c6994qI, R.string.social_find_and_follow_friends);
            if (z10) {
                c6994qI.P(-102602736);
                xD = ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI);
                c6994qI.Y(z15);
            } else {
                c6994qI.P(-102497770);
                xD = ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI);
                c6994qI.Y(z15);
            }
            X x10 = xD;
            E1 e10 = n.f17009d;
            S5.b(strS, O0.i(C2062f1.e(aVar2, 1.0f), M.f(c6994qI, R.dimen.margin_24), z10 ? M.f36753b : M.f36754c, M.f(c6994qI, R.dimen.margin_24), M.f36755d), ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, c6994qI, 0, 0, 131064);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z14) {
                c6994qI.P(-101780461);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                i11 = i12;
                d((i11 >> 24) & 14, C2062f1.e(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), onRetry, c6994qI);
                c6994qI.Y(false);
            } else {
                i11 = i12;
                c6994qI.P(-101456790);
                U.L lA = O.a(0, c6994qI, 3);
                c6994qI.P(-280367601);
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = f.f(new C2141o(lA, 4));
                    c6994qI.t(objA);
                }
                final D1 d10 = (D1) objA;
                c6994qI.Y(false);
                T0 t0B = O0.b(0.0f, 0.0f, 0.0f, M.f36756e, 7);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                i iVarC3 = V0.L.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
                c6994qI.P(-280348823);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new A2(2);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                i iVarC4 = S0.l.c(iVarC3, (p308oi.l) objA2);
                c6994qI.P(-280330433);
                boolean zC = ((1879048192 & i11) == 536870912) | ((i11 & 7168) == 2048) | c6994qI.C(contactItems);
                Object objA3 = c6994qI.A();
                if (zC || objA3 == c0912a) {
                    objA3 = new p308oi.l() { // from class: cb.E
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U.E LazyColumn = (U.E) obj;
                            l.g(LazyColumn, "$this$LazyColumn");
                            if (z13) {
                                U.E.f(LazyColumn, null, C3154c.f36942a, 3);
                            }
                            List list = contactItems;
                            int i13 = 0;
                            for (Object obj2 : list) {
                                int i14 = i13 + 1;
                                if (i13 < 0) {
                                    p042bi.o.z();
                                    throw null;
                                }
                                p013ab.a aVar4 = (p013ab.a) obj2;
                                p013ab.a aVar5 = (p013ab.a) v.e0(i13 - 1, list);
                                p013ab.a aVar6 = (p013ab.a) v.e0(i14, list);
                                boolean z18 = aVar5 instanceof ab.a.b;
                                boolean z19 = aVar6 == null || (aVar6 instanceof ab.a.b);
                                if (aVar4 instanceof ab.a.b) {
                                    LazyColumn.e(b.e("header_", ((ab.a.b) aVar4).f28938a), new H0.h(1567822410, new L.a((ab.a.b) aVar4, d10), true));
                                } else {
                                    if (!(aVar4 instanceof p013ab.a.C0333a)) {
                                        throw new p020ai.n();
                                    }
                                    U.E.f(LazyColumn, ((p013ab.a.C0333a) aVar4).f28930a, new H0.h(-935806553, new L.b((p013ab.a.C0333a) aVar4, z18, z19, onFollowClick), true), 2);
                                }
                                i13 = i14;
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                C2403c.a(iVarC4, lA, t0B, null, null, null, false, null, (p308oi.l) objA3, c6994qI, BR.showDescription, 504);
                c6994qI.Y(false);
            }
            c6994qI.P(-280264925);
            if (z12) {
                z16 = true;
                aVar = aVar2;
                C2293u1.a(O1.q.s(c6994qI, z10 ? R.string.next : R.string.done), onNextClick, C2062f1.e(O0.f(aVar2, M.f(c6994qI, R.dimen.default_padding)), 1.0f), null, ((p036bc.a) c6994qI.y(e10)).l, ((p036bc.a) c6994qI.y(e10)).f35623J, ((g) c6994qI.y(n.f17010e)).l, false, c6994qI, (i11 >> 18) & 112, BR.explanation);
                c6994qI = c6994qI;
            } else {
                aVar = aVar2;
                z16 = true;
            }
            c6994qI.Y(false);
            c6994qI.Y(z16);
            c6994qI.P(-2105919502);
            if (z11) {
                i iVarB = C1565w.b(C2062f1.d(aVar, 1.0f), p411u1.a.a(c6994qI, R.color.translucent_dark_30), a0.f23213a);
                c6994qI.P(-2105912559);
                Object objA4 = c6994qI.A();
                if (objA4 == c0912a) {
                    z17 = false;
                    objA4 = new F(0);
                    c6994qI.t(objA4);
                } else {
                    z17 = false;
                }
                c6994qI.Y(z17);
                i iVarC5 = U.c(iVarB, false, null, null, (p308oi.a) objA4, 14);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, z17);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                i iVarC6 = h.c(iVarC5, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T3, eVar, c6994qI);
                C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC6, dVar, c6994qI);
                C6522w3.a(null, C2558y.f23307e, 0.0f, 0L, 0, 0.0f, c6994qI, 48, 61);
                c6994qI.Y(z16);
            }
            c6994qI.Y(false);
            c6994qI.Y(z16);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, z11, z12, z13, z14, contactItems, onBackClick, onNextClick, onRetry, onFollowClick, i10) { // from class: cb.G

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f36697a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36698b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f36699c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f36700d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f36701e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ List f36702f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ a f36703g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ a f36704h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ a f36705j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36706k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar4 = this.f36705j;
                    p308oi.l lVar = this.f36706k;
                    L.e(this.f36697a, this.f36698b, this.f36699c, this.f36700d, this.f36701e, this.f36702f, this.f36703g, this.f36704h, aVar4, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
