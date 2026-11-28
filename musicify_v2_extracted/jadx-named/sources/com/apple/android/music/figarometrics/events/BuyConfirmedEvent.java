package com.apple.android.music.figarometrics.events;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p302O8.C4407a;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BuyConfirmedEvent extends Event {
    private int errorCode;
    private Type type;

    /* JADX INFO: compiled from: MusicApp */
    public enum Type {
        SUBSCRIPTION_PURCHASE,
        CARRIER_LINK
    }

    public BuyConfirmedEvent(Type type, int i10) {
        super(Event.EventType.transaction);
        this.errorCode = i10;
        this.type = type;
        if (type == Type.CARRIER_LINK) {
            buildCarrierLinkData();
        } else if (type == Type.SUBSCRIPTION_PURCHASE) {
            buildManualSubscriptionPurchaseEvent();
        }
    }

    private void buildCarrierLinkData() {
        this.eventData.put("commerceEvent_flowStep", 47);
        this.eventData.put("commerceEvent_result_resultType", 0);
        this.eventData.put("commerceEvent_flowType", 18);
        int i10 = this.errorCode;
        if (i10 != 0) {
            this.eventData.put("commerceEvent_errorCode", Integer.valueOf(i10));
        }
    }

    private void buildManualSubscriptionPurchaseEvent() {
        this.eventData.put("commerceEvent_flowStep", 6);
        this.eventData.put("commerceEvent_result_resultType", 1);
        this.eventData.put("commerceEvent_flowType", 4);
        int i10 = this.errorCode;
        if (i10 != 0) {
            this.eventData.put("commerceEvent_errorCode", Integer.valueOf(i10));
        }
    }

    private void parseMetrics(Map<String, Object> map) {
        for (String str : map.keySet()) {
            Objects.toString(map.get(str));
            this.eventData.put(str, map.get(str));
        }
    }

    public void collectData() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        this.eventData.put(Event.TOPIC, "xp_amp_music_cs_unidentified");
        this.eventData.put(CarPlaybackEvent.CLIENT_ID, "");
        try {
            this.eventData.put(Event.EVENT_TIME, Long.valueOf(simpleDateFormat.parse(C4407a.m6738a(context)).getTime() + ((long) C4407a.a.m6741a(context).getInt("key_private_client_id_event_count", 0))));
        } catch (Exception unused) {
        }
        this.eventData.put("clientEventId", UUID.randomUUID().toString());
        this.eventData.put("commerceEvent_externalSubscriptionEvent_attributionType", "AppleMusic");
        Type type = this.type;
        if (type == Type.CARRIER_LINK) {
            this.eventData.put(Event.PAGE_ID, "Carrier");
            this.eventData.put(Event.PAGE_TYPE, "Carrier");
        } else if (type == Type.SUBSCRIPTION_PURCHASE) {
            this.eventData.put(Event.PAGE_ID, "Subscribe");
            this.eventData.put(Event.PAGE_TYPE, "Subscribe");
        }
        this.eventData.put(Event.PAGE_TYPE, "Picker");
    }

    public BuyConfirmedEvent(Type type, Map<String, Object> map) {
        super(Event.EventType.transaction);
        this.errorCode = 0;
        this.type = type;
        if (type == Type.CARRIER_LINK) {
            buildCarrierLinkData();
        } else {
            if (type != Type.SUBSCRIPTION_PURCHASE || map == null) {
                return;
            }
            parseMetrics(map);
        }
    }
}
