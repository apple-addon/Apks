package p456wa;

import B3.h;
import F2.a;
import O0.c;
import O0.e;
import O0.i;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.D0;
import V.C2526q;
import V0.C2541g;
import V0.C2558y;
import V0.a0;
import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: wa.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6694o {
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.util.Map] */
    public static final void a(i iVar, int i10, List list, InterfaceC6988n interfaceC6988n, int i11) {
        C6994q c6994qI = interfaceC6988n.i(-75054078);
        if ((((c6994qI.e(i10) ? 32 : 16) | i11 | (c6994qI.C(list) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int i12 = i10 != -1 ? (i10 - 2015) % 10 : -1;
            List list2 = h.m(c6994qI) ? (List) P0.f81971b.get(Integer.valueOf(i12)) : (List) P0.f81970a.get(Integer.valueOf(i12));
            List list3 = list2;
            if (list3 != null && !list3.isEmpty()) {
                b(iVar, list2, (Bitmap) v.e0(0, list), (Bitmap) v.e0(1, list), (Bitmap) v.e0(2, list), c6994qI, 6);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2526q(iVar, i10, list, i11, 2);
        }
    }

    public static final void b(final i iVar, final List list, final Bitmap bitmap, final Bitmap bitmap2, final Bitmap bitmap3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float f10;
        C6994q c6994qI = interfaceC6988n.i(1592193945);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(list) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(bitmap) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(bitmap2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(bitmap3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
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
            C2086q c2086q = C2086q.f18836a;
            C2558y c2558y = (C2558y) v.e0(0, list);
            c6994qI.P(-298319389);
            e eVar = c.a.f14341c;
            i.a aVar2 = i.a.f14365a;
            if (bitmap != null && c2558y != null) {
                i iVarA = c2086q.a(aVar2, eVar);
                float f11 = C6696p.f82128a;
                R1.a(new C2541g(bitmap), a.b(iVarA, f11, f11, null), c2558y.f23313a, c6994qI, 48);
            }
            c6994qI.Y(false);
            C2558y c2558y2 = (C2558y) v.e0(1, list);
            c6994qI.P(-298302523);
            a0.a aVar3 = a0.f23213a;
            if (bitmap2 == null || c2558y2 == null) {
                f10 = 0.0f;
            } else {
                i iVarC2 = D0.c(c2086q.a(aVar2, eVar), 0.0f, C6696p.f82130c, 1);
                float f12 = C6696p.f82129b;
                c6994qI = c6994qI;
                f10 = 0.0f;
                R1.a(new C2541g(bitmap2), a.b(iVarC2, f12, f12, aVar3), c2558y2.f23313a, c6994qI, 48);
            }
            c6994qI.Y(false);
            C2558y c2558y3 = (C2558y) v.e0(2, list);
            c6994qI.P(-298286550);
            if (bitmap3 != null && c2558y3 != null) {
                i iVarC3 = D0.c(c2086q.a(C2062f1.c(aVar2, 1.0f), eVar), C6696p.f82132e, f10, 2);
                float f13 = C6696p.f82131d;
                R1.a(new C2541g(bitmap3), a.b(iVarC3, f13, f13, aVar3), c2558y3.f23313a, c6994qI, 48);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: wa.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    Bitmap bitmap4 = bitmap2;
                    Bitmap bitmap5 = bitmap3;
                    C6694o.b(iVar, list, bitmap, bitmap4, bitmap5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
