package com.apple.android.music.replayinapp;

import Ba.C;
import Ck.I;
import Ck.V;
import Ck.W;
import E1.M;
import Gj.C1149a;
import O.C1760l;
import S.C2062f1;
import S.O0;
import Sa.C2142p;
import Sa.C2145t;
import Sa.C2146u;
import Sb.a6;
import U.E;
import U.InterfaceC2404d;
import V.C2512c;
import V.InterfaceC2530v;
import V.InterfaceC2532x;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.L0;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.ui.modal.B0;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.utils.C4153i;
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
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.t;
import p057cb.H0;
import p456wa.EnumC6668b;
import p456wa.s0;
import p456wa.w0;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001e\u001a\u00020\u0006*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\u00020\u0006*\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001bH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J%\u00109\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00108\u001a\u00020*H\u0002¢\u0006\u0004\b9\u0010:J'\u0010?\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\"2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u0004\u0018\u00010\u00132\b\u0010E\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001a\u0010W\u001a\u00020V8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z¨\u0006a²\u0006\f\u0010^\u001a\u00020]8\nX\u008a\u0084\u0002²\u0006\u0012\u0010`\u001a\b\u0012\u0004\u0012\u00020%0_8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayRoomFragment;", "Lcom/apple/android/music/room2/PathRoomFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "type", "LW8/c;", "getGridStyleFromType", "(Ljava/lang/String;Lz0/n;I)LW8/c;", "LU/E;", "title", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "headers", "(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "LV/M;", "(LV/M;Ljava/lang/String;Ljava/lang/String;)V", "", "getOptionsMenuLayout", "()I", "LBa/C$d;", "rememberActionItems", "(Lz0/n;I)Ljava/util/List;", "Landroid/view/MenuItem;", LookupType.ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "indexInShelf", "extras", "onLockupClicked", "(ILjava/util/List;Landroid/os/Bundle;)V", "getMetricPageId", "()Ljava/lang/String;", "getMetricPageType", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "isShuffle", "playTracks", "(Ljava/util/List;Z)V", "tabId", "selectedYear", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "shareAction", "(Ljava/lang/String;ILcom/apple/android/music/replayinapp/a;)V", "Ljava/io/File;", "assetFile", "launchShareBottomSheet", "(Ljava/io/File;)V", "entityType", "getCategoryForPageEvent", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "roomData", "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "shareViewModel$delegate", "Lai/k;", "getShareViewModel", "()Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "shareViewModel", "Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "viewModel", "LZb/g;", "lockupFactory", "LZb/g;", "getLockupFactory", "()LZb/g;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/room2/b;", "roomUiState", "", "accumulator", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayRoomFragment extends PathRoomFragment {
    public static final int $stable = 8;
    private static final String TAG = "ReplayRoomFragment";
    private final Zb.g lockupFactory;
    private ReplayRoomData roomData;

    /* JADX INFO: renamed from: shareViewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k shareViewModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ReplayRoomFragment f48469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48470c;

        public b(String str, ReplayRoomFragment replayRoomFragment, String str2) {
            this.f48468a = str;
            this.f48469b = replayRoomFragment;
            this.f48470c = str2;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                w0.a(0, O0.j(aVar, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14), this.f48468a, q.b(this.f48469b.roomData, this.f48470c, interfaceC6988n2), interfaceC6988n2);
                M.c(C2062f1.f(aVar, M.f(interfaceC6988n2, R.dimen.replay_header_bottom_padding)), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f48472b;

        public c(ArrayList arrayList) {
            this.f48472b = arrayList;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarJ = O0.j(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 0.0f, M.f(interfaceC6988n2, R.dimen.replay_header_bottom_padding), 6);
                String strS = O1.q.s(interfaceC6988n2, R.string.play_button);
                String strS2 = O1.q.s(interfaceC6988n2, R.string.shuffle);
                interfaceC6988n2.P(-1943597742);
                ReplayRoomFragment replayRoomFragment = ReplayRoomFragment.this;
                boolean zC = interfaceC6988n2.C(replayRoomFragment);
                ArrayList arrayList = this.f48472b;
                boolean zC2 = zC | interfaceC6988n2.C(arrayList);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC2 || objA == c0912a) {
                    objA = new C2146u(replayRoomFragment, 1, arrayList);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar = (p308oi.a) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1943592879);
                boolean zC3 = interfaceC6988n2.C(replayRoomFragment) | interfaceC6988n2.C(arrayList);
                Object objA2 = interfaceC6988n2.A();
                if (zC3 || objA2 == c0912a) {
                    objA2 = new H0(replayRoomFragment, 4, arrayList);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                a6.b(iVarJ, 0L, null, strS, strS2, R.drawable.button_icon_play, R.drawable.button_icon_shuffle, aVar, (p308oi.a) objA2, interfaceC6988n2, 1769472, 6);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ReplayRoomFragment f48474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48475c;

        public d(String str, ReplayRoomFragment replayRoomFragment, String str2) {
            this.f48473a = str;
            this.f48474b = replayRoomFragment;
            this.f48475c = str2;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                O1.f fVar = new O1.f(M.f(interfaceC6988n2, R.dimen.replay_header_bottom_padding) - ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35823h);
                O1.f fVar2 = new O1.f(0);
                if (fVar.compareTo(fVar2) < 0) {
                    fVar = fVar2;
                }
                w0.a(0, O0.j(aVar, 0.0f, 0.0f, 0.0f, fVar.f14397a, 7), this.f48473a, q.b(this.f48474b.roomData, this.f48475c, interfaceC6988n2), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReplayRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f48477a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f48477a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48477a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48478a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f48478a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48478a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48479a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f48479a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48479a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48481b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f48481b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48481b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ReplayRoomFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReplayRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f48483a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(j jVar) {
            super(0);
            this.f48483a = jVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48483a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48484a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f48484a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48484a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48485a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f48485a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48485a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ReplayRoomFragment() {
        e eVar = new e();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new f(eVar));
        H h3 = G.f62970a;
        this.shareViewModel = a0.a(this, h3.b(ReplayShareViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
        Ck.G g10 = new Ck.G(this, 10);
        p020ai.k kVarA2 = p020ai.l.a(mVar, new k(new j()));
        this.viewModel = a0.a(this, h3.b(ReplayRoomViewModel.class), new l(kVarA2), new m(kVarA2), g10);
        this.lockupFactory = new s0();
    }

    private final String getCategoryForPageEvent(String entityType) {
        Context context;
        if (kotlin.jvm.internal.l.c(entityType, Type.ARTISTS.getType())) {
            Context context2 = getContext();
            if (context2 != null) {
                return context2.getString(R.string.category_top_artists_by_month);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
            Context context3 = getContext();
            if (context3 != null) {
                return context3.getString(R.string.category_top_artists);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.ALBUMS.getType())) {
            Context context4 = getContext();
            if (context4 != null) {
                return context4.getString(R.string.category_top_albums_by_month);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
            Context context5 = getContext();
            if (context5 != null) {
                return context5.getString(R.string.category_top_albums);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.PLAYLIST_PERIOD_SUMMARIES.getType())) {
            Context context6 = getContext();
            if (context6 != null) {
                return context6.getString(R.string.category_top_playlists);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.PLAYLISTS.getType())) {
            Context context7 = getContext();
            if (context7 != null) {
                return context7.getString(R.string.category_top_playlists_by_month);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.SONGS.getType())) {
            Context context8 = getContext();
            if (context8 != null) {
                return context8.getString(R.string.category_top_songs_by_month);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.SONG_PERIOD_SUMMARIES.getType()) || kotlin.jvm.internal.l.c(entityType, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
            Context context9 = getContext();
            if (context9 != null) {
                return context9.getString(R.string.category_top_songs);
            }
            return null;
        }
        if (kotlin.jvm.internal.l.c(entityType, Type.STATION_PERIOD_SUMMARIES.getType())) {
            Context context10 = getContext();
            if (context10 != null) {
                return context10.getString(R.string.category_top_stations);
            }
            return null;
        }
        if (!kotlin.jvm.internal.l.c(entityType, Type.MUSIC_SUMMARIES_MILESTONES.getType()) || (context = getContext()) == null) {
            return null;
        }
        return context.getString(R.string.category_milestones);
    }

    private final ReplayShareViewModel getShareViewModel() {
        return (ReplayShareViewModel) this.shareViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2512c headers$lambda$2(InterfaceC2532x item) {
        kotlin.jvm.internal.l.g(item, "$this$item");
        return new C2512c(C1149a.b(item.a()));
    }

    private final void launchShareBottomSheet(File assetFile) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        showModalBottomSheet(q.a(AppleMusicApplication.a.a(), assetFile, new I(this, 6, assetFile)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchShareBottomSheet$lambda$18(ReplayRoomFragment replayRoomFragment, File file, String platformId) {
        kotlin.jvm.internal.l.g(platformId, "platformId");
        if (replayRoomFragment.isAdded()) {
            Yb.f.dismissModalBottomSheet$default(replayRoomFragment, null, 1, null);
            ReplayShareViewModel shareViewModel = replayRoomFragment.getShareViewModel();
            ActivityC2871t activityC2871tRequireActivity = replayRoomFragment.requireActivity();
            kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
            shareViewModel.shareAssetToPlatform(file, platformId, activityC2871tRequireActivity);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onOptionsItemSelected$lambda$9(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.dismissAlertDialog();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playTracks(List<? extends MediaEntity> entities, boolean isShuffle) {
        p318p7.a aVar = new p318p7.a((MediaEntity[]) entities.toArray(new MediaEntity[0]), null, null);
        CollectionItemView itemAtIndex = aVar.getItemAtIndex(0);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        L0.y(aVar, itemAtIndex, isShuffle, false, contextRequireContext, null, null, new Pair[0], null, 256);
    }

    private static final com.apple.android.music.room2.b rememberActionItems$lambda$3(D1<? extends com.apple.android.music.room2.b> d10) {
        return d10.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List rememberActionItems$lambda$8$lambda$4() {
        return new ArrayList();
    }

    private static final List<C.d> rememberActionItems$lambda$8$lambda$5(p020ai.k<? extends List<C.d>> kVar) {
        return kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionItems$lambda$8$lambda$6(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.onOptionsItemSelected(new MenuItemC3531b0(R.id.share));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionItems$lambda$8$lambda$7(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.onOptionsItemSelected(new MenuItemC3531b0(R.id.add_to_playlist));
        return Unit.f62964a;
    }

    private final void shareAction(String tabId, int selectedYear, a assetKind) {
        String string = requireContext().getString(R.string.replay_share_loading_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        showAlertDialog(new B0(string, null, new V(this, 11)));
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        ReplayShareViewModel.downloadShareAsset$default(getShareViewModel(), tabId, assetKind, selectedYear, C4153i.x(contextRequireContext) ? EnumC6668b.DARK : EnumC6668b.LIGHT, null, new Sa.r(this, 10), new W(this, 7), 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$14(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.dismissAlertDialog();
        replayRoomFragment.getShareViewModel().cancelDownloading();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$16(ReplayRoomFragment replayRoomFragment) {
        Context context = replayRoomFragment.getContext();
        replayRoomFragment.showAlertDialog(new C4086a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C2142p(replayRoomFragment, 12)));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$16$lambda$15(ReplayRoomFragment replayRoomFragment) {
        replayRoomFragment.dismissAlertDialog();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAction$lambda$17(ReplayRoomFragment replayRoomFragment, File assetFile) {
        kotlin.jvm.internal.l.g(assetFile, "assetFile");
        replayRoomFragment.dismissAlertDialog();
        replayRoomFragment.launchShareBottomSheet(assetFile);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0.c viewModel_delegate$lambda$0(ReplayRoomFragment replayRoomFragment) {
        ReplayRoomData replayRoomData = replayRoomFragment.roomData;
        return new ReplayRoomViewModel.a(replayRoomData != null ? replayRoomData.getViewId() : null, replayRoomFragment.getPath(), replayRoomFragment.getExtraQueryParams());
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public W8.c getGridStyleFromType(String type, InterfaceC6988n interfaceC6988n, int i10) {
        W8.c cVar;
        kotlin.jvm.internal.l.g(type, "type");
        interfaceC6988n.P(-208238331);
        if (type.equals(Type.ARTISTS.getType()) || type.equals(Type.ALBUMS.getType()) || type.equals(Type.ALBUM_PERIOD_SUMMARIES.getType()) || type.equals(Type.PLAYLIST_PERIOD_SUMMARIES.getType()) || type.equals(Type.STATION_PERIOD_SUMMARIES.getType())) {
            cVar = W8.c.f24807b;
        } else if (type.equals(Type.SONGS.getType()) || type.equals(Type.SONG_PERIOD_SUMMARIES.getType()) || type.equals(Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType()) || type.equals(Type.ARTIST_PERIOD_SUMMARIES.getType())) {
            cVar = W8.c.edgeToEdge;
        } else {
            cVar = type.equals(Type.MUSIC_SUMMARIES_MILESTONES.getType()) ? W8.c.f24809c : null;
        }
        interfaceC6988n.J();
        return cVar;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, Yb.i
    public Zb.g getLockupFactory() {
        return this.lockupFactory;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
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

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageType() {
        return "Replay";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getOptionsMenuLayout() {
        return R.menu.replay_menu;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public void headers(E e10, String str, String str2, List<? extends MediaEntity> list) {
        ArrayList arrayList;
        MediaEntity mediaEntityUnwrapEntity;
        kotlin.jvm.internal.l.g(e10, "<this>");
        E.f(e10, null, new H0.h(-2011020027, new b(str, this, str2), true), 3);
        ReplayRoomData replayRoomData = this.roomData;
        if (!kotlin.jvm.internal.l.c(replayRoomData != null ? replayRoomData.getViewId() : null, BaseProfileEpoxyController.TOP_SONGS)) {
            ReplayRoomData replayRoomData2 = this.roomData;
            if (!kotlin.jvm.internal.l.c(replayRoomData2 != null ? replayRoomData2.getViewId() : null, "top-song-by-month")) {
                ReplayRoomData replayRoomData3 = this.roomData;
                if (!kotlin.jvm.internal.l.c(replayRoomData3 != null ? replayRoomData3.getViewId() : null, "top-songs-for-months")) {
                    return;
                }
            }
        }
        if (list != null) {
            List<? extends MediaEntity> list2 = list;
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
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
        E.f(e10, null, new H0.h(879154043, new c(arrayList), true), 3);
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.roomData = arguments != null ? (ReplayRoomData) ExtensionsKt.j(arguments, "intent_key_room_data", ReplayRoomData.class) : null;
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        pushPlayActivityFeatureName("Replay");
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // Yb.i
    public void onLockupClicked(int indexInShelf, List<? extends MediaEntity> entities, Bundle extras) {
        Integer selectedMonth;
        kotlin.jvm.internal.l.g(entities, "entities");
        MediaEntity mediaEntity = entities.get(indexInShelf);
        if (mediaEntity instanceof MusicSummariesMilestones) {
            ReplayRoomData replayRoomData = this.roomData;
            String tabId = replayRoomData != null ? replayRoomData.getTabId() : null;
            ReplayRoomData replayRoomData2 = this.roomData;
            Integer numValueOf = replayRoomData2 != null ? Integer.valueOf(replayRoomData2.getSelectedYear()) : null;
            ReplayRoomData replayRoomData3 = this.roomData;
            q.d(M.g(this), (MusicSummariesMilestones) mediaEntity, tabId, numValueOf, replayRoomData3 != null ? replayRoomData3.getSelectedMonth() : null);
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
        Unit unit = Unit.f62964a;
        super.onLockupClicked(indexInShelf, entities, bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(MenuItem item) {
        MediaEntity mediaEntityUnwrapEntity;
        int i10 = 10;
        kotlin.jvm.internal.l.g(item, "item");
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
            a assetKind = replayRoomData3 != null ? replayRoomData3.getAssetKind() : null;
            Objects.toString(assetKind);
            if (tabId == null || numValueOf == null || assetKind == null) {
                Context context = getContext();
                showAlertDialog(new C4086a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new E5.a(this, i10)));
            } else {
                shareAction(tabId, numValueOf.intValue(), assetKind);
            }
            com.apple.android.music.metrics.b.L(requireContext(), getMetricPageId());
            return true;
        }
        com.apple.android.music.room2.b value = getViewModel().getRoomUiStateFlow().getValue();
        if (value instanceof com.apple.android.music.room2.b.c) {
            List<MediaEntity> list = ((com.apple.android.music.room2.b.c) value).f48697d;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
            for (MediaEntity mediaEntity : list) {
                MusicSummaries musicSummaries = mediaEntity instanceof MusicSummaries ? (MusicSummaries) mediaEntity : null;
                if (musicSummaries != null && (mediaEntityUnwrapEntity = musicSummaries.unwrapEntity()) != null) {
                    mediaEntity = mediaEntityUnwrapEntity;
                }
                arrayList.add(mediaEntity);
            }
            ActivityC2871t activityC2871tRequireActivity = requireActivity();
            kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
            if (!F9.o.t()) {
                com.apple.android.music.common.r.u0(activityC2871tRequireActivity);
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("intent_destination_id", R.id.action_select_playlist);
            DialogHostFragmentKt.b(bundle);
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
            Playlist playlist = new Playlist();
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            int i11 = 0;
            for (Object obj : arrayList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                arrayList2.add(new kotlin.Pair(String.valueOf(i11), MediaEntity.toCollectionItemView$default((MediaEntity) obj, null, 1, null)));
                i11 = i12;
            }
            playlist.setChildren(p042bi.H.y(arrayList2));
            bundle.putSerializable("intent_key_add_item_to_playlist", playlist);
            bundle.putBoolean("intent_key_is_adding_multiple_items_to_playlist", true);
            bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
            bundle.putInt("startExitTransition", R.anim.activity_hold);
            bundle.putInt("finishEnterTransition", R.anim.activity_hold);
            bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
            bundle.putInt("intent_key_fragments_to_pop", 1);
            HashMap<String, Object> actionDetail = ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST.getActionDetail();
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            com.apple.android.music.metrics.b.t(activityC2871tRequireActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, null, null, actionDetail);
            M9.p.p(M.g(this), R.id.action_select_playlist, bundle, null, null, 12);
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.c.i(this, null);
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        getViewModel().reloadPage();
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public List<C.d> rememberActionItems(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1159588033);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(getViewModel().getRoomUiStateFlow(), interfaceC6988n);
        Resources resources = (Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c);
        boolean z10 = rememberActionItems$lambda$3(interfaceC7000t0C) instanceof com.apple.android.music.room2.b.c;
        interfaceC6988n.P(607951496);
        boolean zC = interfaceC6988n.c(z10) | interfaceC6988n.O(resources);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            t tVarB = p020ai.l.b(new com.apple.android.music.collection.mediaapi.viewmodel.c(2));
            ReplayRoomData replayRoomData = this.roomData;
            String entityType = replayRoomData != null ? replayRoomData.getEntityType() : null;
            if (!kotlin.jvm.internal.l.c(entityType, Type.PLAYLIST_PERIOD_SUMMARIES.getType()) && !kotlin.jvm.internal.l.c(entityType, Type.STATION_PERIOD_SUMMARIES.getType()) && !kotlin.jvm.internal.l.c(entityType, Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                List<C.d> listRememberActionItems$lambda$8$lambda$5 = rememberActionItems$lambda$8$lambda$5(tVarB);
                String string = resources.getString(R.string.share);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                listRememberActionItems$lambda$8$lambda$5.add(new C.d(string, R.drawable.ic_actionsheet_share, null, null, new C2145t(this, 10), 12));
            }
            if (rememberActionItems$lambda$3(interfaceC7000t0C) instanceof com.apple.android.music.room2.b.c) {
                ReplayRoomData replayRoomData2 = this.roomData;
                String entityType2 = replayRoomData2 != null ? replayRoomData2.getEntityType() : null;
                if (kotlin.jvm.internal.l.c(entityType2, Type.SONGS.getType()) || kotlin.jvm.internal.l.c(entityType2, Type.SONG_PERIOD_SUMMARIES.getType()) || kotlin.jvm.internal.l.c(entityType2, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
                    List<C.d> listRememberActionItems$lambda$8$lambda$6 = rememberActionItems$lambda$8$lambda$5(tVarB);
                    String string2 = resources.getString(R.string.add_to_playlist);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    listRememberActionItems$lambda$8$lambda$6.add(new C.d(string2, R.drawable.toolbar_new_playlist, null, null, new C1760l(this, 10), 12));
                }
            }
            objA = tVarB.isInitialized() ? rememberActionItems$lambda$8$lambda$5(tVarB) : null;
            interfaceC6988n.t(objA);
        }
        List<C.d> list = (List) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return list;
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public ReplayRoomViewModel getViewModel() {
        return (ReplayRoomViewModel) this.viewModel.getValue();
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public void headers(V.M m10, String str, String str2) {
        kotlin.jvm.internal.l.g(m10, "<this>");
        V.M.c(m10, null, new Bc.a(11), new H0.h(979825946, new d(str, this, str2), true), 5);
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b bVar, Object obj) {
    }
}
