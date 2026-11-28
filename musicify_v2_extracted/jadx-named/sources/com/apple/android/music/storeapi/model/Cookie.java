package com.apple.android.music.storeapi.model;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p047C3.C0517c0;
import p134G4.C1505A;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010+\u001a\u00020\u000bH\u0016J\u0006\u0010,\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/Cookie;", "", "<init>", "()V", "discard", "", "getDiscard", "()Z", "setDiscard", "(Z)V", "domain", "", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "expiration", "", "getExpiration", "()J", "setExpiration", "(J)V", "name", "getName", "setName", "path", "getPath", "setPath", "secure", "getSecure", "setSecure", "userDsid", "getUserDsid", "setUserDsid", "value", "getValue", "setValue", "version", "", "getVersion", "()I", "setVersion", "(I)V", "toString", "expired", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Cookie {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = new C19993x() { // from class: com.apple.android.music.storeapi.model.Cookie$Companion$TAG$1
        @Override // kotlin.jvm.internal.C19993x, vi.InterfaceC23825n
        public Object get(Object obj) {
            return obj.getClass();
        }
    }.getClass().getSimpleName();
    private boolean discard;
    private boolean secure;
    private long userDsid;
    private int version;
    private String domain = "";
    private long expiration = Long.MAX_VALUE;
    private String name = "";
    private String path = "";
    private String value = "";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/Cookie$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "normalizeDomain", "domain", "fromCookieHeaderValue", "", "Lcom/apple/android/music/storeapi/model/Cookie;", "cookieString", AccountProperties.DSID, "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final List<Cookie> fromCookieHeaderValue(String cookieString, long dsid) {
            C19981l.m26525g(cookieString, "cookieString");
            ArrayList arrayList = new ArrayList();
            for (HttpCookie httpCookie : HttpCookie.parse(cookieString)) {
                Cookie cookie = new Cookie();
                cookie.setDiscard(httpCookie.getDiscard());
                cookie.setDomain(normalizeDomain(httpCookie.getDomain()));
                if (httpCookie.getMaxAge() > -1) {
                    cookie.setExpiration((System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + httpCookie.getMaxAge());
                }
                cookie.setName(httpCookie.getName());
                String path = httpCookie.getPath();
                if (path == null) {
                    path = "";
                }
                cookie.setPath(path);
                cookie.setSecure(httpCookie.getSecure());
                cookie.setUserDsid(dsid);
                cookie.setValue(httpCookie.getValue());
                cookie.setVersion(httpCookie.getVersion());
                if (cookie.getDomain().length() == 0 || cookie.getName().length() == 0) {
                    String unused = Cookie.TAG;
                    cookie.getDomain();
                    cookie.getName();
                    cookie.toString();
                } else {
                    arrayList.add(cookie);
                }
            }
            return arrayList;
        }

        public final String normalizeDomain(String domain) {
            if (domain == null) {
                return "";
            }
            String lowerCase = C1708A.m2865V(domain, ".").toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }

        private Companion() {
        }
    }

    public final boolean expired() {
        long j10 = this.expiration;
        int i10 = C2035a.f6615d;
        return j10 < C2035a.m3379t(C1710a.m2908v(new Date().getTime(), EnumC2037c.MILLISECONDS), EnumC2037c.SECONDS);
    }

    public final boolean getDiscard() {
        return this.discard;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean getSecure() {
        return this.secure;
    }

    public final long getUserDsid() {
        return this.userDsid;
    }

    public final String getValue() {
        return this.value;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setDiscard(boolean z10) {
        this.discard = z10;
    }

    public final void setDomain(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.domain = str;
    }

    public final void setExpiration(long j10) {
        this.expiration = j10;
    }

    public final void setName(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.name = str;
    }

    public final void setPath(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.path = str;
    }

    public final void setSecure(boolean z10) {
        this.secure = z10;
    }

    public final void setUserDsid(long j10) {
        this.userDsid = j10;
    }

    public final void setValue(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.value = str;
    }

    public final void setVersion(int i10) {
        this.version = i10;
    }

    public String toString() {
        boolean z10 = this.discard;
        String str = this.domain;
        long j10 = this.expiration;
        boolean zExpired = expired();
        String str2 = this.name;
        String str3 = this.path;
        boolean z11 = this.secure;
        long j11 = this.userDsid;
        String str4 = this.value;
        int i10 = this.version;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10);
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(zExpired);
        C1505A.m2596c(sb2, " ", str2, " ", str3);
        sb2.append(" ");
        sb2.append(z11);
        sb2.append(" ");
        sb2.append(j11);
        sb2.append(" ");
        sb2.append(str4);
        return C0517c0.m955a(i10, " ", sb2);
    }
}
