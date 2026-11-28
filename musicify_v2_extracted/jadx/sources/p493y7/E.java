package p493y7;

import D7.t;
import D7.u;
import E1.M;
import E7.g;
import H.C1155c;
import K.U;
import Kf.f;
import O0.c;
import O0.h;
import O0.i;
import Q.k;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import S.Y0;
import Sb.A5;
import Sb.B5;
import Sb.C2193f5;
import Sb.C2200g5;
import Sb.C2302v3;
import Sb.C2330z3;
import Sb.C2332z5;
import Sb.I5;
import Sb.K;
import Sb.U1;
import Sb.f6;
import U5.I;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.collection.mediaapi.controller.b;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C4144d0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.J;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p036bc.a;
import p036bc.l;
import p057cb.a1;
import p132g0.y;
import p252m1.InterfaceC5434a0;
import p252m1.O;
import p291o1.InterfaceC5563g;
import p338q8.W2;
import p435v7.p;
import p446w0.C3;
import p446w0.D3;
import p446w0.S5;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {
    public static final void a(final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(474245060);
        int i12 = (c6994qI.O(null) ? 4 : 2) | i11 | (c6994qI.e(i10) ? 32 : 16);
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1304033959);
            boolean z10 = (i12 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = Integer.valueOf(new W2().t(i10));
                c6994qI.t(objA);
            }
            int iIntValue = ((Number) objA).intValue();
            c6994qI.Y(false);
            i iVarN = C2062f1.n(O0.j(i.a.f14365a, ((l) c6994qI.y(n.f17008c)).f35817b, 0.0f, G.f84917k, 0.0f, 10), G.f84916j);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarN, c6994qI);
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
            p.b(f.f(C2086q.f18836a.b(), p003a0.h.a(G.l)), null, 1.0f, null, new C2558y(((a) c6994qI.y(n.f17009d)).f35666y), iIntValue, null, c6994qI, ((i12 << 3) & 112) | BR.showDescription, 72);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, i11) { // from class: y7.y

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f85091a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    E.a(this.f85091a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, final u state, final Q q2, final P p8, final D7.h item, final C2332z5 colors, final B5 layoutSpec, final A5 divider, final p308oi.l onEvent, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(colors, "colors");
        kotlin.jvm.internal.l.g(layoutSpec, "layoutSpec");
        kotlin.jvm.internal.l.g(divider, "divider");
        kotlin.jvm.internal.l.g(onEvent, "onEvent");
        C6994q c6994qI = interfaceC6988n.i(-1363055161);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(state) ? 32 : 16) | (c6994qI.O(q2) ? 256 : 128) | (c6994qI.O(p8) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(item) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(colors) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(layoutSpec) ? 1048576 : 524288) | (c6994qI.O(divider) ? 8388608 : 4194304) | (c6994qI.C(onEvent) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            boolean z10 = !p8.f84938a;
            t tVar = item.f2694d;
            boolean z11 = tVar instanceof t.a;
            float f10 = z11 ? G.f84913g : G.f84914h;
            int i12 = i11 >> 3;
            F f11 = q2.f84941a;
            i iVarF = f(ExtensionsKt.b(iVar, "com.apple.android.music:id/collection_list_item", c6994qI), f11, p8, item, colors, onEvent, c6994qI, (i12 & 65408) | ((i11 >> 9) & 458752));
            long jA = colors.a(q2.f84943c);
            float f12 = z11 ? G.f84910d : G.f84909c;
            if (ExtensionsKt.n(c6994qI)) {
                f12 += G.f84912f;
            }
            D7.n nVar = item.f2693c;
            I5.a(iVarF, f10, jA, colors.f20619i, f12, 0.0f, divider, H0.i.c(-298774440, true, new A(tVar, nVar, state, colors, z10, q2.f84942b), c6994qI), H0.i.c(185862391, true, new B(nVar, colors, z10, layoutSpec), c6994qI), H0.i.c(670499222, true, new C(item, state, f11, colors, z10, layoutSpec, onEvent), c6994qI), c6994qI, (i12 & 3670016) | 918552576);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(state, q2, p8, item, colors, layoutSpec, divider, onEvent, i10) { // from class: y7.w

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ u f85076b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Q f85077c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ P f85078d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ D7.h f85079e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C2332z5 f85080f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ B5 f85081g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ A5 f85082h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f85083j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    Q q10 = this.f85077c;
                    P p10 = this.f85078d;
                    A5 a10 = this.f85082h;
                    p308oi.l lVar = this.f85083j;
                    E.b(this.f85075a, this.f85076b, q10, p10, this.f85079e, this.f85080f, this.f85081g, a10, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(i iVar, final t tVar, final D7.n nVar, final u uVar, final C2332z5 c2332z5, final boolean z10, final boolean z11, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z12;
        final i iVar2;
        C6994q c6994qI = interfaceC6988n.i(571216483);
        int i11 = i10 | 6 | (c6994qI.O(tVar) ? 32 : 16) | (c6994qI.O(nVar) ? 256 : 128) | (c6994qI.O(uVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(c2332z5) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.c(z11) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            i.a aVar = i.a.f14365a;
            boolean z13 = tVar instanceof t.b;
            if (uVar instanceof u.a) {
                z12 = ((u.a) uVar).f2749d;
            } else {
                if (!kotlin.jvm.internal.l.c(uVar, u.b.f2752a)) {
                    throw new p020ai.n();
                }
                z12 = false;
            }
            float fH = ExtensionsKt.h(z13 ? G.f84919n : G.f84918m, c6994qI);
            C2047a1 c2047a1A = Y0.a(C2057e.f18732b, c.a.f14349k, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2330z3.c(O0.j(C2062f1.s(aVar, ((l) c6994qI.y(n.f17008c)).f35817b), 0.0f, 0.0f, C2302v3.f20512b, 0.0f, 11), null, C2330z3.d(nVar.f2719i, z12), c2332z5.f20616f.a(z10), c2332z5.f20616f.a(z10), c6994qI, 0, 2);
            i iVarS = C2062f1.s(O0.j(aVar, 0.0f, 0.0f, G.f84920o, 0.0f, 11), fH);
            kotlin.jvm.internal.l.g(iVarS, "<this>");
            C1155c.b(Boolean.valueOf(z11), O.a(iVarS, new C4144d0()), null, c.a.f14346h, null, null, H0.i.c(-1360862628, true, new D(c2332z5, z10, tVar, z13), c6994qI), c6994qI, ((i11 >> 18) & 14) | 1575936, 52);
            c6994qI.Y(true);
            iVar2 = aVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(tVar, nVar, uVar, c2332z5, z10, z11, i10) { // from class: y7.x

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ t f85085b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ D7.n f85086c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ u f85087d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C2332z5 f85088e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f85089f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f85090g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    t tVar2 = this.f85085b;
                    D7.n nVar2 = this.f85086c;
                    boolean z14 = this.f85089f;
                    boolean z15 = this.f85090g;
                    E.c(this.f85084a, tVar2, nVar2, this.f85087d, this.f85088e, z14, z15, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    public static final void d(i iVar, D7.h hVar, final u state, final F mode, final C2332z5 colors, final boolean z10, final boolean z11, final p308oi.l onEvent, InterfaceC6988n interfaceC6988n, final int i10) {
        Object obj;
        Float f10;
        boolean z12;
        i.a aVar;
        C6994q c6994q;
        final i iVar2;
        int i11;
        InterfaceC6988n.a.C0912a c0912a;
        Long l;
        final D7.h item = hVar;
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(mode, "mode");
        kotlin.jvm.internal.l.g(colors, "colors");
        kotlin.jvm.internal.l.g(onEvent, "onEvent");
        C6994q c6994qI = interfaceC6988n.i(226625778);
        int i12 = i10 | 6 | (c6994qI.O(item) ? 32 : 16) | (c6994qI.O(state) ? 256 : 128) | (c6994qI.O(mode) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(colors) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.c(z11) ? 1048576 : 524288) | (c6994qI.C(onEvent) ? 8388608 : 4194304);
        if ((i12 & 4793491) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            c6994q = c6994qI;
        } else {
            i.a aVar2 = i.a.f14365a;
            boolean z13 = state instanceof u.a;
            if (z13) {
                u.a aVar3 = (u.a) state;
                if (aVar3.f2747b != null) {
                    D7.o.f2721a.getClass();
                    obj = D7.o.b.f2726d;
                } else {
                    obj = aVar3.f2746a;
                }
            } else {
                if (!state.equals(u.b.f2752a)) {
                    throw new p020ai.n();
                }
                obj = D7.o.c.f2730b;
            }
            if (z13) {
                f10 = ((u.a) state).f2747b;
            } else {
                if (!state.equals(u.b.f2752a)) {
                    throw new p020ai.n();
                }
                f10 = null;
            }
            if (z13) {
                z12 = ((u.a) state).f2748c;
            } else {
                if (!state.equals(u.b.f2752a)) {
                    throw new p020ai.n();
                }
                z12 = false;
            }
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(686421730);
            if (mode instanceof F.c) {
                g.f3220a.getClass();
                kotlin.jvm.internal.l.g(obj, "<this>");
                if (obj.equals(D7.o.c.f2730b)) {
                    i11 = 0;
                } else {
                    if (!(obj instanceof D7.o.a)) {
                        throw new p020ai.n();
                    }
                    D7.i.c cVar = D7.i.c.f2699a;
                    D7.i iVar3 = ((D7.o.a) obj).f2722b;
                    if (kotlin.jvm.internal.l.c(iVar3, cVar)) {
                        i11 = 0;
                    } else if (kotlin.jvm.internal.l.c(iVar3, D7.i.f.f2702a)) {
                        i11 = 8;
                    } else if (kotlin.jvm.internal.l.c(iVar3, D7.i.b.f2698a)) {
                        i11 = 2;
                    } else if (kotlin.jvm.internal.l.c(iVar3, D7.i.e.f2701a)) {
                        i11 = 9;
                    } else if (kotlin.jvm.internal.l.c(iVar3, D7.i.a.f2697a)) {
                        i11 = 3;
                    } else {
                        if (!kotlin.jvm.internal.l.c(iVar3, D7.i.d.f2700a)) {
                            throw new p020ai.n();
                        }
                        i11 = 10;
                    }
                }
                item = hVar;
                float fFloatValue = f10 != null ? f10.floatValue() : 0.0f;
                D7.n nVar = item.f2693c;
                C2193f5.d(null, i11, fFloatValue, nVar.f2715e, new C2200g5(15, !z10, z12), c6994qI, 0, 33);
                C6994q c6994q2 = c6994qI;
                c6994q2.P(686438616);
                InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
                if (!z11 || (l = nVar.f2716f) == null) {
                    aVar = aVar2;
                    c0912a = c0912a2;
                } else {
                    Context context = (Context) c6994q2.y(AndroidCompositionLocals_androidKt.f29972b);
                    c6994q2.P(686441835);
                    boolean zO = c6994q2.O(l);
                    Object objA = c6994q2.A();
                    if (zO || objA == c0912a2) {
                        objA = b.c.d(l.longValue());
                        c6994q2.t(objA);
                    }
                    String str = (String) objA;
                    c6994q2.Y(false);
                    c6994q2.P(686445822);
                    boolean zO2 = c6994q2.O(l) | c6994q2.O(context);
                    Object objA2 = c6994q2.A();
                    if (zO2 || objA2 == c0912a2) {
                        long jLongValue = l.longValue() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        long j10 = 3600;
                        int i13 = (int) (jLongValue / j10);
                        long j11 = jLongValue % j10;
                        long j12 = 60;
                        int i14 = (int) (j11 / j12);
                        int i15 = (int) (jLongValue % j12);
                        objA2 = i13 > 0 ? J.q(context, i13, i14, i15) : J.r(context, i14, i15);
                        c6994q2.t(objA2);
                    }
                    String str2 = (String) objA2;
                    c6994q2.Y(false);
                    aVar = aVar2;
                    i iVarS = C2062f1.s(aVar, G.f84923r);
                    c6994q2.P(686455375);
                    boolean zO3 = c6994q2.O(str2);
                    Object objA3 = c6994q2.A();
                    if (zO3 || objA3 == c0912a2) {
                        objA3 = new I(str2, 2);
                        c6994q2.t(objA3);
                    }
                    c6994q2.Y(false);
                    c0912a = c0912a2;
                    S5.b(str, v.b(iVarS, false, (p308oi.l) objA3), colors.f20612b.a(z10), 0L, null, null, null, 0L, null, new K1.h(6), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(n.f17010e)).f35720y.d(c6994q2), c6994q2, 0, 24576, 113656);
                    c6994q2 = c6994q2;
                    M.c(C2062f1.s(aVar, G.f84922q), c6994q2);
                }
                c6994q2.Y(false);
                i iVarJ = O0.j(aVar, 0.0f, 0.0f, ((l) c6994q2.y(n.f17008c)).f35817b, 0.0f, 11);
                long jA = colors.f20617g.a(z10);
                c6994q2.P(686479170);
                boolean z14 = ((i12 & 29360128) == 8388608) | ((i12 & 112) == 32);
                Object objA4 = c6994q2.A();
                if (z14 || objA4 == c0912a) {
                    objA4 = new K(onEvent, 5, item);
                    c6994q2.t(objA4);
                }
                c6994q2.Y(false);
                C6994q c6994q3 = c6994q2;
                f6.a(iVarJ, jA, null, (p308oi.a) objA4, c6994q3, 0);
                c6994q = c6994q3;
            } else {
                item = hVar;
                aVar = aVar2;
                c6994q = c6994qI;
                if (!(mode instanceof F.a) && !(mode instanceof F.b)) {
                    throw new p020ai.n();
                }
            }
            c6994q.Y(false);
            c6994q.Y(true);
            iVar2 = aVar;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(item, state, mode, colors, z10, z11, onEvent, i10) { // from class: y7.z

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ D7.h f85093b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ u f85094c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ F f85095d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C2332z5 f85096e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f85097f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f85098g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f85099h;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(1);
                    boolean z15 = this.f85098g;
                    p308oi.l lVar = this.f85099h;
                    E.d(this.f85092a, this.f85093b, this.f85094c, this.f85095d, this.f85096e, this.f85097f, z15, lVar, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final i e(i iVar, C2332z5 c2332z5, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        interfaceC6988n.P(922389487);
        boolean z10 = aVar != null;
        interfaceC6988n.P(1395691242);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = H4.b.b(interfaceC6988n);
        }
        k kVar = (k) objA;
        interfaceC6988n.J();
        D3 d3A = C3.a(0.0f, 3, c2332z5.f20620j, false);
        interfaceC6988n.P(1395694936);
        boolean z11 = (((i10 & 896) ^ BR.showDescription) > 256 && interfaceC6988n.O(aVar)) || (i10 & BR.showDescription) == 256;
        Object objA2 = interfaceC6988n.A();
        if (z11 || objA2 == c0912a) {
            objA2 = new a1(2, aVar);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        i iVarB = U.b(iVar, kVar, d3A, z10, null, (p308oi.a) objA2, 24);
        interfaceC6988n.J();
        return iVarB;
    }

    public static final i f(i iVar, F mode, P p8, D7.h item, C2332z5 colors, p308oi.l<? super H, Unit> onEvent, InterfaceC6988n interfaceC6988n, int i10) {
        p308oi.a aVar;
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(mode, "mode");
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(colors, "colors");
        kotlin.jvm.internal.l.g(onEvent, "onEvent");
        interfaceC6988n.P(796906577);
        boolean z10 = mode instanceof F.c;
        interfaceC6988n.P(-974522740);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = H4.b.b(interfaceC6988n);
        }
        k kVar = (k) objA;
        interfaceC6988n.J();
        D3 d3A = C3.a(0.0f, 3, colors.f20620j, false);
        interfaceC6988n.P(-974516503);
        if (z10) {
            interfaceC6988n.P(-974515555);
            boolean z11 = ((((i10 & 458752) ^ 196608) > 131072 && interfaceC6988n.O(onEvent)) || (i10 & 196608) == 131072) | ((((i10 & 7168) ^ 3072) > 2048 && interfaceC6988n.O(item)) || (i10 & 3072) == 2048);
            Object objA2 = interfaceC6988n.A();
            if (z11 || objA2 == c0912a) {
                objA2 = new y(onEvent, 1, item);
                interfaceC6988n.t(objA2);
            }
            aVar = (p308oi.a) objA2;
            interfaceC6988n.J();
        } else {
            aVar = null;
        }
        interfaceC6988n.J();
        interfaceC6988n.P(-974519015);
        boolean z12 = ((((i10 & 458752) ^ 196608) > 131072 && interfaceC6988n.O(onEvent)) || (i10 & 196608) == 131072) | ((((i10 & 7168) ^ 3072) > 2048 && interfaceC6988n.O(item)) || (i10 & 3072) == 2048);
        Object objA3 = interfaceC6988n.A();
        if (z12 || objA3 == c0912a) {
            objA3 = new U1(onEvent, 2, item);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        i iVarD = U.d(iVar, kVar, d3A, p8.f84940c, aVar, (p308oi.a) objA3, BR.timeCaption);
        interfaceC6988n.J();
        return iVarD;
    }
}
