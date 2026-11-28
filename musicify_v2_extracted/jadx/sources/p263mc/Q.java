package p263mc;

import J4.C1483x;
import N8.f;
import Nj.C1699g;
import Nj.G;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.player.L0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p362rc.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1", f = "WidgetHelper.kt", l = {866}, m = "invokeSuspend")
public final class Q extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f65316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f65317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f65318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65319e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f65320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F9.a f65321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f65322c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, F9.a aVar, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65320a = z10;
            this.f65321b = aVar;
            this.f65322c = context;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65320a, this.f65321b, this.f65322c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            O o10 = O.f65263a;
            boolean z10 = this.f65320a;
            Context context = this.f65322c;
            F9.a aVar2 = this.f65321b;
            if (z10) {
                L0.L(aVar2, context, "widget");
            } else {
                L0.z(aVar2, context, "widget");
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1$2", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1483x f65323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaybackQueueItemProvider f65324b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1483x c1483x, PlaybackQueueItemProvider playbackQueueItemProvider, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f65323a = c1483x;
            this.f65324b = playbackQueueItemProvider;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f65323a, this.f65324b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            O o10 = O.f65263a;
            O.a(O.f65263a, this.f65323a, this.f65324b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlaybackQueueItemProvider f65325a;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1$3$onBrowserConnected$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C1483x f65326a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PlaybackQueueItemProvider f65327b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1483x c1483x, PlaybackQueueItemProvider playbackQueueItemProvider, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f65326a = c1483x;
                this.f65327b = playbackQueueItemProvider;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f65326a, this.f65327b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                O o10 = O.f65263a;
                O.a(O.f65263a, this.f65326a, this.f65327b);
                return Unit.f62964a;
            }
        }

        public c(PlaybackQueueItemProvider playbackQueueItemProvider) {
            this.f65325a = playbackQueueItemProvider;
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(C1483x mediaBrowser) {
            l.g(mediaBrowser, "mediaBrowser");
            C1699g.c(O.f65281t, null, null, new a(mediaBrowser, this.f65325a, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(MediaEntity mediaEntity, boolean z10, Context context, int i10, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f65316b = mediaEntity;
        this.f65317c = z10;
        this.f65318d = context;
        this.f65319e = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f65316b, this.f65317c, this.f65318d, this.f65319e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        PlaybackQueueItemProvider playbackQueueItemProviderM;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f65315a;
        if (i10 == 0) {
            r.b(obj);
            O o10 = O.f65263a;
            k kVar = k.f74939c;
            String cloudId = this.f65316b.getCloudId();
            if (cloudId == null) {
                cloudId = "";
            }
            this.f65315a = 1;
            obj = kVar.i(cloudId, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        if (collectionItemView == null) {
            collectionItemView = this.f65316b.toCollectionItemView(null, false);
        }
        CollectionItemView collectionItemView2 = collectionItemView;
        O o11 = O.f65263a;
        if (collectionItemView2 != null) {
            collectionItemView2.getId();
        }
        this.f65316b.getCloudId();
        if (collectionItemView2 == null) {
            return Unit.f62964a;
        }
        if (collectionItemView2.getId() == null) {
            return Unit.f62964a;
        }
        if (this.f65316b.getContentType() == 6) {
            F9.a.b bVar = new F9.a.b();
            bVar.f4114e = true;
            long persistentId = collectionItemView2.getPersistentId();
            bVar.f4111b = 6;
            bVar.f4113d = persistentId;
            bVar.f4110a = false;
            bVar.f4116g = false;
            bVar.f4112c = 0;
            C1699g.c(O.f65281t, null, null, new a(this.f65317c, new F9.a(bVar), this.f65318d, null), 3);
            return Unit.f62964a;
        }
        if (collectionItemView2.getContentType() == 9) {
            L0.f45981a.getClass();
            if (collectionItemView2.getId() != null) {
                f.a aVar2 = new f.a();
                aVar2.f13262a = false;
                aVar2.f13263b = true;
                collectionItemView2.setRecommendationId(aVar2.a().f13261c);
                playbackQueueItemProviderM = new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView2).playActivityFeatureName("widget").recommendationId(collectionItemView2.getRecommendationId()).build();
                l.f(playbackQueueItemProviderM, "build(...)");
            } else {
                playbackQueueItemProviderM = null;
            }
        } else {
            playbackQueueItemProviderM = this.f65317c ? L0.m(L0.f45981a, this.f65318d, collectionItemView2, collectionItemView2, -1, true, false, null, null, BR.totalTime) : L0.m(L0.f45981a, this.f65318d, collectionItemView2, collectionItemView2, this.f65319e, false, true, null, null, BR.totalTime);
        }
        p182ia.a.f59741a.getClass();
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            C1699g.c(O.f65281t, null, null, new b(c1483x, playbackQueueItemProviderM, null), 3);
        } else {
            p182ia.a.c(new c(playbackQueueItemProviderM));
        }
        return Unit.f62964a;
    }
}
