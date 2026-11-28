package com.apple.android.music.replayinapp;

import ai.C8535l;
import ai.C8537n;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bb.C9907a;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11375Z;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.p586ui.modal.C15364B0;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.utils.C15564i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p114F5.C1288j;
import p116F7.C1323f;
import p128Fj.C1464m;
import p138G8.C1592m;
import p151H0.C1853i;
import p170I.C2050E0;
import p170I.C2141q0;
import p170I.C2147s0;
import p170I.C2150t0;
import p178I7.C2315b;
import p195J3.C2446B;
import p368Rb.C5068n;
import p389Sb.C5992Y2;
import p389Sb.C6121p5;
import p389Sb.C6166w1;
import p424U5.C6644e;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p567b9.C9874a;
import p740l0.C20046Z0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p930wa.C24562E0;
import p930wa.C24586Q0;
import p930wa.C24595a;
import p930wa.C24619m;
import p930wa.C24632s0;
import p930wa.EnumC24597b;
import p930wa.InterfaceC24556B0;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/replayinapp/ReplayInAppFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/replayinapp/s;", "yearSelectorUiState", "Lcom/apple/android/music/replayinapp/r;", "tabBarUiState", "Lcom/apple/android/music/replayinapp/b;", "mainContentUiState", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "selectedYear", "Lwa/B0;", "selectedTab", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReplayInAppFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f49762e = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f49763a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f49764b;

    /* JADX INFO: renamed from: c */
    public final C24632s0 f49765c;

    /* JADX INFO: renamed from: d */
    public final C8543t f49766d;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14462a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f49768b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f49769c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f49770d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0 f49771e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0 f49772f;

        /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f49773a;

            static {
                int[] iArr = new int[EnumC14507a.values().length];
                try {
                    iArr[EnumC14507a.YearlyTopGenres.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC14507a.YearSummaryArtistComparison.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC14507a.YearSummaryAlbumComparison.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC14507a.YearSummarySongComparison.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f49773a = iArr;
            }
        }

        public C14462a(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25623t0 interfaceC25623t4) {
            this.f49768b = interfaceC25623t0;
            this.f49769c = interfaceC25623t1;
            this.f49770d = interfaceC25623t2;
            this.f49771e = interfaceC25623t3;
            this.f49772f = interfaceC25623t4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = ReplayInAppFragment.f49762e;
                InterfaceC14526s interfaceC14526s = (InterfaceC14526s) this.f49768b.getValue();
                InterfaceC14525r interfaceC14525r = (InterfaceC14525r) this.f49769c.getValue();
                InterfaceC14508b interfaceC14508b = (InterfaceC14508b) this.f49770d.getValue();
                MediaEntity mediaEntity = (MediaEntity) this.f49771e.getValue();
                InterfaceC24556B0 interfaceC24556B0 = (InterfaceC24556B0) this.f49772f.getValue();
                ReplayInAppFragment replayInAppFragment = ReplayInAppFragment.this;
                C24562E0 c24562e0 = (C24562E0) replayInAppFragment.f49766d.getValue();
                interfaceC25604n2.mo31810P(1661956333);
                boolean zMo31797C = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C6121p5(replayInAppFragment, 9);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1661970169);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C9907a(replayInAppFragment, 8);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1661983091);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    C14513f c14513f = new C14513f(1, replayInAppFragment, ReplayInAppFragment.class, "onHeaderClicked", "onHeaderClicked(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;)V", 0);
                    interfaceC25604n2.mo31830t(c14513f);
                    objMo31795A3 = c14513f;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A3);
                interfaceC25604n2.mo31810P(1661985689);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C20046Z0(replayInAppFragment, 1);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A4;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1662011639);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    C14514g c14514g = new C14514g(3, replayInAppFragment, ReplayInAppFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c14514g);
                    objMo31795A5 = c14514g;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A5);
                interfaceC25604n2.mo31810P(1662013818);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C6 || objMo31795A6 == c26305a) {
                    C14515h c14515h = new C14515h(2, replayInAppFragment, ReplayInAppFragment.class, "onHighlightReelClicked", "onHighlightReelClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                    interfaceC25604n2.mo31830t(c14515h);
                    objMo31795A6 = c14515h;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A6);
                interfaceC25604n2.mo31810P(1662017984);
                boolean zMo31797C7 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (zMo31797C7 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new C11375Z(replayInAppFragment, 5);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) objMo31795A7;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1662080920);
                boolean zMo31797C8 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C8 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new C1323f(replayInAppFragment, 14);
                    interfaceC25604n2.mo31830t(objMo31795A8);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A8;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1662084283);
                boolean zMo31797C9 = interfaceC25604n2.mo31797C(replayInAppFragment);
                Object objMo31795A9 = interfaceC25604n2.mo31795A();
                if (zMo31797C9 || objMo31795A9 == c26305a) {
                    objMo31795A9 = new C2050E0(replayInAppFragment, 12);
                    interfaceC25604n2.mo31830t(objMo31795A9);
                }
                interfaceC25604n2.mo31804J();
                C14522o.m18817a(interfaceC14526s, interfaceC14525r, interfaceC14508b, mediaEntity, interfaceC24556B0, c24562e0, interfaceC21233l, interfaceC21233l2, interfaceC21233l3, interfaceC21238q, interfaceC21238q2, interfaceC21237p, interfaceC21237p2, interfaceC21222a, (InterfaceC21233l) objMo31795A9, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14466e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f49775b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14466e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49775b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49775b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ReplayInAppFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14467f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14467f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReplayInAppFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14468g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14467f f49777a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14468g(C14467f c14467f) {
            super(0);
            this.f49777a = c14467f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49777a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14469h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49778a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14469h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49778a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49778a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14470i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49779a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14470i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49779a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49779a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14471j extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14471j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReplayInAppFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14472k extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14471j f49781a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14472k(C14471j c14471j) {
            super(0);
            this.f49781a = c14471j;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49781a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14473l extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49782a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14473l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49782a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49782a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14474m extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49783a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14474m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49783a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49783a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ReplayInAppFragment() {
        C2141q0 c2141q0 = new C2141q0(this, 14);
        C14467f c14467f = new C14467f();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C14468g(c14467f));
        C19966H c19966h = C19965G.f64588a;
        this.f49763a = C9009a0.m12306a(this, c19966h.mo26494b(ReplayInAppViewModel.class), new C14469h(interfaceC8534kM11030a), new C14470i(interfaceC8534kM11030a), c2141q0);
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C14472k(new C14471j()));
        this.f49764b = C9009a0.m12306a(this, c19966h.mo26494b(ReplayShareViewModel.class), new C14473l(interfaceC8534kM11030a2), new C14474m(interfaceC8534kM11030a2), new C14466e(interfaceC8534kM11030a2));
        this.f49765c = new C24632s0();
        this.f49766d = C8535l.m11031b(new C1288j(this, 11));
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1875224018);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m18798t1().getYearSelectorUiStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m18798t1().getTabBarUiStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m18798t1().getMainContentUiState(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c(m18798t1().getSelectedYearStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c5 = C21844b.m28510c(m18798t1().getSelectedTabStateFlow(), interfaceC25604n);
        InterfaceC24556B0 interfaceC24556B0 = (InterfaceC24556B0) interfaceC25623t0M28510c5.getValue();
        interfaceC25604n.mo31810P(856638553);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M28510c5) | interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = new C5992Y2(this, 2, interfaceC25623t0M28510c5);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31750c(interfaceC24556B0, (InterfaceC21233l) objMo31795A, interfaceC25604n);
        InterfaceC14508b interfaceC14508b = (InterfaceC14508b) interfaceC25623t0M28510c3.getValue();
        interfaceC25604n.mo31810P(856646825);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C9874a(this, 8);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31750c(interfaceC14508b, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        interfaceC25604n.mo31810P(856649634);
        if (C19981l.m26521c((InterfaceC14526s) interfaceC25623t0M28510c.getValue(), InterfaceC14526s.c.f49908a)) {
            InterfaceC14526s interfaceC14526s = (InterfaceC14526s) interfaceC25623t0M28510c.getValue();
            interfaceC25604n.mo31810P(856653065);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A3 == obj) {
                objMo31795A3 = new C6644e(this, 10);
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            C25555V.m31750c(interfaceC14526s, (InterfaceC21233l) objMo31795A3, interfaceC25604n);
        }
        interfaceC25604n.mo31804J();
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f49765c), C1853i.m3073c(-1359140206, true, new C14462a(interfaceC25623t0M28510c, interfaceC25623t0M28510c2, interfaceC25623t0M28510c3, interfaceC25623t0M28510c4, interfaceC25623t0M28510c5), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f49765c;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        Object objValueOf;
        InterfaceC24556B0 value = m18798t1().getSelectedTabStateFlow().getValue();
        if (value == null) {
            return null;
        }
        if (value instanceof C24619m) {
            C24619m c24619m = (C24619m) value;
            objValueOf = C1592m.m2677b(c24619m.f83949b, String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(c24619m.f83953f)}, 1)), new StringBuilder());
        } else if (value instanceof C24586Q0) {
            objValueOf = Integer.valueOf(((C24586Q0) value).f83817b);
        } else {
            if (!(value instanceof C24595a)) {
                throw new C8537n();
            }
            objValueOf = "all-time";
        }
        Context context = getContext();
        if (context != null) {
            return context.getString(R.string.replay_summary_page_id, objValueOf);
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Replay";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.replay_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        pushPlayActivityFeatureName("Replay");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // p508Yb.AbstractC7975i
    public final void onLockupClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        C19981l.m26525g(entities, "entities");
        MediaEntity mediaEntity = entities.get(i10);
        if (!(mediaEntity instanceof MusicSummariesMilestones)) {
            super.onLockupClicked(i10, entities, bundle);
            return;
        }
        String string = bundle != null ? bundle.getString("intent_key_tab_id") : null;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_selected_year")) : null;
        Integer numValueOf2 = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_selected_month")) : null;
        Integer num = (numValueOf2 != null && numValueOf2.intValue() == 0) ? null : numValueOf2;
        getViewController().f42891e = C13332c.m16934e(bundle != null ? bundle.getInt("KEY_SHELF_INDEX") : 0, bundle != null ? bundle.getString("KEY_RELATIONSHIP_TITLE") : null);
        List listM16107y0 = getViewController().m16107y0(mediaEntity.getId(), i10, "ShelfItem", mediaEntity.getTitle(), mediaEntity.getType());
        Context contextRequireContext = requireContext();
        String id2 = mediaEntity.getId();
        String title = mediaEntity.getTitle();
        String url = mediaEntity.getUrl();
        Context context = getContext();
        String string2 = context != null ? context.getString(R.string.milestones) : null;
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
        HashMap mapM3848b = C2446B.m3848b("navigateTo", title);
        if (string2 != null) {
            mapM3848b.put("kind", string2);
        }
        if (clickTargetType == null) {
            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
        }
        EnumC13331b.m16921t(contextRequireContext, clickTargetType, ClickEvent.ClickActionType.NAVIGATE, id2, url, listM16107y0, mapM3848b);
        C14524q.m18822d(C0953M.m1666g(this), (MusicSummariesMilestones) mediaEntity, string, numValueOf, num);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        InterfaceC24556B0 value = m18798t1().getSelectedTabStateFlow().getValue();
        if (value == null) {
            Context context = getContext();
            showAlertDialog(new C15412a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C1464m(this, 15)));
        } else {
            m18799u1(value, null);
        }
        EnumC13331b.m16905L(requireContext(), getMetricPageId());
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        C19981l.m26525g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.share);
        if (!(m18798t1().getTabBarUiStateFlow().getValue() instanceof InterfaceC14525r.c) || (m18798t1().getMainContentUiState().getValue() instanceof InterfaceC14508b.a)) {
            menuItemFindItem.setVisible(false);
        } else {
            menuItemFindItem.setVisible(true);
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m18798t1().reloadMainContent();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        m18798t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m18798t1().reloadMainContent();
    }

    /* JADX INFO: renamed from: t1 */
    public final ReplayInAppViewModel m18798t1() {
        return (ReplayInAppViewModel) this.f49763a.getValue();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m18799u1(InterfaceC24556B0 interfaceC24556B0, EnumC14507a enumC14507a) {
        String string = requireContext().getString(R.string.replay_share_loading_title);
        C19981l.m26524f(string, "getString(...)");
        showAlertDialog(new C15364B0(string, null, new C6166w1(this, 14)));
        if (enumC14507a == null) {
            if (interfaceC24556B0 instanceof C24595a) {
                EnumC14507a.Companion.getClass();
                enumC14507a = EnumC14507a.a.m18812a(null);
            } else if (interfaceC24556B0 instanceof C24619m) {
                EnumC14507a.Companion.getClass();
                enumC14507a = EnumC14507a.a.m18813b(null);
            } else {
                EnumC14507a.Companion.getClass();
                enumC14507a = EnumC14507a.a.m18814c(null, false);
            }
        }
        EnumC14507a enumC14507a2 = enumC14507a;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        EnumC24597b enumC24597b = C15564i.m19441x(contextRequireContext) ? EnumC24597b.DARK : EnumC24597b.LIGHT;
        ReplayShareViewModel replayShareViewModel = (ReplayShareViewModel) this.f49764b.getValue();
        String id2 = interfaceC24556B0.getId();
        if (enumC14507a2 == null) {
            return;
        }
        ReplayShareViewModel.downloadShareAsset$default(replayShareViewModel, id2, enumC14507a2, interfaceC24556B0.getYear(), enumC24597b, null, new C2147s0(this, 8), new C2150t0(this, 10), 16, null);
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14463b implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14464c implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14465d implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
