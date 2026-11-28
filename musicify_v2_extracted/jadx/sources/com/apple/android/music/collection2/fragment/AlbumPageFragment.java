package com.apple.android.music.collection2.fragment;

import Ba.C;
import Ba.C0977u;
import Ba.M;
import Ba.Z;
import Ck.h0;
import E7.C1067a;
import K.C1565w;
import K.l1;
import Nj.G;
import Nj.K;
import O.g1;
import Qj.InterfaceC1832g;
import Qj.x0;
import Rb.C1874c;
import Rb.C1875d;
import Rb.I;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import S.T0;
import Sa.C2141o;
import Sa.C2142p;
import Sa.J;
import Sb.C2185e4;
import Sb.C2199g4;
import Sb.C2275r4;
import Sb.C2298v;
import Sb.C2332z5;
import Sb.G2;
import Sb.N;
import U.L;
import U.O;
import V0.C2558y;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.paging.W;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.common.actionsheet.U;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.K0;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p024b0.C3046u0;
import p024b0.P1;
import p031b7.C3063a;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p378s7.C6286e;
import p378s7.EnumC6282a;
import p435v7.E;
import p435v7.F;
import p493y7.C6918o;
import p493y7.H;
import p506z0.C0;
import p506z0.C6955a1;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.P0;
import p506z0.S0;
import p506z0.V;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u001e²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;", "LYb/i;", "<init>", "()V", "LA7/a;", "footerData", "", "LC7/a;", "sortedViews", "Lcom/apple/android/music/mediaapi/models/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "currentAlbum", "", "upsellBannerTitle", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "actionButtonState", "LB7/i;", "containerState", "LN8/q;", "currentMetricsProvider", "", "titleInImage", "Lkotlin/Function1;", "", "", "onAudioBadgeClick", "isExplicitContentAllowed", "isPageSettled", "alreadyRevealed", "showCompleteAlbumRowVisible", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumPageFragment extends Yb.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f39671k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f39672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f39673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E7.i f39674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1067a<Album> f39675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p357r7.e f39676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Jh.b f39677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AlertDialog f39678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0 f39679h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f39680j;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$AlbumLegibilityGradient$1$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p397t7.e f39682b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p397t7.e eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39682b = eVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new a(this.f39682b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = AlbumPageFragment.f39671k;
            AlbumPageFragment.this.getFloatingElementsViewModel().setTopGradientVisible(((Boolean) this.f39682b.f76118c.getValue()).booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ B7.d f39683H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ C1875d f39684L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ boolean f39685M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B7.e f39686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AlbumPageFragment f39687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N8.q f39688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F f39689d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39690e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p397t7.e f39691f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ H0.h f39692g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C5525w f39693h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ long f39694j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ B7.c f39695k;
        public final /* synthetic */ B7.f l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ H0.h f39696x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f39697y;

        public b(B7.e eVar, AlbumPageFragment albumPageFragment, N8.q qVar, F f10, boolean z10, p397t7.e eVar2, H0.h hVar, C5525w c5525w, long j10, B7.c cVar, B7.f fVar, H0.h hVar2, InterfaceC7000t0 interfaceC7000t0, B7.d dVar, C1875d c1875d, boolean z11) {
            this.f39686a = eVar;
            this.f39687b = albumPageFragment;
            this.f39688c = qVar;
            this.f39689d = f10;
            this.f39690e = z10;
            this.f39691f = eVar2;
            this.f39692g = hVar;
            this.f39693h = c5525w;
            this.f39694j = j10;
            this.f39695k = cVar;
            this.l = fVar;
            this.f39696x = hVar2;
            this.f39697y = interfaceC7000t0;
            this.f39683H = dVar;
            this.f39684L = c1875d;
            this.f39685M = z11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                B7.e eVar = this.f39686a;
                if (((B7.d) eVar.f940a.getValue()) != null) {
                    N8.d metricImpressionLogger = this.f39688c.getF26924a();
                    int i10 = AlbumPageFragment.f39671k;
                    AlbumPageFragment albumPageFragment = this.f39687b;
                    albumPageFragment.t1(metricImpressionLogger, albumPageFragment.y1().getData(), interfaceC6988n2, 0);
                    O0.i.a aVar = O0.i.a.f14365a;
                    F f10 = this.f39689d;
                    O0.i iVarJ = O0.j(aVar, 0.0f, f10.f77441h.f77446a, 0.0f, 0.0f, 13);
                    interfaceC6988n2.P(-229553379);
                    C5525w c5525w = this.f39693h;
                    H0.h hVarC = this.f39690e ? H0.i.c(-1000533478, true, new com.apple.android.music.collection2.fragment.o(c5525w, this.f39694j), interfaceC6988n2) : null;
                    interfaceC6988n2.J();
                    C2141o c2141o = this.f39691f.f76116a;
                    H0.h hVar = this.f39696x;
                    B7.c cVar = this.f39695k;
                    E.a(iVarJ, f10, this.f39690e, H0.i.c(706643109, true, new com.apple.android.music.collection2.fragment.p(f10, cVar, this.l, hVar), interfaceC6988n2), H0.i.c(452091542, true, new q(f10, cVar, c5525w, this.f39697y), interfaceC6988n2), H0.i.c(-82479912, true, new r(eVar, this.f39687b, this.f39683H, c5525w, this.f39684L, f10, this.f39685M), interfaceC6988n2), hVarC, this.f39692g, c2141o, interfaceC6988n2, 224256);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1875d f39698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F f39699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ A7.a.C0004a f39700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AlbumPageFragment f39701d;

        public c(C1875d c1875d, F f10, A7.a.C0004a c0004a, AlbumPageFragment albumPageFragment) {
            this.f39698a = c1875d;
            this.f39699b = f10;
            this.f39700c = c0004a;
            this.f39701d = albumPageFragment;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                m7.d.a aVar = this.f39698a.f16994d;
                long jC = F3.m.c(aVar.f65136b);
                X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2);
                O0.i iVarV = C2062f1.v(C2062f1.e(O0.i.a.f14365a, 1.0f), null, 3);
                F f10 = this.f39699b;
                float f11 = p417u7.e.f76494b;
                float f12 = p417u7.e.f76495c;
                float f13 = f10.f77438e;
                O0.i iVarI = O0.i(iVarV, f13, f11, f13, f12);
                interfaceC6988n2.P(928520298);
                A7.a.C0004a c0004a = this.f39700c;
                H0.h hVarC = c0004a.f349c ? H0.i.c(1653308175, true, new s(aVar), interfaceC6988n2) : null;
                interfaceC6988n2.J();
                ArrayList arrayList = c0004a.f352f;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = null;
                }
                interfaceC6988n2.P(928531370);
                H0.h hVarC2 = arrayList == null ? null : H0.i.c(-1009857411, true, new t(arrayList, aVar, this.f39701d), interfaceC6988n2);
                interfaceC6988n2.J();
                String str = c0004a.f350d;
                if (str == null || str.length() <= 0) {
                    str = null;
                }
                interfaceC6988n2.P(928564238);
                H0.h hVarC3 = str == null ? null : H0.i.c(121728811, true, new u(str, jC, xD), interfaceC6988n2);
                interfaceC6988n2.J();
                String str2 = c0004a.f351e;
                if (str2 == null || str2.length() <= 0) {
                    str2 = null;
                }
                interfaceC6988n2.P(928573290);
                H0.h hVarC4 = str2 != null ? H0.i.c(-467205716, true, new v(str2, jC, xD), interfaceC6988n2) : null;
                interfaceC6988n2.J();
                p417u7.d.a(iVarI, this.f39700c, hVarC, hVarC2, hVarC3, hVarC4, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f39702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1875d f39703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AlbumPageFragment f39704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.q f39705d;

        public d(String str, C1875d c1875d, AlbumPageFragment albumPageFragment, N8.q qVar) {
            this.f39702a = str;
            this.f39703b = c1875d;
            this.f39704c = albumPageFragment;
            this.f39705d = qVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarE = C2062f1.e(O0.g(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 10), 1.0f);
                interfaceC6988n2.P(1834471286);
                long j10 = C2558y.f23307e;
                E1 e10 = Rb.n.f17009d;
                long j11 = ((p036bc.a) interfaceC6988n2.y(e10)).f35623J;
                long j12 = ((p036bc.a) interfaceC6988n2.y(e10)).f35639Z;
                interfaceC6988n2.J();
                C1875d c1875d = this.f39703b;
                long jC = F3.m.c(c1875d.f16993c.f65124a);
                if (c1875d.f16991a) {
                    j10 = C2558y.f23304b;
                }
                C2199g4 c2199g4 = new C2199g4(j10, jC, j12);
                interfaceC6988n2.P(2062361343);
                final AlbumPageFragment albumPageFragment = this.f39704c;
                boolean zC = interfaceC6988n2.C(albumPageFragment);
                final N8.q qVar = this.f39705d;
                boolean zC2 = zC | interfaceC6988n2.C(qVar);
                Object objA = interfaceC6988n2.A();
                if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.a() { // from class: com.apple.android.music.collection2.fragment.w
                        @Override // p308oi.a
                        public final Object invoke() {
                            int i10 = AlbumPageFragment.f39671k;
                            albumPageFragment.y1().onUpsellBannerClick();
                            com.apple.android.music.metrics.c.h(qVar, ClickEvent.ClickTargetType.headerItem, ClickEvent.ClickActionType.NAVIGATE, "FUSE.UpsellBanner.Subscribe", null, null, null, null, null, null, 1008);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2185e4.a(iVarE, this.f39702a, c2199g4, (p308oi.a) objA, interfaceC6988n2, 0, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f39706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Integer f39707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F f39708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f39709d;

        public e(String str, Integer num, F f10, InterfaceC7000t0 interfaceC7000t0) {
            this.f39706a = str;
            this.f39707b = num;
            this.f39708c = f10;
            this.f39709d = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                X x10 = this.f39708c.f77435b;
                int i10 = AlbumPageFragment.f39671k;
                N.c(null, this.f39706a, this.f39707b, x10, (p308oi.l) this.f39709d.getValue(), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C7015c f39710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F f39711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B7.c f39712c;

        public f(C7015c c7015c, F f10, B7.c cVar) {
            this.f39710a = c7015c;
            this.f39711b = f10;
            this.f39712c = cVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                com.apple.android.music.collection2.fragment.c cVar = this.f39712c.f928b;
                E.b(null, this.f39710a, this.f39711b, cVar, interfaceC6988n2, 27648);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$1$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N8.q f39714b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(N8.q qVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f39714b = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new g(this.f39714b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = AlbumPageFragment.f39671k;
            if (AlbumPageFragment.this.y1().shouldLogPageEvent()) {
                com.apple.android.music.metrics.c.i(this.f39714b, null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$2$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p258m7.f f39716b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p258m7.f fVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f39716b = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new h(this.f39716b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = AlbumPageFragment.f39671k;
            AlbumPageFragment.this.getFloatingElementsViewModel().propagate(this.f39716b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$3$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39718b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f39718b = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new i(this.f39718b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = AlbumPageFragment.f39671k;
            AlbumPageFragment.this.y1().onTabletChanged(this.f39718b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f39719H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f39720L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C5525w f39722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1875d f39723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EnumC6282a f39724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f39726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f39727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p220k7.g f39728h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f39729j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ N8.q f39730k;
        public final /* synthetic */ B7.e l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ p397t7.e f39731x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ L f39732y;

        public j(C5525w c5525w, C1875d c1875d, EnumC6282a enumC6282a, boolean z10, String str, p308oi.a aVar, p220k7.g gVar, p308oi.a aVar2, N8.q qVar, B7.e eVar, p397t7.e eVar2, L l, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
            this.f39722b = c5525w;
            this.f39723c = c1875d;
            this.f39724d = enumC6282a;
            this.f39725e = z10;
            this.f39726f = str;
            this.f39727g = aVar;
            this.f39728h = gVar;
            this.f39729j = aVar2;
            this.f39730k = qVar;
            this.l = eVar;
            this.f39731x = eVar2;
            this.f39732y = l;
            this.f39719H = interfaceC7000t0;
            this.f39720L = interfaceC7000t1;
        }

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
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            p220k7.g gVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                O0.i iVarD = C2062f1.d(aVar, 1.0f);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                int i10 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = AlbumPageFragment.this;
                C5525w c5525w = this.f39722b;
                albumPageFragment.x1(c5525w, this.f39723c, interfaceC6988n2, 6);
                O0.i iVarD2 = C2062f1.d(aVar, 1.0f);
                interfaceC6988n2.P(-525477236);
                p220k7.g gVar2 = this.f39728h;
                boolean zO = interfaceC6988n2.O(gVar2);
                Object objA = interfaceC6988n2.A();
                Object obj = InterfaceC6988n.a.f86081a;
                if (zO || objA == obj) {
                    objA = new x(1, gVar2, p220k7.g.class, "onButtonPlaced", "onButtonPlaced(Landroidx/compose/ui/geometry/Rect;)V", 0);
                    gVar = gVar2;
                    interfaceC6988n2.t(objA);
                } else {
                    gVar = gVar2;
                }
                interfaceC6988n2.J();
                p308oi.l lVar = (p308oi.l) ((p445vi.g) objA);
                interfaceC6988n2.P(-242789315);
                Context context = (Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b);
                Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
                interfaceC6988n2.P(2137253813);
                boolean zO2 = interfaceC6988n2.O(resources);
                boolean z10 = this.f39725e;
                boolean zC = zO2 | interfaceC6988n2.c(z10);
                Object obj2 = this.f39726f;
                boolean zO3 = zC | interfaceC6988n2.O(obj2);
                Object objA2 = interfaceC6988n2.A();
                if (zO3 || objA2 == obj) {
                    if (z10) {
                        p064ci.b bVarI = Bd.c.i();
                        if (obj2 != null) {
                            String string = resources.getString(R.string.open_in_apple_classical);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                            bVarI.add(new C.d(string, R.drawable.ic_navbar_classical, null, new g1(lVar, 4), new P1(albumPageFragment, context, obj2, 1), 4));
                        }
                        String string2 = resources.getString(R.string.share);
                        kotlin.jvm.internal.l.f(string2, "getString(...)");
                        bVarI.add(new C.d(string2, R.drawable.ic_actionsheet_share, null, null, this.f39727g, 12));
                        objA2 = Bd.c.d(bVarI);
                    } else {
                        objA2 = null;
                        iVarD2 = iVarD2;
                    }
                    interfaceC6988n2.t(objA2);
                } else {
                    iVarD2 = iVarD2;
                }
                List list = (List) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.J();
                C6286e.a(iVarD2, this.f39724d, list, z10 ? this.f39729j : null, H0.i.c(353711900, true, new y(z10, albumPageFragment, this.l, this.f39731x, this.f39732y, c5525w, this.f39719H, this.f39720L), interfaceC6988n2), interfaceC6988n2, 1572870);
                interfaceC6988n2.P(-525407933);
                if (obj2 != null) {
                    N8.q qVar = this.f39730k;
                    p423ue.a.b(qVar.getF26924a(), interfaceC6988n2, 0);
                    N8.d metricImpressionLogger = qVar.getF26924a();
                    interfaceC6988n2.P(-525393590);
                    boolean zC2 = interfaceC6988n2.C(albumPageFragment);
                    Object objA3 = interfaceC6988n2.A();
                    if (zC2 || objA3 == obj) {
                        Object zVar = new z(0, albumPageFragment, AlbumPageFragment.class, "onClassicalTooltipDismissed", "onClassicalTooltipDismissed()V", 0);
                        interfaceC6988n2.t(zVar);
                        objA3 = zVar;
                    }
                    interfaceC6988n2.J();
                    p220k7.b.a(gVar, c5525w, metricImpressionLogger, (p308oi.a) ((p445vi.g) objA3), null, interfaceC6988n2, BR.showDescription);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f39734b;

        static {
            int[] iArr = new int[com.apple.android.music.collection.mediaapi.viewmodel.h.values().length];
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.CONTENT_NOT_AVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f39733a = iArr;
            int[] iArr2 = new int[EnumC3347a.values().length];
            try {
                iArr2[EnumC3347a.DOWNLOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC3347a.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC3347a.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC3347a.ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC3347a.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            f39734b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l {
        public l() {
        }

        public final void onEventMainThread(DownloadServiceProgressAvailableEvent event) throws Throwable {
            kotlin.jvm.internal.l.g(event, "event");
            int i10 = AlbumPageFragment.f39671k;
            AlbumPageFragment.this.y1().reRegisterDownloadListener(event.a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public m() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AlbumPageFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m f39737a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(m mVar) {
            super(0);
            this.f39737a = mVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f39737a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f39738a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(p020ai.k kVar) {
            super(0);
            this.f39738a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f39738a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f39739a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(p020ai.k kVar) {
            super(0);
            this.f39739a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f39739a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public AlbumPageFragment() {
        C3063a c3063a = new C3063a(this, 1);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new n(new m()));
        this.f39672a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(AlbumViewModel.class), new o(kVarA), new p(kVarA), c3063a);
        this.f39673b = p020ai.l.b(new h0(this, 5));
        this.f39674c = new E7.i();
        this.f39675d = new C1067a<>(new Q9.f(this, 3), new J(this, 1), new O4.z(this, 4));
        this.f39676e = new p357r7.e();
        this.f39679h = C4.f.h(null);
        this.f39680j = new l();
    }

    public final void A1(H h3, View view, Album album) {
        int iIntValue;
        MediaEntity itemAtPos;
        int i10 = 0;
        if (h3 instanceof H.d) {
            Integer numTrackPositionOf = y1().trackPositionOf(((H.d) h3).f84927a);
            if (numTrackPositionOf == null || (itemAtPos = y1().getItemAtPos((iIntValue = numTrackPositionOf.intValue()))) == null) {
                return;
            }
            itemAtPos.getTitle();
            if (view == null || album == null) {
                return;
            }
            z1().L0(album, itemAtPos, view, iIntValue, getArguments());
            return;
        }
        if (!(h3 instanceof H.b)) {
            if (h3 instanceof H.e) {
                B1(((H.e) h3).f84928a, view, album);
                return;
            }
            if (h3 instanceof H.a) {
                B1(((H.a) h3).f84924a, view, album);
                return;
            }
            if (!(h3 instanceof H.c)) {
                throw new p020ai.n();
            }
            Bundle arguments = getArguments();
            if (arguments == null) {
                return;
            }
            arguments.remove("intent_key_filter_by_entity");
            arguments.putInt("launchMode", 0);
            arguments.putBoolean("intent_key_library_downloaded_music", false);
            y1().withArguments(arguments);
            y1().reloadData();
            return;
        }
        List<D7.s> list = ((H.b) h3).f84925a;
        if (album == null || y1().isAddMusicMode().getValue().booleanValue()) {
            return;
        }
        List<MediaEntity> listTracksOfGroup = y1().tracksOfGroup(list);
        MediaEntity mediaEntity = (MediaEntity) p042bi.v.d0(listTracksOfGroup);
        String id2 = mediaEntity != null ? mediaEntity.getId() : null;
        if (mediaEntity == null || id2 == null) {
            Objects.toString(p042bi.v.d0(list));
            return;
        }
        listTracksOfGroup.size();
        album.getTitle();
        p297o7.E eZ1 = z1();
        Bundle arguments2 = getArguments();
        boolean z10 = y1().getLaunchMode() == 1;
        eZ1.getClass();
        CollectionItemView collectionItemView = album.toCollectionItemView(arguments2);
        if (collectionItemView == null) {
            return;
        }
        if (arguments2 == null) {
            arguments2 = Bundle.EMPTY;
        }
        Bundle bundle = new Bundle(arguments2);
        bundle.putString("adamId", collectionItemView.getId());
        bundle.putString(MediaEntity.KEY_COLLECTION_ID, album.getId());
        bundle.putLong("medialibrary_pid", z10 ? collectionItemView.getPersistentId() : 0L);
        bundle.toString();
        p318p7.a aVar = new p318p7.a((MediaEntity[]) listTracksOfGroup.toArray(new MediaEntity[0]), bundle, album);
        BaseActivity baseActivityK = eZ1.K();
        kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
        L0 l10 = L0.f45981a;
        if (aVar.getItemCount() == 0) {
            collectionItemView.getTitle();
            return;
        }
        bundle.getLong("medialibrary_pid", 0L);
        collectionItemView.getTitle();
        CollectionItemView itemAtIndex = aVar.getItemAtIndex(0);
        L0.y(aVar, itemAtIndex, false, true, baseActivityK, collectionItemView.getRecommendationId(), null, new Pair[0], new K0(baseActivityK, itemAtIndex, collectionItemView, i10), 64);
    }

    public final void B1(D7.s sVar, View view, Album album) {
        Integer numTrackPositionOf = y1().trackPositionOf(sVar);
        if (numTrackPositionOf != null) {
            int iIntValue = numTrackPositionOf.intValue();
            MediaEntity itemAtPos = y1().getItemAtPos(iIntValue);
            if (view == null || album == null || itemAtPos == null) {
                return;
            }
            z1().M0(album, itemAtPos, view, iIntValue, getArguments());
        }
    }

    public final void C1(CollectionItemView collectionItemView) {
        if (isAdded()) {
            String string = getString(R.string.share_album);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            Context context = getContext();
            if (context != null) {
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                HashMap map = new HashMap();
                map.put("kind", com.apple.android.music.metrics.b.q(collectionItemView));
                com.apple.android.music.metrics.b.t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, collectionItemView.getId(), null, null, map);
            }
            U u9 = new U();
            Bundle bundle = new Bundle();
            bundle.putSerializable("BUNDLE_KEY_ITEM", collectionItemView);
            bundle.putString("BUNDLE_KEY_TITLE", string);
            u9.setArguments(bundle);
            u9.show(requireActivity().M(), "ShareSheet");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        p258m7.f fVar;
        interfaceC6988n.P(2025088483);
        N8.q qVar = (N8.q) interfaceC6988n.y(Rb.n.f17014i);
        B7.e headerState = y1().getHeaderState();
        p258m7.f scheme = (p258m7.f) headerState.f943d.getValue();
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(y1().getFooterData(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(y1().getSortedViews(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(y1().getResult(), interfaceC6988n);
        interfaceC6988n.P(1579767428);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = C4.f.g(new C3046u0(interfaceC7000t0G, 1), C6955a1.f85997a);
            interfaceC6988n.t(objA);
        }
        D1 d10 = (D1) objA;
        interfaceC6988n.J();
        Album album = (Album) d10.getValue();
        String id2 = album != null ? album.getId() : null;
        boolean z10 = !(id2 == null || id2.length() == 0);
        Boolean boolValueOf = Boolean.valueOf(z10);
        interfaceC6988n.P(1579773217);
        boolean zC = interfaceC6988n.C(this) | interfaceC6988n.C(qVar);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new g(qVar, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(boolValueOf, (p308oi.p) objA2, interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j((Album) d10.getValue(), interfaceC6988n);
        L lazyListState = O.a(0, interfaceC6988n, 3);
        interfaceC6988n.P(1579782177);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == obj) {
            objA3 = new Xa.a(this, 1, interfaceC7000t0J);
            interfaceC6988n.t(objA3);
        }
        p308oi.a aVar = (p308oi.a) objA3;
        Object objC = A.b.c(interfaceC6988n, 1579784643);
        if (objC == obj) {
            objC = new G2(this, 1, interfaceC7000t0J);
            interfaceC6988n.t(objC);
        }
        p308oi.a aVar2 = (p308oi.a) objC;
        interfaceC6988n.J();
        kotlin.jvm.internal.l.g(scheme, "scheme");
        interfaceC6988n.P(261086134);
        boolean zO = ExtensionsKt.o();
        interfaceC6988n.P(-1920667962);
        boolean zC2 = interfaceC6988n.c(zO) | interfaceC6988n.O(scheme);
        Object objA4 = interfaceC6988n.A();
        if (zC2 || objA4 == obj) {
            boolean zD = scheme.d();
            long jC = F3.m.c(scheme.b());
            p258m7.d dVarA = scheme.a();
            m7.d.a aVarC = scheme.c();
            long jC2 = F3.m.c(scheme.f65150j);
            p258m7.d dVarA2 = scheme.a();
            m7.d.a aVarC2 = scheme.c();
            long jC3 = F3.m.c(dVarA2.f65124a);
            int i11 = aVarC2.f65136b;
            long jC4 = F3.m.c(i11);
            long jC5 = F3.m.c(i11);
            int i12 = aVarC2.f65137c;
            long jC6 = F3.m.c(i12);
            fVar = scheme;
            long jC7 = F3.m.c(i12);
            objA4 = new C1875d(zD, jC, dVarA, aVarC, jC2, new C2332z5(new p036bc.s(jC3, jC6), new p036bc.s(jC4, jC6), new p036bc.s(jC5, jC7), new p036bc.s(jC4, jC6), new p036bc.s(jC5, jC7), new p036bc.s(jC5, jC7), new p036bc.s(F3.m.c(i11), jC6), new p036bc.y(F3.m.c(fVar.b()), F3.m.c(aVarC2.f65138d), F3.m.c(aVarC2.f65139e)), F3.m.c(aVarC2.f65144j), F3.m.c(dVarA2.f65131h)));
            interfaceC6988n.t(objA4);
        } else {
            fVar = scheme;
        }
        C1875d c1875d = (C1875d) objA4;
        interfaceC6988n.J();
        interfaceC6988n.J();
        C5525w c5525wM = Gj.f.m(interfaceC6988n);
        interfaceC6988n.P(1579791319);
        p258m7.f fVar2 = fVar;
        boolean zC3 = interfaceC6988n.C(this) | interfaceC6988n.O(fVar2);
        Object objA5 = interfaceC6988n.A();
        if (zC3 || objA5 == obj) {
            objA5 = new h(fVar2, null);
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        V.g(fVar2, (p308oi.p) objA5, interfaceC6988n);
        boolean zBooleanValue = ((Boolean) headerState.f941b.getValue()).booleanValue();
        kotlin.jvm.internal.l.g(lazyListState, "lazyListState");
        interfaceC6988n.P(-2094839320);
        interfaceC6988n.P(228179747);
        boolean zO2 = interfaceC6988n.O(lazyListState) | interfaceC6988n.c(zBooleanValue);
        Object objA6 = interfaceC6988n.A();
        if (zO2 || objA6 == obj) {
            objA6 = new p397t7.e(lazyListState, zBooleanValue);
            interfaceC6988n.t(objA6);
        }
        p397t7.e eVar = (p397t7.e) objA6;
        interfaceC6988n.J();
        interfaceC6988n.J();
        boolean zA = I.a(interfaceC6988n);
        Boolean boolValueOf2 = Boolean.valueOf(zA);
        interfaceC6988n.P(1579800463);
        boolean zC4 = interfaceC6988n.C(this) | interfaceC6988n.c(zA);
        Object objA7 = interfaceC6988n.A();
        if (zC4 || objA7 == obj) {
            objA7 = new i(zA, null);
            interfaceC6988n.t(objA7);
        }
        interfaceC6988n.J();
        V.g(boolValueOf2, (p308oi.p) objA7, interfaceC6988n);
        EnumC6282a appBarLayoutStyle = (!zBooleanValue || zA) ? y1().getAppBarLayoutStyle() : EnumC6282a.Overlay;
        Object obj2 = (Album) d10.getValue();
        interfaceC6988n.P(1579809068);
        boolean zO3 = interfaceC6988n.O(obj2);
        Object objA8 = interfaceC6988n.A();
        if (zO3 || objA8 == obj) {
            objA8 = y1().getClassicalHelper().c((Album) d10.getValue());
            interfaceC6988n.t(objA8);
        }
        String str = (String) objA8;
        interfaceC6988n.J();
        interfaceC6988n.P(1579814054);
        boolean zC5 = interfaceC6988n.C(this);
        Object objA9 = interfaceC6988n.A();
        if (zC5 || objA9 == obj) {
            objA9 = new Ck.d0(this, 4);
            interfaceC6988n.t(objA9);
        }
        p308oi.a isOwed = (p308oi.a) objA9;
        interfaceC6988n.J();
        kotlin.jvm.internal.l.g(isOwed, "isOwed");
        interfaceC6988n.P(-770408001);
        interfaceC6988n.P(-2017830225);
        Object objA10 = interfaceC6988n.A();
        if (objA10 == obj) {
            objA10 = new p220k7.g(((Boolean) isOwed.invoke()).booleanValue());
            interfaceC6988n.t(objA10);
        }
        interfaceC6988n.J();
        interfaceC6988n.J();
        p506z0.F.b(new P0[]{Rb.n.l.b(c1875d), Rb.n.f17013h.b(this.f39676e), Rb.n.f17018n.b(eVar.f76117b)}, H0.i.c(-1422796509, true, new j(c5525wM, c1875d, appBarLayoutStyle, z10, str, aVar, (p220k7.g) objA10, aVar2, qVar, headerState, eVar, lazyListState, interfaceC7000t0C, interfaceC7000t0C2), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f39676e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getInt("launchMode") == 1) {
            return "LibraryAlbum";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            return arguments2.getString("adamId");
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Album";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y1().withArguments(getArguments());
        y1().setAddMusicMode(isAddMusicMode());
        y1().startLibraryStateMachine();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        Jh.b bVar = this.f39677f;
        if (bVar != null) {
            Eh.b.a(bVar);
        }
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        C1067a<Album> c1067a = this.f39675d;
        c1067a.getClass();
        p182ia.a.f(c1067a);
        p248lh.b bVarB = p248lh.b.b();
        l lVar = this.f39680j;
        if (bVarB.e(lVar)) {
            p248lh.b.b().l(lVar);
        }
        AlertDialog alertDialog = this.f39678g;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.f39678g = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNetworkConnectionStateChangeEvent() {
        super.onNetworkConnectionStateChangeEvent();
        y1().onNetworkConnectionChanged();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        y1().onNetworkConnectionChanged();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        if (e10.b() && e10.c() && isAdded()) {
            y1().clearUpsellBanner();
            y1().reloadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        C1067a<Album> c1067a = this.f39675d;
        c1067a.getClass();
        p182ia.a.a(c1067a);
        p248lh.b bVarB = p248lh.b.b();
        l lVar = this.f39680j;
        if (!bVarB.e(lVar)) {
            p248lh.b.b().j(0, lVar, true);
        }
        y1().getErrorLiveData().observe(getViewLifecycleOwner(), new AlbumPageFragment$sam$androidx_lifecycle_Observer$0(new M0.s(this, 6)));
        y1().getResult().observe(getViewLifecycleOwner(), new AlbumPageFragment$sam$androidx_lifecycle_Observer$0(new Y9.i(this, 4)));
    }

    public final void t1(final N8.d dVar, final Album album, InterfaceC6988n interfaceC6988n, final int i10) {
        String id2;
        C6994q c6994qI = interfaceC6988n.i(1060382547);
        int i11 = (c6994qI.C(dVar) ? 4 : 2) | i10 | (c6994qI.C(album) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (album == null || (id2 = album.getId()) == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new com.apple.android.music.collection2.fragment.e(this, dVar, album, i10, 0);
                    return;
                }
                return;
            }
            c6994qI.P(-257159071);
            boolean zC = c6994qI.C(album);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new M(album, 4);
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(-257156508);
            boolean zO = c6994qI.O(id2) | c6994qI.C(album) | c6994qI.C(dVar);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new C2275r4(id2, album, dVar, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            G.b.b(dVar, id2, null, aVar, (p308oi.a) objA2, null, c6994qI, (i11 & 14) | BR.showDescription, 32);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p(dVar, album, i10) { // from class: com.apple.android.music.collection2.fragment.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ N8.d f39765b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Album f39766c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i12 = AlbumPageFragment.f39671k;
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    N8.d dVar2 = this.f39765b;
                    Album album2 = this.f39766c;
                    this.f39764a.t1(dVar2, album2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void u1(p397t7.e eVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-276669955);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(eVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Boolean bool = (Boolean) eVar.f76118c.getValue();
            bool.booleanValue();
            c6994qI.P(1889830451);
            boolean zC = ((i11 & 14) == 4) | c6994qI.C(this);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(eVar, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(bool, (p308oi.p) objA, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.collection2.fragment.g(i10, 0, this, eVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v1(final L l10, final T0 t9, final H0.h hVar, final H0.h hVar2, final p308oi.p pVar, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z10;
        p397t7.i iVar;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1484765224);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(l10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(t9) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(pVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(lVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(this) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            C1875d c1875dB = C1874c.b(c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(y1().getTrackStates(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(y1().getNowPlaying(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(y1().getQueueCapabilityState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c((x0) p202ja.L0.f60520o.getValue(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C5 = p333q3.b.c(y1().isAddMusicMode(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(y1().getSelectedTrackIds(), p042bi.z.f36260a, c6994qI, 48);
            D7.q qVar = new D7.q(interfaceC7000t0C2, interfaceC7000t0C3);
            D7.r rVar = new D7.r(interfaceC7000t0C5, interfaceC7000t0F);
            c6994qI.P(1074504158);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Gj.l(this, 3);
                c6994qI.t(objA);
            }
            p308oi.l lVar2 = (p308oi.l) objA;
            Object objD = J3.C.d(1074511825, c6994qI, false);
            if (objD == c0912a) {
                objD = new Z(this);
                c6994qI.t(objD);
            }
            p308oi.p pVar2 = (p308oi.p) objD;
            Object objD2 = J3.C.d(1074516975, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = new com.apple.android.music.collection2.fragment.i(this);
                c6994qI.t(objD2);
            }
            p308oi.p pVar3 = (p308oi.p) objD2;
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0C6 = p333q3.b.c(y1().isPageSettled(), c6994qI);
            Object[] objArr = new Object[0];
            c6994qI.P(1074524175);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new Y9.e(1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA2, c6994qI, 48);
            String highlightedTrackId = y1().getHighlightedTrackId();
            String str = (highlightedTrackId == null || ((Boolean) interfaceC7000t0.getValue()).booleanValue()) ? null : highlightedTrackId;
            c6994qI.P(1074528392);
            if (str == null) {
                z10 = false;
                iVar = null;
            } else {
                C2298v.f20504a.getClass();
                T0 t0G = C2298v.g(true, c6994qI, 54, 0);
                boolean zBooleanValue = ((Boolean) interfaceC7000t0C6.getValue()).booleanValue();
                c6994qI.P(-1874767569);
                boolean zO = c6994qI.O(interfaceC7000t0);
                Object objA3 = c6994qI.A();
                if (zO || objA3 == c0912a) {
                    objA3 = new C2141o(interfaceC7000t0, 5);
                    c6994qI.t(objA3);
                }
                p308oi.a aVar = (p308oi.a) objA3;
                c6994qI.Y(false);
                c6994qI.P(-1874765809);
                boolean zO2 = c6994qI.O(interfaceC7000t0);
                Object objA4 = c6994qI.A();
                if (zO2 || objA4 == c0912a) {
                    objA4 = new C2142p(interfaceC7000t0, 2);
                    c6994qI.t(objA4);
                }
                z10 = false;
                c6994qI.Y(false);
                iVar = new p397t7.i(str, t0G.f18671c, zBooleanValue, aVar, (p308oi.a) objA4);
            }
            c6994qI.Y(z10);
            InterfaceC7000t0 interfaceC7000t0C7 = p333q3.b.c(y1().getShowCompleteAlbumRowVisible(), c6994qI);
            InterfaceC1832g<W<D7.p>> trackListFlow = y1().getTrackListFlow();
            boolean zBooleanValue2 = ((Boolean) interfaceC7000t0C4.getValue()).booleanValue();
            c6994qI.P(1074569404);
            H0.h hVarC = ((Boolean) interfaceC7000t0C7.getValue()).booleanValue() ? H0.i.c(1579959190, true, new com.apple.android.music.collection2.fragment.n(c1875dB, this), c6994qI) : null;
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6918o.b(null, t9, l10, trackListFlow, interfaceC7000t0C, qVar, rVar, zBooleanValue2, iVar, lVar2, pVar2, pVar3, hVar, hVar2, pVar, lVar, hVarC, c6994q, (i11 & 112) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT | ((i11 << 6) & 896), (i11 & 896) | 54 | (i11 & 7168) | (57344 & i11) | (i11 & 458752));
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.collection2.fragment.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    int i12 = AlbumPageFragment.f39671k;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f39776a.v1(l10, t9, hVar, hVar2, pVar, lVar, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(final B7.e eVar, A7.a.C0004a c0004a, List<C7.a> list, final p397t7.e eVar2, final L l10, final float f10, final C5525w c5525w, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        F f11;
        boolean z10;
        int i12;
        String subtitle;
        String title;
        String strR;
        C7015c c7015cB;
        boolean z11;
        H0.h hVarC;
        int i13;
        H0.h hVarC2;
        B7.d dVar;
        Object[] objArr;
        T0 t0E;
        C6994q c6994q;
        C6994q c6994q2;
        A7.a.C0004a c0004a2;
        InterfaceC6988n.a.C0912a c0912a;
        boolean z12;
        List<C7.a> list2;
        C6994q c6994qI = interfaceC6988n.i(-454489196);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(eVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(c0004a) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(list) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(eVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(l10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c6994qI.d(f10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c6994qI.O(c5525w) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c6994qI.C(this) ? 8388608 : 4194304;
        }
        int i14 = i11;
        if ((i14 & 4793491) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            c0004a2 = c0004a;
            list2 = list;
            c6994q2 = c6994qI;
        } else {
            N8.q qVar = (N8.q) c6994qI.y(Rb.n.f17014i);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            C1875d c1875dB = C1874c.b(c6994qI);
            boolean zBooleanValue = ((Boolean) eVar.f941b.getValue()).booleanValue();
            boolean zA = I.a(c6994qI);
            if (zA) {
                c6994qI.P(1696990751);
                c6994qI.P(338904080);
                float f12 = BR.hideDescription;
                E1 e10 = Rb.n.f17010e;
                float f13 = 0;
                float f14 = 14;
                F f15 = new F(p435v7.G.Wide, X.a(((p036bc.g) c6994qI.y(e10)).f35719x.d(c6994qI), 0L, 0L, null, null, 0L, null, 5, 0L, null, null, 0, 16744447), O0.c.a.f14350m, C2057e.f18731a, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 46, f12, new p435v7.H(16, f13, f13, 4, f13, 27), new p435v7.J(X.a(((p036bc.g) c6994qI.y(e10)).f35703f.d(c6994qI), 0L, 0L, null, null, 0L, null, 5, 0L, null, null, 0, 16744447)), new p435v7.I(((p036bc.g) c6994qI.y(e10)).f35700c, ((p036bc.g) c6994qI.y(e10)).f35702e, 5), new p435v7.s(32, BR.negativeOptionDrawable, f14), new p435v7.t(f14, 12), new p435v7.u(1, f13));
                c6994qI.Y(false);
                c6994qI.Y(false);
                f11 = f15;
            } else {
                c6994qI.P(1697055324);
                c6994qI.P(-808310756);
                p435v7.G g10 = p435v7.G.Compact;
                O0.e.a aVar = O0.c.a.f14351n;
                C2057e.c cVar = C2057e.f18735e;
                float f16 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
                float f17 = 0;
                E1 e11 = Rb.n.f17010e;
                float f18 = 14;
                F f19 = new F(g10, ((p036bc.g) c6994qI.y(e11)).f35690C.d(c6994qI), aVar, cVar, f16, f17, f17, new p435v7.H(f18, 22, 3, 5, 15, 32), new p435v7.J(X.a(((p036bc.g) c6994qI.y(e11)).f35703f.d(c6994qI), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, 0, 16744447)), new p435v7.I(((p036bc.g) c6994qI.y(e11)).f35705h, ((p036bc.g) c6994qI.y(e11)).l, 3), new p435v7.s(68, BR.negativeOptionDrawable, f18), new p435v7.t(f18, 12), new p435v7.u(1, 16));
                c6994qI.Y(false);
                c6994qI.Y(false);
                f11 = f19;
            }
            InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(y1().getUpsellBannerTitle(), c6994qI);
            String str = (String) interfaceC7000t0C.getValue();
            boolean z13 = (str == null || str.length() == 0 || zBooleanValue) ? false : true;
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(y1().getActionButtonState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(y1().getContainerState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(qVar, c6994qI);
            c6994qI.P(2132972757);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (objA == c0912a2) {
                z10 = false;
                objA = new C3350b(this, 0 == true ? 1 : 0, interfaceC7000t0J);
                c6994qI.t(objA);
            } else {
                z10 = false;
            }
            p308oi.a aVar2 = (p308oi.a) objA;
            Object objD = J3.C.d(2132975608, c6994qI, z10);
            if (objD == c0912a2) {
                i12 = 2;
                objD = new C0977u(this, i12, interfaceC7000t0J);
                c6994qI.t(objD);
            } else {
                i12 = 2;
            }
            p308oi.a aVar3 = (p308oi.a) objD;
            Object objD2 = J3.C.d(2132978278, c6994qI, false);
            if (objD2 == c0912a2) {
                objD2 = new l1(this, i12);
                c6994qI.t(objD2);
            }
            p308oi.a aVar4 = (p308oi.a) objD2;
            c6994qI.Y(false);
            B7.d dVar2 = (B7.d) eVar.f940a.getValue();
            c6994qI.P(2132982592);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a2) {
                objA2 = C4.f.f(new Aa.e(eVar, 4));
                c6994qI.t(objA2);
            }
            D1 d10 = (D1) objA2;
            c6994qI.Y(false);
            boolean z14 = ((B7.i) interfaceC7000t0C3.getValue()).f963e;
            boolean z15 = z13;
            boolean zBooleanValue2 = ((Boolean) d10.getValue()).booleanValue();
            c6994qI.P(2132985450);
            boolean zC = c6994qI.c(z14) | c6994qI.O(dVar2) | c6994qI.c(zBooleanValue2);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a2) {
                objA3 = new B7.f((dVar2 == null || (title = dVar2.getTitle()) == null) ? "" : title, (dVar2 == null || (subtitle = dVar2.getSubtitle()) == null) ? "" : subtitle, ((B7.i) interfaceC7000t0C3.getValue()).f963e, dVar2 != null && dVar2.isExplicit(), ((Boolean) d10.getValue()).booleanValue());
                c6994qI.t(objA3);
            }
            B7.f fVar = (B7.f) objA3;
            int i15 = 0;
            Object objD3 = J3.C.d(2132994365, c6994qI, false);
            if (objD3 == c0912a2) {
                objD3 = new B7.c(new Aa.f(this, 5), new com.apple.android.music.collection2.fragment.c(this, i15, eVar), aVar2, aVar3, aVar4);
                c6994qI.t(objD3);
            }
            B7.c cVar2 = (B7.c) objD3;
            c6994qI.Y(false);
            p308oi.p pVar = null;
            B7.d.a aVar5 = dVar2 instanceof B7.d.a ? (B7.d.a) dVar2 : null;
            if (aVar5 == null || !aVar5.f936e) {
                if ((aVar5 != null ? aVar5.f934c : null) == null || aVar5.f935d == null) {
                    if ((aVar5 != null ? aVar5.f934c : null) != null) {
                        c6994qI.P(2133037357);
                        c6994qI.Y(false);
                        strR = aVar5.f934c;
                    } else {
                        c6994qI.P(1699689487);
                        c6994qI.Y(false);
                        strR = aVar5 != null ? aVar5.f935d : null;
                    }
                } else {
                    c6994qI.P(2133032488);
                    strR = O1.q.r(R.string.collection_page_caption, new Object[]{aVar5.f934c, aVar5.f935d}, c6994qI);
                    c6994qI.Y(false);
                }
            } else {
                strR = I.W.c(c6994qI, 2133028047, R.string.upcoming_album, c6994qI, false);
            }
            Integer audioTraits = dVar2 != null ? dVar2.getAudioTraits() : null;
            c6994qI.P(2133043516);
            boolean zC2 = c6994qI.C(this) | c6994qI.C(context);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a2) {
                objA4 = new Aa.i(this, 4, context);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            H0.h hVarC3 = H0.i.c(284419521, true, new e(strR, audioTraits, f11, C4.f.j((p308oi.l) objA4, c6994qI)), c6994qI);
            String strA = dVar2 != null ? dVar2.a() : null;
            c6994qI.P(2133075848);
            if (strA == null) {
                c7015cB = null;
                z11 = false;
            } else {
                O0.i iVar = E.f77433a;
                c6994qI.P(1582648838);
                c7015cB = p140g8.c.b(strA, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t, c6994qI);
                z11 = false;
                c6994qI.Y(false);
            }
            c6994qI.Y(z11);
            c6994qI.P(2133080352);
            if (c7015cB == null) {
                hVarC = null;
            } else {
                hVarC = H0.i.c(-1425801863, true, new f(c7015cB, f11, cVar2), c6994qI);
                z11 = false;
            }
            c6994qI.Y(z11);
            u1(eVar2, c6994qI, ((i14 >> 9) & 14) | ((i14 >> 18) & 112));
            String str2 = (String) interfaceC7000t0C.getValue();
            if (str2 == null || !z15 || str2.length() <= 0) {
                str2 = null;
            }
            c6994qI.P(2133095673);
            if (str2 == null) {
                hVarC2 = null;
                i13 = 1;
            } else {
                i13 = 1;
                hVarC2 = H0.i.c(2002264830, true, new d(str2, c1875dB, this, qVar), c6994qI);
            }
            c6994qI.Y(false);
            if (list.isEmpty()) {
                c6994qI.P(1702824486);
                C2298v.f20504a.getClass();
                T0 t0D = C2298v.d(0.0f, c6994qI, 48, i13);
                dVar = dVar2;
                t0E = ExtensionsKt.e(t0D, 0.0f, f10, 0.0f, 0.0f, c6994qI, 13);
                c6994q = c6994qI;
                c6994q.Y(false);
                objArr = false;
            } else {
                dVar = dVar2;
                c6994qI.P(1702916835);
                C2298v.f20504a.getClass();
                objArr = false;
                t0E = ExtensionsKt.e(C2298v.g(false, c6994qI, 48, i13), 0.0f, f10, 0.0f, 0.0f, c6994qI, 13);
                c6994q = c6994qI;
                c6994q.Y(false);
            }
            T0 t9 = t0E;
            c6994q2 = c6994q;
            H0.h hVarC4 = H0.i.c(1906144543, true, new b(eVar, this, qVar, f11, zBooleanValue, eVar2, hVarC, c5525w, c1875dB.f16992b, cVar2, fVar, hVarC3, interfaceC7000t0C2, dVar, c1875dB, zA), c6994q2);
            c6994q2.P(2133299260);
            c0004a2 = c0004a;
            if (c0004a2 == null) {
                c0912a = c0912a2;
                z12 = false;
            } else {
                c6994q2.P(-229525041);
                boolean zO = c6994q2.O(c0004a2) | c6994q2.O(c1875dB) | c6994q2.O(f11) | c6994q2.O(context);
                Object objA5 = c6994q2.A();
                if (zO) {
                    c0912a = c0912a2;
                } else {
                    c0912a = c0912a2;
                    if (objA5 == c0912a) {
                    }
                    pVar = (p308oi.p) objA5;
                    z12 = false;
                    c6994q2.Y(false);
                }
                H0.h hVar = new H0.h(363179788, new c(c1875dB, f11, c0004a2, this), true);
                c6994q2.t(hVar);
                objA5 = hVar;
                pVar = (p308oi.p) objA5;
                z12 = false;
                c6994q2.Y(false);
            }
            p308oi.p pVar2 = pVar;
            c6994q2.Y(z12);
            c6994q2.P(2133389179);
            list2 = list;
            boolean zC3 = c6994q2.C(list2) | c6994q2.C(this);
            Object objA6 = c6994q2.A();
            if (zC3 || objA6 == c0912a) {
                objA6 = new V.F(list2, 2, this);
                c6994q2.t(objA6);
            }
            c6994q2.Y(z12);
            v1(l10, t9, hVarC2, hVarC4, pVar2, (p308oi.l) objA6, c6994q2, ((i14 >> 12) & 14) | 3072 | (3670016 & (i14 >> 3)));
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            final A7.a.C0004a c0004a3 = c0004a2;
            final List<C7.a> list3 = list2;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.collection2.fragment.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).intValue();
                    int i16 = AlbumPageFragment.f39671k;
                    this.f39751a.w1(eVar, c0004a3, list3, eVar2, l10, f10, c5525w, interfaceC6988n2, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void x1(C5525w c5525w, C1875d c1875d, InterfaceC6988n interfaceC6988n, int i10) {
        C2086q c2086q = C2086q.f18836a;
        C6994q c6994qI = interfaceC6988n.i(-2022574262);
        if ((((c6994qI.O(c5525w) ? 32 : 16) | i10 | (c6994qI.O(c1875d) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C2076l.a(C1565w.b(Gj.r.c(c2086q.b(), c5525w, p397t7.d.PageBackground), c1875d.f16992b, V0.a0.f23213a), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3349a(this, c5525w, c1875d, i10, 0);
        }
    }

    public final AlbumViewModel y1() {
        return (AlbumViewModel) this.f39672a.getValue();
    }

    public final p297o7.E z1() {
        return (p297o7.E) this.f39673b.getValue();
    }
}
