package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "swapTo", "", "view", "animation", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "setNavigationBar", "navigationBar", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface INavigationView extends IView {
    void setNavigationBar(INavigationBar navigationBar);

    void swapTo(IView view, ViewAnimation animation);
}
