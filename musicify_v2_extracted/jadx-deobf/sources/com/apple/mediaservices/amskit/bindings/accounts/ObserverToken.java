package com.apple.mediaservices.amskit.bindings.accounts;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform
@Namespace("")
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "reset", "", "close", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"AMSCore::IAccountProvider::ObserverToken"})
public final class ObserverToken extends Pointer {
    @Override // org.bytedeco.javacpp.Pointer, java.lang.AutoCloseable
    public void close() {
        reset();
        super.close();
    }

    public final native void reset();
}
