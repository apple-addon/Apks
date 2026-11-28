package p200j8;

import J3.B;
import N8.c;
import N8.q;
import Nj.G;
import android.content.Context;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.metrics.b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1", f = "ConcertUtils.kt", l = {109, 111}, m = "invokeSuspend")
public final class v extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f60347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f60348d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1$1", f = "ConcertUtils.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f60349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f60350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f60351c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollectionItemView collectionItemView, Context context, q qVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60349a = collectionItemView;
            this.f60350b = context;
            this.f60351c = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60349a, this.f60350b, this.f60351c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            Context context = this.f60350b;
            CollectionItemView collectionItemView = this.f60349a;
            L0.G(context, collectionItemView, false);
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.PLAY;
            String id2 = collectionItemView != null ? collectionItemView.getId() : null;
            HashMap map = new HashMap();
            c.Companion.getClass();
            map.put("kind", c.C0128c.a(9));
            HashMap map2 = new HashMap();
            map2.put("actionDetails", map);
            com.apple.android.music.metrics.c.g(this.f60351c, clickTargetType, clickActionType, id2, null, null, map2, null, b.ACTION_CONTEXT_CONTEXTUAL_ACTION, B.b(Event.PAGE_DATA_SET_ID, collectionItemView != null ? collectionItemView.getRecommendationId() : null));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, Context context, q qVar, Continuation<? super v> continuation) {
        super(2, continuation);
        this.f60346b = str;
        this.f60347c = context;
        this.f60348d = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v(this.f60346b, this.f60347c, this.f60348d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (Nj.C1699g.f(r3, r4, r7) == r0) goto L26;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f60345a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L5f
            goto L61
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L5f
            goto L30
        L1c:
            p020ai.r.b(r8)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE     // Catch: java.lang.Exception -> L5f
            w9.a r8 = r8.getMediaApiWithHTTPCache()     // Catch: java.lang.Exception -> L5f
            java.lang.String r1 = r7.f60346b     // Catch: java.lang.Exception -> L5f
            r7.f60345a = r3     // Catch: java.lang.Exception -> L5f
            java.lang.Object r8 = r8.g(r1, r7)     // Catch: java.lang.Exception -> L5f
            if (r8 != r0) goto L30
            goto L5e
        L30:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> L5f
            r1 = 0
            if (r8 == 0) goto L48
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()     // Catch: java.lang.Exception -> L5f
            if (r8 == 0) goto L48
            java.lang.Object r8 = p042bi.n.S(r8)     // Catch: java.lang.Exception -> L5f
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8     // Catch: java.lang.Exception -> L5f
            if (r8 == 0) goto L48
            com.apple.android.music.model.CollectionItemView r8 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r8, r1, r3, r1)     // Catch: java.lang.Exception -> L5f
            goto L49
        L48:
            r8 = r1
        L49:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L5f
            Oj.e r3 = Uj.q.f22955a     // Catch: java.lang.Exception -> L5f
            j8.v$a r4 = new j8.v$a     // Catch: java.lang.Exception -> L5f
            android.content.Context r5 = r7.f60347c     // Catch: java.lang.Exception -> L5f
            N8.q r6 = r7.f60348d     // Catch: java.lang.Exception -> L5f
            r4.<init>(r8, r5, r6, r1)     // Catch: java.lang.Exception -> L5f
            r7.f60345a = r2     // Catch: java.lang.Exception -> L5f
            java.lang.Object r7 = Nj.C1699g.f(r3, r4, r7)     // Catch: java.lang.Exception -> L5f
            if (r7 != r0) goto L61
        L5e:
            return r0
        L5f:
            j8.w r7 = p200j8.w.f60352a
        L61:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p200j8.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
