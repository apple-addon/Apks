package com.apple.android.music.player;

import C3.C0993k;
import H.C1151a;
import J4.C1483x;
import J4.r4;
import Nj.C1699g;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.util.Pair;
import android.widget.FrameLayout;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.activity.ViewOnClickListenerC3445k;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioShow;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C4153i;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;
import p202ja.C5117h;
import p202ja.C5143u0;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L0 f45981a = new L0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ah.a f45982b = new Ah.a();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$addToEndOfQueueSection$3", f = "PlayerHelper.kt", l = {795}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f45984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f45985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f45986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F9.a f45987e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollectionItemView collectionItemView, Context context, F9.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f45985c = collectionItemView;
            this.f45986d = context;
            this.f45987e = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f45985c, this.f45986d, this.f45987e, continuation);
            aVar.f45984b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Nj.G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45983a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g11 = (Nj.G) this.f45984b;
                this.f45984b = g11;
                this.f45983a = 1;
                Object objB = C4153i.b(this.f45985c, this.f45986d, false, true, this);
                if (objB == aVar) {
                    return aVar;
                }
                g10 = g11;
                obj = objB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (Nj.G) this.f45984b;
                p020ai.r.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                kotlin.jvm.internal.l.g(g10, "<this>");
                return Unit.f62964a;
            }
            L0 l10 = L0.f45981a;
            PlaybackQueueItemProvider playbackQueueItemProviderM = L0.m(l10, this.f45986d, this.f45985c, null, -1, false, false, this.f45987e, null, 320);
            if (playbackQueueItemProviderM == null) {
                kotlin.jvm.internal.l.g(g10, "<this>");
                return Unit.f62964a;
            }
            L0.a(l10, playbackQueueItemProviderM, 10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f45988a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p089e.i iVar) {
            super(0);
            this.f45988a = iVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return this.f45988a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f45989a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p089e.i iVar) {
            super(0);
            this.f45989a = iVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return this.f45989a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f45990a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p089e.i iVar) {
            super(0);
            this.f45990a = iVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f45990a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$checkUser$1", f = "PlayerHelper.kt", l = {1277}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45991a;

        public e() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45991a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                X6.e eVar = X6.e.f25863a;
                this.f45991a = 1;
                if (X6.e.c(eVar, null, this, 3) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p448w2.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f45992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f45993b;

        public f(Activity activity, CollectionItemView collectionItemView) {
            this.f45992a = activity;
            this.f45993b = collectionItemView;
        }

        @Override // p448w2.a
        public final void accept(Boolean bool) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
            boolean zBooleanValue = bool.booleanValue();
            C1483x c1483x = p182ia.a.f59746f;
            if (c1483x != null) {
                Activity activity = this.f45992a;
                CollectionItemView collectionItemView = this.f45993b;
                C7059w c7059wC = c1483x.c();
                boolean z10 = c7059wC != null && kotlin.jvm.internal.l.c(collectionItemView.getId(), c7059wC.f86989a);
                String strO = L0.o(activity);
                if ((activity instanceof PlayerActivity) && (bottomSheetBehavior = ((PlayerActivity) activity).f41243Z0) != null && bottomSheetBehavior.f54409n0 == 3) {
                    strO = "now_playing";
                }
                BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView).continuePlayback(z10).playActivityFeatureName(strO).build();
                kotlin.jvm.internal.l.f(baseRadioPlaybackQueueItemProviderBuild, "build(...)");
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.b.E(activity, collectionItemView, ClickEvent.ClickTargetType.shelfItem, null, new Pair[0]);
                L0.E(z10 ? 7 : 1, 16, activity, baseRadioPlaybackQueueItemProviderBuild, zBooleanValue);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playContainerWithStartItemAndShuffle$1", f = "PlayerHelper.kt", l = {957}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f45995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f45996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f45997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f45998e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f45999f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f46000g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ F9.a f46001h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f46002j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f46003k;
        public final /* synthetic */ boolean l;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Context f46004a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CollectionItemView f46005b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ CollectionItemView f46006c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f46007d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ boolean f46008e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ boolean f46009f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ F9.a f46010g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ String f46011h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ boolean f46012i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ boolean f46013j;

            public a(int i10, F9.a aVar, Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
                this.f46004a = context;
                this.f46005b = collectionItemView;
                this.f46006c = collectionItemView2;
                this.f46007d = i10;
                this.f46008e = z10;
                this.f46009f = z11;
                this.f46010g = aVar;
                this.f46011h = str;
                this.f46012i = z12;
                this.f46013j = z13;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p448w2.a
            public final void accept(Boolean bool) {
                p522zh.m mVarH;
                CollectionItemView collectionItemView;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                boolean zBooleanValue = bool.booleanValue();
                PlaybackQueueItemProvider playbackQueueItemProviderM = L0.m(L0.f45981a, this.f46004a, this.f46005b, this.f46006c, this.f46007d, this.f46008e, this.f46009f, this.f46010g, this.f46011h, 64);
                if (playbackQueueItemProviderM != null) {
                    playbackQueueItemProviderM.getId();
                    playbackQueueItemProviderM.getStartItemIndex();
                    playbackQueueItemProviderM.getItemCount();
                    Context context = this.f46004a;
                    boolean z10 = this.f46012i;
                    CollectionItemView collectionItemView2 = this.f46005b;
                    if (!z10) {
                        if (!this.f46013j || (collectionItemView = this.f46006c) == null) {
                            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                            com.apple.android.music.metrics.b.E(context, collectionItemView2, ClickEvent.ClickTargetType.shelfItem, null, new Pair[0]);
                        } else {
                            com.apple.android.music.metrics.b.F(context, collectionItemView, collectionItemView2);
                        }
                    }
                    if (playbackQueueItemProviderM.getItemCount() > 0) {
                        PlayerMediaItem itemAtIndex = playbackQueueItemProviderM.getItemAtIndex(0);
                        N0 n10 = new N0(itemAtIndex, playbackQueueItemProviderM, context, zBooleanValue);
                        if (itemAtIndex == null) {
                            n10.accept(Boolean.FALSE);
                            return;
                        }
                        int type = itemAtIndex.getType();
                        boolean z11 = type == 2;
                        boolean zIsLiveRadio = itemAtIndex.isLiveRadio();
                        boolean zIsWidevineEncrypted = itemAtIndex instanceof RadioMediaItem ? ((RadioMediaItem) itemAtIndex).isWidevineEncrypted() : false;
                        if (LiveRadioConstants.isAppleMusicLiveRadio(itemAtIndex.getPlaybackStoreId()) || zIsWidevineEncrypted) {
                            n10.accept(Boolean.FALSE);
                            return;
                        } else {
                            L0.c(context, z11, zIsLiveRadio, type == 5 || type == 3 || type == 7 || type == 4 || type == 6, n10);
                            return;
                        }
                    }
                    Ah.a aVar = L0.f45982b;
                    aVar.d();
                    F9.a aVar2 = this.f46010g;
                    boolean z12 = aVar2 != null && aVar2.f4103a;
                    N6.f.a aVar3 = new N6.f.a();
                    aVar3.f13178c = z12 ? N6.g.a.Downloaded : N6.g.a.None;
                    aVar3.f13181f = false;
                    N6.f fVar = new N6.f(aVar3);
                    if (F9.o.t()) {
                        int contentType = collectionItemView2.getContentType();
                        M6.d dVarH = F9.o.h(collectionItemView2.getContentType(), collectionItemView2.getPersistentId());
                        if (contentType == 3 || contentType == 5) {
                            mVarH = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).d(dVarH, fVar).h(new F9.j(objArr == true ? 1 : 0));
                        } else {
                            mVarH = contentType == 4 ? ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).e(dVarH, fVar).h(new F9.k(objArr2 == true ? 1 : 0)) : p522zh.m.g(new com.apple.android.mediaservices.utils.b(null));
                        }
                    } else {
                        mVarH = p522zh.m.g(new com.apple.android.mediaservices.utils.b(null));
                    }
                    aVar.c(mVarH.i(p502yh.a.a()).j(O0.f46088a, P0.f46093a));
                    L0.E(0, 24, context, playbackQueueItemProviderM, zBooleanValue);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(CollectionItemView collectionItemView, Context context, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, F9.a aVar, String str, boolean z12, boolean z13, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f45995b = collectionItemView;
            this.f45996c = context;
            this.f45997d = collectionItemView2;
            this.f45998e = i10;
            this.f45999f = z10;
            this.f46000g = z11;
            this.f46001h = aVar;
            this.f46002j = str;
            this.f46003k = z12;
            this.l = z13;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f45995b, this.f45996c, this.f45997d, this.f45998e, this.f45999f, this.f46000g, this.f46001h, this.f46002j, this.f46003k, this.l, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45994a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f45994a = 1;
                obj = C4153i.b(this.f45995b, this.f45996c, false, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                L0 l10 = L0.f45981a;
                F9.a aVar2 = this.f46001h;
                String str = this.f46002j;
                Context context = this.f45996c;
                CollectionItemView collectionItemView = this.f45997d;
                CollectionItemView collectionItemView2 = this.f45995b;
                a aVar3 = new a(this.f45998e, aVar2, context, collectionItemView, collectionItemView2, str, this.f45999f, this.f46000g, this.f46003k, this.l);
                l10.getClass();
                L0.d(collectionItemView2, context, aVar3);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playItem$1", f = "PlayerHelper.kt", l = {BR.repeatActionAllowed}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f46015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f46016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f46017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List<Map<String, Object>> f46018e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Pair<String, Object>[] f46019f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CollectionItemView f46020a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Context f46021b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f46022c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ List<Map<String, Object>> f46023d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Pair<String, Object>[] f46024e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(CollectionItemView collectionItemView, Context context, boolean z10, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>[] pairArr) {
                this.f46020a = collectionItemView;
                this.f46021b = context;
                this.f46022c = z10;
                this.f46023d = list;
                this.f46024e = pairArr;
            }

            @Override // p448w2.a
            public final void accept(Boolean bool) {
                PlaybackQueueItemProvider playbackQueueItemProviderBuild;
                boolean zBooleanValue = bool.booleanValue();
                CollectionItemView collectionItemView = this.f46020a;
                if (collectionItemView instanceof PlaybackItem) {
                    PlaybackItem playbackItem = (PlaybackItem) collectionItemView;
                    boolean zIsInLibrary = playbackItem.isInLibrary();
                    Context context = this.f46021b;
                    if (zIsInLibrary) {
                        LibraryItemPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).playActivityFeatureName(L0.o(context));
                        L0.f45981a.getClass();
                        playbackQueueItemProviderBuild = builderPlayActivityFeatureName.isMirroringRemoteQueue(L0.p()).build();
                    } else {
                        ItemListPlaybackQueueItemProvider.Builder builderRecommendationId = new ItemListPlaybackQueueItemProvider.Builder().item(playbackItem).playActivityFeatureName(L0.o(context)).recommendationId(playbackItem.getRecommendationId());
                        L0.f45981a.getClass();
                        playbackQueueItemProviderBuild = builderRecommendationId.isMirroringRemoteQueue(L0.p()).build();
                    }
                    if (!this.f46022c) {
                        Pair<String, Object>[] pairArr = this.f46024e;
                        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                        com.apple.android.music.metrics.b.E(context, collectionItemView, ClickEvent.ClickTargetType.shelfItem, this.f46023d, pairArr2);
                    }
                    kotlin.jvm.internal.l.d(playbackQueueItemProviderBuild);
                    L0.E(0, 24, context, playbackQueueItemProviderBuild, zBooleanValue);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(CollectionItemView collectionItemView, Context context, boolean z10, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>[] pairArr, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f46015b = collectionItemView;
            this.f46016c = context;
            this.f46017d = z10;
            this.f46018e = list;
            this.f46019f = pairArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f46015b, this.f46016c, this.f46017d, this.f46018e, this.f46019f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f46014a;
            CollectionItemView collectionItemView = this.f46015b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f46014a = 1;
                obj = C4153i.b(collectionItemView, this.f46016c, false, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                L0.f45981a.getClass();
                if (!L0.e(null, collectionItemView)) {
                    return Unit.f62964a;
                }
                if (L0.g(collectionItemView)) {
                    return Unit.f62964a;
                }
                Pair<String, Object>[] pairArr = this.f46019f;
                boolean z10 = this.f46017d;
                CollectionItemView collectionItemView2 = this.f46015b;
                Context context = this.f46016c;
                L0.d(collectionItemView2, context, new a(collectionItemView2, context, z10, this.f46018e, pairArr));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playItem$2", f = "PlayerHelper.kt", l = {BR.subtitle}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f46026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f46027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f46029e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CollectionItemView f46030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Context f46031b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f46032c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f46033d;

            public a(int i10, int i11, Context context, CollectionItemView collectionItemView) {
                this.f46030a = collectionItemView;
                this.f46031b = context;
                this.f46032c = i10;
                this.f46033d = i11;
            }

            @Override // p448w2.a
            public final void accept(Boolean bool) {
                PlaybackQueueItemProvider playbackQueueItemProviderBuild;
                boolean zBooleanValue = bool.booleanValue();
                CollectionItemView collectionItemView = this.f46030a;
                if (collectionItemView instanceof PlaybackItem) {
                    boolean zIsInLibrary = collectionItemView.isInLibrary();
                    Context context = this.f46031b;
                    if (zIsInLibrary) {
                        LibraryItemPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).playActivityFeatureName(L0.o(context));
                        L0.f45981a.getClass();
                        playbackQueueItemProviderBuild = builderPlayActivityFeatureName.isMirroringRemoteQueue(L0.p()).build();
                    } else {
                        ItemListPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName2 = new ItemListPlaybackQueueItemProvider.Builder().item((PlaybackItem) collectionItemView).playActivityFeatureName(L0.o(context));
                        L0.f45981a.getClass();
                        playbackQueueItemProviderBuild = builderPlayActivityFeatureName2.isMirroringRemoteQueue(L0.p()).build();
                    }
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    com.apple.android.music.metrics.b.E(context, collectionItemView, ClickEvent.ClickTargetType.shelfItem, null, new Pair[0]);
                    kotlin.jvm.internal.l.d(playbackQueueItemProviderBuild);
                    L0.D(this.f46032c, this.f46033d, context, playbackQueueItemProviderBuild, zBooleanValue);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CollectionItemView collectionItemView, Context context, int i10, int i11, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f46026b = collectionItemView;
            this.f46027c = context;
            this.f46028d = i10;
            this.f46029e = i11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f46026b, this.f46027c, this.f46028d, this.f46029e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f46025a;
            Context context = this.f46027c;
            CollectionItemView collectionItemView = this.f46026b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f46025a = 1;
                obj = C4153i.b(collectionItemView, context, false, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                L0.f45981a.getClass();
                if (L0.g(collectionItemView)) {
                    return Unit.f62964a;
                }
                if (!L0.e(null, collectionItemView)) {
                    return Unit.f62964a;
                }
                L0.d(collectionItemView, context, new a(this.f46028d, this.f46029e, context, collectionItemView));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p448w2.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F9.a f46034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f46035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f46036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f46037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f46038e;

        public j(F9.a aVar, String str, Context context, boolean z10, int i10) {
            this.f46034a = aVar;
            this.f46035b = str;
            this.f46036c = context;
            this.f46037d = z10;
            this.f46038e = i10;
        }

        @Override // p448w2.a
        public final void accept(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            F9.a aVar = this.f46034a;
            int i10 = aVar.f4104b;
            if (i10 == 0) {
                i10 = 1;
            }
            boolean zT = com.apple.android.music.common.r.T(i10);
            int i11 = aVar.f4105c;
            if (zT || com.apple.android.music.common.r.T(i11)) {
                M9.p.l();
            }
            Context context = this.f46036c;
            String strO = this.f46035b;
            if (strO == null || strO.length() == 0) {
                strO = L0.o(context);
            }
            PlaybackQueueItemProvider playbackQueueItemProviderBuild = new LibraryCollectionPlaybackQueueItemProvider.Builder(i10, aVar.f4106d).shuffleMode(this.f46037d ? 1 : 0).startItemIndex(this.f46038e).filterOfflineContent(aVar.f4103a).filterSubType(i11).filterByEntities(aVar.f4108f).playActivityFeatureName(strO).filterFavoriteItems(aVar.f4109g).build();
            kotlin.jvm.internal.l.d(playbackQueueItemProviderBuild);
            L0.E(0, 24, context, playbackQueueItemProviderBuild, zBooleanValue);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WeakReference<Context> f46039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaybackQueueItemProvider f46040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f46043e;

        public k(WeakReference<Context> weakReference, PlaybackQueueItemProvider playbackQueueItemProvider, int i10, int i11, boolean z10) {
            this.f46039a = weakReference;
            this.f46040b = playbackQueueItemProvider;
            this.f46041c = i10;
            this.f46042d = i11;
            this.f46043e = z10;
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(C1483x mediaBrowser) {
            kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
            Context context = this.f46039a.get();
            if (context == null) {
                L0 l10 = L0.f45981a;
                return;
            }
            L0.f45981a.getClass();
            L0.T(this.f46041c, this.f46042d, context, this.f46040b, this.f46043e);
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onConnectionFailed() {
            L0 l10 = L0.f45981a;
            this.f46040b.getId();
        }
    }

    public static void A(CollectionItemView collectionItemView, int i10, boolean z10, F9.a aVar, Context context, String str) {
        if (i(collectionItemView) && e(null, collectionItemView) && f(context, collectionItemView) && !g(collectionItemView)) {
            d(collectionItemView, context, new j(aVar, str, context, z10, i10));
        }
    }

    public static void B(MediaEntity mediaEntity, Context context, N8.f fVar) {
        kotlin.jvm.internal.l.g(context, "context");
        if (mediaEntity != null) {
            int contentType = mediaEntity.getContentType();
            if (contentType != 1 && contentType != 2) {
                if (contentType == 3 || contentType == 4) {
                    q(F9.a.f4102h, context, mediaEntity.toCollectionItemView(null));
                    return;
                } else if (contentType == 9) {
                    I(mediaEntity.getUrl(), context, fVar);
                    return;
                } else if (contentType != 30 && contentType != 33) {
                    return;
                }
            }
            t(mediaEntity.toCollectionItemView(null), context, false, null, new Pair[0]);
        }
    }

    public static final void C(CollectionItemView collectionItemView, Context context, F9.a aVar, int i10, a1 a1Var) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        if (!i(collectionItemView) && a1Var != null) {
            a1Var.invoke(Boolean.FALSE);
        }
        if (!e(null, collectionItemView) && a1Var != null) {
            a1Var.invoke(Boolean.FALSE);
        }
        C1699g.c(O(context), null, null, new R0(collectionItemView, context, i10, aVar, a1Var, null), 3);
    }

    public static final void D(int i10, int i11, Context context, PlaybackQueueItemProvider queueItemProvider, boolean z10) {
        kotlin.jvm.internal.l.g(queueItemProvider, "queueItemProvider");
        kotlin.jvm.internal.l.g(context, "context");
        queueItemProvider.getId();
        queueItemProvider.getStartItemIndex();
        queueItemProvider.getItemCount();
        if (p182ia.a.f59746f != null) {
            f45981a.getClass();
            T(i10, i11, context, queueItemProvider, z10);
            return;
        }
        WeakReference weakReference = new WeakReference(context);
        p182ia.a aVar = p182ia.a.f59741a;
        k kVar = new k(weakReference, queueItemProvider, i10, i11, z10);
        aVar.getClass();
        p182ia.a.c(kVar);
    }

    public static /* synthetic */ void E(int i10, int i11, Context context, PlaybackQueueItemProvider playbackQueueItemProvider, boolean z10) {
        if ((i11 & 8) != 0) {
            i10 = 1;
        }
        D(i10, -1, context, playbackQueueItemProvider, z10);
    }

    public static final void F(N8.f fVar, Context context, ClickEvent.ClickTargetType targetType, CollectionItemView collectionItemView, String str, ArrayList arrayList, Pair... actionDetailItems) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(targetType, "targetType");
        kotlin.jvm.internal.l.g(actionDetailItems, "actionDetailItems");
        if (collectionItemView == null) {
            return;
        }
        f45981a.getClass();
        if (j()) {
            if ((!M(collectionItemView) || i(collectionItemView)) && h(context) && f(context, collectionItemView)) {
                if (!collectionItemView.getIsMediaKindVideo() || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) {
                    d(collectionItemView, context, new T0(fVar, context, targetType, collectionItemView, str, arrayList, actionDetailItems));
                }
            }
        }
    }

    public static final void G(Context context, CollectionItemView collectionItemView, boolean z10) {
        kotlin.jvm.internal.l.g(context, "context");
        N8.f.a aVar = new N8.f.a();
        aVar.f13262a = z10;
        aVar.f13263b = true;
        N8.f fVarA = aVar.a();
        f45981a.getClass();
        H(collectionItemView, context, fVarA);
    }

    public static void H(CollectionItemView collectionItemView, Context context, N8.f fVar) {
        kotlin.jvm.internal.l.g(context, "context");
        F(fVar, context, ClickEvent.ClickTargetType.shelfItem, collectionItemView, fVar.f13259a ? "transient" : null, null, new Pair[0]);
    }

    public static final void I(String str, Context context, N8.f fVar) {
        String lastPathSegment;
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        RadioStation radioStation = null;
        if (str != null && str.length() != 0 && (lastPathSegment = Uri.parse(str).getLastPathSegment()) != null && lastPathSegment.length() != 0) {
            radioStation = new RadioStation();
            int iO = Gj.A.O(lastPathSegment, "id", 0, false, 6);
            if (iO != -1) {
                String strSubstring = lastPathSegment.substring(iO + 2);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                radioStation.setId(strSubstring);
            } else {
                radioStation.setId(lastPathSegment);
            }
            radioStation.getId();
            if (radioStation.getId() != null) {
                N8.f.a aVar = new N8.f.a();
                aVar.f13262a = false;
                aVar.f13263b = true;
                radioStation.setRecommendationId(aVar.a().f13261c);
            }
        }
        if (radioStation == null || radioStation.getId() == null) {
            return;
        }
        radioStation.setRecommendationId(fVar.f13261c);
        H(radioStation, context, fVar);
    }

    public static void J(Context context, String str) {
        N8.f.a aVar = new N8.f.a();
        aVar.f13262a = true;
        aVar.f13263b = true;
        I(str, context, aVar.a());
    }

    public static final void K(CollectionItemView collectionItemView, F9.a aVar, Context context, boolean z10, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        r(-1, aVar, context, collectionItemView, null, str, true, false, false, z10);
    }

    public static final void L(F9.a aVar, Context context, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        A(null, -1, true, aVar, context, str);
    }

    public static boolean M(CollectionItemView collectionItemView) {
        if (p()) {
            return false;
        }
        int contentType = collectionItemView.getContentType();
        if (contentType != 9) {
            if (contentType == 14) {
                return false;
            }
            if (contentType == 27) {
                TvEpisode tvEpisode = collectionItemView instanceof TvEpisode ? (TvEpisode) collectionItemView : null;
                if ((tvEpisode != null ? tvEpisode.getVideoSubType() : null) != null && tvEpisode.getVideoSubType() == TvEpisode.VideoSubType.TRAILER) {
                    return false;
                }
            } else if (contentType == 31 || contentType == 42) {
                return false;
            }
        } else {
            if (!(collectionItemView instanceof RadioStation)) {
                return false;
            }
            RadioStation radioStation = (RadioStation) collectionItemView;
            if (!"EPISODE".equalsIgnoreCase(radioStation.getStreamingRadioSubType())) {
                return !radioStation.isLiveRadio();
            }
        }
        return true;
    }

    public static final void N(CollectionItemView collectionItemView, F9.a aVar, Context context, boolean z10, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        r(-1, aVar, context, collectionItemView, null, str, false, true, false, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Nj.G O(Context context) {
        return context instanceof p089e.i ? E.a.g((androidx.lifecycle.C) context) : Nj.H.a(Nj.Y.f13597b);
    }

    public static final void P(Context context, boolean z10) {
        C1483x c1483x = p182ia.a.f59746f;
        if (!(context instanceof BaseActivity) || c1483x == null) {
            return;
        }
        Bundle bundle = new Bundle(1);
        bundle.putBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, z10);
        c1483x.q0(new r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle), bundle);
    }

    public static final void Q(int i10) {
        Bundle bundleB = F9.f.b(i10, MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED);
        r4 r4Var = new r4(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION, bundleB);
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            kotlin.jvm.internal.l.d(c1483x.q0(r4Var, bundleB));
        }
    }

    public static final void R(ActivityC2871t activityC2871t, boolean z10) {
        if (activityC2871t != null) {
            if (z10) {
                activityC2871t.getWindow().addFlags(128);
            } else {
                activityC2871t.getWindow().clearFlags(128);
            }
        }
    }

    public static final C3368b S(BaseActivity baseActivity, PlaybackQueueReplaceException playbackQueueReplaceException) {
        String string;
        int i10 = 1;
        int i11 = 3;
        final PlaybackQueueItemProvider queueItemProvider = playbackQueueReplaceException.getQueueItemProvider();
        if (queueItemProvider == null) {
            return null;
        }
        com.apple.android.music.collection.mediaapi.fragment.Q q2 = new com.apple.android.music.collection.mediaapi.fragment.Q(queueItemProvider, i11);
        ViewOnClickListenerC3445k viewOnClickListenerC3445k = new ViewOnClickListenerC3445k(queueItemProvider, i11);
        com.apple.android.music.mli.b bVar = new com.apple.android.music.mli.b(queueItemProvider, i10);
        DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.apple.android.music.player.J0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                queueItemProvider.release(true);
            }
        };
        int remainingItemCount = playbackQueueReplaceException.getRemainingItemCount();
        if (remainingItemCount != 1) {
            string = remainingItemCount != 2 ? baseActivity.getResources().getQuantityString(R.plurals.up_next_clear_dialog_message, remainingItemCount, Integer.valueOf(remainingItemCount)) : baseActivity.getString(R.string.up_next_clear_dialog_message_two);
        } else {
            string = baseActivity.getString(R.string.up_next_clear_dialog_message_one);
        }
        kotlin.jvm.internal.l.d(string);
        ArrayList<C3368b.d> arrayList = new ArrayList<>(3);
        arrayList.add(new C3368b.d(baseActivity.getString(R.string.up_next_clear_dialog_button_keep), q2));
        arrayList.add(new C3368b.d(baseActivity.getString(R.string.up_next_clear_dialog_button_clear), viewOnClickListenerC3445k));
        C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(baseActivity.getString(R.string.cancel), bVar));
        cVarD.f40224b = string;
        cVarD.f40225c = arrayList;
        C3368b.e eVar = C3368b.e.VERTICAL;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        cVarD.f40226d = true;
        cVarD.f40227e = onDismissListener;
        C3368b c3368bE1 = C3368b.e1(cVarD);
        c3368bE1.show(baseActivity.M(), "b");
        return c3368bE1;
    }

    public static void T(int i10, int i11, Context context, PlaybackQueueItemProvider playbackQueueItemProvider, boolean z10) {
        C5107c c5107c = C5107c.f60731a;
        Xj.c cVar = Nj.Y.f13596a;
        C5107c.a aVar = (C5107c.a) C1699g.d(Xj.b.f26480b, new C5117h(2, null));
        if (!aVar.f60763a || System.currentTimeMillis() >= aVar.f60764b + 6.048E8d) {
            Object systemService = context.getSystemService("activity");
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            if (((ActivityManager) systemService).isBackgroundRestricted()) {
                p080dc.c.c(new Exception("Backround Optimizations is initialized"));
                C3368b.d dVar = new C3368b.d(context.getString(R.string.battery_setting_on_dialog_button_positive), new com.apple.android.music.collection.mediaapi.fragment.P(context, 1));
                C3368b.d dVar2 = new C3368b.d(context.getString(R.string.battery_setting_on_dialog_button_negative), null);
                ArrayList<C3368b.d> arrayList = new ArrayList<>();
                arrayList.add(dVar2);
                arrayList.add(dVar);
                C3368b.c cVar2 = new C3368b.c();
                cVar2.f40225c = arrayList;
                cVar2.f40224b = context.getString(R.string.battery_setting_on_dialog_message);
                C3368b.e1(cVar2).show(((BaseActivity) context).M(), "didShowIsBackgroundRestricted");
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                N8.j.c().d(new L9.a("BackgroundRestrictedDialog", arrayList, 0, ""));
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60713I, Boolean.TRUE);
            }
        }
        playbackQueueItemProvider.getId();
        Bundle bundle = new Bundle(2);
        bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueItemProvider);
        bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, i10);
        bundle.putBoolean(MediaSessionConstants.ACTION_ARGUMENT_FORCE_PLAY_LOCALLY, z10);
        if (i11 != -1) {
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_START_PLAYBACK_POSITION, i11);
        }
        r4 r4Var = new r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle);
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            kotlin.jvm.internal.l.d(c1483x.q0(r4Var, bundle));
        }
    }

    public static final void a(L0 l10, PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        l10.getClass();
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x == null) {
            return;
        }
        Bundle bundle = new Bundle(2);
        bundle.putParcelable(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER, playbackQueueItemProvider);
        bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, i10);
        c1483x.q0(new r4(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS, bundle), bundle);
    }

    public static final void b(F9.a aVar, Context context, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        if (i(collectionItemView) && e(null, collectionItemView)) {
            C1699g.c(O(context), null, null, new a(collectionItemView, context, aVar, null), 3);
        }
    }

    public static boolean c(Context context, boolean z10, boolean z11, boolean z12, p448w2.a aVar) {
        if (context instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) context;
            if (baseActivity.f41172x0) {
                if ((!z10 && !z11 && !z12) || p202ja.B.a()) {
                    aVar.accept(Boolean.FALSE);
                    return true;
                }
                if (z10) {
                    baseActivity.showCastVideoNotSupported(baseActivity, aVar);
                    return false;
                }
                if (z11) {
                    baseActivity.showCastRadioNotSupported(baseActivity, aVar);
                    return false;
                }
                baseActivity.showCastNotSupported(baseActivity, aVar);
                return false;
            }
        }
        aVar.accept(Boolean.FALSE);
        return true;
    }

    public static boolean d(CollectionItemView collectionItemView, Context context, p448w2.a aVar) {
        boolean zHasWidevineEncryption;
        if (collectionItemView == null) {
            aVar.accept(Boolean.FALSE);
            return true;
        }
        int contentType = collectionItemView.getContentType();
        boolean z10 = false;
        boolean z11 = contentType == 2;
        boolean z12 = contentType == 30 || contentType == 31 || contentType == 27 || contentType == 14;
        if (collectionItemView instanceof RadioStation) {
            RadioStation radioStation = (RadioStation) collectionItemView;
            boolean zIsLiveRadio = radioStation.isLiveRadio();
            zHasWidevineEncryption = radioStation.hasWidevineEncryption();
            z10 = zIsLiveRadio;
        } else {
            zHasWidevineEncryption = false;
        }
        if (collectionItemView instanceof RadioShow) {
            z12 = true;
        }
        if (!LiveRadioConstants.isAppleMusicLiveRadio(collectionItemView.getId()) && (!z10 || !zHasWidevineEncryption)) {
            return c(context, z11, z10, z12, aVar);
        }
        aVar.accept(Boolean.FALSE);
        return true;
    }

    public static boolean e(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        if (collectionItemView2 != null) {
            if (collectionItemView2.isArtistUploadedContent()) {
                return true;
            }
            if (!collectionItemView2.isPlayableContent()) {
                p248lh.b bVarB = p248lh.b.b();
                collectionItemView2.getTitle();
                bVarB.f(new ShowSongRevokedDialogEvent());
                return false;
            }
        }
        if (collectionItemView == null || collectionItemView.isPlayableContent()) {
            return true;
        }
        p248lh.b bVarB2 = p248lh.b.b();
        collectionItemView.getTitle();
        bVarB2.f(new ShowSongRevokedDialogEvent());
        return false;
    }

    public static boolean f(Context context, CollectionItemView collectionItemView) {
        if (collectionItemView == null || !collectionItemView.isExplicit() || p202ja.U.c()) {
            return true;
        }
        if ((collectionItemView instanceof Album) && ((Album) collectionItemView).isHasCleanTracks()) {
            return true;
        }
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null && bagConfigB.getIsExplicitAgeVerificationRequired() && "korea".equalsIgnoreCase(bagConfigB.getExplicitBadgeTreatment()) && !((Boolean) ((Qj.x0) p202ja.L0.f60521p.getValue()).getValue()).booleanValue()) {
            if (!(context instanceof BaseActivity)) {
                return false;
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("adamId", collectionItemView.getId());
            com.apple.android.music.utils.K0 k10 = new com.apple.android.music.utils.K0("korAgeVerificationUrl");
            k10.f51143c = o(context);
            k10.f51142b = "";
            k10.f51144d = map;
            ((BaseActivity) context).q0(k10);
            return false;
        }
        if (!(context instanceof p089e.i)) {
            return false;
        }
        p089e.i iVar = (p089e.i) context;
        new b(iVar);
        p445vi.d dVarB = kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class);
        new c(iVar);
        new d(iVar);
        androidx.lifecycle.f0 viewModelStore = iVar.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = iVar.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, iVar.getDefaultViewModelCreationExtras());
        String strH = dVarB.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB)).notifyEvent(14, Boolean.TRUE);
        return false;
    }

    public static boolean g(CollectionItemView collectionItemView) {
        return (collectionItemView == null || !(collectionItemView instanceof MusicVideo) || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) ? false : true;
    }

    public static boolean h(Context context) {
        p144gc.d.d().getClass();
        if (!p144gc.d.f(context)) {
            p144gc.d.i(context);
            return false;
        }
        if (!p144gc.d.e(context) || C5143u0.a()) {
            return true;
        }
        p144gc.d.k(context);
        return false;
    }

    public static boolean i(CollectionItemView collectionItemView) {
        if (p()) {
            return true;
        }
        Qb.a.f15781a.getClass();
        boolean zJ = Qb.a.j();
        if (!zJ) {
            p248lh.b.b().f(new UpsellEvent(collectionItemView));
        }
        return zJ;
    }

    public static boolean j() {
        if (A.b.g()) {
            return true;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.k()) {
            return true;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        C1699g.c(O(AppleMusicApplication.a.a()), null, null, new e(2, null), 3);
        return false;
    }

    public static final CharSequence k(SongInfo.SongInfoPtr songInfo) {
        kotlin.jvm.internal.l.g(songInfo, "songInfo");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String strE = J3.r.e(R.string.writers_credits_prefix, "getString(...)");
        StringVector.StringVectorNative songwriters = songInfo.get().getSongwriters(songInfo.get().getLanguage());
        if (songwriters == null || songwriters.size() <= 0) {
            return "";
        }
        int size = (int) songwriters.size();
        int i10 = 0;
        while (i10 < size) {
            strE = A.c.d(A.c.d(strE, i10 > 0 ? ", " : " "), songwriters.get(i10));
            i10++;
        }
        Spanned spannedFromHtml = Html.fromHtml(strE);
        kotlin.jvm.internal.l.f(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
    
        if (r8 != 42) goto L106;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.apple.android.music.playback.queue.PlaybackQueueItemProvider l(android.content.Context r17, com.apple.android.music.model.CollectionItemView r18, com.apple.android.music.model.CollectionItemView r19, int r20, boolean r21, boolean r22, int r23, F9.a r24, java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.L0.l(android.content.Context, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.CollectionItemView, int, boolean, boolean, int, F9.a, java.lang.String):com.apple.android.music.playback.queue.PlaybackQueueItemProvider");
    }

    public static /* synthetic */ PlaybackQueueItemProvider m(L0 l10, Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, F9.a aVar, String str, int i11) {
        F9.a aVar2 = (i11 & 128) != 0 ? F9.a.f4102h : aVar;
        String str2 = (i11 & 256) != 0 ? null : str;
        l10.getClass();
        return l(context, collectionItemView, collectionItemView2, i10, z10, z11, 2, aVar2, str2);
    }

    public static final void n(Activity context, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(context, "context");
        if (collectionItemView == null) {
            return;
        }
        f45981a.getClass();
        if (i(collectionItemView) && h(context)) {
            if (collectionItemView.getId() != null) {
                d(collectionItemView, context, new f(context, collectionItemView));
                return;
            }
            if (context instanceof BaseActivity) {
                C3368b.c cVar = new C3368b.c();
                cVar.f40223a = context.getString(R.string.radio_error_dialog_title);
                cVar.f40224b = context.getString(R.string.radio_error_dialog_message);
                ((BaseActivity) context).l0(cVar);
            }
        }
    }

    public static final String o(Context context) {
        if (!(context instanceof TopNavigationActivity)) {
            return "widget";
        }
        String str = ((TopNavigationActivity) context).f41297W0;
        kotlin.jvm.internal.l.d(str);
        return str;
    }

    public static boolean p() {
        return X.a().f46290b instanceof Y9.f;
    }

    public static final void q(F9.a aVar, Context context, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        r(-1, aVar, context, collectionItemView, null, null, false, false, false, false);
    }

    public static void r(int i10, F9.a aVar, Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (i(collectionItemView2 == null ? collectionItemView : collectionItemView2) && e(collectionItemView, collectionItemView2) && f(context, collectionItemView2) && f(context, collectionItemView)) {
            C1699g.c(O(context), null, null, new g(collectionItemView2, context, collectionItemView, i10, z10, z11, aVar, str, z13, z12, null), 3);
        }
    }

    public static final void s(int i10, int i11, Context context, CollectionItemView item) {
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        if (M(item) || j()) {
            if ((!M(item) || i(item)) && f(context, item)) {
                C1699g.c(O(context), null, null, new i(item, context, i10, i11, null), 3);
            }
        }
    }

    public static final void t(CollectionItemView collectionItemView, Context context, boolean z10, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>... pairArr) {
        kotlin.jvm.internal.l.g(context, "context");
        if (collectionItemView == null) {
            return;
        }
        f45981a.getClass();
        if (M(collectionItemView) || j()) {
            if ((!M(collectionItemView) || i(collectionItemView)) && f(context, collectionItemView)) {
                C1699g.c(O(context), null, null, new h(collectionItemView, context, z10, list, pairArr, null), 3);
            }
        }
    }

    public static final void u(CollectionItemView collectionItemView, Context context, Pair<String, Object>... pairArr) {
        kotlin.jvm.internal.l.g(context, "context");
        t(collectionItemView, context, false, null, pairArr);
    }

    public static final void v(Z6.f fVar, CollectionItemView startItem, Context context, String str, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>... pairArr) {
        kotlin.jvm.internal.l.g(startItem, "startItem");
        kotlin.jvm.internal.l.g(context, "context");
        y(fVar, startItem, false, false, context, str, list, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), null, 256);
    }

    public static final void w(Z6.f fVar, CollectionItemView startItem, BaseActivity context, Pair... pairArr) {
        kotlin.jvm.internal.l.g(startItem, "startItem");
        kotlin.jvm.internal.l.g(context, "context");
        x(fVar, startItem, context, null, pairArr, 24);
    }

    public static /* synthetic */ void x(Z6.f fVar, CollectionItemView collectionItemView, Context context, String str, Pair[] pairArr, int i10) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        v(fVar, collectionItemView, context, str, null, pairArr);
    }

    public static void y(Z6.f fVar, final CollectionItemView startItem, boolean z10, boolean z11, final Context context, String str, final List list, final Pair[] actionDetailItems, K0 k10, int i10) {
        if ((i10 & 32) != 0) {
            str = null;
        }
        if ((i10 & 64) != 0) {
            list = null;
        }
        p308oi.a aVar = k10;
        if ((i10 & 256) != 0) {
            aVar = new p308oi.a() { // from class: com.apple.android.music.player.G0
                @Override // p308oi.a
                public final Object invoke() {
                    Pair[] pairArr = actionDetailItems;
                    Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    com.apple.android.music.metrics.b.E(context, startItem, ClickEvent.ClickTargetType.shelfItem, list, pairArr2);
                    return Unit.f62964a;
                }
            };
        }
        kotlin.jvm.internal.l.g(startItem, "startItem");
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(actionDetailItems, "actionDetailItems");
        f45981a.getClass();
        if (M(startItem) || j()) {
            if ((!M(startItem) || i(startItem)) && f(context, startItem)) {
                C1699g.c(O(context), null, null, new Q0(startItem, context, fVar, z10, z11, str, aVar, null), 3);
            }
        }
    }

    public static final void z(F9.a aVar, Context context, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        f45981a.getClass();
        A(null, -1, false, aVar, context, str);
    }
}
