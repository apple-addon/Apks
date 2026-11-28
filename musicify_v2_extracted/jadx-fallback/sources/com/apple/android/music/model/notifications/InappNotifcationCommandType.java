package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum InappNotifcationCommandType extends java.lang.Enum<com.apple.android.music.model.notifications.InappNotifcationCommandType> {
    private static final /* synthetic */ com.apple.android.music.model.notifications.InappNotifcationCommandType[] $VALUES = null;
    public static final com.apple.android.music.model.notifications.InappNotifcationCommandType ADD = null;
    public static final com.apple.android.music.model.notifications.InappNotifcationCommandType REMOVE = null;
    public static final com.apple.android.music.model.notifications.InappNotifcationCommandType REMOVE_ALL = null;
    public static final com.apple.android.music.model.notifications.InappNotifcationCommandType RESTORE = null;
    public static final com.apple.android.music.model.notifications.InappNotifcationCommandType UPDATE = null;
    private java.lang.String command;

    private static /* synthetic */ com.apple.android.music.model.notifications.InappNotifcationCommandType[] $values() {
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE
            com.apple.android.music.model.notifications.InappNotifcationCommandType r2 = com.apple.android.music.model.notifications.InappNotifcationCommandType.RESTORE
            com.apple.android.music.model.notifications.InappNotifcationCommandType r3 = com.apple.android.music.model.notifications.InappNotifcationCommandType.UPDATE
            com.apple.android.music.model.notifications.InappNotifcationCommandType r4 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE_ALL
            com.apple.android.music.model.notifications.InappNotifcationCommandType[] r0 = new com.apple.android.music.model.notifications.InappNotifcationCommandType[]{r0, r1, r2, r3, r4}
            return r0
    }

    static {
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = new com.apple.android.music.model.notifications.InappNotifcationCommandType
            java.lang.String r1 = "ADD"
            r2 = 0
            r0.<init>(r1, r2, r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD = r0
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = new com.apple.android.music.model.notifications.InappNotifcationCommandType
            java.lang.String r1 = "REMOVE"
            r2 = 1
            r0.<init>(r1, r2, r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE = r0
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = new com.apple.android.music.model.notifications.InappNotifcationCommandType
            java.lang.String r1 = "RESTORE"
            r2 = 2
            r0.<init>(r1, r2, r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType.RESTORE = r0
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = new com.apple.android.music.model.notifications.InappNotifcationCommandType
            java.lang.String r1 = "UPDATE"
            r2 = 3
            r0.<init>(r1, r2, r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType.UPDATE = r0
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = new com.apple.android.music.model.notifications.InappNotifcationCommandType
            java.lang.String r1 = "REMOVE_ALL"
            r2 = 4
            r0.<init>(r1, r2, r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE_ALL = r0
            com.apple.android.music.model.notifications.InappNotifcationCommandType[] r0 = $values()
            com.apple.android.music.model.notifications.InappNotifcationCommandType.$VALUES = r0
            return
    }

    private InappNotifcationCommandType(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.command = r3
            return
    }

    public static com.apple.android.music.model.notifications.InappNotifcationCommandType getEnum(java.lang.String r5) {
            com.apple.android.music.model.notifications.InappNotifcationCommandType[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            java.lang.String r4 = r3.command
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L13
            return r3
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            r5 = 0
            return r5
    }

    public static com.apple.android.music.model.notifications.InappNotifcationCommandType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.notifications.InappNotifcationCommandType> r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = (com.apple.android.music.model.notifications.InappNotifcationCommandType) r1
            return r1
    }

    public static com.apple.android.music.model.notifications.InappNotifcationCommandType[] values() {
            com.apple.android.music.model.notifications.InappNotifcationCommandType[] r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.notifications.InappNotifcationCommandType[] r0 = (com.apple.android.music.model.notifications.InappNotifcationCommandType[]) r0
            return r0
    }

    public java.lang.String getCommand() {
            r0 = this;
            java.lang.String r0 = r0.command
            return r0
    }
}
