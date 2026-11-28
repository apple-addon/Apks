package com.google.firebase.messaging.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MessagingClientEvent {
    private static final com.google.firebase.messaging.reporting.MessagingClientEvent DEFAULT_INSTANCE = null;
    private final java.lang.String analytics_label_;
    private final long bulk_id_;
    private final long campaign_id_;
    private final java.lang.String collapse_key_;
    private final java.lang.String composer_label_;
    private final com.google.firebase.messaging.reporting.MessagingClientEvent.Event event_;
    private final java.lang.String instance_id_;
    private final java.lang.String message_id_;
    private final com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType message_type_;
    private final java.lang.String package_name_;
    private final int priority_;
    private final long project_number_;
    private final com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform sdk_platform_;
    private final java.lang.String topic_;
    private final int ttl_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private java.lang.String analytics_label_;
        private long bulk_id_;
        private long campaign_id_;
        private java.lang.String collapse_key_;
        private java.lang.String composer_label_;
        private com.google.firebase.messaging.reporting.MessagingClientEvent.Event event_;
        private java.lang.String instance_id_;
        private java.lang.String message_id_;
        private com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType message_type_;
        private java.lang.String package_name_;
        private int priority_;
        private long project_number_;
        private com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform sdk_platform_;
        private java.lang.String topic_;
        private int ttl_;

        public Builder() {
                r4 = this;
                r4.<init>()
                r0 = 0
                r4.project_number_ = r0
                java.lang.String r2 = ""
                r4.message_id_ = r2
                r4.instance_id_ = r2
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r3 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.UNKNOWN
                r4.message_type_ = r3
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r3 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.UNKNOWN_OS
                r4.sdk_platform_ = r3
                r4.package_name_ = r2
                r4.collapse_key_ = r2
                r3 = 0
                r4.priority_ = r3
                r4.ttl_ = r3
                r4.topic_ = r2
                r4.bulk_id_ = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r3 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.UNKNOWN_EVENT
                r4.event_ = r3
                r4.analytics_label_ = r2
                r4.campaign_id_ = r0
                r4.composer_label_ = r2
                return
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent build() {
                r21 = this;
                r0 = r21
                com.google.firebase.messaging.reporting.MessagingClientEvent r1 = new com.google.firebase.messaging.reporting.MessagingClientEvent
                r3 = r1
                long r1 = r0.project_number_
                r4 = r3
                java.lang.String r3 = r0.message_id_
                r5 = r4
                java.lang.String r4 = r0.instance_id_
                r6 = r5
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r5 = r0.message_type_
                r7 = r6
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r6 = r0.sdk_platform_
                r8 = r7
                java.lang.String r7 = r0.package_name_
                r9 = r8
                java.lang.String r8 = r0.collapse_key_
                r10 = r9
                int r9 = r0.priority_
                r11 = r10
                int r10 = r0.ttl_
                r12 = r11
                java.lang.String r11 = r0.topic_
                r14 = r12
                long r12 = r0.bulk_id_
                r15 = r14
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r14 = r0.event_
                r16 = r15
                java.lang.String r15 = r0.analytics_label_
                r17 = r1
                long r1 = r0.campaign_id_
                java.lang.String r0 = r0.composer_label_
                r19 = r17
                r18 = r0
                r0 = r16
                r16 = r1
                r1 = r19
                r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r18)
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setAnalyticsLabel(java.lang.String r1) {
                r0 = this;
                r0.analytics_label_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setBulkId(long r1) {
                r0 = this;
                r0.bulk_id_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setCampaignId(long r1) {
                r0 = this;
                r0.campaign_id_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setCollapseKey(java.lang.String r1) {
                r0 = this;
                r0.collapse_key_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setComposerLabel(java.lang.String r1) {
                r0 = this;
                r0.composer_label_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setEvent(com.google.firebase.messaging.reporting.MessagingClientEvent.Event r1) {
                r0 = this;
                r0.event_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setInstanceId(java.lang.String r1) {
                r0 = this;
                r0.instance_id_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setMessageId(java.lang.String r1) {
                r0 = this;
                r0.message_id_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setMessageType(com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType r1) {
                r0 = this;
                r0.message_type_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setPackageName(java.lang.String r1) {
                r0 = this;
                r0.package_name_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setPriority(int r1) {
                r0 = this;
                r0.priority_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setProjectNumber(long r1) {
                r0 = this;
                r0.project_number_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setSdkPlatform(com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform r1) {
                r0 = this;
                r0.sdk_platform_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setTopic(java.lang.String r1) {
                r0 = this;
                r0.topic_ = r1
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEvent.Builder setTtl(int r1) {
                r0 = this;
                r0.ttl_ = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum Event extends java.lang.Enum<com.google.firebase.messaging.reporting.MessagingClientEvent.Event> implements Lg.c {
        private static final /* synthetic */ com.google.firebase.messaging.reporting.MessagingClientEvent.Event[] $VALUES = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.Event MESSAGE_DELIVERED = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.Event MESSAGE_OPEN = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.Event UNKNOWN_EVENT = null;
        private final int number_;

        private static /* synthetic */ com.google.firebase.messaging.reporting.MessagingClientEvent.Event[] $values() {
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.UNKNOWN_EVENT
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r1 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.MESSAGE_DELIVERED
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r2 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.MESSAGE_OPEN
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event[] r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent.Event[]{r0, r1, r2}
                return r0
        }

        static {
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$Event
                java.lang.String r1 = "UNKNOWN_EVENT"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.Event.UNKNOWN_EVENT = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$Event
                java.lang.String r1 = "MESSAGE_DELIVERED"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.Event.MESSAGE_DELIVERED = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$Event
                java.lang.String r1 = "MESSAGE_OPEN"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.Event.MESSAGE_OPEN = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event[] r0 = $values()
                com.google.firebase.messaging.reporting.MessagingClientEvent.Event.$VALUES = r0
                return
        }

        private Event(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.number_ = r3
                return
        }

        public static com.google.firebase.messaging.reporting.MessagingClientEvent.Event valueOf(java.lang.String r1) {
                java.lang.Class<com.google.firebase.messaging.reporting.MessagingClientEvent$Event> r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event r1 = (com.google.firebase.messaging.reporting.MessagingClientEvent.Event) r1
                return r1
        }

        public static com.google.firebase.messaging.reporting.MessagingClientEvent.Event[] values() {
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event[] r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.messaging.reporting.MessagingClientEvent$Event[] r0 = (com.google.firebase.messaging.reporting.MessagingClientEvent.Event[]) r0
                return r0
        }

        @Override // Lg.c
        public int getNumber() {
                r0 = this;
                int r0 = r0.number_
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum MessageType extends java.lang.Enum<com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType> implements Lg.c {
        private static final /* synthetic */ com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType[] $VALUES = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType DATA_MESSAGE = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType DISPLAY_NOTIFICATION = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType TOPIC = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType UNKNOWN = null;
        private final int number_;

        private static /* synthetic */ com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType[] $values() {
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.UNKNOWN
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r1 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.DATA_MESSAGE
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r2 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.TOPIC
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r3 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType[] r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.UNKNOWN = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType
                java.lang.String r1 = "DATA_MESSAGE"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.DATA_MESSAGE = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType
                java.lang.String r1 = "TOPIC"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.TOPIC = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType
                java.lang.String r1 = "DISPLAY_NOTIFICATION"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType[] r0 = $values()
                com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.$VALUES = r0
                return
        }

        private MessageType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.number_ = r3
                return
        }

        public static com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType valueOf(java.lang.String r1) {
                java.lang.Class<com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType> r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r1 = (com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType) r1
                return r1
        }

        public static com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType[] values() {
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType[] r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType[] r0 = (com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType[]) r0
                return r0
        }

        @Override // Lg.c
        public int getNumber() {
                r0 = this;
                int r0 = r0.number_
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SDKPlatform extends java.lang.Enum<com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform> implements Lg.c {
        private static final /* synthetic */ com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform[] $VALUES = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform ANDROID = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform IOS = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform UNKNOWN_OS = null;
        public static final com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform WEB = null;
        private final int number_;

        private static /* synthetic */ com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform[] $values() {
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.UNKNOWN_OS
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r1 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.ANDROID
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r2 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.IOS
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r3 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.WEB
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform[] r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform
                java.lang.String r1 = "UNKNOWN_OS"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.UNKNOWN_OS = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform
                java.lang.String r1 = "ANDROID"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.ANDROID = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform
                java.lang.String r1 = "IOS"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.IOS = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform
                java.lang.String r1 = "WEB"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.WEB = r0
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform[] r0 = $values()
                com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.$VALUES = r0
                return
        }

        private SDKPlatform(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.number_ = r3
                return
        }

        public static com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform valueOf(java.lang.String r1) {
                java.lang.Class<com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform> r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r1 = (com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform) r1
                return r1
        }

        public static com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform[] values() {
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform[] r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform[] r0 = (com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform[]) r0
                return r0
        }

        @Override // Lg.c
        public int getNumber() {
                r0 = this;
                int r0 = r0.number_
                return r0
        }
    }

    static {
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$Builder
            r0.<init>()
            com.google.firebase.messaging.reporting.MessagingClientEvent r0 = r0.build()
            com.google.firebase.messaging.reporting.MessagingClientEvent.DEFAULT_INSTANCE = r0
            return
    }

    public MessagingClientEvent(long r1, java.lang.String r3, java.lang.String r4, com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType r5, com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform r6, java.lang.String r7, java.lang.String r8, int r9, int r10, java.lang.String r11, long r12, com.google.firebase.messaging.reporting.MessagingClientEvent.Event r14, java.lang.String r15, long r16, java.lang.String r18) {
            r0 = this;
            r0.<init>()
            r0.project_number_ = r1
            r0.message_id_ = r3
            r0.instance_id_ = r4
            r0.message_type_ = r5
            r0.sdk_platform_ = r6
            r0.package_name_ = r7
            r0.collapse_key_ = r8
            r0.priority_ = r9
            r0.ttl_ = r10
            r0.topic_ = r11
            r0.bulk_id_ = r12
            r0.event_ = r14
            r0.analytics_label_ = r15
            r1 = r16
            r0.campaign_id_ = r1
            r1 = r18
            r0.composer_label_ = r1
            return
    }

    public static com.google.firebase.messaging.reporting.MessagingClientEvent getDefaultInstance() {
            com.google.firebase.messaging.reporting.MessagingClientEvent r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.DEFAULT_INSTANCE
            return r0
    }

    public static com.google.firebase.messaging.reporting.MessagingClientEvent.Builder newBuilder() {
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r0 = new com.google.firebase.messaging.reporting.MessagingClientEvent$Builder
            r0.<init>()
            return r0
    }

    @Lg.d
    public java.lang.String getAnalyticsLabel() {
            r0 = this;
            java.lang.String r0 = r0.analytics_label_
            return r0
    }

    @Lg.d
    public long getBulkId() {
            r2 = this;
            long r0 = r2.bulk_id_
            return r0
    }

    @Lg.d
    public long getCampaignId() {
            r2 = this;
            long r0 = r2.campaign_id_
            return r0
    }

    @Lg.d
    public java.lang.String getCollapseKey() {
            r0 = this;
            java.lang.String r0 = r0.collapse_key_
            return r0
    }

    @Lg.d
    public java.lang.String getComposerLabel() {
            r0 = this;
            java.lang.String r0 = r0.composer_label_
            return r0
    }

    @Lg.d
    public com.google.firebase.messaging.reporting.MessagingClientEvent.Event getEvent() {
            r0 = this;
            com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = r0.event_
            return r0
    }

    @Lg.d
    public java.lang.String getInstanceId() {
            r0 = this;
            java.lang.String r0 = r0.instance_id_
            return r0
    }

    @Lg.d
    public java.lang.String getMessageId() {
            r0 = this;
            java.lang.String r0 = r0.message_id_
            return r0
    }

    @Lg.d
    public com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType getMessageType() {
            r0 = this;
            com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = r0.message_type_
            return r0
    }

    @Lg.d
    public java.lang.String getPackageName() {
            r0 = this;
            java.lang.String r0 = r0.package_name_
            return r0
    }

    @Lg.d
    public int getPriority() {
            r0 = this;
            int r0 = r0.priority_
            return r0
    }

    @Lg.d
    public long getProjectNumber() {
            r2 = this;
            long r0 = r2.project_number_
            return r0
    }

    @Lg.d
    public com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform getSdkPlatform() {
            r0 = this;
            com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = r0.sdk_platform_
            return r0
    }

    @Lg.d
    public java.lang.String getTopic() {
            r0 = this;
            java.lang.String r0 = r0.topic_
            return r0
    }

    @Lg.d
    public int getTtl() {
            r0 = this;
            int r0 = r0.ttl_
            return r0
    }
}
