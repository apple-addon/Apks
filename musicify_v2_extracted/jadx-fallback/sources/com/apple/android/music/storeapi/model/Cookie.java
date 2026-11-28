package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010+\u001a\u00020\u000bH\u0016J\u0006\u0010,\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/apple/android/music/storeapi/model/Cookie;", "", "<init>", "()V", "discard", "", "getDiscard", "()Z", "setDiscard", "(Z)V", "domain", "", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "expiration", "", "getExpiration", "()J", "setExpiration", "(J)V", "name", "getName", "setName", "path", "getPath", "setPath", "secure", "getSecure", "setSecure", "userDsid", "getUserDsid", "setUserDsid", "value", "getValue", "setValue", "version", "", "getVersion", "()I", "setVersion", "(I)V", "toString", "expired", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Cookie {
    public static final com.apple.android.music.storeapi.model.Cookie.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private boolean discard;
    private java.lang.String domain;
    private long expiration;
    private java.lang.String name;
    private java.lang.String path;
    private boolean secure;
    private long userDsid;
    private java.lang.String value;
    private int version;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/storeapi/model/Cookie$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "normalizeDomain", "domain", "fromCookieHeaderValue", "", "Lcom/apple/android/music/storeapi/model/Cookie;", "cookieString", "dsid", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.util.List<com.apple.android.music.storeapi.model.Cookie> fromCookieHeaderValue(java.lang.String r10, long r11) {
                r9 = this;
                java.lang.String r0 = "cookieString"
                kotlin.jvm.internal.l.g(r10, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List r10 = java.net.HttpCookie.parse(r10)
                java.util.Iterator r10 = r10.iterator()
            L12:
                boolean r1 = r10.hasNext()
                if (r1 == 0) goto La1
                java.lang.Object r1 = r10.next()
                java.net.HttpCookie r1 = (java.net.HttpCookie) r1
                com.apple.android.music.storeapi.model.Cookie r2 = new com.apple.android.music.storeapi.model.Cookie
                r2.<init>()
                boolean r3 = r1.getDiscard()
                r2.setDiscard(r3)
                java.lang.String r3 = r1.getDomain()
                java.lang.String r3 = r9.normalizeDomain(r3)
                r2.setDomain(r3)
                long r3 = r1.getMaxAge()
                r5 = -1
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 <= 0) goto L4f
                long r3 = r1.getMaxAge()
                long r5 = java.lang.System.currentTimeMillis()
                r7 = 1000(0x3e8, float:1.401E-42)
                long r7 = (long) r7
                long r5 = r5 / r7
                long r5 = r5 + r3
                r2.setExpiration(r5)
            L4f:
                java.lang.String r3 = r1.getName()
                r2.setName(r3)
                java.lang.String r3 = r1.getPath()
                if (r3 != 0) goto L5e
                java.lang.String r3 = ""
            L5e:
                r2.setPath(r3)
                boolean r3 = r1.getSecure()
                r2.setSecure(r3)
                r2.setUserDsid(r11)
                java.lang.String r3 = r1.getValue()
                r2.setValue(r3)
                int r1 = r1.getVersion()
                r2.setVersion(r1)
                java.lang.String r1 = r2.getDomain()
                int r1 = r1.length()
                if (r1 != 0) goto L84
                goto L8e
            L84:
                java.lang.String r1 = r2.getName()
                int r1 = r1.length()
                if (r1 != 0) goto L9c
            L8e:
                com.apple.android.music.storeapi.model.Cookie.access$getTAG$cp()
                r2.getDomain()
                r2.getName()
                r2.toString()
                goto L12
            L9c:
                r0.add(r2)
                goto L12
            La1:
                return r0
        }

        public final java.lang.String normalizeDomain(java.lang.String r1) {
                r0 = this;
                if (r1 == 0) goto L14
                java.lang.String r0 = "."
                java.lang.String r0 = Gj.A.V(r1, r0)
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r0 = r0.toLowerCase(r1)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
            L14:
                java.lang.String r0 = ""
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.Cookie$Companion r0 = new com.apple.android.music.storeapi.model.Cookie$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.Cookie.Companion = r0
            com.apple.android.music.storeapi.model.Cookie$Companion$TAG$1 r0 = com.apple.android.music.storeapi.model.Cookie$Companion$TAG$1.INSTANCE
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.storeapi.model.Cookie.TAG = r0
            return
    }

    public Cookie() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = ""
            r3.domain = r0
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.expiration = r1
            r3.name = r0
            r3.path = r0
            r3.value = r0
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.model.Cookie.TAG
            return r0
    }

    public final boolean expired() {
            r4 = this;
            long r0 = r4.expiration
            int r4 = Hj.a.f6551d
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            long r2 = r4.getTime()
            Hj.c r4 = Hj.c.MILLISECONDS
            long r2 = Gj.C1149a.v(r2, r4)
            Hj.c r4 = Hj.c.SECONDS
            long r2 = Hj.a.t(r2, r4)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L1f
            r4 = 1
            return r4
        L1f:
            r4 = 0
            return r4
    }

    public final boolean getDiscard() {
            r0 = this;
            boolean r0 = r0.discard
            return r0
    }

    public final java.lang.String getDomain() {
            r0 = this;
            java.lang.String r0 = r0.domain
            return r0
    }

    public final long getExpiration() {
            r2 = this;
            long r0 = r2.expiration
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final boolean getSecure() {
            r0 = this;
            boolean r0 = r0.secure
            return r0
    }

    public final long getUserDsid() {
            r2 = this;
            long r0 = r2.userDsid
            return r0
    }

    public final java.lang.String getValue() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }

    public final int getVersion() {
            r0 = this;
            int r0 = r0.version
            return r0
    }

    public final void setDiscard(boolean r1) {
            r0 = this;
            r0.discard = r1
            return
    }

    public final void setDomain(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.domain = r2
            return
    }

    public final void setExpiration(long r1) {
            r0 = this;
            r0.expiration = r1
            return
    }

    public final void setName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.name = r2
            return
    }

    public final void setPath(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.path = r2
            return
    }

    public final void setSecure(boolean r1) {
            r0 = this;
            r0.secure = r1
            return
    }

    public final void setUserDsid(long r1) {
            r0 = this;
            r0.userDsid = r1
            return
    }

    public final void setValue(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.value = r2
            return
    }

    public final void setVersion(int r1) {
            r0 = this;
            r0.version = r1
            return
    }

    public java.lang.String toString() {
            r12 = this;
            boolean r0 = r12.discard
            java.lang.String r1 = r12.domain
            long r2 = r12.expiration
            boolean r4 = r12.expired()
            java.lang.String r5 = r12.name
            java.lang.String r6 = r12.path
            boolean r7 = r12.secure
            long r8 = r12.userDsid
            java.lang.String r10 = r12.value
            int r12 = r12.version
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r0)
            java.lang.String r0 = " "
            r11.append(r0)
            r11.append(r1)
            r11.append(r0)
            r11.append(r2)
            r11.append(r0)
            r11.append(r4)
            G4.A.c(r11, r0, r5, r0, r6)
            r11.append(r0)
            r11.append(r7)
            r11.append(r0)
            r11.append(r8)
            r11.append(r0)
            r11.append(r10)
            java.lang.String r12 = C3.c0.a(r12, r0, r11)
            return r12
    }
}
