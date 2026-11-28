package com.apple.mediaservices.amskit.channellinking;

import com.apple.mediaservices.amskit.bindings.ChannelLinkParams;
import com.apple.mediaservices.amskit.bindings.StringSet;
import com.apple.mediaservices.amskit.bindings.ToStringAdaptorChannelLink;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p128Fj.C1463l;
import p128Fj.C1471t;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B9\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0004\b\u0004\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;)V", "channelCustomerId", "", "linkParams", "productCode", "response", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "supplementaryFields", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/Set;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;", "getChannelCustomerId", "()Ljava/lang/String;", "getLinkParams", "getProductCode", "getResponse", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getSupplementaryFields", "()Ljava/util/Set;", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelLinkResult {
    private final com.apple.mediaservices.amskit.bindings.ChannelLinkResult internal;

    public ChannelLinkResult(com.apple.mediaservices.amskit.bindings.ChannelLinkResult internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final String getChannelCustomerId() {
        return this.internal.getChannelCustomerId();
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.ChannelLinkResult getInternal() {
        return this.internal;
    }

    public final String getLinkParams() {
        String string;
        BytePointer linkParamsString = this.internal.getLinkParams().getLinkParamsString();
        return (linkParamsString == null || (string = linkParamsString.getString()) == null) ? "" : string;
    }

    public final String getProductCode() {
        String string;
        BytePointer productCode = this.internal.getProductCode();
        return (productCode == null || (string = productCode.getString()) == null) ? "" : string;
    }

    public final AMSAnyMap getResponse() {
        return this.internal.getResponse().wrap();
    }

    public final Set<String> getSupplementaryFields() {
        return C1471t.m2522N(new C1463l(new ChannelLinkResult$supplementaryFields$it$1(this, null)));
    }

    public String toString() {
        return ToStringAdaptorChannelLink.toString(this.internal);
    }

    public ChannelLinkResult(String str, String linkParams, String productCode, AMSAnyMap response, Set<String> supplementaryFields) throws Exception {
        C19981l.m26525g(linkParams, "linkParams");
        C19981l.m26525g(productCode, "productCode");
        C19981l.m26525g(response, "response");
        C19981l.m26525g(supplementaryFields, "supplementaryFields");
        ChannelLinkParams orThrow = ChannelLinkParams.make(linkParams).toExpected().getOrThrow();
        AMSAnyMapImpl internal = response.getInternal();
        StringSet stringSet = new StringSet();
        Iterator<String> it = supplementaryFields.iterator();
        while (it.hasNext()) {
            BytePointer bytePointer = new BytePointer(it.next());
            try {
                stringSet.insert(bytePointer);
                Unit unit = Unit.f64582a;
                bytePointer.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(bytePointer, th2);
                    throw th3;
                }
            }
        }
        Unit unit2 = Unit.f64582a;
        this(new com.apple.mediaservices.amskit.bindings.ChannelLinkResult(str, orThrow, productCode, internal, stringSet));
    }
}
