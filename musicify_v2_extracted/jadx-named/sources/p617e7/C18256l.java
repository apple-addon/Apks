package p617e7;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.net.Uri;
import bi.C10055G;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import sb.C23150d;

/* JADX INFO: renamed from: e7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18256l implements IAndroidNetworkProvider {

    /* JADX INFO: renamed from: a */
    public final Context f58687a;

    /* JADX INFO: renamed from: b */
    public final String f58688b = C19965G.f64588a.mo26494b(C18256l.class).mo26515i();

    /* JADX INFO: renamed from: e7.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58689a;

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
            f58689a = iArr;
        }
    }

    /* JADX INFO: renamed from: e7.l$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.NetworkProvider", m24904f = "NetworkProvider.kt", m24905l = {49}, m24906m = "submitRequest")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C18256l f58690a;

        /* JADX INFO: renamed from: b */
        public AMSOKHTTPMetricsListener f58691b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f58692c;

        /* JADX INFO: renamed from: e */
        public int f58694e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58692c = obj;
            this.f58694e |= Integer.MIN_VALUE;
            return C18256l.this.submitRequest(null, null, null, null, 0, this);
        }
    }

    public C18256l(Context context) {
        this.f58687a = context;
    }

    /* JADX INFO: renamed from: a */
    public static Request.Method m24258a(IAndroidNetworkProvider.HTTPMethod hTTPMethod) {
        switch (a.f58689a[hTTPMethod.ordinal()]) {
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
                throw new C8537n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0148 A[Catch: Exception -> 0x007f, LOOP:0: B:47:0x0142->B:49:0x0148, LOOP_END, TryCatch #0 {Exception -> 0x007f, blocks: (B:46:0x011b, B:47:0x0142, B:49:0x0148, B:50:0x0163, B:20:0x0049, B:22:0x0053, B:32:0x0073, B:36:0x0082, B:39:0x00ba, B:40:0x00c3, B:42:0x00c9, B:43:0x00ee, B:23:0x005a, B:24:0x005f, B:26:0x0065, B:29:0x006c, B:30:0x0070), top: B:54:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public final Object submitRequest(String str, IAndroidNetworkProvider.HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super IAndroidNetworkProvider.Response> continuation) throws Exception {
        b bVar;
        C18256l c18256l;
        Exception exc;
        AMSOKHTTPMetricsListener aMSOKHTTPMetricsListener;
        Object objMo29469a;
        ArrayList arrayList;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i11 = bVar.f58694e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f58694e = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.f58692c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = bVar2.f58694e;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AMSOKHTTPMetricsListener aMSOKHTTPMetricsListener2 = bVar2.f58691b;
            c18256l = bVar2.f58690a;
            try {
                C8541r.m11034b(obj);
                aMSOKHTTPMetricsListener = aMSOKHTTPMetricsListener2;
                this = c18256l;
                objMo29469a = obj;
                Response response = (Response) objMo29469a;
                String str2 = this.f58688b;
                C10083v.m14454j0(response.getHeaders(), ",   ", null, null, null, 62);
                int statusCode = response.getStatusCode();
                Headers headers = response.getHeaders();
                arrayList = new ArrayList(C10077p.m14397A(headers, 10));
                for (Pair<? extends String, ? extends Object> pair : headers) {
                    arrayList.add(new Pair(pair.getFirst(), pair.getSecond().toString()));
                }
                IAndroidNetworkProvider.Response response2 = new IAndroidNetworkProvider.Response(statusCode, arrayList, response.getBody(), aMSOKHTTPMetricsListener.getMetrics(this.f58687a));
                response.getStatusCode();
                response.getHeaders().count();
                int length = response.getBody().length;
                return response2;
            } catch (Exception e10) {
                exc = e10;
                String str3 = c18256l.f58688b;
                throw exc;
            }
        }
        C8541r.m11034b(obj);
        try {
            C19981l.m26525g(iterable, "<this>");
            if (iterable instanceof Collection) {
                ((Collection) iterable).size();
            } else {
                Iterator<Pair<String, String>> it = iterable.iterator();
                int i13 = 0;
                while (it.hasNext()) {
                    it.next();
                    i13++;
                    if (i13 < 0) {
                        C10076o.m14395y();
                        throw null;
                    }
                }
            }
            if (bArr != null) {
                new Integer(bArr.length);
            }
            Objects.toString(hTTPMethod);
            C10083v.m14454j0(iterable, ",   ", null, null, null, 62);
            aMSOKHTTPMetricsListener = new AMSOKHTTPMetricsListener();
            Request.Builder method = new Request.Builder().setUri(Uri.parse(str)).followRedirects(false).setMethod(m24258a(hTTPMethod));
            int iM14317n = C10055G.m14317n(C10077p.m14397A(iterable, 10));
            if (iM14317n < 16) {
                iM14317n = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
            for (Pair<String, String> pair2 : iterable) {
                Pair pair3 = new Pair(pair2.getFirst(), pair2.getSecond().toString());
                linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
            }
            Request requestBuild = method.addHeaders(linkedHashMap).setBodyOptional(bArr).enableCache(true).enforceIdmsOidPinning(true).tagger("okhttp3_listener", aMSOKHTTPMetricsListener).build();
            bVar2.f58690a = this;
            bVar2.f58691b = aMSOKHTTPMetricsListener;
            bVar2.f58694e = 1;
            C23150d.b bVar3 = C23150d.f77308a;
            objMo29469a = C23150d.a.m29470a().mo29469a(requestBuild, bVar2);
            if (objMo29469a == enumC18475a) {
                return enumC18475a;
            }
            Response response3 = (Response) objMo29469a;
            String str4 = this.f58688b;
            C10083v.m14454j0(response3.getHeaders(), ",   ", null, null, null, 62);
            int statusCode2 = response3.getStatusCode();
            Headers headers2 = response3.getHeaders();
            arrayList = new ArrayList(C10077p.m14397A(headers2, 10));
            while (r0.hasNext()) {
                arrayList.add(new Pair(pair.getFirst(), pair.getSecond().toString()));
            }
            IAndroidNetworkProvider.Response response4 = new IAndroidNetworkProvider.Response(statusCode2, arrayList, response3.getBody(), aMSOKHTTPMetricsListener.getMetrics(this.f58687a));
            response3.getStatusCode();
            response3.getHeaders().count();
            int length2 = response3.getBody().length;
            return response4;
        } catch (Exception e11) {
            c18256l = this;
            exc = e11;
            String str5 = c18256l.f58688b;
            throw exc;
        }
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public final void shutdown() {
    }
}
