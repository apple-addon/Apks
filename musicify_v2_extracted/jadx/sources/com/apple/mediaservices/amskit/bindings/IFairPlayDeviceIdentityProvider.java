package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IFairPlayDeviceIdentityProvider extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public enum FairPlayDeviceIdentityType {
        basic((byte) 0),
        full((byte) 1);

        public final byte value;

        FairPlayDeviceIdentityType(byte b10) {
            this.value = b10;
        }

        public FairPlayDeviceIdentityType intern() {
            for (FairPlayDeviceIdentityType fairPlayDeviceIdentityType : values()) {
                if (fairPlayDeviceIdentityType.value == this.value) {
                    return fairPlayDeviceIdentityType;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        FairPlayDeviceIdentityType(FairPlayDeviceIdentityType fairPlayDeviceIdentityType) {
            this.value = fairPlayDeviceIdentityType.value;
        }
    }

    static {
        Loader.load();
    }

    @ByVal
    public static native ExpectedIFairPlayDeviceIdentityProvider makeDefault(@ByRef @Const Session session);
}
