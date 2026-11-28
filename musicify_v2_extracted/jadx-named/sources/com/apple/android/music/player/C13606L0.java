package com.apple.android.music.player;

import ai.C8541r;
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
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10865P;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10918Q;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.activity.ViewOnClickListenerC11803k;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.mli.ViewOnClickListenerC13353b;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.RadioShow;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.playback.C13449BR;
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
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p017Ah.C0135a;
import p047C3.C0532k;
import p087E.C0911a;
import p1000zh.AbstractC25927m;
import p118F9.C1355a;
import p118F9.C1360f;
import p118F9.C1364j;
import p118F9.C1365k;
import p118F9.C1369o;
import p149Gj.C1708A;
import p150H.C1787a;
import p177I6.C2282P;
import p195J3.C2521r;
import p196J4.C2775r4;
import p196J4.C2806x;
import p242L9.C3483a;
import p259M6.C3651d;
import p262M9.C3671p;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p282N8.C3934f;
import p282N8.C3938j;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p355Qj.InterfaceC4899x0;
import p484X6.C7680e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7955f;
import p524Z6.InterfaceC8239f;
import p603dc.C18088c;
import p609e.ActivityC18198i;
import p658gc.C18715d;
import p692ia.C19132a;
import p712ja.C19367B;
import p712ja.C19388L0;
import p712ja.C19404U;
import p712ja.C19422c;
import p712ja.C19437h;
import p712ja.C19465u0;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p922w2.InterfaceC24286a;
import p979yh.C25431a;
import p987z3.C25744w;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.player.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13606L0 {

    /* JADX INFO: renamed from: a */
    public static final C13606L0 f47246a = new C13606L0();

    /* JADX INFO: renamed from: b */
    public static final C0135a f47247b = new C0135a();

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$addToEndOfQueueSection$3", m24904f = "PlayerHelper.kt", m24905l = {795}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47248a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f47249b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CollectionItemView f47250c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f47251d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C1355a f47252e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollectionItemView collectionItemView, Context context, C1355a c1355a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47250c = collectionItemView;
            this.f47251d = context;
            this.f47252e = c1355a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f47250c, this.f47251d, this.f47252e, continuation);
            aVar.f47249b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47248a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f47249b;
                this.f47249b = interfaceC4052G2;
                this.f47248a = 1;
                Object objM19420b = C15564i.m19420b(this.f47250c, this.f47251d, false, true, this);
                if (objM19420b == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC4052G = interfaceC4052G2;
                obj = objM19420b;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f47249b;
                C8541r.m11034b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                C19981l.m26525g(interfaceC4052G, "<this>");
                return Unit.f64582a;
            }
            C13606L0 c13606l0 = C13606L0.f47246a;
            PlaybackQueueItemProvider playbackQueueItemProviderM17238m = C13606L0.m17238m(c13606l0, this.f47251d, this.f47250c, null, -1, false, false, this.f47252e, null, 320);
            if (playbackQueueItemProviderM17238m == null) {
                C19981l.m26525g(interfaceC4052G, "<this>");
                return Unit.f64582a;
            }
            C13606L0.m17226a(c13606l0, playbackQueueItemProviderM17238m, 10);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f47253a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActivityC18198i activityC18198i) {
            super(0);
            this.f47253a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f47253a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f47254a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivityC18198i activityC18198i) {
            super(0);
            this.f47254a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f47254a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f47255a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ActivityC18198i activityC18198i) {
            super(0);
            this.f47255a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f47255a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$checkUser$1", m24904f = "PlayerHelper.kt", m24905l = {1277}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47256a;

        public e() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47256a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7680e c7680e = C7680e.f26212a;
                this.f47256a = 1;
                if (C7680e.m10212c(c7680e, null, this, 3) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC24286a<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f47257a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CollectionItemView f47258b;

        public f(Activity activity, CollectionItemView collectionItemView) {
            this.f47257a = activity;
            this.f47258b = collectionItemView;
        }

        @Override // p922w2.InterfaceC24286a
        public final void accept(Boolean bool) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
            boolean zBooleanValue = bool.booleanValue();
            C2806x c2806x = C19132a.f61314f;
            if (c2806x != null) {
                Activity activity = this.f47257a;
                CollectionItemView collectionItemView = this.f47258b;
                C25744w c25744wMo4100c = c2806x.mo4100c();
                boolean z10 = c25744wMo4100c != null && C19981l.m26521c(collectionItemView.getId(), c25744wMo4100c.f88925a);
                String strM17240o = C13606L0.m17240o(activity);
                if ((activity instanceof PlayerActivity) && (bottomSheetBehavior = ((PlayerActivity) activity).f42435Z0) != null && bottomSheetBehavior.f55859n0 == 3) {
                    strM17240o = "now_playing";
                }
                BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView).continuePlayback(z10).playActivityFeatureName(strM17240o).build();
                C19981l.m26524f(baseRadioPlaybackQueueItemProviderBuild, "build(...)");
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                EnumC13331b.m16898E(activity, collectionItemView, ClickEvent.ClickTargetType.shelfItem, null, new Pair[0]);
                C13606L0.m17210E(z10 ? 7 : 1, 16, activity, baseRadioPlaybackQueueItemProviderBuild, zBooleanValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$playContainerWithStartItemAndShuffle$1", m24904f = "PlayerHelper.kt", m24905l = {957}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47259a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CollectionItemView f47260b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f47261c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ CollectionItemView f47262d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f47263e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f47264f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f47265g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C1355a f47266h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f47267j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f47268k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f47269l;

        /* JADX INFO: renamed from: com.apple.android.music.player.L0$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC24286a<Boolean> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Context f47270a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CollectionItemView f47271b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ CollectionItemView f47272c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ int f47273d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f47274e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ boolean f47275f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C1355a f47276g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ String f47277h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f47278i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f47279j;

            public a(int i10, C1355a c1355a, Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
                this.f47270a = context;
                this.f47271b = collectionItemView;
                this.f47272c = collectionItemView2;
                this.f47273d = i10;
                this.f47274e = z10;
                this.f47275f = z11;
                this.f47276g = c1355a;
                this.f47277h = str;
                this.f47278i = z12;
                this.f47279j = z13;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p922w2.InterfaceC24286a
            public final void accept(Boolean bool) {
                AbstractC25927m abstractC25927mM32293h;
                CollectionItemView collectionItemView;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                boolean zBooleanValue = bool.booleanValue();
                PlaybackQueueItemProvider playbackQueueItemProviderM17238m = C13606L0.m17238m(C13606L0.f47246a, this.f47270a, this.f47271b, this.f47272c, this.f47273d, this.f47274e, this.f47275f, this.f47276g, this.f47277h, 64);
                if (playbackQueueItemProviderM17238m != null) {
                    playbackQueueItemProviderM17238m.getId();
                    playbackQueueItemProviderM17238m.getStartItemIndex();
                    playbackQueueItemProviderM17238m.getItemCount();
                    Context context = this.f47270a;
                    boolean z10 = this.f47278i;
                    CollectionItemView collectionItemView2 = this.f47271b;
                    if (!z10) {
                        if (!this.f47279j || (collectionItemView = this.f47272c) == null) {
                            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                            EnumC13331b.m16898E(context, collectionItemView2, ClickEvent.ClickTargetType.shelfItem, null, new Pair[0]);
                        } else {
                            EnumC13331b.m16899F(context, collectionItemView, collectionItemView2);
                        }
                    }
                    if (playbackQueueItemProviderM17238m.getItemCount() > 0) {
                        PlayerMediaItem itemAtIndex = playbackQueueItemProviderM17238m.getItemAtIndex(0);
                        C13613N0 c13613n0 = new C13613N0(itemAtIndex, playbackQueueItemProviderM17238m, context, zBooleanValue);
                        if (itemAtIndex == null) {
                            c13613n0.accept(Boolean.FALSE);
                            return;
                        }
                        int type = itemAtIndex.getType();
                        boolean z11 = type == 2;
                        boolean zIsLiveRadio = itemAtIndex.isLiveRadio();
                        boolean zIsWidevineEncrypted = itemAtIndex instanceof RadioMediaItem ? ((RadioMediaItem) itemAtIndex).isWidevineEncrypted() : false;
                        if (LiveRadioConstants.isAppleMusicLiveRadio(itemAtIndex.getPlaybackStoreId()) || zIsWidevineEncrypted) {
                            c13613n0.accept(Boolean.FALSE);
                            return;
                        } else {
                            C13606L0.m17228c(context, z11, zIsLiveRadio, type == 5 || type == 3 || type == 7 || type == 4 || type == 6, c13613n0);
                            return;
                        }
                    }
                    C0135a c0135a = C13606L0.f47247b;
                    c0135a.m317d();
                    C1355a c1355a = this.f47276g;
                    boolean z12 = c1355a != null && c1355a.f4118a;
                    C3918f.a aVar = new C3918f.a();
                    aVar.f13344c = z12 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                    aVar.f13347f = false;
                    C3918f c3918f = new C3918f(aVar);
                    if (C1369o.m2323t()) {
                        int contentType = collectionItemView2.getContentType();
                        C3651d c3651dM2311h = C1369o.m2311h(collectionItemView2.getContentType(), collectionItemView2.getPersistentId());
                        if (contentType == 3 || contentType == 5) {
                            abstractC25927mM32293h = ((C10503a) C10503a.m15114d0()).mo15081d(c3651dM2311h, c3918f).m32293h(new C1364j(objArr == true ? 1 : 0));
                        } else {
                            abstractC25927mM32293h = contentType == 4 ? ((C10503a) C10503a.m15114d0()).mo15082e(c3651dM2311h, c3918f).m32293h(new C1365k(objArr2 == true ? 1 : 0)) : AbstractC25927m.m32287g(new C10530b(null));
                        }
                    } else {
                        abstractC25927mM32293h = AbstractC25927m.m32287g(new C10530b(null));
                    }
                    c0135a.mo316c(abstractC25927mM32293h.m32294i(C25431a.m31570a()).m32295j(C13615O0.f47356a, C13617P0.f47361a));
                    C13606L0.m17210E(0, 24, context, playbackQueueItemProviderM17238m, zBooleanValue);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(CollectionItemView collectionItemView, Context context, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, C1355a c1355a, String str, boolean z12, boolean z13, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f47260b = collectionItemView;
            this.f47261c = context;
            this.f47262d = collectionItemView2;
            this.f47263e = i10;
            this.f47264f = z10;
            this.f47265g = z11;
            this.f47266h = c1355a;
            this.f47267j = str;
            this.f47268k = z12;
            this.f47269l = z13;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f47260b, this.f47261c, this.f47262d, this.f47263e, this.f47264f, this.f47265g, this.f47266h, this.f47267j, this.f47268k, this.f47269l, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47259a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f47259a = 1;
                obj = C15564i.m19420b(this.f47260b, this.f47261c, false, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                C13606L0 c13606l0 = C13606L0.f47246a;
                C1355a c1355a = this.f47266h;
                String str = this.f47267j;
                Context context = this.f47261c;
                CollectionItemView collectionItemView = this.f47262d;
                CollectionItemView collectionItemView2 = this.f47260b;
                a aVar = new a(this.f47263e, c1355a, context, collectionItemView, collectionItemView2, str, this.f47264f, this.f47265g, this.f47268k, this.f47269l);
                c13606l0.getClass();
                C13606L0.m17229d(collectionItemView2, context, aVar);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$playItem$1", m24904f = "PlayerHelper.kt", m24905l = {C13449BR.repeatActionAllowed}, m24906m = "invokeSuspend")
    public static final class h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47280a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CollectionItemView f47281b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f47282c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f47283d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Map<String, Object>> f47284e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Pair<String, Object>[] f47285f;

        /* JADX INFO: renamed from: com.apple.android.music.player.L0$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC24286a<Boolean> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CollectionItemView f47286a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f47287b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f47288c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ List<Map<String, Object>> f47289d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Pair<String, Object>[] f47290e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(CollectionItemView collectionItemView, Context context, boolean z10, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>[] pairArr) {
                this.f47286a = collectionItemView;
                this.f47287b = context;
                this.f47288c = z10;
                this.f47289d = list;
                this.f47290e = pairArr;
            }

            @Override // p922w2.InterfaceC24286a
            public final void accept(Boolean bool) {
                PlaybackQueueItemProvider playbackQueueItemProviderBuild;
                boolean zBooleanValue = bool.booleanValue();
                CollectionItemView collectionItemView = this.f47286a;
                if (collectionItemView instanceof PlaybackItem) {
                    PlaybackItem playbackItem = (PlaybackItem) collectionItemView;
                    boolean zIsInLibrary = playbackItem.isInLibrary();
                    Context context = this.f47287b;
                    if (zIsInLibrary) {
                        LibraryItemPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).playActivityFeatureName(C13606L0.m17240o(context));
                        C13606L0.f47246a.getClass();
                        playbackQueueItemProviderBuild = builderPlayActivityFeatureName.isMirroringRemoteQueue(C13606L0.m17241p()).build();
                    } else {
                        ItemListPlaybackQueueItemProvider.Builder builderRecommendationId = new ItemListPlaybackQueueItemProvider.Builder().item(playbackItem).playActivityFeatureName(C13606L0.m17240o(context)).recommendationId(playbackItem.getRecommendationId());
                        C13606L0.f47246a.getClass();
                        playbackQueueItemProviderBuild = builderRecommendationId.isMirroringRemoteQueue(C13606L0.m17241p()).build();
                    }
                    if (!this.f47288c) {
                        Pair<String, Object>[] pairArr = this.f47290e;
                        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                        EnumC13331b.m16898E(context, collectionItemView, ClickEvent.ClickTargetType.shelfItem, this.f47289d, pairArr2);
                    }
                    C19981l.m26522d(playbackQueueItemProviderBuild);
                    C13606L0.m17210E(0, 24, context, playbackQueueItemProviderBuild, zBooleanValue);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(CollectionItemView collectionItemView, Context context, boolean z10, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>[] pairArr, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f47281b = collectionItemView;
            this.f47282c = context;
            this.f47283d = z10;
            this.f47284e = list;
            this.f47285f = pairArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f47281b, this.f47282c, this.f47283d, this.f47284e, this.f47285f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47280a;
            CollectionItemView collectionItemView = this.f47281b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f47280a = 1;
                obj = C15564i.m19420b(collectionItemView, this.f47282c, false, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                C13606L0.f47246a.getClass();
                if (!C13606L0.m17230e(null, collectionItemView)) {
                    return Unit.f64582a;
                }
                if (C13606L0.m17232g(collectionItemView)) {
                    return Unit.f64582a;
                }
                Pair<String, Object>[] pairArr = this.f47285f;
                boolean z10 = this.f47283d;
                CollectionItemView collectionItemView2 = this.f47281b;
                Context context = this.f47282c;
                C13606L0.m17229d(collectionItemView2, context, new a(collectionItemView2, context, z10, this.f47284e, pairArr));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$playItem$2", m24904f = "PlayerHelper.kt", m24905l = {C13449BR.subtitle}, m24906m = "invokeSuspend")
    public static final class i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47291a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CollectionItemView f47292b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f47293c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f47294d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f47295e;

        /* JADX INFO: renamed from: com.apple.android.music.player.L0$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC24286a<Boolean> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CollectionItemView f47296a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f47297b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f47298c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ int f47299d;

            public a(int i10, int i11, Context context, CollectionItemView collectionItemView) {
                this.f47296a = collectionItemView;
                this.f47297b = context;
                this.f47298c = i10;
                this.f47299d = i11;
            }

            @Override // p922w2.InterfaceC24286a
            public final void accept(Boolean bool) {
                PlaybackQueueItemProvider playbackQueueItemProviderBuild;
                boolean zBooleanValue = bool.booleanValue();
                CollectionItemView collectionItemView = this.f47296a;
                if (collectionItemView instanceof PlaybackItem) {
                    boolean zIsInLibrary = collectionItemView.isInLibrary();
                    Context context = this.f47297b;
                    if (zIsInLibrary) {
                        LibraryItemPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).playActivityFeatureName(C13606L0.m17240o(context));
                        C13606L0.f47246a.getClass();
                        playbackQueueItemProviderBuild = builderPlayActivityFeatureName.isMirroringRemoteQueue(C13606L0.m17241p()).build();
                    } else {
                        ItemListPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName2 = new ItemListPlaybackQueueItemProvider.Builder().item((PlaybackItem) collectionItemView).playActivityFeatureName(C13606L0.m17240o(context));
                        C13606L0.f47246a.getClass();
                        playbackQueueItemProviderBuild = builderPlayActivityFeatureName2.isMirroringRemoteQueue(C13606L0.m17241p()).build();
                    }
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    EnumC13331b.m16898E(context, collectionItemView, ClickEvent.ClickTargetType.shelfItem, null, new Pair[0]);
                    C19981l.m26522d(playbackQueueItemProviderBuild);
                    C13606L0.m17209D(this.f47298c, this.f47299d, context, playbackQueueItemProviderBuild, zBooleanValue);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CollectionItemView collectionItemView, Context context, int i10, int i11, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f47292b = collectionItemView;
            this.f47293c = context;
            this.f47294d = i10;
            this.f47295e = i11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f47292b, this.f47293c, this.f47294d, this.f47295e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47291a;
            Context context = this.f47293c;
            CollectionItemView collectionItemView = this.f47292b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f47291a = 1;
                obj = C15564i.m19420b(collectionItemView, context, false, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                C13606L0.f47246a.getClass();
                if (C13606L0.m17232g(collectionItemView)) {
                    return Unit.f64582a;
                }
                if (!C13606L0.m17230e(null, collectionItemView)) {
                    return Unit.f64582a;
                }
                C13606L0.m17229d(collectionItemView, context, new a(this.f47294d, this.f47295e, context, collectionItemView));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements InterfaceC24286a<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1355a f47300a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f47301b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f47302c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f47303d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f47304e;

        public j(C1355a c1355a, String str, Context context, boolean z10, int i10) {
            this.f47300a = c1355a;
            this.f47301b = str;
            this.f47302c = context;
            this.f47303d = z10;
            this.f47304e = i10;
        }

        @Override // p922w2.InterfaceC24286a
        public final void accept(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            C1355a c1355a = this.f47300a;
            int i10 = c1355a.f4119b;
            if (i10 == 0) {
                i10 = 1;
            }
            boolean zM16056T = C11931r.m16056T(i10);
            int i11 = c1355a.f4120c;
            if (zM16056T || C11931r.m16056T(i11)) {
                C3671p.m5695l();
            }
            Context context = this.f47302c;
            String strM17240o = this.f47301b;
            if (strM17240o == null || strM17240o.length() == 0) {
                strM17240o = C13606L0.m17240o(context);
            }
            PlaybackQueueItemProvider playbackQueueItemProviderBuild = new LibraryCollectionPlaybackQueueItemProvider.Builder(i10, c1355a.f4121d).shuffleMode(this.f47303d ? 1 : 0).startItemIndex(this.f47304e).filterOfflineContent(c1355a.f4118a).filterSubType(i11).filterByEntities(c1355a.f4123f).playActivityFeatureName(strM17240o).filterFavoriteItems(c1355a.f4124g).build();
            C19981l.m26522d(playbackQueueItemProviderBuild);
            C13606L0.m17210E(0, 24, context, playbackQueueItemProviderBuild, zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.L0$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements C19132a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WeakReference<Context> f47305a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaybackQueueItemProvider f47306b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47307c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f47308d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f47309e;

        public k(WeakReference<Context> weakReference, PlaybackQueueItemProvider playbackQueueItemProvider, int i10, int i11, boolean z10) {
            this.f47305a = weakReference;
            this.f47306b = playbackQueueItemProvider;
            this.f47307c = i10;
            this.f47308d = i11;
            this.f47309e = z10;
        }

        @Override // p692ia.C19132a.a
        public final void onBrowserConnected(C2806x mediaBrowser) {
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
            Context context = this.f47305a.get();
            if (context == null) {
                C13606L0 c13606l0 = C13606L0.f47246a;
                return;
            }
            C13606L0.f47246a.getClass();
            C13606L0.m17225T(this.f47307c, this.f47308d, context, this.f47306b, this.f47309e);
        }

        @Override // p692ia.C19132a.a
        public final void onConnectionFailed() {
            C13606L0 c13606l0 = C13606L0.f47246a;
            this.f47306b.getId();
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m17206A(CollectionItemView collectionItemView, int i10, boolean z10, C1355a c1355a, Context context, String str) {
        if (m17234i(collectionItemView) && m17230e(null, collectionItemView) && m17231f(context, collectionItemView) && !m17232g(collectionItemView)) {
            m17229d(collectionItemView, context, new j(c1355a, str, context, z10, i10));
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m17207B(MediaEntity mediaEntity, Context context, C3934f c3934f) {
        C19981l.m26525g(context, "context");
        if (mediaEntity != null) {
            int contentType = mediaEntity.getContentType();
            if (contentType != 1 && contentType != 2) {
                if (contentType == 3 || contentType == 4) {
                    m17242q(C1355a.f4117h, context, mediaEntity.toCollectionItemView(null));
                    return;
                } else if (contentType == 9) {
                    m17214I(mediaEntity.getUrl(), context, c3934f);
                    return;
                } else if (contentType != 30 && contentType != 33) {
                    return;
                }
            }
            m17245t(mediaEntity.toCollectionItemView(null), context, false, null, new Pair[0]);
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m17208C(CollectionItemView collectionItemView, Context context, C1355a c1355a, int i10, C13643a1 c13643a1) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        if (!m17234i(collectionItemView) && c13643a1 != null) {
            c13643a1.invoke(Boolean.FALSE);
        }
        if (!m17230e(null, collectionItemView) && c13643a1 != null) {
            c13643a1.invoke(Boolean.FALSE);
        }
        C4101g.m6221c(m17220O(context), null, null, new C13624R0(collectionItemView, context, i10, c1355a, c13643a1, null), 3);
    }

    /* JADX INFO: renamed from: D */
    public static final void m17209D(int i10, int i11, Context context, PlaybackQueueItemProvider queueItemProvider, boolean z10) {
        C19981l.m26525g(queueItemProvider, "queueItemProvider");
        C19981l.m26525g(context, "context");
        queueItemProvider.getId();
        queueItemProvider.getStartItemIndex();
        queueItemProvider.getItemCount();
        if (C19132a.f61314f != null) {
            f47246a.getClass();
            m17225T(i10, i11, context, queueItemProvider, z10);
            return;
        }
        WeakReference weakReference = new WeakReference(context);
        C19132a c19132a = C19132a.f61309a;
        k kVar = new k(weakReference, queueItemProvider, i10, i11, z10);
        c19132a.getClass();
        C19132a.m25374c(kVar);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m17210E(int i10, int i11, Context context, PlaybackQueueItemProvider playbackQueueItemProvider, boolean z10) {
        if ((i11 & 8) != 0) {
            i10 = 1;
        }
        m17209D(i10, -1, context, playbackQueueItemProvider, z10);
    }

    /* JADX INFO: renamed from: F */
    public static final void m17211F(C3934f c3934f, Context context, ClickEvent.ClickTargetType targetType, CollectionItemView collectionItemView, String str, ArrayList arrayList, Pair... actionDetailItems) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(targetType, "targetType");
        C19981l.m26525g(actionDetailItems, "actionDetailItems");
        if (collectionItemView == null) {
            return;
        }
        f47246a.getClass();
        if (m17235j()) {
            if ((!m17218M(collectionItemView) || m17234i(collectionItemView)) && m17233h(context) && m17231f(context, collectionItemView)) {
                if (!collectionItemView.getIsMediaKindVideo() || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) {
                    m17229d(collectionItemView, context, new C13628T0(c3934f, context, targetType, collectionItemView, str, arrayList, actionDetailItems));
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public static final void m17212G(Context context, CollectionItemView collectionItemView, boolean z10) {
        C19981l.m26525g(context, "context");
        C3934f.a aVar = new C3934f.a();
        aVar.f13431a = z10;
        aVar.f13432b = true;
        C3934f c3934fM6042a = aVar.m6042a();
        f47246a.getClass();
        m17213H(collectionItemView, context, c3934fM6042a);
    }

    /* JADX INFO: renamed from: H */
    public static void m17213H(CollectionItemView collectionItemView, Context context, C3934f c3934f) {
        C19981l.m26525g(context, "context");
        m17211F(c3934f, context, ClickEvent.ClickTargetType.shelfItem, collectionItemView, c3934f.f13428a ? "transient" : null, null, new Pair[0]);
    }

    /* JADX INFO: renamed from: I */
    public static final void m17214I(String str, Context context, C3934f c3934f) {
        String lastPathSegment;
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        RadioStation radioStation = null;
        if (str != null && str.length() != 0 && (lastPathSegment = Uri.parse(str).getLastPathSegment()) != null && lastPathSegment.length() != 0) {
            radioStation = new RadioStation();
            int iM2858O = C1708A.m2858O(lastPathSegment, "id", 0, false, 6);
            if (iM2858O != -1) {
                String strSubstring = lastPathSegment.substring(iM2858O + 2);
                C19981l.m26524f(strSubstring, "substring(...)");
                radioStation.setId(strSubstring);
            } else {
                radioStation.setId(lastPathSegment);
            }
            radioStation.getId();
            if (radioStation.getId() != null) {
                C3934f.a aVar = new C3934f.a();
                aVar.f13431a = false;
                aVar.f13432b = true;
                radioStation.setRecommendationId(aVar.m6042a().f13430c);
            }
        }
        if (radioStation == null || radioStation.getId() == null) {
            return;
        }
        radioStation.setRecommendationId(c3934f.f13430c);
        m17213H(radioStation, context, c3934f);
    }

    /* JADX INFO: renamed from: J */
    public static void m17215J(Context context, String str) {
        C3934f.a aVar = new C3934f.a();
        aVar.f13431a = true;
        aVar.f13432b = true;
        m17214I(str, context, aVar.m6042a());
    }

    /* JADX INFO: renamed from: K */
    public static final void m17216K(CollectionItemView collectionItemView, C1355a c1355a, Context context, boolean z10, String str) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        m17243r(-1, c1355a, context, collectionItemView, null, str, true, false, false, z10);
    }

    /* JADX INFO: renamed from: L */
    public static final void m17217L(C1355a c1355a, Context context, String str) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        m17206A(null, -1, true, c1355a, context, str);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m17218M(CollectionItemView collectionItemView) {
        if (m17241p()) {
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

    /* JADX INFO: renamed from: N */
    public static final void m17219N(CollectionItemView collectionItemView, C1355a c1355a, Context context, boolean z10, String str) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        m17243r(-1, c1355a, context, collectionItemView, null, str, false, true, false, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public static InterfaceC4052G m17220O(Context context) {
        return context instanceof ActivityC18198i ? C0911a.m1575g((InterfaceC9131C) context) : C4054H.m6142a(C4087Y.f13771b);
    }

    /* JADX INFO: renamed from: P */
    public static final void m17221P(Context context, boolean z10) {
        C2806x c2806x = C19132a.f61314f;
        if (!(context instanceof BaseActivity) || c2806x == null) {
            return;
        }
        Bundle bundle = new Bundle(1);
        bundle.putBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, z10);
        c2806x.m4128q0(new C2775r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle), bundle);
    }

    /* JADX INFO: renamed from: Q */
    public static final void m17222Q(int i10) {
        Bundle bundleM2287b = C1360f.m2287b(i10, MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED);
        C2775r4 c2775r4 = new C2775r4(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION, bundleM2287b);
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            C19981l.m26522d(c2806x.m4128q0(c2775r4, bundleM2287b));
        }
    }

    /* JADX INFO: renamed from: R */
    public static final void m17223R(ActivityC9033t activityC9033t, boolean z10) {
        if (activityC9033t != null) {
            if (z10) {
                activityC9033t.getWindow().addFlags(128);
            } else {
                activityC9033t.getWindow().clearFlags(128);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static final C11378b m17224S(BaseActivity baseActivity, PlaybackQueueReplaceException playbackQueueReplaceException) {
        String string;
        int i10 = 1;
        int i11 = 3;
        final PlaybackQueueItemProvider queueItemProvider = playbackQueueReplaceException.getQueueItemProvider();
        if (queueItemProvider == null) {
            return null;
        }
        ViewOnClickListenerC10918Q viewOnClickListenerC10918Q = new ViewOnClickListenerC10918Q(queueItemProvider, i11);
        ViewOnClickListenerC11803k viewOnClickListenerC11803k = new ViewOnClickListenerC11803k(queueItemProvider, i11);
        ViewOnClickListenerC13353b viewOnClickListenerC13353b = new ViewOnClickListenerC13353b(queueItemProvider, i10);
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
        C19981l.m26522d(string);
        ArrayList<C11378b.d> arrayList = new ArrayList<>(3);
        arrayList.add(new C11378b.d(baseActivity.getString(R.string.up_next_clear_dialog_button_keep), viewOnClickListenerC10918Q));
        arrayList.add(new C11378b.d(baseActivity.getString(R.string.up_next_clear_dialog_button_clear), viewOnClickListenerC11803k));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(baseActivity.getString(R.string.cancel), viewOnClickListenerC13353b));
        cVarM3638d.f41407b = string;
        cVarM3638d.f41408c = arrayList;
        C11378b.e eVar = C11378b.e.VERTICAL;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        cVarM3638d.f41409d = true;
        cVarM3638d.f41410e = onDismissListener;
        C11378b c11378bM15723e1 = C11378b.m15723e1(cVarM3638d);
        c11378bM15723e1.show(baseActivity.m12337M(), "b");
        return c11378bM15723e1;
    }

    /* JADX INFO: renamed from: T */
    public static void m17225T(int i10, int i11, Context context, PlaybackQueueItemProvider playbackQueueItemProvider, boolean z10) {
        C19422c c19422c = C19422c.f62311a;
        C7858c c7858c = C4087Y.f13770a;
        C19422c.a aVar = (C19422c.a) C4101g.m6222d(ExecutorC7857b.f26834b, new C19437h(2, null));
        if (!aVar.f62345a || System.currentTimeMillis() >= aVar.f62346b + 6.048E8d) {
            Object systemService = context.getSystemService("activity");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            if (((ActivityManager) systemService).isBackgroundRestricted()) {
                C18088c.m24076c(new Exception("Backround Optimizations is initialized"));
                C11378b.d dVar = new C11378b.d(context.getString(R.string.battery_setting_on_dialog_button_positive), new ViewOnClickListenerC10865P(context, 1));
                C11378b.d dVar2 = new C11378b.d(context.getString(R.string.battery_setting_on_dialog_button_negative), null);
                ArrayList<C11378b.d> arrayList = new ArrayList<>();
                arrayList.add(dVar2);
                arrayList.add(dVar);
                C11378b.c cVar = new C11378b.c();
                cVar.f41408c = arrayList;
                cVar.f41407b = context.getString(R.string.battery_setting_on_dialog_message);
                C11378b.m15723e1(cVar).show(((BaseActivity) context).m12337M(), "didShowIsBackgroundRestricted");
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C3938j.m6044c().m6046d(new C3483a("BackgroundRestrictedDialog", arrayList, 0, ""));
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62293I, Boolean.TRUE);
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
        C2775r4 c2775r4 = new C2775r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle);
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            C19981l.m26522d(c2806x.m4128q0(c2775r4, bundle));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m17226a(C13606L0 c13606l0, PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        c13606l0.getClass();
        C2806x c2806x = C19132a.f61314f;
        if (c2806x == null) {
            return;
        }
        Bundle bundle = new Bundle(2);
        bundle.putParcelable(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER, playbackQueueItemProvider);
        bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, i10);
        c2806x.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS, bundle), bundle);
    }

    /* JADX INFO: renamed from: b */
    public static final void m17227b(C1355a c1355a, Context context, CollectionItemView collectionItemView) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        if (m17234i(collectionItemView) && m17230e(null, collectionItemView)) {
            C4101g.m6221c(m17220O(context), null, null, new a(collectionItemView, context, c1355a, null), 3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m17228c(Context context, boolean z10, boolean z11, boolean z12, InterfaceC24286a interfaceC24286a) {
        if (context instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) context;
            if (baseActivity.f42364x0) {
                if ((!z10 && !z11 && !z12) || C19367B.m25673a()) {
                    interfaceC24286a.accept(Boolean.FALSE);
                    return true;
                }
                if (z10) {
                    baseActivity.showCastVideoNotSupported(baseActivity, interfaceC24286a);
                    return false;
                }
                if (z11) {
                    baseActivity.showCastRadioNotSupported(baseActivity, interfaceC24286a);
                    return false;
                }
                baseActivity.showCastNotSupported(baseActivity, interfaceC24286a);
                return false;
            }
        }
        interfaceC24286a.accept(Boolean.FALSE);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m17229d(CollectionItemView collectionItemView, Context context, InterfaceC24286a interfaceC24286a) {
        boolean zHasWidevineEncryption;
        if (collectionItemView == null) {
            interfaceC24286a.accept(Boolean.FALSE);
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
            return m17228c(context, z11, z10, z12, interfaceC24286a);
        }
        interfaceC24286a.accept(Boolean.FALSE);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17230e(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        if (collectionItemView2 != null) {
            if (collectionItemView2.isArtistUploadedContent()) {
                return true;
            }
            if (!collectionItemView2.isPlayableContent()) {
                C20390b c20390bM26863b = C20390b.m26863b();
                collectionItemView2.getTitle();
                c20390bM26863b.m26867f(new ShowSongRevokedDialogEvent());
                return false;
            }
        }
        if (collectionItemView == null || collectionItemView.isPlayableContent()) {
            return true;
        }
        C20390b c20390bM26863b2 = C20390b.m26863b();
        collectionItemView.getTitle();
        c20390bM26863b2.m26867f(new ShowSongRevokedDialogEvent());
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m17231f(Context context, CollectionItemView collectionItemView) {
        if (collectionItemView == null || !collectionItemView.isExplicit() || C19404U.m25731c()) {
            return true;
        }
        if ((collectionItemView instanceof Album) && ((Album) collectionItemView).isHasCleanTracks()) {
            return true;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null && bagConfigM3016b.getIsExplicitAgeVerificationRequired() && "korea".equalsIgnoreCase(bagConfigM3016b.getExplicitBadgeTreatment()) && !((Boolean) ((InterfaceC4899x0) C19388L0.f62096p.getValue()).getValue()).booleanValue()) {
            if (!(context instanceof BaseActivity)) {
                return false;
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("adamId", collectionItemView.getId());
            C15504K0 c15504k0 = new C15504K0("korAgeVerificationUrl");
            c15504k0.f52523c = m17240o(context);
            c15504k0.f52522b = "";
            c15504k0.f52524d = map;
            ((BaseActivity) context).mo15651q0(c15504k0);
            return false;
        }
        if (!(context instanceof ActivityC18198i)) {
            return false;
        }
        ActivityC18198i activityC18198i = (ActivityC18198i) context;
        new b(activityC18198i);
        InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(ActivityViewModel.class);
        new c(activityC18198i);
        new d(activityC18198i);
        C9167f0 viewModelStore = activityC18198i.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = activityC18198i.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, activityC18198i.getDefaultViewModelCreationExtras());
        String strMo26514h = interfaceC23815dMo26494b.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b)).notifyEvent(14, Boolean.TRUE);
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m17232g(CollectionItemView collectionItemView) {
        return (collectionItemView == null || !(collectionItemView instanceof MusicVideo) || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m17233h(Context context) {
        C18715d.m24829d().getClass();
        if (!C18715d.m24831f(context)) {
            C18715d.m24834i(context);
            return false;
        }
        if (!C18715d.m24830e(context) || C19465u0.m25819a()) {
            return true;
        }
        C18715d.m24836k(context);
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m17234i(CollectionItemView collectionItemView) {
        if (m17241p()) {
            return true;
        }
        C4777a.f15977a.getClass();
        boolean zM7056j = C4777a.m7056j();
        if (!zM7056j) {
            C20390b.m26863b().m26867f(new UpsellEvent(collectionItemView));
        }
        return zM7056j;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m17235j() {
        if (C0001b.m7g()) {
            return true;
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7057k()) {
            return true;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C4101g.m6221c(m17220O(AppleMusicApplication.C10541a.m15193a()), null, null, new e(2, null), 3);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static final CharSequence m17236k(SongInfo.SongInfoPtr songInfo) {
        C19981l.m26525g(songInfo, "songInfo");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String strM4026e = C2521r.m4026e(R.string.writers_credits_prefix, "getString(...)");
        StringVector.StringVectorNative songwriters = songInfo.get().getSongwriters(songInfo.get().getLanguage());
        if (songwriters == null || songwriters.size() <= 0) {
            return "";
        }
        int size = (int) songwriters.size();
        int i10 = 0;
        while (i10 < size) {
            strM4026e = C0002c.m10d(C0002c.m10d(strM4026e, i10 > 0 ? ", " : " "), songwriters.get(i10));
            i10++;
        }
        Spanned spannedFromHtml = Html.fromHtml(strM4026e);
        C19981l.m26524f(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
    
        if (r8 != 42) goto L106;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PlaybackQueueItemProvider m17237l(Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, int i11, C1355a c1355a, String str) {
        C19981l.m26525g(context, "context");
        C1355a c1355a2 = c1355a == null ? C1355a.f4117h : c1355a;
        if (collectionItemView != null) {
            collectionItemView.getContentType();
            collectionItemView.isInLibrary();
            collectionItemView.getLibraryContainerState();
            if (collectionItemView2 != null) {
                collectionItemView2.getPersistentId();
            }
            boolean z12 = c1355a2.f4122e;
            collectionItemView.getRecommendationId();
            Objects.toString(collectionItemView2);
            int i12 = z11 ? 0 : -1;
            String strM17240o = (str == null || str.length() == 0) ? m17240o(context) : str;
            int contentType = collectionItemView.getContentType();
            if (contentType != 1 && contentType != 2) {
                long j10 = c1355a2.f4121d;
                int i13 = c1355a2.f4119b;
                boolean z13 = c1355a2.f4118a;
                if (contentType != 3) {
                    if (contentType == 4) {
                        if (!collectionItemView.isInLibrary()) {
                            if (collectionItemView instanceof Playlist) {
                                Playlist playlist = (Playlist) collectionItemView;
                                Map<String, CollectionItemView> children = playlist.getChildren();
                                C19981l.m26524f(children, "getChildren(...)");
                                if (!children.isEmpty()) {
                                    return new ItemListPlaybackQueueItemProvider.Builder().playlist(playlist).setIsPartial(playlist.getIsPartial()).startItemIndex(i10).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
                                }
                            }
                            return new StorePlaybackQueueItemProvider.Builder(collectionItemView.getId()).startItemIndex(i10).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).recommendationId(collectionItemView.getRecommendationId()).playlistVersionHash(collectionItemView instanceof PlaylistCollectionItem ? ((PlaylistCollectionItem) collectionItemView).getVersionHash() : null).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
                        }
                        if ((collectionItemView2 == null || collectionItemView2.getPersistentId() == 0) && collectionItemView2 != null) {
                            if (collectionItemView instanceof Playlist) {
                                Playlist playlist2 = (Playlist) collectionItemView;
                                Map<String, CollectionItemView> children2 = playlist2.getChildren();
                                C19981l.m26524f(children2, "getChildren(...)");
                                if (!children2.isEmpty()) {
                                    return new ItemListPlaybackQueueItemProvider.Builder().playlist(playlist2).startItemIndex(i10).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
                                }
                            }
                            return new StorePlaybackQueueItemProvider.Builder(collectionItemView.getId()).startItemIndex(i10).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).recommendationId(collectionItemView.getRecommendationId()).playlistVersionHash(collectionItemView instanceof PlaylistCollectionItem ? ((PlaylistCollectionItem) collectionItemView).getVersionHash() : null).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
                        }
                        String versionHash = collectionItemView instanceof PlaylistCollectionItem ? ((PlaylistCollectionItem) collectionItemView).getVersionHash() : null;
                        LibraryItemPlaybackQueueItemProvider.Builder builder = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView);
                        builder.startItemIndex(i10);
                        builder.shuffleMode(z10 ? 1 : 0);
                        builder.globalShuffleMode(i12);
                        builder.playActivityFeatureName(strM17240o);
                        builder.recommendationId(collectionItemView.getRecommendationId());
                        builder.playlistVersionHash(versionHash);
                        builder.filterOfflineContent(z13);
                        builder.filterByContentType(i13);
                        builder.filterById(j10);
                        builder.setInsertionNotificationMode(i11);
                        builder.isMirroringRemoteQueue(m17241p());
                        return builder.build();
                    }
                    if (contentType != 5) {
                        if (contentType != 14) {
                            if (contentType != 27) {
                                if (contentType != 30) {
                                    if (contentType != 36) {
                                    }
                                }
                            }
                        }
                    }
                }
                if (collectionItemView.getLibraryContainerState() == 3 || c1355a2.f4122e) {
                    LibraryItemPlaybackQueueItemProvider.Builder builder2 = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView);
                    builder2.startItemIndex(i10);
                    builder2.shuffleMode(z10 ? 1 : 0);
                    builder2.globalShuffleMode(i12);
                    builder2.playActivityFeatureName(strM17240o);
                    builder2.recommendationId(collectionItemView.getRecommendationId());
                    builder2.filterOfflineContent(z13);
                    builder2.filterByContentType(i13);
                    builder2.filterById(j10);
                    builder2.setInsertionNotificationMode(i11);
                    builder2.isMirroringRemoteQueue(m17241p());
                    return builder2.build();
                }
                if (collectionItemView instanceof Album) {
                    Album album = (Album) collectionItemView;
                    Map<String, CollectionItemView> children3 = album.getChildren();
                    C19981l.m26524f(children3, "getChildren(...)");
                    if (!children3.isEmpty()) {
                        return new ItemListPlaybackQueueItemProvider.Builder().album(album).startItemIndex(i10).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
                    }
                }
                if (collectionItemView.getId() != null) {
                    String id2 = collectionItemView.getId();
                    C19981l.m26524f(id2, "getId(...)");
                    if (id2.length() > 0) {
                        return new StorePlaybackQueueItemProvider.Builder(collectionItemView.getId()).startItemIndex(i10).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).recommendationId(collectionItemView.getRecommendationId()).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
                    }
                }
                C0532k.m1028e();
                return null;
            }
            if (!(collectionItemView instanceof PlaybackItem)) {
                return new StorePlaybackQueueItemProvider.Builder(collectionItemView.getId()).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
            }
            PlaybackItem playbackItem = (PlaybackItem) collectionItemView;
            return playbackItem.isInLibrary() ? new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build() : new ItemListPlaybackQueueItemProvider.Builder().item(playbackItem).shuffleMode(z10 ? 1 : 0).globalShuffleMode(i12).playActivityFeatureName(strM17240o).setInsertionNotificationMode(i11).isMirroringRemoteQueue(m17241p()).build();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ PlaybackQueueItemProvider m17238m(C13606L0 c13606l0, Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, C1355a c1355a, String str, int i11) {
        C1355a c1355a2 = (i11 & 128) != 0 ? C1355a.f4117h : c1355a;
        String str2 = (i11 & 256) != 0 ? null : str;
        c13606l0.getClass();
        return m17237l(context, collectionItemView, collectionItemView2, i10, z10, z11, 2, c1355a2, str2);
    }

    /* JADX INFO: renamed from: n */
    public static final void m17239n(Activity context, CollectionItemView collectionItemView) {
        C19981l.m26525g(context, "context");
        if (collectionItemView == null) {
            return;
        }
        f47246a.getClass();
        if (m17234i(collectionItemView) && m17233h(context)) {
            if (collectionItemView.getId() != null) {
                m17229d(collectionItemView, context, new f(context, collectionItemView));
                return;
            }
            if (context instanceof BaseActivity) {
                C11378b.c cVar = new C11378b.c();
                cVar.f41406a = context.getString(R.string.radio_error_dialog_title);
                cVar.f41407b = context.getString(R.string.radio_error_dialog_message);
                ((BaseActivity) context).mo15647l0(cVar);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static final String m17240o(Context context) {
        if (!(context instanceof TopNavigationActivity)) {
            return "widget";
        }
        String str = ((TopNavigationActivity) context).f42489W0;
        C19981l.m26522d(str);
        return str;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m17241p() {
        return C13635X.m17273a().f47560b instanceof C7955f;
    }

    /* JADX INFO: renamed from: q */
    public static final void m17242q(C1355a c1355a, Context context, CollectionItemView collectionItemView) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        m17243r(-1, c1355a, context, collectionItemView, null, null, false, false, false, false);
    }

    /* JADX INFO: renamed from: r */
    public static void m17243r(int i10, C1355a c1355a, Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (m17234i(collectionItemView2 == null ? collectionItemView : collectionItemView2) && m17230e(collectionItemView, collectionItemView2) && m17231f(context, collectionItemView2) && m17231f(context, collectionItemView)) {
            C4101g.m6221c(m17220O(context), null, null, new g(collectionItemView2, context, collectionItemView, i10, z10, z11, c1355a, str, z13, z12, null), 3);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m17244s(int i10, int i11, Context context, CollectionItemView item) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        if (m17218M(item) || m17235j()) {
            if ((!m17218M(item) || m17234i(item)) && m17231f(context, item)) {
                C4101g.m6221c(m17220O(context), null, null, new i(item, context, i10, i11, null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m17245t(CollectionItemView collectionItemView, Context context, boolean z10, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>... pairArr) {
        C19981l.m26525g(context, "context");
        if (collectionItemView == null) {
            return;
        }
        f47246a.getClass();
        if (m17218M(collectionItemView) || m17235j()) {
            if ((!m17218M(collectionItemView) || m17234i(collectionItemView)) && m17231f(context, collectionItemView)) {
                C4101g.m6221c(m17220O(context), null, null, new h(collectionItemView, context, z10, list, pairArr, null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m17246u(CollectionItemView collectionItemView, Context context, Pair<String, Object>... pairArr) {
        C19981l.m26525g(context, "context");
        m17245t(collectionItemView, context, false, null, pairArr);
    }

    /* JADX INFO: renamed from: v */
    public static final void m17247v(InterfaceC8239f interfaceC8239f, CollectionItemView startItem, Context context, String str, List<? extends Map<String, ? extends Object>> list, Pair<String, Object>... pairArr) {
        C19981l.m26525g(startItem, "startItem");
        C19981l.m26525g(context, "context");
        m17250y(interfaceC8239f, startItem, false, false, context, str, list, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), null, 256);
    }

    /* JADX INFO: renamed from: w */
    public static final void m17248w(InterfaceC8239f interfaceC8239f, CollectionItemView startItem, BaseActivity context, Pair... pairArr) {
        C19981l.m26525g(startItem, "startItem");
        C19981l.m26525g(context, "context");
        m17249x(interfaceC8239f, startItem, context, null, pairArr, 24);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m17249x(InterfaceC8239f interfaceC8239f, CollectionItemView collectionItemView, Context context, String str, Pair[] pairArr, int i10) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        m17247v(interfaceC8239f, collectionItemView, context, str, null, pairArr);
    }

    /* JADX INFO: renamed from: y */
    public static void m17250y(InterfaceC8239f interfaceC8239f, final CollectionItemView startItem, boolean z10, boolean z11, final Context context, String str, final List list, final Pair[] actionDetailItems, C13604K0 c13604k0, int i10) {
        if ((i10 & 32) != 0) {
            str = null;
        }
        if ((i10 & 64) != 0) {
            list = null;
        }
        InterfaceC21222a interfaceC21222a = c13604k0;
        if ((i10 & 256) != 0) {
            interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.player.G0
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    Pair[] pairArr = actionDetailItems;
                    Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    EnumC13331b.m16898E(context, startItem, ClickEvent.ClickTargetType.shelfItem, list, pairArr2);
                    return Unit.f64582a;
                }
            };
        }
        C19981l.m26525g(startItem, "startItem");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(actionDetailItems, "actionDetailItems");
        f47246a.getClass();
        if (m17218M(startItem) || m17235j()) {
            if ((!m17218M(startItem) || m17234i(startItem)) && m17231f(context, startItem)) {
                C4101g.m6221c(m17220O(context), null, null, new C13623Q0(startItem, context, interfaceC8239f, z10, z11, str, interfaceC21222a, null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m17251z(C1355a c1355a, Context context, String str) {
        C19981l.m26525g(context, "context");
        f47246a.getClass();
        m17206A(null, -1, false, c1355a, context, str);
    }
}
