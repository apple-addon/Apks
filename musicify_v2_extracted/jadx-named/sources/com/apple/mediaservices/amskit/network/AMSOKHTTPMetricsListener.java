package com.apple.mediaservices.amskit.network;

import ai.C8549z;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import bi.C10077p;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p721jk.AbstractC19595p;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19598s;
import p721jk.EnumC19605z;
import p721jk.InterfaceC19584e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0011J-\u0010&\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\u0011J\u001f\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b3\u0010-J\u001f\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u000fJ\u0017\u00105\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0011J\u0017\u00106\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0011J!\u00109\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0011R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;", "Ljk/p;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "getMetrics", "(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "Ljk/e;", "call", "Ljk/D;", "response", "", "cacheHit", "(Ljk/e;Ljk/D;)V", "cacheMiss", "(Ljk/e;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "Ljava/net/Proxy;", "proxy", "Ljk/z;", "protocol", "connectEnd", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V", "Ljava/io/IOException;", "ioe", "connectFailed", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V", "connectStart", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "callStart", "", "domainName", "", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Ljk/e;Ljava/lang/String;Ljava/util/List;)V", "dnsStart", "(Ljk/e;Ljava/lang/String;)V", "", "byteCount", "requestBodyEnd", "(Ljk/e;J)V", "Ljk/A;", "request", "requestHeadersEnd", "(Ljk/e;Ljk/A;)V", "requestHeadersStart", "responseBodyEnd", "responseHeadersEnd", "responseHeadersStart", "responseBodyStart", "Ljk/s;", "handshake", "secureConnectEnd", "(Ljk/e;Ljk/s;)V", "secureConnectStart", "_metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AMSOKHTTPMetricsListener extends AbstractC19595p {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final HTTPMetrics _metrics = new HTTPMetrics();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;", "", "<init>", "()V", "LHj/a;", "now-UwyO8pc", "()J", "now", "Landroid/content/Context;", "context", "", "getCellId", "(Landroid/content/Context;)Ljava/lang/String;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private static final boolean getCellId$lambda$0(Context context, String name) {
            C19981l.m26525g(name, "name");
            return context.checkSelfPermission(name) == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: now-UwyO8pc, reason: not valid java name */
        public final long m32577nowUwyO8pc() {
            int i10 = C2035a.f6615d;
            return C1710a.m2908v(System.currentTimeMillis(), EnumC2037c.MILLISECONDS);
        }

        @SuppressLint({"MissingPermission"})
        public final String getCellId(Context context) {
            C19981l.m26525g(context, "context");
            if (Build.VERSION.SDK_INT >= 33) {
                if (!getCellId$lambda$0(context, "android.permission.ACCESS_NETWORK_STATE") || !getCellId$lambda$0(context, "android.permission.READ_BASIC_PHONE_STATE")) {
                    return null;
                }
            } else if (!getCellId$lambda$0(context, "android.permission.ACCESS_NETWORK_STATE") || !getCellId$lambda$0(context, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
            Object systemService = context.getSystemService("connectivity");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            Object systemService2 = context.getSystemService("phone");
            C19981l.m26523e(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            switch (((TelephonyManager) systemService2).getDataNetworkType()) {
                case 0:
                    return "cell_unknown";
                case 1:
                    return "cell_gprs";
                case 2:
                    return "cell_edge";
                case 3:
                    return "cell_umts";
                case 4:
                    return "cell_cdma";
                case 5:
                    return "cell_0";
                case 6:
                    return "cell_a";
                case 7:
                    return "cell_1xrtt";
                case 8:
                    return "cell_hsdpa";
                case 9:
                    return "cell_hsupa";
                case 10:
                    return "cell_hspa";
                case 11:
                    return "cell_iden";
                case 12:
                    return "cell_b";
                case 13:
                    return "cell_lte";
                case 14:
                    return "cell_ehrpd";
                case 15:
                    return "cell_hspap";
                case 16:
                    return "cell_gsm";
                case 17:
                    return "cell_scdma";
                case 18:
                    return "cell_iwlan";
                case 19:
                default:
                    return null;
                case 20:
                    return "cell_nr";
            }
        }

        private Companion() {
        }
    }

    @Override // p721jk.AbstractC19595p
    public void cacheHit(InterfaceC19584e call, C19575D response) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(response, "response");
        this._metrics.setResponseLoadedFromCache(Boolean.TRUE);
    }

    @Override // p721jk.AbstractC19595p
    public void cacheMiss(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        this._metrics.setResponseLoadedFromCache(Boolean.FALSE);
    }

    @Override // p721jk.AbstractC19595p
    public void callStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        this._metrics.m32601setFetchStartTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
    }

    @Override // p721jk.AbstractC19595p
    public void connectEnd(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC19605z protocol) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
        this._metrics.m32597setConnectionEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        this._metrics.setResolvedIPAddress(inetSocketAddress.getAddress().toString());
        this._metrics.setNetworkProtocolName(protocol != null ? protocol.toString() : null);
    }

    @Override // p721jk.AbstractC19595p
    public void connectFailed(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC19605z protocol, IOException ioe) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
        C19981l.m26525g(ioe, "ioe");
        this._metrics.m32597setConnectionEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        this._metrics.setResolvedIPAddress(inetSocketAddress.getAddress().toString());
        this._metrics.setNetworkProtocolName(protocol != null ? protocol.toString() : null);
    }

    @Override // p721jk.AbstractC19595p
    public void connectStart(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
        this._metrics.m32598setConnectionStartTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        this._metrics.setConnectionReused(Boolean.FALSE);
    }

    @Override // p721jk.AbstractC19595p
    public void dnsEnd(InterfaceC19584e call, String domainName, List<? extends InetAddress> inetAddressList) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(domainName, "domainName");
        C19981l.m26525g(inetAddressList, "inetAddressList");
        this._metrics.m32599setDomainLookupEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(inetAddressList, 10));
        Iterator<T> it = inetAddressList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InetAddress) it.next()).toString());
        }
        hTTPMetrics.setFormattedDNSAddresses((String[]) arrayList.toArray(new String[0]));
    }

    @Override // p721jk.AbstractC19595p
    public void dnsStart(InterfaceC19584e call, String domainName) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(domainName, "domainName");
        this._metrics.m32600setDomainLookupStartTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        this._metrics.setConnectionReused(Boolean.FALSE);
    }

    public final HTTPMetrics getMetrics(Context context) {
        C19981l.m26525g(context, "context");
        this._metrics.setCellularDataBearerTechnology(INSTANCE.getCellId(context));
        return this._metrics;
    }

    @Override // p721jk.AbstractC19595p
    public void requestBodyEnd(InterfaceC19584e call, long byteCount) {
        C19981l.m26525g(call, "call");
        this._metrics.m32603setRequestEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        C8549z c8549zM32589getRequestMessageSize6VbMDqA = hTTPMetrics.m32589getRequestMessageSize6VbMDqA();
        hTTPMetrics.m32604setRequestMessageSizeADd3fzo(new C8549z((c8549zM32589getRequestMessageSize6VbMDqA != null ? c8549zM32589getRequestMessageSize6VbMDqA.f29544a : 0L) + byteCount));
    }

    @Override // p721jk.AbstractC19595p
    public void requestHeadersEnd(InterfaceC19584e call, C19572A request) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(request, "request");
        this._metrics.m32603setRequestEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        C8549z c8549zM32589getRequestMessageSize6VbMDqA = hTTPMetrics.m32589getRequestMessageSize6VbMDqA();
        long j10 = c8549zM32589getRequestMessageSize6VbMDqA != null ? c8549zM32589getRequestMessageSize6VbMDqA.f29544a : 0L;
        String[] strArr = request.f62869c.f63044a;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        hTTPMetrics.m32604setRequestMessageSizeADd3fzo(new C8549z(length + j10));
    }

    @Override // p721jk.AbstractC19595p
    public void requestHeadersStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        HTTPMetrics hTTPMetrics = this._metrics;
        C2035a c2035aM32590getRequestStartTimeFghU774 = hTTPMetrics.m32590getRequestStartTimeFghU774();
        if (c2035aM32590getRequestStartTimeFghU774 == null) {
            c2035aM32590getRequestStartTimeFghU774 = new C2035a(INSTANCE.m32577nowUwyO8pc());
        }
        hTTPMetrics.m32605setRequestStartTimeBwNAW2A(c2035aM32590getRequestStartTimeFghU774);
    }

    @Override // p721jk.AbstractC19595p
    public void responseBodyEnd(InterfaceC19584e call, long byteCount) {
        C19981l.m26525g(call, "call");
        this._metrics.m32606setResponseEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        C8549z c8549zM32581getCompressedResponseMessageSize6VbMDqA = hTTPMetrics.m32581getCompressedResponseMessageSize6VbMDqA();
        hTTPMetrics.m32596setCompressedResponseMessageSizeADd3fzo(new C8549z((c8549zM32581getCompressedResponseMessageSize6VbMDqA != null ? c8549zM32581getCompressedResponseMessageSize6VbMDqA.f29544a : 0L) + byteCount));
    }

    @Override // p721jk.AbstractC19595p
    public void responseBodyStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        HTTPMetrics hTTPMetrics = this._metrics;
        C2035a c2035aM32592getResponseStartTimeFghU774 = hTTPMetrics.m32592getResponseStartTimeFghU774();
        if (c2035aM32592getResponseStartTimeFghU774 == null) {
            c2035aM32592getResponseStartTimeFghU774 = new C2035a(INSTANCE.m32577nowUwyO8pc());
        }
        hTTPMetrics.m32607setResponseStartTimeBwNAW2A(c2035aM32592getResponseStartTimeFghU774);
    }

    @Override // p721jk.AbstractC19595p
    public void responseHeadersEnd(InterfaceC19584e call, C19575D response) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(response, "response");
        this._metrics.m32606setResponseEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        C8549z c8549zM32581getCompressedResponseMessageSize6VbMDqA = hTTPMetrics.m32581getCompressedResponseMessageSize6VbMDqA();
        long j10 = c8549zM32581getCompressedResponseMessageSize6VbMDqA != null ? c8549zM32581getCompressedResponseMessageSize6VbMDqA.f29544a : 0L;
        String[] strArr = response.f62887f.f63044a;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        hTTPMetrics.m32596setCompressedResponseMessageSizeADd3fzo(new C8549z(length + j10));
    }

    @Override // p721jk.AbstractC19595p
    public void responseHeadersStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        if (this._metrics.getResponseLoadedFromCache() == null) {
            this._metrics.setResponseLoadedFromCache(Boolean.FALSE);
        }
        this._metrics.m32607setResponseStartTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
    }

    @Override // p721jk.AbstractC19595p
    public void secureConnectEnd(InterfaceC19584e call, C19598s handshake) {
        C19981l.m26525g(call, "call");
        this._metrics.m32608setSecureConnectionEndTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
    }

    @Override // p721jk.AbstractC19595p
    public void secureConnectStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        this._metrics.m32609setSecureConnectionStartTimeBwNAW2A(new C2035a(INSTANCE.m32577nowUwyO8pc()));
        this._metrics.setConnectionReused(Boolean.FALSE);
    }
}
