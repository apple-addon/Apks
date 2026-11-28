package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Jg.a {
    public static final int CODEGEN_VERSION = 2;
    public static final Jg.a CONFIG = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class MessagingClientEventEncoder implements Ig.d<com.google.firebase.messaging.reporting.MessagingClientEvent> {
        private static final Ig.c ANALYTICSLABEL_DESCRIPTOR = null;
        private static final Ig.c BULKID_DESCRIPTOR = null;
        private static final Ig.c CAMPAIGNID_DESCRIPTOR = null;
        private static final Ig.c COLLAPSEKEY_DESCRIPTOR = null;
        private static final Ig.c COMPOSERLABEL_DESCRIPTOR = null;
        private static final Ig.c EVENT_DESCRIPTOR = null;
        static final com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder INSTANCE = null;
        private static final Ig.c INSTANCEID_DESCRIPTOR = null;
        private static final Ig.c MESSAGEID_DESCRIPTOR = null;
        private static final Ig.c MESSAGETYPE_DESCRIPTOR = null;
        private static final Ig.c PACKAGENAME_DESCRIPTOR = null;
        private static final Ig.c PRIORITY_DESCRIPTOR = null;
        private static final Ig.c PROJECTNUMBER_DESCRIPTOR = null;
        private static final Ig.c SDKPLATFORM_DESCRIPTOR = null;
        private static final Ig.c TOPIC_DESCRIPTOR = null;
        private static final Ig.c TTL_DESCRIPTOR = null;

        static {
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$MessagingClientEventEncoder r0 = new com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$MessagingClientEventEncoder
                r0.<init>()
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.INSTANCE = r0
                Lg.a r0 = Lg.a.b()
                r1 = 1
                r0.f11734a = r1
                Lg.a$a r0 = r0.a()
                java.lang.Class<Lg.d> r1 = Lg.d.class
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "projectNumber"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.PROJECTNUMBER_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 2
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "messageId"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.MESSAGEID_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 3
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "instanceId"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.INSTANCEID_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 4
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "messageType"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.MESSAGETYPE_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 5
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "sdkPlatform"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.SDKPLATFORM_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 6
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "packageName"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.PACKAGENAME_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 7
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "collapseKey"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.COLLAPSEKEY_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 8
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "priority"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.PRIORITY_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 9
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "ttl"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.TTL_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 10
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "topic"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.TOPIC_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 11
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "bulkId"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.BULKID_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 12
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "event"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.EVENT_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 13
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "analyticsLabel"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.ANALYTICSLABEL_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 14
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r2 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r3 = "campaignId"
                r2.<init>(r3, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.CAMPAIGNID_DESCRIPTOR = r2
                Lg.a r0 = Lg.a.b()
                r2 = 15
                r0.f11734a = r2
                Lg.a$a r0 = r0.a()
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r1 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r2 = "composerLabel"
                r1.<init>(r2, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.COMPOSERLABEL_DESCRIPTOR = r1
                return
        }

        private MessagingClientEventEncoder() {
                r0 = this;
                r0.<init>()
                return
        }

        public void encode(com.google.firebase.messaging.reporting.MessagingClientEvent r3, Ig.e r4) throws java.io.IOException {
                r2 = this;
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.PROJECTNUMBER_DESCRIPTOR
                long r0 = r3.getProjectNumber()
                r4.b(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.MESSAGEID_DESCRIPTOR
                java.lang.String r0 = r3.getMessageId()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.INSTANCEID_DESCRIPTOR
                java.lang.String r0 = r3.getInstanceId()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.MESSAGETYPE_DESCRIPTOR
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = r3.getMessageType()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.SDKPLATFORM_DESCRIPTOR
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = r3.getSdkPlatform()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.PACKAGENAME_DESCRIPTOR
                java.lang.String r0 = r3.getPackageName()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.COLLAPSEKEY_DESCRIPTOR
                java.lang.String r0 = r3.getCollapseKey()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.PRIORITY_DESCRIPTOR
                int r0 = r3.getPriority()
                r4.c(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.TTL_DESCRIPTOR
                int r0 = r3.getTtl()
                r4.c(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.TOPIC_DESCRIPTOR
                java.lang.String r0 = r3.getTopic()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.BULKID_DESCRIPTOR
                long r0 = r3.getBulkId()
                r4.b(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.EVENT_DESCRIPTOR
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = r3.getEvent()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.ANALYTICSLABEL_DESCRIPTOR
                java.lang.String r0 = r3.getAnalyticsLabel()
                r4.d(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.CAMPAIGNID_DESCRIPTOR
                long r0 = r3.getCampaignId()
                r4.b(r2, r0)
                Ig.c r2 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.COMPOSERLABEL_DESCRIPTOR
                java.lang.String r3 = r3.getComposerLabel()
                r4.d(r2, r3)
                return
        }

        @Override // Ig.a
        public /* bridge */ /* synthetic */ void encode(java.lang.Object r1, Ig.e r2) throws java.io.IOException {
                r0 = this;
                com.google.firebase.messaging.reporting.MessagingClientEvent r1 = (com.google.firebase.messaging.reporting.MessagingClientEvent) r1
                Ig.e r2 = (Ig.e) r2
                r0.encode(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MessagingClientEventExtensionEncoder implements Ig.d<com.google.firebase.messaging.reporting.MessagingClientEventExtension> {
        static final com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventExtensionEncoder INSTANCE = null;
        private static final Ig.c MESSAGINGCLIENTEVENT_DESCRIPTOR = null;

        static {
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$MessagingClientEventExtensionEncoder r0 = new com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$MessagingClientEventExtensionEncoder
                r0.<init>()
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventExtensionEncoder.INSTANCE = r0
                Lg.a r0 = Lg.a.b()
                r1 = 1
                r0.f11734a = r1
                Lg.a$a r0 = r0.a()
                java.lang.Class<Lg.d> r1 = Lg.d.class
                java.util.HashMap r0 = Hd.a.f(r1, r0)
                Ig.c r1 = new Ig.c
                java.util.Map r0 = Hd.b.b(r0)
                java.lang.String r2 = "messagingClientEvent"
                r1.<init>(r2, r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventExtensionEncoder.MESSAGINGCLIENTEVENT_DESCRIPTOR = r1
                return
        }

        private MessagingClientEventExtensionEncoder() {
                r0 = this;
                r0.<init>()
                return
        }

        public void encode(com.google.firebase.messaging.reporting.MessagingClientEventExtension r1, Ig.e r2) throws java.io.IOException {
                r0 = this;
                Ig.c r0 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventExtensionEncoder.MESSAGINGCLIENTEVENT_DESCRIPTOR
                com.google.firebase.messaging.reporting.MessagingClientEvent r1 = r1.getMessagingClientEventInternal()
                r2.d(r0, r1)
                return
        }

        @Override // Ig.a
        public /* bridge */ /* synthetic */ void encode(java.lang.Object r1, Ig.e r2) throws java.io.IOException {
                r0 = this;
                com.google.firebase.messaging.reporting.MessagingClientEventExtension r1 = (com.google.firebase.messaging.reporting.MessagingClientEventExtension) r1
                Ig.e r2 = (Ig.e) r2
                r0.encode(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProtoEncoderDoNotUseEncoder implements Ig.d<com.google.firebase.messaging.ProtoEncoderDoNotUse> {
        static final com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.ProtoEncoderDoNotUseEncoder INSTANCE = null;
        private static final Ig.c MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = null;

        static {
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$ProtoEncoderDoNotUseEncoder r0 = new com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$ProtoEncoderDoNotUseEncoder
                r0.<init>()
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.ProtoEncoderDoNotUseEncoder.INSTANCE = r0
                java.lang.String r0 = "messagingClientEventExtension"
                Ig.c r0 = Ig.c.a(r0)
                com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.ProtoEncoderDoNotUseEncoder.MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = r0
                return
        }

        private ProtoEncoderDoNotUseEncoder() {
                r0 = this;
                r0.<init>()
                return
        }

        public void encode(com.google.firebase.messaging.ProtoEncoderDoNotUse r1, Ig.e r2) throws java.io.IOException {
                r0 = this;
                Ig.c r0 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.ProtoEncoderDoNotUseEncoder.MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR
                com.google.firebase.messaging.reporting.MessagingClientEventExtension r1 = r1.getMessagingClientEventExtension()
                r2.d(r0, r1)
                return
        }

        @Override // Ig.a
        public /* bridge */ /* synthetic */ void encode(java.lang.Object r1, Ig.e r2) throws java.io.IOException {
                r0 = this;
                com.google.firebase.messaging.ProtoEncoderDoNotUse r1 = (com.google.firebase.messaging.ProtoEncoderDoNotUse) r1
                Ig.e r2 = (Ig.e) r2
                r0.encode(r1, r2)
                return
        }
    }

    static {
            com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder r0 = new com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder
            r0.<init>()
            com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.CONFIG = r0
            return
    }

    private AutoProtoEncoderDoNotUseEncoder() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Jg.a
    public void configure(Jg.b<?> r2) {
            r1 = this;
            java.lang.Class<com.google.firebase.messaging.ProtoEncoderDoNotUse> r1 = com.google.firebase.messaging.ProtoEncoderDoNotUse.class
            com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$ProtoEncoderDoNotUseEncoder r0 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.ProtoEncoderDoNotUseEncoder.INSTANCE
            r2.a(r1, r0)
            java.lang.Class<com.google.firebase.messaging.reporting.MessagingClientEventExtension> r1 = com.google.firebase.messaging.reporting.MessagingClientEventExtension.class
            com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$MessagingClientEventExtensionEncoder r0 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventExtensionEncoder.INSTANCE
            r2.a(r1, r0)
            java.lang.Class<com.google.firebase.messaging.reporting.MessagingClientEvent> r1 = com.google.firebase.messaging.reporting.MessagingClientEvent.class
            com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder$MessagingClientEventEncoder r0 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.MessagingClientEventEncoder.INSTANCE
            r2.a(r1, r0)
            return
    }
}
