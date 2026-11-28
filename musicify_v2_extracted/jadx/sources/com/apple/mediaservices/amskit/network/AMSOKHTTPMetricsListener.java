package com.apple.mediaservices.amskit.network;

import Gj.C1149a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jk.A;
import jk.D;
import jk.InterfaceC5166e;
import jk.p;
import jk.s;
import jk.z;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0011J-\u0010&\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\u0011J\u001f\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b3\u0010-J\u001f\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u000fJ\u0017\u00105\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0011J\u0017\u00106\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0011J!\u00109\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0011R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;", "Ljk/p;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "getMetrics", "(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "Ljk/e;", "call", "Ljk/D;", "response", "", "cacheHit", "(Ljk/e;Ljk/D;)V", "cacheMiss", "(Ljk/e;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "Ljava/net/Proxy;", "proxy", "Ljk/z;", "protocol", "connectEnd", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V", "Ljava/io/IOException;", "ioe", "connectFailed", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V", "connectStart", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "callStart", "", "domainName", "", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Ljk/e;Ljava/lang/String;Ljava/util/List;)V", "dnsStart", "(Ljk/e;Ljava/lang/String;)V", "", "byteCount", "requestBodyEnd", "(Ljk/e;J)V", "Ljk/A;", "request", "requestHeadersEnd", "(Ljk/e;Ljk/A;)V", "requestHeadersStart", "responseBodyEnd", "responseHeadersEnd", "responseHeadersStart", "responseBodyStart", "Ljk/s;", "handshake", "secureConnectEnd", "(Ljk/e;Ljk/s;)V", "secureConnectStart", "_metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSOKHTTPMetricsListener extends p {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final HTTPMetrics _metrics = new HTTPMetrics();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;", "", "<init>", "()V", "LHj/a;", "now-UwyO8pc", "()J", "now", "Landroid/content/Context;", "context", "", "getCellId", "(Landroid/content/Context;)Ljava/lang/String;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        private static final boolean getCellId$lambda$0(Context context, String name) {
            l.g(name, "name");
            return context.checkSelfPermission(name) == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: now-UwyO8pc, reason: not valid java name */
        public final long m272nowUwyO8pc() {
            int i10 = Hj.a.f6551d;
            return C1149a.v(System.currentTimeMillis(), Hj.c.MILLISECONDS);
        }

        @SuppressLint({"MissingPermission"})
        public final String getCellId(Context context) {
            l.g(context, "context");
            if (Build.VERSION.SDK_INT >= 33) {
                if (!getCellId$lambda$0(context, "android.permission.ACCESS_NETWORK_STATE") || !getCellId$lambda$0(context, "android.permission.READ_BASIC_PHONE_STATE")) {
                    return null;
                }
            } else if (!getCellId$lambda$0(context, "android.permission.ACCESS_NETWORK_STATE") || !getCellId$lambda$0(context, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
            Object systemService = context.getSystemService("connectivity");
            l.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            Object systemService2 = context.getSystemService("phone");
            l.e(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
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

    @Override // jk.p
    public void cacheHit(InterfaceC5166e call, D response) {
        l.g(call, "call");
        l.g(response, "response");
        this._metrics.setResponseLoadedFromCache(Boolean.TRUE);
    }

    @Override // jk.p
    public void cacheMiss(InterfaceC5166e call) {
        l.g(call, "call");
        this._metrics.setResponseLoadedFromCache(Boolean.FALSE);
    }

    @Override // jk.p
    public void callStart(InterfaceC5166e call) {
        l.g(call, "call");
        this._metrics.m296setFetchStartTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
    }

    @Override // jk.p
    public void connectEnd(InterfaceC5166e call, InetSocketAddress inetSocketAddress, Proxy proxy, z protocol) {
        l.g(call, "call");
        l.g(inetSocketAddress, "inetSocketAddress");
        l.g(proxy, "proxy");
        this._metrics.m292setConnectionEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        this._metrics.setResolvedIPAddress(inetSocketAddress.getAddress().toString());
        this._metrics.setNetworkProtocolName(protocol != null ? protocol.toString() : null);
    }

    @Override // jk.p
    public void connectFailed(InterfaceC5166e call, InetSocketAddress inetSocketAddress, Proxy proxy, z protocol, IOException ioe) {
        l.g(call, "call");
        l.g(inetSocketAddress, "inetSocketAddress");
        l.g(proxy, "proxy");
        l.g(ioe, "ioe");
        this._metrics.m292setConnectionEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        this._metrics.setResolvedIPAddress(inetSocketAddress.getAddress().toString());
        this._metrics.setNetworkProtocolName(protocol != null ? protocol.toString() : null);
    }

    @Override // jk.p
    public void connectStart(InterfaceC5166e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        l.g(call, "call");
        l.g(inetSocketAddress, "inetSocketAddress");
        l.g(proxy, "proxy");
        this._metrics.m293setConnectionStartTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        this._metrics.setConnectionReused(Boolean.FALSE);
    }

    @Override // jk.p
    public void dnsEnd(InterfaceC5166e call, String domainName, List<? extends InetAddress> inetAddressList) {
        l.g(call, "call");
        l.g(domainName, "domainName");
        l.g(inetAddressList, "inetAddressList");
        this._metrics.m294setDomainLookupEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        ArrayList arrayList = new ArrayList(p042bi.p.A(inetAddressList, 10));
        Iterator<T> it = inetAddressList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InetAddress) it.next()).toString());
        }
        hTTPMetrics.setFormattedDNSAddresses((String[]) arrayList.toArray(new String[0]));
    }

    @Override // jk.p
    public void dnsStart(InterfaceC5166e call, String domainName) {
        l.g(call, "call");
        l.g(domainName, "domainName");
        this._metrics.m295setDomainLookupStartTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        this._metrics.setConnectionReused(Boolean.FALSE);
    }

    public final HTTPMetrics getMetrics(Context context) {
        l.g(context, "context");
        this._metrics.setCellularDataBearerTechnology(INSTANCE.getCellId(context));
        return this._metrics;
    }

    @Override // jk.p
    public void requestBodyEnd(InterfaceC5166e call, long byteCount) {
        l.g(call, "call");
        this._metrics.m298setRequestEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        p020ai.z zVarM284getRequestMessageSize6VbMDqA = hTTPMetrics.m284getRequestMessageSize6VbMDqA();
        hTTPMetrics.m299setRequestMessageSizeADd3fzo(new p020ai.z((zVarM284getRequestMessageSize6VbMDqA != null ? zVarM284getRequestMessageSize6VbMDqA.f29130a : 0L) + byteCount));
    }

    @Override // jk.p
    public void requestHeadersEnd(InterfaceC5166e call, A request) {
        l.g(call, "call");
        l.g(request, "request");
        this._metrics.m298setRequestEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        p020ai.z zVarM284getRequestMessageSize6VbMDqA = hTTPMetrics.m284getRequestMessageSize6VbMDqA();
        long j10 = zVarM284getRequestMessageSize6VbMDqA != null ? zVarM284getRequestMessageSize6VbMDqA.f29130a : 0L;
        String[] strArr = request.f61280c.f61449a;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        hTTPMetrics.m299setRequestMessageSizeADd3fzo(new p020ai.z(length + j10));
    }

    @Override // jk.p
    public void requestHeadersStart(InterfaceC5166e call) {
        l.g(call, "call");
        HTTPMetrics hTTPMetrics = this._metrics;
        Hj.a aVarM285getRequestStartTimeFghU774 = hTTPMetrics.m285getRequestStartTimeFghU774();
        if (aVarM285getRequestStartTimeFghU774 == null) {
            aVarM285getRequestStartTimeFghU774 = new Hj.a(INSTANCE.m272nowUwyO8pc());
        }
        hTTPMetrics.m300setRequestStartTimeBwNAW2A(aVarM285getRequestStartTimeFghU774);
    }

    @Override // jk.p
    public void responseBodyEnd(InterfaceC5166e call, long byteCount) {
        l.g(call, "call");
        this._metrics.m301setResponseEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        p020ai.z zVarM276getCompressedResponseMessageSize6VbMDqA = hTTPMetrics.m276getCompressedResponseMessageSize6VbMDqA();
        hTTPMetrics.m291setCompressedResponseMessageSizeADd3fzo(new p020ai.z((zVarM276getCompressedResponseMessageSize6VbMDqA != null ? zVarM276getCompressedResponseMessageSize6VbMDqA.f29130a : 0L) + byteCount));
    }

    @Override // jk.p
    public void responseBodyStart(InterfaceC5166e call) {
        l.g(call, "call");
        HTTPMetrics hTTPMetrics = this._metrics;
        Hj.a aVarM287getResponseStartTimeFghU774 = hTTPMetrics.m287getResponseStartTimeFghU774();
        if (aVarM287getResponseStartTimeFghU774 == null) {
            aVarM287getResponseStartTimeFghU774 = new Hj.a(INSTANCE.m272nowUwyO8pc());
        }
        hTTPMetrics.m302setResponseStartTimeBwNAW2A(aVarM287getResponseStartTimeFghU774);
    }

    @Override // jk.p
    public void responseHeadersEnd(InterfaceC5166e call, D response) {
        l.g(call, "call");
        l.g(response, "response");
        this._metrics.m301setResponseEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        HTTPMetrics hTTPMetrics = this._metrics;
        p020ai.z zVarM276getCompressedResponseMessageSize6VbMDqA = hTTPMetrics.m276getCompressedResponseMessageSize6VbMDqA();
        long j10 = zVarM276getCompressedResponseMessageSize6VbMDqA != null ? zVarM276getCompressedResponseMessageSize6VbMDqA.f29130a : 0L;
        String[] strArr = response.f61298f.f61449a;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        hTTPMetrics.m291setCompressedResponseMessageSizeADd3fzo(new p020ai.z(length + j10));
    }

    @Override // jk.p
    public void responseHeadersStart(InterfaceC5166e call) {
        l.g(call, "call");
        if (this._metrics.getResponseLoadedFromCache() == null) {
            this._metrics.setResponseLoadedFromCache(Boolean.FALSE);
        }
        this._metrics.m302setResponseStartTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
    }

    @Override // jk.p
    public void secureConnectEnd(InterfaceC5166e call, s handshake) {
        l.g(call, "call");
        this._metrics.m303setSecureConnectionEndTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
    }

    @Override // jk.p
    public void secureConnectStart(InterfaceC5166e call) {
        l.g(call, "call");
        this._metrics.m304setSecureConnectionStartTimeBwNAW2A(new Hj.a(INSTANCE.m272nowUwyO8pc()));
        this._metrics.setConnectionReused(Boolean.FALSE);
    }
}
