package com.apple.android.music.player2;

import H.C1182p0;
import H.M0;
import H.N0;
import H.P0;
import I.C1230b0;
import I.C1239g;
import I.C1251m;
import J3.C1366x;
import K.C1565w;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.w1;
import S.x1;
import U1.C2421d;
import U1.C2422e;
import U1.C2423f;
import U1.C2424g;
import U1.C2426i;
import android.view.View;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.WeakHashMap;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.C7004v0;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f47325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U1.x f47326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoViewModel f47327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f47328d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f47329e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f47330f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f47331g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f47332h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f47333j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f47334k;
        public final /* synthetic */ String l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f47335x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f47336y;

        public a(long j10, U1.x xVar, FullScreenVideoViewModel fullScreenVideoViewModel, String str, long j11, String str2, long j12, String str3, String str4, p308oi.a aVar, String str5, p308oi.a aVar2, InterfaceC7000t0 interfaceC7000t0) {
            this.f47325a = j10;
            this.f47326b = xVar;
            this.f47327c = fullScreenVideoViewModel;
            this.f47328d = str;
            this.f47329e = j11;
            this.f47330f = str2;
            this.f47331g = j12;
            this.f47332h = str3;
            this.f47333j = str4;
            this.f47334k = aVar;
            this.l = str5;
            this.f47335x = aVar2;
            this.f47336y = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2;
            H.U AnimatedVisibility = u9;
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            O0.i.a aVar = O0.i.a.f14365a;
            C2076l.a(C2062f1.d(C1565w.b(AnimatedVisibility.b(aVar, C1182p0.e(null, 3), C1182p0.f(null, 3)), this.f47325a, V0.a0.f23213a), 1.0f), interfaceC6988n3, 0);
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            interfaceC6988n3.P(-1998673515);
            Object objA = interfaceC6988n3.A();
            Object obj = InterfaceC6988n.a.f86081a;
            if (objA == obj) {
                objA = new p506z0.B0(0L);
                interfaceC6988n3.t(objA);
            }
            Object objA2 = interfaceC6988n3.A();
            if (objA2 == obj) {
                Object c10 = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
                interfaceC6988n3.t(c10);
                objA2 = c10;
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
            O1.c cVar = (O1.c) interfaceC6988n3.y(C5675o0.f67966h);
            Object objA3 = interfaceC6988n3.A();
            if (objA3 == obj) {
                objA3 = new U1.F(cVar);
                interfaceC6988n3.t(objA3);
            }
            U1.F f10 = (U1.F) objA3;
            boolean zC = interfaceC6988n3.C(f10);
            U1.x xVar = this.f47326b;
            boolean zO = zC | interfaceC6988n3.O(xVar) | interfaceC6988n3.e(BR.isSwipingActionSupported);
            Object objA4 = interfaceC6988n3.A();
            if (zO || objA4 == obj) {
                objA4 = new T(interfaceC7000t0, f10, xVar);
                interfaceC6988n3.t(objA4);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA4;
            U1.C c11 = xVar instanceof U1.C ? (U1.C) xVar : null;
            f10.f21760a = c11;
            if (c11 != null) {
                c11.a();
            }
            boolean zIsNaN = Float.isNaN(f10.f21768i);
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f47327c;
            String str = this.f47328d;
            long j10 = this.f47329e;
            String str2 = this.f47330f;
            long j11 = this.f47331g;
            String str3 = this.f47332h;
            String str4 = this.f47333j;
            p308oi.a<Unit> aVar2 = this.f47334k;
            String str5 = this.l;
            p308oi.a<Unit> aVar3 = this.f47335x;
            InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f47336y;
            if (zIsNaN) {
                interfaceC6988n3.P(-1996827620);
                boolean zC2 = interfaceC6988n3.C(f10);
                Object objA5 = interfaceC6988n3.A();
                if (zC2 || objA5 == obj) {
                    objA5 = new W(f10);
                    interfaceC6988n3.t(objA5);
                }
                O0.i iVarB = p447w1.v.b(iVarD, false, (p308oi.l) objA5);
                X x10 = new X(interfaceC7000t0, fullScreenVideoViewModel, AnimatedVisibility, str, j10, str2, j11, str3, str4, aVar2, str5, aVar3, interfaceC7000t1);
                InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                p252m1.L.a(iVarB, H0.i.c(-207512644, true, x10, interfaceC6988n4), interfaceC5434a0, interfaceC6988n4, 48);
                interfaceC6988n4.J();
                interfaceC6988n2 = interfaceC6988n4;
            } else {
                interfaceC6988n3.P(-1997256040);
                float f11 = f10.f21768i;
                O0.i iVarI = F3.m.I(iVarD, f11, f11);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iK = interfaceC6988n3.K();
                J0 j0Q = interfaceC6988n3.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n3);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n3.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n3.G();
                if (interfaceC6988n3.g()) {
                    interfaceC6988n3.H(aVar4);
                } else {
                    interfaceC6988n3.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                if (interfaceC6988n3.g() || !kotlin.jvm.internal.l.c(interfaceC6988n3.A(), Integer.valueOf(iK))) {
                    F9.f.d(iK, interfaceC6988n3, iK, bVar);
                }
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                boolean zC3 = interfaceC6988n3.C(f10);
                Object objA6 = interfaceC6988n3.A();
                if (zC3 || objA6 == obj) {
                    objA6 = new U(f10);
                    interfaceC6988n3.t(objA6);
                }
                p252m1.L.a(p447w1.v.b(iVarI, false, (p308oi.l) objA6), H0.i.c(1131308473, true, new V(fullScreenVideoViewModel, AnimatedVisibility, str, j10, str2, j11, str3, str4, aVar2, str5, aVar3, interfaceC7000t1), interfaceC6988n3), interfaceC5434a0, interfaceC6988n3, 48);
                interfaceC6988n3.u();
                interfaceC6988n3.J();
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.J();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f47337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoViewModel f47338b;

        public b(float f10, FullScreenVideoViewModel fullScreenVideoViewModel) {
            this.f47337a = f10;
            this.f47338b = fullScreenVideoViewModel;
        }

        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            H.U AnimatedVisibility = u9;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            float f10 = this.f47337a;
            O0.i iVarJ = O0.j(iVarE, f10, 0.0f, f10, 0.0f, 10);
            k0.a(this.f47338b.getMediaSubtitle(), iVarJ, interfaceC6988n, 0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f47339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoViewModel f47340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f47341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f47342d;

        public c(float f10, FullScreenVideoViewModel fullScreenVideoViewModel, long j10, long j11) {
            this.f47339a = f10;
            this.f47340b = fullScreenVideoViewModel;
            this.f47341c = j10;
            this.f47342d = j11;
        }

        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            H.U AnimatedVisibility = u9;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            float f10 = this.f47339a;
            O0.i iVarJ = O0.j(iVarE, f10, 0.0f, f10, 0.0f, 10);
            String mediaTitle = this.f47340b.getMediaTitle();
            long j10 = this.f47342d;
            t0.a(iVarJ, mediaTitle, this.f47341c, j10, interfaceC6988n, 0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.x f47343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f47344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f47345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f47346d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6998s0 f47347e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f47348f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoViewModel f47349g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f47350h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ float f47351j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ D1<O1.f> f47352k;
        public final /* synthetic */ InterfaceC7000t0<Boolean> l;

        public d(U1.x xVar, String str, String str2, InterfaceC7000t0 interfaceC7000t0, InterfaceC6998s0 interfaceC6998s0, InterfaceC7000t0 interfaceC7000t1, FullScreenVideoViewModel fullScreenVideoViewModel, String str3, float f10, D1 d10, InterfaceC7000t0 interfaceC7000t2) {
            this.f47343a = xVar;
            this.f47344b = str;
            this.f47345c = str2;
            this.f47346d = interfaceC7000t0;
            this.f47347e = interfaceC6998s0;
            this.f47348f = interfaceC7000t1;
            this.f47349g = fullScreenVideoViewModel;
            this.f47350h = str3;
            this.f47351j = f10;
            this.f47352k = d10;
            this.l = interfaceC7000t2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            H.U AnimatedVisibility = u9;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarJ = O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13);
            interfaceC6988n2.P(-1998673515);
            Object objA = interfaceC6988n2.A();
            Object obj = InterfaceC6988n.a.f86081a;
            if (objA == obj) {
                objA = new p506z0.B0(0L);
                interfaceC6988n2.t(objA);
            }
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == obj) {
                Object c10 = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
                interfaceC6988n2.t(c10);
                objA2 = c10;
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
            O1.c cVar = (O1.c) interfaceC6988n2.y(C5675o0.f67966h);
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == obj) {
                objA3 = new U1.F(cVar);
                interfaceC6988n2.t(objA3);
            }
            U1.F f10 = (U1.F) objA3;
            boolean zC = interfaceC6988n2.C(f10);
            U1.x xVar = this.f47343a;
            boolean zO = zC | interfaceC6988n2.O(xVar) | interfaceC6988n2.e(BR.isSwipingActionSupported);
            Object objA4 = interfaceC6988n2.A();
            if (zO || objA4 == obj) {
                objA4 = new C3987d0(interfaceC7000t0, f10, xVar);
                interfaceC6988n2.t(objA4);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA4;
            U1.C c11 = xVar instanceof U1.C ? (U1.C) xVar : null;
            f10.f21760a = c11;
            if (c11 != null) {
                c11.a();
            }
            boolean zIsNaN = Float.isNaN(f10.f21768i);
            InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f47346d;
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f47349g;
            D1<O1.f> d10 = this.f47352k;
            InterfaceC7000t0<Boolean> interfaceC7000t2 = this.l;
            String str = this.f47344b;
            String str2 = this.f47345c;
            InterfaceC6998s0 interfaceC6998s0 = this.f47347e;
            InterfaceC7000t0 interfaceC7000t3 = this.f47348f;
            String str3 = this.f47350h;
            float f11 = this.f47351j;
            if (zIsNaN) {
                interfaceC6988n2.P(-1996827620);
                boolean zC2 = interfaceC6988n2.C(f10);
                Object objA5 = interfaceC6988n2.A();
                if (zC2 || objA5 == obj) {
                    objA5 = new V0.g0(f10, 1);
                    interfaceC6988n2.t(objA5);
                }
                p252m1.L.a(p447w1.v.b(iVarJ, false, (p308oi.l) objA5), H0.i.c(-207512644, true, new g0(interfaceC7000t0, str, str2, interfaceC7000t1, interfaceC6998s0, interfaceC7000t3, fullScreenVideoViewModel, str3, f11, d10, interfaceC7000t2), interfaceC6988n2), interfaceC5434a0, interfaceC6988n2, 48);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1997256040);
                float f12 = f10.f21768i;
                O0.i iVarI = F3.m.I(iVarJ, f12, f12);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iK = interfaceC6988n2.K();
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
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
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                    F9.f.d(iK, interfaceC6988n2, iK, bVar);
                }
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                boolean zC3 = interfaceC6988n2.C(f10);
                Object objA6 = interfaceC6988n2.A();
                if (zC3 || objA6 == obj) {
                    objA6 = new e0(f10);
                    interfaceC6988n2.t(objA6);
                }
                p252m1.L.a(p447w1.v.b(iVarI, false, (p308oi.l) objA6), H0.i.c(1131308473, true, new f0(str, str2, interfaceC7000t1, interfaceC6998s0, interfaceC7000t3, fullScreenVideoViewModel, str3, f11, d10, interfaceC7000t2), interfaceC6988n2), interfaceC5434a0, interfaceC6988n2, 48);
                interfaceC6988n2.u();
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(p308oi.a<Unit> onVolumeMuteToggleClick, p308oi.a<Unit> onExitClick, InterfaceC6988n interfaceC6988n, int i10) {
        final String str;
        final String str2;
        String str3;
        int i11;
        float f10;
        int i12;
        N0 n0B;
        boolean z10;
        P0 p0B;
        final int i13;
        boolean z11;
        N0 n0B2;
        boolean z12;
        P0 p0B2;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(onVolumeMuteToggleClick, "onVolumeMuteToggleClick");
        kotlin.jvm.internal.l.g(onExitClick, "onExitClick");
        C6994q c6994qI = interfaceC6988n.i(-1921199316);
        if (((i10 | (c6994qI.C(onVolumeMuteToggleClick) ? 4 : 2) | (c6994qI.C(onExitClick) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            C2086q c2086q = C2086q.f18836a;
            long jA = p411u1.a.a(c6994qI, R.color.black_alpha_25);
            long jA2 = p411u1.a.a(c6994qI, R.color.white_alpha_94);
            long j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
            E1 e10 = Rb.n.f17008c;
            final float f11 = ((p036bc.l) c6994qI.y(e10)).f35817b;
            String[] strArr = {"rewindId", "playPauseSwitcherId", "fastForwardId", "exitId", "volumeMuteSwitcherId"};
            final String str4 = strArr[0];
            final String str5 = strArr[1];
            String str6 = strArr[2];
            final String str7 = strArr[3];
            String str8 = strArr[4];
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            final float fD = x1.b(w1.a.c(c6994qI).f18878m, c6994qI).d();
            final float f12 = ((p036bc.l) c6994qI.y(e10)).f35838y;
            final float f13 = ((p036bc.l) c6994qI.y(e10)).f35839z;
            c6994qI.P(-159177467);
            boolean zO = c6994qI.O(str4) | c6994qI.O(str5) | c6994qI.O(str6) | c6994qI.O(str7) | c6994qI.O(str8) | c6994qI.d(fD) | c6994qI.d(f12) | c6994qI.d(f13) | c6994qI.d(f11);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                str = str8;
                str2 = str6;
                objA = new p308oi.l() { // from class: com.apple.android.music.player2.L
                    @Override // p308oi.l
                    public final Object invoke(Object obj) throws Y1.g {
                        U1.s ConstraintSet = (U1.s) obj;
                        kotlin.jvm.internal.l.g(ConstraintSet, "$this$ConstraintSet");
                        C2424g c2424g = new C2424g(str4);
                        C2424g c2424g2 = new C2424g(str5);
                        C2424g c2424g3 = new C2424g(str2);
                        C2424g c2424g4 = new C2424g(str7);
                        C2424g c2424g5 = new C2424g(str);
                        U1.j.a aVarG = ConstraintSet.g(fD);
                        U1.j.b bVarE = ConstraintSet.e(f12);
                        U1.j.b bVarE2 = ConstraintSet.e(f13);
                        float f14 = f11;
                        U1.j.b bVarF = ConstraintSet.f(f14);
                        U1.j.b bVarD = ConstraintSet.d(f14);
                        C2423f c2423f = new C2423f(c2424g.f21792c, ConstraintSet.b(c2424g));
                        C2423f.a(c2423f, c2424g2);
                        U1.I.a(c2423f.f21785d, bVarE, 0.0f, 6);
                        U1.I.a(c2423f.f21787f, c2424g2.f21793d, 0.0f, 6);
                        Unit unit = Unit.f62964a;
                        C2423f c2423f2 = new C2423f(c2424g2.f21792c, ConstraintSet.b(c2424g2));
                        C2423f.a(c2423f2, c2423f2.f21784c);
                        U1.I.a(c2423f2.f21785d, c2424g.f21795f, 0.0f, 6);
                        U1.I.a(c2423f2.f21787f, c2424g3.f21793d, 0.0f, 6);
                        Unit unit2 = Unit.f62964a;
                        C2423f c2423f3 = new C2423f(c2424g3.f21792c, ConstraintSet.b(c2424g3));
                        C2423f.a(c2423f3, c2424g2);
                        U1.I.a(c2423f3.f21785d, c2424g2.f21795f, 0.0f, 6);
                        U1.I.a(c2423f3.f21787f, bVarE2, 0.0f, 6);
                        Unit unit3 = Unit.f62964a;
                        Y1.f fVarB = ConstraintSet.b(ConstraintSet.i(new U1.D[]{c2424g, c2424g2, c2424g3}, C2421d.f21777c));
                        new C2424g("parent");
                        C2422e c2422e = new C2422e(fVarB, -2);
                        C2422e c2422e2 = new C2422e(fVarB, -1);
                        U1.I.a(c2422e, bVarE, 0.0f, 6);
                        U1.I.a(c2422e2, bVarE2, 0.0f, 6);
                        Unit unit4 = Unit.f62964a;
                        C2423f c2423f4 = new C2423f(c2424g4.f21792c, ConstraintSet.b(c2424g4));
                        U1.z.b(c2423f4.f21786e, aVarG, 0.0f, 6);
                        U1.I.a(c2423f4.f21785d, bVarF, 0.0f, 6);
                        C2423f c2423f5 = new C2423f(c2424g5.f21792c, ConstraintSet.b(c2424g5));
                        U1.z.b(c2423f5.f21786e, aVarG, 0.0f, 6);
                        U1.I.a(c2423f5.f21787f, bVarD, 0.0f, 6);
                        return Unit.f62964a;
                    }
                };
                str3 = str5;
                c6994qI.t(objA);
            } else {
                str = str8;
                str3 = str5;
                str2 = str6;
            }
            c6994qI.Y(false);
            U1.x xVar = new U1.x((p308oi.l) objA);
            c6994qI.P(-159116762);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C1230b0(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
                c6994qI.t(objA2);
            }
            C1230b0 c1230b0 = (C1230b0) objA2;
            c6994qI.Y(false);
            c1230b0.I(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
            c6994qI.P(-159109978);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new C1230b0(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
                c6994qI.t(objA3);
            }
            C1230b0 c1230b1 = (C1230b0) objA3;
            c6994qI.Y(false);
            c1230b1.I(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
            c6994qI.P(-159103290);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = new C1230b0(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
                c6994qI.t(objA4);
            }
            C1230b0 c1230b2 = (C1230b0) objA4;
            c6994qI.Y(false);
            c1230b2.I(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
            c6994qI.P(-159090303);
            Object objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                objA5 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA5);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA5;
            c6994qI.Y(false);
            if (c1230b0.C() && ((Boolean) c1230b0.f6712b.getValue()).booleanValue() && c1230b1.C() && ((Boolean) c1230b1.f6712b.getValue()).booleanValue() && c1230b2.C() && ((Boolean) c1230b2.f6712b.getValue()).booleanValue()) {
                interfaceC7000t0.setValue(Boolean.FALSE);
            }
            H.S.b(c1230b0, null, M0.f5674a, H.O0.f5679a, null, H0.i.c(-157206130, true, new a(jA, xVar, fullScreenVideoViewModel, str4, jA2, str3, j10, str2, str7, onExitClick, str, onVolumeMuteToggleClick, interfaceC7000t0), c6994qI), c6994qI, 196608);
            c6994qI.P(-158817439);
            Object objA6 = c6994qI.A();
            if (objA6 == c0912a) {
                objA6 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA6);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA6;
            c6994qI.Y(false);
            if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                i11 = 2;
                f10 = K.f47273b * 2;
            } else {
                i11 = 2;
                f10 = K.f47273b;
            }
            int i14 = i11;
            D1 d1A = C1239g.a(f10, C1251m.e(0.0f, 200.0f, null, 5), "timeSliderHeight", c6994qI, BR.textColorOverride, 8);
            O0.i iVarA = c2086q.a(aVar, O0.c.a.f14346h);
            float fA = x1.b(w1.a.c(c6994qI).f18878m, c6994qI).a();
            float f14 = ((p036bc.l) c6994qI.y(e10)).f35809A;
            if (fA < f14) {
                fA = f14;
            }
            O0.i iVarE = C2062f1.e(O0.j(iVarA, 0.0f, 0.0f, 0.0f, fA - ((((O1.f) d1A.getValue()).f14397a - K.f47273b) / i14), 7), 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarE, c6994qI);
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
            final int iF = ExtensionsKt.f(K.f47272a, c6994qI);
            c6994qI.P(1792966791);
            if (b(interfaceC7000t0)) {
                i12 = 3;
                n0B = C1182p0.e(null, 3);
            } else {
                i12 = 3;
                N0 n0E = C1182p0.e(null, 3);
                c6994qI.P(1792971835);
                boolean zE = c6994qI.e(iF);
                Object objA7 = c6994qI.A();
                if (zE || objA7 == c0912a) {
                    objA7 = new p308oi.l() { // from class: com.apple.android.music.player2.M
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(iF);
                        }
                    };
                    c6994qI.t(objA7);
                }
                c6994qI.Y(false);
                n0B = n0E.b(C1182p0.k((p308oi.l) objA7, 1));
            }
            c6994qI.Y(false);
            c6994qI.P(1792976713);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                p0B = C1182p0.f(null, i12);
                z10 = true;
            } else {
                P0 p0F = C1182p0.f(null, i12);
                c6994qI.P(1792981819);
                boolean zE2 = c6994qI.e(iF);
                Object objA8 = c6994qI.A();
                if (zE2 || objA8 == c0912a) {
                    objA8 = new p308oi.l() { // from class: com.apple.android.music.player2.M
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(iF);
                        }
                    };
                    c6994qI.t(objA8);
                }
                c6994qI.Y(false);
                z10 = true;
                p0B = p0F.b(C1182p0.l((p308oi.l) objA8, 1));
            }
            c6994qI.Y(false);
            H.S.e(c1230b1, null, n0B, p0B, null, H0.i.c(-1304390184, z10, new b(f11, fullScreenVideoViewModel), c6994qI), c6994qI, 1572870);
            c6994qI.P(1793001639);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                n0B2 = C1182p0.e(null, 3);
                i13 = iF;
                z11 = false;
            } else {
                N0 n0E2 = C1182p0.e(null, 3);
                c6994qI.P(1793006683);
                i13 = iF;
                boolean zE3 = c6994qI.e(i13);
                Object objA9 = c6994qI.A();
                if (zE3 || objA9 == c0912a) {
                    objA9 = new p308oi.l() { // from class: com.apple.android.music.player2.M
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(i13);
                        }
                    };
                    c6994qI.t(objA9);
                }
                z11 = false;
                c6994qI.Y(false);
                n0B2 = n0E2.b(C1182p0.k((p308oi.l) objA9, 1));
            }
            c6994qI.Y(z11);
            c6994qI.P(1793011561);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                p0B2 = C1182p0.f(null, 3);
                z12 = true;
            } else {
                P0 p0F2 = C1182p0.f(null, 3);
                c6994qI.P(1793016667);
                boolean zE4 = c6994qI.e(i13);
                Object objA10 = c6994qI.A();
                if (zE4 || objA10 == c0912a) {
                    objA10 = new p308oi.l() { // from class: com.apple.android.music.player2.M
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(i13);
                        }
                    };
                    c6994qI.t(objA10);
                }
                c6994qI.Y(z11);
                z12 = true;
                p0B2 = p0F2.b(C1182p0.l((p308oi.l) objA10, 1));
            }
            P0 p8 = p0B2;
            c6994qI.Y(z11);
            final int i15 = i13;
            boolean z13 = z11;
            boolean z14 = z12;
            H.S.e(c1230b2, null, n0B2, p8, null, H0.i.c(1124784897, z14, new c(f11, fullScreenVideoViewModel, jA2, j10), c6994qI), c6994qI, 1572870);
            String[] strArr2 = {"elapsedTimeId", "remainingTimeId", "timeSliderId"};
            final String str9 = strArr2[z13 ? 1 : 0];
            final String str10 = strArr2[z14 ? 1 : 0];
            final String str11 = strArr2[2];
            c6994qI.P(1793047789);
            boolean zO2 = c6994qI.O(str9) | c6994qI.O(str10) | c6994qI.O(str11) | c6994qI.d(f11);
            Object objA11 = c6994qI.A();
            if (zO2 || objA11 == c0912a) {
                objA11 = new p308oi.l() { // from class: com.apple.android.music.player2.N
                    @Override // p308oi.l
                    public final Object invoke(Object obj) throws Y1.g {
                        U1.s ConstraintSet = (U1.s) obj;
                        kotlin.jvm.internal.l.g(ConstraintSet, "$this$ConstraintSet");
                        C2424g c2424g = new C2424g(str9);
                        C2424g c2424g2 = new C2424g(str10);
                        C2424g c2424g3 = new C2424g(str11);
                        float f15 = f11;
                        U1.j.b bVarF = ConstraintSet.f(f15);
                        U1.j.b bVarD = ConstraintSet.d(f15);
                        C2423f c2423f = new C2423f(c2424g.f21792c, ConstraintSet.b(c2424g));
                        C2426i c2426i = c2423f.f21786e;
                        U1.j.a aVar3 = c2424g3.f21796g;
                        U1.z.b(c2426i, aVar3, 0.0f, 6);
                        U1.z.b(c2423f.f21788g, c2423f.f21784c.f21796g, 0.0f, 6);
                        U1.I.a(c2423f.f21785d, bVarF, 0.0f, 6);
                        U1.I.a(c2423f.f21787f, c2424g2.f21793d, 0.0f, 6);
                        Unit unit = Unit.f62964a;
                        C2423f c2423f2 = new C2423f(c2424g2.f21792c, ConstraintSet.b(c2424g2));
                        U1.z.b(c2423f2.f21786e, aVar3, 0.0f, 6);
                        U1.z.b(c2423f2.f21788g, c2423f2.f21784c.f21796g, 0.0f, 6);
                        U1.I.a(c2423f2.f21785d, c2424g.f21795f, 0.0f, 6);
                        U1.I.a(c2423f2.f21787f, bVarD, 0.0f, 6);
                        Unit unit2 = Unit.f62964a;
                        C2423f c2423f3 = new C2423f(c2424g3.f21792c, ConstraintSet.b(c2424g3));
                        U1.z.b(c2423f3.f21786e, c2423f3.f21784c.f21794e, 0.0f, 6);
                        U1.z.b(c2423f3.f21788g, c2424g.f21794e, 0.0f, 6);
                        U1.I.a(c2423f3.f21785d, bVarF, 0.0f, 6);
                        U1.I.a(c2423f3.f21787f, bVarD, 0.0f, 6);
                        Unit unit3 = Unit.f62964a;
                        Y1.f fVarB = ConstraintSet.b(ConstraintSet.i(new U1.D[]{c2424g, c2424g2}, C2421d.f21778d));
                        new C2424g("parent");
                        C2422e c2422e = new C2422e(fVarB, -2);
                        C2422e c2422e2 = new C2422e(fVarB, -1);
                        U1.I.a(c2422e, bVarF, 0.0f, 6);
                        U1.I.a(c2422e2, bVarD, 0.0f, 6);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA11);
            }
            c6994qI.Y(z13);
            U1.x xVar2 = new U1.x((p308oi.l) objA11);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(fullScreenVideoViewModel.getPlaybackPositionMillis(), c6994qI);
            c6994qI.P(1793105193);
            Object objA12 = c6994qI.A();
            if (objA12 == c0912a) {
                objA12 = new p506z0.B0(0L);
                c6994qI.t(objA12);
            }
            InterfaceC6998s0 interfaceC6998s0 = (InterfaceC6998s0) objA12;
            c6994qI.Y(z13);
            boolean z15 = (fullScreenVideoViewModel.getArePlayerControlsVisible() || ((Boolean) interfaceC7000t1.getValue()).booleanValue()) ? true : z13 ? 1 : 0;
            N0 n0E3 = C1182p0.e(null, 3);
            c6994qI.P(1793114003);
            boolean zE5 = c6994qI.e(i15);
            Object objA13 = c6994qI.A();
            if (zE5 || objA13 == c0912a) {
                objA13 = new p308oi.l() { // from class: com.apple.android.music.player2.M
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        ((Integer) obj).intValue();
                        return Integer.valueOf(i15);
                    }
                };
                c6994qI.t(objA13);
            }
            c6994qI.Y(false);
            N0 n0B3 = n0E3.b(C1182p0.k((p308oi.l) objA13, 1));
            P0 p0F3 = C1182p0.f(null, 3);
            c6994qI.P(1793119891);
            boolean zE6 = c6994qI.e(i15);
            Object objA14 = c6994qI.A();
            if (zE6 || objA14 == c0912a) {
                objA14 = new p308oi.l() { // from class: com.apple.android.music.player2.M
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        ((Integer) obj).intValue();
                        return Integer.valueOf(i15);
                    }
                };
                c6994qI.t(objA14);
            }
            c6994qI.Y(false);
            P0 p0B3 = p0F3.b(C1182p0.l((p308oi.l) objA14, 1));
            H0.h hVarC = H0.i.c(990202208, true, new d(xVar2, str9, str10, interfaceC7000t1, interfaceC6998s0, interfaceC7000t0C, fullScreenVideoViewModel, str11, f11, d1A, interfaceC7000t0), c6994qI);
            c6994q = c6994qI;
            H.S.f(z15, null, n0B3, p0B3, null, hVarC, c6994q, 1572870, 18);
            c6994q.Y(true);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O(i10, 0, onVolumeMuteToggleClick, onExitClick);
        }
    }

    public static final boolean b(InterfaceC7000t0<Boolean> interfaceC7000t0) {
        return interfaceC7000t0.getValue().booleanValue();
    }
}
