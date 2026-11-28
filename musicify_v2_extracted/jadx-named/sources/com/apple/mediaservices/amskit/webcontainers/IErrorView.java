package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\bf\u0018\u00002\u00020\u0001R&\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\u000f\u001a\u00020\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u00020\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0015\u001a\u00020\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lkotlin/Function0;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "getButtonAction", "()Loi/a;", "setButtonAction", "(Loi/a;)V", "buttonAction", "", "getButtonTitle", "()Ljava/lang/String;", "setButtonTitle", "(Ljava/lang/String;)V", "buttonTitle", "getMessage", "setMessage", "message", "getTitle", "setTitle", "title", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IErrorView extends IView {
    InterfaceC21222a<Unit> getButtonAction();

    String getButtonTitle();

    String getMessage();

    String getTitle();

    void setButtonAction(InterfaceC21222a<Unit> interfaceC21222a);

    void setButtonTitle(String str);

    void setMessage(String str);

    void setTitle(String str);
}
