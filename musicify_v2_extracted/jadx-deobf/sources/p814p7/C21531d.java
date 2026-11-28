package p814p7;

import ai.C8541r;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC9315e0;
import bi.C10075n;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p902ui.C23539j;

/* JADX INFO: renamed from: p7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21531d extends AbstractC9315e0<MediaEntity> {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f69823g = 0;

    /* JADX INFO: renamed from: c */
    public final C23408a f69824c;

    /* JADX INFO: renamed from: d */
    public final MediaApiResponse f69825d;

    /* JADX INFO: renamed from: e */
    public final MutableLiveData<MediaApiResponse> f69826e;

    /* JADX INFO: renamed from: f */
    public MediaApiResponse f69827f;

    /* JADX INFO: renamed from: p7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1", m24904f = "PlaylistPositionalPagingDataSource.kt", m24905l = {79}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69828a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f69829b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21531d f69830c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC9315e0.c<MediaEntity> f69831d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractC9315e0.d f69832e;

        /* JADX INFO: renamed from: p7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1$1", m24904f = "PlaylistPositionalPagingDataSource.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class C26262a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f69833a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C21531d f69834b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AbstractC9315e0.d f69835c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC9315e0.c<MediaEntity> f69836d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26262a(AbstractC9315e0.c cVar, AbstractC9315e0.d dVar, Continuation continuation, C21531d c21531d) {
                super(2, continuation);
                this.f69834b = c21531d;
                this.f69835c = dVar;
                this.f69836d = cVar;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26262a c26262a = new C26262a(this.f69836d, this.f69835c, continuation, this.f69834b);
                c26262a.f69833a = ((Boolean) obj).booleanValue();
                return c26262a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C26262a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Map<String, Relationship> relationships;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                boolean z10 = this.f69833a;
                C21531d c21531d = this.f69834b;
                C4054H.m6148g(c21531d.f69824c);
                List<? extends MediaEntity> listM14373g0 = C10085x.f36819a;
                if (z10) {
                    MediaApiResponse mediaApiResponse = c21531d.f69827f;
                    if (mediaApiResponse == null) {
                        C19981l.m26531m("playlistResponse");
                        throw null;
                    }
                    MediaEntity[] data = mediaApiResponse.getData();
                    MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14363W(0, data) : null;
                    Playlist playlist = mediaEntity instanceof Playlist ? (Playlist) mediaEntity : null;
                    Relationship relationship = (playlist == null || (relationships = playlist.getRelationships()) == null) ? null : relationships.get("tracks");
                    MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
                    if (relationship != null && entities != null) {
                        int length = entities.length;
                        int i10 = this.f69835c.f33216a;
                        if (length > i10) {
                            MediaApiResponse mediaApiResponse2 = c21531d.f69827f;
                            if (mediaApiResponse2 == null) {
                                C19981l.m26531m("playlistResponse");
                                throw null;
                            }
                            c21531d.f69826e.postValue(mediaApiResponse2);
                            relationship.setIdsToIndex(C0584G.m1150h(entities, null));
                            listM14373g0 = C10075n.m14373g0(entities, C23539j.m29866n(i10, entities.length));
                        }
                    }
                }
                this.f69836d.mo13197a(listM14373g0);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9315e0.c cVar, AbstractC9315e0.d dVar, Continuation continuation, C21531d c21531d) {
            super(2, continuation);
            this.f69830c = c21531d;
            this.f69831d = cVar;
            this.f69832e = dVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f69831d, this.f69832e, continuation, this.f69830c);
            aVar.f69829b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f69828a;
            AbstractC9315e0.c<MediaEntity> cVar = this.f69831d;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f69829b;
                    C21531d c21531d = this.f69830c;
                    MediaApiResponse mediaApiResponse = c21531d.f69827f;
                    if (mediaApiResponse == null) {
                        C19981l.m26531m("playlistResponse");
                        throw null;
                    }
                    C26262a c26262a = new C26262a(cVar, this.f69832e, null, c21531d);
                    this.f69828a = 1;
                    if (mediaApiResponse.loadNextPageAsync(interfaceC4052G, c26262a, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                cVar.mo13197a(C10085x.f36819a);
            }
            return Unit.f64582a;
        }
    }

    public C21531d(C23408a scope, MediaApiResponse mediaApiResponse, MutableLiveData playlistLoadLiveData) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(playlistLoadLiveData, "playlistLoadLiveData");
        this.f69824c = scope;
        this.f69825d = mediaApiResponse;
        this.f69826e = playlistLoadLiveData;
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: g */
    public final void mo10780g(AbstractC9315e0.b bVar, AbstractC9315e0.a<MediaEntity> aVar) {
        MediaEntity[] data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] data2;
        MediaApiResponse mediaApiResponse = this.f69825d;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data2);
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
        C4054H.m6148g(this.f69824c);
        boolean z10 = data.length == 0;
        MutableLiveData<MediaApiResponse> mutableLiveData = this.f69826e;
        if (z10) {
            mutableLiveData.postValue(mediaApiResponse);
            return;
        }
        MediaEntity[] data3 = mediaApiResponse.getData();
        if (data3 == null || data3.length == 0) {
            return;
        }
        this.f69827f = mediaApiResponse;
        MediaEntity[] data4 = mediaApiResponse.getData();
        MediaEntity mediaEntity2 = data4 != null ? (MediaEntity) C10075n.m14363W(0, data4) : null;
        Playlist playlist = mediaEntity2 instanceof Playlist ? (Playlist) mediaEntity2 : null;
        mutableLiveData.postValue(mediaApiResponse);
        MediaEntity[] entities = (playlist == null || (relationships = playlist.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
        ArrayList arrayListM14382p0 = entities != null ? C10075n.m14382p0(entities) : null;
        if (arrayListM14382p0 != null) {
            aVar.mo13196b(0, arrayListM14382p0);
        } else {
            aVar.mo13195a(0, new ArrayList());
        }
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: h */
    public final void mo10781h(AbstractC9315e0.d dVar, AbstractC9315e0.c<MediaEntity> cVar) {
        MediaApiResponse mediaApiResponse = this.f69827f;
        if (mediaApiResponse == null || !mediaApiResponse.hasAdditionalPages()) {
            cVar.mo13197a(C10085x.f36819a);
            return;
        }
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(this.f69824c, ExecutorC7857b.f26834b, null, new a(cVar, dVar, null, this), 2);
    }
}
