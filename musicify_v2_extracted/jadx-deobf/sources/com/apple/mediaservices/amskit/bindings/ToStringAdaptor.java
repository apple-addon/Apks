package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {})
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0087 J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0087 ¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toString", "", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogResult;", "toStringAuthenticateRequestType", "type", "", "result", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "field", "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ToStringAdaptor extends Pointer {
    public static final ToStringAdaptor INSTANCE = new ToStringAdaptor();

    private ToStringAdaptor() {
    }

    @Name({"toString"})
    @Namespace("::AMSCore")
    @StdString
    public static final native String toString(@ByRef @Const DialogResult request);

    @Name({"toString"})
    @Namespace("::AMSCore")
    @StdString
    public static final native String toString(@ByRef @Const DialogTextField field);

    @Name({"toString"})
    @Namespace("::AMSCore")
    @StdString
    public static final native String toString(@ByRef @Const HTTPResponse result);

    @Name({"toString"})
    @Namespace("::AMSCore")
    @StdString
    public static final native String toStringAuthenticateRequestType(@ByRef @Cast({"const AMSCore::AuthenticateRequest::Type&"}) @Const byte type);
}
