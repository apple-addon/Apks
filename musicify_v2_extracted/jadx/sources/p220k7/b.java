package p220k7;

import Ba.C0961d;
import K.K0;
import N8.d;
import O0.i;
import O1.q;
import Sa.F;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p033b9.C3095i;
import p268mh.C5525w;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(g anchor, final C5525w c5525w, final d dVar, a onDismissed, i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        g gVar;
        a aVar;
        final i iVar2;
        l.g(anchor, "anchor");
        l.g(onDismissed, "onDismissed");
        C6994q c6994qI = interfaceC6988n.i(656812967);
        int i11 = i10 | (c6994qI.O(anchor) ? 4 : 2) | (c6994qI.O(c5525w) ? 32 : 16) | (c6994qI.C(dVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onDismissed) ? 16384 : C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            gVar = anchor;
            aVar = onDismissed;
        } else {
            i.a aVar2 = i.a.f14365a;
            U0.d dVar2 = (U0.d) anchor.f61888b.getValue();
            if (dVar2 == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0961d(anchor, c5525w, dVar, onDismissed, i10, 1);
                    return;
                }
                return;
            }
            gVar = anchor;
            aVar = onDismissed;
            String str = f.f61884a;
            c6994qI.P(-1222354616);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new F(4);
                c6994qI.t(objA);
            }
            a aVar3 = (a) objA;
            c6994qI.Y(false);
            c6994qI.P(-1222352871);
            boolean zC = c6994qI.C(dVar);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new K0(dVar, 6);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            G.b.b(dVar, str, null, aVar3, (a) objA2, null, c6994qI, ((i11 >> 9) & 14) | 3504, 32);
            c6994qI.P(-1222346857);
            boolean z10 = ((i11 & 14) == 4) | ((57344 & i11) == 16384);
            Object objA3 = c6994qI.A();
            if (z10 || objA3 == c0912a) {
                objA3 = new C3095i(gVar, 4, aVar);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            iVar2 = aVar2;
            i.a(dVar2, (a) objA3, c5525w, q.s(c6994qI, R.string.tooltip_classical_description_album), iVar2, c6994qI, ((i11 << 3) & 896) | 24576, 0);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            final g gVar2 = gVar;
            final a aVar4 = aVar;
            s0A1.f85921d = new p(c5525w, dVar, aVar4, iVar2, i10) { // from class: k7.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C5525w f61879b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ d f61880c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f61881d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ i f61882e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(385);
                    C5525w c5525w2 = this.f61879b;
                    p308oi.a aVar5 = this.f61881d;
                    i iVar3 = this.f61882e;
                    b.a(this.f61878a, c5525w2, this.f61880c, aVar5, iVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
