package p057cb;

import E1.M;
import Gj.A;
import Gj.B;
import I.b1;
import J3.C1366x;
import K.C1565w;
import K.U;
import Kf.f;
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
import S.w1;
import S.y1;
import Sb.C2208i;
import Sb.C2229l;
import U.C2403c;
import U.InterfaceC2404d;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.a0;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.viewmodel.b;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import p003a0.g;
import p003a0.h;
import p079db.d;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.r;
import p446w0.C6522w3;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: cb.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3177n0 {

    /* JADX INFO: renamed from: cb.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f37081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.d f37082b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(l<? super String, Unit> lVar, p079db.d dVar) {
            this.f37081a = lVar;
            this.f37082b = dVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f37081a.invoke(this.f37082b.f56706a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.n0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f37083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.d f37084b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(l<? super String, Unit> lVar, p079db.d dVar) {
            this.f37083a = lVar;
            this.f37084b = dVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f37083a.invoke(this.f37084b.f56706a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.n0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b1 f37085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f37086b;

        public c(b1 b1Var, List list) {
            this.f37085a = b1Var;
            this.f37086b = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            return this.f37085a.invoke(this.f37086b.get(num.intValue()));
        }
    }

    /* JADX INFO: renamed from: cb.n0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f37087a;

        public d(List list) {
            this.f37087a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f37087a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: cb.n0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f37088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l f37089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l f37090c;

        public e(List list, l lVar, l lVar2) {
            this.f37088a = list;
            this.f37089b = lVar;
            this.f37090c = lVar2;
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
                p079db.d dVar = (p079db.d) this.f37088a.get(iIntValue);
                interfaceC6988n2.P(1686782058);
                interfaceC6988n2.P(747152147);
                l lVar = this.f37089b;
                boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(dVar);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new a(lVar, dVar);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar = (p308oi.a) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(747154291);
                l lVar2 = this.f37090c;
                boolean zO2 = interfaceC6988n2.O(lVar2) | interfaceC6988n2.O(dVar);
                Object objA2 = interfaceC6988n2.A();
                if (zO2 || objA2 == c0912a) {
                    objA2 = new b(lVar2, dVar);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                C3177n0.c(dVar, aVar, (p308oi.a) objA2, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final int i10, final float f10, final long j10, final String str, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1874992537);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(aVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            i iVarC = U.c(C1565w.b(f.f(C2062f1.n(aVar2, C3172l.f37055h), h.f28635a), j10, a0.f23213a), false, null, null, aVar, 15);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            R1.b(p411u1.c.a(i10, c6994qI, i12 & 14), str, C2062f1.n(aVar2, f10), C2558y.f23307e, c6994qI, 3080 | ((i12 >> 6) & 112), 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.l0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    String str2 = str;
                    a aVar4 = aVar;
                    C3177n0.a(i10, f10, j10, str2, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(String str, String str2, InterfaceC6988n interfaceC6988n, int i10) {
        String strValueOf;
        C6994q c6994qI = interfaceC6988n.i(-503163429);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarN = C2062f1.n(aVar, C3172l.f37052e);
            g gVar = h.f28635a;
            i iVarA = C1565w.a(f.f(iVarN, gVar), AbstractC2555v.a.g(p042bi.o.t(new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_end)), new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (str2 != null) {
                c6994qI.P(637580237);
                Y5.r.b(str2, null, f.f(C2062f1.d(aVar, 1.0f), gVar), InterfaceC5453k.a.f64979a, null, c6994qI, ((i11 >> 3) & 14) | 1572912, 4024);
                c6994qI.Y(false);
            } else {
                c6994qI.P(637867638);
                List listA0 = A.a0(A.k0(str).toString(), new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(B.n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)))) : "";
                }
                S5.b(strValueOf, null, C2558y.f23307e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35706i.d(c6994qI), c6994qI, BR.showDescription, 0, 131066);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3175m0(i10, 0, str, str2);
        }
    }

    public static final void c(final p079db.d dVar, final p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        final p308oi.a<Unit> aVar3;
        C6994q c6994qI = interfaceC6988n.i(1736195769);
        int i11 = i10 | (c6994qI.O(dVar) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.C(aVar2) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar2;
        } else {
            i.a aVar4 = i.a.f14365a;
            i iVarG = O0.g(C2062f1.e(aVar4, 1.0f), C3172l.f37049b, C3172l.f37051d);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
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
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            b(dVar.f56707b, dVar.f56709d, c6994qI, 0);
            M.c(C2062f1.s(aVar4, C3172l.f37053f), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar2, c6994qI);
            E1 e10 = n.f17010e;
            X xD = ((p036bc.g) c6994qI.y(e10)).f35710n.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(dVar.f56707b, null, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, xD, c6994qI, 0, 24960, 110586);
            c6994qI.P(1007845048);
            String str = dVar.f56708c;
            if (str != null && str.length() != 0) {
                S5.b("@".concat(str), null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 24960, 110586);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            float f10 = C3172l.f37054g;
            M.c(C2062f1.s(aVar4, f10), c6994qI);
            a(R.drawable.ic_actionsheet_check, C3172l.f37056i, ((p036bc.a) c6994qI.y(e11)).f35652i, q.s(c6994qI, R.string.social_profile_follow_request_action_approve), aVar, c6994qI, ((i11 << 9) & 57344) | 54);
            M.c(C2062f1.s(aVar4, f10), c6994qI);
            aVar3 = aVar2;
            a(R.drawable.ic_social_card_close, C3172l.f37057j, ((p036bc.a) c6994qI.y(e11)).f35651h, q.s(c6994qI, R.string.social_profile_follow_request_action_decline), aVar3, c6994qI, ((i11 << 6) & 57344) | 54);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar, aVar3, i10) { // from class: cb.k0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f37043b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f37044c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar6 = this.f37043b;
                    a aVar7 = this.f37044c;
                    C3177n0.c(this.f37042a, aVar6, aVar7, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final boolean z10, final p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        final p308oi.a<Unit> aVar3;
        C6994q c6994qI = interfaceC6988n.i(-1133916377);
        int i11 = (c6994qI.c(z10) ? 4 : 2) | i10 | (c6994qI.C(aVar) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar2) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar2;
        } else {
            i iVarE = C2062f1.e(i.a.f14365a, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            i iVarH = O0.h(C2062f1.f(y1.c(iVarE, w1.a.c(c6994qI).f18872f), C3172l.f37048a), C3172l.f37049b, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2208i.a(C3158e.f36970a, aVar, false, 0L, c6994qI, (i11 & 112) | 6, 12);
            c6994qI.P(1477080664);
            if (z10) {
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C2076l.a(new C2100x0(1.0f, true), c6994qI, 0);
                aVar3 = aVar2;
                C2229l.a(q.s(c6994qI, R.string.social_profile_follow_request_action_approve_all), aVar3, null, false, ((p036bc.a) c6994qI.y(n.f17009d)).f35623J, null, c6994qI, (i11 >> 3) & 112);
                c6994qI = c6994qI;
            } else {
                aVar3 = aVar2;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.j0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    a aVar5 = aVar;
                    a aVar6 = aVar3;
                    C3177n0.d(z10, aVar5, aVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final com.apple.android.music.social.viewmodel.b uiState, final p308oi.a<Unit> onBack, final l<? super String, Unit> onApprove, final l<? super String, Unit> onDecline, final p308oi.a<Unit> onApproveAll, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        kotlin.jvm.internal.l.g(uiState, "uiState");
        kotlin.jvm.internal.l.g(onBack, "onBack");
        kotlin.jvm.internal.l.g(onApprove, "onApprove");
        kotlin.jvm.internal.l.g(onDecline, "onDecline");
        kotlin.jvm.internal.l.g(onApproveAll, "onApproveAll");
        C6994q c6994qI = interfaceC6988n.i(978117519);
        int i11 = i10 | (c6994qI.O(uiState) ? 4 : 2) | (c6994qI.C(onBack) ? 32 : 16) | (c6994qI.C(onApprove) ? 256 : 128) | (c6994qI.C(onDecline) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onApproveAll) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarB = C1565w.b(C2062f1.d(aVar, 1.0f), p411u1.a.a(c6994qI, R.color.background_color), a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            boolean z11 = uiState instanceof com.apple.android.music.social.viewmodel.b.d;
            d(z11, onBack, onApproveAll, c6994qI, (i11 & 112) | ((i11 >> 6) & 896));
            if (uiState instanceof com.apple.android.music.social.viewmodel.b.c) {
                c6994qI.P(-1519414230);
                i iVarD = C2062f1.d(aVar, 1.0f);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                i iVarC2 = O0.h.c(iVarD, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                z10 = true;
                C6522w3.a(null, ((p036bc.a) c6994qI.y(n.f17009d)).f35623J, 0.0f, 0L, 0, 0.0f, c6994qI, 0, 61);
                c6994qI.Y(true);
                c6994qI.Y(false);
            } else if (z11) {
                c6994qI.P(-1519136098);
                i iVarD2 = C2062f1.d(aVar, 1.0f);
                float f10 = C3172l.f37048a;
                T0 t0A = O0.a(0.0f, 1);
                c6994qI.P(-1850113336);
                boolean z12 = ((i11 & 896) == 256) | ((i11 & 14) == 4) | ((i11 & 7168) == 2048);
                Object objA = c6994qI.A();
                if (z12 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new l() { // from class: cb.h0
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U.E LazyColumn = (U.E) obj;
                            kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                            List<d> list = ((b.d) uiState).f50513a;
                            LazyColumn.b(list.size(), new C3177n0.c(new b1(3), list), new C3177n0.d(list), new H0.h(802480018, new C3177n0.e(list, onApprove, onDecline), true));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                z10 = true;
                C2403c.a(iVarD2, null, t0A, null, null, null, false, null, (l) objA, c6994qI, BR.showMoreOptionsButton, 506);
                c6994qI = c6994qI;
                c6994qI.Y(false);
            } else {
                z10 = true;
                if (!(uiState instanceof com.apple.android.music.social.viewmodel.b.a) && !(uiState instanceof com.apple.android.music.social.viewmodel.b.C0609b)) {
                    throw J3.A.a(-1850129798, c6994qI, false);
                }
                c6994qI.P(-1518479549);
                C2076l.a(C2062f1.d(aVar, 1.0f), c6994qI, 6);
                c6994qI.Y(false);
            }
            c6994qI.Y(z10);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(onBack, onApprove, onDecline, onApproveAll, i10) { // from class: cb.i0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f37016b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ l f37017c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ l f37018d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f37019e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    l lVar = this.f37018d;
                    a aVar3 = this.f37019e;
                    C3177n0.e(this.f37015a, this.f37016b, this.f37017c, lVar, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
