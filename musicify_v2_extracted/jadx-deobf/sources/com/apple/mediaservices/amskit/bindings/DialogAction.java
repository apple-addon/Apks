package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class DialogAction extends Pointer {
    public static final byte cancel = 0;
    public static final byte destructive = 1;
    public static final byte normal = 2;

    /* JADX INFO: compiled from: MusicApp */
    @NoOffset
    public static class DeepLink extends Pointer {
        public static final byte inferDestination = 1;
        public static final byte none = 0;

        static {
            Loader.load();
        }

        public DeepLink(Pointer pointer) {
            super(pointer);
        }

        private native void allocate(@ByVal AMSURL amsurl);

        private native void allocate(@ByVal AMSURL amsurl, @Cast({"AMSCore::DialogAction::DeepLink::Behavior"}) byte b10);

        @Cast({"AMSCore::DialogAction::DeepLink::Behavior"})
        public native byte behavior();

        public native DeepLink behavior(byte b10);

        @Cast({"bool"})
        public native boolean inferDestination();

        @ByRef
        public native AMSURL url();

        public native DeepLink url(AMSURL amsurl);

        public DeepLink(@ByVal AMSURL amsurl, @Cast({"AMSCore::DialogAction::DeepLink::Behavior"}) byte b10) {
            super((Pointer) null);
            allocate(amsurl, b10);
        }

        public DeepLink(@ByVal AMSURL amsurl) {
            super((Pointer) null);
            allocate(amsurl);
        }
    }

    static {
        Loader.load();
    }

    public DialogAction(@ByVal StringView stringView, @StdString BytePointer bytePointer) {
        super((Pointer) null);
        allocate(stringView, bytePointer);
    }

    private native void allocate(@ByVal StringView stringView, @Cast({"AMSCore::DialogAction::Style"}) byte b10, @StdString String str);

    private native void allocate(@ByVal StringView stringView, @Cast({"AMSCore::DialogAction::Style"}) byte b10, @StdString BytePointer bytePointer);

    private native void allocate(@ByVal StringView stringView, @StdString String str);

    private native void allocate(@ByVal StringView stringView, @StdString BytePointer bytePointer);

    @ByRef
    @Const
    public native DeepLinkOptional getDeepLink();

    @StdString
    public native BytePointer getIdentifier();

    @Cast({"AMSCore::DialogAction::Style"})
    public native byte getStyle();

    @StdString
    public native BytePointer getTargetId();

    @StdString
    public native BytePointer getTitle();

    @ByRef
    public native AMSAnyMapImpl getUserInfo();

    public native void setDeepLink(@ByVal DeepLinkOptional deepLinkOptional);

    public DialogAction(@ByVal StringView stringView, @StdString String str) {
        super((Pointer) null);
        allocate(stringView, str);
    }

    public DialogAction(@ByVal StringView stringView, @Cast({"AMSCore::DialogAction::Style"}) byte b10, @StdString BytePointer bytePointer) {
        super((Pointer) null);
        allocate(stringView, b10, bytePointer);
    }

    public DialogAction(@ByVal StringView stringView, @Cast({"AMSCore::DialogAction::Style"}) byte b10, @StdString String str) {
        super((Pointer) null);
        allocate(stringView, b10, str);
    }
}
