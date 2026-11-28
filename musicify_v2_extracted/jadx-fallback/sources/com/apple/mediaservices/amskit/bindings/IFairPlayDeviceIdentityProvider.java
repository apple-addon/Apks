package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IFairPlayDeviceIdentityProvider extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum FairPlayDeviceIdentityType extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType basic = null;
        public static final com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType full = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[] $values() {
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.basic
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r1 = com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.full
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = new com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = new com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType
                java.lang.String r1 = "basic"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.basic = r0
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = new com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType
                java.lang.String r1 = "full"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.full = r0
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.$VALUES = r0
                return
        }

        private FairPlayDeviceIdentityType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private FairPlayDeviceIdentityType(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType> r0 = com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r1 = (com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[] values() {
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = (com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType[] r0 = values()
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
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IFairPlayDeviceIdentityProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIFairPlayDeviceIdentityProvider makeDefault(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);
}
