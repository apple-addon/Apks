package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "", "viewWillAppear", "", "animated", "", "viewDidAppear", "viewWillDisappear", "viewDidDisappear", "viewSafeAreaInsetsDidChange", "None", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IViewEvents {

    /* JADX INFO: renamed from: None, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.IViewEvents$None, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion implements IViewEvents {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    default void viewSafeAreaInsetsDidChange() {
    }

    default void viewDidAppear(boolean animated) {
    }

    default void viewDidDisappear(boolean animated) {
    }

    default void viewWillAppear(boolean animated) {
    }

    default void viewWillDisappear(boolean animated) {
    }
}
