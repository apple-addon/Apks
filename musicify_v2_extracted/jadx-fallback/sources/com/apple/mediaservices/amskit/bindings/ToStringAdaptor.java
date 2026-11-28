package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {})
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0087 J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0087 ¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toString", "", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogResult;", "toStringAuthenticateRequestType", "type", "", "result", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "field", "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToStringAdaptor extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.ToStringAdaptor INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.ToStringAdaptor r0 = new com.apple.mediaservices.amskit.bindings.ToStringAdaptor
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ToStringAdaptor.INSTANCE = r0
            return
    }

    private ToStringAdaptor() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"toString"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static final native java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.DialogResult r0);

    @org.bytedeco.javacpp.annotation.Name({"toString"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static final native java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.DialogTextField r0);

    @org.bytedeco.javacpp.annotation.Name({"toString"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static final native java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.HTTPResponse r0);

    @org.bytedeco.javacpp.annotation.Name({"toString"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static final native java.lang.String toStringAuthenticateRequestType(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::AuthenticateRequest::Type&"}) @org.bytedeco.javacpp.annotation.Const byte r0);
}
