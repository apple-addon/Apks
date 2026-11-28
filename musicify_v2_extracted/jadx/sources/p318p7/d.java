package p318p7;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Xj.b;
import Xj.c;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.e0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
public final class d extends e0<MediaEntity> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f68136g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p413u3.a f68137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaApiResponse f68138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<MediaApiResponse> f68139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediaApiResponse f68140f;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1", f = "PlaylistPositionalPagingDataSource.kt", l = {79}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f68141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f68142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f68143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e0.c<MediaEntity> f68144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ e0.d f68145e;

        /* JADX INFO: renamed from: p7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1$1", f = "PlaylistPositionalPagingDataSource.kt", l = {}, m = "invokeSuspend")
        public static final class C0801a extends i implements p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f68146a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f68147b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ e0.d f68148c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e0.c<MediaEntity> f68149d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0801a(e0.c cVar, e0.d dVar, Continuation continuation, d dVar2) {
                super(2, continuation);
                this.f68147b = dVar2;
                this.f68148c = dVar;
                this.f68149d = cVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0801a c0801a = new C0801a(this.f68149d, this.f68148c, continuation, this.f68147b);
                c0801a.f68146a = ((Boolean) obj).booleanValue();
                return c0801a;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C0801a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Map<String, Relationship> relationships;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                boolean z10 = this.f68146a;
                d dVar = this.f68147b;
                H.g(dVar.f68137c);
                List<? extends MediaEntity> listG0 = x.f36258a;
                if (z10) {
                    MediaApiResponse mediaApiResponse = dVar.f68140f;
                    if (mediaApiResponse == null) {
                        l.m("playlistResponse");
                        throw null;
                    }
                    MediaEntity[] data = mediaApiResponse.getData();
                    MediaEntity mediaEntity = data != null ? (MediaEntity) n.W(0, data) : null;
                    Playlist playlist = mediaEntity instanceof Playlist ? (Playlist) mediaEntity : null;
                    Relationship relationship = (playlist == null || (relationships = playlist.getRelationships()) == null) ? null : relationships.get("tracks");
                    MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
                    if (relationship != null && entities != null) {
                        int length = entities.length;
                        int i10 = this.f68148c.f32719a;
                        if (length > i10) {
                            MediaApiResponse mediaApiResponse2 = dVar.f68140f;
                            if (mediaApiResponse2 == null) {
                                l.m("playlistResponse");
                                throw null;
                            }
                            dVar.f68139e.postValue(mediaApiResponse2);
                            relationship.setIdsToIndex(C9.G.h(entities, null));
                            listG0 = n.g0(entities, j.n(i10, entities.length));
                        }
                    }
                }
                this.f68149d.a(listG0);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e0.c cVar, e0.d dVar, Continuation continuation, d dVar2) {
            super(2, continuation);
            this.f68143c = dVar2;
            this.f68144d = cVar;
            this.f68145e = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f68144d, this.f68145e, continuation, this.f68143c);
            aVar.f68142b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f68141a;
            e0.c<MediaEntity> cVar = this.f68144d;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g10 = (G) this.f68142b;
                    d dVar = this.f68143c;
                    MediaApiResponse mediaApiResponse = dVar.f68140f;
                    if (mediaApiResponse == null) {
                        l.m("playlistResponse");
                        throw null;
                    }
                    C0801a c0801a = new C0801a(cVar, this.f68145e, null, dVar);
                    this.f68141a = 1;
                    if (mediaApiResponse.loadNextPageAsync(g10, c0801a, this) == aVar) {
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

    public d(p413u3.a scope, MediaApiResponse mediaApiResponse, MutableLiveData playlistLoadLiveData) {
        l.g(scope, "scope");
        l.g(playlistLoadLiveData, "playlistLoadLiveData");
        this.f68137c = scope;
        this.f68138d = mediaApiResponse;
        this.f68139e = playlistLoadLiveData;
    }

    @Override // androidx.paging.e0
    public final void g(e0.b bVar, e0.a<MediaEntity> aVar) {
        MediaEntity[] data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] data2;
        MediaApiResponse mediaApiResponse = this.f68138d;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) n.S(data2);
        if (mediaEntity != null) {
            mediaEntity.getTitle();
        }
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        Objects.toString(mediaEntity);
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return;
        }
        mediaApiResponse.getFromCache();
        H.g(this.f68137c);
        boolean z10 = data.length == 0;
        MutableLiveData<MediaApiResponse> mutableLiveData = this.f68139e;
        if (z10) {
            mutableLiveData.postValue(mediaApiResponse);
            return;
        }
        MediaEntity[] data3 = mediaApiResponse.getData();
        if (data3 == null || data3.length == 0) {
            return;
        }
        this.f68140f = mediaApiResponse;
        MediaEntity[] data4 = mediaApiResponse.getData();
        MediaEntity mediaEntity2 = data4 != null ? (MediaEntity) n.W(0, data4) : null;
        Playlist playlist = mediaEntity2 instanceof Playlist ? (Playlist) mediaEntity2 : null;
        mutableLiveData.postValue(mediaApiResponse);
        MediaEntity[] entities = (playlist == null || (relationships = playlist.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
        ArrayList arrayListP0 = entities != null ? n.p0(entities) : null;
        if (arrayListP0 != null) {
            aVar.b(0, arrayListP0);
        } else {
            aVar.a(0, new ArrayList());
        }
    }

    @Override // androidx.paging.e0
    public final void h(e0.d dVar, e0.c<MediaEntity> cVar) {
        MediaApiResponse mediaApiResponse = this.f68140f;
        if (mediaApiResponse == null || !mediaApiResponse.hasAdditionalPages()) {
            cVar.a(x.f36258a);
            return;
        }
        c cVar2 = Y.f13596a;
        C1699g.c(this.f68137c, b.f26480b, null, new a(cVar, dVar, null, this), 2);
    }
}
