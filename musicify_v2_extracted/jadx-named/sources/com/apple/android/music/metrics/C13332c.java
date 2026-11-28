package com.apple.android.music.metrics;

import android.view.View;
import bi.C10056H;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p149Gj.C1732w;
import p195J3.C2495e;
import p282N8.C3931c;
import p282N8.C3938j;
import p282N8.InterfaceC3945q;

/* JADX INFO: renamed from: com.apple.android.music.metrics.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13332c {
    /* JADX INFO: renamed from: a */
    public static final C3931c.b m16930a(Link link, View view, int i10, MediaEntity mediaEntity) {
        String strM3980a = C2495e.m3980a(mediaEntity.getId(), "-", link.getLabel());
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        String strM10d = C0002c.m10d(strM3980a, id2);
        if (view != null) {
            view.setTag(R.id.media_entity_id, strM10d);
        }
        C3931c.b bVar = new C3931c.b();
        bVar.f13401a = strM3980a;
        bVar.f13404d = i10;
        bVar.f13402b = "MenuItem";
        C3931c.Companion.getClass();
        bVar.f13403c = C3931c.c.m6024a(15);
        bVar.f13409i = mediaEntity.getKind();
        bVar.f13408h = link.getLabel();
        return bVar;
    }

    /* JADX INFO: renamed from: b */
    public static final C3931c.b m16931b(MediaEntity entity, View view, int i10, String str, String str2, String str3, String str4) {
        C19981l.m26525g(entity, "entity");
        String strM10d = str2 != null ? C0002c.m10d(entity.getId(), str2) : entity.getId();
        if (view != null) {
            view.setTag(R.id.media_entity_id, strM10d);
        }
        C3931c.b bVar = new C3931c.b();
        bVar.f13401a = entity.getId();
        bVar.f13404d = i10;
        bVar.f13402b = str;
        C3931c.c cVar = C3931c.Companion;
        int contentType = entity.getContentType();
        cVar.getClass();
        bVar.f13403c = C3931c.c.m6024a(contentType);
        bVar.f13409i = entity.getKind();
        if (str4 == null) {
            str4 = entity.getTitle();
        }
        bVar.f13408h = str4;
        bVar.f13414n = str3;
        bVar.m6023b(System.currentTimeMillis());
        return bVar;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C3931c.b m16932c(MediaEntity mediaEntity, View view, int i10, String str, String str2, String str3, int i11) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            str3 = null;
        }
        return m16931b(mediaEntity, view, i10, str, str2, str3, null);
    }

    /* JADX INFO: renamed from: d */
    public static final Map m16933d(MediaEntity mediaEntity, int i10) {
        return C10056H.m14324s(new Pair("locationPosition", Integer.valueOf(i10)), new Pair("id", mediaEntity.getId()), new Pair("name", mediaEntity.getTitle()), new Pair("kind", mediaEntity.getKind()), new Pair("locationType", "shelf"), new Pair(Event.PAGE_DATA_SET_ID, mediaEntity.getRecommendationId()));
    }

    /* JADX INFO: renamed from: e */
    public static HashMap m16934e(int i10, String str) {
        return EnumC13331b.m16915g(null, i10, "shelf", str, null);
    }

    /* JADX INFO: renamed from: f */
    public static final void m16935f(InterfaceC3945q provider, ClickEvent.ClickTargetType targetType, ClickEvent.ClickActionType actionType, String str, String str2, List<? extends Map<String, ? extends Object>> list, Map<String, ? extends Object> map, String str3, String str4) {
        C19981l.m26525g(provider, "provider");
        C19981l.m26525g(targetType, "targetType");
        C19981l.m26525g(actionType, "actionType");
        m16937h(provider, targetType, actionType, str, str2, list, map, str3, str4, null, 512);
    }

    /* JADX INFO: renamed from: g */
    public static final void m16936g(InterfaceC3945q provider, ClickEvent.ClickTargetType targetType, ClickEvent.ClickActionType actionType, String str, String str2, List<? extends Map<String, ? extends Object>> list, Map<String, ? extends Object> map, String str3, String str4, Map<String, ? extends Object> map2) {
        C19981l.m26525g(provider, "provider");
        C19981l.m26525g(targetType, "targetType");
        C19981l.m26525g(actionType, "actionType");
        if (provider instanceof MainActivity) {
            provider = EnumC13331b.m16917p(provider);
        }
        InterfaceC3945q interfaceC3945q = provider;
        if (interfaceC3945q.getF50253h0()) {
            ClickEvent clickEvent = new ClickEvent(interfaceC3945q, actionType, targetType, (str == null || !C1732w.m2973E(str, "sp", false)) ? str : null, str2, list, map, str4);
            if (str3 != null) {
                HashMap<String, Object> eventData = clickEvent.getEventData();
                C19981l.m26524f(eventData, "getEventData(...)");
                eventData.put(Event.PAGE_CONTEXT, str3);
            }
            if (map2 != null && !map2.isEmpty()) {
                clickEvent.getEventData().putAll(map2);
            }
            C3938j.m6044c().m6046d(clickEvent);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m16937h(InterfaceC3945q interfaceC3945q, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, List list, Map map, String str3, String str4, LinkedHashMap linkedHashMap, int i10) {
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
        m16936g(interfaceC3945q, clickTargetType, clickActionType, str, str2, list, map, str3, str4, linkedHashMap);
    }

    /* JADX INFO: renamed from: i */
    public static final void m16938i(Object obj, Map<String, ? extends Object> map) {
        InterfaceC3945q interfaceC3945qM16917p = EnumC13331b.m16917p(obj);
        C19981l.m26524f(interfaceC3945qM16917p, "getMetricsProvider(...)");
        if (interfaceC3945qM16917p.getIsPageReadyForMetric() && interfaceC3945qM16917p.getF50253h0()) {
            PageEvent pageEvent = new PageEvent(interfaceC3945qM16917p);
            if (map != null && !map.isEmpty()) {
                pageEvent.getEventData().putAll(map);
            }
            C3938j.m6044c().m6046d(pageEvent);
        }
    }
}
