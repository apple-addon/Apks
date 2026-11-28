package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.AndroidWindowScene;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWindowScene;", "internal", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V", "getInternal", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "getSessionPersistentIdentifier", "", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WindowSceneAdaptor extends AndroidWindowScene {
    private final IWindowScene internal;

    public WindowSceneAdaptor(IWindowScene internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    public final IWindowScene getInternal() {
        return this.internal;
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWindowScene
    public AndroidViewUtils.Wrapper getJVMView() {
        return new AndroidViewUtils.Wrapper(this.internal);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWindowScene
    public String getSessionPersistentIdentifier() {
        return this.internal.getSessionPersistentIdentifier();
    }
}
