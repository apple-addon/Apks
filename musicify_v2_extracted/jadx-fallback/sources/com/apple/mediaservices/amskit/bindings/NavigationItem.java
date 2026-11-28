package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class NavigationItem extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum BackgroundStyle extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle _default = null;
        public static final com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle transparent = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle[] $values() {
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle r0 = com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle._default
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle r1 = com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle.transparent
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle[] r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle
                java.lang.String r1 = "_default"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle._default = r0
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle
                java.lang.String r1 = "transparent"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle.transparent = r0
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle.$VALUES = r0
                return
        }

        private BackgroundStyle(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private BackgroundStyle(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle> r0 = com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle r1 = (com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle[] values() {
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle[] r0 = com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle[] r0 = (com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.NavigationItem$BackgroundStyle r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum LargeTitleDisplayMode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode always = null;
        public static final com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode automatic = null;
        public static final com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode never = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode[] $values() {
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r0 = com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.automatic
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r1 = com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.always
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r2 = com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.never
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode[] r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode
                java.lang.String r1 = "automatic"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.automatic = r0
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode
                java.lang.String r1 = "always"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.always = r0
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r0 = new com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode
                java.lang.String r1 = "never"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.never = r0
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.$VALUES = r0
                return
        }

        private LargeTitleDisplayMode(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private LargeTitleDisplayMode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode> r0 = com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r1 = (com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode[] values() {
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode[] r0 = com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode[] r0 = (com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.NavigationItem$LargeTitleDisplayMode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public NavigationItem(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.NavigationItem make();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ViewAction getBackAction();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItem getBackBarButtonItem();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::NavigationItem::BackgroundStyle"})
    public native byte getBackgroundStyle();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.ViewAction getDismissAction();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getHidesBackButton();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::NavigationItem::LargeTitleDisplayMode"})
    public native byte getLargeTitleDisplayMode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector getLeftBarButtonItems();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector getRightBarButtonItems();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getTitle();

    public native void setBackAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ViewAction r1);

    public native void setBackBarButtonItem(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBarButtonItem r1);

    public native void setBackgroundStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::NavigationItem::BackgroundStyle"}) byte r1);

    public native void setDismissHandler(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ViewAction r1);

    public native void setHidesBackButton(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setLargeTitleDisplayMode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::NavigationItem::LargeTitleDisplayMode"}) byte r1);

    public native void setLeftBarButtonItems(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1);

    public native void setRightBarButtonItems(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1);

    public native void setTitle(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    public native void setTitle(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);
}
