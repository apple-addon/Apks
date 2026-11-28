package p180I9;

import ai.C8541r;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p259M6.C3651d;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntitiesSync$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C2337s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2322d f7606a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HashMap<String, MediaEntity> f7607b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f7608c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2337s(C2322d c2322d, HashMap map, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f7606a = c2322d;
        this.f7607b = map;
        this.f7608c = arrayList;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2337s(this.f7606a, this.f7607b, this.f7608c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2337s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C2322d c2322d = this.f7606a;
        String str = c2322d.f7479g;
        HashMap<String, MediaEntity> map = this.f7607b;
        map.size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c2322d.f7471A == 0) {
            c2322d.f7471A = jCurrentTimeMillis;
        }
        if (!map.isEmpty()) {
            Set<String> setKeySet = map.keySet();
            C19981l.m26524f(setKeySet, "<get-keys>(...)");
            List listM14426M0 = C10083v.m14426M0(setKeySet);
            ArrayList arrayList = new ArrayList();
            listM14426M0.size();
            C3918f.a aVar = new C3918f.a();
            aVar.f13347f = false;
            aVar.m5995b(InterfaceC3919g.c.MediaTypeSong);
            aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
            Iterator it = listM14426M0.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_STORE_ID, Long.parseLong((String) it.next())));
            }
            AbstractC10525l abstractC10525l = (AbstractC10525l) C4101g.m6222d(C18311f.f58862a, new C2334p(arrayList, aVar, c2322d, listM14426M0, null));
            int itemCount = abstractC10525l.getItemCount();
            HashMap map2 = new HashMap();
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
                BaseContentItem baseContentItem = itemAtIndex instanceof BaseContentItem ? (BaseContentItem) itemAtIndex : null;
                Long l = baseContentItem != null ? new Long(baseContentItem.getPersistentId()) : null;
                String id2 = baseContentItem != null ? baseContentItem.getId() : null;
                if (l != null && id2 != null) {
                    map2.put(id2, l);
                }
            }
            if (!map2.isEmpty()) {
                C2343y c2343y = c2322d.f7480h;
                c2343y.f7627a.f10847d.putAll(map2);
                map2.size();
                c2343y.f7627a.f10847d.size();
            }
            ArrayList arrayList2 = this.f7608c;
            arrayList2.size();
            abstractC10525l.getItemCount();
            Set<String> setKeySet2 = map.keySet();
            C19981l.m26524f(setKeySet2, "<get-keys>(...)");
            C10083v.m14426M0(setKeySet2).toString();
            map2.toString();
            if (abstractC10525l.getItemCount() != map.keySet().size()) {
                long[] jArrM15164j = abstractC10525l.m15164j();
                LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(map);
                linkedHashMapM14321B.remove(jArrM15164j);
                C10056H.m14326u(linkedHashMapM14321B).size();
                C2322d.m3656M(c2322d, C10083v.m14426M0(arrayList2));
                c2322d.f7497y++;
            } else {
                c2322d.f7498z++;
            }
            abstractC10525l.release();
        }
        System.currentTimeMillis();
        return Unit.f64582a;
    }
}
