package p080dc;

import Gj.w;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.r;
import p042bi.H;
import p042bi.p;
import p129fi.a;
import p150gi.c;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f56736a = new f();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c cVar, String str, List list) {
        e eVar;
        String[] artworkJoeColors;
        Map<String, ? extends Object> editorialVideos;
        MediaEntity[] data;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f56735d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f56735d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objH = eVar.f56733b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = eVar.f56735d;
        if (i11 == 0) {
            r.b(objH);
            if (list.isEmpty()) {
                return Unit.f62964a;
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(p.A(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoreMediaItem) it.next()).getPlaybackStoreId());
            }
            Map mapS = H.s(new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
            InterfaceC6589a interfaceC6589aH = E.a.h();
            eVar.f56732a = list;
            eVar.f56735d = 1;
            objH = ((Q) interfaceC6589aH).H(str, arrayList, mapS, eVar);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = eVar.f56732a;
            r.b(objH);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objH;
        for (StoreMediaItem storeMediaItem : list) {
            MediaEntity mediaEntity = null;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity2 : data) {
                    if (w.y(mediaEntity2.getId(), storeMediaItem.getPlaybackStoreId(), false)) {
                        mediaEntity = mediaEntity2;
                        break;
                    }
                }
            }
            if (mediaEntity != null && (editorialVideos = mediaEntity.getEditorialVideos()) != null) {
                Util.INSTANCE.applyEditorialVideo(storeMediaItem, editorialVideos);
            }
            if (mediaEntity != null && (artworkJoeColors = mediaEntity.getArtworkJoeColors()) != null) {
                Util.INSTANCE.applyArtworkJoeColors(storeMediaItem, artworkJoeColors);
            }
        }
        return Unit.f62964a;
    }
}
