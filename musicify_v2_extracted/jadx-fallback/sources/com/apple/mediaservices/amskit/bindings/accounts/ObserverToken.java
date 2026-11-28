package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform
@org.bytedeco.javacpp.annotation.Namespace("")
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "reset", "", "close", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"AMSCore::IAccountProvider::ObserverToken"})
public final class ObserverToken extends org.bytedeco.javacpp.Pointer {
    public ObserverToken() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // org.bytedeco.javacpp.Pointer, java.lang.AutoCloseable
    public void close() {
            r0 = this;
            r0.reset()
            super.close()
            return
    }

    public final native void reset();
}
