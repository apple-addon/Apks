package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "", "viewWillAppear", "", "animated", "", "viewDidAppear", "viewWillDisappear", "viewDidDisappear", "viewSafeAreaInsetsDidChange", "None", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IViewEvents {
    public static final com.apple.mediaservices.amskit.webcontainers.IViewEvents.None None = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None implements com.apple.mediaservices.amskit.webcontainers.IViewEvents {
        static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IViewEvents.None $$INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r0 = new com.apple.mediaservices.amskit.webcontainers.IViewEvents$None
                r0.<init>()
                com.apple.mediaservices.amskit.webcontainers.IViewEvents.None.$$INSTANCE = r0
                return
        }

        private None() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r0 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None.$$INSTANCE
            com.apple.mediaservices.amskit.webcontainers.IViewEvents.None = r0
            return
    }

    default void viewDidAppear(boolean r1) {
            r0 = this;
            return
    }

    default void viewDidDisappear(boolean r1) {
            r0 = this;
            return
    }

    default void viewSafeAreaInsetsDidChange() {
            r0 = this;
            return
    }

    default void viewWillAppear(boolean r1) {
            r0 = this;
            return
    }

    default void viewWillDisappear(boolean r1) {
            r0 = this;
            return
    }
}
