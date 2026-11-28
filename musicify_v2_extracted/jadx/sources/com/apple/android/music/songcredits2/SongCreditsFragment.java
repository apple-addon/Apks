package com.apple.android.music.songcredits2;

import E1.M;
import I.C1260q0;
import Sb.C2307w1;
import Yb.i;
import Zb.f;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p162hb.q;
import p308oi.p;
import p445vi.g;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/songcredits2/SongCreditsFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/songcredits2/viewmodel/a;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsFragment extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f50525d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f50526a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f50527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f50528c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f50530b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f50530b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = SongCreditsFragment.f50525d;
                com.apple.android.music.songcredits2.viewmodel.a aVar = (com.apple.android.music.songcredits2.viewmodel.a) this.f50530b.getValue();
                interfaceC6988n2.P(-1088766163);
                SongCreditsFragment songCreditsFragment = SongCreditsFragment.this;
                boolean zC = interfaceC6988n2.C(songCreditsFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    com.apple.android.music.songcredits2.a aVar2 = new com.apple.android.music.songcredits2.a(0, songCreditsFragment, SongCreditsFragment.class, "onLyricsClicked", "onLyricsClicked()V", 0);
                    interfaceC6988n2.t(aVar2);
                    objA = aVar2;
                }
                interfaceC6988n2.J();
                p308oi.a aVar3 = (p308oi.a) ((g) objA);
                interfaceC6988n2.P(-1088764141);
                boolean zC2 = interfaceC6988n2.C(songCreditsFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    com.apple.android.music.songcredits2.b bVar = new com.apple.android.music.songcredits2.b(2, songCreditsFragment, SongCreditsFragment.class, "onCreditArtistClicked", "onCreditArtistClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V", 0);
                    interfaceC6988n2.t(bVar);
                    objA2 = bVar;
                }
                interfaceC6988n2.J();
                p pVar = (p) ((g) objA2);
                interfaceC6988n2.P(-1088761801);
                boolean zC3 = interfaceC6988n2.C(songCreditsFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    com.apple.android.music.songcredits2.c cVar = new com.apple.android.music.songcredits2.c(2, songCreditsFragment, SongCreditsFragment.class, "onCreditArtistLongClicked", "onCreditArtistLongClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V", 0);
                    interfaceC6988n2.t(cVar);
                    objA3 = cVar;
                }
                interfaceC6988n2.J();
                p pVar2 = (p) ((g) objA3);
                interfaceC6988n2.P(-1088759535);
                boolean zC4 = interfaceC6988n2.C(songCreditsFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    com.apple.android.music.songcredits2.d dVar = new com.apple.android.music.songcredits2.d(0, songCreditsFragment, SongCreditsFragment.class, "onPlayButtonClicked", "onPlayButtonClicked()V", 0);
                    interfaceC6988n2.t(dVar);
                    objA4 = dVar;
                }
                interfaceC6988n2.J();
                p308oi.a aVar4 = (p308oi.a) ((g) objA4);
                interfaceC6988n2.P(-1088757319);
                boolean zC5 = interfaceC6988n2.C(songCreditsFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    objA5 = new C2307w1(songCreditsFragment, 9);
                    interfaceC6988n2.t(objA5);
                }
                interfaceC6988n2.J();
                q.a(aVar, aVar3, pVar, pVar2, aVar4, (p308oi.a) objA5, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SongCreditsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f50532a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f50532a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50532a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50533a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k kVar) {
            super(0);
            this.f50533a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50533a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50534a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(k kVar) {
            super(0);
            this.f50534a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50534a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public SongCreditsFragment() {
        C1260q0 c1260q0 = new C1260q0(this, 11);
        k kVarA = l.a(m.NONE, new c(new b()));
        this.f50527b = a0.a(this, G.f62970a.b(SongCreditsViewModel.class), new d(kVarA), new e(kVarA), c1260q0);
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1763639272);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(((SongCreditsViewModel) this.f50527b.getValue()).getSongCreditsUiState(), interfaceC6988n);
        interfaceC6988n.P(1509890825);
        if (((com.apple.android.music.songcredits2.viewmodel.a) interfaceC7000t0C.getValue()) instanceof com.apple.android.music.songcredits2.viewmodel.a.c) {
            interfaceC6988n.P(1509892923);
            boolean zC = interfaceC6988n.C(this);
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Fj.m(this, 12);
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            interfaceC6988n.D((p308oi.a) objA);
        }
        interfaceC6988n.J();
        F.a(Rb.n.f17013h.b(this.f50526a), H0.i.c(1050284888, true, new a(interfaceC7000t0C), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    /* JADX INFO: renamed from: getHasDarkHeader, reason: from getter */
    public final boolean getF50528c() {
        return this.f50528c;
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f50526a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        MediaEntity songCredits = ((SongCreditsViewModel) this.f50527b.getValue()).getSongCredits();
        if (songCredits != null) {
            return songCredits.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Credits";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.activity_collection_page;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(item);
        }
        MediaEntity songCredits = ((SongCreditsViewModel) this.f50527b.getValue()).getSongCredits();
        if (songCredits != null) {
            C3492t0 viewController = getViewController();
            Map mapO = p042bi.G.o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(M.g(this))));
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_song_credits", true);
            Unit unit = Unit.f62964a;
            viewController.E0(songCredits, mapO, 0, bundle);
        }
        return true;
    }

    @Override // Yb.i
    public final void setHasDarkHeader(boolean z10) {
        this.f50528c = z10;
    }
}
