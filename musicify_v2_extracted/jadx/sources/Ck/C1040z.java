package Ck;

import S.C2076l;
import com.apple.android.music.playback.BR;
import java.util.HashSet;
import kotlin.Unit;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: Ck.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1040z {
    public static final void a(final K state, final Object key, final O0.i iVar, final boolean z10, boolean z11, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z12;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(key, "key");
        C6994q c6994qI = interfaceC6988n.i(-2028092838);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(key) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            z12 = z11;
            i11 |= c6994qI.c(z12) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            z12 = z11;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1931602675);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(new U0.c(0L));
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objD = J3.C.d(-1931599809, c6994qI, false);
            if (objD == c0912a) {
                objD = new C1036v(interfaceC7000t0, 0);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            O0.i iVarA = C5460n0.a(iVar, (p308oi.l) objD);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iK = c6994qI.K();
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
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                F9.b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(872013518);
            int i12 = i11 & 14;
            boolean zO = (i12 == 4) | c6994qI.O(key);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new C1034t(state, key, new C1037w(interfaceC7000t0, 0));
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            hVar.invoke((C1034t) objA2, Boolean.valueOf(z12), c6994qI, Integer.valueOf((i11 >> 9) & 1008));
            c6994qI.Y(true);
            HashSet<Object> hashSet = state.f2234r;
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(-1931586281);
            boolean zC = ((i11 & 7168) == 2048) | (i12 == 4) | c6994qI.C(key);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new C1039y(z10, state, key, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p506z0.V.f(hashSet, boolValueOf, (p308oi.p) objA3, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final boolean z13 = z12;
            s0A0.f85921d = new p308oi.p() { // from class: Ck.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Object obj3 = key;
                    H0.h hVar2 = hVar;
                    C1040z.a(state, obj3, iVar, z10, z13, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
