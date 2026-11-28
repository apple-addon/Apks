package com.google.firebase.messaging.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MessagingClientEventExtension {
    private static final com.google.firebase.messaging.reporting.MessagingClientEventExtension DEFAULT_INSTANCE = null;
    private final com.google.firebase.messaging.reporting.MessagingClientEvent messaging_client_event_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private com.google.firebase.messaging.reporting.MessagingClientEvent messaging_client_event_;

        public Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.messaging_client_event_ = r0
                return
        }

        public com.google.firebase.messaging.reporting.MessagingClientEventExtension build() {
                r1 = this;
                com.google.firebase.messaging.reporting.MessagingClientEventExtension r0 = new com.google.firebase.messaging.reporting.MessagingClientEventExtension
                com.google.firebase.messaging.reporting.MessagingClientEvent r1 = r1.messaging_client_event_
                r0.<init>(r1)
                return r0
        }

        public com.google.firebase.messaging.reporting.MessagingClientEventExtension.Builder setMessagingClientEvent(com.google.firebase.messaging.reporting.MessagingClientEvent r1) {
                r0 = this;
                r0.messaging_client_event_ = r1
                return r0
        }
    }

    static {
            com.google.firebase.messaging.reporting.MessagingClientEventExtension$Builder r0 = new com.google.firebase.messaging.reporting.MessagingClientEventExtension$Builder
            r0.<init>()
            com.google.firebase.messaging.reporting.MessagingClientEventExtension r0 = r0.build()
            com.google.firebase.messaging.reporting.MessagingClientEventExtension.DEFAULT_INSTANCE = r0
            return
    }

    public MessagingClientEventExtension(com.google.firebase.messaging.reporting.MessagingClientEvent r1) {
            r0 = this;
            r0.<init>()
            r0.messaging_client_event_ = r1
            return
    }

    public static com.google.firebase.messaging.reporting.MessagingClientEventExtension getDefaultInstance() {
            com.google.firebase.messaging.reporting.MessagingClientEventExtension r0 = com.google.firebase.messaging.reporting.MessagingClientEventExtension.DEFAULT_INSTANCE
            return r0
    }

    public static com.google.firebase.messaging.reporting.MessagingClientEventExtension.Builder newBuilder() {
            com.google.firebase.messaging.reporting.MessagingClientEventExtension$Builder r0 = new com.google.firebase.messaging.reporting.MessagingClientEventExtension$Builder
            r0.<init>()
            return r0
    }

    public com.google.firebase.messaging.reporting.MessagingClientEvent getMessagingClientEvent() {
            r0 = this;
            com.google.firebase.messaging.reporting.MessagingClientEvent r0 = r0.messaging_client_event_
            if (r0 != 0) goto L8
            com.google.firebase.messaging.reporting.MessagingClientEvent r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.getDefaultInstance()
        L8:
            return r0
    }

    @Lg.d
    public com.google.firebase.messaging.reporting.MessagingClientEvent getMessagingClientEventInternal() {
            r0 = this;
            com.google.firebase.messaging.reporting.MessagingClientEvent r0 = r0.messaging_client_event_
            return r0
    }

    public byte[] toByteArray() {
            r0 = this;
            byte[] r0 = com.google.firebase.messaging.ProtoEncoderDoNotUse.encode(r0)
            return r0
    }

    public void writeTo(java.io.OutputStream r1) throws java.io.IOException {
            r0 = this;
            com.google.firebase.messaging.ProtoEncoderDoNotUse.encode(r0, r1)
            return
    }
}
