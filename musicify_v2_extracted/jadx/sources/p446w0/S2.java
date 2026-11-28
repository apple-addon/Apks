package p446w0;

import C4.f;
import H0.h;
import I.B0;
import I.C1231c;
import L0.d;
import O1.c;
import O1.n;
import Sa.G;
import Sb.F5;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.UUID;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S2 {
    public static final void a(final a aVar, final long j10, final O2 o10, final C1231c c1231c, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        a aVar2;
        int i11;
        O2 o11;
        final n nVar;
        boolean z10;
        Object obj;
        C6994q c6994qI = interfaceC6988n.i(766784632);
        if ((i10 & 6) == 0) {
            aVar2 = aVar;
            i11 = (c6994qI.C(aVar2) ? 4 : 2) | i10;
        } else {
            aVar2 = aVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            o11 = o10;
            i11 |= c6994qI.O(o11) ? 256 : 128;
        } else {
            o11 = o10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c6994qI.O(c1231c) : c6994qI.C(c1231c) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c6994qI.s(i11 & 1, (i11 & 9363) != 9362)) {
            View view = (View) c6994qI.y(AndroidCompositionLocals_androidKt.f29976f);
            c cVar = (c) c6994qI.y(C5675o0.f67966h);
            n nVar2 = (n) c6994qI.y(C5675o0.f67971n);
            C6994q.b bVarL = c6994qI.L();
            InterfaceC7000t0 interfaceC7000t0J = f.j(hVar, c6994qI);
            Object[] objArr = new Object[0];
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new G(10);
                c6994qI.t(objA);
            }
            UUID uuid = (UUID) d.d(objArr, (a) objA, c6994qI, 48);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                S s10 = V.f85954a;
                objA2 = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA2;
            boolean zO = c6994qI.O(view) | c6994qI.O(cVar);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                DialogC6473p2 dialogC6473p2 = new DialogC6473p2(aVar2, o11, j10, view, nVar2, cVar, uuid, c1231c, g10);
                nVar = nVar2;
                z10 = true;
                h hVar2 = new h(-1051373467, new R2(interfaceC7000t0J), true);
                C6466o2 c6466o2 = dialogC6473p2.f79593h;
                c6466o2.setParentCompositionContext(bVarL);
                c6466o2.l.setValue(hVar2);
                c6466o2.f79550x = true;
                c6466o2.c();
                c6994qI.t(dialogC6473p2);
                obj = dialogC6473p2;
            } else {
                nVar = nVar2;
                z10 = true;
                obj = objA3;
            }
            final DialogC6473p2 dialogC6473p3 = (DialogC6473p2) obj;
            boolean zC = c6994qI.C(dialogC6473p3);
            Object objA4 = c6994qI.A();
            if (zC || objA4 == c0912a) {
                objA4 = new F5(dialogC6473p3, 12);
                c6994qI.t(objA4);
            }
            V.c(dialogC6473p3, (l) objA4, c6994qI);
            boolean zC2 = c6994qI.C(dialogC6473p3) | ((i11 & 14) == 4 ? z10 : false) | ((i11 & 896) == 256 ? z10 : false) | ((i11 & 112) == 32 ? z10 : false) | c6994qI.e(nVar.ordinal());
            Object objA5 = c6994qI.A();
            if (zC2 || objA5 == c0912a) {
                a aVar3 = new a() { // from class: w0.P2
                    @Override // p308oi.a
                    public final Object invoke() {
                        dialogC6473p3.c(aVar, o10, j10, nVar);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(aVar3);
                objA5 = aVar3;
            }
            c6994qI.D((a) objA5);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.Q2
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar;
                    S2.a(aVar, j10, o10, c1231c, hVar3, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
