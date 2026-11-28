package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BuyConfirmedEvent extends com.apple.android.music.figarometrics.events.Event {
    private int errorCode;
    private com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type type;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum Type extends java.lang.Enum<com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type CARRIER_LINK = null;
        public static final com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type SUBSCRIPTION_PURCHASE = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type[] $values() {
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r1 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.CARRIER_LINK
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type[] r0 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type
                java.lang.String r1 = "SUBSCRIPTION_PURCHASE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE = r0
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type
                java.lang.String r1 = "CARRIER_LINK"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.CARRIER_LINK = r0
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type[] r0 = $values()
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.$VALUES = r0
                return
        }

        private Type(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type> r0 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r1 = (com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type[] values() {
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type[] r0 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type[] r0 = (com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type[]) r0
                return r0
        }
    }

    public BuyConfirmedEvent(com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type r2, int r3) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.transaction
            r1.<init>(r0)
            r1.errorCode = r3
            r1.type = r2
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r3 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.CARRIER_LINK
            if (r2 != r3) goto L11
            r1.buildCarrierLinkData()
            return
        L11:
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r3 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE
            if (r2 != r3) goto L18
            r1.buildManualSubscriptionPurchaseEvent()
        L18:
            return
    }

    public BuyConfirmedEvent(com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type r2, java.util.Map<java.lang.String, java.lang.Object> r3) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.transaction
            r1.<init>(r0)
            r0 = 0
            r1.errorCode = r0
            r1.type = r2
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.CARRIER_LINK
            if (r2 != r0) goto L12
            r1.buildCarrierLinkData()
            return
        L12:
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE
            if (r2 != r0) goto L1b
            if (r3 == 0) goto L1b
            r1.parseMetrics(r3)
        L1b:
            return
    }

    private void buildCarrierLinkData() {
            r3 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            r1 = 47
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "commerceEvent_flowStep"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "commerceEvent_result_resultType"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            r1 = 18
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "commerceEvent_flowType"
            r0.put(r2, r1)
            int r0 = r3.errorCode
            if (r0 == 0) goto L35
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r3.eventData
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "commerceEvent_errorCode"
            r3.put(r1, r0)
        L35:
            return
    }

    private void buildManualSubscriptionPurchaseEvent() {
            r3 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            r1 = 6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "commerceEvent_flowStep"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "commerceEvent_result_resultType"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "commerceEvent_flowType"
            r0.put(r2, r1)
            int r0 = r3.errorCode
            if (r0 == 0) goto L33
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r3.eventData
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "commerceEvent_errorCode"
            r3.put(r1, r0)
        L33:
            return
    }

    private void parseMetrics(java.util.Map<java.lang.String, java.lang.Object> r5) {
            r4 = this;
            java.util.Set r0 = r5.keySet()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r5.get(r1)
            java.util.Objects.toString(r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r4.eventData
            java.lang.Object r3 = r5.get(r1)
            r2.put(r1, r3)
            goto L8
        L25:
            return
    }

    public void collectData() {
            r7 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "dd-MM-yyyy"
            r0.<init>(r1)
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r7.eventData
            java.lang.String r3 = "topic"
            java.lang.String r4 = "xp_amp_music_cs_unidentified"
            r2.put(r3, r4)
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r7.eventData
            java.lang.String r3 = "clientId"
            java.lang.String r4 = ""
            r2.put(r3, r4)
            android.content.SharedPreferences r2 = O8.a.C0148a.a(r1)
            java.lang.String r3 = "key_private_client_id_event_count"
            r4 = 0
            int r2 = r2.getInt(r3, r4)
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r7.eventData     // Catch: java.lang.Exception -> L49
            java.lang.String r4 = "eventTime"
            java.lang.String r1 = O8.a.a(r1)     // Catch: java.lang.Exception -> L49
            java.util.Date r0 = r0.parse(r1)     // Catch: java.lang.Exception -> L49
            long r0 = r0.getTime()     // Catch: java.lang.Exception -> L49
            long r5 = (long) r2     // Catch: java.lang.Exception -> L49
            long r0 = r0 + r5
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L49
            r3.put(r4, r0)     // Catch: java.lang.Exception -> L49
        L49:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r7.eventData
            java.lang.String r2 = "clientEventId"
            java.lang.String r0 = r0.toString()
            r1.put(r2, r0)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r7.eventData
            java.lang.String r1 = "commerceEvent_externalSubscriptionEvent_attributionType"
            java.lang.String r2 = "AppleMusic"
            r0.put(r1, r2)
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = r7.type
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r1 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.CARRIER_LINK
            java.lang.String r2 = "pageId"
            java.lang.String r3 = "pageType"
            if (r0 != r1) goto L78
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r7.eventData
            java.lang.String r1 = "Carrier"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r7.eventData
            r0.put(r3, r1)
            goto L88
        L78:
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r1 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE
            if (r0 != r1) goto L88
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r7.eventData
            java.lang.String r1 = "Subscribe"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r7.eventData
            r0.put(r3, r1)
        L88:
            java.util.HashMap<java.lang.String, java.lang.Object> r7 = r7.eventData
            java.lang.String r0 = "Picker"
            r7.put(r3, r0)
            return
    }
}
