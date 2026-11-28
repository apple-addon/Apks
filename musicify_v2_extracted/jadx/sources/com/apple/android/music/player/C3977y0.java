package com.apple.android.music.player;

import Sa.C2147v;
import android.util.LruCache;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: renamed from: com.apple.android.music.player.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MetadataEnrichmentApplicator$enrichSong$2$1", f = "MetadataEnrichmentApplicator.kt", l = {128}, m = "invokeSuspend")
public final class C3977y0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f47167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3973w0 f47168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Song f47170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2147v f47171f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3977y0(C3973w0 c3973w0, String str, Song song, C2147v c2147v, Continuation continuation) {
        super(2, continuation);
        this.f47168c = c3973w0;
        this.f47169d = str;
        this.f47170e = song;
        this.f47171f = c2147v;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3977y0 c3977y0 = new C3977y0(this.f47168c, this.f47169d, this.f47170e, this.f47171f, continuation);
        c3977y0.f47167b = obj;
        return c3977y0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3977y0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47166a;
        C3973w0 c3973w0 = this.f47168c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f47167b;
            String str = this.f47169d;
            kotlin.jvm.internal.l.d(str);
            List listL = Bd.c.l(new Long(Long.parseLong(str)));
            this.f47167b = g11;
            this.f47166a = 1;
            C3973w0 c3973w1 = C3973w0.f47153a;
            c3973w0.getClass();
            InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            List list = listL;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            Object objH = mediaApi.H("songs", arrayList, p042bi.H.s(new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY)), this);
            if (objH == aVar) {
                return aVar;
            }
            g10 = g11;
            obj = objH;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f47167b;
            p020ai.r.b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        C3973w0 c3973w2 = C3973w0.f47153a;
        c3973w0.getClass();
        LruCache<String, C3973w0.a> lruCache = C3973w0.f47155c;
        Song song = this.f47170e;
        C3973w0.a aVar2 = lruCache.get(song.getId());
        Map<String, ? extends Object> map = p042bi.y.f36259a;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            int length = data.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    mediaEntity = null;
                    break;
                }
                mediaEntity = data[i11];
                if (kotlin.jvm.internal.l.c(mediaEntity.getId(), song.getId())) {
                    break;
                }
                i11++;
            }
            if (mediaEntity != null) {
                Map<String, ? extends Object> editorialVideos = mediaEntity.getEditorialVideos();
                if (editorialVideos != null) {
                    map = editorialVideos;
                }
                aVar2.f47156a = map;
                aVar2.f47157b = false;
                Map<String, Object> editorialVideos2 = mediaEntity.getEditorialVideos();
                if (editorialVideos2 != null) {
                    StoreMediaItemConverter.applyEditorialVideo(song, editorialVideos2);
                    if (Nj.H.g(g10)) {
                        this.f47171f.invoke(song);
                    }
                }
            } else if (mediaApiResponse != null) {
                aVar2.f47156a = map;
                aVar2.f47157b = false;
            } else {
                lruCache.remove(song.getId());
            }
        } else if (mediaApiResponse != null) {
            aVar2.f47156a = map;
            aVar2.f47157b = false;
        } else {
            lruCache.remove(song.getId());
        }
        C3973w0 c3973w3 = C3973w0.f47153a;
        song.getTitle();
        C3973w0.f47155c.size();
        Objects.toString(song.getEditorialVideos());
        return Unit.f62964a;
    }
}
