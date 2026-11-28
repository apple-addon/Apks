package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "bottomLink", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "getBottomLink", "()Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "setBottomLink", "(Lcom/apple/mediaservices/amskit/webcontainers/IButton;)V", "primaryLabel", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "getPrimaryLabel", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "setPrimaryLabel", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel;)V", "secondaryLabel", "getSecondaryLabel", "setSecondaryLabel", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IWebCameraReaderInfoView extends IView {
    IButton getBottomLink();

    ILabel getPrimaryLabel();

    ILabel getSecondaryLabel();

    void setBottomLink(IButton iButton);

    void setPrimaryLabel(ILabel iLabel);

    void setSecondaryLabel(ILabel iLabel);
}
