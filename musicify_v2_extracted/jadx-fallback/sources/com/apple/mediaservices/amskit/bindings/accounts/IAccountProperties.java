package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0005H\u0087 J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0087 J\u0011\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0087 J\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH\u0087 J\u001d\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0012\u001a\u00020\u000bH\u0087 ¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "takeModifiedProperties", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "getValues", "setValues", "", "map", "getValue", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "key", "", "getStringValue", "getBoolValue", "", "setValue", "any", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IAccountProperties extends org.bytedeco.javacpp.Pointer {
    public IAccountProperties() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Optional
    public final native boolean getBoolValue(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public final native java.lang.String getStringValue(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.datastorage.AMSAnyImpl getValue(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getValues();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native void setValue(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native void setValues(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl takeModifiedProperties();
}
