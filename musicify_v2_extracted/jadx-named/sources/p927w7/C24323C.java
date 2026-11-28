package p927w7;

import ai.C8537n;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.p586ui.modal.C15458p0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.purchase.google.C15907a;
import com.apple.mediaservices.amsuikit.pageview.C16022d;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p048C4.C0558f;
import p064Ck.C0678a;
import p064Ck.C0685d0;
import p064Ck.C0687e0;
import p064Ck.C0689f0;
import p064Ck.C0691g0;
import p064Ck.C0705n0;
import p064Ck.C0711q0;
import p064Ck.C0713r0;
import p064Ck.C0718u;
import p064Ck.C0719u0;
import p066D0.C0732b;
import p067D1.C0767v;
import p089E1.C0953M;
import p150H.C1771S;
import p150H.C1824p0;
import p150H.InterfaceC1775U;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2045C;
import p170I.C2047D;
import p170I.C2069O;
import p170I.C2075R0;
import p170I.C2082V;
import p170I.C2110g;
import p170I.C2128m;
import p170I.C2158w;
import p170I.EnumC2114h0;
import p195J3.C2448C;
import p201J9.InterfaceC2854a;
import p212K.C2996b0;
import p212K.C3017i0;
import p279N5.C3847B;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p326Pb.C4601c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5642x0;
import p377S.C5646y1;
import p377S.C5648z0;
import p378S0.C5662l;
import p388Sa.C5814s;
import p388Sa.C5820y;
import p398T0.C6241e;
import p398T0.InterfaceC6225G;
import p408Ta.AbstractC6424n0;
import p408Ta.C6397a;
import p408Ta.C6398a0;
import p408Ta.C6423n;
import p408Ta.C6429s;
import p408Ta.EnumC6409g;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p429Ua.C6678C;
import p429Ua.C6698X;
import p429Ua.C6705c;
import p438V0.C6966L;
import p438V0.C6972S;
import p438V0.C7017y;
import p448Va.C7058B;
import p457W.C7340n;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p480X2.C7621x;
import p488Xb.C7789m;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p581cb.C10168A0;
import p592d1.InterfaceC18030a;
import p656g8.C18688a;
import p757m1.C20534n0;
import p757m1.C20542r0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p824q3.C21845c;
import p828q7.C21866j;
import p828q7.C21867k;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p920w0.C23995S5;
import p920w0.C24206u5;
import p970y7.C25304O;
import p984z0.C25509B0;
import p984z0.C25528H1;
import p984z0.C25538M;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;
import sj.C23227r;

