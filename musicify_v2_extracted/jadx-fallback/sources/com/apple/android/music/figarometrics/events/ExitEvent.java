package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExitEvent extends com.apple.android.music.figarometrics.events.Event {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ExitType extends java.lang.Enum<com.apple.android.music.figarometrics.events.ExitEvent.ExitType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.ExitEvent.ExitType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.ExitEvent.ExitType quit = null;
        public static final com.apple.android.music.figarometrics.events.ExitEvent.ExitType taskSwitch = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.ExitEvent.ExitType[] $values() {
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType r0 = com.apple.android.music.figarometrics.events.ExitEvent.ExitType.quit
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType r1 = com.apple.android.music.figarometrics.events.ExitEvent.ExitType.taskSwitch
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType[] r0 = new com.apple.android.music.figarometrics.events.ExitEvent.ExitType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType r0 = new com.apple.android.music.figarometrics.events.ExitEvent$ExitType
                java.lang.String r1 = "quit"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.ExitEvent.ExitType.quit = r0
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType r0 = new com.apple.android.music.figarometrics.events.ExitEvent$ExitType
                java.lang.String r1 = "taskSwitch"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.ExitEvent.ExitType.taskSwitch = r0
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType[] r0 = $values()
                com.apple.android.music.figarometrics.events.ExitEvent.ExitType.$VALUES = r0
                return
        }

        private ExitType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.ExitEvent.ExitType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.ExitEvent$ExitType> r0 = com.apple.android.music.figarometrics.events.ExitEvent.ExitType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType r1 = (com.apple.android.music.figarometrics.events.ExitEvent.ExitType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.ExitEvent.ExitType[] values() {
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType[] r0 = com.apple.android.music.figarometrics.events.ExitEvent.ExitType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.ExitEvent$ExitType[] r0 = (com.apple.android.music.figarometrics.events.ExitEvent.ExitType[]) r0
                return r0
        }
    }

    public ExitEvent(N8.q r2, com.apple.android.music.figarometrics.events.ExitEvent.ExitType r3, java.lang.String r4) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.exit
            r1.<init>(r0, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r0 = "type"
            java.lang.String r3 = r3.name()
            r2.put(r0, r3)
            if (r4 == 0) goto L19
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r2 = "destinationUrl"
            r1.put(r2, r4)
        L19:
            return
    }
}
