package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AccountChangedMetadata extends org.bytedeco.javacpp.Pointer {
    public static final int added = 0;
    public static final int modified = 1;
    public static final int removed = 2;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AccountChangedMetadata() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public AccountChangedMetadata(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public AccountChangedMetadata(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.AccountChangedMetadata getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r0 = new com.apple.mediaservices.amskit.bindings.AccountChangedMetadata
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r1 = (com.apple.mediaservices.amskit.bindings.AccountChangedMetadata) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r0 = r0.getPointer(r1)
            return r0
    }

    public native com.apple.mediaservices.amskit.bindings.AccountChangedMetadata identity(com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl identity();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.AccountChangedMetadata position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r0 = (com.apple.mediaservices.amskit.bindings.AccountChangedMetadata) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r0 = r0.position(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountChangedMetadata::Type"})
    public native int type();

    public native com.apple.mediaservices.amskit.bindings.AccountChangedMetadata type(int r1);
}
