package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TemplateParameters {
    private java.lang.String actionType;
    private java.lang.String actionUrl;
    private java.lang.String artworkUrl;
    private java.lang.String bodyCopy;
    private java.lang.String buttonCopy;
    private java.lang.String compactText;
    private java.lang.String legalNoticeCopy;
    private com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle style;
    private java.lang.String text;
    private java.lang.String titleCopy;
    private java.lang.String type;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum DisplayStyle extends java.lang.Enum<com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle> {
        private static final /* synthetic */ com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle[] $VALUES = null;
        public static final com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle DEFAULT = null;
        public static final com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle WARNING = null;
        private final java.lang.String displayStyle;

        private static /* synthetic */ com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle[] $values() {
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r0 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.DEFAULT
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.WARNING
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle[] r0 = new com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r0 = new com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle
                java.lang.String r1 = "DEFAULT"
                r2 = 0
                r0.<init>(r1, r2, r1)
                com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.DEFAULT = r0
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r0 = new com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle
                java.lang.String r1 = "WARNING"
                r2 = 1
                r0.<init>(r1, r2, r1)
                com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.WARNING = r0
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle[] r0 = $values()
                com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.$VALUES = r0
                return
        }

        private DisplayStyle(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.displayStyle = r3
                return
        }

        public static com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle getEnum(java.lang.String r5) {
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L16
                r3 = r0[r2]
                java.lang.String r4 = r3.displayStyle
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

        public static com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle> r0 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = (com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle) r1
                return r1
        }

        public static com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle[] values() {
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle[] r0 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle[] r0 = (com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle[]) r0
                return r0
        }

        public java.lang.String getDisplayStyle() {
                r0 = this;
                java.lang.String r0 = r0.displayStyle
                return r0
        }
    }

    public TemplateParameters() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getActionType() {
            r0 = this;
            java.lang.String r0 = r0.actionType
            return r0
    }

    public java.lang.String getActionUrl() {
            r0 = this;
            java.lang.String r0 = r0.actionUrl
            return r0
    }

    public java.lang.String getCompactText() {
            r0 = this;
            java.lang.String r0 = r0.compactText
            return r0
    }

    public com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle getDisplayStyle() {
            r0 = this;
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r0 = r0.style
            return r0
    }

    public java.lang.String getText() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }

    public java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public void setActionType(java.lang.String r1) {
            r0 = this;
            r0.actionType = r1
            return
    }

    public void setActionUrl(java.lang.String r1) {
            r0 = this;
            r0.actionUrl = r1
            return
    }

    public void setCompactText(java.lang.String r1) {
            r0 = this;
            r0.compactText = r1
            return
    }

    public void setDisplayStyle(com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle r1) {
            r0 = this;
            r0.style = r1
            return
    }

    public void setText(java.lang.String r1) {
            r0 = this;
            r0.text = r1
            return
    }

    public void setType(java.lang.String r1) {
            r0 = this;
            r0.type = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TemplateParameters{, style="
            r0.<init>(r1)
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = r2.style
            r0.append(r1)
            java.lang.String r1 = ", type='"
            r0.append(r1)
            java.lang.String r1 = r2.type
            r0.append(r1)
            java.lang.String r1 = "', text='"
            r0.append(r1)
            java.lang.String r1 = r2.text
            r0.append(r1)
            java.lang.String r1 = "', compactText='"
            r0.append(r1)
            java.lang.String r2 = r2.compactText
            java.lang.String r1 = "'}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
