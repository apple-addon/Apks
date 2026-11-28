package p057cb;

import D1.f;
import D1.o;
import D1.p;
import E1.M;
import G1.c;
import J3.C1366x;
import K.A0;
import K.C1565w;
import K.U;
import K.i1;
import K1.i;
import K1.l;
import O0.e;
import O0.h;
import O1.q;
import Rb.j;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.w1;
import S.x1;
import Sb.C2293u1;
import V0.C2558y;
import V0.a0;
import V0.e0;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.WeakHashMap;
import kotlin.Unit;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.InterfaceC7028p;
import p507z1.L;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P0 {
    public static final void a(final a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(747205262);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String strS = q.s(c6994qI, R.string.whats_new_legal_social);
            String strS2 = q.s(c6994qI, R.string.gdpr_button_title);
            long jA = p411u1.a.a(c6994qI, R.color.system_gray);
            long jA2 = p411u1.a.a(c6994qI, R.color.color_primary);
            X xD = ((g) c6994qI.y(n.f17010e)).w.c(c6994qI).d(c6994qI);
            c6994qI.P(-533594928);
            C7015c.b bVar = new C7015c.b();
            int iH = bVar.h(new L(jA, 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (l) null, (c) null, 0L, (i) null, (e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE));
            try {
                bVar.c(strS + " ");
                Unit unit = Unit.f62964a;
                bVar.f(iH);
                c6994qI.P(-930082562);
                boolean z10 = (i11 & 14) == 4;
                Object objA = c6994qI.A();
                if (z10 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new InterfaceC7028p() { // from class: cb.N0
                        @Override // p507z1.InterfaceC7028p
                        public final void a(AbstractC7027o it) {
                            kotlin.jvm.internal.l.g(it, "it");
                            aVar.invoke();
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int iG = bVar.g(new AbstractC7027o.a("PRIVACY", null, (InterfaceC7028p) objA));
                try {
                    int iH2 = bVar.h(new L(jA2, 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (l) null, (c) null, 0L, i.f9875b, (e0) null, 61438));
                    try {
                        bVar.c(strS2);
                        bVar.f(iH2);
                        bVar.f(iG);
                        C7015c c7015cI = bVar.i();
                        c6994qI.Y(false);
                        e.a aVar2 = O0.c.a.f14350m;
                        O0.i.a aVar3 = O0.i.a.f14365a;
                        O0.i iVarJ = O0.j(C2062f1.e(aVar3, 1.0f), 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 13);
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, c6994qI, 48);
                        int iHashCode = Long.hashCode(c6994qI.f86140T);
                        J0 j0T = c6994qI.T();
                        O0.i iVarC = h.c(iVarJ, c6994qI);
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
                        A0.a(p411u1.c.a(R.drawable.ic_welcome_privacy, c6994qI, 6), null, O0.j(aVar3, 0.0f, 0.0f, 0.0f, M.f(c6994qI, R.dimen.smaller_margin_4), 7), null, null, 0.0f, null, c6994qI, 56, 120);
                        S5.c(c7015cI, O0.h(aVar3, 0.0f, M.f(c6994qI, R.dimen.smaller_margin_12), 1), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, X.a(xD, 0L, C3174m.f37069a, null, null, 0L, null, 0, 0L, null, null, 0, 16777213), c6994qI, 0, 0, 262140);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                    } catch (Throwable th2) {
                        bVar.f(iH2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    bVar.f(iG);
                    throw th3;
                }
            } catch (Throwable th4) {
                bVar.f(iH);
                throw th4;
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: cb.O0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    P0.a(aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String name, final String handle, final Comparable comparable, final boolean z10, final a onDismissClick, final a onNextClick, final a onPrivacyLinkClick, final a onPhotoClick, final p308oi.l onNameChange, final p308oi.l onHandleChange, final p308oi.p onValidityChanged, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(handle, "handle");
        kotlin.jvm.internal.l.g(onDismissClick, "onDismissClick");
        kotlin.jvm.internal.l.g(onNextClick, "onNextClick");
        kotlin.jvm.internal.l.g(onPrivacyLinkClick, "onPrivacyLinkClick");
        kotlin.jvm.internal.l.g(onPhotoClick, "onPhotoClick");
        kotlin.jvm.internal.l.g(onNameChange, "onNameChange");
        kotlin.jvm.internal.l.g(onHandleChange, "onHandleChange");
        kotlin.jvm.internal.l.g(onValidityChanged, "onValidityChanged");
        C6994q c6994qI = interfaceC6988n.i(664959363);
        int i11 = i10 | (c6994qI.O(name) ? 4 : 2) | (c6994qI.O(handle) ? 32 : 16) | (c6994qI.C(comparable) ? 256 : 128) | (c6994qI.c(z10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onDismissClick) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onNextClick) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onPrivacyLinkClick) ? 1048576 : 524288) | (c6994qI.C(onPhotoClick) ? 8388608 : 4194304) | (c6994qI.C(onNameChange) ? 67108864 : 33554432) | (c6994qI.C(onHandleChange) ? 536870912 : 268435456);
        if ((306783379 & i11) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarE, c6994qI);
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
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            O0.i iVarJ = O0.j(iVarD, 0.0f, 0.0f, 0.0f, x1.b(w1.a.c(c6994qI).f18873g, c6994qI).a(), 7);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar3 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = h.c(iVarJ, c6994qI);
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
            O0.i iVarF = O0.f(C2062f1.e(aVar, 1.0f), Q0.f36783a);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14341c, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = h.c(iVarF, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            Ba.C.f988a.f(C2062f1.n(aVar, ((p036bc.l) c6994qI.y(n.f17008c)).f35834t), null, q.s(c6994qI, R.string.ax_close_button), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, onDismissClick, c6994qI, ((i11 << 3) & 458752) | 1572864, 18);
            c6994qI.Y(true);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarH = O0.h(i1.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), i1.b(c6994qI), true, true), M.f(c6994qI, R.dimen.margin_24), 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T4, eVar, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC4, dVar, c6994qI);
            String strS = q.s(c6994qI, R.string.amf_profile_setup_title);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35699b.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(strS, O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, Q0.f36784b, 7), ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 48, 0, 131064);
            int i12 = i11 >> 15;
            C3197y.a(name, handle, comparable, onNameChange, onHandleChange, onPhotoClick, onValidityChanged, C2062f1.e(aVar, 1.0f), c6994qI, (i11 & 14) | 12582912 | (i11 & 112) | (i11 & 896) | (i12 & 7168) | (i12 & 57344) | ((i11 >> 6) & 458752) | 1572864);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994qI);
            a(onPrivacyLinkClick, c6994qI, (i11 >> 18) & 14);
            C2293u1.a(q.s(c6994qI, R.string.btn_continue_find_contacts), onNextClick, C2062f1.e(O0.h(aVar, 0.0f, M.f(c6994qI, R.dimen.default_padding), 1), 1.0f), null, ((p036bc.a) c6994qI.y(e11)).l, ((p036bc.a) c6994qI.y(e11)).f35623J, ((g) c6994qI.y(e10)).l, false, c6994qI, (i11 >> 12) & 112, BR.explanation);
            c6994q = c6994qI;
            c6994q.Y(true);
            c6994q.Y(true);
            c6994q.P(-937914130);
            if (z10) {
                O0.i iVarB = C1565w.b(C2062f1.d(aVar, 1.0f), p411u1.a.a(c6994q, R.color.translucent_dark_30), a0.f23213a);
                c6994q.P(-937907187);
                Object objA = c6994q.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new j(5);
                    c6994q.t(objA);
                }
                c6994q.Y(false);
                O0.i iVarC5 = U.c(iVarB, false, null, null, (a) objA, 14);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode5 = Long.hashCode(c6994q.f86140T);
                J0 j0T5 = c6994q.T();
                O0.i iVarC6 = h.c(iVarC5, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D3, cVar, c6994q);
                H1.c(j0T5, eVar, c6994q);
                C1366x.f(iHashCode5, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC6, dVar, c6994q);
                C6522w3.a(null, C2558y.f23307e, 0.0f, 0L, 0, 0.0f, c6994q, 48, 61);
                c6994q = c6994q;
                c6994q.Y(true);
            }
            c6994q.Y(false);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(name, handle, comparable, z10, onDismissClick, onNextClick, onPrivacyLinkClick, onPhotoClick, onNameChange, onHandleChange, onValidityChanged, i10) { // from class: cb.M0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36763a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f36764b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Comparable f36765c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f36766d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f36767e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ a f36768f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ a f36769g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ a f36770h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36771j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36772k;
                public final /* synthetic */ p308oi.p l;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.l lVar2 = this.f36772k;
                    p308oi.p pVar = this.l;
                    P0.b(this.f36763a, this.f36764b, this.f36765c, this.f36766d, this.f36767e, this.f36768f, this.f36769g, this.f36770h, this.f36771j, lVar2, pVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
