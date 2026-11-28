package com.apple.mediaservices.amskit.bindings.privacy;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "", "", "Lai/z;", "contentVersion", "<init>", "(Ljava/util/Map;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "getBundle", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "Ljava/util/Map;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidPrivacyProviderBindings extends IPrivacyProviderBindings {
    private final Map<String, z> contentVersion;

    public AndroidPrivacyProviderBindings(Map<String, z> contentVersion) {
        l.g(contentVersion, "contentVersion");
        this.contentVersion = contentVersion;
    }

    @Override // com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings
    public IPrivacyBundle getBundle(String identifier) {
        l.g(identifier, "identifier");
        z zVar = this.contentVersion.get(identifier);
        if (zVar != null) {
            return new IPrivacyBundle(identifier, zVar.f29130a, null);
        }
        return null;
    }
}
