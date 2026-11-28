package p097e7;

import android.content.Context;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.G;
import p020ai.n;
import p020ai.r;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p150gi.c;
import p150gi.e;
import p382sb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements IAndroidNetworkProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f57172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57173b = G.f62970a.b(l.class).i();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57174a;

        static {
            int[] iArr = new int[IAndroidNetworkProvider.HTTPMethod.values().length];
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Get.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Post.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Connect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Delete.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Head.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Options.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Patch.ordinal()] = 7;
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
            f57174a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.bootstrapper.amskit.NetworkProvider", f = "NetworkProvider.kt", l = {49}, m = "submitRequest")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f57175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AMSOKHTTPMetricsListener f57176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f57177c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57179e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57177c = obj;
            this.f57179e |= Integer.MIN_VALUE;
            return l.this.submitRequest(null, null, null, null, 0, this);
        }
    }

    public l(Context context) {
        this.f57172a = context;
    }

    public static Request.Method a(IAndroidNetworkProvider.HTTPMethod hTTPMethod) {
        switch (a.f57174a[hTTPMethod.ordinal()]) {
            case 1:
                return Request.Method.GET;
            case 2:
                return Request.Method.POST;
            case 3:
                return Request.Method.Connect;
            case 4:
                return Request.Method.Delete;
            case 5:
                return Request.Method.Head;
            case 6:
                return Request.Method.Options;
            case 7:
                return Request.Method.Patch;
            case 8:
                return Request.Method.Put;
            case 9:
                return Request.Method.Trace;
            default:
                throw new n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0148 A[Catch: Exception -> 0x007f, LOOP:0: B:47:0x0142->B:49:0x0148, LOOP_END, TryCatch #0 {Exception -> 0x007f, blocks: (B:46:0x011b, B:47:0x0142, B:49:0x0148, B:50:0x0163, B:20:0x0049, B:22:0x0053, B:32:0x0073, B:36:0x0082, B:39:0x00ba, B:40:0x00c3, B:42:0x00c9, B:43:0x00ee, B:23:0x005a, B:24:0x005f, B:26:0x0065, B:29:0x006c, B:30:0x0070), top: B:54:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public final Object submitRequest(String str, IAndroidNetworkProvider.HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super IAndroidNetworkProvider.Response> continuation) throws Exception {
        b bVar;
        l lVar;
        Exception exc;
        AMSOKHTTPMetricsListener aMSOKHTTPMetricsListener;
        Object objA;
        ArrayList arrayList;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i11 = bVar.f57179e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f57179e = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.f57177c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = bVar2.f57179e;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AMSOKHTTPMetricsListener aMSOKHTTPMetricsListener2 = bVar2.f57176b;
            lVar = bVar2.f57175a;
            try {
                r.b(obj);
                aMSOKHTTPMetricsListener = aMSOKHTTPMetricsListener2;
                this = lVar;
                objA = obj;
                Response response = (Response) objA;
                String str2 = this.f57173b;
                v.j0(response.getHeaders(), ",   ", null, null, null, 62);
                int statusCode = response.getStatusCode();
                Headers headers = response.getHeaders();
                arrayList = new ArrayList(p.A(headers, 10));
                for (Pair<? extends String, ? extends Object> pair : headers) {
                    arrayList.add(new Pair(pair.getFirst(), pair.getSecond().toString()));
                }
                IAndroidNetworkProvider.Response response2 = new IAndroidNetworkProvider.Response(statusCode, arrayList, response.getBody(), aMSOKHTTPMetricsListener.getMetrics(this.f57172a));
                response.getStatusCode();
                response.getHeaders().count();
                int length = response.getBody().length;
                return response2;
            } catch (Exception e10) {
                exc = e10;
                String str3 = lVar.f57173b;
                throw exc;
            }
        }
        r.b(obj);
        try {
            kotlin.jvm.internal.l.g(iterable, "<this>");
            if (iterable instanceof Collection) {
                ((Collection) iterable).size();
            } else {
                Iterator<Pair<String, String>> it = iterable.iterator();
                int i13 = 0;
                while (it.hasNext()) {
                    it.next();
                    i13++;
                    if (i13 < 0) {
                        o.y();
                        throw null;
                    }
                }
            }
            if (bArr != null) {
                new Integer(bArr.length);
            }
            Objects.toString(hTTPMethod);
            v.j0(iterable, ",   ", null, null, null, 62);
            aMSOKHTTPMetricsListener = new AMSOKHTTPMetricsListener();
            Request.Builder method = new Request.Builder().setUri(Uri.parse(str)).followRedirects(false).setMethod(a(hTTPMethod));
            int iN = p042bi.G.n(p.A(iterable, 10));
            if (iN < 16) {
                iN = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
            for (Pair<String, String> pair2 : iterable) {
                Pair pair3 = new Pair(pair2.getFirst(), pair2.getSecond().toString());
                linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
            }
            Request requestBuild = method.addHeaders(linkedHashMap).setBodyOptional(bArr).enableCache(true).enforceIdmsOidPinning(true).tagger("okhttp3_listener", aMSOKHTTPMetricsListener).build();
            bVar2.f57175a = this;
            bVar2.f57176b = aMSOKHTTPMetricsListener;
            bVar2.f57179e = 1;
            d.b bVar3 = d.f75574a;
            objA = d.a.a().a(requestBuild, bVar2);
            if (objA == aVar) {
                return aVar;
            }
            Response response3 = (Response) objA;
            String str4 = this.f57173b;
            v.j0(response3.getHeaders(), ",   ", null, null, null, 62);
            int statusCode2 = response3.getStatusCode();
            Headers headers2 = response3.getHeaders();
            arrayList = new ArrayList(p.A(headers2, 10));
            while (r0.hasNext()) {
                arrayList.add(new Pair(pair.getFirst(), pair.getSecond().toString()));
            }
            IAndroidNetworkProvider.Response response4 = new IAndroidNetworkProvider.Response(statusCode2, arrayList, response3.getBody(), aMSOKHTTPMetricsListener.getMetrics(this.f57172a));
            response3.getStatusCode();
            response3.getHeaders().count();
            int length2 = response3.getBody().length;
            return response4;
        } catch (Exception e11) {
            lVar = this;
            exc = e11;
            String str5 = lVar.f57173b;
            throw exc;
        }
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public final void shutdown() {
    }
}
