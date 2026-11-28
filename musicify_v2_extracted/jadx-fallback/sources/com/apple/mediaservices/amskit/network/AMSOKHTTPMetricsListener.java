package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0011J-\u0010&\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\u0011J\u001f\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b3\u0010-J\u001f\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u000fJ\u0017\u00105\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0011J\u0017\u00106\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0011J!\u00109\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0011R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;", "Ljk/p;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "getMetrics", "(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "Ljk/e;", "call", "Ljk/D;", "response", "", "cacheHit", "(Ljk/e;Ljk/D;)V", "cacheMiss", "(Ljk/e;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "Ljava/net/Proxy;", "proxy", "Ljk/z;", "protocol", "connectEnd", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V", "Ljava/io/IOException;", "ioe", "connectFailed", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V", "connectStart", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "callStart", "", "domainName", "", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Ljk/e;Ljava/lang/String;Ljava/util/List;)V", "dnsStart", "(Ljk/e;Ljava/lang/String;)V", "", "byteCount", "requestBodyEnd", "(Ljk/e;J)V", "Ljk/A;", "request", "requestHeadersEnd", "(Ljk/e;Ljk/A;)V", "requestHeadersStart", "responseBodyEnd", "responseHeadersEnd", "responseHeadersStart", "responseBodyStart", "Ljk/s;", "handshake", "secureConnectEnd", "(Ljk/e;Ljk/s;)V", "secureConnectStart", "_metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSOKHTTPMetricsListener extends jk.p {
    public static final com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion Companion = null;
    private final com.apple.mediaservices.amskit.network.HTTPMetrics _metrics;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;", "", "<init>", "()V", "LHj/a;", "now-UwyO8pc", "()J", "now", "Landroid/content/Context;", "context", "", "getCellId", "(Landroid/content/Context;)Ljava/lang/String;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        /* JADX INFO: renamed from: access$now-UwyO8pc, reason: not valid java name */
        public static final /* synthetic */ long m271access$nowUwyO8pc(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion r2) {
                long r0 = r2.m272nowUwyO8pc()
                return r0
        }

        private static final boolean getCellId$lambda$0(android.content.Context r1, java.lang.String r2) {
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                int r1 = r1.checkSelfPermission(r2)
                if (r1 != 0) goto Ld
                r1 = 1
                return r1
            Ld:
                r1 = 0
                return r1
        }

        /* JADX INFO: renamed from: now-UwyO8pc, reason: not valid java name */
        private final long m272nowUwyO8pc() {
                r2 = this;
                int r2 = Hj.a.f6551d
                long r0 = java.lang.System.currentTimeMillis()
                Hj.c r2 = Hj.c.MILLISECONDS
                long r0 = Gj.C1149a.v(r0, r2)
                return r0
        }

        @android.annotation.SuppressLint({"MissingPermission"})
        public final java.lang.String getCellId(android.content.Context r3) {
                r2 = this;
                java.lang.String r2 = "context"
                kotlin.jvm.internal.l.g(r3, r2)
                int r2 = android.os.Build.VERSION.SDK_INT
                r0 = 33
                java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
                if (r2 < r0) goto L1c
                boolean r2 = getCellId$lambda$0(r3, r1)
                if (r2 == 0) goto L9c
                java.lang.String r2 = "android.permission.READ_BASIC_PHONE_STATE"
                boolean r2 = getCellId$lambda$0(r3, r2)
                if (r2 == 0) goto L9c
                goto L2a
            L1c:
                boolean r2 = getCellId$lambda$0(r3, r1)
                if (r2 == 0) goto L9c
                java.lang.String r2 = "android.permission.READ_PHONE_STATE"
                boolean r2 = getCellId$lambda$0(r3, r2)
                if (r2 == 0) goto L9c
            L2a:
                java.lang.String r2 = "connectivity"
                java.lang.Object r2 = r3.getSystemService(r2)
                java.lang.String r0 = "null cannot be cast to non-null type android.net.ConnectivityManager"
                kotlin.jvm.internal.l.e(r2, r0)
                android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
                android.net.Network r0 = r2.getActiveNetwork()
                android.net.NetworkCapabilities r2 = r2.getNetworkCapabilities(r0)
                if (r2 == 0) goto L4b
                r0 = 1
                boolean r2 = r2.hasTransport(r0)
                if (r2 != r0) goto L4b
                java.lang.String r2 = "wifi"
                return r2
            L4b:
                java.lang.String r2 = "phone"
                java.lang.Object r2 = r3.getSystemService(r2)
                java.lang.String r3 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
                kotlin.jvm.internal.l.e(r2, r3)
                android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2
                int r2 = r2.getDataNetworkType()
                switch(r2) {
                    case 0: goto L99;
                    case 1: goto L96;
                    case 2: goto L93;
                    case 3: goto L90;
                    case 4: goto L8d;
                    case 5: goto L8a;
                    case 6: goto L87;
                    case 7: goto L84;
                    case 8: goto L81;
                    case 9: goto L7e;
                    case 10: goto L7b;
                    case 11: goto L78;
                    case 12: goto L75;
                    case 13: goto L72;
                    case 14: goto L6f;
                    case 15: goto L6c;
                    case 16: goto L69;
                    case 17: goto L66;
                    case 18: goto L63;
                    case 19: goto L5f;
                    case 20: goto L60;
                    default: goto L5f;
                }
            L5f:
                goto L9c
            L60:
                java.lang.String r2 = "cell_nr"
                return r2
            L63:
                java.lang.String r2 = "cell_iwlan"
                return r2
            L66:
                java.lang.String r2 = "cell_scdma"
                return r2
            L69:
                java.lang.String r2 = "cell_gsm"
                return r2
            L6c:
                java.lang.String r2 = "cell_hspap"
                return r2
            L6f:
                java.lang.String r2 = "cell_ehrpd"
                return r2
            L72:
                java.lang.String r2 = "cell_lte"
                return r2
            L75:
                java.lang.String r2 = "cell_b"
                return r2
            L78:
                java.lang.String r2 = "cell_iden"
                return r2
            L7b:
                java.lang.String r2 = "cell_hspa"
                return r2
            L7e:
                java.lang.String r2 = "cell_hsupa"
                return r2
            L81:
                java.lang.String r2 = "cell_hsdpa"
                return r2
            L84:
                java.lang.String r2 = "cell_1xrtt"
                return r2
            L87:
                java.lang.String r2 = "cell_a"
                return r2
            L8a:
                java.lang.String r2 = "cell_0"
                return r2
            L8d:
                java.lang.String r2 = "cell_cdma"
                return r2
            L90:
                java.lang.String r2 = "cell_umts"
                return r2
            L93:
                java.lang.String r2 = "cell_edge"
                return r2
            L96:
                java.lang.String r2 = "cell_gprs"
                return r2
            L99:
                java.lang.String r2 = "cell_unknown"
                return r2
            L9c:
                r2 = 0
                return r2
        }
    }

    static {
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r0 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion = r0
            return
    }

    public AMSOKHTTPMetricsListener() {
            r1 = this;
            r1.<init>()
            com.apple.mediaservices.amskit.network.HTTPMetrics r0 = new com.apple.mediaservices.amskit.network.HTTPMetrics
            r0.<init>()
            r1._metrics = r0
            return
    }

    @Override // jk.p
    public void cacheHit(jk.InterfaceC5166e r2, jk.D r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "response"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r1 = r1._metrics
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setResponseLoadedFromCache(r2)
            return
    }

    @Override // jk.p
    public void cacheMiss(jk.InterfaceC5166e r2) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r1 = r1._metrics
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.setResponseLoadedFromCache(r2)
            return
    }

    @Override // jk.p
    public void callStart(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r3)
            Hj.a r3 = new Hj.a
            r3.<init>(r0)
            r2.m296setFetchStartTimeBwNAW2A(r3)
            return
    }

    @Override // jk.p
    public void connectEnd(jk.InterfaceC5166e r3, java.net.InetSocketAddress r4, java.net.Proxy r5, jk.z r6) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "proxy"
            kotlin.jvm.internal.l.g(r5, r3)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r5 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r5)
            Hj.a r5 = new Hj.a
            r5.<init>(r0)
            r3.m292setConnectionEndTimeBwNAW2A(r5)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            java.net.InetAddress r4 = r4.getAddress()
            java.lang.String r4 = r4.toString()
            r3.setResolvedIPAddress(r4)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            if (r6 == 0) goto L35
            java.lang.String r3 = r6.toString()
            goto L36
        L35:
            r3 = 0
        L36:
            r2.setNetworkProtocolName(r3)
            return
    }

    @Override // jk.p
    public void connectFailed(jk.InterfaceC5166e r3, java.net.InetSocketAddress r4, java.net.Proxy r5, jk.z r6, java.io.IOException r7) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "proxy"
            kotlin.jvm.internal.l.g(r5, r3)
            java.lang.String r3 = "ioe"
            kotlin.jvm.internal.l.g(r7, r3)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r5 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r5)
            Hj.a r5 = new Hj.a
            r5.<init>(r0)
            r3.m292setConnectionEndTimeBwNAW2A(r5)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            java.net.InetAddress r4 = r4.getAddress()
            java.lang.String r4 = r4.toString()
            r3.setResolvedIPAddress(r4)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            if (r6 == 0) goto L3a
            java.lang.String r3 = r6.toString()
            goto L3b
        L3a:
            r3 = 0
        L3b:
            r2.setNetworkProtocolName(r3)
            return
    }

    @Override // jk.p
    public void connectStart(jk.InterfaceC5166e r2, java.net.InetSocketAddress r3, java.net.Proxy r4) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "proxy"
            kotlin.jvm.internal.l.g(r4, r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r1._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r3)
            Hj.a r0 = new Hj.a
            r0.<init>(r3)
            r2.m293setConnectionStartTimeBwNAW2A(r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r1 = r1._metrics
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.setConnectionReused(r2)
            return
    }

    @Override // jk.p
    public void dnsEnd(jk.InterfaceC5166e r3, java.lang.String r4, java.util.List<? extends java.net.InetAddress> r5) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "domainName"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "inetAddressList"
            kotlin.jvm.internal.l.g(r5, r3)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r4 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r4)
            Hj.a r4 = new Hj.a
            r4.<init>(r0)
            r3.m294setDomainLookupEndTimeBwNAW2A(r4)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r5, r4)
            r3.<init>(r4)
            java.util.Iterator r4 = r5.iterator()
        L30:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r5 = r4.next()
            java.net.InetAddress r5 = (java.net.InetAddress) r5
            java.lang.String r5 = r5.toString()
            r3.add(r5)
            goto L30
        L44:
            r4 = 0
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.Object[] r3 = r3.toArray(r4)
            java.lang.String[] r3 = (java.lang.String[]) r3
            r2.setFormattedDNSAddresses(r3)
            return
    }

    @Override // jk.p
    public void dnsStart(jk.InterfaceC5166e r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "domainName"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r4 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r4)
            Hj.a r4 = new Hj.a
            r4.<init>(r0)
            r3.m295setDomainLookupStartTimeBwNAW2A(r4)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.setConnectionReused(r3)
            return
    }

    public final com.apple.mediaservices.amskit.network.HTTPMetrics getMetrics(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r0 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            java.lang.String r3 = r1.getCellId(r3)
            r0.setCellularDataBearerTechnology(r3)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            return r2
    }

    @Override // jk.p
    public void requestBodyEnd(jk.InterfaceC5166e r4, long r5) {
            r3 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r4 = r3._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r0)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            r4.m298setRequestEndTimeBwNAW2A(r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r3._metrics
            ai.z r4 = r3.m284getRequestMessageSize6VbMDqA()
            if (r4 == 0) goto L20
            long r0 = r4.f29130a
            goto L22
        L20:
            r0 = 0
        L22:
            long r0 = r0 + r5
            ai.z r4 = new ai.z
            r4.<init>(r0)
            r3.m299setRequestMessageSizeADd3fzo(r4)
            return
    }

    @Override // jk.p
    public void requestHeadersEnd(jk.InterfaceC5166e r8, jk.A r9) {
            r7 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r8 = "request"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.mediaservices.amskit.network.HTTPMetrics r8 = r7._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r0)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            r8.m298setRequestEndTimeBwNAW2A(r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r7 = r7._metrics
            ai.z r8 = r7.m284getRequestMessageSize6VbMDqA()
            if (r8 == 0) goto L25
            long r0 = r8.f29130a
            goto L27
        L25:
            r0 = 0
        L27:
            jk.t r8 = r9.f61280c
            java.lang.String[] r8 = r8.f61449a
            int r9 = r8.length
            int r9 = r9 * 2
            long r2 = (long) r9
            int r9 = r8.length
            r4 = 0
        L31:
            if (r4 >= r9) goto L3e
            r5 = r8[r4]
            int r5 = r5.length()
            long r5 = (long) r5
            long r2 = r2 + r5
            int r4 = r4 + 1
            goto L31
        L3e:
            long r2 = r2 + r0
            ai.z r8 = new ai.z
            r8.<init>(r2)
            r7.m299setRequestMessageSizeADd3fzo(r8)
            return
    }

    @Override // jk.p
    public void requestHeadersStart(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            Hj.a r3 = r2.m285getRequestStartTimeFghU774()
            if (r3 != 0) goto L18
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r3)
            Hj.a r3 = new Hj.a
            r3.<init>(r0)
        L18:
            r2.m300setRequestStartTimeBwNAW2A(r3)
            return
    }

    @Override // jk.p
    public void responseBodyEnd(jk.InterfaceC5166e r4, long r5) {
            r3 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r4 = r3._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r0)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            r4.m301setResponseEndTimeBwNAW2A(r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r3._metrics
            ai.z r4 = r3.m276getCompressedResponseMessageSize6VbMDqA()
            if (r4 == 0) goto L20
            long r0 = r4.f29130a
            goto L22
        L20:
            r0 = 0
        L22:
            long r0 = r0 + r5
            ai.z r4 = new ai.z
            r4.<init>(r0)
            r3.m291setCompressedResponseMessageSizeADd3fzo(r4)
            return
    }

    @Override // jk.p
    public void responseBodyStart(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            Hj.a r3 = r2.m287getResponseStartTimeFghU774()
            if (r3 != 0) goto L18
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r3)
            Hj.a r3 = new Hj.a
            r3.<init>(r0)
        L18:
            r2.m302setResponseStartTimeBwNAW2A(r3)
            return
    }

    @Override // jk.p
    public void responseHeadersEnd(jk.InterfaceC5166e r8, jk.D r9) {
            r7 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r8 = "response"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.mediaservices.amskit.network.HTTPMetrics r8 = r7._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r0)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            r8.m301setResponseEndTimeBwNAW2A(r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r7 = r7._metrics
            ai.z r8 = r7.m276getCompressedResponseMessageSize6VbMDqA()
            if (r8 == 0) goto L25
            long r0 = r8.f29130a
            goto L27
        L25:
            r0 = 0
        L27:
            jk.t r8 = r9.f61298f
            java.lang.String[] r8 = r8.f61449a
            int r9 = r8.length
            int r9 = r9 * 2
            long r2 = (long) r9
            int r9 = r8.length
            r4 = 0
        L31:
            if (r4 >= r9) goto L3e
            r5 = r8[r4]
            int r5 = r5.length()
            long r5 = (long) r5
            long r2 = r2 + r5
            int r4 = r4 + 1
            goto L31
        L3e:
            long r2 = r2 + r0
            ai.z r8 = new ai.z
            r8.<init>(r2)
            r7.m291setCompressedResponseMessageSizeADd3fzo(r8)
            return
    }

    @Override // jk.p
    public void responseHeadersStart(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            java.lang.Boolean r3 = r3.getResponseLoadedFromCache()
            if (r3 != 0) goto L14
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r2._metrics
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.setResponseLoadedFromCache(r0)
        L14:
            com.apple.mediaservices.amskit.network.HTTPMetrics r2 = r2._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r3)
            Hj.a r3 = new Hj.a
            r3.<init>(r0)
            r2.m302setResponseStartTimeBwNAW2A(r3)
            return
    }

    @Override // jk.p
    public void secureConnectEnd(jk.InterfaceC5166e r2, jk.s r3) {
            r1 = this;
            java.lang.String r3 = "call"
            kotlin.jvm.internal.l.g(r2, r3)
            com.apple.mediaservices.amskit.network.HTTPMetrics r1 = r1._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r2 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r2 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r2)
            Hj.a r0 = new Hj.a
            r0.<init>(r2)
            r1.m303setSecureConnectionEndTimeBwNAW2A(r0)
            return
    }

    @Override // jk.p
    public void secureConnectStart(jk.InterfaceC5166e r4) {
            r3 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics r4 = r3._metrics
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener$Companion r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion
            long r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener.Companion.m271access$nowUwyO8pc(r0)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            r4.m304setSecureConnectionStartTimeBwNAW2A(r2)
            com.apple.mediaservices.amskit.network.HTTPMetrics r3 = r3._metrics
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.setConnectionReused(r4)
            return
    }
}
