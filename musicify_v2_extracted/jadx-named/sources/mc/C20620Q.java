package mc;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.player.C13606L0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p196J4.C2806x;
import p282N8.C3934f;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p692ia.C19132a;
import p803oi.InterfaceC21237p;
import p853rc.C22953k;

/* JADX INFO: renamed from: mc.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$playItem$1", m24904f = "WidgetHelper.kt", m24905l = {866}, m24906m = "invokeSuspend")
public final class C20620Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f66969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f66970b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f66971c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f66972d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f66973e;

    /* JADX INFO: renamed from: mc.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$playItem$1$1", m24904f = "WidgetHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f66974a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1355a f66975b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f66976c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, C1355a c1355a, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f66974a = z10;
            this.f66975b = c1355a;
            this.f66976c = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f66974a, this.f66975b, this.f66976c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C20618O c20618o = C20618O.f66915a;
            boolean z10 = this.f66974a;
            Context context = this.f66976c;
            C1355a c1355a = this.f66975b;
            if (z10) {
                C13606L0.m17217L(c1355a, context, "widget");
            } else {
                C13606L0.m17251z(c1355a, context, "widget");
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.Q$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$playItem$1$2", m24904f = "WidgetHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2806x f66977a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaybackQueueItemProvider f66978b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2806x c2806x, PlaybackQueueItemProvider playbackQueueItemProvider, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f66977a = c2806x;
            this.f66978b = playbackQueueItemProvider;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f66977a, this.f66978b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C20618O c20618o = C20618O.f66915a;
            C20618O.m27172a(C20618O.f66915a, this.f66977a, this.f66978b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.Q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements C19132a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlaybackQueueItemProvider f66979a;

        /* JADX INFO: renamed from: mc.Q$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$playItem$1$3$onBrowserConnected$1", m24904f = "WidgetHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2806x f66980a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PlaybackQueueItemProvider f66981b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2806x c2806x, PlaybackQueueItemProvider playbackQueueItemProvider, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f66980a = c2806x;
                this.f66981b = playbackQueueItemProvider;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f66980a, this.f66981b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C20618O c20618o = C20618O.f66915a;
                C20618O.m27172a(C20618O.f66915a, this.f66980a, this.f66981b);
                return Unit.f64582a;
            }
        }

        public c(PlaybackQueueItemProvider playbackQueueItemProvider) {
            this.f66979a = playbackQueueItemProvider;
        }

        @Override // p692ia.C19132a.a
        public final void onBrowserConnected(C2806x mediaBrowser) {
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
            C4101g.m6221c(C20618O.f66934t, null, null, new a(mediaBrowser, this.f66979a, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20620Q(MediaEntity mediaEntity, boolean z10, Context context, int i10, Continuation<? super C20620Q> continuation) {
        super(2, continuation);
        this.f66970b = mediaEntity;
        this.f66971c = z10;
        this.f66972d = context;
        this.f66973e = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20620Q(this.f66970b, this.f66971c, this.f66972d, this.f66973e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20620Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        PlaybackQueueItemProvider playbackQueueItemProviderM17238m;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66969a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C20618O c20618o = C20618O.f66915a;
            C22953k c22953k = C22953k.f76661c;
            String cloudId = this.f66970b.getCloudId();
            if (cloudId == null) {
                cloudId = "";
            }
            this.f66969a = 1;
            obj = c22953k.m29266i(cloudId, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        if (collectionItemView == null) {
            collectionItemView = this.f66970b.toCollectionItemView(null, false);
        }
        CollectionItemView collectionItemView2 = collectionItemView;
        C20618O c20618o2 = C20618O.f66915a;
        if (collectionItemView2 != null) {
            collectionItemView2.getId();
        }
        this.f66970b.getCloudId();
        if (collectionItemView2 == null) {
            return Unit.f64582a;
        }
        if (collectionItemView2.getId() == null) {
            return Unit.f64582a;
        }
        if (this.f66970b.getContentType() == 6) {
            C1355a.b bVar = new C1355a.b();
            bVar.f4129e = true;
            long persistentId = collectionItemView2.getPersistentId();
            bVar.f4126b = 6;
            bVar.f4128d = persistentId;
            bVar.f4125a = false;
            bVar.f4131g = false;
            bVar.f4127c = 0;
            C4101g.m6221c(C20618O.f66934t, null, null, new a(this.f66971c, new C1355a(bVar), this.f66972d, null), 3);
            return Unit.f64582a;
        }
        if (collectionItemView2.getContentType() == 9) {
            C13606L0.f47246a.getClass();
            if (collectionItemView2.getId() != null) {
                C3934f.a aVar = new C3934f.a();
                aVar.f13431a = false;
                aVar.f13432b = true;
                collectionItemView2.setRecommendationId(aVar.m6042a().f13430c);
                playbackQueueItemProviderM17238m = new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView2).playActivityFeatureName("widget").recommendationId(collectionItemView2.getRecommendationId()).build();
                C19981l.m26524f(playbackQueueItemProviderM17238m, "build(...)");
            } else {
                playbackQueueItemProviderM17238m = null;
            }
        } else {
            playbackQueueItemProviderM17238m = this.f66971c ? C13606L0.m17238m(C13606L0.f47246a, this.f66972d, collectionItemView2, collectionItemView2, -1, true, false, null, null, C13449BR.totalTime) : C13606L0.m17238m(C13606L0.f47246a, this.f66972d, collectionItemView2, collectionItemView2, this.f66973e, false, true, null, null, C13449BR.totalTime);
        }
        C19132a.f61309a.getClass();
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            C4101g.m6221c(C20618O.f66934t, null, null, new b(c2806x, playbackQueueItemProviderM17238m, null), 3);
        } else {
            C19132a.m25374c(new c(playbackQueueItemProviderM17238m));
        }
        return Unit.f64582a;
    }
}
