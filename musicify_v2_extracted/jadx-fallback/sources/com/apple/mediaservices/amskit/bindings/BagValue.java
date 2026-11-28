package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class BagValue extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<AMSCore::URL>"})
    public static class BagValueItemAMSURL extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemAMSURL() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAMSURL isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.AMSURL item();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAMSURL item(com.apple.mediaservices.amskit.bindings.AMSURL r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<AMSCore::Any>"})
    public static class BagValueItemAnyImpl extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemAnyImpl() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAnyImpl isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAnyImpl item(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.datastorage.AMSAnyImpl item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<AMSCore::AnyMap>"})
    public static class BagValueItemAnyMap extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemAnyMap() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAnyMap isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAnyMap item(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<AMSCore::AnyVector>"})
    public static class BagValueItemAnyVector extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemAnyVector() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAnyVector isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemAnyVector item(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<bool>"})
    public static class BagValueItemBool extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemBool() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemBool isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemBool item(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<double>"})
    public static class BagValueItemDouble extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemDouble() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemDouble isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        public native double item();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemDouble item(double r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<std::int64_t>"})
    public static class BagValueItemInt extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemInt() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemInt isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        @org.bytedeco.javacpp.annotation.Cast({"std::int64_t"})
        public native long item();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemInt item(long r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Item<std::string>"})
    public static class BagValueItemString extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public BagValueItemString() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemString isDefault(boolean r1);

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isDefault();

        public native com.apple.mediaservices.amskit.bindings.BagValue.BagValueItemString item(org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer item();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public BagValue() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemBoolTask getBoolValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemDoubleTask getDoubleValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemIntTask getIntValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemAnyMapTask getMapValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemStringTask getStringValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemAMSURLTask getURLValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemAnyImplTask getValue();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask getValueAndUnwrap();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValueItemAnyVectorTask getVectorValue();
}
