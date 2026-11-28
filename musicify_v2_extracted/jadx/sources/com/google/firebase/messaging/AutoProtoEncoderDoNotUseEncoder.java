package com.google.firebase.messaging;

import com.apple.android.music.figarometrics.events.Event;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Jg.a {
    public static final int CODEGEN_VERSION = 2;
    public static final Jg.a CONFIG = new AutoProtoEncoderDoNotUseEncoder();

    /* JADX INFO: compiled from: MusicApp */
    public static final class MessagingClientEventEncoder implements Ig.d<MessagingClientEvent> {
        private static final Ig.c ANALYTICSLABEL_DESCRIPTOR;
        private static final Ig.c BULKID_DESCRIPTOR;
        private static final Ig.c CAMPAIGNID_DESCRIPTOR;
        private static final Ig.c COLLAPSEKEY_DESCRIPTOR;
        private static final Ig.c COMPOSERLABEL_DESCRIPTOR;
        private static final Ig.c EVENT_DESCRIPTOR;
        static final MessagingClientEventEncoder INSTANCE = new MessagingClientEventEncoder();
        private static final Ig.c INSTANCEID_DESCRIPTOR;
        private static final Ig.c MESSAGEID_DESCRIPTOR;
        private static final Ig.c MESSAGETYPE_DESCRIPTOR;
        private static final Ig.c PACKAGENAME_DESCRIPTOR;
        private static final Ig.c PRIORITY_DESCRIPTOR;
        private static final Ig.c PROJECTNUMBER_DESCRIPTOR;
        private static final Ig.c SDKPLATFORM_DESCRIPTOR;
        private static final Ig.c TOPIC_DESCRIPTOR;
        private static final Ig.c TTL_DESCRIPTOR;

        static {
            Lg.a aVarB = Lg.a.b();
            aVarB.f11734a = 1;
            PROJECTNUMBER_DESCRIPTOR = new Ig.c("projectNumber", Hd.b.b(Hd.a.f(Lg.d.class, aVarB.a())));
            Lg.a aVarB2 = Lg.a.b();
            aVarB2.f11734a = 2;
            MESSAGEID_DESCRIPTOR = new Ig.c("messageId", Hd.b.b(Hd.a.f(Lg.d.class, aVarB2.a())));
            Lg.a aVarB3 = Lg.a.b();
            aVarB3.f11734a = 3;
            INSTANCEID_DESCRIPTOR = new Ig.c("instanceId", Hd.b.b(Hd.a.f(Lg.d.class, aVarB3.a())));
            Lg.a aVarB4 = Lg.a.b();
            aVarB4.f11734a = 4;
            MESSAGETYPE_DESCRIPTOR = new Ig.c("messageType", Hd.b.b(Hd.a.f(Lg.d.class, aVarB4.a())));
            Lg.a aVarB5 = Lg.a.b();
            aVarB5.f11734a = 5;
            SDKPLATFORM_DESCRIPTOR = new Ig.c("sdkPlatform", Hd.b.b(Hd.a.f(Lg.d.class, aVarB5.a())));
            Lg.a aVarB6 = Lg.a.b();
            aVarB6.f11734a = 6;
            PACKAGENAME_DESCRIPTOR = new Ig.c("packageName", Hd.b.b(Hd.a.f(Lg.d.class, aVarB6.a())));
            Lg.a aVarB7 = Lg.a.b();
            aVarB7.f11734a = 7;
            COLLAPSEKEY_DESCRIPTOR = new Ig.c("collapseKey", Hd.b.b(Hd.a.f(Lg.d.class, aVarB7.a())));
            Lg.a aVarB8 = Lg.a.b();
            aVarB8.f11734a = 8;
            PRIORITY_DESCRIPTOR = new Ig.c("priority", Hd.b.b(Hd.a.f(Lg.d.class, aVarB8.a())));
            Lg.a aVarB9 = Lg.a.b();
            aVarB9.f11734a = 9;
            TTL_DESCRIPTOR = new Ig.c("ttl", Hd.b.b(Hd.a.f(Lg.d.class, aVarB9.a())));
            Lg.a aVarB10 = Lg.a.b();
            aVarB10.f11734a = 10;
            TOPIC_DESCRIPTOR = new Ig.c(Event.TOPIC, Hd.b.b(Hd.a.f(Lg.d.class, aVarB10.a())));
            Lg.a aVarB11 = Lg.a.b();
            aVarB11.f11734a = 11;
            BULKID_DESCRIPTOR = new Ig.c("bulkId", Hd.b.b(Hd.a.f(Lg.d.class, aVarB11.a())));
            Lg.a aVarB12 = Lg.a.b();
            aVarB12.f11734a = 12;
            EVENT_DESCRIPTOR = new Ig.c("event", Hd.b.b(Hd.a.f(Lg.d.class, aVarB12.a())));
            Lg.a aVarB13 = Lg.a.b();
            aVarB13.f11734a = 13;
            ANALYTICSLABEL_DESCRIPTOR = new Ig.c("analyticsLabel", Hd.b.b(Hd.a.f(Lg.d.class, aVarB13.a())));
            Lg.a aVarB14 = Lg.a.b();
            aVarB14.f11734a = 14;
            CAMPAIGNID_DESCRIPTOR = new Ig.c("campaignId", Hd.b.b(Hd.a.f(Lg.d.class, aVarB14.a())));
            Lg.a aVarB15 = Lg.a.b();
            aVarB15.f11734a = 15;
            COMPOSERLABEL_DESCRIPTOR = new Ig.c("composerLabel", Hd.b.b(Hd.a.f(Lg.d.class, aVarB15.a())));
        }

        private MessagingClientEventEncoder() {
        }

        @Override // Ig.a
        public void encode(MessagingClientEvent messagingClientEvent, Ig.e eVar) throws IOException {
            eVar.b(PROJECTNUMBER_DESCRIPTOR, messagingClientEvent.getProjectNumber());
            eVar.d(MESSAGEID_DESCRIPTOR, messagingClientEvent.getMessageId());
            eVar.d(INSTANCEID_DESCRIPTOR, messagingClientEvent.getInstanceId());
            eVar.d(MESSAGETYPE_DESCRIPTOR, messagingClientEvent.getMessageType());
            eVar.d(SDKPLATFORM_DESCRIPTOR, messagingClientEvent.getSdkPlatform());
            eVar.d(PACKAGENAME_DESCRIPTOR, messagingClientEvent.getPackageName());
            eVar.d(COLLAPSEKEY_DESCRIPTOR, messagingClientEvent.getCollapseKey());
            eVar.c(PRIORITY_DESCRIPTOR, messagingClientEvent.getPriority());
            eVar.c(TTL_DESCRIPTOR, messagingClientEvent.getTtl());
            eVar.d(TOPIC_DESCRIPTOR, messagingClientEvent.getTopic());
            eVar.b(BULKID_DESCRIPTOR, messagingClientEvent.getBulkId());
            eVar.d(EVENT_DESCRIPTOR, messagingClientEvent.getEvent());
            eVar.d(ANALYTICSLABEL_DESCRIPTOR, messagingClientEvent.getAnalyticsLabel());
            eVar.b(CAMPAIGNID_DESCRIPTOR, messagingClientEvent.getCampaignId());
            eVar.d(COMPOSERLABEL_DESCRIPTOR, messagingClientEvent.getComposerLabel());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MessagingClientEventExtensionEncoder implements Ig.d<MessagingClientEventExtension> {
        static final MessagingClientEventExtensionEncoder INSTANCE = new MessagingClientEventExtensionEncoder();
        private static final Ig.c MESSAGINGCLIENTEVENT_DESCRIPTOR;

        static {
            Lg.a aVarB = Lg.a.b();
            aVarB.f11734a = 1;
            MESSAGINGCLIENTEVENT_DESCRIPTOR = new Ig.c("messagingClientEvent", Hd.b.b(Hd.a.f(Lg.d.class, aVarB.a())));
        }

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // Ig.a
        public void encode(MessagingClientEventExtension messagingClientEventExtension, Ig.e eVar) throws IOException {
            eVar.d(MESSAGINGCLIENTEVENT_DESCRIPTOR, messagingClientEventExtension.getMessagingClientEventInternal());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProtoEncoderDoNotUseEncoder implements Ig.d<ProtoEncoderDoNotUse> {
        static final ProtoEncoderDoNotUseEncoder INSTANCE = new ProtoEncoderDoNotUseEncoder();
        private static final Ig.c MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = Ig.c.a("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // Ig.a
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, Ig.e eVar) throws IOException {
            eVar.d(MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR, protoEncoderDoNotUse.getMessagingClientEventExtension());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // Jg.a
    public void configure(Jg.b<?> bVar) {
        bVar.a(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        bVar.a(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.INSTANCE);
        bVar.a(MessagingClientEvent.class, MessagingClientEventEncoder.INSTANCE);
    }
}
