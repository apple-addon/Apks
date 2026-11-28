package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class DialogAction extends org.bytedeco.javacpp.Pointer {
    public static final byte cancel = 0;
    public static final byte destructive = 1;
    public static final byte normal = 2;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.NoOffset
    public static class DeepLink extends org.bytedeco.javacpp.Pointer {
        public static final byte inferDestination = 1;
        public static final byte none = 0;

        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public DeepLink(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate(r2)
                return
        }

        public DeepLink(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::DeepLink::Behavior"}) byte r3) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate(r2, r3)
                return
        }

        public DeepLink(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);

        private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::DeepLink::Behavior"}) byte r2);

        @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::DeepLink::Behavior"})
        public native byte behavior();

        public native com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink behavior(byte r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean inferDestination();

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.AMSURL url();

        public native com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink url(com.apple.mediaservices.amskit.bindings.AMSURL r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public DialogAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::Style"}) byte r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public DialogAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::Style"}) byte r3, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public DialogAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public DialogAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::Style"}) byte r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::Style"}) byte r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.DeepLinkOptional getDeepLink();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getIdentifier();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogAction::Style"})
    public native byte getStyle();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getTargetId();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getTitle();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getUserInfo();

    public native void setDeepLink(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DeepLinkOptional r1);
}
