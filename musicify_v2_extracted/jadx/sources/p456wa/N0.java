package p456wa;

import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.Z3;
import X2.B;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.f;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.O;
import p446w0.T;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N0 {
    public static final void a(int i10, int i11, String str, ArrayList arrayList, List list, a onShareButtonClicked, InterfaceC6988n interfaceC6988n) {
        int i12;
        l.g(onShareButtonClicked, "onShareButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(-1754364948);
        if ((i11 & 48) == 0) {
            i12 = (c6994qI.C(arrayList) ? 32 : 16) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.e(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.C(list) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(onShareButtonClicked) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9361) == 9360 && c6994qI.j()) {
            c6994qI.I();
        } else {
            T.a(O0.h(i.a.f14365a, ((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 0.0f, 2), ((f) c6994qI.y(n.f17011f)).f35684i, O.a(((p036bc.a) c6994qI.y(n.f17009d)).f35666y, 0L, c6994qI, 0, 14), null, null, H0.i.c(-2021425734, true, new M0(i10, list, onShareButtonClicked, arrayList), c6994qI), c6994qI, 196608, 24);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new B(i10, i11, str, arrayList, list, onShareButtonClicked);
        }
    }

    public static final void b(final int i10, final int i11, final String str, final ArrayList arrayList, final List list, final a onShareButtonClicked, InterfaceC6988n interfaceC6988n) {
        l.g(onShareButtonClicked, "onShareButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(48894716);
        int i12 = i11 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.e(i10) ? 32 : 16) | (c6994qI.C(arrayList) ? 256 : 128) | (c6994qI.C(list) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onShareButtonClicked) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-674702935);
            if (str != null) {
                Z3.a(O0.h(aVar, ((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 0.0f, 2), str, null, false, null, c6994qI, ((i12 << 3) & 112) | 24576, 44);
            }
            c6994qI.Y(false);
            a(i10, (57344 & i12) | (i12 & 14) | ((i12 >> 3) & 112) | ((i12 << 3) & 896) | (i12 & 7168), str, arrayList, list, onShareButtonClicked, c6994qI);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, i11, str, arrayList, list, onShareButtonClicked) { // from class: wa.L0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f81943a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f81944b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ ArrayList f81945c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ List f81946d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f81947e;

                {
                    this.f81943a = str;
                    this.f81945c = arrayList;
                    this.f81946d = list;
                    this.f81947e = onShareButtonClicked;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    ArrayList arrayList2 = this.f81945c;
                    List list2 = this.f81946d;
                    a aVar3 = this.f81947e;
                    String str2 = this.f81943a;
                    N0.b(this.f81944b, iM, str2, arrayList2, list2, aVar3, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
