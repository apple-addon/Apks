package com.apple.android.music.collection2.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.paging.C9302W;
import bi.C10083v;
import bi.C10087z;
import ci.C10359b;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11147a;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.common.actionsheet.C11649U;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13604K0;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p000A.C0001b;
import p007A7.InterfaceC0088a;
import p010Aa.C0099e;
import p010Aa.C0100f;
import p010Aa.C0103i;
import p029B7.C0258c;
import p029B7.C0260e;
import p029B7.C0261f;
import p029B7.C0264i;
import p029B7.InterfaceC0259d;
import p032Ba.C0280C;
import p032Ba.C0290M;
import p032Ba.C0302Z;
import p032Ba.C0335u;
import p035Bd.C0354c;
import p048C4.C0558f;
import p051C7.C0564a;
import p064Ck.C0685d0;
import p064Ck.C0693h0;
import p073D7.C0811q;
import p073D7.C0812r;
import p073D7.C0813s;
import p073D7.InterfaceC0810p;
import p095E7.C1004a;
import p095E7.C1012i;
import p105Eh.EnumC1101b;
import p112F3.C1255m;
import p129G.C1477b;
import p149Gj.C1715f;
import p149Gj.C1721l;
import p149Gj.C1727r;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2084W;
import p178I7.C2315b;
import p195J3.C2448C;
import p209Jh.C2922b;
import p212K.C3027l1;
import p212K.C3058w;
import p234L0.C3411d;
import p253M0.C3586s;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p293O.C4214g1;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4393z;
import p345Q9.C4762f;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5054I;
import p368Rb.C5057c;
import p368Rb.C5058d;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p388Sa.C5773J;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p389Sb.C5867G2;
import p389Sb.C5913N;
import p389Sb.C6040e4;
import p389Sb.C6056g4;
import p389Sb.C6134r4;
import p389Sb.C6157v;
import p389Sb.C6191z5;
import p418U.C6509L;
import p418U.C6512O;
import p437V.C6905F;
import p438V0.C6981a0;
import p438V0.C7017y;
import p487Xa.C7752a;
import p507Y9.C7954e;
import p507Y9.C7958i;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p558b0.C9628P1;
import p558b0.C9723u0;
import p565b7.C9820a;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p568bc.C9934s;
import p568bc.C9940y;
import p656g8.C18690c;
import p692ia.C19132a;
import p712ja.C19388L0;
import p730k7.C19684b;
import p730k7.C19689g;
import p753lh.C20390b;
import p757m1.InterfaceC20508a0;
import p763m7.C20585d;
import p763m7.C20587f;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p792o7.C21062E;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p814p7.C21528a;
import p824q3.C21844b;
import p848r7.C22922e;
import p865s3.AbstractC23015a;
import p869s7.C23097e;
import p869s7.EnumC23093a;
import p880t7.C23295e;
import p880t7.C23299i;
import p880t7.EnumC23294d;
import p894u7.C23426d;
import p894u7.C23427e;
import p899ue.C23512a;
import p912v7.C23680E;
import p912v7.C23681F;
import p912v7.C23683H;
import p912v7.C23684I;
import p912v7.C23685J;
import p912v7.C23704s;
import p912v7.C23705t;
import p912v7.C23706u;
import p912v7.EnumC23682G;
import p970y7.C25321o;
import p970y7.InterfaceC25297H;
import p984z0.C25512C0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25567a1;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;
import p985z1.C25672c;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u001e²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;", "LYb/i;", "<init>", "()V", "LA7/a;", "footerData", "", "LC7/a;", "sortedViews", "Lcom/apple/android/music/mediaapi/models/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "currentAlbum", "", "upsellBannerTitle", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "actionButtonState", "LB7/i;", "containerState", "LN8/q;", "currentMetricsProvider", "", "titleInImage", "Lkotlin/Function1;", "", "", "onAudioBadgeClick", "isExplicitContentAllowed", "isPageSettled", "alreadyRevealed", "showCompleteAlbumRowVisible", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AlbumPageFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f40849k = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f40850a;

    /* JADX INFO: renamed from: b */
    public final C8543t f40851b;

    /* JADX INFO: renamed from: c */
    public final C1012i f40852c;

    /* JADX INFO: renamed from: d */
    public final C1004a<Album> f40853d;

    /* JADX INFO: renamed from: e */
    public final C22922e f40854e;

    /* JADX INFO: renamed from: f */
    public C2922b f40855f;

    /* JADX INFO: renamed from: g */
    public AlertDialog f40856g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f40857h;

    /* JADX INFO: renamed from: j */
    public final C11185l f40858j;

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$AlbumLegibilityGradient$1$1", m24904f = "AlbumPageFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11174a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C23295e f40860b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11174a(C23295e c23295e, Continuation<? super C11174a> continuation) {
            super(2, continuation);
            this.f40860b = c23295e;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new C11174a(this.f40860b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11174a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = AlbumPageFragment.f40849k;
            AlbumPageFragment.this.getFloatingElementsViewModel().setTopGradientVisible(((Boolean) this.f40860b.f77863c.getValue()).booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11175b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ InterfaceC0259d f40861H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ C5058d f40862L;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ boolean f40863M;

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0260e f40864a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlbumPageFragment f40865b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3945q f40866c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C23681F f40867d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f40868e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C23295e f40869f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C1852h f40870g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C20704w f40871h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f40872j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C0258c f40873k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C0261f f40874l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C1852h f40875x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ InterfaceC25623t0 f40876y;

        public C11175b(C0260e c0260e, AlbumPageFragment albumPageFragment, InterfaceC3945q interfaceC3945q, C23681F c23681f, boolean z10, C23295e c23295e, C1852h c1852h, C20704w c20704w, long j10, C0258c c0258c, C0261f c0261f, C1852h c1852h2, InterfaceC25623t0 interfaceC25623t0, InterfaceC0259d interfaceC0259d, C5058d c5058d, boolean z11) {
            this.f40864a = c0260e;
            this.f40865b = albumPageFragment;
            this.f40866c = interfaceC3945q;
            this.f40867d = c23681f;
            this.f40868e = z10;
            this.f40869f = c23295e;
            this.f40870g = c1852h;
            this.f40871h = c20704w;
            this.f40872j = j10;
            this.f40873k = c0258c;
            this.f40874l = c0261f;
            this.f40875x = c1852h2;
            this.f40876y = interfaceC25623t0;
            this.f40861H = interfaceC0259d;
            this.f40862L = c5058d;
            this.f40863M = z11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0260e c0260e = this.f40864a;
                if (((InterfaceC0259d) c0260e.f922a.getValue()) != null) {
                    C3932d metricImpressionLogger = this.f40866c.getF27290a();
                    int i10 = AlbumPageFragment.f40849k;
                    AlbumPageFragment albumPageFragment = this.f40865b;
                    albumPageFragment.m15602t1(metricImpressionLogger, albumPageFragment.m15607y1().getData(), interfaceC25604n2, 0);
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    C23681F c23681f = this.f40867d;
                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, c23681f.f79198h.f79204a, 0.0f, 0.0f, 13);
                    interfaceC25604n2.mo31810P(-229553379);
                    C20704w c20704w = this.f40871h;
                    C1852h c1852hM3073c = this.f40868e ? C1853i.m3073c(-1000533478, true, new C11205o(c20704w, this.f40872j), interfaceC25604n2) : null;
                    interfaceC25604n2.mo31804J();
                    C5810o c5810o = this.f40869f.f77861a;
                    C1852h c1852h = this.f40875x;
                    C0258c c0258c = this.f40873k;
                    C23680E.m30046a(interfaceC4280iM8152j, c23681f, this.f40868e, C1853i.m3073c(706643109, true, new C11206p(c23681f, c0258c, this.f40874l, c1852h), interfaceC25604n2), C1853i.m3073c(452091542, true, new C11207q(c23681f, c0258c, c20704w, this.f40876y), interfaceC25604n2), C1853i.m3073c(-82479912, true, new C11208r(c0260e, this.f40865b, this.f40861H, c20704w, this.f40862L, c23681f, this.f40863M), interfaceC25604n2), c1852hM3073c, this.f40870g, c5810o, interfaceC25604n2, 224256);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11176c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5058d f40877a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C23681F f40878b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC0088a.a f40879c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AlbumPageFragment f40880d;

        public C11176c(C5058d c5058d, C23681F c23681f, InterfaceC0088a.a aVar, AlbumPageFragment albumPageFragment) {
            this.f40877a = c5058d;
            this.f40878b = c23681f;
            this.f40879c = aVar;
            this.f40880d = albumPageFragment;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C20585d.a aVar = this.f40877a.f17210d;
                long jM2189c = C1255m.m2189c(aVar.f66788b);
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), null, 3);
                C23681F c23681f = this.f40878b;
                float f10 = C23427e.f78242b;
                float f11 = C23427e.f78243c;
                float f12 = c23681f.f79195e;
                InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(interfaceC4280iM8211v, f12, f10, f12, f11);
                interfaceC25604n2.mo31810P(928520298);
                InterfaceC0088a.a aVar2 = this.f40879c;
                C1852h c1852hM3073c = aVar2.f312c ? C1853i.m3073c(1653308175, true, new C11209s(aVar), interfaceC25604n2) : null;
                interfaceC25604n2.mo31804J();
                ArrayList arrayList = aVar2.f315f;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = null;
                }
                interfaceC25604n2.mo31810P(928531370);
                C1852h c1852hM3073c2 = arrayList == null ? null : C1853i.m3073c(-1009857411, true, new C11210t(arrayList, aVar, this.f40880d), interfaceC25604n2);
                interfaceC25604n2.mo31804J();
                String str = aVar2.f313d;
                if (str == null || str.length() <= 0) {
                    str = null;
                }
                interfaceC25604n2.mo31810P(928564238);
                C1852h c1852hM3073c3 = str == null ? null : C1853i.m3073c(121728811, true, new C11211u(str, jM2189c, c25665xM24823d), interfaceC25604n2);
                interfaceC25604n2.mo31804J();
                String str2 = aVar2.f314e;
                if (str2 == null || str2.length() <= 0) {
                    str2 = null;
                }
                interfaceC25604n2.mo31810P(928573290);
                C1852h c1852hM3073c4 = str2 != null ? C1853i.m3073c(-467205716, true, new C11212v(str2, jM2189c, c25665xM24823d), interfaceC25604n2) : null;
                interfaceC25604n2.mo31804J();
                C23426d.m29718a(interfaceC4280iM8151i, this.f40879c, c1852hM3073c, c1852hM3073c2, c1852hM3073c3, c1852hM3073c4, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11177d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f40881a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5058d f40882b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AlbumPageFragment f40883c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC3945q f40884d;

        public C11177d(String str, C5058d c5058d, AlbumPageFragment albumPageFragment, InterfaceC3945q interfaceC3945q) {
            this.f40881a = str;
            this.f40882b = c5058d;
            this.f40883c = albumPageFragment;
            this.f40884d = interfaceC3945q;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8149g(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 10), 1.0f);
                interfaceC25604n2.mo31810P(1834471286);
                long j10 = C7017y.f23608e;
                C25519E1 c25519e1 = C5068n.f17225d;
                long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J;
                long j12 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36186Z;
                interfaceC25604n2.mo31804J();
                C5058d c5058d = this.f40882b;
                long jM2189c = C1255m.m2189c(c5058d.f17209c.f66776a);
                if (c5058d.f17207a) {
                    j10 = C7017y.f23605b;
                }
                C6056g4 c6056g4 = new C6056g4(j10, jM2189c, j12);
                interfaceC25604n2.mo31810P(2062361343);
                final AlbumPageFragment albumPageFragment = this.f40883c;
                boolean zMo31797C = interfaceC25604n2.mo31797C(albumPageFragment);
                final InterfaceC3945q interfaceC3945q = this.f40884d;
                boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(interfaceC3945q);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21222a() { // from class: com.apple.android.music.collection2.fragment.w
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            int i10 = AlbumPageFragment.f40849k;
                            albumPageFragment.m15607y1().onUpsellBannerClick();
                            C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.headerItem, ClickEvent.ClickActionType.NAVIGATE, "FUSE.UpsellBanner.Subscribe", null, null, null, null, null, null, 1008);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C6040e4.m8394a(interfaceC4280iM8194e, this.f40881a, c6056g4, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11178e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f40885a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Integer f40886b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C23681F f40887c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f40888d;

        public C11178e(String str, Integer num, C23681F c23681f, InterfaceC25623t0 interfaceC25623t0) {
            this.f40885a = str;
            this.f40886b = num;
            this.f40887c = c23681f;
            this.f40888d = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25665X c25665x = this.f40887c.f79192b;
                int i10 = AlbumPageFragment.f40849k;
                C5913N.m8344c(null, this.f40885a, this.f40886b, c25665x, (InterfaceC21233l) this.f40888d.getValue(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11179f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25672c f40889a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C23681F f40890b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0258c f40891c;

        public C11179f(C25672c c25672c, C23681F c23681f, C0258c c0258c) {
            this.f40889a = c25672c;
            this.f40890b = c23681f;
            this.f40891c = c0258c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C11193c c11193c = this.f40891c.f910b;
                C23680E.m30047b(null, this.f40889a, this.f40890b, c11193c, interfaceC25604n2, 27648);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$1$1", m24904f = "AlbumPageFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11180g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3945q f40893b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11180g(InterfaceC3945q interfaceC3945q, Continuation<? super C11180g> continuation) {
            super(2, continuation);
            this.f40893b = interfaceC3945q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new C11180g(this.f40893b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11180g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = AlbumPageFragment.f40849k;
            if (AlbumPageFragment.this.m15607y1().shouldLogPageEvent()) {
                C13332c.m16938i(this.f40893b, null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$2$1", m24904f = "AlbumPageFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11181h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20587f f40895b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11181h(C20587f c20587f, Continuation<? super C11181h> continuation) {
            super(2, continuation);
            this.f40895b = c20587f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new C11181h(this.f40895b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11181h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = AlbumPageFragment.f40849k;
            AlbumPageFragment.this.getFloatingElementsViewModel().propagate(this.f40895b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$3$1", m24904f = "AlbumPageFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11182i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f40897b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11182i(boolean z10, Continuation<? super C11182i> continuation) {
            super(2, continuation);
            this.f40897b = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumPageFragment.this.new C11182i(this.f40897b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11182i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = AlbumPageFragment.f40849k;
            AlbumPageFragment.this.m15607y1().onTabletChanged(this.f40897b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11183j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ InterfaceC25623t0 f40898H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ InterfaceC25623t0 f40899L;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20704w f40901b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C5058d f40902c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnumC23093a f40903d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f40904e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f40905f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21222a<Unit> f40906g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C19689g f40907h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC21222a<Unit> f40908j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC3945q f40909k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C0260e f40910l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C23295e f40911x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C6509L f40912y;

        public C11183j(C20704w c20704w, C5058d c5058d, EnumC23093a enumC23093a, boolean z10, String str, InterfaceC21222a interfaceC21222a, C19689g c19689g, InterfaceC21222a interfaceC21222a2, InterfaceC3945q interfaceC3945q, C0260e c0260e, C23295e c23295e, C6509L c6509l, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
            this.f40901b = c20704w;
            this.f40902c = c5058d;
            this.f40903d = enumC23093a;
            this.f40904e = z10;
            this.f40905f = str;
            this.f40906g = interfaceC21222a;
            this.f40907h = c19689g;
            this.f40908j = interfaceC21222a2;
            this.f40909k = interfaceC3945q;
            this.f40910l = c0260e;
            this.f40911x = c23295e;
            this.f40912y = c6509l;
            this.f40898H = interfaceC25623t0;
            this.f40899L = interfaceC25623t1;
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
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            C19689g c19689g;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                int i10 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = AlbumPageFragment.this;
                C20704w c20704w = this.f40901b;
                albumPageFragment.m15606x1(c20704w, this.f40902c, interfaceC25604n2, 6);
                InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
                interfaceC25604n2.mo31810P(-525477236);
                C19689g c19689g2 = this.f40907h;
                boolean zMo31809O = interfaceC25604n2.mo31809O(c19689g2);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                Object obj = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == obj) {
                    objMo31795A = new C11214x(1, c19689g2, C19689g.class, "onButtonPlaced", "onButtonPlaced(Landroidx/compose/ui/geometry/Rect;)V", 0);
                    c19689g = c19689g2;
                    interfaceC25604n2.mo31830t(objMo31795A);
                } else {
                    c19689g = c19689g2;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(-242789315);
                Context context = (Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                interfaceC25604n2.mo31810P(2137253813);
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(resources);
                boolean z10 = this.f40904e;
                boolean zMo31813c = zMo31809O2 | interfaceC25604n2.mo31813c(z10);
                Object obj2 = this.f40905f;
                boolean zMo31809O3 = zMo31813c | interfaceC25604n2.mo31809O(obj2);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A2 == obj) {
                    if (z10) {
                        C10359b c10359bM565i = C0354c.m565i();
                        if (obj2 != null) {
                            String string = resources.getString(R.string.open_in_apple_classical);
                            C19981l.m26524f(string, "getString(...)");
                            c10359bM565i.add(new C0280C.d(string, R.drawable.ic_navbar_classical, null, new C4214g1(interfaceC21233l, 4), new C9628P1(albumPageFragment, context, obj2, 1), 4));
                        }
                        String string2 = resources.getString(R.string.share);
                        C19981l.m26524f(string2, "getString(...)");
                        c10359bM565i.add(new C0280C.d(string2, R.drawable.ic_actionsheet_share, null, null, this.f40906g, 12));
                        objMo31795A2 = C0354c.m560d(c10359bM565i);
                    } else {
                        objMo31795A2 = null;
                        interfaceC4280iM8193d2 = interfaceC4280iM8193d2;
                    }
                    interfaceC25604n2.mo31830t(objMo31795A2);
                } else {
                    interfaceC4280iM8193d2 = interfaceC4280iM8193d2;
                }
                List list = (List) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
                C23097e.m29397a(interfaceC4280iM8193d2, this.f40903d, list, z10 ? this.f40908j : null, C1853i.m3073c(353711900, true, new C11215y(z10, albumPageFragment, this.f40910l, this.f40911x, this.f40912y, c20704w, this.f40898H, this.f40899L), interfaceC25604n2), interfaceC25604n2, 1572870);
                interfaceC25604n2.mo31810P(-525407933);
                if (obj2 != null) {
                    InterfaceC3945q interfaceC3945q = this.f40909k;
                    C23512a.m29822b(interfaceC3945q.getF27290a(), interfaceC25604n2, 0);
                    C3932d metricImpressionLogger = interfaceC3945q.getF27290a();
                    interfaceC25604n2.mo31810P(-525393590);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(albumPageFragment);
                    Object objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A3 == obj) {
                        Object c11216z = new C11216z(0, albumPageFragment, AlbumPageFragment.class, "onClassicalTooltipDismissed", "onClassicalTooltipDismissed()V", 0);
                        interfaceC25604n2.mo31830t(c11216z);
                        objMo31795A3 = c11216z;
                    }
                    interfaceC25604n2.mo31804J();
                    C19684b.m26267a(c19689g, c20704w, metricImpressionLogger, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A3), null, interfaceC25604n2, C13449BR.showDescription);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11184k {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40913a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f40914b;

        static {
            int[] iArr = new int[EnumC11154h.values().length];
            try {
                iArr[EnumC11154h.TRACKACTION_ML_NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11154h.TRACKACTION_SHOW_UPSELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11154h.CONTAINER_REMOVED_FROM_LIB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11154h.GENERIC_ERROR_WITH_RETRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11154h.CONTENT_NOT_AVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f40913a = iArr;
            int[] iArr2 = new int[EnumC11147a.values().length];
            try {
                iArr2[EnumC11147a.DOWNLOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC11147a.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC11147a.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC11147a.ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC11147a.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            f40914b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11185l {
        public C11185l() {
        }

        public final void onEventMainThread(DownloadServiceProgressAvailableEvent event) throws Throwable {
            C19981l.m26525g(event, "event");
            int i10 = AlbumPageFragment.f40849k;
            AlbumPageFragment.this.m15607y1().reRegisterDownloadListener(event.m16328a());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11186m extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11186m() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AlbumPageFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11187n extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11186m f40917a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11187n(C11186m c11186m) {
            super(0);
            this.f40917a = c11186m;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f40917a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11188o extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40918a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11188o(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40918a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f40918a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.AlbumPageFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11189p extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40919a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11189p(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40919a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f40919a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public AlbumPageFragment() {
        C9820a c9820a = new C9820a(this, 1);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11187n(new C11186m()));
        this.f40850a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AlbumViewModel.class), new C11188o(interfaceC8534kM11030a), new C11189p(interfaceC8534kM11030a), c9820a);
        this.f40851b = C8535l.m11031b(new C0693h0(this, 5));
        this.f40852c = new C1012i();
        this.f40853d = new C1004a<>(new C4762f(this, 3), new C5773J(this, 1), new C4393z(this, 4));
        this.f40854e = new C22922e();
        this.f40857h = C0558f.m1093h(null);
        this.f40858j = new C11185l();
    }

    /* JADX INFO: renamed from: A1 */
    public final void m15599A1(InterfaceC25297H interfaceC25297H, View view, Album album) {
        int iIntValue;
        MediaEntity itemAtPos;
        int i10 = 0;
        if (interfaceC25297H instanceof InterfaceC25297H.d) {
            Integer numTrackPositionOf = m15607y1().trackPositionOf(((InterfaceC25297H.d) interfaceC25297H).f86814a);
            if (numTrackPositionOf == null || (itemAtPos = m15607y1().getItemAtPos((iIntValue = numTrackPositionOf.intValue()))) == null) {
                return;
            }
            itemAtPos.getTitle();
            if (view == null || album == null) {
                return;
            }
            m15608z1().m27832L0(album, itemAtPos, view, iIntValue, getArguments());
            return;
        }
        if (!(interfaceC25297H instanceof InterfaceC25297H.b)) {
            if (interfaceC25297H instanceof InterfaceC25297H.e) {
                m15600B1(((InterfaceC25297H.e) interfaceC25297H).f86815a, view, album);
                return;
            }
            if (interfaceC25297H instanceof InterfaceC25297H.a) {
                m15600B1(((InterfaceC25297H.a) interfaceC25297H).f86811a, view, album);
                return;
            }
            if (!(interfaceC25297H instanceof InterfaceC25297H.c)) {
                throw new C8537n();
            }
            Bundle arguments = getArguments();
            if (arguments == null) {
                return;
            }
            arguments.remove("intent_key_filter_by_entity");
            arguments.putInt("launchMode", 0);
            arguments.putBoolean("intent_key_library_downloaded_music", false);
            m15607y1().withArguments(arguments);
            m15607y1().reloadData();
            return;
        }
        List<C0813s> list = ((InterfaceC25297H.b) interfaceC25297H).f86812a;
        if (album == null || m15607y1().isAddMusicMode().getValue().booleanValue()) {
            return;
        }
        List<MediaEntity> listTracksOfGroup = m15607y1().tracksOfGroup(list);
        MediaEntity mediaEntity = (MediaEntity) C10083v.m14448d0(listTracksOfGroup);
        String id2 = mediaEntity != null ? mediaEntity.getId() : null;
        if (mediaEntity == null || id2 == null) {
            Objects.toString(C10083v.m14448d0(list));
            return;
        }
        listTracksOfGroup.size();
        album.getTitle();
        C21062E c21062eM15608z1 = m15608z1();
        Bundle arguments2 = getArguments();
        boolean z10 = m15607y1().getLaunchMode() == 1;
        c21062eM15608z1.getClass();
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
        C21528a c21528a = new C21528a((MediaEntity[]) listTracksOfGroup.toArray(new MediaEntity[0]), bundle, album);
        BaseActivity baseActivityM16067K = c21062eM15608z1.m16067K();
        C19981l.m26524f(baseActivityM16067K, "getContext(...)");
        C13606L0 c13606l0 = C13606L0.f47246a;
        if (c21528a.getItemCount() == 0) {
            collectionItemView.getTitle();
            return;
        }
        bundle.getLong("medialibrary_pid", 0L);
        collectionItemView.getTitle();
        CollectionItemView itemAtIndex = c21528a.getItemAtIndex(0);
        C13606L0.m17250y(c21528a, itemAtIndex, false, true, baseActivityM16067K, collectionItemView.getRecommendationId(), null, new Pair[0], new C13604K0(baseActivityM16067K, itemAtIndex, collectionItemView, i10), 64);
    }

    /* JADX INFO: renamed from: B1 */
    public final void m15600B1(C0813s c0813s, View view, Album album) {
        Integer numTrackPositionOf = m15607y1().trackPositionOf(c0813s);
        if (numTrackPositionOf != null) {
            int iIntValue = numTrackPositionOf.intValue();
            MediaEntity itemAtPos = m15607y1().getItemAtPos(iIntValue);
            if (view == null || album == null || itemAtPos == null) {
                return;
            }
            m15608z1().m27833M0(album, itemAtPos, view, iIntValue, getArguments());
        }
    }

    /* JADX INFO: renamed from: C1 */
    public final void m15601C1(CollectionItemView collectionItemView) {
        if (isAdded()) {
            String string = getString(R.string.share_album);
            C19981l.m26524f(string, "getString(...)");
            Context context = getContext();
            if (context != null) {
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                HashMap map = new HashMap();
                map.put("kind", EnumC13331b.m16918q(collectionItemView));
                EnumC13331b.m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, collectionItemView.getId(), null, null, map);
            }
            C11649U c11649u = new C11649U();
            Bundle bundle = new Bundle();
            bundle.putSerializable("BUNDLE_KEY_ITEM", collectionItemView);
            bundle.putString("BUNDLE_KEY_TITLE", string);
            c11649u.setArguments(bundle);
            c11649u.show(requireActivity().m12337M(), "ShareSheet");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        C20587f c20587f;
        interfaceC25604n.mo31810P(2025088483);
        InterfaceC3945q interfaceC3945q = (InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i);
        C0260e headerState = m15607y1().getHeaderState();
        C20587f scheme = (C20587f) headerState.f925d.getValue();
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m15607y1().getFooterData(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m15607y1().getSortedViews(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(m15607y1().getResult(), interfaceC25604n);
        interfaceC25604n.mo31810P(1579767428);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C0558f.m1092g(new C9723u0(interfaceC25623t0M16722g, 1), C25567a1.f87906a);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
        interfaceC25604n.mo31804J();
        Album album = (Album) interfaceC25516D1.getValue();
        String id2 = album != null ? album.getId() : null;
        boolean z10 = !(id2 == null || id2.length() == 0);
        Boolean boolValueOf = Boolean.valueOf(z10);
        interfaceC25604n.mo31810P(1579773217);
        boolean zMo31797C = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31797C(interfaceC3945q);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C11180g(interfaceC3945q, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j((Album) interfaceC25516D1.getValue(), interfaceC25604n);
        C6509L lazyListState = C6512O.m8762a(0, interfaceC25604n, 3);
        interfaceC25604n.mo31810P(1579782177);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == obj) {
            objMo31795A3 = new C7752a(this, 1, interfaceC25623t0M1095j);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
        Object objM3c = C0001b.m3c(interfaceC25604n, 1579784643);
        if (objM3c == obj) {
            objM3c = new C5867G2(this, 1, interfaceC25623t0M1095j);
            interfaceC25604n.mo31830t(objM3c);
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objM3c;
        interfaceC25604n.mo31804J();
        C19981l.m26525g(scheme, "scheme");
        interfaceC25604n.mo31810P(261086134);
        boolean zM19309o = ExtensionsKt.m19309o();
        interfaceC25604n.mo31810P(-1920667962);
        boolean zMo31813c = interfaceC25604n.mo31813c(zM19309o) | interfaceC25604n.mo31809O(scheme);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31813c || objMo31795A4 == obj) {
            boolean zM27128d = scheme.m27128d();
            long jM2189c = C1255m.m2189c(scheme.mo27126b());
            C20585d c20585dMo26707a = scheme.mo26707a();
            C20585d.a aVarM27127c = scheme.m27127c();
            long jM2189c2 = C1255m.m2189c(scheme.f66802j);
            C20585d c20585dMo26707a2 = scheme.mo26707a();
            C20585d.a aVarM27127c2 = scheme.m27127c();
            long jM2189c3 = C1255m.m2189c(c20585dMo26707a2.f66776a);
            int i11 = aVarM27127c2.f66788b;
            long jM2189c4 = C1255m.m2189c(i11);
            long jM2189c5 = C1255m.m2189c(i11);
            int i12 = aVarM27127c2.f66789c;
            long jM2189c6 = C1255m.m2189c(i12);
            c20587f = scheme;
            long jM2189c7 = C1255m.m2189c(i12);
            objMo31795A4 = new C5058d(zM27128d, jM2189c, c20585dMo26707a, aVarM27127c, jM2189c2, new C6191z5(new C9934s(jM2189c3, jM2189c6), new C9934s(jM2189c4, jM2189c6), new C9934s(jM2189c5, jM2189c7), new C9934s(jM2189c4, jM2189c6), new C9934s(jM2189c5, jM2189c7), new C9934s(jM2189c5, jM2189c7), new C9934s(C1255m.m2189c(i11), jM2189c6), new C9940y(C1255m.m2189c(c20587f.mo27126b()), C1255m.m2189c(aVarM27127c2.f66790d), C1255m.m2189c(aVarM27127c2.f66791e)), C1255m.m2189c(aVarM27127c2.f66796j), C1255m.m2189c(c20585dMo26707a2.f66783h)));
            interfaceC25604n.mo31830t(objMo31795A4);
        } else {
            c20587f = scheme;
        }
        C5058d c5058d = (C5058d) objMo31795A4;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
        interfaceC25604n.mo31810P(1579791319);
        C20587f c20587f2 = c20587f;
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(c20587f2);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A5 == obj) {
            objMo31795A5 = new C11181h(c20587f2, null);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c20587f2, (InterfaceC21237p) objMo31795A5, interfaceC25604n);
        boolean zBooleanValue = ((Boolean) headerState.f923b.getValue()).booleanValue();
        C19981l.m26525g(lazyListState, "lazyListState");
        interfaceC25604n.mo31810P(-2094839320);
        interfaceC25604n.mo31810P(228179747);
        boolean zMo31809O = interfaceC25604n.mo31809O(lazyListState) | interfaceC25604n.mo31813c(zBooleanValue);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A6 == obj) {
            objMo31795A6 = new C23295e(lazyListState, zBooleanValue);
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        C23295e c23295e = (C23295e) objMo31795A6;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        boolean zM7345a = C5054I.m7345a(interfaceC25604n);
        Boolean boolValueOf2 = Boolean.valueOf(zM7345a);
        interfaceC25604n.mo31810P(1579800463);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31813c(zM7345a);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A7 == obj) {
            objMo31795A7 = new C11182i(zM7345a, null);
            interfaceC25604n.mo31830t(objMo31795A7);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(boolValueOf2, (InterfaceC21237p) objMo31795A7, interfaceC25604n);
        EnumC23093a appBarLayoutStyle = (!zBooleanValue || zM7345a) ? m15607y1().getAppBarLayoutStyle() : EnumC23093a.Overlay;
        Object obj2 = (Album) interfaceC25516D1.getValue();
        interfaceC25604n.mo31810P(1579809068);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(obj2);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A8 == obj) {
            objMo31795A8 = m15607y1().getClassicalHelper().mo26270c((Album) interfaceC25516D1.getValue());
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        String str = (String) objMo31795A8;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1579814054);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(this);
        Object objMo31795A9 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A9 == obj) {
            objMo31795A9 = new C0685d0(this, 4);
            interfaceC25604n.mo31830t(objMo31795A9);
        }
        InterfaceC21222a isOwed = (InterfaceC21222a) objMo31795A9;
        interfaceC25604n.mo31804J();
        C19981l.m26525g(isOwed, "isOwed");
        interfaceC25604n.mo31810P(-770408001);
        interfaceC25604n.mo31810P(-2017830225);
        Object objMo31795A10 = interfaceC25604n.mo31795A();
        if (objMo31795A10 == obj) {
            objMo31795A10 = new C19689g(((Boolean) isOwed.invoke()).booleanValue());
            interfaceC25604n.mo31830t(objMo31795A10);
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        C25520F.m31682b(new C25545P0[]{C5068n.f17233l.mo31680b(c5058d), C5068n.f17229h.mo31680b(this.f40854e), C5068n.f17235n.mo31680b(c23295e.f77862b)}, C1853i.m3073c(-1422796509, true, new C11183j(c20704wM2927m, c5058d, appBarLayoutStyle, z10, str, interfaceC21222a, (C19689g) objMo31795A10, interfaceC21222a2, interfaceC3945q, headerState, c23295e, lazyListState, interfaceC25623t0M28510c, interfaceC25623t0M28510c2), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f40854e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Album";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m15607y1().withArguments(getArguments());
        m15607y1().setAddMusicMode(isAddMusicMode());
        m15607y1().startLibraryStateMachine();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        C2922b c2922b = this.f40855f;
        if (c2922b != null) {
            EnumC1101b.m1809a(c2922b);
        }
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C1004a<Album> c1004a = this.f40853d;
        c1004a.getClass();
        C19132a.m25377f(c1004a);
        C20390b c20390bM26863b = C20390b.m26863b();
        C11185l c11185l = this.f40858j;
        if (c20390bM26863b.m26866e(c11185l)) {
            C20390b.m26863b().m26873l(c11185l);
        }
        AlertDialog alertDialog = this.f40856g;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.f40856g = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNetworkConnectionStateChangeEvent() {
        super.onNetworkConnectionStateChangeEvent();
        m15607y1().onNetworkConnectionChanged();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        m15607y1().onNetworkConnectionChanged();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        if (e10.m3645b() && e10.m3646c() && isAdded()) {
            m15607y1().clearUpsellBanner();
            m15607y1().reloadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C1004a<Album> c1004a = this.f40853d;
        c1004a.getClass();
        C19132a.m25372a(c1004a);
        C20390b c20390bM26863b = C20390b.m26863b();
        C11185l c11185l = this.f40858j;
        if (!c20390bM26863b.m26866e(c11185l)) {
            C20390b.m26863b().m26871j(0, c11185l, true);
        }
        m15607y1().getErrorLiveData().observe(getViewLifecycleOwner(), new AlbumPageFragment$sam$androidx_lifecycle_Observer$0(new C3586s(this, 6)));
        m15607y1().getResult().observe(getViewLifecycleOwner(), new AlbumPageFragment$sam$androidx_lifecycle_Observer$0(new C7958i(this, 4)));
    }

    /* JADX INFO: renamed from: t1 */
    public final void m15602t1(final C3932d c3932d, final Album album, InterfaceC25604n interfaceC25604n, final int i10) {
        String id2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1060382547);
        int i11 = (c25613qMo31819i.mo31797C(c3932d) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(album) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (album == null || (id2 = album.getId()) == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C11195e(this, c3932d, album, i10, 0);
                    return;
                }
                return;
            }
            c25613qMo31819i.mo31810P(-257159071);
            boolean zMo31797C = c25613qMo31819i.mo31797C(album);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C0290M(album, 4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-257156508);
            boolean zMo31809O = c25613qMo31819i.mo31809O(id2) | c25613qMo31819i.mo31797C(album) | c25613qMo31819i.mo31797C(c3932d);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6134r4(id2, album, c3932d, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C1477b.m2528b(c3932d, id2, null, interfaceC21222a, (InterfaceC21222a) objMo31795A2, null, c25613qMo31819i, (i11 & 14) | C13449BR.showDescription, 32);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(c3932d, album, i10) { // from class: com.apple.android.music.collection2.fragment.f

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C3932d f40945b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Album f40946c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i12 = AlbumPageFragment.f40849k;
                    int iM16738m = C13017o.m16738m(1);
                    C3932d c3932d2 = this.f40945b;
                    Album album2 = this.f40946c;
                    this.f40944a.m15602t1(c3932d2, album2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m15603u1(C23295e c23295e, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-276669955);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c23295e) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Boolean bool = (Boolean) c23295e.f77863c.getValue();
            bool.booleanValue();
            c25613qMo31819i.mo31810P(1889830451);
            boolean zMo31797C = ((i11 & 14) == 4) | c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C11174a(c23295e, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11197g(i10, 0, this, c23295e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v1 */
    public final void m15604v1(final C6509L c6509l, final C5559T0 c5559t0, final C1852h c1852h, final C1852h c1852h2, final InterfaceC21237p interfaceC21237p, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z10;
        C23299i c23299i;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1484765224);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c6509l) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5559t0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C5058d c5058dM7359b = C5057c.m7359b(c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m15607y1().getTrackStates(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m15607y1().getNowPlaying(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m15607y1().getQueueCapabilityState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c((InterfaceC4899x0) C19388L0.f62095o.getValue(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c5 = C21844b.m28510c(m15607y1().isAddMusicMode(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(m15607y1().getSelectedTrackIds(), C10087z.f36821a, c25613qMo31819i, 48);
            C0811q c0811q = new C0811q(interfaceC25623t0M28510c2, interfaceC25623t0M28510c3);
            C0812r c0812r = new C0812r(interfaceC25623t0M28510c5, interfaceC25623t0M16721f);
            c25613qMo31819i.mo31810P(1074504158);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C1721l(this, 3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A;
            Object objM3855d = C2448C.m3855d(1074511825, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C0302Z(this);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) objM3855d;
            Object objM3855d2 = C2448C.m3855d(1074516975, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = new C11199i(this);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            InterfaceC21237p interfaceC21237p3 = (InterfaceC21237p) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0M28510c6 = C21844b.m28510c(m15607y1().isPageSettled(), c25613qMo31819i);
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(1074524175);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C7954e(1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 48);
            String highlightedTrackId = m15607y1().getHighlightedTrackId();
            String str = (highlightedTrackId == null || ((Boolean) interfaceC25623t0.getValue()).booleanValue()) ? null : highlightedTrackId;
            c25613qMo31819i.mo31810P(1074528392);
            if (str == null) {
                z10 = false;
                c23299i = null;
            } else {
                C6157v.f20766a.getClass();
                C5559T0 c5559t0M8447g = C6157v.m8447g(true, c25613qMo31819i, 54, 0);
                boolean zBooleanValue = ((Boolean) interfaceC25623t0M28510c6.getValue()).booleanValue();
                c25613qMo31819i.mo31810P(-1874767569);
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5810o(interfaceC25623t0, 5);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1874765809);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C5811p(interfaceC25623t0, 2);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                z10 = false;
                c25613qMo31819i.m31917Y(false);
                c23299i = new C23299i(str, c5559t0M8447g.f18912c, zBooleanValue, interfaceC21222a, (InterfaceC21222a) objMo31795A4);
            }
            c25613qMo31819i.m31917Y(z10);
            InterfaceC25623t0 interfaceC25623t0M28510c7 = C21844b.m28510c(m15607y1().getShowCompleteAlbumRowVisible(), c25613qMo31819i);
            InterfaceC4864g<C9302W<InterfaceC0810p>> trackListFlow = m15607y1().getTrackListFlow();
            boolean zBooleanValue2 = ((Boolean) interfaceC25623t0M28510c4.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(1074569404);
            C1852h c1852hM3073c = ((Boolean) interfaceC25623t0M28510c7.getValue()).booleanValue() ? C1853i.m3073c(1579959190, true, new C11204n(c5058dM7359b, this), c25613qMo31819i) : null;
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C25321o.m31378b(null, c5559t0, c6509l, trackListFlow, interfaceC25623t0M28510c, c0811q, c0812r, zBooleanValue2, c23299i, interfaceC21233l2, interfaceC21237p2, interfaceC21237p3, c1852h, c1852h2, interfaceC21237p, interfaceC21233l, c1852hM3073c, c25613q, (i11 & 112) | C16311C.ENCODING_PCM_32BIT | ((i11 << 6) & 896), (i11 & 896) | 54 | (i11 & 7168) | (57344 & i11) | (i11 & 458752));
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.collection2.fragment.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    int i12 = AlbumPageFragment.f40849k;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f40956a.m15604v1(c6509l, c5559t0, c1852h, c1852h2, interfaceC21237p, interfaceC21233l, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w1 */
    public final void m15605w1(final C0260e c0260e, InterfaceC0088a.a aVar, List<C0564a> list, final C23295e c23295e, final C6509L c6509l, final float f10, final C20704w c20704w, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C23681F c23681f;
        boolean z10;
        int i12;
        String subtitle;
        String title;
        String strM6519r;
        C25672c c25672cM24825b;
        boolean z11;
        C1852h c1852hM3073c;
        int i13;
        C1852h c1852hM3073c2;
        InterfaceC0259d interfaceC0259d;
        Object[] objArr;
        C5559T0 c5559t0M19299e;
        C25613q c25613q;
        C25613q c25613q2;
        InterfaceC0088a.a aVar2;
        InterfaceC25604n.a.C26305a c26305a;
        boolean z12;
        List<C0564a> list2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-454489196);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c0260e) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(aVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23295e) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c6509l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 8388608 : 4194304;
        }
        int i14 = i11;
        if ((i14 & 4793491) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            list2 = list;
            c25613q2 = c25613qMo31819i;
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C5058d c5058dM7359b = C5057c.m7359b(c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) c0260e.f923b.getValue()).booleanValue();
            boolean zM7345a = C5054I.m7345a(c25613qMo31819i);
            if (zM7345a) {
                c25613qMo31819i.mo31810P(1696990751);
                c25613qMo31819i.mo31810P(338904080);
                float f11 = C13449BR.hideDescription;
                C25519E1 c25519e1 = C5068n.f17226e;
                float f12 = 0;
                float f13 = 14;
                C23681F c23681f2 = new C23681F(EnumC23682G.Wide, C25665X.m31994a(((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36270x.m24823d(c25613qMo31819i), 0L, 0L, null, null, 0L, null, 5, 0L, null, null, 0, 16744447), InterfaceC4274c.a.f14532m, C5584e.f18972a, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 46, f11, new C23683H(16, f12, f12, 4, f12, 27), new C23685J(C25665X.m31994a(((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36252f.m24823d(c25613qMo31819i), 0L, 0L, null, null, 0L, null, 5, 0L, null, null, 0, 16744447)), new C23684I(((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36249c, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36251e, 5), new C23704s(32, C13449BR.negativeOptionDrawable, f13), new C23705t(f13, 12), new C23706u(1, f12));
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
                c23681f = c23681f2;
            } else {
                c25613qMo31819i.mo31810P(1697055324);
                c25613qMo31819i.mo31810P(-808310756);
                EnumC23682G enumC23682G = EnumC23682G.Compact;
                C4276e.a aVar3 = InterfaceC4274c.a.f14533n;
                C5584e.c cVar = C5584e.f18976e;
                float f14 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b;
                float f15 = 0;
                C25519E1 c25519e2 = C5068n.f17226e;
                float f16 = 14;
                C23681F c23681f3 = new C23681F(enumC23682G, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36239C.m24823d(c25613qMo31819i), aVar3, cVar, f14, f15, f15, new C23683H(f16, 22, 3, 5, 15, 32), new C23685J(C25665X.m31994a(((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36252f.m24823d(c25613qMo31819i), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, 0, 16744447)), new C23684I(((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36254h, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36258l, 3), new C23704s(68, C13449BR.negativeOptionDrawable, f16), new C23705t(f16, 12), new C23706u(1, 16));
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
                c23681f = c23681f3;
            }
            InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m15607y1().getUpsellBannerTitle(), c25613qMo31819i);
            String str = (String) interfaceC25623t0M28510c.getValue();
            boolean z13 = (str == null || str.length() == 0 || zBooleanValue) ? false : true;
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m15607y1().getActionButtonState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m15607y1().getContainerState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC3945q, c25613qMo31819i);
            c25613qMo31819i.mo31810P(2132972757);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a2) {
                z10 = false;
                objMo31795A = new C11192b(this, 0 == true ? 1 : 0, interfaceC25623t0M1095j);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                z10 = false;
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            Object objM3855d = C2448C.m3855d(2132975608, c25613qMo31819i, z10);
            if (objM3855d == c26305a2) {
                i12 = 2;
                objM3855d = new C0335u(this, i12, interfaceC25623t0M1095j);
                c25613qMo31819i.mo31830t(objM3855d);
            } else {
                i12 = 2;
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objM3855d;
            Object objM3855d2 = C2448C.m3855d(2132978278, c25613qMo31819i, false);
            if (objM3855d2 == c26305a2) {
                objM3855d2 = new C3027l1(this, i12);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC0259d interfaceC0259d2 = (InterfaceC0259d) c0260e.f922a.getValue();
            c25613qMo31819i.mo31810P(2132982592);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a2) {
                objMo31795A2 = C0558f.m1091f(new C0099e(c0260e, 4));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            boolean z14 = ((C0264i) interfaceC25623t0M28510c3.getValue()).f945e;
            boolean z15 = z13;
            boolean zBooleanValue2 = ((Boolean) interfaceC25516D1.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(2132985450);
            boolean zMo31813c = c25613qMo31819i.mo31813c(z14) | c25613qMo31819i.mo31809O(interfaceC0259d2) | c25613qMo31819i.mo31813c(zBooleanValue2);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A3 == c26305a2) {
                objMo31795A3 = new C0261f((interfaceC0259d2 == null || (title = interfaceC0259d2.getTitle()) == null) ? "" : title, (interfaceC0259d2 == null || (subtitle = interfaceC0259d2.getSubtitle()) == null) ? "" : subtitle, ((C0264i) interfaceC25623t0M28510c3.getValue()).f945e, interfaceC0259d2 != null && interfaceC0259d2.isExplicit(), ((Boolean) interfaceC25516D1.getValue()).booleanValue());
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C0261f c0261f = (C0261f) objMo31795A3;
            int i15 = 0;
            Object objM3855d3 = C2448C.m3855d(2132994365, c25613qMo31819i, false);
            if (objM3855d3 == c26305a2) {
                objM3855d3 = new C0258c(new C0100f(this, 5), new C11193c(this, i15, c0260e), interfaceC21222a, interfaceC21222a2, interfaceC21222a3);
                c25613qMo31819i.mo31830t(objM3855d3);
            }
            C0258c c0258c = (C0258c) objM3855d3;
            c25613qMo31819i.m31917Y(false);
            InterfaceC21237p interfaceC21237p = null;
            InterfaceC0259d.a aVar4 = interfaceC0259d2 instanceof InterfaceC0259d.a ? (InterfaceC0259d.a) interfaceC0259d2 : null;
            if (aVar4 == null || !aVar4.f918e) {
                if ((aVar4 != null ? aVar4.f916c : null) == null || aVar4.f917d == null) {
                    if ((aVar4 != null ? aVar4.f916c : null) != null) {
                        c25613qMo31819i.mo31810P(2133037357);
                        c25613qMo31819i.m31917Y(false);
                        strM6519r = aVar4.f916c;
                    } else {
                        c25613qMo31819i.mo31810P(1699689487);
                        c25613qMo31819i.m31917Y(false);
                        strM6519r = aVar4 != null ? aVar4.f917d : null;
                    }
                } else {
                    c25613qMo31819i.mo31810P(2133032488);
                    strM6519r = C4303q.m6519r(R.string.collection_page_caption, new Object[]{aVar4.f916c, aVar4.f917d}, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                strM6519r = C2084W.m3471c(c25613qMo31819i, 2133028047, R.string.upcoming_album, c25613qMo31819i, false);
            }
            Integer audioTraits = interfaceC0259d2 != null ? interfaceC0259d2.getAudioTraits() : null;
            c25613qMo31819i.mo31810P(2133043516);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(context);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A4 == c26305a2) {
                objMo31795A4 = new C0103i(this, 4, context);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C1852h c1852hM3073c3 = C1853i.m3073c(284419521, true, new C11178e(strM6519r, audioTraits, c23681f, C0558f.m1095j((InterfaceC21233l) objMo31795A4, c25613qMo31819i)), c25613qMo31819i);
            String strMo519a = interfaceC0259d2 != null ? interfaceC0259d2.mo519a() : null;
            c25613qMo31819i.mo31810P(2133075848);
            if (strMo519a == null) {
                c25672cM24825b = null;
                z11 = false;
            } else {
                InterfaceC4280i interfaceC4280i = C23680E.f79190a;
                c25613qMo31819i.mo31810P(1582648838);
                c25672cM24825b = C18690c.m24825b(strMo519a, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t, c25613qMo31819i);
                z11 = false;
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.mo31810P(2133080352);
            if (c25672cM24825b == null) {
                c1852hM3073c = null;
            } else {
                c1852hM3073c = C1853i.m3073c(-1425801863, true, new C11179f(c25672cM24825b, c23681f, c0258c), c25613qMo31819i);
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            m15603u1(c23295e, c25613qMo31819i, ((i14 >> 9) & 14) | ((i14 >> 18) & 112));
            String str2 = (String) interfaceC25623t0M28510c.getValue();
            if (str2 == null || !z15 || str2.length() <= 0) {
                str2 = null;
            }
            c25613qMo31819i.mo31810P(2133095673);
            if (str2 == null) {
                c1852hM3073c2 = null;
                i13 = 1;
            } else {
                i13 = 1;
                c1852hM3073c2 = C1853i.m3073c(2002264830, true, new C11177d(str2, c5058dM7359b, this, interfaceC3945q), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            if (list.isEmpty()) {
                c25613qMo31819i.mo31810P(1702824486);
                C6157v.f20766a.getClass();
                C5559T0 c5559t0M8444d = C6157v.m8444d(0.0f, c25613qMo31819i, 48, i13);
                interfaceC0259d = interfaceC0259d2;
                c5559t0M19299e = ExtensionsKt.m19299e(c5559t0M8444d, 0.0f, f10, 0.0f, 0.0f, c25613qMo31819i, 13);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
                objArr = false;
            } else {
                interfaceC0259d = interfaceC0259d2;
                c25613qMo31819i.mo31810P(1702916835);
                C6157v.f20766a.getClass();
                objArr = false;
                c5559t0M19299e = ExtensionsKt.m19299e(C6157v.m8447g(false, c25613qMo31819i, 48, i13), 0.0f, f10, 0.0f, 0.0f, c25613qMo31819i, 13);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
            }
            C5559T0 c5559t0 = c5559t0M19299e;
            c25613q2 = c25613q;
            C1852h c1852hM3073c4 = C1853i.m3073c(1906144543, true, new C11175b(c0260e, this, interfaceC3945q, c23681f, zBooleanValue, c23295e, c1852hM3073c, c20704w, c5058dM7359b.f17208b, c0258c, c0261f, c1852hM3073c3, interfaceC25623t0M28510c2, interfaceC0259d, c5058dM7359b, zM7345a), c25613q2);
            c25613q2.mo31810P(2133299260);
            aVar2 = aVar;
            if (aVar2 == null) {
                c26305a = c26305a2;
                z12 = false;
            } else {
                c25613q2.mo31810P(-229525041);
                boolean zMo31809O = c25613q2.mo31809O(aVar2) | c25613q2.mo31809O(c5058dM7359b) | c25613q2.mo31809O(c23681f) | c25613q2.mo31809O(context);
                Object objMo31795A5 = c25613q2.mo31795A();
                if (zMo31809O) {
                    c26305a = c26305a2;
                } else {
                    c26305a = c26305a2;
                    if (objMo31795A5 == c26305a) {
                    }
                    interfaceC21237p = (InterfaceC21237p) objMo31795A5;
                    z12 = false;
                    c25613q2.m31917Y(false);
                }
                C1852h c1852h = new C1852h(363179788, new C11176c(c5058dM7359b, c23681f, aVar2, this), true);
                c25613q2.mo31830t(c1852h);
                objMo31795A5 = c1852h;
                interfaceC21237p = (InterfaceC21237p) objMo31795A5;
                z12 = false;
                c25613q2.m31917Y(false);
            }
            InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
            c25613q2.m31917Y(z12);
            c25613q2.mo31810P(2133389179);
            list2 = list;
            boolean zMo31797C2 = c25613q2.mo31797C(list2) | c25613q2.mo31797C(this);
            Object objMo31795A6 = c25613q2.mo31795A();
            if (zMo31797C2 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C6905F(list2, 2, this);
                c25613q2.mo31830t(objMo31795A6);
            }
            c25613q2.m31917Y(z12);
            m15604v1(c6509l, c5559t0, c1852hM3073c2, c1852hM3073c4, interfaceC21237p2, (InterfaceC21233l) objMo31795A6, c25613q2, ((i14 >> 12) & 14) | 3072 | (3670016 & (i14 >> 3)));
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC0088a.a aVar5 = aVar2;
            final List<C0564a> list3 = list2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.collection2.fragment.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).intValue();
                    int i16 = AlbumPageFragment.f40849k;
                    this.f40931a.m15605w1(c0260e, aVar5, list3, c23295e, c6509l, f10, c20704w, interfaceC25604n2, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final void m15606x1(C20704w c20704w, C5058d c5058d, InterfaceC25604n interfaceC25604n, int i10) {
        C5620q c5620q = C5620q.f19077a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2022574262);
        if ((((c25613qMo31819i.mo31809O(c20704w) ? 32 : 16) | i10 | (c25613qMo31819i.mo31809O(c5058d) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5605l.m8222a(C3058w.m4886b(C1727r.m2953c(c5620q.m8229b(), c20704w, EnumC23294d.PageBackground), c5058d.f17208b, C6981a0.f23513a), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11191a(this, c20704w, c5058d, i10, 0);
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final AlbumViewModel m15607y1() {
        return (AlbumViewModel) this.f40850a.getValue();
    }

    /* JADX INFO: renamed from: z1 */
    public final C21062E m15608z1() {
        return (C21062E) this.f40851b.getValue();
    }
}
