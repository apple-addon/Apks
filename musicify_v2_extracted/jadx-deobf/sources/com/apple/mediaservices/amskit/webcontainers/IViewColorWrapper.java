package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidViewColor;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewColorWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewColor;", "internal", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "getInternal", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getRGBHexString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class IViewColorWrapper extends AndroidViewColor {
    private final IViewColor internal;

    public IViewColorWrapper(IViewColor internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final IViewColor getInternal() {
        return this.internal;
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidViewColor
    public AndroidViewUtils.Wrapper getJVMView() {
        return new AndroidViewUtils.Wrapper(this.internal);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewColor
    public String getRGBHexString() {
        return this.internal.getRgbHexString();
    }
}
