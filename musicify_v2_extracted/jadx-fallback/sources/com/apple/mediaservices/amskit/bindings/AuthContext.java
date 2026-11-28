package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AuthContext extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class CIP extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public CIP() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public CIP(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public CIP(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.AuthContext.CIP getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.AuthContext$CIP r0 = new com.apple.mediaservices.amskit.bindings.AuthContext$CIP
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.AuthContext$CIP r1 = (com.apple.mediaservices.amskit.bindings.AuthContext.CIP) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AuthContext$CIP r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.AuthContext.CIP position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.AuthContext$CIP r0 = (com.apple.mediaservices.amskit.bindings.AuthContext.CIP) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AuthContext$CIP r0 = r0.position(r1)
                return r0
        }

        public native com.apple.mediaservices.amskit.bindings.AuthContext.CIP token(java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
        public native java.lang.String token();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Opaque
    public static class Organic extends org.bytedeco.javacpp.Pointer {
        public Organic() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public Organic(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class PurchaseOrFreeTrial extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public PurchaseOrFreeTrial() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public PurchaseOrFreeTrial(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public PurchaseOrFreeTrial(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        public native com.apple.mediaservices.amskit.bindings.AuthContext.PurchaseOrFreeTrial code(java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
        public native java.lang.String code();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.AuthContext.PurchaseOrFreeTrial getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial r0 = new com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial r1 = (com.apple.mediaservices.amskit.bindings.AuthContext.PurchaseOrFreeTrial) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.AuthContext.PurchaseOrFreeTrial position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial r0 = (com.apple.mediaservices.amskit.bindings.AuthContext.PurchaseOrFreeTrial) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial r0 = r0.position(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AuthContext() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.AuthContext fromChannelLink(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.AuthContext fromChannelLink(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getAuthContextId();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl toAnyMap();
}
