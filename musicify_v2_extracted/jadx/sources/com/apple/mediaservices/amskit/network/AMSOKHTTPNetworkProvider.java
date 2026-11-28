package com.apple.mediaservices.amskit.network;

import C3.J;
import J4.R2;
import Nj.C1709l;
import android.content.Context;
import com.apple.android.music.library3.W;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import jk.A;
import jk.B;
import jk.D;
import jk.F;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import jk.y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import nk.e;
import p020ai.n;
import p020ai.r;
import wk.InterfaceC6718h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJL\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00100\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "Landroid/content/Context;", "context", "Ljk/y;", "client", "<init>", "(Landroid/content/Context;Ljk/y;)V", "", "shutdown", "()V", "", "urlString", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "method", "", "Lkotlin/Pair;", "headers", "", TtmlNode.TAG_BODY, "", "msTimeout", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "submitRequest", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Ljk/y;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSOKHTTPNetworkProvider implements IAndroidNetworkProvider {
    private final y client;
    private final Context context;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    public AMSOKHTTPNetworkProvider(Context context, y client) {
        l.g(context, "context");
        l.g(client, "client");
        this.context = context;
        this.client = client;
    }

    public static Object submitRequest$suspendImpl(final AMSOKHTTPNetworkProvider aMSOKHTTPNetworkProvider, String str, IAndroidNetworkProvider.HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super IAndroidNetworkProvider.Response> continuation) throws Exception {
        String str2;
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        A.a aVar = new A.a();
        aVar.h(str);
        for (Pair<String, String> pair : iterable) {
            aVar.a(pair.component1(), pair.component2());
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
                throw new n();
        }
        B b10 = null;
        if (bArr != null) {
            int length = bArr.length;
            kk.b.c(bArr.length, 0, length);
            b10 = new B(length, null, bArr);
        }
        aVar.f(str2, b10);
        final AMSOKHTTPMetricsListener aMSOKHTTPMetricsListener = new AMSOKHTTPMetricsListener();
        y.a aVarB = aMSOKHTTPNetworkProvider.client.b();
        long j10 = i10;
        TimeUnit unit = TimeUnit.MILLISECONDS;
        l.g(unit, "unit");
        aVarB.f61544x = kk.b.b("timeout", j10, unit);
        aVarB.b(j10, unit);
        aVarB.c(j10, unit);
        aVarB.a(j10, unit);
        aVarB.f61527e = new R2(aMSOKHTTPMetricsListener);
        aVarB.f61530h = false;
        final e eVarA = new y(aVarB).a(aVar.b());
        c1709l.u(new p308oi.l<Throwable, Unit>() { // from class: com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                eVarA.cancel();
            }
        });
        eVarA.z0(new InterfaceC5167f() { // from class: com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$2
            @Override // jk.InterfaceC5167f
            public void onFailure(InterfaceC5166e call, IOException e10) {
                l.g(call, "call");
                l.g(e10, "e");
                c1709l.resumeWith(r.a(new IAndroidNetworkProvider.AndroidNetworkProviderException(e10, aMSOKHTTPMetricsListener.getMetrics(aMSOKHTTPNetworkProvider.context))));
            }

            @Override // jk.InterfaceC5167f
            public void onResponse(InterfaceC5166e call, D response) throws IOException {
                byte[] bArrH0;
                l.g(call, "call");
                l.g(response, "response");
                F f10 = response.f61299g;
                if (f10 != null) {
                    long jB = f10.b();
                    if (jB > 2147483647L) {
                        throw new IOException(J.b(jB, "Cannot buffer entire body for content length: "));
                    }
                    InterfaceC6718h interfaceC6718hH = f10.h();
                    try {
                        bArrH0 = interfaceC6718hH.h0();
                        interfaceC6718hH.close();
                        int length2 = bArrH0.length;
                        if (jB != -1 && jB != length2) {
                            throw new IOException("Content-Length (" + jB + ") and stream length (" + length2 + ") disagree");
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(interfaceC6718hH, th2);
                            throw th3;
                        }
                    }
                } else {
                    bArrH0 = null;
                }
                if (bArrH0 == null) {
                    bArrH0 = new byte[0];
                }
                c1709l.resumeWith(new IAndroidNetworkProvider.Response(response.f61296d, response.f61298f, bArrH0, aMSOKHTTPMetricsListener.getMetrics(aMSOKHTTPNetworkProvider.context)));
            }
        });
        Object objR = c1709l.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public void shutdown() {
        jk.n nVar = this.client.f61503a;
        synchronized (nVar) {
            try {
                Iterator<e.a> it = nVar.f61433b.iterator();
                while (it.hasNext()) {
                    e.this.cancel();
                }
                Iterator<e.a> it2 = nVar.f61434c.iterator();
                while (it2.hasNext()) {
                    e.this.cancel();
                }
                Iterator<e> it3 = nVar.f61435d.iterator();
                while (it3.hasNext()) {
                    it3.next().cancel();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ((ThreadPoolExecutor) this.client.f61503a.a()).shutdown();
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public Object submitRequest(String str, IAndroidNetworkProvider.HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super IAndroidNetworkProvider.Response> continuation) throws Exception {
        return submitRequest$suspendImpl(this, str, hTTPMethod, iterable, bArr, i10, continuation);
    }

    public AMSOKHTTPNetworkProvider(Context context, y yVar, int i10, C5263g c5263g) {
        if ((i10 & 2) != 0) {
            y.a aVar = new y.a();
            HostnameVerifier hostnameVerifier = AMSOKHTTPNetworkProviderKt.getCustomHostnameVerifier();
            l.g(hostnameVerifier, "hostnameVerifier");
            if (!hostnameVerifier.equals(aVar.f61542u)) {
                aVar.f61522C = null;
            }
            aVar.f61542u = hostnameVerifier;
            yVar = new y(aVar);
        }
        this(context, yVar);
    }
}
