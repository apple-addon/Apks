package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class BagValue extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<AMSCore::URL>"})
    public static class BagValueItemAMSURL extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemAMSURL isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        @ByRef
        public native AMSURL item();

        public native BagValueItemAMSURL item(AMSURL amsurl);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<AMSCore::Any>"})
    public static class BagValueItemAnyImpl extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemAnyImpl isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        public native BagValueItemAnyImpl item(AMSAnyImpl aMSAnyImpl);

        @ByRef
        public native AMSAnyImpl item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<AMSCore::AnyMap>"})
    public static class BagValueItemAnyMap extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemAnyMap isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        public native BagValueItemAnyMap item(AMSAnyMapImpl aMSAnyMapImpl);

        @ByRef
        public native AMSAnyMapImpl item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<AMSCore::AnyVector>"})
    public static class BagValueItemAnyVector extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemAnyVector isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        public native BagValueItemAnyVector item(AMSAnyVectorImpl aMSAnyVectorImpl);

        @ByRef
        public native AMSAnyVectorImpl item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<bool>"})
    public static class BagValueItemBool extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemBool isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        public native BagValueItemBool item(boolean z10);

        @Cast({"bool"})
        public native boolean item();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<double>"})
    public static class BagValueItemDouble extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemDouble isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        public native double item();

        public native BagValueItemDouble item(double d10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<std::int64_t>"})
    public static class BagValueItemInt extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemInt isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        @Cast({"std::int64_t"})
        public native long item();

        public native BagValueItemInt item(long j10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Item<std::string>"})
    public static class BagValueItemString extends Pointer {
        static {
            Loader.load();
        }

        public native BagValueItemString isDefault(boolean z10);

        @Cast({"bool"})
        public native boolean isDefault();

        public native BagValueItemString item(BytePointer bytePointer);

        @StdString
        public native BytePointer item();
    }

    static {
        Loader.load();
    }

    @ByVal
    public native BagValueItemBoolTask getBoolValue();

    @ByVal
    public native BagValueItemDoubleTask getDoubleValue();

    @ByVal
    public native BagValueItemIntTask getIntValue();

    @ByVal
    public native BagValueItemAnyMapTask getMapValue();

    @ByVal
    public native BagValueItemStringTask getStringValue();

    @ByVal
    public native BagValueItemAMSURLTask getURLValue();

    @ByVal
    public native BagValueItemAnyImplTask getValue();

    @ByVal
    public native AMSAnyImplTask getValueAndUnwrap();

    @ByVal
    public native BagValueItemAnyVectorTask getVectorValue();
}