/* JADX INFO: renamed from: w7.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24323C {

    /* JADX INFO: renamed from: w7.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f82186a;

        public a(boolean z10) {
            this.f82186a = z10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            C24344Y.m30544a(this.f82186a, interfaceC25604n, 0);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30532a(final C5642x0 c5642x0, final C21867k c21867k, final C21866j playlistAudioPreviewState, final C1852h c1852h, final C1852h c1852h2, final Pair pair, final InterfaceC21222a onMoveItemStarted, final InterfaceC21222a onMoveItemEnd, final InterfaceC21237p onMoveItem, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z10;
        boolean z11;
        InterfaceC21237p c0689f0;
        boolean z12;
        C2075R0 c2075r0M3509f;
        InterfaceC25614q0 interfaceC25614q0;
        Object obj;
        InterfaceC25604n.a.C26305a c26305a;
        C25613q c25613q;
        boolean z13;
        boolean z14;
        C19981l.m26525g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C19981l.m26525g(onMoveItemStarted, "onMoveItemStarted");
        C19981l.m26525g(onMoveItemEnd, "onMoveItemEnd");
        C19981l.m26525g(onMoveItem, "onMoveItem");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1494747542);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c5642x0) ? 4 : 2) | (c25613qMo31819i.mo31797C(c21867k) ? 32 : 16) | (c25613qMo31819i.mo31797C(playlistAudioPreviewState) ? 256 : 128) | (c25613qMo31819i.mo31809O(pair) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onMoveItemStarted) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onMoveItemEnd) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getShaderState(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditViewModel.getFirstTrackColor(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-824020438);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a2) {
                objMo31795A = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25614q0 interfaceC25614q1 = (InterfaceC25614q0) objMo31795A;
            Object objM3855d = C2448C.m3855d(-824016886, c25613qMo31819i, false);
            if (objM3855d == c26305a2) {
                objM3855d = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25614q0 interfaceC25614q2 = (InterfaceC25614q0) objM3855d;
            Object objM3855d2 = C2448C.m3855d(-824012246, c25613qMo31819i, false);
            if (objM3855d2 == c26305a2) {
                objM3855d2 = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            final InterfaceC25614q0 interfaceC25614q3 = (InterfaceC25614q0) objM3855d2;
            Object objM3855d3 = C2448C.m3855d(-824007222, c25613qMo31819i, false);
            if (objM3855d3 == c26305a2) {
                objM3855d3 = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objM3855d3);
            }
            InterfaceC25614q0 interfaceC25614q4 = (InterfaceC25614q0) objM3855d3;
            c25613qMo31819i.m31917Y(false);
            final float fMo31756a = interfaceC25614q3.mo31756a() - interfaceC25614q4.mo31756a();
            final float fMo31756a2 = interfaceC25614q1.mo31756a() - fMo31756a;
            final C2069O.a aVarM3467a = C2082V.m3467a(C2082V.m3469c("infinite", c25613qMo31819i, 0), -fMo31756a2, fMo31756a2, C2128m.m3504a(C2128m.m3509f(4600, 0, new C2158w(0.7f, 0.2f, 0.2f, 0.8f), 2), EnumC2114h0.Restart, 4), "startY", c25613qMo31819i, 28680, 0);
            InterfaceC25623t0 interfaceC25623t0M1089c3 = C0558f.m1089c(playlistEditViewModel.getNumOfItemsInSession(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c4 = C0558f.m1089c(playlistEditViewModel.getAnthemUpdate(), c25613qMo31819i);
            final InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
            final String strM19293A = ExtensionsKt.m19293A(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36206p);
            Integer numValueOf = Integer.valueOf(((Number) interfaceC25623t0M1089c3.getValue()).intValue());
            String str = (String) interfaceC25623t0M1089c4.getValue();
            c25613qMo31819i.mo31810P(-823964222);
            boolean zMo31797C = c25613qMo31819i.mo31797C(playlistEditViewModel) | c25613qMo31819i.mo31809O(strM19293A) | c25613qMo31819i.mo31797C(interfaceC9131C);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a2) {
                objMo31795A2 = new InterfaceC21233l() { // from class: w7.r
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        C25549S DisposableEffect = (C25549S) obj2;
                        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                        final PlaylistEditViewModel playlistEditViewModel2 = playlistEditViewModel;
                        InterfaceC2854a playlistEditSession = playlistEditViewModel2.getPlaylistEditSession();
                        MediaEntity mediaEntityMo3686k = playlistEditSession != null ? playlistEditSession.mo3686k(0) : null;
                        final CollectionItemView collectionItemView = mediaEntityMo3686k != null ? mediaEntityMo3686k.toCollectionItemView(null) : null;
                        if (collectionItemView == null) {
                            return new C24387y();
                        }
                        String artworkBGColor = collectionItemView.getArtworkBGColor();
                        if (artworkBGColor == null) {
                            artworkBGColor = strM19293A;
                        }
                        return new C24386x(C25304O.m31371b(collectionItemView, artworkBGColor, interfaceC9131C, new InterfaceC21237p() { // from class: w7.m
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj3, Object obj4) {
                                String bgColor = (String) obj4;
                                C19981l.m26525g(bgColor, "bgColor");
                                int i12 = C24363i0.f82327a;
                                CollectionItemView collectionItemView2 = collectionItemView;
                                collectionItemView2.getId();
                                playlistEditViewModel2.onFirstTrackInfoChanged(new C24379q0(collectionItemView2.getId(), (String) obj3, bgColor));
                                return Unit.f64582a;
                            }
                        }));
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31749b(numValueOf, str, interfaceC9131C, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
            int iIntValue = ((Number) interfaceC25623t0M1089c3.getValue()).intValue();
            String str2 = (String) interfaceC25623t0M1089c4.getValue();
            c25613qMo31819i.mo31810P(-823932401);
            boolean zMo31815e = c25613qMo31819i.mo31815e(iIntValue) | c25613qMo31819i.mo31809O(str2);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A3 == c26305a2) {
                InterfaceC2854a playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
                int iNumOfItems = playlistEditSession != null ? playlistEditSession.numOfItems() : 0;
                ArrayList arrayList = new ArrayList(iNumOfItems);
                for (int i12 = 0; i12 < iNumOfItems; i12++) {
                    arrayList.add(Integer.valueOf(i12));
                }
                objMo31795A3 = C0558f.m1093h(arrayList);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) c25613qMo31819i.mo31835y(C21471o0.f69655l);
            C6509L lazyListState = C6512O.m8762a(0, c25613qMo31819i, 3);
            c25613qMo31819i.mo31810P(-823919527);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0) | c25613qMo31819i.mo31797C(interfaceC18030a);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a2) {
                objMo31795A4 = new C24322B(onMoveItem, interfaceC18030a, interfaceC25623t0, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC21239r onMove = (InterfaceC21239r) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            C19981l.m26525g(lazyListState, "lazyListState");
            C19981l.m26525g(onMove, "onMove");
            c25613qMo31819i.mo31810P(-645045624);
            float f10 = 0;
            C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
            float f11 = C0718u.f2410a;
            c25613qMo31819i.mo31810P(1347434050);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(lazyListState);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A5 == c26305a2) {
                z10 = false;
                objMo31795A5 = new C0685d0(lazyListState, 0);
                c25613qMo31819i.mo31830t(objMo31795A5);
            } else {
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            C0719u0 scroller = C12957W.m16699d(lazyListState, (InterfaceC21222a) objMo31795A5, c25613qMo31819i);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            float fMo6312A1 = interfaceC4289c.mo6312A1(f11);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (objMo31795A6 == c26305a2) {
                objMo31795A6 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G scope = (InterfaceC4052G) objMo31795A6;
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(onMove, c25613qMo31819i);
            EnumC4300n layoutDirection = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
            C0678a c0678a = new C0678a(interfaceC4289c.mo6312A1(C5550O0.m8146d(c5559t0, layoutDirection)), interfaceC4289c.mo6312A1(C5550O0.m8145c(c5559t0, layoutDirection)), interfaceC4289c.mo6312A1(f10), interfaceC4289c.mo6312A1(f10));
            c25613qMo31819i.mo31810P(1347465600);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(lazyListState);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A7 == c26305a2) {
                z11 = false;
                objMo31795A7 = new C0687e0(lazyListState, 0);
                c25613qMo31819i.mo31830t(objMo31795A7);
            } else {
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            C25538M c25538mM1091f = C0558f.m1091f((InterfaceC21222a) objMo31795A7);
            EnumC4150D0 enumC4150D0 = (EnumC4150D0) c25538mM1091f.getValue();
            c25613qMo31819i.mo31810P(1347468268);
            boolean zMo31814d = c25613qMo31819i.mo31814d(f11) | c25613qMo31819i.mo31809O(scope) | c25613qMo31819i.mo31809O(lazyListState) | c25613qMo31819i.mo31809O(c5559t0) | c25613qMo31819i.mo31809O(scroller) | c25613qMo31819i.mo31809O(enumC4150D0);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A8 == c26305a2) {
                int i13 = C0705n0.a.f2383a[((EnumC4150D0) c25538mM1091f.getValue()).ordinal()];
                if (i13 == 1) {
                    c0689f0 = new C0689f0(0);
                } else {
                    if (i13 != 2) {
                        throw new C8537n();
                    }
                    c0689f0 = new C0691g0(0);
                }
                InterfaceC21237p interfaceC21237p = c0689f0;
                C19981l.m26525g(scope, "scope");
                C19981l.m26525g(scroller, "scroller");
                C19981l.m26525g(layoutDirection, "layoutDirection");
                objMo31795A8 = new C0713r0(new C0711q0(lazyListState), scope, interfaceC25623t0M1095j, fMo6312A1, c0678a, scroller, null, layoutDirection, interfaceC21237p, 320);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            final C0713r0 c0713r0 = (C0713r0) objMo31795A8;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
            final C6705c c6705c = (C6705c) c25613qMo31819i.mo31835y(C6698X.f22675a);
            C6429s.f21652a.getClass();
            final InterfaceC25623t0 interfaceC25623t0M1089c5 = C0558f.m1089c(C6429s.f21655d, c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M1089c6 = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-823901359);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c6);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A9 == c26305a2) {
                objMo31795A9 = C0558f.m1091f(new InterfaceC21222a() { // from class: w7.s
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0M1089c6.getValue();
                        C6705c c6705c2 = c6705c;
                        boolean z15 = true;
                        boolean z16 = c6705c2.f22707a.invoke().length() > 0 || !C7017y.m9470c(c6705c2.f22708b.invoke().f23614a, C7017y.m9469b(C7017y.f23605b, 0.6f));
                        boolean zM8658e = C6398a0.m8658e(enumC11156j);
                        EnumC6409g enumC6409g = (EnumC6409g) ((C6397a) interfaceC25623t0M1089c5.getValue()).f21521a;
                        if (enumC11156j != EnumC11156j.GENERATED_TRACKS_LOADED) {
                            z15 = zM8658e;
                        } else if (!zM8658e || enumC6409g != EnumC6409g.EXIT || !z16) {
                            z15 = false;
                        }
                        return Boolean.valueOf(z15);
                    }
                });
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            c25613qMo31819i.m31917Y(false);
            float f12 = ((Boolean) ((InterfaceC25516D1) objMo31795A9).getValue()).booleanValue() ? 1.0f : 0.0f;
            if (interfaceC25623t0M1089c6.getValue() == EnumC11156j.GENERATED_TRACKS_LOADED) {
                float f13 = C6423n.f21616g;
                z12 = false;
                c2075r0M3509f = C2128m.m3509f(5000, 0, C2047D.f6662d, 2);
            } else {
                z12 = false;
                c2075r0M3509f = C2128m.m3509f(C13449BR.isSeeAllInvisible, 0, C2047D.f6662d, 2);
            }
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(f12, c2075r0M3509f, "tracksAlpha", c25613qMo31819i, 3072, 20);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, z12);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(c5642x0, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(1229591780);
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            if (objMo31795A10 == c26305a2) {
                objMo31795A10 = new C0732b(interfaceC25614q4, 9);
                c25613qMo31819i.mo31830t(objMo31795A10);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(aVar2, (InterfaceC21233l) objMo31795A10);
            c25613qMo31819i.mo31810P(1229596296);
            boolean zMo31809O5 = c25613qMo31819i.mo31809O(interfaceC25516D1M3487b);
            Object objMo31795A11 = c25613qMo31819i.mo31795A();
            if (zMo31809O5 || objMo31795A11 == c26305a2) {
                objMo31795A11 = new C2996b0(interfaceC25516D1M3487b, 12);
                c25613qMo31819i.mo31830t(objMo31795A11);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM27074a, (InterfaceC21233l) objMo31795A11);
            c25613qMo31819i.mo31810P(1229602884);
            Object objMo31795A12 = c25613qMo31819i.mo31795A();
            if (objMo31795A12 == c26305a2) {
                interfaceC25614q0 = interfaceC25614q1;
                objMo31795A12 = new C16022d(interfaceC25614q0, 2, interfaceC25614q2);
                c25613qMo31819i.mo31830t(objMo31795A12);
            } else {
                interfaceC25614q0 = interfaceC25614q1;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27077a = C20542r0.m27077a(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A12);
            c25613qMo31819i.mo31810P(1229609447);
            boolean zMo31809O6 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c6) | c25613qMo31819i.mo31814d(fMo31756a) | c25613qMo31819i.mo31809O(aVarM3467a) | c25613qMo31819i.mo31814d(fMo31756a2);
            Object objMo31795A13 = c25613qMo31819i.mo31795A();
            if (zMo31809O6 || objMo31795A13 == c26305a2) {
                objMo31795A13 = new InterfaceC21233l() { // from class: w7.t
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        InterfaceC7566c drawWithContent = (InterfaceC7566c) obj2;
                        C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                        drawWithContent.mo10035Z1();
                        if (interfaceC25623t0M1089c6.getValue() == EnumC11156j.REFINING) {
                            long jM9469b = C7017y.m9469b(C7017y.f23611h, 0.25f);
                            long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            float f14 = fMo31756a;
                            long jFloatToRawIntBits2 = (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L);
                            long j10 = C7017y.f23605b;
                            List listM14390t = C10076o.m14390t(new C7017y(j10), new C7017y(jM9469b), new C7017y(jM9469b), new C7017y(jM9469b), new C7017y(j10));
                            C2069O.a aVar3 = aVarM3467a;
                            InterfaceC7568e.m10037J1(drawWithContent, new C6972S(listM14390t, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(((Number) aVar3.f6710d.getValue()).floatValue() + f14)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(((Number) aVar3.f6710d.getValue()).floatValue() + f14 + fMo31756a2)) & 4294967295L), 0), jFloatToRawIntBits2, 0L, 0.0f, null, null, 6, 60);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A13);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM27077a, (InterfaceC21233l) objMo31795A13);
            C5584e.j jVarM8186g = C5584e.m8186g(8);
            c25613qMo31819i.mo31810P(1229651000);
            boolean zMo31809O7 = ((i11 & 1879048192) == 536870912) | ((i11 & 3670016) == 1048576) | c25613qMo31819i.mo31809O(interfaceC25623t0) | c25613qMo31819i.mo31797C(playlistEditViewModel) | c25613qMo31819i.mo31797C(c21867k) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c6) | c25613qMo31819i.mo31797C(playlistAudioPreviewState) | c25613qMo31819i.mo31809O(c0713r0) | ((i11 & 29360128) == 8388608) | c25613qMo31819i.mo31797C(interfaceC18030a) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c2);
            Object objMo31795A14 = c25613qMo31819i.mo31795A();
            if (zMo31809O7 || objMo31795A14 == c26305a2) {
                c26305a = c26305a2;
                c25613q = c25613qMo31819i;
                z13 = false;
                obj = new InterfaceC21233l() { // from class: w7.u
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj2;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(189428251, new C24384v(c1852h), true), 3);
                        List list = (List) interfaceC25623t0.getValue();
                        C10168A0 c10168a0 = new C10168A0(1, (byte) 0);
                        LazyColumn.mo8745b(list.size(), new C24388z(c10168a0, list), new C23227r(list, 1), new C1852h(2039820996, new C24321A(list, playlistEditViewModel, c21867k, interfaceC25623t0M1089c6, playlistAudioPreviewState, c0713r0, onMoveItemStarted, onMoveItemEnd, interfaceC18030a, interfaceC25623t0M1089c2, interfaceC21233l, interfaceC25614q3), true));
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-609746108, new C24385w(0, c1852h2), true), 3);
                        return Unit.f64582a;
                    }
                };
                c25613q.mo31830t(obj);
            } else {
                c26305a = c26305a2;
                c25613q = c25613qMo31819i;
                obj = objMo31795A14;
                z13 = false;
            }
            c25613q.m31917Y(z13);
            C25613q c25613q2 = c25613q;
            C6517c.m8768a(interfaceC4280iM8258c, lazyListState, null, jVarM8186g, null, null, false, null, (InterfaceC21233l) obj, c25613q2, 24576, 492);
            c25613qMo31819i = c25613q2;
            c25613qMo31819i.mo31810P(1229711202);
            if (!C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c.getValue(), AbstractC6424n0.b.f21628a) || Build.VERSION.SDK_INT < 31) {
                z14 = true;
            } else {
                c25613qMo31819i.mo31810P(1229716552);
                Object objMo31795A15 = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a3 = c26305a;
                if (objMo31795A15 == c26305a3) {
                    z14 = true;
                    objMo31795A15 = new C6678C(interfaceC25614q2, 1);
                    c25613qMo31819i.mo31830t(objMo31795A15);
                } else {
                    z14 = true;
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A15;
                Object objM3855d4 = C2448C.m3855d(1229718473, c25613qMo31819i, z13);
                if (objM3855d4 == c26305a3) {
                    objM3855d4 = new C3847B(interfaceC25614q0, 16);
                    c25613qMo31819i.mo31830t(objM3855d4);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objM3855d4;
                c25613qMo31819i.m31917Y(z13);
                float f14 = ((C4292f) pair.getSecond()).f14580a;
                c25613qMo31819i.mo31810P(1229721904);
                Object objMo31795A16 = c25613qMo31819i.mo31795A();
                if (objMo31795A16 == c26305a3) {
                    objMo31795A16 = new C5814s(interfaceC25614q4, 8);
                    c25613qMo31819i.mo31830t(objMo31795A16);
                }
                c25613qMo31819i.m31917Y(z13);
                C7058B.m9599a(interfaceC21222a, interfaceC21222a2, f14, (InterfaceC21222a) objMo31795A16, c25613qMo31819i, 3126);
            }
            c25613qMo31819i.m31917Y(z13);
            c25613qMo31819i.m31917Y(z14);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c21867k, playlistAudioPreviewState, c1852h, c1852h2, pair, onMoveItemStarted, onMoveItemEnd, onMoveItem, interfaceC21233l, i10) { // from class: w7.p

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C21867k f82356b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C21866j f82357c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f82358d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C1852h f82359e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ Pair f82360f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f82361g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f82362h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21237p f82363j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21233l f82364k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(100690945);
                    C5642x0 c5642x1 = this.f82355a;
                    C21867k c21867k2 = this.f82356b;
                    C1852h c1852h3 = this.f82358d;
                    C1852h c1852h4 = this.f82359e;
                    Pair pair2 = this.f82360f;
                    InterfaceC21237p interfaceC21237p2 = this.f82363j;
                    InterfaceC21233l interfaceC21233l2 = this.f82364k;
                    C24323C.m30532a(c5642x1, c21867k2, this.f82357c, c1852h3, c1852h4, pair2, this.f82361g, this.f82362h, interfaceC21237p2, interfaceC21233l2, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m30533b(final InterfaceC21222a<Unit> onClickAddSong, final boolean z10, final boolean z11, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        C19981l.m26525g(onClickAddSong, "onClickAddSong");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-435636072);
        int i12 = i11 | (c25613qMo31819i.mo31797C(onClickAddSong) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31813c(z11) ? 256 : 128) | (c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(635524403);
            if (!z10) {
                C24358g.m30549a(onClickAddSong, c25613qMo31819i, i12 & 14);
            }
            c25613qMo31819i.m31917Y(false);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            boolean z12 = !((Boolean) C5640w1.a.m8242c(c25613qMo31819i).f19110c.f18965d.getValue()).booleanValue() && i10 == 0;
            C2045C c2045c = C2047D.f6662d;
            C1771S.m2999d(z12, null, C1824p0.m3042e(C2128m.m3509f(100, 0, c2045c, 2), 2), C1824p0.m3043f(C2128m.m3509f(100, 0, c2045c, 2), 2), null, C1853i.m3073c(-925676352, true, new a(z11), c25613qMo31819i), c25613qMo31819i, 196608, 18);
            if (z11) {
                C0953M.m1662c(C5589f1.m8195f(C5646y1.m8249c(InterfaceC4280i.a.f14547a, new C5648z0(C5640w1.a.m8242c(c25613qMo31819i).f19114g, 32)), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36392x ? 0 : C15458p0.f52371b), c25613qMo31819i);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, z11, i10, i11) { // from class: w7.l

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f82336b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f82337c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f82338d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z13 = this.f82337c;
                    int i13 = this.f82338d;
                    C24323C.m30533b(this.f82335a, this.f82336b, z13, i13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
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
    /* JADX INFO: renamed from: c */
    public static final void m30534c(final C1852h c1852h, final int i10, final InterfaceC21233l onPlaylistTitleUpdate, final C1852h c1852h2, InterfaceC21233l interfaceC21233l, final boolean z10, InterfaceC25604n interfaceC25604n, final int i11) {
        final InterfaceC21233l interfaceC21233l2;
        InterfaceC4280i interfaceC4280i;
        C25665X c25665xM24823d;
        boolean z11;
        boolean z12;
        Object obj;
        C25613q c25613q;
        Object objMo31795A;
        Object obj2;
        InterfaceC25620s0 interfaceC25620s0;
        InterfaceC2854a playlistEditSession;
        int iNumOfItems;
        boolean zMo31797C;
        Object obj3;
        boolean z13;
        long jMo31952m;
        Resources resources;
        long hours;
        long minutes;
        String quantityString;
        String strM6519r;
        C25613q c25613q2;
        C19981l.m26525g(onPlaylistTitleUpdate, "onPlaylistTitleUpdate");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2011992979);
        int i12 = (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | i11;
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onPlaylistTitleUpdate) ? 256 : 128;
        }
        int i13 = i12 | 24576 | (c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i13) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21233l2 = interfaceC21233l;
            c25613q2 = c25613qMo31819i;
        } else {
            Object obj4 = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(1338580781);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            Object obj5 = objMo31795A2;
            if (objMo31795A2 == obj4) {
                Object c0349b = new C0349b(11);
                c25613qMo31819i.mo31830t(c0349b);
                obj5 = c0349b;
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) obj5;
            c25613qMo31819i.m31917Y(false);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C18688a c18688a = new C18688a(C4303q.m6512k(38), R.font.semibold, 20, C4303q.m6512k(41));
            c1852h.invoke(c25613qMo31819i, 6);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditViewModel.getTitleToShow(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1338594636);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            Object obj6 = objMo31795A3;
            if (objMo31795A3 == obj4) {
                Object objM1093h = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objM1093h);
                obj6 = objM1093h;
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj6;
            Object objM3855d = C2448C.m3855d(1338596660, c25613qMo31819i, false);
            Object obj7 = objM3855d;
            if (objM3855d == obj4) {
                Object objM1091f = C0558f.m1091f(new C24372n(interfaceC25623t0M1089c, 0));
                c25613qMo31819i.mo31830t(objM1091f);
                obj7 = objM1091f;
            }
            c25613qMo31819i.m31917Y(false);
            boolean zBooleanValue = ((Boolean) ((InterfaceC25516D1) obj7).getValue()).booleanValue();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (zBooleanValue) {
                c25613qMo31819i.mo31810P(-1452153808);
                c1852h2.invoke(c25613qMo31819i, 6);
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
                float f10 = z10 ? C15383L.f52093h : C15383L.f52090e;
                float f11 = C15383L.f52095j;
                InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(interfaceC4280iM8194e, f11, f10, f11, f11);
                c25613qMo31819i.mo31810P(1338642990);
                int i14 = i13 & 896;
                boolean zMo31797C2 = (i14 == 256) | c25613qMo31819i.mo31797C(playlistEditViewModel) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c2);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                Object obj8 = objMo31795A4;
                if (zMo31797C2 || objMo31795A4 == obj4) {
                    Object obj9 = new InterfaceC21233l() { // from class: w7.o
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj10) {
                            InterfaceC6225G focusState = (InterfaceC6225G) obj10;
                            C19981l.m26525g(focusState, "focusState");
                            if (!focusState.mo8506e()) {
                                InterfaceC2854a playlistEditSession2 = playlistEditViewModel.getPlaylistEditSession();
                                int i15 = C24363i0.f82327a;
                                InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                                ((Boolean) interfaceC25623t1.getValue()).getClass();
                                InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t0M1089c2;
                                if (playlistEditSession2 != null) {
                                    playlistEditSession2.mo3694s();
                                }
                                if (((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                                    if (playlistEditSession2 != null) {
                                        playlistEditSession2.mo3668F((String) interfaceC25623t2.getValue());
                                    }
                                    onPlaylistTitleUpdate.invoke((String) interfaceC25623t2.getValue());
                                    interfaceC25623t1.setValue(Boolean.FALSE);
                                }
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(obj9);
                    obj8 = obj9;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C3017i0.m4847b(C6241e.m8546a(interfaceC4280iM8151i, (InterfaceC21233l) obj8), null, 3), InterfaceC4274c.a.f14530k, 2);
                c25613qMo31819i.mo31810P(1338667022);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                Object obj10 = objMo31795A5;
                if (objMo31795A5 == obj4) {
                    Object c7340n = new C7340n(interfaceC21233l3, 14);
                    c25613qMo31819i.mo31830t(c7340n);
                    obj10 = c7340n;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM27077a = C20542r0.m27077a(interfaceC4280iM8211v, (InterfaceC21233l) obj10);
                c25613qMo31819i.mo31810P(1338672198);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                Object obj11 = objMo31795A6;
                if (objMo31795A6 == obj4) {
                    Object c5820y = new C5820y(4);
                    c25613qMo31819i.mo31830t(c5820y);
                    obj11 = c5820y;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM27077a, (InterfaceC21233l) obj11);
                c25613qMo31819i.mo31810P(1338676197);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                Object obj12 = objMo31795A7;
                if (objMo31795A7 == obj4) {
                    Object c4601c = new C4601c(8);
                    c25613qMo31819i.mo31830t(c4601c);
                    obj12 = c4601c;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8257b = C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) obj12);
                String str = (String) interfaceC25623t0M1089c2.getValue();
                if (playlistEditViewModel.isPlaylistCollaborator()) {
                    interfaceC4280i = interfaceC4280iM8257b;
                } else {
                    interfaceC4280i = interfaceC4280iM8257b;
                    boolean z14 = playlistEditViewModel.getEditState().getValue() != EnumC11156j.REFINING;
                    if (playlistEditViewModel.isEmptyState(c25613qMo31819i, 0)) {
                        c25613qMo31819i.mo31810P(-1450077893);
                        c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(-1449981700);
                        c25665xM24823d = c18688a.m24823d(c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                    }
                    C25665X c25665x = c25665xM24823d;
                    C24206u5 c24206u5M10250b = C7789m.m10250b(c25613qMo31819i);
                    boolean z15 = z14;
                    C24206u5 c24206u5M30436a = c24206u5M10250b.m30436a(((-1025) & 1) != 0 ? c24206u5M10250b.f81652a : C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 1.0f), c24206u5M10250b.f81653b, c24206u5M10250b.f81654c, c24206u5M10250b.f81655d, c24206u5M10250b.f81656e, c24206u5M10250b.f81657f, c24206u5M10250b.f81658g, c24206u5M10250b.f81659h, c24206u5M10250b.f81660i, c24206u5M10250b.f81661j, ((-1025) & 1024) != 0 ? c24206u5M10250b.f81662k : null, c24206u5M10250b.f81663l, c24206u5M10250b.f81664m, c24206u5M10250b.f81665n, c24206u5M10250b.f81666o, c24206u5M10250b.f81667p, c24206u5M10250b.f81668q, c24206u5M10250b.f81669r, c24206u5M10250b.f81670s, c24206u5M10250b.f81671t, c24206u5M10250b.f81672u, c24206u5M10250b.f81673v, c24206u5M10250b.f81674w, c24206u5M10250b.f81675x, c24206u5M10250b.f81676y, c24206u5M10250b.f81677z, c24206u5M10250b.f81635A, c24206u5M10250b.f81636B, c24206u5M10250b.f81637C, c24206u5M10250b.f81638D, c24206u5M10250b.f81639E, c24206u5M10250b.f81640F, c24206u5M10250b.f81641G, c24206u5M10250b.f81642H, c24206u5M10250b.f81643I, c24206u5M10250b.f81644J, c24206u5M10250b.f81645K, c24206u5M10250b.f81646L, c24206u5M10250b.f81647M, c24206u5M10250b.f81648N, c24206u5M10250b.f81649O, c24206u5M10250b.f81650P, c24206u5M10250b.f81651Q);
                    c25613qMo31819i.mo31810P(1338683338);
                    boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c2);
                    if (i14 == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | zMo31809O;
                    Object objMo31795A8 = c25613qMo31819i.mo31795A();
                    obj = objMo31795A8;
                    if (z12 || objMo31795A8 == obj4) {
                        Object c15907a = new C15907a(onPlaylistTitleUpdate, interfaceC25623t0M1089c2, interfaceC25623t0, 1);
                        c25613qMo31819i.mo31830t(c15907a);
                        obj = c15907a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC21233l2 = interfaceC21233l3;
                    C7789m.m10249a(interfaceC4280i, str, (InterfaceC21233l) obj, c25665x, 0, null, C24346a.f82278a, z15, false, false, 0, 0, null, null, c24206u5M30436a, c25613qMo31819i, 1572864, 0, 16176);
                    c25613q = c25613qMo31819i;
                    c25613q.mo31810P(1338709390);
                    objMo31795A = c25613q.mo31795A();
                    obj2 = objMo31795A;
                    if (objMo31795A == obj4) {
                        Object c25509b0 = new C25509B0(0L);
                        c25613q.mo31830t(c25509b0);
                        obj2 = c25509b0;
                    }
                    interfaceC25620s0 = (InterfaceC25620s0) obj2;
                    c25613q.m31917Y(false);
                    playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
                    if (playlistEditSession != null) {
                        iNumOfItems = playlistEditSession.numOfItems();
                    } else {
                        iNumOfItems = 0;
                    }
                    Integer numValueOf = Integer.valueOf(iNumOfItems);
                    c25613q.mo31810P(1338713001);
                    zMo31797C = c25613q.mo31797C(playlistEditViewModel);
                    Object objMo31795A9 = c25613q.mo31795A();
                    obj3 = objMo31795A9;
                    if (zMo31797C || objMo31795A9 == obj4) {
                        Object c24324d = new C24324D(playlistEditViewModel, interfaceC25620s0, null);
                        c25613q.mo31830t(c24324d);
                        obj3 = c24324d;
                    }
                    c25613q.m31917Y(false);
                    C25555V.m31754g(numValueOf, (InterfaceC21237p) obj3, c25613q);
                    if (i10 > 0) {
                        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(ExtensionsKt.m19315u(aVar), f11, 0.0f, f11, C15383L.f52092g, 2);
                        if (interfaceC25620s0.mo31952m() == 0) {
                            c25613q.mo31810P(-1448956964);
                            strM6519r = C4303q.m6518q(R.plurals.song_number, i10, new Object[]{Integer.valueOf(i10)}, c25613q);
                            c25613q.m31917Y(false);
                            z13 = false;
                        } else {
                            c25613q.mo31810P(-1448726851);
                            String quantityString2 = context.getResources().getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10));
                            C15564i c15564i = C15564i.f52666a;
                            jMo31952m = interfaceC25620s0.mo31952m();
                            c15564i.getClass();
                            if (jMo31952m <= 0) {
                                quantityString = "";
                            } else {
                                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                                resources = AppleMusicApplication.C10541a.m15193a().getResources();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                hours = timeUnit.toHours(jMo31952m);
                                minutes = timeUnit.toMinutes(jMo31952m) - TimeUnit.HOURS.toMinutes(hours);
                                if (hours > 0) {
                                    int i15 = (int) minutes;
                                    quantityString = resources.getQuantityString(R.plurals.duration_in_minutes, i15, Integer.valueOf(i15));
                                    C19981l.m26522d(quantityString);
                                } else if (minutes > 0) {
                                    int i16 = (int) hours;
                                    int i17 = (int) minutes;
                                    quantityString = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.duration_in_hours, i16, Integer.valueOf(i16)), resources.getQuantityString(R.plurals.duration_in_minutes, i17, Integer.valueOf(i17)));
                                    C19981l.m26522d(quantityString);
                                } else {
                                    int i18 = (int) hours;
                                    quantityString = resources.getQuantityString(R.plurals.duration_in_hours, i18, Integer.valueOf(i18));
                                    C19981l.m26522d(quantityString);
                                }
                            }
                            strM6519r = C4303q.m6519r(R.string.collection_duration, new Object[]{quantityString2, quantityString}, c25613q);
                            z13 = false;
                            c25613q.m31917Y(false);
                        }
                        C0767v.m1391b(strM6519r, interfaceC4280iM8152j, c25613q, z13 ? 1 : 0);
                    } else {
                        z13 = false;
                    }
                    c25613q.m31917Y(z13);
                    c25613q2 = c25613q;
                }
                if (playlistEditViewModel.isEmptyState(c25613qMo31819i, 0)) {
                    c25613qMo31819i.mo31810P(-1450077893);
                    c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-1449981700);
                    c25665xM24823d = c18688a.m24823d(c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                }
                C25665X c25665x2 = c25665xM24823d;
                C24206u5 c24206u5M10250b2 = C7789m.m10250b(c25613qMo31819i);
                boolean z16 = z14;
                C24206u5 c24206u5M30436a2 = c24206u5M10250b2.m30436a(((-1025) & 1) != 0 ? c24206u5M10250b2.f81652a : C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 1.0f), c24206u5M10250b2.f81653b, c24206u5M10250b2.f81654c, c24206u5M10250b2.f81655d, c24206u5M10250b2.f81656e, c24206u5M10250b2.f81657f, c24206u5M10250b2.f81658g, c24206u5M10250b2.f81659h, c24206u5M10250b2.f81660i, c24206u5M10250b2.f81661j, ((-1025) & 1024) != 0 ? c24206u5M10250b2.f81662k : null, c24206u5M10250b2.f81663l, c24206u5M10250b2.f81664m, c24206u5M10250b2.f81665n, c24206u5M10250b2.f81666o, c24206u5M10250b2.f81667p, c24206u5M10250b2.f81668q, c24206u5M10250b2.f81669r, c24206u5M10250b2.f81670s, c24206u5M10250b2.f81671t, c24206u5M10250b2.f81672u, c24206u5M10250b2.f81673v, c24206u5M10250b2.f81674w, c24206u5M10250b2.f81675x, c24206u5M10250b2.f81676y, c24206u5M10250b2.f81677z, c24206u5M10250b2.f81635A, c24206u5M10250b2.f81636B, c24206u5M10250b2.f81637C, c24206u5M10250b2.f81638D, c24206u5M10250b2.f81639E, c24206u5M10250b2.f81640F, c24206u5M10250b2.f81641G, c24206u5M10250b2.f81642H, c24206u5M10250b2.f81643I, c24206u5M10250b2.f81644J, c24206u5M10250b2.f81645K, c24206u5M10250b2.f81646L, c24206u5M10250b2.f81647M, c24206u5M10250b2.f81648N, c24206u5M10250b2.f81649O, c24206u5M10250b2.f81650P, c24206u5M10250b2.f81651Q);
                c25613qMo31819i.mo31810P(1338683338);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c2);
                if (i14 == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | zMo31809O2;
                Object objMo31795A10 = c25613qMo31819i.mo31795A();
                obj = objMo31795A10;
                if (z12) {
                    Object c15907a2 = new C15907a(onPlaylistTitleUpdate, interfaceC25623t0M1089c2, interfaceC25623t0, 1);
                    c25613qMo31819i.mo31830t(c15907a2);
                    obj = c15907a2;
                } else {
                    Object c15907a3 = new C15907a(onPlaylistTitleUpdate, interfaceC25623t0M1089c2, interfaceC25623t0, 1);
                    c25613qMo31819i.mo31830t(c15907a3);
                    obj = c15907a3;
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC21233l2 = interfaceC21233l3;
                C7789m.m10249a(interfaceC4280i, str, (InterfaceC21233l) obj, c25665x2, 0, null, C24346a.f82278a, z16, false, false, 0, 0, null, null, c24206u5M30436a2, c25613qMo31819i, 1572864, 0, 16176);
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(1338709390);
                objMo31795A = c25613q.mo31795A();
                obj2 = objMo31795A;
                if (objMo31795A == obj4) {
                    Object c25509b1 = new C25509B0(0L);
                    c25613q.mo31830t(c25509b1);
                    obj2 = c25509b1;
                }
                interfaceC25620s0 = (InterfaceC25620s0) obj2;
                c25613q.m31917Y(false);
                playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
                if (playlistEditSession != null) {
                    iNumOfItems = playlistEditSession.numOfItems();
                } else {
                    iNumOfItems = 0;
                }
                Integer numValueOf2 = Integer.valueOf(iNumOfItems);
                c25613q.mo31810P(1338713001);
                zMo31797C = c25613q.mo31797C(playlistEditViewModel);
                Object objMo31795A11 = c25613q.mo31795A();
                obj3 = objMo31795A11;
                if (zMo31797C) {
                    Object c24324d2 = new C24324D(playlistEditViewModel, interfaceC25620s0, null);
                    c25613q.mo31830t(c24324d2);
                    obj3 = c24324d2;
                } else {
                    Object c24324d3 = new C24324D(playlistEditViewModel, interfaceC25620s0, null);
                    c25613q.mo31830t(c24324d3);
                    obj3 = c24324d3;
                }
                c25613q.m31917Y(false);
                C25555V.m31754g(numValueOf2, (InterfaceC21237p) obj3, c25613q);
                if (i10 > 0) {
                    InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(ExtensionsKt.m19315u(aVar), f11, 0.0f, f11, C15383L.f52092g, 2);
                    if (interfaceC25620s0.mo31952m() == 0) {
                        c25613q.mo31810P(-1448956964);
                        strM6519r = C4303q.m6518q(R.plurals.song_number, i10, new Object[]{Integer.valueOf(i10)}, c25613q);
                        c25613q.m31917Y(false);
                        z13 = false;
                    } else {
                        c25613q.mo31810P(-1448726851);
                        String quantityString3 = context.getResources().getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10));
                        C15564i c15564i2 = C15564i.f52666a;
                        jMo31952m = interfaceC25620s0.mo31952m();
                        c15564i2.getClass();
                        if (jMo31952m <= 0) {
                            quantityString = "";
                        } else {
                            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                            resources = AppleMusicApplication.C10541a.m15193a().getResources();
                            TimeUnit timeUnit2 = TimeUnit.SECONDS;
                            hours = timeUnit2.toHours(jMo31952m);
                            minutes = timeUnit2.toMinutes(jMo31952m) - TimeUnit.HOURS.toMinutes(hours);
                            if (hours > 0) {
                                int i19 = (int) minutes;
                                quantityString = resources.getQuantityString(R.plurals.duration_in_minutes, i19, Integer.valueOf(i19));
                                C19981l.m26522d(quantityString);
                            } else if (minutes > 0) {
                                int i110 = (int) hours;
                                int i111 = (int) minutes;
                                quantityString = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.duration_in_hours, i110, Integer.valueOf(i110)), resources.getQuantityString(R.plurals.duration_in_minutes, i111, Integer.valueOf(i111)));
                                C19981l.m26522d(quantityString);
                            } else {
                                int i112 = (int) hours;
                                quantityString = resources.getQuantityString(R.plurals.duration_in_hours, i112, Integer.valueOf(i112));
                                C19981l.m26522d(quantityString);
                            }
                        }
                        strM6519r = C4303q.m6519r(R.string.collection_duration, new Object[]{quantityString3, quantityString}, c25613q);
                        z13 = false;
                        c25613q.m31917Y(false);
                    }
                    C0767v.m1391b(strM6519r, interfaceC4280iM8152j2, c25613q, z13 ? 1 : 0);
                } else {
                    z13 = false;
                }
                c25613q.m31917Y(z13);
                c25613q2 = c25613q;
            } else {
                C25613q c25613q3 = c25613qMo31819i;
                interfaceC21233l2 = interfaceC21233l3;
                c25613q3.mo31810P(-1448255868);
                C0953M.m1662c(C5589f1.m8203n(aVar, 1), c25613q3);
                c25613q3.m31917Y(false);
                c25613q2 = c25613q3;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w7.q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj13, Object obj14) {
                    ((Integer) obj14).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    InterfaceC21233l interfaceC21233l4 = interfaceC21233l2;
                    boolean z17 = z10;
                    C24323C.m30534c(c1852h3, i10, onPlaylistTitleUpdate, c1852h4, interfaceC21233l4, z17, (InterfaceC25604n) obj13, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30535d(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1464589581);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.playlist_default_title), null, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.6f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613q, 0, 0, 131066);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7621x(i10);
        }
    }
}
