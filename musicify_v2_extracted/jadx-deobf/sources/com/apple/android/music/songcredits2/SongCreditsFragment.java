package com.apple.android.music.songcredits2;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10055G;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits2.viewmodel.InterfaceC15323a;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p128Fj.C1464m;
import p151H0.C1853i;
import p170I.C2141q0;
import p368Rb.C5068n;
import p389Sb.C6166w1;
import p508Yb.AbstractC7975i;
import p529Zb.C8259f;
import p529Zb.InterfaceC8260g;
import p672hb.C18913q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/songcredits2/SongCreditsFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/songcredits2/viewmodel/a;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SongCreditsFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f51896d = 0;

    /* JADX INFO: renamed from: a */
    public final C8259f f51897a = new C8259f();

    /* JADX INFO: renamed from: b */
    public final C9163d0 f51898b;

    /* JADX INFO: renamed from: c */
    public boolean f51899c;

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.SongCreditsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15308a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f51901b;

        public C15308a(InterfaceC25623t0 interfaceC25623t0) {
            this.f51901b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = SongCreditsFragment.f51896d;
                InterfaceC15323a interfaceC15323a = (InterfaceC15323a) this.f51901b.getValue();
                interfaceC25604n2.mo31810P(-1088766163);
                SongCreditsFragment songCreditsFragment = SongCreditsFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(songCreditsFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    C15313a c15313a = new C15313a(0, songCreditsFragment, SongCreditsFragment.class, "onLyricsClicked", "onLyricsClicked()V", 0);
                    interfaceC25604n2.mo31830t(c15313a);
                    objMo31795A = c15313a;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(-1088764141);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(songCreditsFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    C15314b c15314b = new C15314b(2, songCreditsFragment, SongCreditsFragment.class, "onCreditArtistClicked", "onCreditArtistClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V", 0);
                    interfaceC25604n2.mo31830t(c15314b);
                    objMo31795A2 = c15314b;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A2);
                interfaceC25604n2.mo31810P(-1088761801);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(songCreditsFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    C15315c c15315c = new C15315c(2, songCreditsFragment, SongCreditsFragment.class, "onCreditArtistLongClicked", "onCreditArtistLongClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V", 0);
                    interfaceC25604n2.mo31830t(c15315c);
                    objMo31795A3 = c15315c;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A3);
                interfaceC25604n2.mo31810P(-1088759535);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(songCreditsFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    C15316d c15316d = new C15316d(0, songCreditsFragment, SongCreditsFragment.class, "onPlayButtonClicked", "onPlayButtonClicked()V", 0);
                    interfaceC25604n2.mo31830t(c15316d);
                    objMo31795A4 = c15316d;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A4);
                interfaceC25604n2.mo31810P(-1088757319);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(songCreditsFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C6166w1(songCreditsFragment, 9);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                interfaceC25604n2.mo31804J();
                C18913q.m25131a(interfaceC15323a, interfaceC21222a, interfaceC21237p, interfaceC21237p2, interfaceC21222a2, (InterfaceC21222a) objMo31795A5, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.SongCreditsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15309b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15309b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SongCreditsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.SongCreditsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15310c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15309b f51903a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15310c(C15309b c15309b) {
            super(0);
            this.f51903a = c15309b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51903a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.SongCreditsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15311d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15311d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51904a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51904a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.SongCreditsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15312e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51905a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15312e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51905a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51905a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public SongCreditsFragment() {
        C2141q0 c2141q0 = new C2141q0(this, 11);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15310c(new C15309b()));
        this.f51898b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SongCreditsViewModel.class), new C15311d(interfaceC8534kM11030a), new C15312e(interfaceC8534kM11030a), c2141q0);
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1763639272);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(((SongCreditsViewModel) this.f51898b.getValue()).getSongCreditsUiState(), interfaceC25604n);
        interfaceC25604n.mo31810P(1509890825);
        if (((InterfaceC15323a) interfaceC25623t0M28510c.getValue()) instanceof InterfaceC15323a.c) {
            interfaceC25604n.mo31810P(1509892923);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1464m(this, 12);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f51897a), C1853i.m3073c(1050284888, true, new C15308a(interfaceC25623t0M28510c), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    /* JADX INFO: renamed from: getHasDarkHeader, reason: from getter */
    public final boolean getF51899c() {
        return this.f51899c;
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f51897a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        MediaEntity songCredits = ((SongCreditsViewModel) this.f51898b.getValue()).getSongCredits();
        if (songCredits != null) {
            return songCredits.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Credits";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.activity_collection_page;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(item);
        }
        MediaEntity songCredits = ((SongCreditsViewModel) this.f51898b.getValue()).getSongCredits();
        if (songCredits != null) {
            C11950t0 viewController = getViewController();
            Map mapM14318o = C10055G.m14318o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(C0953M.m1666g(this))));
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_song_credits", true);
            Unit unit = Unit.f64582a;
            viewController.m16106E0(songCredits, mapM14318o, 0, bundle);
        }
        return true;
    }

    @Override // p508Yb.AbstractC7975i
    public final void setHasDarkHeader(boolean z10) {
        this.f51899c = z10;
    }
}
