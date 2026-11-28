package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InAppSyncResponse extends com.apple.android.music.model.BaseResponse {

    @com.google.gson.annotations.Expose
    private com.apple.android.music.model.notifications.InAppSyncResponse.CommandList commandList;

    /* JADX INFO: compiled from: MusicApp */
    public final class CommandList {
        private java.util.List<com.apple.android.music.model.notifications.InappPayload> commands;
        final /* synthetic */ com.apple.android.music.model.notifications.InAppSyncResponse this$0;

        private CommandList(com.apple.android.music.model.notifications.InAppSyncResponse r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* bridge */ /* synthetic */ java.util.List a(com.apple.android.music.model.notifications.InAppSyncResponse.CommandList r0) {
                java.util.List<com.apple.android.music.model.notifications.InappPayload> r0 = r0.commands
                return r0
        }

        public java.util.List<com.apple.android.music.model.notifications.InappPayload> getCommands() {
                r0 = this;
                java.util.List<com.apple.android.music.model.notifications.InappPayload> r0 = r0.commands
                return r0
        }
    }

    public InAppSyncResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.notifications.InappPayload> getCommands() {
            r0 = this;
            com.apple.android.music.model.notifications.InAppSyncResponse$CommandList r0 = r0.commandList
            if (r0 == 0) goto L9
            java.util.List r0 = r0.getCommands()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InAppSyncResponse{commands="
            r0.<init>(r1)
            com.apple.android.music.model.notifications.InAppSyncResponse$CommandList r2 = r2.commandList
            java.util.List r2 = com.apple.android.music.model.notifications.InAppSyncResponse.CommandList.a(r2)
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
