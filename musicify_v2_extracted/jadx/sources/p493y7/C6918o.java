package p493y7;

import D7.q;
import H0.h;
import I.C1277z0;
import Nj.G;
import Qj.InterfaceC1832g;
import Rb.C1874c;
import Rb.C1875d;
import S.C2062f1;
import S.C2093u;
import S.T0;
import U.L;
import U4.g;
import Wb.s;
import androidx.paging.C2951y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.n;
import p108ei.f;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: y7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6918o {

    /* JADX INFO: renamed from: y7.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection2.composables.tracklist.CollectionTrackListKt$CloseSwipeActionsOnScroll$1$1", f = "CollectionTrackList.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ L f85028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ s f85029b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(L l, s sVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f85028a = l;
            this.f85029b = sVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f85028a, this.f85029b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            if (this.f85028a.f21611i.b()) {
                this.f85029b.b(null);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(L l, s sVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1579539320);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(l) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(sVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Boolean boolValueOf = Boolean.valueOf(l.f21611i.b());
            c6994qI.P(2100148031);
            boolean z10 = ((i11 & 14) == 4) | ((i11 & 112) == 32);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(l, sVar, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(boolValueOf, (p) objA, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1277z0(i10, 2, l, sVar);
        }
    }

    public static final void b(O0.i.a aVar, final T0 t9, final L l, final InterfaceC1832g trackListFlow, final InterfaceC7000t0 trackStates, final q qVar, final D7.r rVar, final boolean z10, final p397t7.i iVar, final l onEvent, final p onLibraryAction, final p onQueueAction, final h hVar, final h hVar2, final p pVar, final l relatedContent, final h hVar3, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        List list;
        U4.e eVar;
        C6994q c6994q;
        L l10;
        C6994q c6994q2;
        final O0.i.a aVar2;
        kotlin.jvm.internal.l.g(trackListFlow, "trackListFlow");
        kotlin.jvm.internal.l.g(trackStates, "trackStates");
        kotlin.jvm.internal.l.g(onEvent, "onEvent");
        kotlin.jvm.internal.l.g(onLibraryAction, "onLibraryAction");
        kotlin.jvm.internal.l.g(onQueueAction, "onQueueAction");
        kotlin.jvm.internal.l.g(relatedContent, "relatedContent");
        C6994q c6994qI = interfaceC6988n.i(507780906);
        int i13 = i10 | 6;
        if ((i10 & 48) == 0) {
            i13 |= c6994qI.O(t9) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(l) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c6994qI.C(trackListFlow) ? 2048 : 1024;
        }
        int i14 = i10 & 24576;
        int i15 = C.ROLE_FLAG_EASY_TO_READ;
        if (i14 == 0) {
            i13 |= c6994qI.O(trackStates) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c6994qI.O(qVar) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c6994qI.O(rVar) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c6994qI.c(z10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= c6994qI.O(iVar) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c6994qI.C(onEvent) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i12 = i11 | (c6994qI.C(onLibraryAction) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.C(onQueueAction) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.C(hVar2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c6994qI.C(pVar)) {
                i15 = 16384;
            }
            i12 |= i15;
        }
        if ((i11 & 196608) == 0) {
            i12 |= c6994qI.C(relatedContent) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= c6994qI.C(hVar3) ? 1048576 : 524288;
        }
        if ((i13 & 306783379) == 306783378 && (i12 & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c6994q2 = c6994qI;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            C2951y c2951y = U4.h.f22080a;
            c6994qI.z(388053246);
            f fVar = f.f57341a;
            c6994qI.z(1046463091);
            boolean zO = c6994qI.O(trackListFlow);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new U4.e(trackListFlow);
                c6994qI.t(objA);
            }
            U4.e eVar2 = (U4.e) objA;
            c6994qI.Y(false);
            c6994qI.z(1046463169);
            boolean zC = c6994qI.C(fVar) | c6994qI.C(eVar2);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new U4.f(fVar, eVar2, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.g(eVar2, (p) objA2, c6994qI);
            c6994qI.z(1046463438);
            boolean zC2 = c6994qI.C(fVar) | c6994qI.C(eVar2);
            Object objA3 = c6994qI.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new g(fVar, eVar2, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            V.g(eVar2, (p) objA3, c6994qI);
            c6994qI.Y(false);
            List listP = n.P(new Pair[]{hVar != null ? new Pair("banner", hVar) : null, hVar2 != null ? new Pair("header", hVar2) : null});
            c6994qI.P(-1116802495);
            if (iVar != null) {
                list = listP;
                Kf.f.d(iVar, eVar2, l, ((ArrayList) listP).size(), c6994qI, (i13 & 896) | ((i13 >> 24) & 14) | 64);
                c6994q = c6994qI;
                eVar = eVar2;
                l10 = l;
            } else {
                list = listP;
                eVar = eVar2;
                c6994q = c6994qI;
                l10 = l;
            }
            c6994q.Y(false);
            C1875d c1875dB = C1874c.b(c6994q);
            c6994q.P(755185371);
            c6994q.P(-1767603107);
            Object objA4 = c6994q.A();
            if (objA4 == c0912a) {
                objA4 = new s();
                c6994q.t(objA4);
            }
            s sVar = (s) objA4;
            c6994q.Y(false);
            c6994q.Y(false);
            a(l10, sVar, c6994q, (i13 >> 6) & 14);
            c6994q2 = c6994q;
            C2093u.a(C2062f1.e(r32, 1.0f), null, H0.i.c(-1556978028, true, new t(l10, t9, list, eVar, trackStates, sVar, c1875dB.f16996f, z10, qVar, rVar, onEvent, onLibraryAction, onQueueAction, pVar, hVar3, relatedContent), c6994q2), c6994q2, 3072, 6);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: y7.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    T0 t10 = t9;
                    L l11 = l;
                    q qVar2 = qVar;
                    D7.r rVar2 = rVar;
                    l lVar = relatedContent;
                    h hVar4 = hVar3;
                    C6918o.b(aVar2, t10, l11, trackListFlow, trackStates, qVar2, rVar2, z10, iVar, onEvent, onLibraryAction, onQueueAction, hVar, hVar2, pVar, lVar, hVar4, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
