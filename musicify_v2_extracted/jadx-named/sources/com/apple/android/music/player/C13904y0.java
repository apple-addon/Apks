package com.apple.android.music.player;

import ai.C8541r;
import android.util.LruCache;
import bi.C10056H;
import bi.C10077p;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p388Sa.C5817v;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: com.apple.android.music.player.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MetadataEnrichmentApplicator$enrichSong$2$1", m24904f = "MetadataEnrichmentApplicator.kt", m24905l = {128}, m24906m = "invokeSuspend")
public final class C13904y0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48445a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f48446b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13900w0 f48447c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f48448d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Song f48449e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5817v f48450f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13904y0(C13900w0 c13900w0, String str, Song song, C5817v c5817v, Continuation continuation) {
        super(2, continuation);
        this.f48447c = c13900w0;
        this.f48448d = str;
        this.f48449e = song;
        this.f48450f = c5817v;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C13904y0 c13904y0 = new C13904y0(this.f48447c, this.f48448d, this.f48449e, this.f48450f, continuation);
        c13904y0.f48446b = obj;
        return c13904y0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13904y0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48445a;
        C13900w0 c13900w0 = this.f48447c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f48446b;
            String str = this.f48448d;
            C19981l.m26522d(str);
            List listM568l = C0354c.m568l(new Long(Long.parseLong(str)));
            this.f48446b = interfaceC4052G2;
            this.f48445a = 1;
            C13900w0 c13900w1 = C13900w0.f48432a;
            c13900w0.getClass();
            InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            List list = listM568l;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            Object objMo30573H = mediaApi.mo30573H("songs", arrayList, C10056H.m14324s(new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY)), this);
            if (objMo30573H == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
            obj = objMo30573H;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f48446b;
            C8541r.m11034b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        C13900w0 c13900w2 = C13900w0.f48432a;
        c13900w0.getClass();
        LruCache<String, C13900w0.a> lruCache = C13900w0.f48434c;
        Song song = this.f48449e;
        C13900w0.a aVar = lruCache.get(song.getId());
        Map<String, ? extends Object> map = C10086y.f36820a;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            int length = data.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    mediaEntity = null;
                    break;
                }
                mediaEntity = data[i11];
                if (C19981l.m26521c(mediaEntity.getId(), song.getId())) {
                    break;
                }
                i11++;
            }
            if (mediaEntity != null) {
                Map<String, ? extends Object> editorialVideos = mediaEntity.getEditorialVideos();
                if (editorialVideos != null) {
                    map = editorialVideos;
                }
                aVar.f48435a = map;
                aVar.f48436b = false;
                Map<String, Object> editorialVideos2 = mediaEntity.getEditorialVideos();
                if (editorialVideos2 != null) {
                    StoreMediaItemConverter.applyEditorialVideo(song, editorialVideos2);
                    if (C4054H.m6148g(interfaceC4052G)) {
                        this.f48450f.invoke(song);
                    }
                }
            } else if (mediaApiResponse != null) {
                aVar.f48435a = map;
                aVar.f48436b = false;
            } else {
                lruCache.remove(song.getId());
            }
        } else if (mediaApiResponse != null) {
            aVar.f48435a = map;
            aVar.f48436b = false;
        } else {
            lruCache.remove(song.getId());
        }
        C13900w0 c13900w3 = C13900w0.f48432a;
        song.getTitle();
        C13900w0.f48434c.size();
        Objects.toString(song.getEditorialVideos());
        return Unit.f64582a;
    }
}
