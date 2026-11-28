package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationsEvent extends com.apple.android.music.figarometrics.events.Event {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum TargetType extends java.lang.Enum<com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType button = null;
        public static final com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType notification = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType[] $values() {
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r0 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.notification
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r1 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.button
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType[] r0 = new com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType
                java.lang.String r1 = "notification"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.notification = r0
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType
                java.lang.String r1 = "button"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.button = r0
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType[] r0 = $values()
                com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.$VALUES = r0
                return
        }

        private TargetType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType> r0 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r1 = (com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType[] values() {
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType[] r0 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType[] r0 = (com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType[]) r0
                return r0
        }
    }

    public NotificationsEvent(com.apple.android.music.figarometrics.events.Event.EventType r2, com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType r3, java.lang.String r4) {
            r1 = this;
            r1.<init>(r2)
            if (r3 == 0) goto Lc
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r0 = "targetType"
            r2.put(r0, r3)
        Lc:
            if (r4 == 0) goto L19
            java.util.HashMap r2 = O8.b.c(r4)
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            if (r1 == 0) goto L19
            r1.putAll(r2)
        L19:
            return
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
            r0 = this;
            r0 = 1
            return r0
    }
}
