package com.google.firebase.messaging;

import com.apple.android.music.figarometrics.events.Event;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.IOException;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p208Jg.InterfaceC2919a;
import p208Jg.InterfaceC2920b;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements InterfaceC2919a {
    public static final int CODEGEN_VERSION = 2;
    public static final InterfaceC2919a CONFIG = new AutoProtoEncoderDoNotUseEncoder();

    /* JADX INFO: compiled from: MusicApp */
    public static final class MessagingClientEventEncoder implements InterfaceC2399d<MessagingClientEvent> {
        private static final C2398c ANALYTICSLABEL_DESCRIPTOR;
        private static final C2398c BULKID_DESCRIPTOR;
        private static final C2398c CAMPAIGNID_DESCRIPTOR;
        private static final C2398c COLLAPSEKEY_DESCRIPTOR;
        private static final C2398c COMPOSERLABEL_DESCRIPTOR;
        private static final C2398c EVENT_DESCRIPTOR;
        static final MessagingClientEventEncoder INSTANCE = new MessagingClientEventEncoder();
        private static final C2398c INSTANCEID_DESCRIPTOR;
        private static final C2398c MESSAGEID_DESCRIPTOR;
        private static final C2398c MESSAGETYPE_DESCRIPTOR;
        private static final C2398c PACKAGENAME_DESCRIPTOR;
        private static final C2398c PRIORITY_DESCRIPTOR;
        private static final C2398c PROJECTNUMBER_DESCRIPTOR;
        private static final C2398c SDKPLATFORM_DESCRIPTOR;
        private static final C2398c TOPIC_DESCRIPTOR;
        private static final C2398c TTL_DESCRIPTOR;

        static {
            C3533a c3533aM5461b = C3533a.m5461b();
            c3533aM5461b.f11870a = 1;
            PROJECTNUMBER_DESCRIPTOR = new C2398c("projectNumber", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
            C3533a c3533aM5461b2 = C3533a.m5461b();
            c3533aM5461b2.f11870a = 2;
            MESSAGEID_DESCRIPTOR = new C2398c("messageId", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
            C3533a c3533aM5461b3 = C3533a.m5461b();
            c3533aM5461b3.f11870a = 3;
            INSTANCEID_DESCRIPTOR = new C2398c("instanceId", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b3.m5462a())));
            C3533a c3533aM5461b4 = C3533a.m5461b();
            c3533aM5461b4.f11870a = 4;
            MESSAGETYPE_DESCRIPTOR = new C2398c("messageType", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b4.m5462a())));
            C3533a c3533aM5461b5 = C3533a.m5461b();
            c3533aM5461b5.f11870a = 5;
            SDKPLATFORM_DESCRIPTOR = new C2398c("sdkPlatform", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b5.m5462a())));
            C3533a c3533aM5461b6 = C3533a.m5461b();
            c3533aM5461b6.f11870a = 6;
            PACKAGENAME_DESCRIPTOR = new C2398c("packageName", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b6.m5462a())));
            C3533a c3533aM5461b7 = C3533a.m5461b();
            c3533aM5461b7.f11870a = 7;
            COLLAPSEKEY_DESCRIPTOR = new C2398c("collapseKey", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b7.m5462a())));
            C3533a c3533aM5461b8 = C3533a.m5461b();
            c3533aM5461b8.f11870a = 8;
            PRIORITY_DESCRIPTOR = new C2398c("priority", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b8.m5462a())));
            C3533a c3533aM5461b9 = C3533a.m5461b();
            c3533aM5461b9.f11870a = 9;
            TTL_DESCRIPTOR = new C2398c("ttl", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b9.m5462a())));
            C3533a c3533aM5461b10 = C3533a.m5461b();
            c3533aM5461b10.f11870a = 10;
            TOPIC_DESCRIPTOR = new C2398c(Event.TOPIC, C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b10.m5462a())));
            C3533a c3533aM5461b11 = C3533a.m5461b();
            c3533aM5461b11.f11870a = 11;
            BULKID_DESCRIPTOR = new C2398c("bulkId", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b11.m5462a())));
            C3533a c3533aM5461b12 = C3533a.m5461b();
            c3533aM5461b12.f11870a = 12;
            EVENT_DESCRIPTOR = new C2398c("event", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b12.m5462a())));
            C3533a c3533aM5461b13 = C3533a.m5461b();
            c3533aM5461b13.f11870a = 13;
            ANALYTICSLABEL_DESCRIPTOR = new C2398c("analyticsLabel", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b13.m5462a())));
            C3533a c3533aM5461b14 = C3533a.m5461b();
            c3533aM5461b14.f11870a = 14;
            CAMPAIGNID_DESCRIPTOR = new C2398c("campaignId", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b14.m5462a())));
            C3533a c3533aM5461b15 = C3533a.m5461b();
            c3533aM5461b15.f11870a = 15;
            COMPOSERLABEL_DESCRIPTOR = new C2398c("composerLabel", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b15.m5462a())));
        }

        private MessagingClientEventEncoder() {
        }

        @Override // p187Ig.InterfaceC2396a
        public void encode(MessagingClientEvent messagingClientEvent, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3773b(PROJECTNUMBER_DESCRIPTOR, messagingClientEvent.getProjectNumber());
            interfaceC2400e.mo3775d(MESSAGEID_DESCRIPTOR, messagingClientEvent.getMessageId());
            interfaceC2400e.mo3775d(INSTANCEID_DESCRIPTOR, messagingClientEvent.getInstanceId());
            interfaceC2400e.mo3775d(MESSAGETYPE_DESCRIPTOR, messagingClientEvent.getMessageType());
            interfaceC2400e.mo3775d(SDKPLATFORM_DESCRIPTOR, messagingClientEvent.getSdkPlatform());
            interfaceC2400e.mo3775d(PACKAGENAME_DESCRIPTOR, messagingClientEvent.getPackageName());
            interfaceC2400e.mo3775d(COLLAPSEKEY_DESCRIPTOR, messagingClientEvent.getCollapseKey());
            interfaceC2400e.mo3774c(PRIORITY_DESCRIPTOR, messagingClientEvent.getPriority());
            interfaceC2400e.mo3774c(TTL_DESCRIPTOR, messagingClientEvent.getTtl());
            interfaceC2400e.mo3775d(TOPIC_DESCRIPTOR, messagingClientEvent.getTopic());
            interfaceC2400e.mo3773b(BULKID_DESCRIPTOR, messagingClientEvent.getBulkId());
            interfaceC2400e.mo3775d(EVENT_DESCRIPTOR, messagingClientEvent.getEvent());
            interfaceC2400e.mo3775d(ANALYTICSLABEL_DESCRIPTOR, messagingClientEvent.getAnalyticsLabel());
            interfaceC2400e.mo3773b(CAMPAIGNID_DESCRIPTOR, messagingClientEvent.getCampaignId());
            interfaceC2400e.mo3775d(COMPOSERLABEL_DESCRIPTOR, messagingClientEvent.getComposerLabel());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MessagingClientEventExtensionEncoder implements InterfaceC2399d<MessagingClientEventExtension> {
        static final MessagingClientEventExtensionEncoder INSTANCE = new MessagingClientEventExtensionEncoder();
        private static final C2398c MESSAGINGCLIENTEVENT_DESCRIPTOR;

        static {
            C3533a c3533aM5461b = C3533a.m5461b();
            c3533aM5461b.f11870a = 1;
            MESSAGINGCLIENTEVENT_DESCRIPTOR = new C2398c("messagingClientEvent", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        }

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // p187Ig.InterfaceC2396a
        public void encode(MessagingClientEventExtension messagingClientEventExtension, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(MESSAGINGCLIENTEVENT_DESCRIPTOR, messagingClientEventExtension.getMessagingClientEventInternal());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProtoEncoderDoNotUseEncoder implements InterfaceC2399d<ProtoEncoderDoNotUse> {
        static final ProtoEncoderDoNotUseEncoder INSTANCE = new ProtoEncoderDoNotUseEncoder();
        private static final C2398c MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = C2398c.m3771a("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // p187Ig.InterfaceC2396a
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR, protoEncoderDoNotUse.getMessagingClientEventExtension());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // p208Jg.InterfaceC2919a
    public void configure(InterfaceC2920b<?> interfaceC2920b) {
        interfaceC2920b.mo4746a(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        interfaceC2920b.mo4746a(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.INSTANCE);
        interfaceC2920b.mo4746a(MessagingClientEvent.class, MessagingClientEventEncoder.INSTANCE);
    }
}
