package com.apple.mediaservices.amsuikit.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;", "", "mimeType", "", "encoding", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMimeType", "()Ljava/lang/String;", "getEncoding", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class HTTPResourceType {
    public static final int $stable = 0;
    private final String encoding;
    private final String mimeType;

    public HTTPResourceType(String str, String str2) {
        this.mimeType = str;
        this.encoding = str2;
    }

    public static /* synthetic */ HTTPResourceType copy$default(HTTPResourceType hTTPResourceType, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hTTPResourceType.mimeType;
        }
        if ((i10 & 2) != 0) {
            str2 = hTTPResourceType.encoding;
        }
        return hTTPResourceType.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncoding() {
        return this.encoding;
    }

    public final HTTPResourceType copy(String mimeType, String encoding) {
        return new HTTPResourceType(mimeType, encoding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HTTPResourceType)) {
            return false;
        }
        HTTPResourceType hTTPResourceType = (HTTPResourceType) other;
        return C19981l.m26521c(this.mimeType, hTTPResourceType.mimeType) && C19981l.m26521c(this.encoding, hTTPResourceType.encoding);
    }

    public final String getEncoding() {
        return this.encoding;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public int hashCode() {
        String str = this.mimeType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.encoding;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HTTPResourceType(mimeType=");
        sb2.append(this.mimeType);
        sb2.append(", encoding=");
        return C1787a.m3020f(sb2, this.encoding, ')');
    }
}
