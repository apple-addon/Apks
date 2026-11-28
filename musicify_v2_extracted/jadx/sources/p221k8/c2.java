package p221k8;

import Bd.c;
import E1.M;
import K.U;
import O0.i;
import Rb.n;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.controls.f;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p308oi.a;
import p308oi.p;
import p446w0.O;
import p446w0.T;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 {
    public static final void a(i iVar, final String str, final C2558y c2558y, final int i10, final String str2, final String str3, final a onCardClicked, final a onSetListPlayed, InterfaceC6988n interfaceC6988n, final int i11) {
        final i iVar2;
        l.g(onCardClicked, "onCardClicked");
        l.g(onSetListPlayed, "onSetListPlayed");
        C6994q c6994qI = interfaceC6988n.i(582463666);
        int i12 = i11 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(c2558y) ? 256 : 128) | (c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(str3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onCardClicked) ? 1048576 : 524288) | (c6994qI.C(onSetListPlayed) ? 8388608 : 4194304);
        if ((4793491 & i12) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            i.a aVar = i.a.f14365a;
            c6994qI.P(-749135943);
            boolean z10 = (i12 & 3670016) == 1048576;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new f(1, onCardClicked);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarB = ExtensionsKt.b(U.c(aVar, false, null, null, (a) objA, 15), "concert_set_list_card", c6994qI);
            g gVar = ((p036bc.f) c6994qI.y(n.f17011f)).f35685j;
            E1 e10 = n.f17009d;
            T.a(iVarB, gVar, O.a(((p036bc.a) c6994qI.y(e10)).f35641a0, 0L, c6994qI, 0, 14), null, c.b(((p036bc.a) c6994qI.y(e10)).f35629P, M.f(c6994qI, R.dimen.widget_border_stroke_width)), H0.i.c(-904442460, true, new b2(str, c2558y, i10, onSetListPlayed, str2, str3), c6994qI), c6994qI, 196608, 8);
            c6994qI = c6994qI;
            iVar2 = aVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, c2558y, i10, str2, str3, onCardClicked, onSetListPlayed, i11) { // from class: k8.a2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f62302b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2558y f62303c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f62304d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f62305e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f62306f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ a f62307g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ a f62308h;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar2 = this.f62307g;
                    a aVar3 = this.f62308h;
                    c2.a(this.f62301a, this.f62302b, this.f62303c, this.f62304d, this.f62305e, this.f62306f, aVar2, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
