package com.apple.android.music.library3;

import C3.C0984b;
import Ck.InterfaceC1032q;
import F7.C1124c;
import F7.C1131j;
import H.C1160e0;
import I.C1251m;
import I.EnumC1242h0;
import J3.C1366x;
import K.C1552p;
import K.C1565w;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2087q0;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.EnumC2088r0;
import Sb.C2250o;
import Sb.O2;
import Sb.O4;
import U.C2403c;
import U.InterfaceC2404d;
import U5.C2449x;
import V0.C2558y;
import X.C2680g;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.C3643a;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.ExtensionsKt;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.C1;
import p446w0.C6380c0;
import p446w0.C6464o0;
import p446w0.C6478q0;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.C7004v0;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3716v0 {

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H f44797a;

        public a(H h3) {
            this.f44797a = h3;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                O0.i iVarW = C2062f1.w(C2062f1.e(aVar, 1.0f), O0.c.a.f14343e, 2);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarW, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                H h3 = this.f44797a;
                p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35706i.d(interfaceC6988n2);
                S5.b(h3.f44341a, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 130042);
                E1.M.c(C2062f1.f(aVar, E1.M.f(interfaceC6988n2, R.dimen.error_page_bottom_padding)), interfaceC6988n2);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H f44798a;

        public b(H h3) {
            this.f44798a = h3;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                H h3 = this.f44798a;
                p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35705h.d(interfaceC6988n2);
                S5.b(h3.f44342b, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 130042);
                E1.M.c(C2062f1.f(O0.i.a.f14365a, E1.M.f(interfaceC6988n2, R.dimen.error_page_bottom_padding)), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H f44799a;

        public c(H h3) {
            this.f44799a = h3;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                E1.M.c(C2062f1.f(aVar, E1.M.f(interfaceC6988n2, R.dimen.default_top_margin)), interfaceC6988n2);
                O0.i iVarH = S.O0.h(C2062f1.v(C2062f1.e(aVar, 1.0f), null, 3), E1.M.f(interfaceC6988n2, R.dimen.default_padding), 0.0f, 2);
                C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarH, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(-901221582);
                H h3 = this.f44799a;
                boolean zO = interfaceC6988n2.O(h3);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C1131j(h3, 5);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p446w0.L.a((p308oi.a) objA, C2062f1.e(C2062f1.f(aVar, E1.M.f(interfaceC6988n2, R.dimen.button_a_height)), 1.0f), false, p003a0.h.a(E1.M.f(interfaceC6988n2, R.dimen.corner_radius_l)), new p446w0.B(p411u1.a.a(interfaceC6988n2, R.color.color_primary), p411u1.a.a(interfaceC6988n2, R.color.white), p411u1.a.a(interfaceC6988n2, R.color.white), p411u1.a.a(interfaceC6988n2, R.color.color_primary)), null, null, null, null, H0.i.c(-1418510884, true, new C3718w0(h3), interfaceC6988n2), interfaceC6988n2, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 484);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q7.e f44800a;

        public e(Q7.e eVar) {
            this.f44800a = eVar;
        }

        @Override // p308oi.q
        public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            S.A Card = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarE = C2062f1.e(C2062f1.v(O0.i.a.f14365a, null, 3), 1.0f);
                interfaceC6988n2.P(-1003410150);
                interfaceC6988n2.P(212064437);
                interfaceC6988n2.J();
                O1.c cVar = (O1.c) interfaceC6988n2.y(C5675o0.f67966h);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new U1.F(cVar);
                    interfaceC6988n2.t(objA);
                }
                U1.F f10 = (U1.F) objA;
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = new U1.n();
                    interfaceC6988n2.t(objA2);
                }
                U1.n nVar = (U1.n) objA2;
                Object objA3 = interfaceC6988n2.A();
                if (objA3 == c0912a) {
                    objA3 = C4.f.h(Boolean.FALSE);
                    interfaceC6988n2.t(objA3);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
                Object objA4 = interfaceC6988n2.A();
                if (objA4 == c0912a) {
                    objA4 = new U1.q(nVar);
                    interfaceC6988n2.t(objA4);
                }
                U1.q qVar = (U1.q) objA4;
                Object objA5 = interfaceC6988n2.A();
                if (objA5 == c0912a) {
                    p506z0.C0 c10 = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
                    interfaceC6988n2.t(c10);
                    objA5 = c10;
                }
                InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA5;
                boolean zC = interfaceC6988n2.C(f10) | interfaceC6988n2.e(BR.isSwipingActionSupported);
                Object objA6 = interfaceC6988n2.A();
                if (zC || objA6 == c0912a) {
                    objA6 = new A0(interfaceC7000t1, f10, qVar, interfaceC7000t0);
                    interfaceC6988n2.t(objA6);
                }
                InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA6;
                Object objA7 = interfaceC6988n2.A();
                if (objA7 == c0912a) {
                    objA7 = new B0(interfaceC7000t0, qVar);
                    interfaceC6988n2.t(objA7);
                }
                p308oi.a aVar = (p308oi.a) objA7;
                boolean zC2 = interfaceC6988n2.C(f10);
                Object objA8 = interfaceC6988n2.A();
                if (zC2 || objA8 == c0912a) {
                    objA8 = new S1.O(f10, 1);
                    interfaceC6988n2.t(objA8);
                }
                p252m1.L.a(p447w1.v.b(iVarE, false, (p308oi.l) objA8), H0.i.c(1200550679, true, new C0(interfaceC7000t1, nVar, aVar, this.f44800a), interfaceC6988n2), interfaceC5434a0, interfaceC6988n2, 48);
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q7.e f44801a;

        public f(Q7.e eVar) {
            this.f44801a = eVar;
        }

        @Override // p308oi.q
        public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            S.A Card = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarE = C2062f1.e(C2062f1.v(O0.i.a.f14365a, null, 3), 1.0f);
                interfaceC6988n2.P(-1003410150);
                interfaceC6988n2.P(212064437);
                interfaceC6988n2.J();
                O1.c cVar = (O1.c) interfaceC6988n2.y(C5675o0.f67966h);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new U1.F(cVar);
                    interfaceC6988n2.t(objA);
                }
                U1.F f10 = (U1.F) objA;
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = new U1.n();
                    interfaceC6988n2.t(objA2);
                }
                U1.n nVar = (U1.n) objA2;
                Object objA3 = interfaceC6988n2.A();
                if (objA3 == c0912a) {
                    objA3 = C4.f.h(Boolean.FALSE);
                    interfaceC6988n2.t(objA3);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
                Object objA4 = interfaceC6988n2.A();
                if (objA4 == c0912a) {
                    objA4 = new U1.q(nVar);
                    interfaceC6988n2.t(objA4);
                }
                U1.q qVar = (U1.q) objA4;
                Object objA5 = interfaceC6988n2.A();
                if (objA5 == c0912a) {
                    p506z0.C0 c10 = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
                    interfaceC6988n2.t(c10);
                    objA5 = c10;
                }
                InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA5;
                boolean zC = interfaceC6988n2.C(f10) | interfaceC6988n2.e(BR.isSwipingActionSupported);
                Object objA6 = interfaceC6988n2.A();
                if (zC || objA6 == c0912a) {
                    objA6 = new I0(interfaceC7000t1, f10, qVar, interfaceC7000t0);
                    interfaceC6988n2.t(objA6);
                }
                InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA6;
                Object objA7 = interfaceC6988n2.A();
                if (objA7 == c0912a) {
                    objA7 = new J0(interfaceC7000t0, qVar);
                    interfaceC6988n2.t(objA7);
                }
                p308oi.a aVar = (p308oi.a) objA7;
                boolean zC2 = interfaceC6988n2.C(f10);
                Object objA8 = interfaceC6988n2.A();
                if (zC2 || objA8 == c0912a) {
                    objA8 = new C1160e0(f10, 1);
                    interfaceC6988n2.t(objA8);
                }
                p252m1.L.a(p447w1.v.b(iVarE, false, (p308oi.l) objA8), H0.i.c(1200550679, true, new K0(interfaceC7000t1, nVar, aVar, this.f44801a), interfaceC6988n2), interfaceC5434a0, interfaceC6988n2, 48);
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44802a;

        static {
            int[] iArr = new int[Q7.e.a.values().length];
            try {
                iArr[Q7.e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q7.e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Q7.e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Q7.e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f44802a = iArr;
        }
    }

    public static final void a(O0.i modifier, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(modifier, "modifier");
        C6994q c6994qI = interfaceC6988n.i(-1869298709);
        if ((((c6994qI.O(modifier) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            K.A0.b(p411u1.f.b(R.drawable.tooltip_bubble_tip_close, c6994qI, 54), O1.q.s(c6994qI, R.string.ax_close_button), S.O0.g(C2062f1.w(modifier, null, 3), E1.M.f(c6994qI, R.dimen.tooltip_margin_horizontal), E1.M.f(c6994qI, R.dimen.tooltip_margin_vertical)), new V0.r(p411u1.a.a(c6994qI, R.color.quaternary_label_color), 5), c6994qI, 0, 56);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O(i10, 0, modifier);
        }
    }

    public static final void b(Q7.e eVar, C2449x c2449x, com.apple.android.music.collection.mediaapi.fragment.U0 u9, C2680g c2680g, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-328166780);
        int i11 = (c6994qI.C(eVar) ? 4 : 2) | i10 | (c6994qI.C(c2449x) ? 32 : 16) | (c6994qI.C(u9) ? 256 : 128) | (c6994qI.C(c2680g) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1562651836);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                Method enclosingMethod = W.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            Objects.toString(eVar != null ? eVar.f15698a : null);
            Q7.e.a aVar = eVar != null ? eVar.f15698a : null;
            int i12 = aVar == null ? -1 : g.f44802a[aVar.ordinal()];
            if (i12 == 1) {
                c6994qI.P(-1197343210);
                e(eVar, c2449x, u9, c6994qI, i11 & 1022);
                c6994qI.Y(false);
            } else if (i12 == 2) {
                c6994qI.P(-1197098992);
                j(eVar, c6994qI, i11 & 14);
                c6994qI.Y(false);
            } else if (i12 == 3) {
                c6994qI.P(-1196947526);
                i(eVar, c6994qI, i11 & 14);
                c6994qI.Y(false);
            } else if (i12 != 4) {
                c6994qI.P(-1196572674);
                c6994qI.Y(false);
                Objects.toString(eVar != null ? eVar.f15698a : null);
            } else {
                c6994qI.P(-1196804027);
                d(eVar, c2449x, c2680g, c6994qI, ((i11 >> 3) & 896) | (i11 & 126));
                c6994qI.Y(false);
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new J(eVar, c2449x, u9, c2680g, i10, 0);
        }
    }

    public static final void c(final C3643a c3643a, final C1124c c1124c, final I.A0 a10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(932709201);
        if ((((c6994qI.O(c3643a) ? 4 : 2) | i10 | (c6994qI.C(c1124c) ? 32 : 16) | (c6994qI.C(a10) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarH = S.O0.h(O0.i.a.f14365a, 0.0f, E1.M.f(c6994qI, R.dimen.endMargin), 1);
            E1 e10 = Rb.n.f17009d;
            p446w0.T.a(iVarH, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h, p446w0.O.a(((p036bc.a) c6994qI.y(e10)).f35659q, ((p036bc.a) c6994qI.y(e10)).f35659q, c6994qI, 0, 12), null, null, H0.i.c(-1109432801, true, new X(c1124c, a10, c3643a), c6994qI), c6994qI, 196608, 24);
            c6994qI = c6994qI;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(c1124c, a10, i10) { // from class: com.apple.android.music.library3.I

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1124c f44348b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ I.A0 f44349c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    C3716v0.c(this.f44347a, this.f44348b, this.f44349c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(Q7.e eVar, C2449x c2449x, C2680g c2680g, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1866871655);
        int i11 = (c6994qI.C(eVar) ? 4 : 2) | i10 | (c6994qI.C(c2449x) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(c2680g) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p446w0.T.a(Kf.f.f(C2062f1.v(O0.i.a.f14365a, null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h), null, p446w0.O.a(p411u1.a.a(c6994qI, R.color.action_banner_background_color), p411u1.a.a(c6994qI, R.color.action_banner_background_color), c6994qI, 0, 12), p446w0.O.b(0, 62), null, H0.i.c(-1565281305, true, new C3691i0(eVar, c2680g, c2449x), c6994qI), c6994qI, 196608, 18);
            c6994qI = c6994qI;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new S(eVar, c2449x, c2680g, i10, 0);
        }
    }

    public static final void e(Q7.e eVar, C2449x c2449x, com.apple.android.music.collection.mediaapi.fragment.U0 u9, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1314464278);
        if ((((c6994qI.C(eVar) ? 4 : 2) | i10 | (c6994qI.C(c2449x) ? 32 : 16) | (c6994qI.C(u9) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p446w0.T.a(Kf.f.f(C2062f1.v(O0.i.a.f14365a, null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h), null, p446w0.O.a(p411u1.a.a(c6994qI, R.color.action_banner_background_color), p411u1.a.a(c6994qI, R.color.action_banner_background_color), c6994qI, 0, 12), p446w0.O.b(0, 62), null, H0.i.c(-1707930660, true, new C3714u0(c2449x, eVar, u9), c6994qI), c6994qI, 196608, 18);
            c6994qI = c6994qI;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.collection.mediaapi.fragment.K0(eVar, c2449x, u9, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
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
    public static final void f(final InterfaceC1032q interfaceC1032q, LibrarySections librarySections, LibraryState libraryState, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        LibrarySections librarySections2;
        InterfaceC5563g.a.b bVar;
        o1.E.a aVar2;
        O0.i.a aVar3;
        Object obj;
        ?? r10;
        C6994q c6994q;
        O0.i.a aVar4;
        O0.i iVarD;
        C6994q c6994q2;
        o1.E.a aVar5;
        LibraryState libraryState2;
        LibraryState libraryState3;
        C6994q c6994q3;
        Object obj2;
        LibrarySections librarySections3;
        C6994q c6994q4;
        C6994q c6994qI = interfaceC6988n.i(-399576404);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC1032q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(librarySections) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(libraryState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            librarySections2 = librarySections;
            libraryState2 = libraryState;
            c6994q4 = c6994qI;
        } else {
            c6994qI.P(931667427);
            Object objA = c6994qI.A();
            Object obj3 = InterfaceC6988n.a.f86081a;
            if (objA == obj3) {
                objA = C4.f.h(Boolean.valueOf(librarySections.isEnabled()));
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            c6994qI.P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) componentCallbacks2;
            androidx.lifecycle.b0 b0VarA = p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(LibraryViewModel.class), g0Var, g0Var instanceof InterfaceC2919q ? ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.Y(false);
            LibraryViewModel libraryViewModel = (LibraryViewModel) b0VarA;
            O0.i.a aVar6 = O0.i.a.f14365a;
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar7 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar7, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar6, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar8 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar8);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            c6994qI.P(-1645186349);
            int i12 = i11 & 112;
            boolean z10 = ((i11 & 896) == 256) | (i12 == 32) | ((i11 & 7168) == 2048);
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == obj3) {
                objA2 = new P(libraryState, librarySections, aVar, interfaceC7000t0);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarC2 = K.U.c(aVar6, false, null, null, (p308oi.a) objA2, 15);
            O0.e.b bVar3 = O0.c.a.f14349k;
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = S.Y0.a(kVar, bVar3, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarC2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar8);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(-228435068);
            LibraryState libraryState4 = LibraryState.LIBRARY_EDIT_CATEGORIES;
            if (libraryState == libraryState4) {
                boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                O0.i iVarB = ExtensionsKt.b(aVar6, "library_edit_categories-" + O1.q.s(c6994qI, librarySections.getTitleResourceId()), c6994qI);
                float f10 = p446w0.W.f78706a;
                E1 e10 = Rb.n.f17009d;
                long j10 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                long j11 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                long j12 = ((p036bc.a) c6994qI.y(e10)).f35658p;
                long j13 = C2558y.f23311i;
                p446w0.V vA = p446w0.W.a((C6464o0) c6994qI.y(C6478q0.f79637a));
                long j14 = C2558y.f23310h;
                if (j12 == 16) {
                    j12 = vA.f78663a;
                }
                p446w0.V v9 = new p446w0.V(j12, j14 != 16 ? j14 : vA.f78664b, j10 != 16 ? j10 : vA.f78665c, r7 != 0 ? j14 : vA.f78666d, j13 != 16 ? j13 : vA.f78667e, j14 != 16 ? j14 : vA.f78668f, r7 != 0 ? j13 : vA.f78669g, j10 != 16 ? j10 : vA.f78670h, j11 != 16 ? j11 : vA.f78671i, r7 != 0 ? j13 : vA.f78672j, r7 != 0 ? j13 : vA.f78673k, j13 != 16 ? j13 : vA.l);
                c6994qI.P(-228425184);
                boolean z11 = i12 == 32;
                Object objA3 = c6994qI.A();
                if (z11) {
                    obj2 = obj3;
                } else {
                    obj2 = obj3;
                    if (objA3 != obj2) {
                        librarySections3 = librarySections;
                    }
                    c6994qI.Y(false);
                    obj = obj2;
                    librarySections2 = librarySections3;
                    aVar3 = aVar6;
                    aVar2 = aVar8;
                    bVar = bVar2;
                    r10 = 0;
                    C6380c0.a(zBooleanValue, (p308oi.l) objA3, iVarB, false, v9, c6994qI, 0, 40);
                    c6994q = c6994qI;
                }
                librarySections3 = librarySections;
                objA3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d(librarySections3, 1, interfaceC7000t0);
                c6994qI.t(objA3);
                c6994qI.Y(false);
                obj = obj2;
                librarySections2 = librarySections3;
                aVar3 = aVar6;
                aVar2 = aVar8;
                bVar = bVar2;
                r10 = 0;
                C6380c0.a(zBooleanValue, (p308oi.l) objA3, iVarB, false, v9, c6994qI, 0, 40);
                c6994q = c6994qI;
            } else {
                librarySections2 = librarySections;
                bVar = bVar2;
                aVar2 = aVar8;
                aVar3 = aVar6;
                obj = obj3;
                r10 = 0;
                c6994q = c6994qI;
            }
            c6994q.Y(r10);
            c6994q.P(-228401232);
            LibrarySections librarySections4 = LibrarySections.CURRENTLY_DOWNLOADING;
            if (librarySections2 == librarySections4 && libraryState == LibraryState.DOWNLOADED_MUSIC && libraryViewModel.getRemainingDownloadsCount() > 0) {
                C6994q c6994q5 = c6994q;
                I.O.a aVarA = I.V.a(I.V.c("pulseTransition", c6994q, r10), 0.3f, 1.0f, C1251m.a(C1251m.f(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, r10, I.D.f6596c, 2), EnumC1242h0.Reverse, 4), "pulseAlphaAnimation", c6994q5, 29112, 0);
                c6994q2 = c6994q5;
                aVar4 = aVar3;
                iVarD = R6.b.d(aVar4, ((Number) aVarA.f6645d.getValue()).floatValue());
            } else {
                aVar4 = aVar3;
                iVarD = aVar4;
                c6994q2 = c6994q;
            }
            c6994q2.Y(false);
            p025b1.d dVarB = p411u1.f.b(librarySections2.getIconResource(), c6994q2, 6);
            E1 e11 = Rb.n.f17009d;
            K.A0.b(dVarB, null, iVarD, new V0.r(((p036bc.a) c6994q2.y(e11)).f35667z, 5), c6994q2, 3120, 48);
            E1.M.c(C2062f1.s(aVar4, E1.M.f(c6994q2, R.dimen.link_list_glyph_margin_horizontal)), c6994q2);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            float f11 = Float.MAX_VALUE;
            if (1.0f <= Float.MAX_VALUE) {
                f11 = 1.0f;
            }
            C2100x0 c2100x0 = new C2100x0(f11, true);
            C2103z c2103zA2 = C2099x.a(lVar, aVar7, c6994q2, 0);
            int iHashCode3 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T3 = c6994q2.T();
            O0.i iVarC4 = O0.h.c(c2100x0, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                aVar5 = aVar2;
                c6994q2.H(aVar5);
            } else {
                aVar5 = aVar2;
                c6994q2.r();
            }
            H1.c(c2103zA2, cVar, c6994q2);
            H1.c(j0T3, eVar, c6994q2);
            InterfaceC5563g.a.b bVar4 = bVar;
            C1366x.f(iHashCode3, c6994q2, bVar4, c6994q2, c0784a);
            H1.c(iVarC4, dVar, c6994q2);
            O0.i iVarA = C2087q0.a(C2062f1.e(aVar4, 1.0f), EnumC2088r0.Min);
            C2047a1 c2047a1A2 = S.Y0.a(kVar, bVar3, c6994q2, 48);
            int iHashCode4 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T4 = c6994q2.T();
            O0.i iVarC5 = O0.h.c(iVarA, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar5);
            } else {
                c6994q2.r();
            }
            H1.c(c2047a1A2, cVar, c6994q2);
            H1.c(j0T4, eVar, c6994q2);
            C1366x.f(iHashCode4, c6994q2, bVar4, c6994q2, c0784a);
            H1.c(iVarC5, dVar, c6994q2);
            String strS = O1.q.s(c6994q2, librarySections2.getTitleResourceId());
            long j15 = ((p036bc.a) c6994q2.y(e11)).f35667z;
            E1 e12 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) c6994q2.y(e12)).l.d(c6994q2);
            O0.i iVarH = S.O0.h(ExtensionsKt.b(aVar4, "library_categories-" + O1.q.s(c6994q2, librarySections2.getTitleResourceId()), c6994q2), 0.0f, E1.M.f(c6994q2, R.dimen.library_section_list_label_margin_vertical), 1);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C6994q c6994q6 = c6994q2;
            O0.i.a aVar9 = aVar4;
            S5.b(strS, iVarH.d1(new C2100x0(1.0f > f11 ? Float.MAX_VALUE : 1.0f, true)), j15, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, xD, c6994q6, 0, 0, 130040);
            C6994q c6994q7 = c6994q6;
            c6994q7.P(-618980260);
            if (librarySections2 == LibrarySections.DOWNLOADED) {
                libraryState2 = libraryState;
                if (libraryState2 == libraryState4 || !libraryViewModel.isServiceDownloading()) {
                    libraryState3 = libraryState4;
                    c6994q3 = c6994q7;
                } else {
                    libraryState3 = libraryState4;
                    C6522w3.a(S.J0.a(C2062f1.c(aVar9, 0.5f), 1.0f, false), ((p036bc.a) c6994q7.y(e11)).f35614A, 0.0f, ((p036bc.a) c6994q7.y(e11)).f35618E, 0, 0.0f, c6994q7, 6, 52);
                    c6994q3 = c6994q7;
                }
            } else {
                libraryState2 = libraryState;
                libraryState3 = libraryState4;
                c6994q3 = c6994q7;
            }
            c6994q3.Y(false);
            c6994q3.P(-618952613);
            C6994q c6994q8 = c6994q3;
            if (librarySections2 == librarySections4) {
                c6994q8 = c6994q3;
                if (libraryState2 == LibraryState.DOWNLOADED_MUSIC) {
                    c6994q8 = c6994q3;
                    if (libraryViewModel.getRemainingDownloadsCount() > 0) {
                        C6994q c6994q9 = c6994q3;
                        S5.b(String.valueOf(libraryViewModel.getRemainingDownloadsCount()), null, ((p036bc.a) c6994q3.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q3.y(e12)).l.d(c6994q3), c6994q9, 0, 0, 131066);
                        c6994q8 = c6994q9;
                    }
                }
            }
            c6994q8.Y(false);
            c6994q8.P(-618932576);
            if (libraryState2 == libraryState3) {
                p025b1.d dVarB2 = p411u1.f.b(R.drawable.ic_nowplaying_drag_handle, c6994q8, 54);
                String strR = O1.q.r(R.string.ax_drag_instructions_with_title, new Object[]{O1.q.s(c6994q8, librarySections2.getTitleResourceId())}, c6994q8);
                O0.i iVarA2 = InterfaceC1032q.a.a(interfaceC1032q, aVar9, false, null, null, 31);
                c6994q8.P(-618912051);
                Object objA4 = c6994q8.A();
                if (objA4 == obj) {
                    objA4 = new O4(1);
                    c6994q8.t(objA4);
                }
                c6994q8.Y(false);
                K.A0.b(dVarB2, strR, p447w1.v.a(iVarA2, (p308oi.l) objA4), new V0.r(p411u1.a.a(c6994q8, R.color.tertiary_label_color), 5), c6994q8, 3072, 48);
            }
            c6994q8.Y(false);
            c6994q8.Y(true);
            h(null, c6994q8, 0);
            c6994q8.Y(true);
            c6994q8.Y(true);
            c6994q8.Y(true);
            c6994q4 = c6994q8;
        }
        p506z0.S0 s0A0 = c6994q4.a0();
        if (s0A0 != null) {
            final LibrarySections librarySections5 = librarySections2;
            final LibraryState libraryState5 = libraryState2;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.library3.Q
                @Override // p308oi.p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    C3716v0.f(interfaceC1032q, librarySections5, libraryState5, aVar, (InterfaceC6988n) obj4, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(H h3, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1270579288);
        int i11 = (c6994qI.O(h3) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(661755836);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                Method enclosingMethod = d.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarH = S.O0.h(C1565w.b(C2062f1.d(O0.i.a.f14365a, 1.0f), p411u1.a.a(c6994qI, R.color.background_color), V0.a0.f23213a), E1.M.f(c6994qI, R.dimen.default_padding), 0.0f, 2);
            C2057e.c cVar = C2057e.f18735e;
            c6994qI.P(661775143);
            boolean z10 = (i11 & 14) == 4;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new Ba.X(h3, 5);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            C2403c.a(iVarH, null, null, cVar, null, null, false, null, (p308oi.l) objA2, c6994qI, 24576, 494);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Gj.x(h3, i10);
        }
    }

    public static final void h(O0.i.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1657012735);
        if (((i10 | 6) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = O0.i.a.f14365a;
            C1.a(C2062f1.e(aVar, 1.0f), (float) 0.5d, p411u1.a.a(c6994qI, R.color.translucent_separator_color), c6994qI, 48, 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O2(i10, 1, aVar);
        }
    }

    public static final void i(Q7.e eVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-264947203);
        if ((((c6994qI.C(eVar) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p446w0.T.a(Kf.f.f(O0.i.a.f14365a, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h), null, p446w0.O.a(p411u1.a.a(c6994qI, R.color.action_banner_background_color), p411u1.a.a(c6994qI, R.color.action_banner_background_color), c6994qI, 0, 12), p446w0.O.b(0, 62), null, H0.i.c(1084093039, true, new e(eVar), c6994qI), c6994qI, 196608, 18);
            c6994qI = c6994qI;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p057cb.C0(i10, 1, eVar);
        }
    }

    public static final void j(Q7.e eVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2004544708);
        if ((((c6994qI.C(eVar) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p446w0.T.a(Kf.f.f(C2062f1.v(O0.i.a.f14365a, null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h), null, p446w0.O.a(p411u1.a.a(c6994qI, R.color.action_banner_background_color), p411u1.a.a(c6994qI, R.color.action_banner_background_color), c6994qI, 0, 12), p446w0.O.b(0, 62), null, H0.i.c(624911662, true, new f(eVar), c6994qI), c6994qI, 196608, 18);
            c6994qI = c6994qI;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N(i10, 0, eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0211  */
    /* JADX WARN: Code duplicated, block: B:107:0x021b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0250  */
    /* JADX WARN: Code duplicated, block: B:111:0x0254  */
    /* JADX WARN: Code duplicated, block: B:114:0x0296  */
    /* JADX WARN: Code duplicated, block: B:115:0x029a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0359  */
    /* JADX WARN: Code duplicated, block: B:98:0x0203  */
    /* JADX WARN: Code duplicated, block: B:99:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v42, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r2v49, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v28, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v35, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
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
    public static final void k(final MediaEntity mediaEntity, final int i10, final LibraryViewModel libraryViewModel, final C3690i c3690i, final C2250o c2250o, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        boolean z10;
        InterfaceC7000t0 interfaceC7000t0;
        ?? r11;
        InterfaceC6988n.a.C0912a c0912a;
        Object obj;
        ?? r10;
        ?? r12;
        int i13;
        Object obj2;
        o1.E.a aVar;
        E1 e10;
        ?? r13;
        String title;
        boolean zG;
        String subtitle;
        String subtitle2;
        int i14;
        Long l;
        boolean z11;
        Object obj3;
        Map<ArtworkVariantType, String> allArtworkTokens;
        ?? r14;
        ?? I10 = interfaceC6988n.i(1203588573);
        if ((i11 & 6) == 0) {
            i12 = (I10.C(mediaEntity) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= I10.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= I10.C(libraryViewModel) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= I10.C(c3690i) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= I10.C(c2250o) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && I10.j()) {
            I10.I();
            r14 = I10;
        } else {
            I10.P(678216189);
            Object objA = I10.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (objA == c0912a2) {
                Method enclosingMethod = N0.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                I10.t(objA);
            }
            I10.Y(false);
            String fetchableArtworkToken = mediaEntity.getFetchableArtworkToken();
            com.apple.android.music.common.N.INSTANCE.getClass();
            String str = (String) objA;
            String strS = com.apple.android.music.common.N.s(mediaEntity);
            Context context = (Context) I10.y(AndroidCompositionLocals_androidKt.f29972b);
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.getIsDownloaded();
            }
            Long persistentId = mediaEntity.getPersistentId();
            I10.P(678227250);
            boolean zO = I10.O(persistentId) | I10.O(fetchableArtworkToken);
            Object objA2 = I10.A();
            Object obj4 = objA2;
            if (zO || objA2 == c0912a2) {
                p506z0.C0 c0H = C4.f.h(strS);
                I10.t(c0H);
                obj4 = c0H;
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) obj4;
            I10.Y(false);
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            Set<Map.Entry<ArtworkVariantType, String>> setEntrySet = (libraryAttributes2 == null || (allArtworkTokens = libraryAttributes2.getAllArtworkTokens()) == null) ? null : allArtworkTokens.entrySet();
            I10.P(678233561);
            if (setEntrySet == null) {
                z10 = false;
            } else {
                Set<Map.Entry<ArtworkVariantType, String>> set = setEntrySet;
                I10.P(678234522);
                Object objA3 = I10.A();
                Object obj5 = objA3;
                if (objA3 == c0912a2) {
                    C1552p c1552p = new C1552p(1);
                    I10.t(c1552p);
                    obj5 = c1552p;
                }
                p308oi.l lVar = (p308oi.l) obj5;
                z10 = false;
                I10.Y(false);
                p042bi.v.j0(set, "\n", null, null, lVar, 30);
            }
            I10.Y(z10);
            mediaEntity.getTitle();
            mediaEntity.getPersistentId();
            boolean zIsUserCreatedPlaylist = mediaEntity.isUserCreatedPlaylist();
            I10.P(678258365);
            if (p179i7.a.k((String) interfaceC7000t1.getValue())) {
                c0912a2 = c0912a2;
                interfaceC7000t0 = interfaceC7000t1;
                str = str;
                r11 = 0;
            } else {
                Long persistentId2 = mediaEntity.getPersistentId();
                I10.P(678262079);
                boolean zC = I10.C(mediaEntity) | I10.O(strS) | I10.C(context) | I10.O(interfaceC7000t1) | I10.C(libraryViewModel);
                Object objA4 = I10.A();
                if (zC || objA4 == c0912a2) {
                    l = persistentId2;
                    z11 = false;
                    interfaceC7000t0 = interfaceC7000t1;
                    L0 l10 = new L0(mediaEntity, strS, context, libraryViewModel, interfaceC7000t0, null);
                    I10.t(l10);
                    obj3 = l10;
                } else {
                    l = persistentId2;
                    interfaceC7000t0 = interfaceC7000t1;
                    z11 = false;
                    obj3 = objA4;
                }
                I10.Y(z11);
                p506z0.V.f(l, fetchableArtworkToken, (p308oi.p) obj3, I10);
                r11 = z11;
            }
            I10.Y(r11);
            O0.i.a aVar2 = O0.i.a.f14365a;
            I10.P(678298782);
            int i15 = i12 & 112;
            ?? r15 = (I10.C(mediaEntity) ? 1 : 0) | ((57344 & i12) == 16384 ? 1 : r11) | (i15 == 32 ? 1 : r11);
            Object objA5 = I10.A();
            if (r15 == 0) {
                c0912a = c0912a2;
                obj = objA5;
                if (objA5 == c0912a) {
                }
                p308oi.a aVar3 = (p308oi.a) obj;
                I10.Y(r11);
                I10.P(678295866);
                if ((i12 & 7168) == 2048) {
                    r10 = 1;
                } else {
                    r10 = r11;
                }
                int i16 = r10 | (I10.C(mediaEntity) ? 1 : 0);
                if (i15 == 32) {
                    r12 = 1;
                } else {
                    r12 = r11;
                }
                i13 = r12 | i16;
                Object objA6 = I10.A();
                obj2 = objA6;
                if (i13 == 0 || objA6 == c0912a) {
                    p308oi.a aVar4 = new p308oi.a() { // from class: com.apple.android.music.library3.L
                        @Override // p308oi.a
                        public final Object invoke() {
                            c3690i.invoke(mediaEntity, Integer.valueOf(i10));
                            return Unit.f62964a;
                        }
                    };
                    I10.t(aVar4);
                    obj2 = aVar4;
                }
                I10.Y(r11);
                O0.i iVarE = K.U.e(aVar2, aVar3, (p308oi.a) obj2);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, I10, r11);
                int iHashCode = Long.hashCode(I10.f86140T);
                p506z0.J0 j0T = I10.T();
                O0.i iVarC = O0.h.c(iVarE, I10);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                I10.G();
                if (I10.f86139S) {
                    I10.H(aVar);
                } else {
                    I10.r();
                }
                InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA, cVar, I10);
                InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T, eVar, I10);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                H1.a(I10, numValueOf, bVar);
                InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                H1.b(I10, c0784a);
                InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC, dVar, I10);
                O0.i iVarA = S.J0.a(aVar2, 1.0f, false);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode2 = Long.hashCode(I10.f86140T);
                p506z0.J0 j0T2 = I10.T();
                O0.i iVarC2 = O0.h.c(iVarA, I10);
                I10.G();
                if (I10.f86139S) {
                    I10.H(aVar);
                } else {
                    I10.r();
                }
                H1.c(interfaceC5434a0D, cVar, I10);
                H1.c(j0T2, eVar, I10);
                C1366x.f(iHashCode2, I10, bVar, I10, c0784a);
                H1.c(iVarC2, dVar, I10);
                O0.i iVarA2 = S.J0.a(aVar2, mediaEntity.getImageAspectRatio(), false);
                e10 = Rb.n.f17009d;
                r13 = I10;
                p446w0.T.a(iVarA2, ((p036bc.f) r13.y(Rb.n.f17011f)).f35682g, p446w0.O.a(((p036bc.a) I10.y(e10)).f35636W, ((p036bc.a) I10.y(e10)).f35636W, I10, 0, 12), null, Bd.c.b(((p036bc.a) r13.y(e10)).f35629P, E1.M.f(r13, R.dimen.library_pin_item_card_border)), H0.i.c(-1516978513, true, new M0(str, mediaEntity, zIsUserCreatedPlaylist, interfaceC7000t0), r13), r13, 196608, 8);
                r13.Y(true);
                E1.M.c(C2062f1.f(aVar2, E1.M.f(r13, R.dimen.standard_swoosh_title_margin_top)), r13);
                title = mediaEntity.getTitle();
                zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                mediaEntity.isExplicit();
                r13.P(-1288959901);
                if (title != null && !Gj.A.Q(title)) {
                    long j10 = ((p036bc.a) r13.y(e10)).f35667z;
                    p507z1.X xD = ((p036bc.g) r13.y(Rb.n.f17010e)).f35716t.d(r13);
                    subtitle2 = mediaEntity.getSubtitle();
                    if (subtitle2 != null || subtitle2.length() == 0) {
                        i14 = 2;
                    } else {
                        i14 = 1;
                    }
                    Xb.f.a(null, title, xD, i14, 0, j10, 0L, 0L, zG, mediaEntity.isExplicit(), null, r13, 0, 1233);
                }
                r13.Y(false);
                subtitle = mediaEntity.getSubtitle();
                r13.P(-1288943051);
                if (subtitle != null && subtitle.length() != 0) {
                    S5.b(subtitle, ExtensionsKt.b(aVar2, "recently_added_subtitle-".concat(subtitle), r13), ((p036bc.a) r13.y(e10)).f35642b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) r13.y(Rb.n.f17010e)).f35716t.d(r13), r13, 0, 24960, 110584);
                }
                r13.Y(false);
                E1.M.c(C2062f1.f(aVar2, E1.M.f(r13, R.dimen.padding_20)), r13);
                r13.Y(true);
                r14 = r13;
            } else {
                c0912a = c0912a2;
            }
            p308oi.a aVar5 = new p308oi.a() { // from class: com.apple.android.music.library3.K
                @Override // p308oi.a
                public final Object invoke() {
                    c2250o.invoke(mediaEntity, Integer.valueOf(i10));
                    return Unit.f62964a;
                }
            };
            I10.t(aVar5);
            obj = aVar5;
            p308oi.a aVar6 = (p308oi.a) obj;
            I10.Y(r11);
            I10.P(678295866);
            if ((i12 & 7168) == 2048) {
                r10 = 1;
            } else {
                r10 = r11;
            }
            int i17 = r10 | (I10.C(mediaEntity) ? 1 : 0);
            if (i15 == 32) {
                r12 = 1;
            } else {
                r12 = r11;
            }
            i13 = r12 | i17;
            Object objA7 = I10.A();
            obj2 = objA7;
            if (i13 == 0) {
                p308oi.a aVar7 = new p308oi.a() { // from class: com.apple.android.music.library3.L
                    @Override // p308oi.a
                    public final Object invoke() {
                        c3690i.invoke(mediaEntity, Integer.valueOf(i10));
                        return Unit.f62964a;
                    }
                };
                I10.t(aVar7);
                obj2 = aVar7;
            } else {
                p308oi.a aVar8 = new p308oi.a() { // from class: com.apple.android.music.library3.L
                    @Override // p308oi.a
                    public final Object invoke() {
                        c3690i.invoke(mediaEntity, Integer.valueOf(i10));
                        return Unit.f62964a;
                    }
                };
                I10.t(aVar8);
                obj2 = aVar8;
            }
            I10.Y(r11);
            O0.i iVarE2 = K.U.e(aVar2, aVar6, (p308oi.a) obj2);
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, I10, r11);
            int iHashCode3 = Long.hashCode(I10.f86140T);
            p506z0.J0 j0T3 = I10.T();
            O0.i iVarC3 = O0.h.c(iVarE2, I10);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            I10.G();
            if (I10.f86139S) {
                I10.H(aVar);
            } else {
                I10.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA2, cVar2, I10);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T3, eVar2, I10);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(I10, numValueOf2, bVar2);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(I10, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC3, dVar2, I10);
            O0.i iVarA3 = S.J0.a(aVar2, 1.0f, false);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode4 = Long.hashCode(I10.f86140T);
            p506z0.J0 j0T4 = I10.T();
            O0.i iVarC4 = O0.h.c(iVarA3, I10);
            I10.G();
            if (I10.f86139S) {
                I10.H(aVar);
            } else {
                I10.r();
            }
            H1.c(interfaceC5434a0D2, cVar2, I10);
            H1.c(j0T4, eVar2, I10);
            C1366x.f(iHashCode4, I10, bVar2, I10, c0784a2);
            H1.c(iVarC4, dVar2, I10);
            O0.i iVarA4 = S.J0.a(aVar2, mediaEntity.getImageAspectRatio(), false);
            e10 = Rb.n.f17009d;
            r13 = I10;
            p446w0.T.a(iVarA4, ((p036bc.f) r13.y(Rb.n.f17011f)).f35682g, p446w0.O.a(((p036bc.a) I10.y(e10)).f35636W, ((p036bc.a) I10.y(e10)).f35636W, I10, 0, 12), null, Bd.c.b(((p036bc.a) r13.y(e10)).f35629P, E1.M.f(r13, R.dimen.library_pin_item_card_border)), H0.i.c(-1516978513, true, new M0(str, mediaEntity, zIsUserCreatedPlaylist, interfaceC7000t0), r13), r13, 196608, 8);
            r13.Y(true);
            E1.M.c(C2062f1.f(aVar2, E1.M.f(r13, R.dimen.standard_swoosh_title_margin_top)), r13);
            title = mediaEntity.getTitle();
            zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
            mediaEntity.isExplicit();
            r13.P(-1288959901);
            if (title != null) {
                long j11 = ((p036bc.a) r13.y(e10)).f35667z;
                p507z1.X xD2 = ((p036bc.g) r13.y(Rb.n.f17010e)).f35716t.d(r13);
                subtitle2 = mediaEntity.getSubtitle();
                if (subtitle2 != null) {
                    i14 = 2;
                } else {
                    i14 = 2;
                }
                Xb.f.a(null, title, xD2, i14, 0, j11, 0L, 0L, zG, mediaEntity.isExplicit(), null, r13, 0, 1233);
            }
            r13.Y(false);
            subtitle = mediaEntity.getSubtitle();
            r13.P(-1288943051);
            if (subtitle != null) {
                S5.b(subtitle, ExtensionsKt.b(aVar2, "recently_added_subtitle-".concat(subtitle), r13), ((p036bc.a) r13.y(e10)).f35642b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) r13.y(Rb.n.f17010e)).f35716t.d(r13), r13, 0, 24960, 110584);
            }
            r13.Y(false);
            E1.M.c(C2062f1.f(aVar2, E1.M.f(r13, R.dimen.padding_20)), r13);
            r13.Y(true);
            r14 = r13;
        }
        p506z0.S0 s0A0 = r14.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.library3.M
                @Override // p308oi.p
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    LibraryViewModel libraryViewModel2 = libraryViewModel;
                    C3690i c3690i2 = c3690i;
                    C2250o c2250o2 = c2250o;
                    C3716v0.k(mediaEntity, i10, libraryViewModel2, c3690i2, c2250o2, (InterfaceC6988n) obj6, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable l(MediaEntity mediaEntity, CollectionItemView collectionItemView, LibraryViewModel libraryViewModel, p150gi.c cVar) throws Exception {
        d1 d1Var;
        if (cVar instanceof d1) {
            d1Var = (d1) cVar;
            int i10 = d1Var.f44587c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d1Var.f44587c = i10 - Integer.MIN_VALUE;
            } else {
                d1Var = new d1(cVar);
            }
        } else {
            d1Var = new d1(cVar);
        }
        Object objQueryRepresentativeAlbumContent$app_fuseRelease = d1Var.f44586b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = d1Var.f44587c;
        if (i11 == 0) {
            p020ai.r.b(objQueryRepresentativeAlbumContent$app_fuseRelease);
            if (mediaEntity instanceof Album) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                int albumMediaType = albumLibraryAttributes != null ? albumLibraryAttributes.getAlbumMediaType() : 6;
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
                if ((albumLibraryAttributes2 != null ? albumLibraryAttributes2.getRepresentativeItemPersistentId() : 0L) > 0 && (albumMediaType != 6 || kotlin.jvm.internal.l.c(mediaEntity.getId(), "0"))) {
                    d1Var.f44585a = collectionItemView;
                    d1Var.f44587c = 1;
                    objQueryRepresentativeAlbumContent$app_fuseRelease = libraryViewModel.queryRepresentativeAlbumContent$app_fuseRelease((Album) mediaEntity, d1Var);
                    if (objQueryRepresentativeAlbumContent$app_fuseRelease == aVar) {
                        return aVar;
                    }
                }
            }
            return collectionItemView;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        collectionItemView = d1Var.f44585a;
        p020ai.r.b(objQueryRepresentativeAlbumContent$app_fuseRelease);
        CollectionItemView collectionItemView2 = (CollectionItemView) objQueryRepresentativeAlbumContent$app_fuseRelease;
        return collectionItemView2 == null ? collectionItemView : collectionItemView2;
    }
}
