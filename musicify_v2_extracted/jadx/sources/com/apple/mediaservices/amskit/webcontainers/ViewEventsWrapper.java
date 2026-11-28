package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidViewEvents;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "internal", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)V", "getInternal", "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;", "viewWillAppear", "", "animated", "", "viewDidAppear", "viewWillDisappear", "viewDidDisappear", "viewSafeAreaInsetsDidChange", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewEventsWrapper implements IViewEvents {
    private final AndroidViewEvents internal;

    public ViewEventsWrapper(AndroidViewEvents internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    public final AndroidViewEvents getInternal() {
        return this.internal;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewEvents
    public void viewDidAppear(boolean animated) {
        this.internal.viewDidAppear(animated);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewEvents
    public void viewDidDisappear(boolean animated) {
        this.internal.viewDidDisappear(animated);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewEvents
    public void viewSafeAreaInsetsDidChange() {
        this.internal.viewSafeAreaInsetsDidChange();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewEvents
    public void viewWillAppear(boolean animated) {
        this.internal.viewWillAppear(animated);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewEvents
    public void viewWillDisappear(boolean animated) {
        this.internal.viewWillDisappear(animated);
    }
}
