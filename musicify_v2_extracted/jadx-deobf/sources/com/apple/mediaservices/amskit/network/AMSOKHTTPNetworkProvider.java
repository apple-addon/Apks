package com.apple.mediaservices.amskit.network;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12957W;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p047C3.C0496J;
import p196J4.C2626R2;
import p292Nj.C4111l;
import p721jk.AbstractC19577F;
import p721jk.C19572A;
import p721jk.C19573B;
import p721jk.C19575D;
import p721jk.C19593n;
import p721jk.C19604y;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;
import p739kk.C19958b;
import p783nk.C20913e;
import p803oi.InterfaceC21233l;
import p939wk.InterfaceC24744h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJL\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00100\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "Landroid/content/Context;", "context", "Ljk/y;", "client", "<init>", "(Landroid/content/Context;Ljk/y;)V", "", "shutdown", "()V", "", "urlString", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "method", "", "Lkotlin/Pair;", "headers", "", TtmlNode.TAG_BODY, "", "msTimeout", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "submitRequest", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Ljk/y;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AMSOKHTTPNetworkProvider implements IAndroidNetworkProvider {
    private final C19604y client;
    private final Context context;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IAndroidNetworkProvider.HTTPMethod.values().length];
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Connect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Delete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Get.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Head.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Options.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Patch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Post.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Put.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Trace.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AMSOKHTTPNetworkProvider(Context context, C19604y client) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(client, "client");
        this.context = context;
        this.client = client;
    }

    public static Object submitRequest$suspendImpl(final AMSOKHTTPNetworkProvider aMSOKHTTPNetworkProvider, String str, IAndroidNetworkProvider.HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super IAndroidNetworkProvider.Response> continuation) throws Exception {
        String str2;
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        C19572A.a aVar = new C19572A.a();
        aVar.m25970h(str);
        for (Pair<String, String> pair : iterable) {
            aVar.m25963a(pair.component1(), pair.component2());
        }
        switch (WhenMappings.$EnumSwitchMapping$0[hTTPMethod.ordinal()]) {
            case 1:
                str2 = "CONNECT";
                break;
            case 2:
                str2 = "DELETE";
                break;
            case 3:
                str2 = "GET";
                break;
            case 4:
                str2 = "HEAD";
                break;
            case 5:
                str2 = "OPTIONS";
                break;
            case 6:
                str2 = "PATCH";
                break;
            case 7:
                str2 = "POST";
                break;
            case 8:
                str2 = "PUT";
                break;
            case 9:
                str2 = "TRACE";
                break;
            default:
                throw new C8537n();
        }
        C19573B c19573b = null;
        if (bArr != null) {
            int length = bArr.length;
            C19958b.m26461c(bArr.length, 0, length);
            c19573b = new C19573B(length, null, bArr);
        }
        aVar.m25968f(str2, c19573b);
        final AMSOKHTTPMetricsListener aMSOKHTTPMetricsListener = new AMSOKHTTPMetricsListener();
        C19604y.a aVarM26065b = aMSOKHTTPNetworkProvider.client.m26065b();
        long j10 = i10;
        TimeUnit unit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(unit, "unit");
        aVarM26065b.f63142x = C19958b.m26460b("timeout", j10, unit);
        aVarM26065b.m26067b(j10, unit);
        aVarM26065b.m26068c(j10, unit);
        aVarM26065b.m26066a(j10, unit);
        aVarM26065b.f63123e = new C2626R2(aMSOKHTTPMetricsListener);
        aVarM26065b.f63126h = false;
        final C20913e c20913eMo25998a = new C19604y(aVarM26065b).mo25998a(aVar.m25964b());
        c4111l.m6247u(new InterfaceC21233l<Throwable, Unit>() { // from class: com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                c20913eMo25998a.cancel();
            }
        });
        c20913eMo25998a.mo25997z0(new InterfaceC19585f() { // from class: com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$2
            @Override // p721jk.InterfaceC19585f
            public void onFailure(InterfaceC19584e call, IOException e10) {
                C19981l.m26525g(call, "call");
                C19981l.m26525g(e10, "e");
                c4111l.resumeWith(C8541r.m11033a(new IAndroidNetworkProvider.AndroidNetworkProviderException(e10, aMSOKHTTPMetricsListener.getMetrics(aMSOKHTTPNetworkProvider.context))));
            }

            @Override // p721jk.InterfaceC19585f
            public void onResponse(InterfaceC19584e call, C19575D response) throws IOException {
                byte[] bArrMo30736h0;
                C19981l.m26525g(call, "call");
                C19981l.m26525g(response, "response");
                AbstractC19577F abstractC19577F = response.f62888g;
                if (abstractC19577F != null) {
                    long jMo392b = abstractC19577F.mo392b();
                    if (jMo392b > 2147483647L) {
                        throw new IOException(C0496J.m865b(jMo392b, "Cannot buffer entire body for content length: "));
                    }
                    InterfaceC24744h interfaceC24744hMo394h = abstractC19577F.mo394h();
                    try {
                        bArrMo30736h0 = interfaceC24744hMo394h.mo30736h0();
                        interfaceC24744hMo394h.close();
                        int length2 = bArrMo30736h0.length;
                        if (jMo392b != -1 && jMo392b != length2) {
                            throw new IOException("Content-Length (" + jMo392b + ") and stream length (" + length2 + ") disagree");
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(interfaceC24744hMo394h, th2);
                            throw th3;
                        }
                    }
                } else {
                    bArrMo30736h0 = null;
                }
                if (bArrMo30736h0 == null) {
                    bArrMo30736h0 = new byte[0];
                }
                c4111l.resumeWith(new IAndroidNetworkProvider.Response(response.f62885d, response.f62887f, bArrMo30736h0, aMSOKHTTPMetricsListener.getMetrics(aMSOKHTTPNetworkProvider.context)));
            }
        });
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public void shutdown() {
        C19593n c19593n = this.client.f63098a;
        synchronized (c19593n) {
            try {
                Iterator<C20913e.a> it = c19593n.f63028b.iterator();
                while (it.hasNext()) {
                    C20913e.this.cancel();
                }
                Iterator<C20913e.a> it2 = c19593n.f63029c.iterator();
                while (it2.hasNext()) {
                    C20913e.this.cancel();
                }
                Iterator<C20913e> it3 = c19593n.f63030d.iterator();
                while (it3.hasNext()) {
                    it3.next().cancel();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ((ThreadPoolExecutor) this.client.f63098a.m26015a()).shutdown();
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public Object submitRequest(String str, IAndroidNetworkProvider.HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super IAndroidNetworkProvider.Response> continuation) throws Exception {
        return submitRequest$suspendImpl(this, str, hTTPMethod, iterable, bArr, i10, continuation);
    }

    public AMSOKHTTPNetworkProvider(Context context, C19604y c19604y, int i10, C19976g c19976g) {
        if ((i10 & 2) != 0) {
            C19604y.a aVar = new C19604y.a();
            HostnameVerifier hostnameVerifier = AMSOKHTTPNetworkProviderKt.getCustomHostnameVerifier();
            C19981l.m26525g(hostnameVerifier, "hostnameVerifier");
            if (!hostnameVerifier.equals(aVar.f63139u)) {
                aVar.f63118C = null;
            }
            aVar.f63139u = hostnameVerifier;
            c19604y = new C19604y(aVar);
        }
        this(context, c19604y);
    }
}
