package com.apple.mediaservices.amskit.accounts;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p179I8.C2316a;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016¨\u0006%"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/Cookie;", "", "name", "", "value", "domain", "path", "expirationTimePoint", "", "isSecureOnly", "", "isSessionOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZ)V", "getName", "()Ljava/lang/String;", "getValue", "getDomain", "getPath", "getExpirationTimePoint", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZ)Lcom/apple/mediaservices/amskit/accounts/Cookie;", "equals", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class Cookie {
    private final String domain;
    private final Long expirationTimePoint;
    private final boolean isSecureOnly;
    private final boolean isSessionOnly;
    private final String name;
    private final String path;
    private final String value;

    public Cookie(String name, String value, String domain, String path, Long l, boolean z10, boolean z11) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(value, "value");
        C19981l.m26525g(domain, "domain");
        C19981l.m26525g(path, "path");
        this.name = name;
        this.value = value;
        this.domain = domain;
        this.path = path;
        this.expirationTimePoint = l;
        this.isSecureOnly = z10;
        this.isSessionOnly = z11;
    }

    public static /* synthetic */ Cookie copy$default(Cookie cookie, String str, String str2, String str3, String str4, Long l, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cookie.name;
        }
        if ((i10 & 2) != 0) {
            str2 = cookie.value;
        }
        if ((i10 & 4) != 0) {
            str3 = cookie.domain;
        }
        if ((i10 & 8) != 0) {
            str4 = cookie.path;
        }
        if ((i10 & 16) != 0) {
            l = cookie.expirationTimePoint;
        }
        if ((i10 & 32) != 0) {
            z10 = cookie.isSecureOnly;
        }
        if ((i10 & 64) != 0) {
            z11 = cookie.isSessionOnly;
        }
        boolean z12 = z10;
        boolean z13 = z11;
        Long l10 = l;
        String str5 = str3;
        return cookie.copy(str, str2, str5, str4, l10, z12, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getExpirationTimePoint() {
        return this.expirationTimePoint;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsSecureOnly() {
        return this.isSecureOnly;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSessionOnly() {
        return this.isSessionOnly;
    }

    public final Cookie copy(String name, String value, String domain, String path, Long expirationTimePoint, boolean isSecureOnly, boolean isSessionOnly) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(value, "value");
        C19981l.m26525g(domain, "domain");
        C19981l.m26525g(path, "path");
        return new Cookie(name, value, domain, path, expirationTimePoint, isSecureOnly, isSessionOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) other;
        return C19981l.m26521c(this.name, cookie.name) && C19981l.m26521c(this.value, cookie.value) && C19981l.m26521c(this.domain, cookie.domain) && C19981l.m26521c(this.path, cookie.path) && C19981l.m26521c(this.expirationTimePoint, cookie.expirationTimePoint) && this.isSecureOnly == cookie.isSecureOnly && this.isSessionOnly == cookie.isSessionOnly;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final Long getExpirationTimePoint() {
        return this.expirationTimePoint;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iM3853a = C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.name.hashCode() * 31, 31, this.value), 31, this.domain), 31, this.path);
        Long l = this.expirationTimePoint;
        return Boolean.hashCode(this.isSessionOnly) + C1364j.m2296b((iM3853a + (l == null ? 0 : l.hashCode())) * 31, 31, this.isSecureOnly);
    }

    public final boolean isSecureOnly() {
        return this.isSecureOnly;
    }

    public final boolean isSessionOnly() {
        return this.isSessionOnly;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Cookie(name=");
        sb2.append(this.name);
        sb2.append(", value=");
        sb2.append(this.value);
        sb2.append(", domain=");
        sb2.append(this.domain);
        sb2.append(", path=");
        sb2.append(this.path);
        sb2.append(", expirationTimePoint=");
        sb2.append(this.expirationTimePoint);
        sb2.append(", isSecureOnly=");
        sb2.append(this.isSecureOnly);
        sb2.append(", isSessionOnly=");
        return C2316a.m3648a(sb2, this.isSessionOnly, ')');
    }
}
