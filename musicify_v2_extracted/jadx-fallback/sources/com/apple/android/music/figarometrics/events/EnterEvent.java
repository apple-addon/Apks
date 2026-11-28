package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EnterEvent extends com.apple.android.music.figarometrics.events.Event {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnterType extends java.lang.Enum<com.apple.android.music.figarometrics.events.EnterEvent.EnterType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.EnterEvent.EnterType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.EnterEvent.EnterType launch = null;
        public static final com.apple.android.music.figarometrics.events.EnterEvent.EnterType link = null;
        public static final com.apple.android.music.figarometrics.events.EnterEvent.EnterType taskSwitch = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.EnterEvent.EnterType[] $values() {
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r0 = com.apple.android.music.figarometrics.events.EnterEvent.EnterType.launch
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r1 = com.apple.android.music.figarometrics.events.EnterEvent.EnterType.link
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r2 = com.apple.android.music.figarometrics.events.EnterEvent.EnterType.taskSwitch
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType[] r0 = new com.apple.android.music.figarometrics.events.EnterEvent.EnterType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r0 = new com.apple.android.music.figarometrics.events.EnterEvent$EnterType
                java.lang.String r1 = "launch"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.EnterEvent.EnterType.launch = r0
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r0 = new com.apple.android.music.figarometrics.events.EnterEvent$EnterType
                java.lang.String r1 = "link"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.EnterEvent.EnterType.link = r0
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r0 = new com.apple.android.music.figarometrics.events.EnterEvent$EnterType
                java.lang.String r1 = "taskSwitch"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.EnterEvent.EnterType.taskSwitch = r0
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType[] r0 = $values()
                com.apple.android.music.figarometrics.events.EnterEvent.EnterType.$VALUES = r0
                return
        }

        private EnterType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.EnterEvent.EnterType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.EnterEvent$EnterType> r0 = com.apple.android.music.figarometrics.events.EnterEvent.EnterType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType r1 = (com.apple.android.music.figarometrics.events.EnterEvent.EnterType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.EnterEvent.EnterType[] values() {
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType[] r0 = com.apple.android.music.figarometrics.events.EnterEvent.EnterType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.EnterEvent$EnterType[] r0 = (com.apple.android.music.figarometrics.events.EnterEvent.EnterType[]) r0
                return r0
        }
    }

    public EnterEvent(N8.q r2, java.lang.String r3, com.apple.android.music.figarometrics.events.EnterEvent.EnterType r4) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.enter
            r1.<init>(r0, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r0 = "type"
            java.lang.String r4 = r4.name()
            r2.put(r0, r4)
            if (r3 == 0) goto L19
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r2 = "openUrl"
            r1.put(r2, r3)
        L19:
            return
    }
}
