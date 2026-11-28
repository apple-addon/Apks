package com.apple.mediaservices.amskit.privacy;

import ai.C8549z;
import bi.C10056H;
import com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0016\u0012*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t0\b\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;", "", "", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "Lai/z;", "privacyIdentifierToVersion", "<init>", "(Ljava/util/Map;)V", "", "Lkotlin/Pair;", "pairs", "([Lkotlin/Pair;)V", "Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "toBinding$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "toBinding", "Ljava/util/Map;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacyProvider {
    private final Map<AcceptPrivacyTask.PrivacyIdentifier, C8549z> privacyIdentifierToVersion;

    public PrivacyProvider(Map<AcceptPrivacyTask.PrivacyIdentifier, C8549z> privacyIdentifierToVersion) {
        C19981l.m26525g(privacyIdentifierToVersion, "privacyIdentifierToVersion");
        this.privacyIdentifierToVersion = privacyIdentifierToVersion;
    }

    public final AndroidPrivacyProviderBindings toBinding$AMSKit_fullRelease() {
        Map<AcceptPrivacyTask.PrivacyIdentifier, C8549z> map = this.privacyIdentifierToVersion;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<AcceptPrivacyTask.PrivacyIdentifier, C8549z> entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey().getIdentifier(), entry.getValue()));
        }
        return new AndroidPrivacyProviderBindings(C10056H.m14330y(arrayList));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivacyProvider(Pair<? extends AcceptPrivacyTask.PrivacyIdentifier, C8549z>... pairs) {
        this((Map<AcceptPrivacyTask.PrivacyIdentifier, C8549z>) C10056H.m14324s((Pair[]) Arrays.copyOf(pairs, pairs.length)));
        C19981l.m26525g(pairs, "pairs");
    }
}
