package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum InappNotifcationCommandType {
    ADD("ADD"),
    REMOVE("REMOVE"),
    RESTORE("RESTORE"),
    UPDATE("UPDATE"),
    REMOVE_ALL("REMOVE_ALL");

    private String command;

    InappNotifcationCommandType(String str) {
        this.command = str;
    }

    public static InappNotifcationCommandType getEnum(String str) {
        for (InappNotifcationCommandType inappNotifcationCommandType : values()) {
            if (inappNotifcationCommandType.command.equals(str)) {
                return inappNotifcationCommandType;
            }
        }
        return null;
    }

    public String getCommand() {
        return this.command;
    }
}
