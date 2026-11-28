package p132g0;

import Ck.q0;
import N.n;
import O0.i;
import S.C2062f1;
import S.C2076l;
import S1.C2116k;
import S1.T;
import V0.C2558y;
import V0.C2559z;
import V0.r;
import X.C2680g;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library2.C3659q;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.C4338y;
import com.apple.mediaservices.amsuikit.ui.components.C4348e;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p024b0.C3002f0;
import p090e0.c;
import p090e0.d;
import p090e0.g;
import p172i0.h;
import p172i0.j;
import p252m1.A;
import p252m1.InterfaceC5453k;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f58430a = new T(true, 14);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<C2558y, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f58431a;

        public a(d dVar) {
            this.f58431a = dVar;
        }

        @Override // p308oi.q
        public final Unit invoke(C2558y c2558y, InterfaceC6988n interfaceC6988n, Integer num) {
            long j10 = c2558y.f23313a;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.f(j10) ? 4 : 2;
            }
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                o.b(this.f58431a.f57068c, j10, interfaceC6988n2, (iIntValue << 3) & 112);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C5267k implements p308oi.a<c> {
        @Override // p308oi.a
        public final c invoke() {
            return ((h) this.receiver).Y();
        }
    }

    public static final void a(g gVar, c cVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1904307118);
        int i11 = (c6994qI.O(gVar) ? 4 : 2) | i10 | (c6994qI.C(cVar) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            c6994qI.P(-1009482584);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            c6994qI.Y(false);
            boolean zC = c6994qI.C(cVar) | ((i11 & 14) == 4) | c6994qI.C(context);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C4348e(cVar, context, gVar, 1);
                c6994qI.t(objA);
            }
            n.b(null, null, (l) objA, c6994qI, 0, 3);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.commerce.activities.g(gVar, cVar, i10);
        }
    }

    public static final void b(final int i10, final long j10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1240244237);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.f(j10) ? 32 : 16;
        }
        if (c6994qI.s(i12 & 1, (i12 & 19) != 18)) {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            boolean zO = ((i12 & 14) == 4) | c6994qI.O(context);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = Integer.valueOf(context.obtainStyledAttributes(new int[]{i10}).getResourceId(0, -1));
                c6994qI.t(objA);
            }
            int iIntValue = ((Number) objA).intValue();
            if (iIntValue == -1) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: g0.l
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            int iM = o.m(i11 | 1);
                            o.b(i10, j10, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            Z0.c cVarA = p411u1.c.a(iIntValue, c6994qI, 0);
            boolean z10 = (i12 & 112) == 32;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = j10 == 16 ? null : new r(j10, 5);
                c6994qI.t(objA2);
            }
            C2076l.a(S0.r.a(C2062f1.n(i.a.f14365a, N.h.f12617j), cVarA, null, InterfaceC5453k.a.f64980b, 0.0f, (C2559z) objA2, 22), c6994qI, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p() { // from class: g0.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i11 | 1);
                    o.b(i10, j10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(g gVar, h hVar, p308oi.a<? extends A> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-2040393164);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(gVar) : c6994qI.C(gVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(hVar) : c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar) ? 256 : 128;
        }
        boolean z10 = false;
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            boolean z11 = (i11 & 112) == 32 || ((i11 & 64) != 0 && c6994qI.O(hVar));
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11 || objA == c0912a) {
                objA = new q(new q0(new C2680g(hVar, 3, aVar)));
                c6994qI.t(objA);
            }
            q qVar = (q) objA;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && c6994qI.C(gVar))) {
                z10 = true;
            }
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new C3659q(gVar, 3);
                c6994qI.t(objA2);
            }
            C2116k.a(qVar, (p308oi.a) objA2, f58430a, H0.i.c(1315155414, true, new n(hVar, 0, gVar), c6994qI), c6994qI, 3456, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4338y(gVar, hVar, aVar, i10, 1);
        }
    }

    public static final void d(i iVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1392105195);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            p172i0.g.a(iVar, j.f59406a, hVar, c6994qI, ((i11 << 6) & 7168) | (i11 & 14) | BR.textColorOverride);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3002f0(iVar, hVar, i10, 1);
        }
    }
}
