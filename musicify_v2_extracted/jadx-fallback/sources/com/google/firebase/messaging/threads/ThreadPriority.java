package com.google.firebase.messaging.threads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum ThreadPriority extends java.lang.Enum<com.google.firebase.messaging.threads.ThreadPriority> {
    private static final /* synthetic */ com.google.firebase.messaging.threads.ThreadPriority[] $VALUES = null;
    public static final com.google.firebase.messaging.threads.ThreadPriority HIGH_SPEED = null;
    public static final com.google.firebase.messaging.threads.ThreadPriority LOW_POWER = null;

    private static /* synthetic */ com.google.firebase.messaging.threads.ThreadPriority[] $values() {
            com.google.firebase.messaging.threads.ThreadPriority r0 = com.google.firebase.messaging.threads.ThreadPriority.LOW_POWER
            com.google.firebase.messaging.threads.ThreadPriority r1 = com.google.firebase.messaging.threads.ThreadPriority.HIGH_SPEED
            com.google.firebase.messaging.threads.ThreadPriority[] r0 = new com.google.firebase.messaging.threads.ThreadPriority[]{r0, r1}
            return r0
    }

    static {
            com.google.firebase.messaging.threads.ThreadPriority r0 = new com.google.firebase.messaging.threads.ThreadPriority
            java.lang.String r1 = "LOW_POWER"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.firebase.messaging.threads.ThreadPriority.LOW_POWER = r0
            com.google.firebase.messaging.threads.ThreadPriority r0 = new com.google.firebase.messaging.threads.ThreadPriority
            java.lang.String r1 = "HIGH_SPEED"
            r2 = 1
            r0.<init>(r1, r2)
            com.google.firebase.messaging.threads.ThreadPriority.HIGH_SPEED = r0
            com.google.firebase.messaging.threads.ThreadPriority[] r0 = $values()
            com.google.firebase.messaging.threads.ThreadPriority.$VALUES = r0
            return
    }

    private ThreadPriority(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static com.google.firebase.messaging.threads.ThreadPriority valueOf(java.lang.String r1) {
            java.lang.Class<com.google.firebase.messaging.threads.ThreadPriority> r0 = com.google.firebase.messaging.threads.ThreadPriority.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.firebase.messaging.threads.ThreadPriority r1 = (com.google.firebase.messaging.threads.ThreadPriority) r1
            return r1
    }

    public static com.google.firebase.messaging.threads.ThreadPriority[] values() {
            com.google.firebase.messaging.threads.ThreadPriority[] r0 = com.google.firebase.messaging.threads.ThreadPriority.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.firebase.messaging.threads.ThreadPriority[] r0 = (com.google.firebase.messaging.threads.ThreadPriority[]) r0
            return r0
    }
}
