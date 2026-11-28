package p453w7;

import C4.f;
import Ck.C1015a;
import Ck.C1035u;
import Ck.d0;
import Ck.e0;
import Ck.f0;
import Ck.n0;
import Ck.q0;
import Ck.r0;
import Ck.u0;
import D1.v;
import H.C1182p0;
import H.U;
import H0.h;
import I.B0;
import I.C1239g;
import I.C1251m;
import I.C1270w;
import I.D;
import I.EnumC1242h0;
import I.O;
import I.R0;
import I.V;
import J9.a;
import K.C1525b0;
import K.C1539i0;
import N5.B;
import O.D0;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2100x0;
import S.C2104z0;
import S.O0;
import S.T0;
import S.w1;
import S.y1;
import Sa.C2144s;
import Sa.C2150y;
import T0.C2337e;
import Ta.C2376a;
import Ta.C2389n;
import Ta.C2393s;
import Ta.EnumC2382g;
import Ta.a0;
import U.C2403c;
import U.L;
import Ua.C2452c;
import Ua.X;
import V0.C2558y;
import W.C2655n;
import X0.e;
import X2.x;
import Xb.m;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.W;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4117p0;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.d;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p036bc.g;
import p042bi.o;
import p057cb.A0;
import p252m1.C5460n0;
import p252m1.C5467r0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p308oi.r;
import p312p1.C5675o0;
import p333q3.c;
import p337q7.j;
import p337q7.k;
import p393t3.b;
import p446w0.C6510u5;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.M;
import p506z0.S;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f80355a;

        public a(boolean z10) {
            this.f80355a = z10;
        }

        @Override // p308oi.q
        public final Unit invoke(U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            U AnimatedVisibility = u9;
            num.intValue();
            l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            Y.a(this.f80355a, interfaceC6988n, 0);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final C2100x0 c2100x0, final k kVar, final j playlistAudioPreviewState, final h hVar, final h hVar2, final Pair pair, final p308oi.a onMoveItemStarted, final p308oi.a onMoveItemEnd, final p onMoveItem, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        boolean z11;
        p f0Var;
        boolean z12;
        R0 r0F;
        InterfaceC6995q0 interfaceC6995q0;
        Object obj;
        InterfaceC6988n.a.C0912a c0912a;
        C6994q c6994q;
        boolean z13;
        boolean z14;
        l.g(playlistAudioPreviewState, "playlistAudioPreviewState");
        l.g(onMoveItemStarted, "onMoveItemStarted");
        l.g(onMoveItemEnd, "onMoveItemEnd");
        l.g(onMoveItem, "onMoveItem");
        C6994q c6994qI = interfaceC6988n.i(1494747542);
        int i11 = i10 | (c6994qI.O(c2100x0) ? 4 : 2) | (c6994qI.C(kVar) ? 32 : 16) | (c6994qI.C(playlistAudioPreviewState) ? 256 : 128) | (c6994qI.O(pair) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onMoveItemStarted) ? 1048576 : 524288) | (c6994qI.C(onMoveItemEnd) ? 8388608 : 4194304) | (c6994qI.C(lVar) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = f.c(playlistEditViewModel.getShaderState(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0C2 = f.c(playlistEditViewModel.getFirstTrackColor(), c6994qI);
            c6994qI.P(-824020438);
            Object objA = c6994qI.A();
            if (objA == c0912a2) {
                objA = new C7012z0(0.0f);
                c6994qI.t(objA);
            }
            InterfaceC6995q0 interfaceC6995q1 = (InterfaceC6995q0) objA;
            Object objD = J3.C.d(-824016886, c6994qI, false);
            if (objD == c0912a2) {
                objD = new C7012z0(0.0f);
                c6994qI.t(objD);
            }
            InterfaceC6995q0 interfaceC6995q2 = (InterfaceC6995q0) objD;
            Object objD2 = J3.C.d(-824012246, c6994qI, false);
            if (objD2 == c0912a2) {
                objD2 = new C7012z0(0.0f);
                c6994qI.t(objD2);
            }
            final InterfaceC6995q0 interfaceC6995q3 = (InterfaceC6995q0) objD2;
            Object objD3 = J3.C.d(-824007222, c6994qI, false);
            if (objD3 == c0912a2) {
                objD3 = new C7012z0(0.0f);
                c6994qI.t(objD3);
            }
            InterfaceC6995q0 interfaceC6995q4 = (InterfaceC6995q0) objD3;
            c6994qI.Y(false);
            final float fA = interfaceC6995q3.a() - interfaceC6995q4.a();
            final float fA2 = interfaceC6995q1.a() - fA;
            final O.a aVarA = V.a(V.c("infinite", c6994qI, 0), -fA2, fA2, C1251m.a(C1251m.f(4600, 0, new C1270w(0.7f, 0.2f, 0.2f, 0.8f), 2), EnumC1242h0.Restart, 4), "startY", c6994qI, 28680, 0);
            InterfaceC7000t0 interfaceC7000t0C3 = f.c(playlistEditViewModel.getNumOfItemsInSession(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C4 = f.c(playlistEditViewModel.getAnthemUpdate(), c6994qI);
            final androidx.lifecycle.C c10 = (androidx.lifecycle.C) c6994qI.y(c.f69365a);
            final String strA = ExtensionsKt.A(((p036bc.a) c6994qI.y(n.f17009d)).f35658p);
            Integer numValueOf = Integer.valueOf(((Number) interfaceC7000t0C3.getValue()).intValue());
            String str = (String) interfaceC7000t0C4.getValue();
            c6994qI.P(-823964222);
            boolean zC = c6994qI.C(playlistEditViewModel) | c6994qI.O(strA) | c6994qI.C(c10);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a2) {
                objA2 = new p308oi.l() { // from class: w7.r
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        S DisposableEffect = (S) obj2;
                        l.g(DisposableEffect, "$this$DisposableEffect");
                        final PlaylistEditViewModel playlistEditViewModel2 = playlistEditViewModel;
                        a playlistEditSession = playlistEditViewModel2.getPlaylistEditSession();
                        MediaEntity mediaEntityK = playlistEditSession != null ? playlistEditSession.k(0) : null;
                        final CollectionItemView collectionItemView = mediaEntityK != null ? mediaEntityK.toCollectionItemView(null) : null;
                        if (collectionItemView == null) {
                            return new C6587y();
                        }
                        String artworkBGColor = collectionItemView.getArtworkBGColor();
                        if (artworkBGColor == null) {
                            artworkBGColor = strA;
                        }
                        return new C6586x(p493y7.O.b(collectionItemView, artworkBGColor, c10, new p() { // from class: w7.m
                            @Override // p308oi.p
                            public final Object invoke(Object obj3, Object obj4) {
                                String bgColor = (String) obj4;
                                l.g(bgColor, "bgColor");
                                int i12 = i0.f80492a;
                                CollectionItemView collectionItemView2 = collectionItemView;
                                collectionItemView2.getId();
                                playlistEditViewModel2.onFirstTrackInfoChanged(new q0(collectionItemView2.getId(), (String) obj3, bgColor));
                                return Unit.f62964a;
                            }
                        }));
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.b(numValueOf, str, c10, (p308oi.l) objA2, c6994qI);
            int iIntValue = ((Number) interfaceC7000t0C3.getValue()).intValue();
            String str2 = (String) interfaceC7000t0C4.getValue();
            c6994qI.P(-823932401);
            boolean zE = c6994qI.e(iIntValue) | c6994qI.O(str2);
            Object objA3 = c6994qI.A();
            if (zE || objA3 == c0912a2) {
                J9.a playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
                int iNumOfItems = playlistEditSession != null ? playlistEditSession.numOfItems() : 0;
                ArrayList arrayList = new ArrayList(iNumOfItems);
                for (int i12 = 0; i12 < iNumOfItems; i12++) {
                    arrayList.add(Integer.valueOf(i12));
                }
                objA3 = f.h(arrayList);
                c6994qI.t(objA3);
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
            c6994qI.Y(false);
            final p069d1.a aVar = (p069d1.a) c6994qI.y(C5675o0.l);
            L lazyListState = U.O.a(0, c6994qI, 3);
            c6994qI.P(-823919527);
            boolean zO = c6994qI.O(interfaceC7000t0) | c6994qI.C(aVar);
            Object objA4 = c6994qI.A();
            if (zO || objA4 == c0912a2) {
                objA4 = new B(onMoveItem, aVar, interfaceC7000t0, null);
                c6994qI.t(objA4);
            }
            r onMove = (r) objA4;
            c6994qI.Y(false);
            l.g(lazyListState, "lazyListState");
            l.g(onMove, "onMove");
            c6994qI.P(-645045624);
            float f10 = 0;
            T0 t9 = new T0(f10, f10, f10, f10);
            float f11 = C1035u.f2411a;
            c6994qI.P(1347434050);
            boolean zO2 = c6994qI.O(lazyListState);
            Object objA5 = c6994qI.A();
            if (zO2 || objA5 == c0912a2) {
                z10 = false;
                objA5 = new d0(lazyListState, 0);
                c6994qI.t(objA5);
            } else {
                z10 = false;
            }
            c6994qI.Y(z10);
            u0 scroller = W.d(lazyListState, (p308oi.a) objA5, c6994qI);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            float fA1 = cVar.A1(f11);
            Object objA6 = c6994qI.A();
            if (objA6 == c0912a2) {
                objA6 = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G scope = (Nj.G) objA6;
            InterfaceC7000t0 interfaceC7000t0J = f.j(onMove, c6994qI);
            O1.n layoutDirection = (O1.n) c6994qI.y(C5675o0.f67971n);
            C1015a c1015a = new C1015a(cVar.A1(O0.d(t9, layoutDirection)), cVar.A1(O0.c(t9, layoutDirection)), cVar.A1(f10), cVar.A1(f10));
            c6994qI.P(1347465600);
            boolean zO3 = c6994qI.O(lazyListState);
            Object objA7 = c6994qI.A();
            if (zO3 || objA7 == c0912a2) {
                z11 = false;
                objA7 = new e0(lazyListState, 0);
                c6994qI.t(objA7);
            } else {
                z11 = false;
            }
            c6994qI.Y(z11);
            M mF = f.f((p308oi.a) objA7);
            D0 d10 = (D0) mF.getValue();
            c6994qI.P(1347468268);
            boolean zD = c6994qI.d(f11) | c6994qI.O(scope) | c6994qI.O(lazyListState) | c6994qI.O(t9) | c6994qI.O(scroller) | c6994qI.O(d10);
            Object objA8 = c6994qI.A();
            if (zD || objA8 == c0912a2) {
                int i13 = n0.a.f2384a[((D0) mF.getValue()).ordinal()];
                if (i13 == 1) {
                    f0Var = new f0(0);
                } else {
                    if (i13 != 2) {
                        throw new p020ai.n();
                    }
                    f0Var = new Ck.g0(0);
                }
                p pVar = f0Var;
                l.g(scope, "scope");
                l.g(scroller, "scroller");
                l.g(layoutDirection, "layoutDirection");
                objA8 = new r0(new q0(lazyListState), scope, interfaceC7000t0J, fA1, c1015a, scroller, null, layoutDirection, pVar, 320);
                c6994qI.t(objA8);
            }
            final r0 r0Var = (r0) objA8;
            c6994qI.Y(false);
            c6994qI.Y(false);
            final C2452c c2452c = (C2452c) c6994qI.y(X.f22387a);
            C2393s.f21386a.getClass();
            final InterfaceC7000t0 interfaceC7000t0C5 = f.c(C2393s.f21389d, c6994qI);
            final InterfaceC7000t0 interfaceC7000t0C6 = f.c(playlistEditViewModel.getEditState(), c6994qI);
            c6994qI.P(-823901359);
            boolean zO4 = c6994qI.O(interfaceC7000t0C6);
            Object objA9 = c6994qI.A();
            if (zO4 || objA9 == c0912a2) {
                objA9 = f.f(new p308oi.a() { // from class: w7.s
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        com.apple.android.music.collection.mediaapi.viewmodel.j jVar = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C6.getValue();
                        C2452c c2452c2 = c2452c;
                        boolean z15 = true;
                        boolean z16 = c2452c2.f22419a.invoke().length() > 0 || !C2558y.c(c2452c2.f22420b.invoke().f23313a, C2558y.b(C2558y.f23304b, 0.6f));
                        boolean zE2 = a0.e(jVar);
                        EnumC2382g enumC2382g = (EnumC2382g) ((C2376a) interfaceC7000t0C5.getValue()).f21256a;
                        if (jVar != com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED) {
                            z15 = zE2;
                        } else if (!zE2 || enumC2382g != EnumC2382g.EXIT || !z16) {
                            z15 = false;
                        }
                        return Boolean.valueOf(z15);
                    }
                });
                c6994qI.t(objA9);
            }
            c6994qI.Y(false);
            float f12 = ((Boolean) ((D1) objA9).getValue()).booleanValue() ? 1.0f : 0.0f;
            if (interfaceC7000t0C6.getValue() == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED) {
                float f13 = C2389n.f21350g;
                z12 = false;
                r0F = C1251m.f(5000, 0, D.f6597d, 2);
            } else {
                z12 = false;
                r0F = C1251m.f(BR.isSeeAllInvisible, 0, D.f6597d, 2);
            }
            D1 d1B = C1239g.b(f12, r0F, "tracksAlpha", c6994qI, 3072, 20);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, z12);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(c2100x0, c6994qI);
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
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar3 = i.a.f14365a;
            c6994qI.P(1229591780);
            Object objA10 = c6994qI.A();
            if (objA10 == c0912a2) {
                objA10 = new D0.b(interfaceC6995q4, 9);
                c6994qI.t(objA10);
            }
            c6994qI.Y(false);
            i iVarA = C5460n0.a(aVar3, (p308oi.l) objA10);
            c6994qI.P(1229596296);
            boolean zO5 = c6994qI.O(d1B);
            Object objA11 = c6994qI.A();
            if (zO5 || objA11 == c0912a2) {
                objA11 = new C1525b0(d1B, 12);
                c6994qI.t(objA11);
            }
            c6994qI.Y(false);
            i iVarA2 = V0.L.a(iVarA, (p308oi.l) objA11);
            c6994qI.P(1229602884);
            Object objA12 = c6994qI.A();
            if (objA12 == c0912a2) {
                interfaceC6995q0 = interfaceC6995q1;
                objA12 = new d(interfaceC6995q0, 2, interfaceC6995q2);
                c6994qI.t(objA12);
            } else {
                interfaceC6995q0 = interfaceC6995q1;
            }
            c6994qI.Y(false);
            i iVarA3 = C5467r0.a(iVarA2, (p308oi.l) objA12);
            c6994qI.P(1229609447);
            boolean zO6 = c6994qI.O(interfaceC7000t0C6) | c6994qI.d(fA) | c6994qI.O(aVarA) | c6994qI.d(fA2);
            Object objA13 = c6994qI.A();
            if (zO6 || objA13 == c0912a2) {
                objA13 = new p308oi.l() { // from class: w7.t
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        X0.c drawWithContent = (X0.c) obj2;
                        l.g(drawWithContent, "$this$drawWithContent");
                        drawWithContent.Z1();
                        if (interfaceC7000t0C6.getValue() == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING) {
                            long jB = C2558y.b(C2558y.f23310h, 0.25f);
                            long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            float f14 = fA;
                            long jFloatToRawIntBits2 = (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L);
                            long j10 = C2558y.f23304b;
                            List listT = o.t(new C2558y(j10), new C2558y(jB), new C2558y(jB), new C2558y(jB), new C2558y(j10));
                            O.a aVar4 = aVarA;
                            e.J1(drawWithContent, new V0.S(listT, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(((Number) aVar4.f6645d.getValue()).floatValue() + f14)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(((Number) aVar4.f6645d.getValue()).floatValue() + f14 + fA2)) & 4294967295L), 0), jFloatToRawIntBits2, 0L, 0.0f, null, null, 6, 60);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA13);
            }
            c6994qI.Y(false);
            i iVarC2 = S0.l.c(iVarA3, (p308oi.l) objA13);
            C2057e.j jVarG = C2057e.g(8);
            c6994qI.P(1229651000);
            boolean zO7 = ((i11 & 1879048192) == 536870912) | ((i11 & 3670016) == 1048576) | c6994qI.O(interfaceC7000t0) | c6994qI.C(playlistEditViewModel) | c6994qI.C(kVar) | c6994qI.O(interfaceC7000t0C6) | c6994qI.C(playlistAudioPreviewState) | c6994qI.O(r0Var) | ((i11 & 29360128) == 8388608) | c6994qI.C(aVar) | c6994qI.O(interfaceC7000t0C2);
            Object objA14 = c6994qI.A();
            if (zO7 || objA14 == c0912a2) {
                c0912a = c0912a2;
                c6994q = c6994qI;
                z13 = false;
                obj = new p308oi.l() { // from class: w7.u
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        U.E LazyColumn = (U.E) obj2;
                        l.g(LazyColumn, "$this$LazyColumn");
                        U.E.f(LazyColumn, null, new h(189428251, new C6584v(hVar), true), 3);
                        List list = (List) interfaceC7000t0.getValue();
                        A0 a10 = new A0(1, (byte) 0);
                        LazyColumn.b(list.size(), new C6588z(a10, list), new p388sj.r(list, 1), new h(2039820996, new A(list, playlistEditViewModel, kVar, interfaceC7000t0C6, playlistAudioPreviewState, r0Var, onMoveItemStarted, onMoveItemEnd, aVar, interfaceC7000t0C2, lVar, interfaceC6995q3), true));
                        U.E.f(LazyColumn, null, new h(-609746108, new C6585w(0, hVar2), true), 3);
                        return Unit.f62964a;
                    }
                };
                c6994q.t(obj);
            } else {
                c0912a = c0912a2;
                c6994q = c6994qI;
                obj = objA14;
                z13 = false;
            }
            c6994q.Y(z13);
            C6994q c6994q2 = c6994q;
            C2403c.a(iVarC2, lazyListState, null, jVarG, null, null, false, null, (p308oi.l) obj, c6994q2, 24576, 492);
            c6994qI = c6994q2;
            c6994qI.P(1229711202);
            if (!l.c((Ta.n0) interfaceC7000t0C.getValue(), Ta.n0.b.f21362a) || Build.VERSION.SDK_INT < 31) {
                z14 = true;
            } else {
                c6994qI.P(1229716552);
                Object objA15 = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a3 = c0912a;
                if (objA15 == c0912a3) {
                    z14 = true;
                    objA15 = new Ua.C(interfaceC6995q2, 1);
                    c6994qI.t(objA15);
                } else {
                    z14 = true;
                }
                p308oi.a aVar4 = (p308oi.a) objA15;
                Object objD4 = J3.C.d(1229718473, c6994qI, z13);
                if (objD4 == c0912a3) {
                    objD4 = new B(interfaceC6995q0, 16);
                    c6994qI.t(objD4);
                }
                p308oi.a aVar5 = (p308oi.a) objD4;
                c6994qI.Y(z13);
                float f14 = ((O1.f) pair.getSecond()).f14397a;
                c6994qI.P(1229721904);
                Object objA16 = c6994qI.A();
                if (objA16 == c0912a3) {
                    objA16 = new C2144s(interfaceC6995q4, 8);
                    c6994qI.t(objA16);
                }
                c6994qI.Y(z13);
                Va.B.a(aVar4, aVar5, f14, (p308oi.a) objA16, c6994qI, 3126);
            }
            c6994qI.Y(z13);
            c6994qI.Y(z14);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(kVar, playlistAudioPreviewState, hVar, hVar2, pair, onMoveItemStarted, onMoveItemEnd, onMoveItem, lVar, i10) { // from class: w7.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k f80521b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ j f80522c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ h f80523d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ h f80524e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Pair f80525f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f80526g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f80527h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p f80528j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f80529k;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(100690945);
                    C2100x0 c2100x1 = this.f80520a;
                    k kVar2 = this.f80521b;
                    h hVar3 = this.f80523d;
                    h hVar4 = this.f80524e;
                    Pair pair2 = this.f80525f;
                    p pVar2 = this.f80528j;
                    p308oi.l lVar2 = this.f80529k;
                    C.a(c2100x1, kVar2, this.f80522c, hVar3, hVar4, pair2, this.f80526g, this.f80527h, pVar2, lVar2, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final p308oi.a<Unit> onClickAddSong, final boolean z10, final boolean z11, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        l.g(onClickAddSong, "onClickAddSong");
        C6994q c6994qI = interfaceC6988n.i(-435636072);
        int i12 = i11 | (c6994qI.C(onClickAddSong) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.c(z11) ? 256 : 128) | (c6994qI.e(i10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(635524403);
            if (!z10) {
                C6570g.a(onClickAddSong, c6994qI, i12 & 14);
            }
            c6994qI.Y(false);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            boolean z12 = !((Boolean) w1.a.c(c6994qI).f18869c.f18724d.getValue()).booleanValue() && i10 == 0;
            I.C c10 = D.f6597d;
            H.S.d(z12, null, C1182p0.e(C1251m.f(100, 0, c10, 2), 2), C1182p0.f(C1251m.f(100, 0, c10, 2), 2), null, H0.i.c(-925676352, true, new a(z11), c6994qI), c6994qI, 196608, 18);
            if (z11) {
                E1.M.c(C2062f1.f(y1.c(i.a.f14365a, new C2104z0(w1.a.c(c6994qI).f18873g, 32)), ((p036bc.l) c6994qI.y(n.f17008c)).f35837x ? 0 : C4117p0.f50994b), c6994qI);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, z11, i10, i11) { // from class: w7.l

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f80501b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f80502c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f80503d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z13 = this.f80502c;
                    int i13 = this.f80503d;
                    C.b(this.f80500a, this.f80501b, z13, i13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0332  */
    /* JADX WARN: Code duplicated, block: B:102:0x0358  */
    /* JADX WARN: Code duplicated, block: B:103:0x035b  */
    /* JADX WARN: Code duplicated, block: B:105:0x037d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0384  */
    /* JADX WARN: Code duplicated, block: B:108:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:109:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x03db  */
    /* JADX WARN: Code duplicated, block: B:73:0x0203  */
    /* JADX WARN: Code duplicated, block: B:75:0x021d  */
    /* JADX WARN: Code duplicated, block: B:78:0x025a  */
    /* JADX WARN: Code duplicated, block: B:79:0x025c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0266  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:89:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:90:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:94:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0319  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(final h hVar, final int i10, final p308oi.l onPlaylistTitleUpdate, final h hVar2, p308oi.l lVar, final boolean z10, InterfaceC6988n interfaceC6988n, final int i11) {
        final p308oi.l lVar2;
        i iVar;
        p507z1.X xD;
        boolean z11;
        boolean z12;
        Object obj;
        C6994q c6994q;
        Object objA;
        Object obj2;
        InterfaceC6998s0 interfaceC6998s0;
        J9.a playlistEditSession;
        int iNumOfItems;
        boolean zC;
        Object obj3;
        boolean z13;
        long jM;
        Resources resources;
        long hours;
        long minutes;
        String quantityString;
        String strR;
        C6994q c6994q2;
        l.g(onPlaylistTitleUpdate, "onPlaylistTitleUpdate");
        C6994q c6994qI = interfaceC6988n.i(-2011992979);
        int i12 = (c6994qI.e(i10) ? 32 : 16) | i11;
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(onPlaylistTitleUpdate) ? 256 : 128;
        }
        int i13 = i12 | 24576 | (c6994qI.c(z10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i13) == 74898 && c6994qI.j()) {
            c6994qI.I();
            lVar2 = lVar;
            c6994q2 = c6994qI;
        } else {
            Object obj4 = InterfaceC6988n.a.f86081a;
            c6994qI.P(1338580781);
            Object objA2 = c6994qI.A();
            Object obj5 = objA2;
            if (objA2 == obj4) {
                Object bVar = new Bc.b(11);
                c6994qI.t(bVar);
                obj5 = bVar;
            }
            p308oi.l lVar3 = (p308oi.l) obj5;
            c6994qI.Y(false);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            p140g8.a aVar = new p140g8.a(O1.q.k(38), R.font.semibold, 20, O1.q.k(41));
            hVar.invoke(c6994qI, 6);
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = f.c(playlistEditViewModel.getEditState(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0C2 = f.c(playlistEditViewModel.getTitleToShow(), c6994qI);
            c6994qI.P(1338594636);
            Object objA3 = c6994qI.A();
            Object obj6 = objA3;
            if (objA3 == obj4) {
                Object objH = f.h(Boolean.FALSE);
                c6994qI.t(objH);
                obj6 = objH;
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj6;
            Object objD = J3.C.d(1338596660, c6994qI, false);
            Object obj7 = objD;
            if (objD == obj4) {
                Object objF = f.f(new C6577n(interfaceC7000t0C, 0));
                c6994qI.t(objF);
                obj7 = objF;
            }
            c6994qI.Y(false);
            boolean zBooleanValue = ((Boolean) ((D1) obj7).getValue()).booleanValue();
            i.a aVar2 = i.a.f14365a;
            if (zBooleanValue) {
                c6994qI.P(-1452153808);
                hVar2.invoke(c6994qI, 6);
                i iVarE = C2062f1.e(aVar2, 1.0f);
                float f10 = z10 ? com.apple.android.music.ui.modal.L.f50719h : com.apple.android.music.ui.modal.L.f50716e;
                float f11 = com.apple.android.music.ui.modal.L.f50721j;
                i iVarI = O0.i(iVarE, f11, f10, f11, f11);
                c6994qI.P(1338642990);
                int i14 = i13 & 896;
                boolean zC2 = (i14 == 256) | c6994qI.C(playlistEditViewModel) | c6994qI.O(interfaceC7000t0C2);
                Object objA4 = c6994qI.A();
                Object obj8 = objA4;
                if (zC2 || objA4 == obj4) {
                    Object obj9 = new p308oi.l() { // from class: w7.o
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj10) {
                            T0.G focusState = (T0.G) obj10;
                            l.g(focusState, "focusState");
                            if (!focusState.e()) {
                                a playlistEditSession2 = playlistEditViewModel.getPlaylistEditSession();
                                int i15 = i0.f80492a;
                                InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                                ((Boolean) interfaceC7000t1.getValue()).getClass();
                                InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t0C2;
                                if (playlistEditSession2 != null) {
                                    playlistEditSession2.s();
                                }
                                if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                                    if (playlistEditSession2 != null) {
                                        playlistEditSession2.F((String) interfaceC7000t2.getValue());
                                    }
                                    onPlaylistTitleUpdate.invoke((String) interfaceC7000t2.getValue());
                                    interfaceC7000t1.setValue(Boolean.FALSE);
                                }
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(obj9);
                    obj8 = obj9;
                }
                c6994qI.Y(false);
                i iVarV = C2062f1.v(C1539i0.b(C2337e.a(iVarI, (p308oi.l) obj8), null, 3), O0.c.a.f14349k, 2);
                c6994qI.P(1338667022);
                Object objA5 = c6994qI.A();
                Object obj10 = objA5;
                if (objA5 == obj4) {
                    Object c2655n = new C2655n(lVar3, 14);
                    c6994qI.t(c2655n);
                    obj10 = c2655n;
                }
                c6994qI.Y(false);
                i iVarA = C5467r0.a(iVarV, (p308oi.l) obj10);
                c6994qI.P(1338672198);
                Object objA6 = c6994qI.A();
                Object obj11 = objA6;
                if (objA6 == obj4) {
                    Object c2150y = new C2150y(4);
                    c6994qI.t(c2150y);
                    obj11 = c2150y;
                }
                c6994qI.Y(false);
                i iVarA2 = V0.L.a(iVarA, (p308oi.l) obj11);
                c6994qI.P(1338676197);
                Object objA7 = c6994qI.A();
                Object obj12 = objA7;
                if (objA7 == obj4) {
                    Object cVar = new Pb.c(8);
                    c6994qI.t(cVar);
                    obj12 = cVar;
                }
                c6994qI.Y(false);
                i iVarB = S0.l.b(iVarA2, (p308oi.l) obj12);
                String str = (String) interfaceC7000t0C2.getValue();
                if (playlistEditViewModel.isPlaylistCollaborator()) {
                    iVar = iVarB;
                } else {
                    iVar = iVarB;
                    boolean z14 = playlistEditViewModel.getEditState().getValue() != com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING;
                    if (playlistEditViewModel.isEmptyState(c6994qI, 0)) {
                        c6994qI.P(-1450077893);
                        xD = ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(-1449981700);
                        xD = aVar.d(c6994qI);
                        c6994qI.Y(false);
                    }
                    p507z1.X x10 = xD;
                    C6510u5 c6510u5B = m.b(c6994qI);
                    boolean z15 = z14;
                    C6510u5 c6510u5A = c6510u5B.a(((-1025) & 1) != 0 ? c6510u5B.f79836a : C2558y.b(((p036bc.a) c6994qI.y(n.f17009d)).l, 1.0f), c6510u5B.f79837b, c6510u5B.f79838c, c6510u5B.f79839d, c6510u5B.f79840e, c6510u5B.f79841f, c6510u5B.f79842g, c6510u5B.f79843h, c6510u5B.f79844i, c6510u5B.f79845j, ((-1025) & 1024) != 0 ? c6510u5B.f79846k : null, c6510u5B.l, c6510u5B.f79847m, c6510u5B.f79848n, c6510u5B.f79849o, c6510u5B.f79850p, c6510u5B.f79851q, c6510u5B.f79852r, c6510u5B.f79853s, c6510u5B.f79854t, c6510u5B.f79855u, c6510u5B.f79856v, c6510u5B.w, c6510u5B.f79857x, c6510u5B.f79858y, c6510u5B.f79859z, c6510u5B.f79819A, c6510u5B.f79820B, c6510u5B.f79821C, c6510u5B.f79822D, c6510u5B.f79823E, c6510u5B.f79824F, c6510u5B.f79825G, c6510u5B.f79826H, c6510u5B.f79827I, c6510u5B.f79828J, c6510u5B.f79829K, c6510u5B.f79830L, c6510u5B.f79831M, c6510u5B.f79832N, c6510u5B.f79833O, c6510u5B.f79834P, c6510u5B.f79835Q);
                    c6994qI.P(1338683338);
                    boolean zO = c6994qI.O(interfaceC7000t0C2);
                    if (i14 == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | zO;
                    Object objA8 = c6994qI.A();
                    obj = objA8;
                    if (z12 || objA8 == obj4) {
                        Object aVar3 = new com.apple.mediaservices.amskit.purchase.google.a(onPlaylistTitleUpdate, interfaceC7000t0C2, interfaceC7000t0, 1);
                        c6994qI.t(aVar3);
                        obj = aVar3;
                    }
                    c6994qI.Y(false);
                    lVar2 = lVar3;
                    m.a(iVar, str, (p308oi.l) obj, x10, 0, null, C6564a.f80443a, z15, false, false, 0, 0, null, null, c6510u5A, c6994qI, 1572864, 0, 16176);
                    c6994q = c6994qI;
                    c6994q.P(1338709390);
                    objA = c6994q.A();
                    obj2 = objA;
                    if (objA == obj4) {
                        Object b10 = new p506z0.B0(0L);
                        c6994q.t(b10);
                        obj2 = b10;
                    }
                    interfaceC6998s0 = (InterfaceC6998s0) obj2;
                    c6994q.Y(false);
                    playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
                    if (playlistEditSession != null) {
                        iNumOfItems = playlistEditSession.numOfItems();
                    } else {
                        iNumOfItems = 0;
                    }
                    Integer numValueOf = Integer.valueOf(iNumOfItems);
                    c6994q.P(1338713001);
                    zC = c6994q.C(playlistEditViewModel);
                    Object objA9 = c6994q.A();
                    obj3 = objA9;
                    if (zC || objA9 == obj4) {
                        Object d10 = new D(playlistEditViewModel, interfaceC6998s0, null);
                        c6994q.t(d10);
                        obj3 = d10;
                    }
                    c6994q.Y(false);
                    p506z0.V.g(numValueOf, (p) obj3, c6994q);
                    if (i10 > 0) {
                        i iVarJ = O0.j(ExtensionsKt.u(aVar2), f11, 0.0f, f11, com.apple.android.music.ui.modal.L.f50718g, 2);
                        if (interfaceC6998s0.m() == 0) {
                            c6994q.P(-1448956964);
                            strR = O1.q.q(R.plurals.song_number, i10, new Object[]{Integer.valueOf(i10)}, c6994q);
                            c6994q.Y(false);
                            z13 = false;
                        } else {
                            c6994q.P(-1448726851);
                            String quantityString2 = context.getResources().getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10));
                            C4153i c4153i = C4153i.f51285a;
                            jM = interfaceC6998s0.m();
                            c4153i.getClass();
                            if (jM <= 0) {
                                quantityString = "";
                            } else {
                                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                                resources = AppleMusicApplication.a.a().getResources();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                hours = timeUnit.toHours(jM);
                                minutes = timeUnit.toMinutes(jM) - TimeUnit.HOURS.toMinutes(hours);
                                if (hours > 0) {
                                    int i15 = (int) minutes;
                                    quantityString = resources.getQuantityString(R.plurals.duration_in_minutes, i15, Integer.valueOf(i15));
                                    l.d(quantityString);
                                } else if (minutes > 0) {
                                    int i16 = (int) hours;
                                    int i17 = (int) minutes;
                                    quantityString = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.duration_in_hours, i16, Integer.valueOf(i16)), resources.getQuantityString(R.plurals.duration_in_minutes, i17, Integer.valueOf(i17)));
                                    l.d(quantityString);
                                } else {
                                    int i18 = (int) hours;
                                    quantityString = resources.getQuantityString(R.plurals.duration_in_hours, i18, Integer.valueOf(i18));
                                    l.d(quantityString);
                                }
                            }
                            strR = O1.q.r(R.string.collection_duration, new Object[]{quantityString2, quantityString}, c6994q);
                            z13 = false;
                            c6994q.Y(false);
                        }
                        v.b(strR, iVarJ, c6994q, z13 ? 1 : 0);
                    } else {
                        z13 = false;
                    }
                    c6994q.Y(z13);
                    c6994q2 = c6994q;
                }
                if (playlistEditViewModel.isEmptyState(c6994qI, 0)) {
                    c6994qI.P(-1450077893);
                    xD = ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-1449981700);
                    xD = aVar.d(c6994qI);
                    c6994qI.Y(false);
                }
                p507z1.X x11 = xD;
                C6510u5 c6510u5B2 = m.b(c6994qI);
                boolean z16 = z14;
                C6510u5 c6510u5A2 = c6510u5B2.a(((-1025) & 1) != 0 ? c6510u5B2.f79836a : C2558y.b(((p036bc.a) c6994qI.y(n.f17009d)).l, 1.0f), c6510u5B2.f79837b, c6510u5B2.f79838c, c6510u5B2.f79839d, c6510u5B2.f79840e, c6510u5B2.f79841f, c6510u5B2.f79842g, c6510u5B2.f79843h, c6510u5B2.f79844i, c6510u5B2.f79845j, ((-1025) & 1024) != 0 ? c6510u5B2.f79846k : null, c6510u5B2.l, c6510u5B2.f79847m, c6510u5B2.f79848n, c6510u5B2.f79849o, c6510u5B2.f79850p, c6510u5B2.f79851q, c6510u5B2.f79852r, c6510u5B2.f79853s, c6510u5B2.f79854t, c6510u5B2.f79855u, c6510u5B2.f79856v, c6510u5B2.w, c6510u5B2.f79857x, c6510u5B2.f79858y, c6510u5B2.f79859z, c6510u5B2.f79819A, c6510u5B2.f79820B, c6510u5B2.f79821C, c6510u5B2.f79822D, c6510u5B2.f79823E, c6510u5B2.f79824F, c6510u5B2.f79825G, c6510u5B2.f79826H, c6510u5B2.f79827I, c6510u5B2.f79828J, c6510u5B2.f79829K, c6510u5B2.f79830L, c6510u5B2.f79831M, c6510u5B2.f79832N, c6510u5B2.f79833O, c6510u5B2.f79834P, c6510u5B2.f79835Q);
                c6994qI.P(1338683338);
                boolean zO2 = c6994qI.O(interfaceC7000t0C2);
                if (i14 == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | zO2;
                Object objA10 = c6994qI.A();
                obj = objA10;
                if (z12) {
                    Object aVar4 = new com.apple.mediaservices.amskit.purchase.google.a(onPlaylistTitleUpdate, interfaceC7000t0C2, interfaceC7000t0, 1);
                    c6994qI.t(aVar4);
                    obj = aVar4;
                } else {
                    Object aVar5 = new com.apple.mediaservices.amskit.purchase.google.a(onPlaylistTitleUpdate, interfaceC7000t0C2, interfaceC7000t0, 1);
                    c6994qI.t(aVar5);
                    obj = aVar5;
                }
                c6994qI.Y(false);
                lVar2 = lVar3;
                m.a(iVar, str, (p308oi.l) obj, x11, 0, null, C6564a.f80443a, z16, false, false, 0, 0, null, null, c6510u5A2, c6994qI, 1572864, 0, 16176);
                c6994q = c6994qI;
                c6994q.P(1338709390);
                objA = c6994q.A();
                obj2 = objA;
                if (objA == obj4) {
                    Object b11 = new p506z0.B0(0L);
                    c6994q.t(b11);
                    obj2 = b11;
                }
                interfaceC6998s0 = (InterfaceC6998s0) obj2;
                c6994q.Y(false);
                playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
                if (playlistEditSession != null) {
                    iNumOfItems = playlistEditSession.numOfItems();
                } else {
                    iNumOfItems = 0;
                }
                Integer numValueOf2 = Integer.valueOf(iNumOfItems);
                c6994q.P(1338713001);
                zC = c6994q.C(playlistEditViewModel);
                Object objA11 = c6994q.A();
                obj3 = objA11;
                if (zC) {
                    Object d11 = new D(playlistEditViewModel, interfaceC6998s0, null);
                    c6994q.t(d11);
                    obj3 = d11;
                } else {
                    Object d12 = new D(playlistEditViewModel, interfaceC6998s0, null);
                    c6994q.t(d12);
                    obj3 = d12;
                }
                c6994q.Y(false);
                p506z0.V.g(numValueOf2, (p) obj3, c6994q);
                if (i10 > 0) {
                    i iVarJ2 = O0.j(ExtensionsKt.u(aVar2), f11, 0.0f, f11, com.apple.android.music.ui.modal.L.f50718g, 2);
                    if (interfaceC6998s0.m() == 0) {
                        c6994q.P(-1448956964);
                        strR = O1.q.q(R.plurals.song_number, i10, new Object[]{Integer.valueOf(i10)}, c6994q);
                        c6994q.Y(false);
                        z13 = false;
                    } else {
                        c6994q.P(-1448726851);
                        String quantityString3 = context.getResources().getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10));
                        C4153i c4153i2 = C4153i.f51285a;
                        jM = interfaceC6998s0.m();
                        c4153i2.getClass();
                        if (jM <= 0) {
                            quantityString = "";
                        } else {
                            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                            resources = AppleMusicApplication.a.a().getResources();
                            TimeUnit timeUnit2 = TimeUnit.SECONDS;
                            hours = timeUnit2.toHours(jM);
                            minutes = timeUnit2.toMinutes(jM) - TimeUnit.HOURS.toMinutes(hours);
                            if (hours > 0) {
                                int i19 = (int) minutes;
                                quantityString = resources.getQuantityString(R.plurals.duration_in_minutes, i19, Integer.valueOf(i19));
                                l.d(quantityString);
                            } else if (minutes > 0) {
                                int i110 = (int) hours;
                                int i111 = (int) minutes;
                                quantityString = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.duration_in_hours, i110, Integer.valueOf(i110)), resources.getQuantityString(R.plurals.duration_in_minutes, i111, Integer.valueOf(i111)));
                                l.d(quantityString);
                            } else {
                                int i112 = (int) hours;
                                quantityString = resources.getQuantityString(R.plurals.duration_in_hours, i112, Integer.valueOf(i112));
                                l.d(quantityString);
                            }
                        }
                        strR = O1.q.r(R.string.collection_duration, new Object[]{quantityString3, quantityString}, c6994q);
                        z13 = false;
                        c6994q.Y(false);
                    }
                    v.b(strR, iVarJ2, c6994q, z13 ? 1 : 0);
                } else {
                    z13 = false;
                }
                c6994q.Y(z13);
                c6994q2 = c6994q;
            } else {
                C6994q c6994q3 = c6994qI;
                lVar2 = lVar3;
                c6994q3.P(-1448255868);
                E1.M.c(C2062f1.n(aVar2, 1), c6994q3);
                c6994q3.Y(false);
                c6994q2 = c6994q3;
            }
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w7.q
                @Override // p308oi.p
                public final Object invoke(Object obj13, Object obj14) {
                    ((Integer) obj14).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    p308oi.l lVar4 = lVar2;
                    boolean z17 = z10;
                    C.c(hVar3, i10, onPlaylistTitleUpdate, hVar4, lVar4, z17, (InterfaceC6988n) obj13, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1464589581);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(O1.q.s(c6994qI, R.string.playlist_default_title), null, C2558y.b(((p036bc.a) c6994qI.y(n.f17009d)).l, 0.6f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994q, 0, 0, 131066);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new x(i10);
        }
    }
}
