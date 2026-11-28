package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWindowScene;", "internal", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V", "getInternal", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "getSessionPersistentIdentifier", "", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WindowSceneAdaptor extends com.apple.mediaservices.amskit.bindings.AndroidWindowScene {
    private final com.apple.mediaservices.amskit.webcontainers.IWindowScene internal;

    public WindowSceneAdaptor(com.apple.mediaservices.amskit.webcontainers.IWindowScene r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.webcontainers.IWindowScene getInternal() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWindowScene r0 = r0.internal
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWindowScene
    public com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper r0 = new com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper
            com.apple.mediaservices.amskit.webcontainers.IWindowScene r1 = r1.internal
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWindowScene
    public java.lang.String getSessionPersistentIdentifier() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWindowScene r0 = r0.internal
            java.lang.String r0 = r0.getSessionPersistentIdentifier()
            return r0
    }
}
