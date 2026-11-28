package com.apple.android.music.replayinapp;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.C14522o;
import com.apple.android.music.replayinapp.InterfaceC14508b;
import com.apple.android.music.replayinapp.InterfaceC14525r;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p149Gj.C1715f;
import p151H0.C1853i;
import p195J3.C2444A;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p930wa.C24562E0;
import p930wa.C24592X;
import p930wa.InterfaceC24556B0;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14522o {
    /* JADX WARN: Code duplicated, block: B:85:0x0235  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m18817a(final InterfaceC14526s yearSelectorUiState, final InterfaceC14525r tabBarUiState, final InterfaceC14508b mainContentUiState, final MediaEntity mediaEntity, final InterfaceC24556B0 interfaceC24556B0, final C24562E0 shaderBitmapHolder, final InterfaceC21233l onYearSelected, final InterfaceC21233l onTabSelected, final InterfaceC21233l onHeaderClicked, final InterfaceC21238q onLockupClicked, final InterfaceC21238q onLockupLongClicked, final InterfaceC21237p onHighlightReelClicked, final InterfaceC21237p onLockupShareClicked, final InterfaceC21222a onRetryButtonClicked, final InterfaceC21233l onAppBarActionItemClicked, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(yearSelectorUiState, "yearSelectorUiState");
        C19981l.m26525g(tabBarUiState, "tabBarUiState");
        C19981l.m26525g(mainContentUiState, "mainContentUiState");
        C19981l.m26525g(shaderBitmapHolder, "shaderBitmapHolder");
        C19981l.m26525g(onYearSelected, "onYearSelected");
        C19981l.m26525g(onTabSelected, "onTabSelected");
        C19981l.m26525g(onHeaderClicked, "onHeaderClicked");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C19981l.m26525g(onHighlightReelClicked, "onHighlightReelClicked");
        C19981l.m26525g(onLockupShareClicked, "onLockupShareClicked");
        C19981l.m26525g(onRetryButtonClicked, "onRetryButtonClicked");
        C19981l.m26525g(onAppBarActionItemClicked, "onAppBarActionItemClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(626669466);
        int i11 = i10 | (c25613qMo31819i.mo31809O(yearSelectorUiState) ? 4 : 2) | (c25613qMo31819i.mo31809O(tabBarUiState) ? 32 : 16) | (c25613qMo31819i.mo31809O(mainContentUiState) ? 256 : 128) | (c25613qMo31819i.mo31797C(mediaEntity) ? 2048 : 1024);
        boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC24556B0);
        int i12 = C16311C.ROLE_FLAG_EASY_TO_READ;
        int i13 = i11 | (zMo31809O ? 16384 : 8192) | (c25613qMo31819i.mo31797C(shaderBitmapHolder) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onYearSelected) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onTabSelected) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onHeaderClicked) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onLockupClicked) ? 536870912 : 268435456);
        int i14 = (c25613qMo31819i.mo31797C(onLockupLongClicked) ? 4 : 2) | (c25613qMo31819i.mo31797C(onHighlightReelClicked) ? 32 : 16) | (c25613qMo31819i.mo31797C(onLockupShareClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(onRetryButtonClicked) ? 2048 : 1024);
        if (c25613qMo31819i.mo31797C(onAppBarActionItemClicked)) {
            i12 = 16384;
        }
        int i15 = i14 | i12;
        if ((i13 & 306783379) != 306783378 || (i15 & 9363) != 9362 || !c25613qMo31819i.mo31820j()) {
            if (yearSelectorUiState instanceof InterfaceC14526s.b) {
                c25613qMo31819i.mo31810P(-1943071917);
                C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
                c25613qMo31819i.m31917Y(false);
            } else if (yearSelectorUiState instanceof InterfaceC14526s.c) {
                c25613qMo31819i.mo31810P(-1942974546);
                C6045f1.m8397c(null, null, null, c25613qMo31819i, 0, 7);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
            } else {
                c25613q = c25613qMo31819i;
                if (yearSelectorUiState instanceof InterfaceC14526s.a) {
                    c25613q.mo31810P(-1942753578);
                    C6045f1.m8398d(((InterfaceC14526s.a) yearSelectorUiState).f49906a, onRetryButtonClicked, c25613q, (i15 >> 6) & 112, 0);
                    c25613q.m31917Y(false);
                } else {
                    if (!(yearSelectorUiState instanceof InterfaceC14526s.d)) {
                        throw C2444A.m3845a(-1863791221, c25613q, false);
                    }
                    c25613q.mo31810P(-1942373704);
                    InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    int iHashCode = Long.hashCode(c25613q.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613q.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613q);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613q);
                    C20704w c20704wM2927m = C1715f.m2927m(c25613q);
                    c25613q = c25613q;
                    C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(2139576127, true, new C24592X(mediaEntity, tabBarUiState, mainContentUiState, c20704wM2927m, yearSelectorUiState, onYearSelected, interfaceC24556B0, shaderBitmapHolder, onTabSelected, onHeaderClicked, onLockupClicked, onLockupLongClicked, onHighlightReelClicked, onLockupShareClicked, onAppBarActionItemClicked), c25613q), c25613q, 56);
                    c25613q.m31917Y(true);
                    c25613q.m31917Y(false);
                }
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(tabBarUiState, mainContentUiState, mediaEntity, interfaceC24556B0, shaderBitmapHolder, onYearSelected, onTabSelected, onHeaderClicked, onLockupClicked, onLockupLongClicked, onHighlightReelClicked, onLockupShareClicked, onRetryButtonClicked, onAppBarActionItemClicked, i10) { // from class: wa.V

                    /* JADX INFO: renamed from: H */
                    public final /* synthetic */ InterfaceC21222a f83826H;

                    /* JADX INFO: renamed from: L */
                    public final /* synthetic */ InterfaceC21233l f83827L;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ InterfaceC14525r f83829b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ InterfaceC14508b f83830c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ MediaEntity f83831d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC24556B0 f83832e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ C24562E0 f83833f;

                    /* JADX INFO: renamed from: g */
                    public final /* synthetic */ InterfaceC21233l f83834g;

                    /* JADX INFO: renamed from: h */
                    public final /* synthetic */ InterfaceC21233l f83835h;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterfaceC21233l f83836j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ InterfaceC21238q f83837k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ InterfaceC21238q f83838l;

                    /* JADX INFO: renamed from: x */
                    public final /* synthetic */ InterfaceC21237p f83839x;

                    /* JADX INFO: renamed from: y */
                    public final /* synthetic */ InterfaceC21237p f83840y;

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        InterfaceC21222a interfaceC21222a = this.f83826H;
                        InterfaceC21233l interfaceC21233l = this.f83827L;
                        C14522o.m18817a(this.f83828a, this.f83829b, this.f83830c, this.f83831d, this.f83832e, this.f83833f, this.f83834g, this.f83835h, this.f83836j, this.f83837k, this.f83838l, this.f83839x, this.f83840y, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(tabBarUiState, mainContentUiState, mediaEntity, interfaceC24556B0, shaderBitmapHolder, onYearSelected, onTabSelected, onHeaderClicked, onLockupClicked, onLockupLongClicked, onHighlightReelClicked, onLockupShareClicked, onRetryButtonClicked, onAppBarActionItemClicked, i10) { // from class: wa.V

                /* JADX INFO: renamed from: H */
                public final /* synthetic */ InterfaceC21222a f83826H;

                /* JADX INFO: renamed from: L */
                public final /* synthetic */ InterfaceC21233l f83827L;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC14525r f83829b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC14508b f83830c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ MediaEntity f83831d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC24556B0 f83832e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C24562E0 f83833f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21233l f83834g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21233l f83835h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21233l f83836j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21238q f83837k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC21238q f83838l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ InterfaceC21237p f83839x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ InterfaceC21237p f83840y;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f83826H;
                    InterfaceC21233l interfaceC21233l = this.f83827L;
                    C14522o.m18817a(this.f83828a, this.f83829b, this.f83830c, this.f83831d, this.f83832e, this.f83833f, this.f83834g, this.f83835h, this.f83836j, this.f83837k, this.f83838l, this.f83839x, this.f83840y, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
