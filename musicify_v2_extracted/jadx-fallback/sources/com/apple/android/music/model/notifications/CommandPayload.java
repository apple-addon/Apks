package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CommandPayload {
    private int currentUsage;
    private int maxUsage;
    private com.apple.android.music.model.notifications.CommandPayload.InAppMessageType messageType;
    private long notAfter;
    private long notBefore;
    private com.apple.android.music.model.notifications.TemplateParameters parameters;
    private int priority;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum InAppMessageType extends java.lang.Enum<com.apple.android.music.model.notifications.CommandPayload.InAppMessageType> {
        private static final /* synthetic */ com.apple.android.music.model.notifications.CommandPayload.InAppMessageType[] $VALUES = null;
        public static final com.apple.android.music.model.notifications.CommandPayload.InAppMessageType Carousel = null;
        public static final com.apple.android.music.model.notifications.CommandPayload.InAppMessageType PRIORITY = null;
        private final java.lang.String messageType;

        private static /* synthetic */ com.apple.android.music.model.notifications.CommandPayload.InAppMessageType[] $values() {
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.Carousel
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r1 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.PRIORITY
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType[] r0 = new com.apple.android.music.model.notifications.CommandPayload.InAppMessageType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = new com.apple.android.music.model.notifications.CommandPayload$InAppMessageType
                r1 = 0
                java.lang.String r2 = "CAROUSEL"
                java.lang.String r3 = "Carousel"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.Carousel = r0
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = new com.apple.android.music.model.notifications.CommandPayload$InAppMessageType
                java.lang.String r1 = "PRIORITY"
                r2 = 1
                r0.<init>(r1, r2, r1)
                com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.PRIORITY = r0
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType[] r0 = $values()
                com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.$VALUES = r0
                return
        }

        private InAppMessageType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.messageType = r3
                return
        }

        public static com.apple.android.music.model.notifications.CommandPayload.InAppMessageType getEnum(java.lang.String r5) {
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L16
                r3 = r0[r2]
                java.lang.String r4 = r3.messageType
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

        public static com.apple.android.music.model.notifications.CommandPayload.InAppMessageType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.notifications.CommandPayload$InAppMessageType> r0 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r1 = (com.apple.android.music.model.notifications.CommandPayload.InAppMessageType) r1
                return r1
        }

        public static com.apple.android.music.model.notifications.CommandPayload.InAppMessageType[] values() {
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType[] r0 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.notifications.CommandPayload$InAppMessageType[] r0 = (com.apple.android.music.model.notifications.CommandPayload.InAppMessageType[]) r0
                return r0
        }

        public java.lang.String getMessageType() {
                r0 = this;
                java.lang.String r0 = r0.messageType
                return r0
        }
    }

    public CommandPayload() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.priority = r0
            return
    }

    public int getCurrentUsage() {
            r0 = this;
            int r0 = r0.currentUsage
            return r0
    }

    public int getMaxUsage() {
            r0 = this;
            int r0 = r0.maxUsage
            return r0
    }

    public com.apple.android.music.model.notifications.CommandPayload.InAppMessageType getMessageType() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = r0.messageType
            return r0
    }

    public long getNotAfter() {
            r2 = this;
            long r0 = r2.notAfter
            return r0
    }

    public long getNotBefore() {
            r2 = this;
            long r0 = r2.notBefore
            return r0
    }

    public com.apple.android.music.model.notifications.TemplateParameters getParameters() {
            r0 = this;
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.parameters
            return r0
    }

    public int getPriority() {
            r0 = this;
            int r0 = r0.priority
            return r0
    }

    public void incrementViewCount() {
            r1 = this;
            int r0 = r1.currentUsage
            int r0 = r0 + 1
            r1.currentUsage = r0
            return
    }

    public void setCurrentUsage(int r1) {
            r0 = this;
            r0.currentUsage = r1
            return
    }

    public void setMaxUsage(int r1) {
            r0 = this;
            r0.maxUsage = r1
            return
    }

    public void setMessageType(com.apple.android.music.model.notifications.CommandPayload.InAppMessageType r1) {
            r0 = this;
            r0.messageType = r1
            return
    }

    public void setNotAfter(long r1) {
            r0 = this;
            r0.notAfter = r1
            return
    }

    public void setNotBefore(long r1) {
            r0 = this;
            r0.notBefore = r1
            return
    }

    public void setParameterString(java.lang.String r3) {
            r2 = this;
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.Class<com.apple.android.music.model.notifications.TemplateParameters> r1 = com.apple.android.music.model.notifications.TemplateParameters.class
            java.lang.Object r3 = r0.fromJson(r3, r1)
            com.apple.android.music.model.notifications.TemplateParameters r3 = (com.apple.android.music.model.notifications.TemplateParameters) r3
            r2.parameters = r3
            return
    }

    public void setParameters(com.apple.android.music.model.notifications.TemplateParameters r1) {
            r0 = this;
            r0.parameters = r1
            return
    }

    public void setPriority(int r1) {
            r0 = this;
            r0.priority = r1
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CommandPayload{messageType="
            r0.<init>(r1)
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r1 = r3.messageType
            r0.append(r1)
            java.lang.String r1 = ", priority="
            r0.append(r1)
            int r1 = r3.priority
            r0.append(r1)
            java.lang.String r1 = ", notBefore="
            r0.append(r1)
            long r1 = r3.notBefore
            r0.append(r1)
            java.lang.String r1 = ", notAfter="
            r0.append(r1)
            long r1 = r3.notAfter
            r0.append(r1)
            java.lang.String r1 = ", maxUsage="
            r0.append(r1)
            int r1 = r3.maxUsage
            r0.append(r1)
            java.lang.String r1 = ", currentUsage="
            r0.append(r1)
            int r1 = r3.currentUsage
            r0.append(r1)
            java.lang.String r1 = ", parameters="
            r0.append(r1)
            com.apple.android.music.model.notifications.TemplateParameters r3 = r3.parameters
            r0.append(r3)
            r3 = 125(0x7d, float:1.75E-43)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
