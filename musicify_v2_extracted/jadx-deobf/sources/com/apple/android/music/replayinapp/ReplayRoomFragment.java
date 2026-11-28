package com.apple.android.music.replayinapp;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10056H;
import bi.C10076o;
import bi.C10077p;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.viewmodel.C11149c;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.p586ui.modal.C15364B0;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import com.apple.android.music.room2.InterfaceC14612b;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p034Bc.C0348a;
import p064Ck.C0659G;
import p064Ck.C0661I;
import p064Ck.C0673V;
import p064Ck.C0674W;
import p089E1.C0953M;
import p093E5.C0999a;
import p118F9.C1369o;
import p149Gj.C1710a;
import p151H0.C1852h;
import p262M9.C3671p;
import p293O.C4227l;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p388Sa.C5811p;
import p388Sa.C5813r;
import p388Sa.C5815t;
import p388Sa.C5816u;
import p389Sb.C6010a6;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p437V.C6929c;
import p437V.InterfaceC6912M;
import p437V.InterfaceC6950v;
import p437V.InterfaceC6952x;
import p466W8.EnumC7426c;
import p508Yb.AbstractC7972f;
import p529Zb.InterfaceC8260g;
import p568bc.C9927l;
import p581cb.C10182H0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p814p7.C21528a;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p881t8.C23301b;
import p930wa.C24632s0;
import p930wa.C24640w0;
import p930wa.EnumC24597b;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001e\u001a\u00020\u0006*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\u00020\u0006*\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001bH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J%\u00109\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00108\u001a\u00020*H\u0002¢\u0006\u0004\b9\u0010:J'\u0010?\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\"2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u0004\u0018\u00010\u00132\b\u0010E\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001a\u0010W\u001a\u00020V8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z¨\u0006a²\u0006\f\u0010^\u001a\u00020]8\nX\u008a\u0084\u0002²\u0006\u0012\u0010`\u001a\b\u0012\u0004\u0012\u00020%0_8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/replayinapp/ReplayRoomFragment;", "Lcom/apple/android/music/room2/PathRoomFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "type", "LW8/c;", "getGridStyleFromType", "(Ljava/lang/String;Lz0/n;I)LW8/c;", "LU/E;", "title", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "headers", "(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "LV/M;", "(LV/M;Ljava/lang/String;Ljava/lang/String;)V", "", "getOptionsMenuLayout", "()I", "LBa/C$d;", "rememberActionItems", "(Lz0/n;I)Ljava/util/List;", "Landroid/view/MenuItem;", LookupType.ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "indexInShelf", "extras", "onLockupClicked", "(ILjava/util/List;Landroid/os/Bundle;)V", "getMetricPageId", "()Ljava/lang/String;", "getMetricPageType", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "isShuffle", "playTracks", "(Ljava/util/List;Z)V", "tabId", "selectedYear", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "shareAction", "(Ljava/lang/String;ILcom/apple/android/music/replayinapp/a;)V", "Ljava/io/File;", "assetFile", "launchShareBottomSheet", "(Ljava/io/File;)V", "entityType", "getCategoryForPageEvent", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "roomData", "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "shareViewModel$delegate", "Lai/k;", "getShareViewModel", "()Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "shareViewModel", "Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "viewModel", "LZb/g;", "lockupFactory", "LZb/g;", "getLockupFactory", "()LZb/g;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/room2/b;", "roomUiState", "", "accumulator", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReplayRoomFragment extends PathRoomFragment {
    public static final int $stable = 8;
    private static final String TAG = "ReplayRoomFragment";
    private final InterfaceC8260g lockupFactory;
    private ReplayRoomData roomData;

    /* JADX INFO: renamed from: shareViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k shareViewModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k viewModel;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14492b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f49826a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ReplayRoomFragment f49827b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49828c;

        public C14492b(String str, ReplayRoomFragment replayRoomFragment, String str2) {
            this.f49826a = str;
            this.f49827b = replayRoomFragment;
            this.f49828c = str2;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C24640w0.m30678a(0, C5550O0.m8152j(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14), this.f49826a, C14524q.m18820b(this.f49827b.roomData, this.f49828c, interfaceC25604n2), interfaceC25604n2);
                C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.replay_header_bottom_padding)), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14493c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f49830b;

        public C14493c(ArrayList arrayList) {
            this.f49830b = arrayList;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.replay_header_bottom_padding), 6);
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.play_button);
                String strM6520s2 = C4303q.m6520s(interfaceC25604n2, R.string.shuffle);
                interfaceC25604n2.mo31810P(-1943597742);
                ReplayRoomFragment replayRoomFragment = ReplayRoomFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(replayRoomFragment);
                ArrayList arrayList = this.f49830b;
                boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(arrayList);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C2 || objMo31795A == c26305a) {
                    objMo31795A = new C5816u(replayRoomFragment, 1, arrayList);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1943592879);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(replayRoomFragment) | interfaceC25604n2.mo31797C(arrayList);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C10182H0(replayRoomFragment, 4, arrayList);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C6010a6.m8389b(interfaceC4280iM8152j, 0L, null, strM6520s, strM6520s2, R.drawable.button_icon_play, R.drawable.button_icon_shuffle, interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 1769472, 6);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14494d implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f49831a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ReplayRoomFragment f49832b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49833c;

        public C14494d(String str, ReplayRoomFragment replayRoomFragment, String str2) {
            this.f49831a = str;
            this.f49832b = replayRoomFragment;
            this.f49833c = str2;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C4292f c4292f = new C4292f(C0953M.m1665f(interfaceC25604n2, R.dimen.replay_header_bottom_padding) - ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h);
                C4292f c4292f2 = new C4292f(0);
                if (c4292f.compareTo(c4292f2) < 0) {
                    c4292f = c4292f2;
                }
                C24640w0.m30678a(0, C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, c4292f.f14580a, 7), this.f49831a, C14524q.m18820b(this.f49832b.roomData, this.f49833c, interfaceC25604n2), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14495e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14495e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReplayRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14496f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14495e f49835a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14496f(C14495e c14495e) {
            super(0);
            this.f49835a = c14495e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49835a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14497g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49836a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14497g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49836a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49836a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14498h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49837a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14498h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49837a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49837a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14499i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f49839b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14499i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49839b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49839b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ReplayRoomFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14500j extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14500j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReplayRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14501k extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14500j f49841a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14501k(C14500j c14500j) {
            super(0);
            this.f49841a = c14500j;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49841a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14502l extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49842a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14502l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49842a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49842a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayRoomFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14503m extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49843a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14503m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49843a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49843a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ReplayRoomFragment() {
        C14495e c14495e = new C14495e();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C14496f(c14495e));
        C19966H c19966h = C19965G.f64588a;
        this.shareViewModel = C9009a0.m12306a(this, c19966h.mo26494b(ReplayShareViewModel.class), new C14497g(interfaceC8534kM11030a), new C14498h(interfaceC8534kM11030a), new C14499i(interfaceC8534kM11030a));
        C0659G c0659g = new C0659G(this, 10);
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C14501k(new C14500j()));
        this.viewModel = C9009a0.m12306a(this, c19966h.mo26494b(ReplayRoomViewModel.class), new C14502l(interfaceC8534kM11030a2), new C14503m(interfaceC8534kM11030a2), c0659g);
        this.lockupFactory = new C24632s0();
    }

    private final String getCategoryForPageEvent(String entityType) {
        Context context;
        if (C19981l.m26521c(entityType, Type.ARTISTS.getType())) {
            Context context2 = getContext();
            if (context2 != null) {
                return context2.getString(R.string.category_top_artists_by_month);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
            Context context3 = getContext();
            if (context3 != null) {
                return context3.getString(R.string.category_top_artists);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.ALBUMS.getType())) {
            Context context4 = getContext();
            if (context4 != null) {
                return context4.getString(R.string.category_top_albums_by_month);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
            Context context5 = getContext();
            if (context5 != null) {
                return context5.getString(R.string.category_top_albums);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.PLAYLIST_PERIOD_SUMMARIES.getType())) {
            Context context6 = getContext();
            if (context6 != null) {
                return context6.getString(R.string.category_top_playlists);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.PLAYLISTS.getType())) {
            Context context7 = getContext();
            if (context7 != null) {
                return context7.getString(R.string.category_top_playlists_by_month);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.SONGS.getType())) {
            Context context8 = getContext();
            if (context8 != null) {
                return context8.getString(R.string.category_top_songs_by_month);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.SONG_PERIOD_SUMMARIES.getType()) || C19981l.m26521c(entityType, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
            Context context9 = getContext();
            if (context9 != null) {
                return context9.getString(R.string.category_top_songs);
            }
            return null;
        }
        if (C19981l.m26521c(entityType, Type.STATION_PERIOD_SUMMARIES.getType())) {
            Context context10 = getContext();
            if (context10 != null) {
                return context10.getString(R.string.category_top_stations);
            }
            return null;
        }
        if (!C19981l.m26521c(entityType, Type.MUSIC_SUMMARIES_MILESTONES.getType()) || (context = getContext()) == null) {
            return null;
        }
        return context.getString(R.string.category_milestones);
    }

    private final ReplayShareViewModel getShareViewModel() {
        return (ReplayShareViewModel) this.shareViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C6929c headers$lambda$2(InterfaceC6952x item) {
        C19981l.m26525g(item, "$this$item");
        return new C6929c(C1710a.m2888b(item.mo9313a()));
    }

    private final void launchShareBottomSheet(File assetFile) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        showModalBottomSheet(C14524q.m18819a(AppleMusicApplication.C10541a.m15193a(), assetFile, new C0661I(this, 6, assetFile)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchShareBottomSheet$lambda$18(ReplayRoomFragment replayRoomFragment, File file, String platformId) {
        C19981l.m26525g(platformId, "platformId");
        if (replayRoomFragment.isAdded()) {
            AbstractC7972f.dismissModalBottomSheet$default(replayRoomFragment, null, 1, null);
            ReplayShareViewModel shareViewModel = replayRoomFragment.getShareViewModel();
            ActivityC9033t activityC9033tRequireActivity = replayRoomFragment.requireActivity();
            C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
            shareViewModel.shareAssetToPlatform(file, platformId, activityC9033tRequireActivity);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onOptionsItemSelected$lambda$9(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.dismissAlertDialog();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playTracks(List<? extends MediaEntity> entities, boolean isShuffle) {
        C21528a c21528a = new C21528a((MediaEntity[]) entities.toArray(new MediaEntity[0]), null, null);
        CollectionItemView itemAtIndex = c21528a.getItemAtIndex(0);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        C13606L0.m17250y(c21528a, itemAtIndex, isShuffle, false, contextRequireContext, null, null, new Pair[0], null, 256);
    }

    private static final InterfaceC14612b rememberActionItems$lambda$3(InterfaceC25516D1<? extends InterfaceC14612b> interfaceC25516D1) {
        return interfaceC25516D1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List rememberActionItems$lambda$8$lambda$4() {
        return new ArrayList();
    }

    private static final List<C0280C.d> rememberActionItems$lambda$8$lambda$5(InterfaceC8534k<? extends List<C0280C.d>> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionItems$lambda$8$lambda$6(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.onOptionsItemSelected(new MenuItemC12124b0(R.id.share));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionItems$lambda$8$lambda$7(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.onOptionsItemSelected(new MenuItemC12124b0(R.id.add_to_playlist));
        return Unit.f64582a;
    }

    private final void shareAction(String tabId, int selectedYear, EnumC14507a assetKind) {
        String string = requireContext().getString(R.string.replay_share_loading_title);
        C19981l.m26524f(string, "getString(...)");
        showAlertDialog(new C15364B0(string, null, new C0673V(this, 11)));
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ReplayShareViewModel.downloadShareAsset$default(getShareViewModel(), tabId, assetKind, selectedYear, C15564i.m19441x(contextRequireContext) ? EnumC24597b.DARK : EnumC24597b.LIGHT, null, new C5813r(this, 10), new C0674W(this, 7), 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$14(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.dismissAlertDialog();
        replayRoomFragment.getShareViewModel().cancelDownloading();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$16(ReplayRoomFragment replayRoomFragment) {
        Context context = replayRoomFragment.getContext();
        replayRoomFragment.showAlertDialog(new C15412a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C5811p(replayRoomFragment, 12)));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$16$lambda$15(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.dismissAlertDialog();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$17(ReplayRoomFragment replayRoomFragment, File assetFile) {
        C19981l.m26525g(assetFile, "assetFile");
        replayRoomFragment.dismissAlertDialog();
        replayRoomFragment.launchShareBottomSheet(assetFile);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C9165e0.c viewModel_delegate$lambda$0(ReplayRoomFragment replayRoomFragment) {
        ReplayRoomData replayRoomData = replayRoomFragment.roomData;
        return new ReplayRoomViewModel.C14504a(replayRoomData != null ? replayRoomData.getViewId() : null, replayRoomFragment.getPath(), replayRoomFragment.getExtraQueryParams());
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public EnumC7426c getGridStyleFromType(String type, InterfaceC25604n interfaceC25604n, int i10) {
        EnumC7426c enumC7426c;
        C19981l.m26525g(type, "type");
        interfaceC25604n.mo31810P(-208238331);
        if (type.equals(Type.ARTISTS.getType()) || type.equals(Type.ALBUMS.getType()) || type.equals(Type.ALBUM_PERIOD_SUMMARIES.getType()) || type.equals(Type.PLAYLIST_PERIOD_SUMMARIES.getType()) || type.equals(Type.STATION_PERIOD_SUMMARIES.getType())) {
            enumC7426c = EnumC7426c.f25137b;
        } else if (type.equals(Type.SONGS.getType()) || type.equals(Type.SONG_PERIOD_SUMMARIES.getType()) || type.equals(Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType()) || type.equals(Type.ARTIST_PERIOD_SUMMARIES.getType())) {
            enumC7426c = EnumC7426c.edgeToEdge;
        } else {
            enumC7426c = type.equals(Type.MUSIC_SUMMARIES_MILESTONES.getType()) ? EnumC7426c.f25139c : null;
        }
        interfaceC25604n.mo31804J();
        return enumC7426c;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, p508Yb.AbstractC7975i
    public InterfaceC8260g getLockupFactory() {
        return this.lockupFactory;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageId() {
        Object objValueOf;
        ReplayRoomData replayRoomData = this.roomData;
        if ((replayRoomData != null ? replayRoomData.getSelectedMonth() : null) != null) {
            Locale locale = Locale.getDefault();
            ReplayRoomData replayRoomData2 = this.roomData;
            String str = String.format(locale, "%02d", Arrays.copyOf(new Object[]{replayRoomData2 != null ? replayRoomData2.getSelectedMonth() : null}, 1));
            ReplayRoomData replayRoomData3 = this.roomData;
            objValueOf = (replayRoomData3 != null ? Integer.valueOf(replayRoomData3.getSelectedYear()) : null) + str;
        } else {
            ReplayRoomData replayRoomData4 = this.roomData;
            objValueOf = replayRoomData4 != null ? Integer.valueOf(replayRoomData4.getSelectedYear()) : null;
        }
        Context context = getContext();
        if (context == null) {
            return null;
        }
        ReplayRoomData replayRoomData5 = this.roomData;
        return context.getString(R.string.replay_drill_in_page_id, objValueOf, getCategoryForPageEvent(replayRoomData5 != null ? replayRoomData5.getEntityType() : null));
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return "Replay";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getOptionsMenuLayout() {
        return R.menu.replay_menu;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public void headers(InterfaceC6502E interfaceC6502E, String str, String str2, List<? extends MediaEntity> list) {
        ArrayList arrayList;
        MediaEntity mediaEntityUnwrapEntity;
        C19981l.m26525g(interfaceC6502E, "<this>");
        InterfaceC6502E.m8744f(interfaceC6502E, null, new C1852h(-2011020027, new C14492b(str, this, str2), true), 3);
        ReplayRoomData replayRoomData = this.roomData;
        if (!C19981l.m26521c(replayRoomData != null ? replayRoomData.getViewId() : null, BaseProfileEpoxyController.TOP_SONGS)) {
            ReplayRoomData replayRoomData2 = this.roomData;
            if (!C19981l.m26521c(replayRoomData2 != null ? replayRoomData2.getViewId() : null, "top-song-by-month")) {
                ReplayRoomData replayRoomData3 = this.roomData;
                if (!C19981l.m26521c(replayRoomData3 != null ? replayRoomData3.getViewId() : null, "top-songs-for-months")) {
                    return;
                }
            }
        }
        if (list != null) {
            List<? extends MediaEntity> list2 = list;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
            for (MediaEntity mediaEntity : list2) {
                MusicSummaries musicSummaries = mediaEntity instanceof MusicSummaries ? (MusicSummaries) mediaEntity : null;
                if (musicSummaries != null && (mediaEntityUnwrapEntity = musicSummaries.unwrapEntity()) != null) {
                    mediaEntity = mediaEntityUnwrapEntity;
                }
                arrayList2.add(mediaEntity);
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (obj instanceof Song) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        InterfaceC6502E.m8744f(interfaceC6502E, null, new C1852h(879154043, new C14493c(arrayList), true), 3);
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.roomData = arguments != null ? (ReplayRoomData) ExtensionsKt.m19304j(arguments, "intent_key_room_data", ReplayRoomData.class) : null;
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C19981l.m26525g(inflater, "inflater");
        pushPlayActivityFeatureName("Replay");
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // p508Yb.AbstractC7975i
    public void onLockupClicked(int indexInShelf, List<? extends MediaEntity> entities, Bundle extras) {
        Integer selectedMonth;
        C19981l.m26525g(entities, "entities");
        MediaEntity mediaEntity = entities.get(indexInShelf);
        if (mediaEntity instanceof MusicSummariesMilestones) {
            ReplayRoomData replayRoomData = this.roomData;
            String tabId = replayRoomData != null ? replayRoomData.getTabId() : null;
            ReplayRoomData replayRoomData2 = this.roomData;
            Integer numValueOf = replayRoomData2 != null ? Integer.valueOf(replayRoomData2.getSelectedYear()) : null;
            ReplayRoomData replayRoomData3 = this.roomData;
            C14524q.m18822d(C0953M.m1666g(this), (MusicSummariesMilestones) mediaEntity, tabId, numValueOf, replayRoomData3 != null ? replayRoomData3.getSelectedMonth() : null);
            return;
        }
        Bundle bundle = new Bundle();
        if (extras != null) {
            bundle.putAll(extras);
        }
        ReplayRoomData replayRoomData4 = this.roomData;
        bundle.putString("intent_key_tab_id", replayRoomData4 != null ? replayRoomData4.getTabId() : null);
        ReplayRoomData replayRoomData5 = this.roomData;
        if (replayRoomData5 != null) {
            bundle.putInt("intent_key_selected_year", replayRoomData5.getSelectedYear());
        }
        ReplayRoomData replayRoomData6 = this.roomData;
        if (replayRoomData6 != null && (selectedMonth = replayRoomData6.getSelectedMonth()) != null) {
            bundle.putInt("intent_key_selected_month", selectedMonth.intValue());
        }
        Unit unit = Unit.f64582a;
        super.onLockupClicked(indexInShelf, entities, bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public boolean onOptionsItemSelected(MenuItem item) {
        MediaEntity mediaEntityUnwrapEntity;
        int i10 = 10;
        C19981l.m26525g(item, "item");
        int itemId = item.getItemId();
        if (itemId != R.id.add_to_playlist) {
            if (itemId != R.id.share) {
                return super.onOptionsItemSelected(item);
            }
            ReplayRoomData replayRoomData = this.roomData;
            String tabId = replayRoomData != null ? replayRoomData.getTabId() : null;
            ReplayRoomData replayRoomData2 = this.roomData;
            Integer numValueOf = replayRoomData2 != null ? Integer.valueOf(replayRoomData2.getSelectedYear()) : null;
            ReplayRoomData replayRoomData3 = this.roomData;
            EnumC14507a assetKind = replayRoomData3 != null ? replayRoomData3.getAssetKind() : null;
            Objects.toString(assetKind);
            if (tabId == null || numValueOf == null || assetKind == null) {
                Context context = getContext();
                showAlertDialog(new C15412a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C0999a(this, i10)));
            } else {
                shareAction(tabId, numValueOf.intValue(), assetKind);
            }
            EnumC13331b.m16905L(requireContext(), getMetricPageId());
            return true;
        }
        InterfaceC14612b value = getViewModel().getRoomUiStateFlow().getValue();
        if (value instanceof InterfaceC14612b.c) {
            List<MediaEntity> list = ((InterfaceC14612b.c) value).f50058d;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            for (MediaEntity mediaEntity : list) {
                MusicSummaries musicSummaries = mediaEntity instanceof MusicSummaries ? (MusicSummaries) mediaEntity : null;
                if (musicSummaries != null && (mediaEntityUnwrapEntity = musicSummaries.unwrapEntity()) != null) {
                    mediaEntity = mediaEntityUnwrapEntity;
                }
                arrayList.add(mediaEntity);
            }
            ActivityC9033t activityC9033tRequireActivity = requireActivity();
            C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
            if (!C1369o.m2323t()) {
                C11931r.m16059u0(activityC9033tRequireActivity);
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("intent_destination_id", R.id.action_select_playlist);
            DialogHostFragmentKt.m15259b(bundle);
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
            Playlist playlist = new Playlist();
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            int i11 = 0;
            for (Object obj : arrayList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                arrayList2.add(new kotlin.Pair(String.valueOf(i11), MediaEntity.toCollectionItemView$default((MediaEntity) obj, null, 1, null)));
                i11 = i12;
            }
            playlist.setChildren(C10056H.m14330y(arrayList2));
            bundle.putSerializable("intent_key_add_item_to_playlist", playlist);
            bundle.putBoolean("intent_key_is_adding_multiple_items_to_playlist", true);
            bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
            bundle.putInt("startExitTransition", R.anim.activity_hold);
            bundle.putInt("finishEnterTransition", R.anim.activity_hold);
            bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
            bundle.putInt("intent_key_fragments_to_pop", 1);
            HashMap<String, Object> actionDetail = ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST.getActionDetail();
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            EnumC13331b.m16921t(activityC9033tRequireActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, null, null, actionDetail);
            C3671p.m5699p(C0953M.m1666g(this), R.id.action_select_playlist, bundle, null, null, 12);
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13332c.m16938i(this, null);
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        getViewModel().reloadPage();
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public List<C0280C.d> rememberActionItems(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1159588033);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(getViewModel().getRoomUiStateFlow(), interfaceC25604n);
        Resources resources = (Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
        boolean z10 = rememberActionItems$lambda$3(interfaceC25623t0M28510c) instanceof InterfaceC14612b.c;
        interfaceC25604n.mo31810P(607951496);
        boolean zMo31813c = interfaceC25604n.mo31813c(z10) | interfaceC25604n.mo31809O(resources);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
            C8543t c8543tM11031b = C8535l.m11031b(new C11149c(2));
            ReplayRoomData replayRoomData = this.roomData;
            String entityType = replayRoomData != null ? replayRoomData.getEntityType() : null;
            if (!C19981l.m26521c(entityType, Type.PLAYLIST_PERIOD_SUMMARIES.getType()) && !C19981l.m26521c(entityType, Type.STATION_PERIOD_SUMMARIES.getType()) && !C19981l.m26521c(entityType, Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                List<C0280C.d> listRememberActionItems$lambda$8$lambda$5 = rememberActionItems$lambda$8$lambda$5(c8543tM11031b);
                String string = resources.getString(R.string.share);
                C19981l.m26524f(string, "getString(...)");
                listRememberActionItems$lambda$8$lambda$5.add(new C0280C.d(string, R.drawable.ic_actionsheet_share, null, null, new C5815t(this, 10), 12));
            }
            if (rememberActionItems$lambda$3(interfaceC25623t0M28510c) instanceof InterfaceC14612b.c) {
                ReplayRoomData replayRoomData2 = this.roomData;
                String entityType2 = replayRoomData2 != null ? replayRoomData2.getEntityType() : null;
                if (C19981l.m26521c(entityType2, Type.SONGS.getType()) || C19981l.m26521c(entityType2, Type.SONG_PERIOD_SUMMARIES.getType()) || C19981l.m26521c(entityType2, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
                    List<C0280C.d> listRememberActionItems$lambda$8$lambda$6 = rememberActionItems$lambda$8$lambda$5(c8543tM11031b);
                    String string2 = resources.getString(R.string.add_to_playlist);
                    C19981l.m26524f(string2, "getString(...)");
                    listRememberActionItems$lambda$8$lambda$6.add(new C0280C.d(string2, R.drawable.toolbar_new_playlist, null, null, new C4227l(this, 10), 12));
                }
            }
            objMo31795A = c8543tM11031b.isInitialized() ? rememberActionItems$lambda$8$lambda$5(c8543tM11031b) : null;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        List<C0280C.d> list = (List) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return list;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public ReplayRoomViewModel getViewModel() {
        return (ReplayRoomViewModel) this.viewModel.getValue();
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public void headers(InterfaceC6912M interfaceC6912M, String str, String str2) {
        C19981l.m26525g(interfaceC6912M, "<this>");
        InterfaceC6912M.m9301c(interfaceC6912M, null, new C0348a(11), new C1852h(979825946, new C14494d(str, this, str2), true), 5);
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}
