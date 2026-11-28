package p453w7;

import Ck.n0;
import Ck.r0;
import E1.M;
import H.W0;
import I.C1251m;
import I.D;
import J3.C1344j;
import K.E;
import K.U;
import O0.c;
import O0.i;
import R6.b;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.r1;
import Sb.B4;
import Sb.C2223k0;
import Sb.C2241m4;
import T0.A;
import U.InterfaceC2404d;
import U5.L;
import V0.C2558y;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C3350b;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.Item;
import com.apple.android.music.remoteclient.generated.ItemKt;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.B;
import p003a0.h;
import p036bc.a;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p337q7.j;
import p337q7.k;
import p411u1.f;
import p446w0.R1;
import p447w1.v;
import p506z0.A0;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W {
    public static final void a(final boolean z10, final l onCheckChanged, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(onCheckChanged, "onCheckChanged");
        C6994q c6994qI = interfaceC6988n.i(-1086676159);
        if ((((c6994qI.c(z10) ? 32 : 16) | i10 | (c6994qI.C(onCheckChanged) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            B b10 = new B();
            b10.f62965a = z10;
            i.a aVar = i.a.f14365a;
            float f10 = 20;
            i iVarC = U.c(v.b(E.a(1, C2558y.f23307e, C2062f1.n(aVar, f10).d1(new r1()), h.f28635a), false, new L(b10, 4, context)), false, null, null, new C3350b(b10, 3, onCheckChanged), 15);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            R1.c(f.b(R.drawable.playlist_editing_anthem_track_check, c6994qI, 54), null, b.d(C2062f1.n(aVar, f10), b10.f62965a ? 1.0f : 0.0f), ((a) c6994qI.y(n.f17009d)).l, c6994qI, 48, 0);
            c6994qI.Y(true);
            M.c(C2062f1.s(aVar, 10), c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, onCheckChanged, z10) { // from class: w7.J

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f80373a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f80374b;

                {
                    this.f80373a = z10;
                    this.f80374b = onCheckChanged;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(7);
                    W.a(this.f80373a, this.f80374b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    public static final void b(final MediaEntity mediaEntity, final k kVar, final j jVar, final int i10, final int i11, final boolean z10, final p308oi.a aVar, final l lVar, final boolean z11, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i12) {
        int i13;
        p308oi.a aVar2;
        H0.h hVar2;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-511526598);
        if ((i12 & 6) == 0) {
            i13 = (c6994qI.C(mediaEntity) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c6994qI.C(kVar) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(jVar) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((196608 & i12) == 0) {
            i13 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            aVar2 = aVar;
            i13 |= c6994qI.C(aVar2) ? 1048576 : 524288;
        } else {
            aVar2 = aVar;
        }
        if ((12582912 & i12) == 0) {
            i13 |= c6994qI.C(lVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            i13 |= c6994qI.c(z11) ? 67108864 : 33554432;
        }
        if ((805306368 & i12) == 0) {
            hVar2 = hVar;
            i13 |= c6994qI.C(hVar2) ? 536870912 : 268435456;
        } else {
            hVar2 = hVar;
        }
        if ((306775187 & i13) == 306775186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            ItemKt.Dsl.Companion companion = ItemKt.Dsl.INSTANCE;
            Item.Builder builderNewBuilder = Item.newBuilder();
            kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
            ItemKt.Dsl dsl_create = companion._create(builderNewBuilder);
            c6994qI.P(138043066);
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                objA = new A();
                c6994qI.t(objA);
            }
            A a10 = (A) objA;
            Object objD = J3.C.d(138048356, c6994qI, false);
            if (objD == c0912a) {
                objD = C1344j.c(c6994qI);
            }
            Q.k kVar2 = (Q.k) objD;
            c6994qI.Y(false);
            long j10 = ((C2558y) aVar2.invoke()).f23313a;
            c6994qI.P(138050969);
            boolean zF = c6994qI.f(j10) | ((458752 & i13) == 131072);
            Object objA2 = c6994qI.A();
            if (zF || objA2 == c0912a) {
                C2558y c2558y = new C2558y(z10 ? ((C2558y) aVar.invoke()).f23313a : C2558y.f23310h);
                c6994qI.t(c2558y);
                objA2 = c2558y;
            }
            long j11 = ((C2558y) objA2).f23313a;
            c6994qI.Y(false);
            D1 d1A = W0.a(j11, C1251m.f(100, 0, D.f6597d, 2), c6994qI);
            c6994qI.P(138063538);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new A0(0);
                c6994qI.t(objA3);
            }
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA3;
            c6994qI.Y(false);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            StringBuilder sb2 = new StringBuilder();
            String title = mediaEntity.getTitle();
            if (title == null) {
                title = "";
            }
            sb2.append(title);
            sb2.append(", ");
            String subtitle = mediaEntity.getSubtitle();
            sb2.append(subtitle != null ? subtitle : "");
            sb2.append(". ");
            sb2.append(context.getString(R.string.acccessibility_track_position, Integer.valueOf(i10 + 1)));
            String string = sb2.toString();
            float f10 = 80;
            int i14 = kVar.f69516g;
            long j12 = ((a) c6994qI.y(n.f17009d)).f35656n;
            H0.h hVar3 = C6566c.f80464a;
            c6994qI.P(138094056);
            int i15 = i13 & 7168;
            int i16 = i13;
            boolean zC = (i15 == 2048) | c6994qI.C(kVar);
            Object objA4 = c6994qI.A();
            if (zC || objA4 == c0912a) {
                objA4 = new p308oi.a() { // from class: w7.L
                    @Override // p308oi.a
                    public final Object invoke() {
                        k kVar3 = kVar;
                        kVar3.f69512c.invoke(Integer.valueOf(i10), Boolean.TRUE);
                        kVar3.f69517h.invoke(-1);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            List listL = Bd.c.l(new C2241m4(hVar3, (p308oi.a) objA4, j12, f10));
            long jA = p411u1.a.a(c6994qI, R.color.swipe_selector_delete);
            H0.h hVar4 = C6566c.f80465b;
            c6994qI.P(138120805);
            boolean zC2 = c6994qI.C(kVar) | (i15 == 2048);
            Object objA5 = c6994qI.A();
            if (zC2 || objA5 == c0912a) {
                objA5 = new p308oi.a() { // from class: w7.M
                    @Override // p308oi.a
                    public final Object invoke() {
                        k kVar3 = kVar;
                        kVar3.f69517h.invoke(-1);
                        kVar3.f69513d.invoke(Integer.valueOf(i10));
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            List listL2 = Bd.c.l(new C2241m4(hVar4, (p308oi.a) objA5, jA, f10));
            c6994qI.P(138084045);
            boolean zC3 = c6994qI.C(kVar);
            Object objA6 = c6994qI.A();
            if (zC3 || objA6 == c0912a) {
                objA6 = new C2223k0(kVar, 8);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            B4.a(i10, z11, f10, listL, listL2, i14, (l) objA6, null, H0.i.c(-1155255880, true, new T(a10, kVar2, string, kVar, i10, context, lVar, z10, d1A, mediaEntity, jVar, hVar2, interfaceC6996r0), c6994qI), c6994q, ((i16 >> 9) & 14) | 100663680 | ((i16 >> 21) & 112));
            dsl_create._build();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w7.N
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    MediaEntity mediaEntity2 = mediaEntity;
                    k kVar3 = kVar;
                    H0.h hVar5 = hVar;
                    W.b(mediaEntity2, kVar3, jVar, i10, i11, z10, aVar, lVar, z11, hVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final InterfaceC2404d interfaceC2404d, final i iVar, final j playlistAudioPreviewState, final k kVar, final r0 playlistVerticalDragState, final int i10, final int i11, final MediaEntity mediaEntity, final p308oi.a onMoveItemStarted, final p308oi.a onMoveItemEnd, final p069d1.a hapticFeedback, final p308oi.a firstTrackBgColor, final boolean z10, final boolean z11, final l lVar, InterfaceC6988n interfaceC6988n, final int i12) {
        int i13;
        k kVar2;
        int i14;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(interfaceC2404d, "<this>");
        kotlin.jvm.internal.l.g(playlistAudioPreviewState, "playlistAudioPreviewState");
        kotlin.jvm.internal.l.g(playlistVerticalDragState, "playlistVerticalDragState");
        kotlin.jvm.internal.l.g(onMoveItemStarted, "onMoveItemStarted");
        kotlin.jvm.internal.l.g(onMoveItemEnd, "onMoveItemEnd");
        kotlin.jvm.internal.l.g(hapticFeedback, "hapticFeedback");
        kotlin.jvm.internal.l.g(firstTrackBgColor, "firstTrackBgColor");
        C6994q c6994qI = interfaceC6988n.i(-476999644);
        if ((i12 & 6) == 0) {
            i13 = (c6994qI.O(interfaceC2404d) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(playlistAudioPreviewState) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            kVar2 = kVar;
            i13 |= c6994qI.C(kVar2) ? 2048 : 1024;
        } else {
            kVar2 = kVar;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c6994qI.O(playlistVerticalDragState) ? 16384 : 8192;
        }
        if ((196608 & i12) == 0) {
            i14 = i10;
            i13 |= c6994qI.e(i14) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            i14 = i10;
        }
        if ((i12 & 1572864) == 0) {
            i13 |= c6994qI.e(i11) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i13 |= c6994qI.C(mediaEntity) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i13 |= c6994qI.C(onMoveItemStarted) ? 67108864 : 33554432;
        }
        if ((i12 & C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c6994qI.C(onMoveItemEnd) ? 536870912 : 268435456;
        }
        int i15 = i13;
        int i16 = (c6994qI.C(hapticFeedback) ? (char) 4 : (char) 2) | (c6994qI.C(firstTrackBgColor) ? ' ' : (char) 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.c(z11) ? (char) 2048 : (char) 1024) | (c6994qI.C(lVar) ? (char) 16384 : (char) 8192);
        if ((i15 & 306783363) == 306783362 && (i16 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            Integer numValueOf = Integer.valueOf(i14);
            i.a aVar = i.a.f14365a;
            H0.h hVarC = H0.i.c(1187052810, true, new V(mediaEntity, kVar2, playlistAudioPreviewState, i14, i11, firstTrackBgColor, lVar, z11, z10, onMoveItemStarted, hapticFeedback, onMoveItemEnd, context), c6994qI);
            int i17 = i15 >> 9;
            n0.a(interfaceC2404d, playlistVerticalDragState, numValueOf, null, false, aVar, hVarC, c6994qI, (i15 & 14) | 1769472 | (i17 & 112) | (i17 & 896));
            c6994q = c6994qI;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w7.K
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    k kVar3 = kVar;
                    MediaEntity mediaEntity2 = mediaEntity;
                    boolean z12 = z11;
                    l lVar2 = lVar;
                    W.c(interfaceC2404d, iVar, playlistAudioPreviewState, kVar3, playlistVerticalDragState, i10, i11, mediaEntity2, onMoveItemStarted, onMoveItemEnd, hapticFeedback, firstTrackBgColor, z10, z12, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
