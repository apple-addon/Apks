package com.apple.mediaservices.amskit.bindings.privacy;

import ai.C8549z;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "", "", "Lai/z;", "contentVersion", "<init>", "(Ljava/util/Map;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "getBundle", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "Ljava/util/Map;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AndroidPrivacyProviderBindings extends IPrivacyProviderBindings {
    private final Map<String, C8549z> contentVersion;

    public AndroidPrivacyProviderBindings(Map<String, C8549z> contentVersion) {
        C19981l.m26525g(contentVersion, "contentVersion");
        this.contentVersion = contentVersion;
    }

    @Override // com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings
    public IPrivacyBundle getBundle(String identifier) {
        C19981l.m26525g(identifier, "identifier");
        C8549z c8549z = this.contentVersion.get(identifier);
        if (c8549z != null) {
            return new IPrivacyBundle(identifier, c8549z.f29544a, null);
        }
        return null;
    }
}
