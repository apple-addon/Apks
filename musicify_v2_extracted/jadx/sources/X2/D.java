package X2;

import Nj.K;
import Sb.C2177d3;
import U5.C2429c;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p175i3.b, s.b, p175i3.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25503a = new a();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, i3.b] */
        @Override // p308oi.p
        public final p175i3.b invoke(p175i3.b bVar, s.b bVar2) {
            s.b bVar3 = bVar2;
            return bVar3 instanceof p175i3.b ? bVar3 : bVar;
        }
    }

    public static final void a(E e10, String str, s sVar, int i10, C2704f c2704f, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        int i14;
        final E e11;
        final String str2;
        final s sVar2;
        final int i15;
        final C2704f c2704f2;
        C6994q c6994qI = interfaceC6988n.i(491792371);
        int i16 = (c6994qI.O(e10) ? 4 : 2) | i11 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(sVar) ? 256 : 128);
        int i17 = i12 & 8;
        if (i17 != 0) {
            i13 = i16 | 3072;
        } else {
            i13 = i16 | (c6994qI.e(i10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i18 = i12 & 16;
        if (i18 != 0) {
            i14 = i13 | 24576;
        } else {
            i14 = i13 | ((32768 & i11) == 0 ? c6994qI.O(c2704f) : c6994qI.C(c2704f) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        }
        if ((i14 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c2704f2 = c2704f;
            i15 = i10;
            sVar2 = sVar;
            str2 = str;
            e11 = e10;
        } else {
            if (i17 != 0) {
                i10 = 1;
            }
            int i19 = i10;
            if (i18 != 0) {
                c2704f = null;
            }
            C2704f c2704f3 = c2704f;
            b(e10, str, sVar, i19, c2704f3, c6994qI, (i14 & 14) | 196608 | (i14 & 112) | (i14 & 896) | (i14 & 7168) | (57344 & i14));
            e11 = e10;
            str2 = str;
            sVar2 = sVar;
            i15 = i19;
            c2704f2 = c2704f3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: X2.w
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    E e12 = e11;
                    C2704f c2704f4 = c2704f2;
                    D.a(e12, str2, sVar2, i15, c2704f4, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(E e10, String str, s sVar, int i10, C2704f c2704f, InterfaceC6988n interfaceC6988n, int i11) {
        int i12;
        s sVarD;
        C6994q c6994qI = interfaceC6988n.i(2075067909);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? c6994qI.O(e10) : c6994qI.C(e10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(sVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.e(i10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= (32768 & i11) == 0 ? c6994qI.O(c2704f) : c6994qI.C(c2704f) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.O(null) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i12) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (str != null) {
                c6994qI.z(884096034);
                c6994qI.z(5004770);
                boolean z10 = (i12 & 112) == 32;
                Object objA = c6994qI.A();
                if (z10 || objA == c0912a) {
                    objA = new C2429c(str, 1);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                p175i3.a aVar = new p175i3.a();
                ((p308oi.l) objA).invoke(aVar);
                sVarD = sVar.d(new p175i3.b(aVar));
                c6994qI.Y(false);
            } else {
                c6994qI.z(884190429);
                c6994qI.Y(false);
                sVarD = sVar;
            }
            c6994qI.z(1849434622);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C.f25502a;
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p308oi.a aVar2 = (p308oi.a) ((p445vi.g) objA2);
            c6994qI.z(-1115894518);
            c6994qI.z(1886828752);
            if (!(c6994qI.f86142a instanceof C2700b)) {
                K.g();
                throw null;
            }
            c6994qI.l();
            if (c6994qI.f86139S) {
                c6994qI.H(new t(aVar2));
            } else {
                c6994qI.r();
            }
            H1.c(e10, new x(0, (byte) 0), c6994qI);
            H1.c(sVarD, new y(0), c6994qI);
            H1.c(new p135g3.m(i10), new C2177d3(1), c6994qI);
            H1.c(c2704f, new z(), c6994qI);
            H1.c(null, new A(0), c6994qI);
            c6994qI.Y(true);
            c6994qI.Y(false);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new B(e10, str, sVar, i10, c2704f, i11);
        }
    }

    public static final boolean c(n nVar) {
        String str = null;
        p175i3.b bVar = (p175i3.b) nVar.f25523a.b(null, a.f25503a);
        p175i3.a aVar = bVar != null ? bVar.f59558a : null;
        if (aVar != null) {
            Object obj = aVar.f59557a.get(p175i3.c.f59559a);
            if (obj == null) {
                obj = null;
            }
            List list = (List) obj;
            if (list != null) {
                str = (String) list.get(0);
            }
        }
        return str == null || str.length() == 0;
    }
}
