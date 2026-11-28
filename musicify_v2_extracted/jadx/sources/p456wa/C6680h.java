package p456wa;

import K.U;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2076l;
import S.O0;
import Sb.G1;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.e;
import p036bc.f;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p300oa.q;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: wa.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6680h {
    public static final void a(i iVar, final String str, final String str2, final String str3, final String str4, final p onClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        final i iVar2;
        C6994q c6994q;
        l.g(onClicked, "onClicked");
        C6994q c6994qI = interfaceC6988n.i(2037514023);
        int i11 = i10 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.O(str3) ? 2048 : 1024) | (c6994qI.O(str4) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onClicked) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            c6994q = c6994qI;
        } else {
            i.a aVar = i.a.f14365a;
            float f10 = C6682i.f82081a;
            float f11 = C6682i.f82083c;
            E1 e10 = n.f17008c;
            i iVarI = O0.i(aVar, ((p036bc.l) c6994qI.y(e10)).f35817b, f10, ((p036bc.l) c6994qI.y(e10)).f35817b, f11);
            c6994qI.P(-1632101217);
            boolean z10 = ((i11 & 112) == 32) | ((i11 & 7168) == 2048) | ((458752 & i11) == 131072);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new q(onClicked, str3, str, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarC = U.c(iVarI, false, null, null, (a) objA, 15);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            int i12 = (i11 >> 9) & 112;
            iVar2 = aVar;
            G1.a(null, str4, null, ((p036bc.l) c6994qI.y(e10)).f35824i, ((f) c6994qI.y(n.f17011f)).f35684i, false, p199j7.a.SPECIFIC_RECTANGLE.a(), null, null, null, 0, null, c6994qI, i12, 0, 4005);
            c6994q = c6994qI;
            e.b(true, H0.i.c(-124176065, true, new C6678g(str, str2, onClicked, str3), c6994q), c6994q, 54, 0);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, str3, str4, onClicked, i10) { // from class: wa.e

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f82057b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f82058c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f82059d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f82060e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p f82061f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str5 = this.f82059d;
                    String str6 = this.f82060e;
                    p pVar = this.f82061f;
                    C6680h.a(this.f82056a, this.f82057b, this.f82058c, str5, str6, pVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
