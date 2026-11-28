package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R&\u0010\u0012\u001a\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "iconUrl", "getTitle", "setTitle", "title", "Lkotlin/Function0;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "getAction", "()Loi/a;", "setAction", "(Loi/a;)V", "action", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IBarButtonItem extends IView {
    InterfaceC21222a<Unit> getAction();

    String getIconUrl();

    String getTitle();

    void setAction(InterfaceC21222a<Unit> interfaceC21222a);

    void setIconUrl(String str);

    void setTitle(String str);
}
