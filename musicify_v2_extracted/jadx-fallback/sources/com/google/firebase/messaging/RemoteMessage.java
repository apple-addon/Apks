package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RemoteMessage extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.firebase.messaging.RemoteMessage> CREATOR = null;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;
    android.os.Bundle bundle;
    private java.util.Map<java.lang.String, java.lang.String> data;
    private com.google.firebase.messaging.RemoteMessage.Notification notification;

    /* JADX INFO: renamed from: com.google.firebase.messaging.RemoteMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Builder {
        private final android.os.Bundle bundle;
        private final java.util.Map<java.lang.String, java.lang.String> data;

        public Builder(java.lang.String r3) {
                r2 = this;
                r2.<init>()
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                r2.bundle = r0
                F.a r1 = new F.a
                r1.<init>()
                r2.data = r1
                boolean r2 = android.text.TextUtils.isEmpty(r3)
                if (r2 != 0) goto L1d
                java.lang.String r2 = "google.to"
                r0.putString(r2, r3)
                return
            L1d:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Invalid to: "
                java.lang.String r3 = A.b.e(r0, r3)
                r2.<init>(r3)
                throw r2
        }

        public com.google.firebase.messaging.RemoteMessage.Builder addData(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.data
                r0.put(r2, r3)
                return r1
        }

        public com.google.firebase.messaging.RemoteMessage build() {
                r4 = this;
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.util.Map<java.lang.String, java.lang.String> r1 = r4.data
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            Lf:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L2b
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r2 = r2.getValue()
                java.lang.String r2 = (java.lang.String) r2
                r0.putString(r3, r2)
                goto Lf
            L2b:
                android.os.Bundle r1 = r4.bundle
                r0.putAll(r1)
                android.os.Bundle r4 = r4.bundle
                java.lang.String r1 = "from"
                r4.remove(r1)
                com.google.firebase.messaging.RemoteMessage r4 = new com.google.firebase.messaging.RemoteMessage
                r4.<init>(r0)
                return r4
        }

        public com.google.firebase.messaging.RemoteMessage.Builder clearData() {
                r1 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.data
                r0.clear()
                return r1
        }

        public java.lang.String getCollapseKey() {
                r1 = this;
                android.os.Bundle r1 = r1.bundle
                java.lang.String r0 = "collapse_key"
                java.lang.String r1 = r1.getString(r0)
                return r1
        }

        public java.util.Map<java.lang.String, java.lang.String> getData() {
                r0 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r0.data
                return r0
        }

        public java.lang.String getMessageId() {
                r2 = this;
                android.os.Bundle r2 = r2.bundle
                java.lang.String r0 = "google.message_id"
                java.lang.String r1 = ""
                java.lang.String r2 = r2.getString(r0, r1)
                return r2
        }

        public java.lang.String getMessageType() {
                r1 = this;
                android.os.Bundle r1 = r1.bundle
                java.lang.String r0 = "message_type"
                java.lang.String r1 = r1.getString(r0)
                return r1
        }

        public int getTtl() {
                r2 = this;
                android.os.Bundle r2 = r2.bundle
                java.lang.String r0 = "google.ttl"
                java.lang.String r1 = "0"
                java.lang.String r2 = r2.getString(r0, r1)
                int r2 = java.lang.Integer.parseInt(r2)
                return r2
        }

        public com.google.firebase.messaging.RemoteMessage.Builder setCollapseKey(java.lang.String r3) {
                r2 = this;
                android.os.Bundle r0 = r2.bundle
                java.lang.String r1 = "collapse_key"
                r0.putString(r1, r3)
                return r2
        }

        public com.google.firebase.messaging.RemoteMessage.Builder setData(java.util.Map<java.lang.String, java.lang.String> r2) {
                r1 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.data
                r0.clear()
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.data
                r0.putAll(r2)
                return r1
        }

        public com.google.firebase.messaging.RemoteMessage.Builder setMessageId(java.lang.String r3) {
                r2 = this;
                android.os.Bundle r0 = r2.bundle
                java.lang.String r1 = "google.message_id"
                r0.putString(r1, r3)
                return r2
        }

        public com.google.firebase.messaging.RemoteMessage.Builder setMessageType(java.lang.String r3) {
                r2 = this;
                android.os.Bundle r0 = r2.bundle
                java.lang.String r1 = "message_type"
                r0.putString(r1, r3)
                return r2
        }

        public com.google.firebase.messaging.RemoteMessage.Builder setRawData(byte[] r3) {
                r2 = this;
                android.os.Bundle r0 = r2.bundle
                java.lang.String r1 = "rawData"
                r0.putByteArray(r1, r3)
                return r2
        }

        public com.google.firebase.messaging.RemoteMessage.Builder setTtl(int r3) {
                r2 = this;
                android.os.Bundle r0 = r2.bundle
                java.lang.String r1 = "google.ttl"
                java.lang.String r3 = java.lang.String.valueOf(r3)
                r0.putString(r1, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Notification {
        private final java.lang.String body;
        private final java.lang.String[] bodyLocArgs;
        private final java.lang.String bodyLocKey;
        private final java.lang.String channelId;
        private final java.lang.String clickAction;
        private final java.lang.String color;
        private final boolean defaultLightSettings;
        private final boolean defaultSound;
        private final boolean defaultVibrateTimings;
        private final java.lang.Long eventTime;
        private final java.lang.String icon;
        private final java.lang.String imageUrl;
        private final int[] lightSettings;
        private final android.net.Uri link;
        private final boolean localOnly;
        private final java.lang.Integer notificationCount;
        private final java.lang.Integer notificationPriority;
        private final java.lang.String sound;
        private final boolean sticky;
        private final java.lang.String tag;
        private final java.lang.String ticker;
        private final java.lang.String title;
        private final java.lang.String[] titleLocArgs;
        private final java.lang.String titleLocKey;
        private final long[] vibrateTimings;
        private final java.lang.Integer visibility;

        private Notification(com.google.firebase.messaging.NotificationParams r3) {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = "gcm.n.title"
                java.lang.String r1 = r3.getString(r0)
                r2.title = r1
                java.lang.String r1 = r3.getLocalizationResourceForKey(r0)
                r2.titleLocKey = r1
                java.lang.String[] r0 = getLocalizationArgs(r3, r0)
                r2.titleLocArgs = r0
                java.lang.String r0 = "gcm.n.body"
                java.lang.String r1 = r3.getString(r0)
                r2.body = r1
                java.lang.String r1 = r3.getLocalizationResourceForKey(r0)
                r2.bodyLocKey = r1
                java.lang.String[] r0 = getLocalizationArgs(r3, r0)
                r2.bodyLocArgs = r0
                java.lang.String r0 = "gcm.n.icon"
                java.lang.String r0 = r3.getString(r0)
                r2.icon = r0
                java.lang.String r0 = r3.getSoundResourceName()
                r2.sound = r0
                java.lang.String r0 = "gcm.n.tag"
                java.lang.String r0 = r3.getString(r0)
                r2.tag = r0
                java.lang.String r0 = "gcm.n.color"
                java.lang.String r0 = r3.getString(r0)
                r2.color = r0
                java.lang.String r0 = "gcm.n.click_action"
                java.lang.String r0 = r3.getString(r0)
                r2.clickAction = r0
                java.lang.String r0 = "gcm.n.android_channel_id"
                java.lang.String r0 = r3.getString(r0)
                r2.channelId = r0
                android.net.Uri r0 = r3.getLink()
                r2.link = r0
                java.lang.String r0 = "gcm.n.image"
                java.lang.String r0 = r3.getString(r0)
                r2.imageUrl = r0
                java.lang.String r0 = "gcm.n.ticker"
                java.lang.String r0 = r3.getString(r0)
                r2.ticker = r0
                java.lang.String r0 = "gcm.n.notification_priority"
                java.lang.Integer r0 = r3.getInteger(r0)
                r2.notificationPriority = r0
                java.lang.String r0 = "gcm.n.visibility"
                java.lang.Integer r0 = r3.getInteger(r0)
                r2.visibility = r0
                java.lang.String r0 = "gcm.n.notification_count"
                java.lang.Integer r0 = r3.getInteger(r0)
                r2.notificationCount = r0
                java.lang.String r0 = "gcm.n.sticky"
                boolean r0 = r3.getBoolean(r0)
                r2.sticky = r0
                java.lang.String r0 = "gcm.n.local_only"
                boolean r0 = r3.getBoolean(r0)
                r2.localOnly = r0
                java.lang.String r0 = "gcm.n.default_sound"
                boolean r0 = r3.getBoolean(r0)
                r2.defaultSound = r0
                java.lang.String r0 = "gcm.n.default_vibrate_timings"
                boolean r0 = r3.getBoolean(r0)
                r2.defaultVibrateTimings = r0
                java.lang.String r0 = "gcm.n.default_light_settings"
                boolean r0 = r3.getBoolean(r0)
                r2.defaultLightSettings = r0
                java.lang.String r0 = "gcm.n.event_time"
                java.lang.Long r0 = r3.getLong(r0)
                r2.eventTime = r0
                int[] r0 = r3.getLightSettings()
                r2.lightSettings = r0
                long[] r3 = r3.getVibrateTimings()
                r2.vibrateTimings = r3
                return
        }

        public /* synthetic */ Notification(com.google.firebase.messaging.NotificationParams r1, com.google.firebase.messaging.RemoteMessage.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private static java.lang.String[] getLocalizationArgs(com.google.firebase.messaging.NotificationParams r2, java.lang.String r3) {
                java.lang.Object[] r2 = r2.getLocalizationArgsForKey(r3)
                if (r2 != 0) goto L8
                r2 = 0
                return r2
            L8:
                int r3 = r2.length
                java.lang.String[] r3 = new java.lang.String[r3]
                r0 = 0
            Lc:
                int r1 = r2.length
                if (r0 >= r1) goto L1a
                r1 = r2[r0]
                java.lang.String r1 = java.lang.String.valueOf(r1)
                r3[r0] = r1
                int r0 = r0 + 1
                goto Lc
            L1a:
                return r3
        }

        public java.lang.String getBody() {
                r0 = this;
                java.lang.String r0 = r0.body
                return r0
        }

        public java.lang.String[] getBodyLocalizationArgs() {
                r0 = this;
                java.lang.String[] r0 = r0.bodyLocArgs
                return r0
        }

        public java.lang.String getBodyLocalizationKey() {
                r0 = this;
                java.lang.String r0 = r0.bodyLocKey
                return r0
        }

        public java.lang.String getChannelId() {
                r0 = this;
                java.lang.String r0 = r0.channelId
                return r0
        }

        public java.lang.String getClickAction() {
                r0 = this;
                java.lang.String r0 = r0.clickAction
                return r0
        }

        public java.lang.String getColor() {
                r0 = this;
                java.lang.String r0 = r0.color
                return r0
        }

        public boolean getDefaultLightSettings() {
                r0 = this;
                boolean r0 = r0.defaultLightSettings
                return r0
        }

        public boolean getDefaultSound() {
                r0 = this;
                boolean r0 = r0.defaultSound
                return r0
        }

        public boolean getDefaultVibrateSettings() {
                r0 = this;
                boolean r0 = r0.defaultVibrateTimings
                return r0
        }

        public java.lang.Long getEventTime() {
                r0 = this;
                java.lang.Long r0 = r0.eventTime
                return r0
        }

        public java.lang.String getIcon() {
                r0 = this;
                java.lang.String r0 = r0.icon
                return r0
        }

        public android.net.Uri getImageUrl() {
                r0 = this;
                java.lang.String r0 = r0.imageUrl
                if (r0 == 0) goto L9
                android.net.Uri r0 = android.net.Uri.parse(r0)
                return r0
            L9:
                r0 = 0
                return r0
        }

        public int[] getLightSettings() {
                r0 = this;
                int[] r0 = r0.lightSettings
                return r0
        }

        public android.net.Uri getLink() {
                r0 = this;
                android.net.Uri r0 = r0.link
                return r0
        }

        public boolean getLocalOnly() {
                r0 = this;
                boolean r0 = r0.localOnly
                return r0
        }

        public java.lang.Integer getNotificationCount() {
                r0 = this;
                java.lang.Integer r0 = r0.notificationCount
                return r0
        }

        public java.lang.Integer getNotificationPriority() {
                r0 = this;
                java.lang.Integer r0 = r0.notificationPriority
                return r0
        }

        public java.lang.String getSound() {
                r0 = this;
                java.lang.String r0 = r0.sound
                return r0
        }

        public boolean getSticky() {
                r0 = this;
                boolean r0 = r0.sticky
                return r0
        }

        public java.lang.String getTag() {
                r0 = this;
                java.lang.String r0 = r0.tag
                return r0
        }

        public java.lang.String getTicker() {
                r0 = this;
                java.lang.String r0 = r0.ticker
                return r0
        }

        public java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.title
                return r0
        }

        public java.lang.String[] getTitleLocalizationArgs() {
                r0 = this;
                java.lang.String[] r0 = r0.titleLocArgs
                return r0
        }

        public java.lang.String getTitleLocalizationKey() {
                r0 = this;
                java.lang.String r0 = r0.titleLocKey
                return r0
        }

        public long[] getVibrateTimings() {
                r0 = this;
                long[] r0 = r0.vibrateTimings
                return r0
        }

        public java.lang.Integer getVisibility() {
                r0 = this;
                java.lang.Integer r0 = r0.visibility
                return r0
        }
    }

    static {
            com.google.firebase.messaging.RemoteMessageCreator r0 = new com.google.firebase.messaging.RemoteMessageCreator
            r0.<init>()
            com.google.firebase.messaging.RemoteMessage.CREATOR = r0
            return
    }

    public RemoteMessage(android.os.Bundle r1) {
            r0 = this;
            r0.<init>()
            r0.bundle = r1
            return
    }

    private int getMessagePriority(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "high"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            java.lang.String r0 = "normal"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14
            r0 = 2
            return r0
        L14:
            r0 = 0
            return r0
    }

    public java.lang.String getCollapseKey() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "collapse_key"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public java.util.Map<java.lang.String, java.lang.String> getData() {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.data
            if (r0 != 0) goto Lc
            android.os.Bundle r0 = r1.bundle
            F.a r0 = com.google.firebase.messaging.Constants.MessagePayloadKeys.extractDeveloperDefinedPayload(r0)
            r1.data = r0
        Lc:
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.data
            return r1
    }

    public java.lang.String getFrom() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "from"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public java.lang.String getMessageId() {
            r2 = this;
            android.os.Bundle r0 = r2.bundle
            java.lang.String r1 = "google.message_id"
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L13
            android.os.Bundle r2 = r2.bundle
            java.lang.String r0 = "message_id"
            java.lang.String r2 = r2.getString(r0)
            return r2
        L13:
            return r0
    }

    public java.lang.String getMessageType() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "message_type"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public com.google.firebase.messaging.RemoteMessage.Notification getNotification() {
            r3 = this;
            com.google.firebase.messaging.RemoteMessage$Notification r0 = r3.notification
            if (r0 != 0) goto L1b
            android.os.Bundle r0 = r3.bundle
            boolean r0 = com.google.firebase.messaging.NotificationParams.isNotification(r0)
            if (r0 == 0) goto L1b
            com.google.firebase.messaging.RemoteMessage$Notification r0 = new com.google.firebase.messaging.RemoteMessage$Notification
            com.google.firebase.messaging.NotificationParams r1 = new com.google.firebase.messaging.NotificationParams
            android.os.Bundle r2 = r3.bundle
            r1.<init>(r2)
            r2 = 0
            r0.<init>(r1, r2)
            r3.notification = r0
        L1b:
            com.google.firebase.messaging.RemoteMessage$Notification r3 = r3.notification
            return r3
    }

    public int getOriginalPriority() {
            r2 = this;
            android.os.Bundle r0 = r2.bundle
            java.lang.String r1 = "google.original_priority"
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L12
            android.os.Bundle r0 = r2.bundle
            java.lang.String r1 = "google.priority"
            java.lang.String r0 = r0.getString(r1)
        L12:
            int r2 = r2.getMessagePriority(r0)
            return r2
    }

    public int getPriority() {
            r2 = this;
            android.os.Bundle r0 = r2.bundle
            java.lang.String r1 = "google.delivered_priority"
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L24
            android.os.Bundle r0 = r2.bundle
            java.lang.String r1 = "google.priority_reduced"
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1c
            r2 = 2
            return r2
        L1c:
            android.os.Bundle r0 = r2.bundle
            java.lang.String r1 = "google.priority"
            java.lang.String r0 = r0.getString(r1)
        L24:
            int r2 = r2.getMessagePriority(r0)
            return r2
    }

    public byte[] getRawData() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "rawData"
            byte[] r1 = r1.getByteArray(r0)
            return r1
    }

    public java.lang.String getSenderId() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "google.c.sender.id"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public long getSentTime() {
            r2 = this;
            android.os.Bundle r2 = r2.bundle
            java.lang.String r0 = "google.sent_time"
            java.lang.Object r2 = r2.get(r0)
            boolean r0 = r2 instanceof java.lang.Long
            if (r0 == 0) goto L13
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            return r0
        L13:
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L22
            r0 = r2
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L1f
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L1f
            return r0
        L1f:
            java.util.Objects.toString(r2)
        L22:
            r0 = 0
            return r0
    }

    @java.lang.Deprecated
    public java.lang.String getTo() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "google.to"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public int getTtl() {
            r1 = this;
            android.os.Bundle r1 = r1.bundle
            java.lang.String r0 = "google.ttl"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L13
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
        L13:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L22
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L1f
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L1f
            return r1
        L1f:
            java.util.Objects.toString(r1)
        L22:
            r1 = 0
            return r1
    }

    public void populateSendMessageIntent(android.content.Intent r1) {
            r0 = this;
            android.os.Bundle r0 = r0.bundle
            r1.putExtras(r0)
            return
    }

    public android.content.Intent toIntent() {
            r1 = this;
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            android.os.Bundle r1 = r1.bundle
            r0.putExtras(r1)
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            com.google.firebase.messaging.RemoteMessageCreator.writeToParcel(r0, r1, r2)
            return
    }
}
