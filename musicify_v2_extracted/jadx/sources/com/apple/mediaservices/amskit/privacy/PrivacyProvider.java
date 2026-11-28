package com.apple.mediaservices.amskit.privacy;

import com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.z;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0016\u0012*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t0\b\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;", "", "", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "Lai/z;", "privacyIdentifierToVersion", "<init>", "(Ljava/util/Map;)V", "", "Lkotlin/Pair;", "pairs", "([Lkotlin/Pair;)V", "Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "toBinding$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "toBinding", "Ljava/util/Map;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrivacyProvider {
    private final Map<AcceptPrivacyTask.PrivacyIdentifier, z> privacyIdentifierToVersion;

    public PrivacyProvider(Map<AcceptPrivacyTask.PrivacyIdentifier, z> privacyIdentifierToVersion) {
        l.g(privacyIdentifierToVersion, "privacyIdentifierToVersion");
        this.privacyIdentifierToVersion = privacyIdentifierToVersion;
    }

    public final AndroidPrivacyProviderBindings toBinding$AMSKit_fullRelease() {
        Map<AcceptPrivacyTask.PrivacyIdentifier, z> map = this.privacyIdentifierToVersion;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<AcceptPrivacyTask.PrivacyIdentifier, z> entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey().getIdentifier(), entry.getValue()));
        }
        return new AndroidPrivacyProviderBindings(H.y(arrayList));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivacyProvider(Pair<? extends AcceptPrivacyTask.PrivacyIdentifier, z>... pairs) {
        this((Map<AcceptPrivacyTask.PrivacyIdentifier, z>) H.s((Pair[]) Arrays.copyOf(pairs, pairs.length)));
        l.g(pairs, "pairs");
    }
}
