package p814p7;

import ai.C8541r;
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
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p902ui.C23539j;

/* JADX INFO: renamed from: p7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21529b extends AbstractC9315e0<MediaEntity> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f69806f = 0;

    /* JADX INFO: renamed from: c */
    public final C23408a f69807c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f69808d;

    /* JADX INFO: renamed from: e */
    public final MediaApiResponse f69809e;

    /* JADX INFO: renamed from: p7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1", m24904f = "PlaylistCachedPagingDataSource.kt", m24905l = {47}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69810a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f69811b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21529b f69812c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC9315e0.c<MediaEntity> f69813d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractC9315e0.d f69814e;

        /* JADX INFO: renamed from: p7.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1$1", m24904f = "PlaylistCachedPagingDataSource.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class C26261a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f69815a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C21529b f69816b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AbstractC9315e0.d f69817c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC9315e0.c<MediaEntity> f69818d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26261a(AbstractC9315e0.c cVar, AbstractC9315e0.d dVar, Continuation continuation, C21529b c21529b) {
                super(2, continuation);
                this.f69816b = c21529b;
                this.f69817c = dVar;
                this.f69818d = cVar;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26261a c26261a = new C26261a(this.f69818d, this.f69817c, continuation, this.f69816b);
                c26261a.f69815a = ((Boolean) obj).booleanValue();
                return c26261a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C26261a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Map<String, Relationship> relationships;
                Relationship relationship;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                boolean z10 = this.f69815a;
                C21529b c21529b = this.f69816b;
                C4054H.m6148g(c21529b.f69807c);
                List<? extends MediaEntity> listM14373g0 = C10085x.f36819a;
                if (z10) {
                    MediaEntity[] data = c21529b.f69809e.getData();
                    MediaEntity[] entities = null;
                    MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14363W(0, data) : null;
                    Playlist playlist = mediaEntity instanceof Playlist ? (Playlist) mediaEntity : null;
                    if (playlist != null && (relationships = playlist.getRelationships()) != null && (relationship = relationships.get("tracks")) != null) {
                        entities = relationship.getEntities();
                    }
                    if (entities != null) {
                        int length = entities.length;
                        int i10 = this.f69817c.f33216a;
                        if (length > i10) {
                            listM14373g0 = C10075n.m14373g0(entities, C23539j.m29866n(i10, entities.length));
                        }
                    }
                }
                this.f69818d.mo13197a(listM14373g0);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9315e0.c cVar, AbstractC9315e0.d dVar, Continuation continuation, C21529b c21529b) {
            super(2, continuation);
            this.f69812c = c21529b;
            this.f69813d = cVar;
            this.f69814e = dVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f69813d, this.f69814e, continuation, this.f69812c);
            aVar.f69811b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f69810a;
            AbstractC9315e0.c<MediaEntity> cVar = this.f69813d;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f69811b;
                    C21529b c21529b = this.f69812c;
                    MediaApiResponse mediaApiResponse = c21529b.f69809e;
                    C26261a c26261a = new C26261a(cVar, this.f69814e, null, c21529b);
                    this.f69810a = 1;
                    if (mediaApiResponse.loadNextPageAsync(interfaceC4052G, c26261a, this) == enumC18475a) {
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

    public C21529b(C23408a scope, ArrayList arrayList, MediaApiResponse mediaApiResponse) {
        C19981l.m26525g(scope, "scope");
        this.f69807c = scope;
        this.f69808d = arrayList;
        this.f69809e = mediaApiResponse;
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: g */
    public final void mo10780g(AbstractC9315e0.b bVar, AbstractC9315e0.a<MediaEntity> aVar) {
        C4054H.m6148g(this.f69807c);
        ArrayList arrayList = this.f69808d;
        if (arrayList != null) {
            aVar.mo13196b(0, arrayList);
        } else {
            aVar.mo13195a(0, new ArrayList());
        }
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: h */
    public final void mo10781h(AbstractC9315e0.d dVar, AbstractC9315e0.c<MediaEntity> cVar) {
        if (this.f69809e.hasAdditionalPages()) {
            C23408a c23408a = this.f69807c;
            if (C4054H.m6148g(c23408a)) {
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(c23408a, ExecutorC7857b.f26834b, null, new a(cVar, dVar, null, this), 2);
                return;
            }
        }
        cVar.mo13197a(C10085x.f36819a);
    }
}
