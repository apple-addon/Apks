package com.apple.android.music.replayinapp;

import J3.A;
import S.C2062f1;
import S.C2076l;
import Sb.C2189f1;
import Sb.E1;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.b;
import com.apple.android.music.replayinapp.r;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p456wa.B0;
import p456wa.E0;
import p456wa.X;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    /* JADX WARN: Code duplicated, block: B:85:0x0235  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void a(final s yearSelectorUiState, final r tabBarUiState, final b mainContentUiState, final MediaEntity mediaEntity, final B0 b10, final E0 shaderBitmapHolder, final p308oi.l onYearSelected, final p308oi.l onTabSelected, final p308oi.l onHeaderClicked, final p308oi.q onLockupClicked, final p308oi.q onLockupLongClicked, final p308oi.p onHighlightReelClicked, final p308oi.p onLockupShareClicked, final p308oi.a onRetryButtonClicked, final p308oi.l onAppBarActionItemClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        S0 s0A0;
        kotlin.jvm.internal.l.g(yearSelectorUiState, "yearSelectorUiState");
        kotlin.jvm.internal.l.g(tabBarUiState, "tabBarUiState");
        kotlin.jvm.internal.l.g(mainContentUiState, "mainContentUiState");
        kotlin.jvm.internal.l.g(shaderBitmapHolder, "shaderBitmapHolder");
        kotlin.jvm.internal.l.g(onYearSelected, "onYearSelected");
        kotlin.jvm.internal.l.g(onTabSelected, "onTabSelected");
        kotlin.jvm.internal.l.g(onHeaderClicked, "onHeaderClicked");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        kotlin.jvm.internal.l.g(onHighlightReelClicked, "onHighlightReelClicked");
        kotlin.jvm.internal.l.g(onLockupShareClicked, "onLockupShareClicked");
        kotlin.jvm.internal.l.g(onRetryButtonClicked, "onRetryButtonClicked");
        kotlin.jvm.internal.l.g(onAppBarActionItemClicked, "onAppBarActionItemClicked");
        C6994q c6994qI = interfaceC6988n.i(626669466);
        int i11 = i10 | (c6994qI.O(yearSelectorUiState) ? 4 : 2) | (c6994qI.O(tabBarUiState) ? 32 : 16) | (c6994qI.O(mainContentUiState) ? 256 : 128) | (c6994qI.C(mediaEntity) ? 2048 : 1024);
        boolean zO = c6994qI.O(b10);
        int i12 = C.ROLE_FLAG_EASY_TO_READ;
        int i13 = i11 | (zO ? 16384 : 8192) | (c6994qI.C(shaderBitmapHolder) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onYearSelected) ? 1048576 : 524288) | (c6994qI.C(onTabSelected) ? 8388608 : 4194304) | (c6994qI.C(onHeaderClicked) ? 67108864 : 33554432) | (c6994qI.C(onLockupClicked) ? 536870912 : 268435456);
        int i14 = (c6994qI.C(onLockupLongClicked) ? 4 : 2) | (c6994qI.C(onHighlightReelClicked) ? 32 : 16) | (c6994qI.C(onLockupShareClicked) ? 256 : 128) | (c6994qI.C(onRetryButtonClicked) ? 2048 : 1024);
        if (c6994qI.C(onAppBarActionItemClicked)) {
            i12 = 16384;
        }
        int i15 = i14 | i12;
        if ((i13 & 306783379) != 306783378 || (i15 & 9363) != 9362 || !c6994qI.j()) {
            if (yearSelectorUiState instanceof s.b) {
                c6994qI.P(-1943071917);
                E1.a(null, c6994qI, 0, 1);
                c6994qI.Y(false);
            } else if (yearSelectorUiState instanceof s.c) {
                c6994qI.P(-1942974546);
                C2189f1.c(null, null, null, c6994qI, 0, 7);
                c6994q = c6994qI;
                c6994q.Y(false);
            } else {
                c6994q = c6994qI;
                if (yearSelectorUiState instanceof s.a) {
                    c6994q.P(-1942753578);
                    C2189f1.d(((s.a) yearSelectorUiState).f48548a, onRetryButtonClicked, c6994q, (i15 >> 6) & 112, 0);
                    c6994q.Y(false);
                } else {
                    if (!(yearSelectorUiState instanceof s.d)) {
                        throw A.a(-1863791221, c6994q, false);
                    }
                    c6994q.P(-1942373704);
                    O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                    int iHashCode = Long.hashCode(c6994q.f86140T);
                    J0 j0T = c6994q.T();
                    O0.i iVarC = O0.h.c(iVarD, c6994q);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994q);
                    C5525w c5525wM = Gj.f.m(c6994q);
                    c6994q = c6994q;
                    F.a(Rb.n.f17007b.b(c5525wM), H0.i.c(2139576127, true, new X(mediaEntity, tabBarUiState, mainContentUiState, c5525wM, yearSelectorUiState, onYearSelected, b10, shaderBitmapHolder, onTabSelected, onHeaderClicked, onLockupClicked, onLockupLongClicked, onHighlightReelClicked, onLockupShareClicked, onAppBarActionItemClicked), c6994q), c6994q, 56);
                    c6994q.Y(true);
                    c6994q.Y(false);
                }
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(tabBarUiState, mainContentUiState, mediaEntity, b10, shaderBitmapHolder, onYearSelected, onTabSelected, onHeaderClicked, onLockupClicked, onLockupLongClicked, onHighlightReelClicked, onLockupShareClicked, onRetryButtonClicked, onAppBarActionItemClicked, i10) { // from class: wa.V

                    /* JADX INFO: renamed from: H, reason: collision with root package name */
                    public final /* synthetic */ a f81985H;

                    /* JADX INFO: renamed from: L, reason: collision with root package name */
                    public final /* synthetic */ l f81986L;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ r f81988b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ b f81989c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ MediaEntity f81990d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ B0 f81991e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ E0 f81992f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ l f81993g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ l f81994h;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    public final /* synthetic */ l f81995j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    public final /* synthetic */ q f81996k;
                    public final /* synthetic */ q l;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    public final /* synthetic */ p f81997x;

                    /* JADX INFO: renamed from: y, reason: collision with root package name */
                    public final /* synthetic */ p f81998y;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        a aVar2 = this.f81985H;
                        l lVar = this.f81986L;
                        com.apple.android.music.replayinapp.o.a(this.f81987a, this.f81988b, this.f81989c, this.f81990d, this.f81991e, this.f81992f, this.f81993g, this.f81994h, this.f81995j, this.f81996k, this.l, this.f81997x, this.f81998y, aVar2, lVar, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(tabBarUiState, mainContentUiState, mediaEntity, b10, shaderBitmapHolder, onYearSelected, onTabSelected, onHeaderClicked, onLockupClicked, onLockupLongClicked, onHighlightReelClicked, onLockupShareClicked, onRetryButtonClicked, onAppBarActionItemClicked, i10) { // from class: wa.V

                /* JADX INFO: renamed from: H, reason: collision with root package name */
                public final /* synthetic */ a f81985H;

                /* JADX INFO: renamed from: L, reason: collision with root package name */
                public final /* synthetic */ l f81986L;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f81988b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ b f81989c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f81990d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ B0 f81991e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ E0 f81992f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ l f81993g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ l f81994h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ l f81995j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ q f81996k;
                public final /* synthetic */ q l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ p f81997x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ p f81998y;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar2 = this.f81985H;
                    l lVar = this.f81986L;
                    com.apple.android.music.replayinapp.o.a(this.f81987a, this.f81988b, this.f81989c, this.f81990d, this.f81991e, this.f81992f, this.f81993g, this.f81994h, this.f81995j, this.f81996k, this.l, this.f81997x, this.f81998y, aVar2, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
