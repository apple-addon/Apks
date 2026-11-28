package p318p7;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Xj.c;
import androidx.paging.e0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.x;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e0<MediaEntity> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f68119f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p413u3.a f68120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f68121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaApiResponse f68122e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1", f = "PlaylistCachedPagingDataSource.kt", l = {47}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f68123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f68124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f68125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e0.c<MediaEntity> f68126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ e0.d f68127e;

        /* JADX INFO: renamed from: p7.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1$1", f = "PlaylistCachedPagingDataSource.kt", l = {}, m = "invokeSuspend")
        public static final class C0800a extends i implements p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f68128a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f68129b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ e0.d f68130c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e0.c<MediaEntity> f68131d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0800a(e0.c cVar, e0.d dVar, Continuation continuation, b bVar) {
                super(2, continuation);
                this.f68129b = bVar;
                this.f68130c = dVar;
                this.f68131d = cVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0800a c0800a = new C0800a(this.f68131d, this.f68130c, continuation, this.f68129b);
                c0800a.f68128a = ((Boolean) obj).booleanValue();
                return c0800a;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C0800a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Map<String, Relationship> relationships;
                Relationship relationship;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                boolean z10 = this.f68128a;
                b bVar = this.f68129b;
                H.g(bVar.f68120c);
                List<? extends MediaEntity> listG0 = x.f36258a;
                if (z10) {
                    MediaEntity[] data = bVar.f68122e.getData();
                    MediaEntity[] entities = null;
                    MediaEntity mediaEntity = data != null ? (MediaEntity) n.W(0, data) : null;
                    Playlist playlist = mediaEntity instanceof Playlist ? (Playlist) mediaEntity : null;
                    if (playlist != null && (relationships = playlist.getRelationships()) != null && (relationship = relationships.get("tracks")) != null) {
                        entities = relationship.getEntities();
                    }
                    if (entities != null) {
                        int length = entities.length;
                        int i10 = this.f68130c.f32719a;
                        if (length > i10) {
                            listG0 = n.g0(entities, j.n(i10, entities.length));
                        }
                    }
                }
                this.f68131d.a(listG0);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e0.c cVar, e0.d dVar, Continuation continuation, b bVar) {
            super(2, continuation);
            this.f68125c = bVar;
            this.f68126d = cVar;
            this.f68127e = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f68126d, this.f68127e, continuation, this.f68125c);
            aVar.f68124b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f68123a;
            e0.c<MediaEntity> cVar = this.f68126d;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g10 = (G) this.f68124b;
                    b bVar = this.f68125c;
                    MediaApiResponse mediaApiResponse = bVar.f68122e;
                    C0800a c0800a = new C0800a(cVar, this.f68127e, null, bVar);
                    this.f68123a = 1;
                    if (mediaApiResponse.loadNextPageAsync(g10, c0800a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                cVar.a(x.f36258a);
            }
            return Unit.f62964a;
        }
    }

    public b(p413u3.a scope, ArrayList arrayList, MediaApiResponse mediaApiResponse) {
        l.g(scope, "scope");
        this.f68120c = scope;
        this.f68121d = arrayList;
        this.f68122e = mediaApiResponse;
    }

    @Override // androidx.paging.e0
    public final void g(e0.b bVar, e0.a<MediaEntity> aVar) {
        H.g(this.f68120c);
        ArrayList arrayList = this.f68121d;
        if (arrayList != null) {
            aVar.b(0, arrayList);
        } else {
            aVar.a(0, new ArrayList());
        }
    }

    @Override // androidx.paging.e0
    public final void h(e0.d dVar, e0.c<MediaEntity> cVar) {
        if (this.f68122e.hasAdditionalPages()) {
            p413u3.a aVar = this.f68120c;
            if (H.g(aVar)) {
                c cVar2 = Y.f13596a;
                C1699g.c(aVar, Xj.b.f26480b, null, new a(cVar, dVar, null, this), 2);
                return;
            }
        }
        cVar.a(x.f36258a);
    }
}
