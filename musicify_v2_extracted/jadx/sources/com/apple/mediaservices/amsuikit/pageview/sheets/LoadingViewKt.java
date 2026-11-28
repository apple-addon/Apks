package com.apple.mediaservices.amsuikit.pageview.sheets;

import S.C2062f1;
import S.C2076l;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p446w0.C6455m5;
import p446w0.C6522w3;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LO0/i;", "modifier", "", "LoadingView", "(LO0/i;Lz0/n;II)V", "LoadingViewPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoadingViewKt {
    public static final void LoadingView(final O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(2073539247);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.e eVar = O0.c.a.f14343e;
            O0.i iVarA = C5651c1.a(iVar, "loading-view");
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C6522w3.a(null, 0L, 0.0f, 0L, 0, 0.0f, c6994qI, 0, 63);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i14 = i10;
                    int i15 = i11;
                    return LoadingViewKt.LoadingView$lambda$1(iVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingView$lambda$1(O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        LoadingView(iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void LoadingViewPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(214356374);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C6455m5.a(C2062f1.d(O0.i.a.f14365a, 1.0f), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$LoadingViewKt.INSTANCE.m377getLambda$448083407$AMSUIKit_release(), c6994qI, 12582918, 126);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4291k(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingViewPreview$lambda$2(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        LoadingViewPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
