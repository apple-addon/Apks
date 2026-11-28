package com.apple.android.music.metrics;

import Gj.w;
import J3.C1334e;
import N8.j;
import N8.q;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.PageEvent;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final N8.c.b a(Link link, View view, int i10, MediaEntity mediaEntity) {
        String strA = C1334e.a(mediaEntity.getId(), "-", link.getLabel());
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        String strD = A.c.d(strA, id2);
        if (view != null) {
            view.setTag(R.id.media_entity_id, strD);
        }
        N8.c.b bVar = new N8.c.b();
        bVar.f13233a = strA;
        bVar.f13236d = i10;
        bVar.f13234b = "MenuItem";
        N8.c.Companion.getClass();
        bVar.f13235c = N8.c.C0128c.a(15);
        bVar.f13241i = mediaEntity.getKind();
        bVar.f13240h = link.getLabel();
        return bVar;
    }

    public static final N8.c.b b(MediaEntity entity, View view, int i10, String str, String str2, String str3, String str4) {
        l.g(entity, "entity");
        String strD = str2 != null ? A.c.d(entity.getId(), str2) : entity.getId();
        if (view != null) {
            view.setTag(R.id.media_entity_id, strD);
        }
        N8.c.b bVar = new N8.c.b();
        bVar.f13233a = entity.getId();
        bVar.f13236d = i10;
        bVar.f13234b = str;
        N8.c.C0128c c0128c = N8.c.Companion;
        int contentType = entity.getContentType();
        c0128c.getClass();
        bVar.f13235c = N8.c.C0128c.a(contentType);
        bVar.f13241i = entity.getKind();
        if (str4 == null) {
            str4 = entity.getTitle();
        }
        bVar.f13240h = str4;
        bVar.f13245n = str3;
        bVar.b(System.currentTimeMillis());
        return bVar;
    }

    public static /* synthetic */ N8.c.b c(MediaEntity mediaEntity, View view, int i10, String str, String str2, String str3, int i11) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            str3 = null;
        }
        return b(mediaEntity, view, i10, str, str2, str3, null);
    }

    public static final Map d(MediaEntity mediaEntity, int i10) {
        return H.s(new Pair("locationPosition", Integer.valueOf(i10)), new Pair("id", mediaEntity.getId()), new Pair("name", mediaEntity.getTitle()), new Pair("kind", mediaEntity.getKind()), new Pair("locationType", "shelf"), new Pair(Event.PAGE_DATA_SET_ID, mediaEntity.getRecommendationId()));
    }

    public static HashMap e(int i10, String str) {
        return b.g(null, i10, "shelf", str, null);
    }

    public static final void f(q provider, ClickEvent.ClickTargetType targetType, ClickEvent.ClickActionType actionType, String str, String str2, List<? extends Map<String, ? extends Object>> list, Map<String, ? extends Object> map, String str3, String str4) {
        l.g(provider, "provider");
        l.g(targetType, "targetType");
        l.g(actionType, "actionType");
        h(provider, targetType, actionType, str, str2, list, map, str3, str4, null, 512);
    }

    public static final void g(q provider, ClickEvent.ClickTargetType targetType, ClickEvent.ClickActionType actionType, String str, String str2, List<? extends Map<String, ? extends Object>> list, Map<String, ? extends Object> map, String str3, String str4, Map<String, ? extends Object> map2) {
        l.g(provider, "provider");
        l.g(targetType, "targetType");
        l.g(actionType, "actionType");
        if (provider instanceof MainActivity) {
            provider = b.p(provider);
        }
        q qVar = provider;
        if (qVar.getF48888h0()) {
            ClickEvent clickEvent = new ClickEvent(qVar, actionType, targetType, (str == null || !w.E(str, "sp", false)) ? str : null, str2, list, map, str4);
            if (str3 != null) {
                HashMap<String, Object> eventData = clickEvent.getEventData();
                l.f(eventData, "getEventData(...)");
                eventData.put(Event.PAGE_CONTEXT, str3);
            }
            if (map2 != null && !map2.isEmpty()) {
                clickEvent.getEventData().putAll(map2);
            }
            j.c().d(clickEvent);
        }
    }

    public static /* synthetic */ void h(q qVar, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, List list, Map map, String str3, String str4, LinkedHashMap linkedHashMap, int i10) {
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        if ((i10 & 32) != 0) {
            list = null;
        }
        if ((i10 & 64) != 0) {
            map = null;
        }
        if ((i10 & 128) != 0) {
            str3 = null;
        }
        if ((i10 & 256) != 0) {
            str4 = null;
        }
        if ((i10 & 512) != 0) {
            linkedHashMap = null;
        }
        g(qVar, clickTargetType, clickActionType, str, str2, list, map, str3, str4, linkedHashMap);
    }

    public static final void i(Object obj, Map<String, ? extends Object> map) {
        q qVarP = b.p(obj);
        l.f(qVarP, "getMetricsProvider(...)");
        if (qVarP.getIsPageReadyForMetric() && qVarP.getF48888h0()) {
            PageEvent pageEvent = new PageEvent(qVarP);
            if (map != null && !map.isEmpty()) {
                pageEvent.getEventData().putAll(map);
            }
            j.c().d(pageEvent);
        }
    }
}
