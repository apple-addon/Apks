package p057cb;

import E1.M;
import J3.C1344j;
import J3.C1366x;
import K.C1565w;
import K.U;
import Kf.f;
import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Q.k;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.S;
import V0.i0;
import Y5.r;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p024b0.J;
import p024b0.T0;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p446w0.B5;
import p446w0.C6510u5;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: renamed from: cb.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3197y {
    public static final void a(final String name, final String handle, final Comparable comparable, final l onNameChange, l lVar, final a onPhotoClick, final p onValidityChanged, final i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        l onHandleChange = lVar;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(handle, "handle");
        kotlin.jvm.internal.l.g(onNameChange, "onNameChange");
        kotlin.jvm.internal.l.g(onHandleChange, "onHandleChange");
        kotlin.jvm.internal.l.g(onPhotoClick, "onPhotoClick");
        kotlin.jvm.internal.l.g(onValidityChanged, "onValidityChanged");
        C6994q c6994qI = interfaceC6988n.i(-867895002);
        int i11 = (c6994qI.O(name) ? 4 : 2) | i10 | (c6994qI.O(handle) ? 32 : 16) | (c6994qI.C(comparable) ? 256 : 128);
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onNameChange) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onHandleChange) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(onPhotoClick) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(onValidityChanged) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.O(iVar) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Unit unit = Unit.f62964a;
            c6994qI.P(-185773522);
            int i12 = 3670016 & i11;
            int i13 = i11 & 14;
            int i14 = i11 & 112;
            boolean z10 = (i12 == 1048576) | (i13 == 4) | (i14 == 32);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new C3191v(onValidityChanged, name, handle, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(unit, (p) objA, c6994qI);
            i iVarE = C2062f1.e(iVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            b(comparable, onPhotoClick, c6994qI, ((i11 >> 6) & 14) | ((i11 >> 12) & 112));
            i.a aVar2 = i.a.f14365a;
            M.c(C2062f1.f(aVar2, C3199z.f37190b), c6994qI);
            String strS = q.s(c6994qI, R.string.account_edit_hint_name);
            T0 t9 = new T0(2, 1, 0, 122);
            i iVarE2 = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(544193453);
            boolean z11 = (i14 == 32) | ((i11 & 7168) == 2048) | (i12 == 1048576);
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                objA2 = new l() { // from class: cb.p
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        String newValue = (String) obj;
                        kotlin.jvm.internal.l.g(newValue, "newValue");
                        String strSubstring = newValue.substring(0, newValue.offsetByCodePoints(0, Math.min(64, newValue.codePointCount(0, newValue.length()))));
                        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                        onNameChange.invoke(strSubstring);
                        onValidityChanged.invoke(Boolean.valueOf(strSubstring.length() > 0), Boolean.valueOf(handle.length() > 0));
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            int i15 = i11;
            c(name, (l) objA2, strS, iVarE2, null, t9, c6994qI, i13 | 3072, 16);
            M.c(C2062f1.f(aVar2, C3199z.f37191c), c6994qI);
            String strS2 = q.s(c6994qI, R.string.account_edit_hint_nickname);
            T0 t10 = new T0(0, 1, 0, 122);
            i iVarE3 = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(544220684);
            boolean z12 = (i12 == 1048576) | ((i15 & 57344) == 16384) | (i13 == 4);
            Object objA3 = c6994qI.A();
            if (z12 || objA3 == c0912a) {
                onHandleChange = lVar;
                objA3 = new C3182q(onHandleChange, onValidityChanged, name);
                c6994qI.t(objA3);
            } else {
                onHandleChange = lVar;
            }
            c6994qI.Y(false);
            c(handle, (l) objA3, strS2, iVarE3, C3152b.f36901a, t10, c6994qI, ((i15 >> 3) & 14) | 27648, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final l lVar2 = onHandleChange;
            s0A0.f85921d = new p() { // from class: cb.r
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    p pVar = onValidityChanged;
                    i iVar2 = iVar;
                    C3197y.a(name, handle, comparable, onNameChange, lVar2, onPhotoClick, pVar, iVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final Comparable comparable, final a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.C0784a c0784a;
        C6994q c6994q;
        InterfaceC5563g.a.c cVar;
        C6994q c6994qI = interfaceC6988n.i(-698849450);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(comparable) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            S sG = AbstractC2555v.a.g(p042bi.o.t(new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_end)), new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14);
            i.a aVar2 = i.a.f14365a;
            i iVarA = C1565w.a(f.f(C2062f1.n(aVar2, C3199z.f37189a), p003a0.h.f28635a), sG, null, 6);
            c6994qI.P(-1994178059);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3185s(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarC = U.c(iVarA, false, null, null, (a) objA, 15);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(1923957351);
            if (comparable != null) {
                eVar = eVar2;
                c0784a = c0784a2;
                c6994q = c6994qI;
                cVar = cVar2;
                r.b(comparable, q.s(c6994qI, R.string.profile_picture), C2062f1.d(aVar2, 1.0f), InterfaceC5453k.a.f64979a, null, c6994q, (i11 & 14) | 1573248, 4024);
            } else {
                eVar = eVar2;
                c0784a = c0784a2;
                c6994q = c6994qI;
                cVar = cVar2;
            }
            c6994q.Y(false);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994q, 48);
            int iHashCode2 = Long.hashCode(c6994q.f86140T);
            J0 j0T2 = c6994q.T();
            i iVarC3 = h.c(aVar2, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar3);
            } else {
                c6994q.r();
            }
            H1.c(c2103zA, cVar, c6994q);
            H1.c(j0T2, eVar, c6994q);
            C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC3, dVar, c6994q);
            Z0.c cVarA = p411u1.c.a(R.drawable.social_camera_glyph, c6994q, 6);
            String strS = q.s(c6994q, R.string.select_profile_photo_dialog_title);
            long j10 = C2558y.f23307e;
            R1.b(cVarA, strS, null, j10, c6994q, 3080, 4);
            S5.b(q.s(c6994q, R.string.add_photo), null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994q.y(n.f17010e)).f35720y.d(c6994q), c6994q, BR.showDescription, 0, 131066);
            c6994q.Y(true);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C3197y.b(comparable, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, l lVar, String str2, i iVar, H0.h hVar, T0 t9, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        l lVar2;
        String str3;
        i iVar2;
        H0.h hVar2;
        H0.h hVar3;
        Object objD;
        C6994q c6994q;
        H0.h hVar4;
        S0 s0A0;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(-1697229191);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            lVar2 = lVar;
            i12 |= c6994qI.C(lVar2) ? 32 : 16;
        } else {
            lVar2 = lVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            str3 = str2;
            i12 |= c6994qI.O(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        if ((i10 & 3072) == 0) {
            iVar2 = iVar;
            i12 |= c6994qI.O(iVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            iVar2 = iVar;
        }
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                hVar2 = hVar;
                i12 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((196608 & i10) != 0) {
                if (c6994qI.O(t9)) {
                    i13 = 131072;
                } else {
                    i13 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i13;
            }
            if ((74899 & i12) == 74898 || !c6994qI.j()) {
                if (i14 != 0) {
                    hVar3 = null;
                } else {
                    hVar3 = hVar2;
                }
                c6994qI.P(-1607157859);
                B5 b10 = B5.f78004a;
                long j10 = C2558y.f23310h;
                E1 e10 = n.f17009d;
                H0.h hVar5 = hVar3;
                int i15 = i12;
                C6510u5 c6510u5D = B5.d(((p036bc.a) c6994qI.y(e10)).f35667z, ((p036bc.a) c6994qI.y(e10)).f35667z, j10, j10, 0L, 0L, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).f35620G, 0L, 0L, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, 0L, ((p036bc.a) c6994qI.y(e10)).f35667z, ((p036bc.a) c6994qI.y(e10)).f35614A, c6994qI, 2122311372, 4047);
                objD = J3.C.d(246298442, c6994qI, false);
                if (objD == InterfaceC6988n.a.f86081a) {
                    objD = C1344j.c(c6994qI);
                }
                k kVar = (k) objD;
                c6994qI.Y(false);
                J.b(str, lVar2, iVar2, false, X.a(((g) c6994qI.y(n.f17010e)).l.d(c6994qI), ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214), t9, null, true, 0, 0, null, null, kVar, new i0(((p036bc.a) c6994qI.y(e10)).f35623J), H0.i.c(-1559532324, true, new C3195x(str, kVar, hVar5, c6510u5D, str3), c6994qI), c6994qI, (i15 & 14) | 100663296 | (i15 & 112) | ((i15 >> 3) & 896) | (3670016 & (i15 << 3)), 199680, 7832);
                c6994q = c6994qI;
                hVar4 = hVar5;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                hVar4 = hVar2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C3189u(str, lVar, str2, iVar, hVar4, t9, i10, i11);
            }
        }
        i12 |= 24576;
        hVar2 = hVar;
        if ((196608 & i10) != 0) {
            if (c6994qI.O(t9)) {
                i13 = 131072;
            } else {
                i13 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i13;
        }
        if ((74899 & i12) == 74898) {
            if (i14 != 0) {
                hVar3 = null;
            } else {
                hVar3 = hVar2;
            }
            c6994qI.P(-1607157859);
            B5 b11 = B5.f78004a;
            long j11 = C2558y.f23310h;
            E1 e11 = n.f17009d;
            H0.h hVar6 = hVar3;
            int i16 = i12;
            C6510u5 c6510u5D2 = B5.d(((p036bc.a) c6994qI.y(e11)).f35667z, ((p036bc.a) c6994qI.y(e11)).f35667z, j11, j11, 0L, 0L, ((p036bc.a) c6994qI.y(e11)).f35623J, ((p036bc.a) c6994qI.y(e11)).f35623J, ((p036bc.a) c6994qI.y(e11)).f35620G, 0L, 0L, ((p036bc.a) c6994qI.y(e11)).f35623J, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, 0L, ((p036bc.a) c6994qI.y(e11)).f35667z, ((p036bc.a) c6994qI.y(e11)).f35614A, c6994qI, 2122311372, 4047);
            objD = J3.C.d(246298442, c6994qI, false);
            if (objD == InterfaceC6988n.a.f86081a) {
                objD = C1344j.c(c6994qI);
            }
            k kVar2 = (k) objD;
            c6994qI.Y(false);
            J.b(str, lVar2, iVar2, false, X.a(((g) c6994qI.y(n.f17010e)).l.d(c6994qI), ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214), t9, null, true, 0, 0, null, null, kVar2, new i0(((p036bc.a) c6994qI.y(e11)).f35623J), H0.i.c(-1559532324, true, new C3195x(str, kVar2, hVar6, c6510u5D2, str3), c6994qI), c6994qI, (i16 & 14) | 100663296 | (i16 & 112) | ((i16 >> 3) & 896) | (3670016 & (i16 << 3)), 199680, 7832);
            c6994q = c6994qI;
            hVar4 = hVar6;
        } else {
            if (i14 != 0) {
                hVar3 = null;
            } else {
                hVar3 = hVar2;
            }
            c6994qI.P(-1607157859);
            B5 b12 = B5.f78004a;
            long j12 = C2558y.f23310h;
            E1 e12 = n.f17009d;
            H0.h hVar7 = hVar3;
            int i17 = i12;
            C6510u5 c6510u5D3 = B5.d(((p036bc.a) c6994qI.y(e12)).f35667z, ((p036bc.a) c6994qI.y(e12)).f35667z, j12, j12, 0L, 0L, ((p036bc.a) c6994qI.y(e12)).f35623J, ((p036bc.a) c6994qI.y(e12)).f35623J, ((p036bc.a) c6994qI.y(e12)).f35620G, 0L, 0L, ((p036bc.a) c6994qI.y(e12)).f35623J, ((p036bc.a) c6994qI.y(e12)).f35614A, 0L, 0L, ((p036bc.a) c6994qI.y(e12)).f35667z, ((p036bc.a) c6994qI.y(e12)).f35614A, c6994qI, 2122311372, 4047);
            objD = J3.C.d(246298442, c6994qI, false);
            if (objD == InterfaceC6988n.a.f86081a) {
                objD = C1344j.c(c6994qI);
            }
            k kVar3 = (k) objD;
            c6994qI.Y(false);
            J.b(str, lVar2, iVar2, false, X.a(((g) c6994qI.y(n.f17010e)).l.d(c6994qI), ((p036bc.a) c6994qI.y(e12)).f35667z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214), t9, null, true, 0, 0, null, null, kVar3, new i0(((p036bc.a) c6994qI.y(e12)).f35623J), H0.i.c(-1559532324, true, new C3195x(str, kVar3, hVar7, c6510u5D3, str3), c6994qI), c6994qI, (i17 & 14) | 100663296 | (i17 & 112) | ((i17 >> 3) & 896) | (3670016 & (i17 << 3)), 199680, 7832);
            c6994q = c6994qI;
            hVar4 = hVar7;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3189u(str, lVar, str2, iVar, hVar4, t9, i10, i11);
        }
    }
}
