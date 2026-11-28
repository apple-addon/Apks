package p603dc;

import ai.C8541r;
import bi.C10056H;
import bi.C10077p;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.Util;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p087E.C0911a;
import p149Gj.C1732w;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: dc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18091f {

    /* JADX INFO: renamed from: a */
    public static final C18091f f58242a = new C18091f();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m24081a(AbstractC18775c abstractC18775c, String str, List list) {
        C18090e c18090e;
        String[] artworkJoeColors;
        Map<String, ? extends Object> editorialVideos;
        MediaEntity[] data;
        if (abstractC18775c instanceof C18090e) {
            c18090e = (C18090e) abstractC18775c;
            int i10 = c18090e.f58241d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18090e.f58241d = i10 - Integer.MIN_VALUE;
            } else {
                c18090e = new C18090e(this, abstractC18775c);
            }
        } else {
            c18090e = new C18090e(this, abstractC18775c);
        }
        Object objMo30573H = c18090e.f58239b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18090e.f58241d;
        if (i11 == 0) {
            C8541r.m11034b(objMo30573H);
            if (list.isEmpty()) {
                return Unit.f64582a;
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoreMediaItem) it.next()).getPlaybackStoreId());
            }
            Map mapM14324s = C10056H.m14324s(new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            c18090e.f58238a = list;
            c18090e.f58241d = 1;
            objMo30573H = ((C24445Q) interfaceC24474aM1576h).mo30573H(str, arrayList, mapM14324s, c18090e);
            if (objMo30573H == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = c18090e.f58238a;
            C8541r.m11034b(objMo30573H);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30573H;
        for (StoreMediaItem storeMediaItem : list) {
            MediaEntity mediaEntity = null;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity2 : data) {
                    if (C1732w.m2980y(mediaEntity2.getId(), storeMediaItem.getPlaybackStoreId(), false)) {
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
        return Unit.f64582a;
    }
}
