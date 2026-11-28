package com.apple.android.music;

import Nj.C1699g;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X0 implements com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38244a = X0.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSNetworkProvider$sendRequest$1", f = "SSNetworkProvider.kt", l = {58}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Data.DataPtr f38246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ X0 f38247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ StringVector.StringVectorNative f38248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ StringVector.StringVectorNative f38249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f38250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f38251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f38252h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f38253j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ String f38254k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Data.DataPtr dataPtr, X0 x10, StringVector.StringVectorNative stringVectorNative, StringVector.StringVectorNative stringVectorNative2, boolean z10, String str, int i10, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38246b = dataPtr;
            this.f38247c = x10;
            this.f38248d = stringVectorNative;
            this.f38249e = stringVectorNative2;
            this.f38250f = z10;
            this.f38251g = str;
            this.f38252h = i10;
            this.f38253j = str2;
            this.f38254k = str3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f38246b, this.f38247c, this.f38248d, this.f38249e, this.f38250f, this.f38251g, this.f38252h, this.f38253j, this.f38254k, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p400tb.f fVar;
            Data.DataPtr dataPtrCreate;
            Object objA;
            Data.DataPtr dataPtr = this.f38246b;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38245a;
            boolean z10 = this.f38250f;
            X0 x10 = this.f38247c;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    byte[] bytes = (dataPtr.get() == null || dataPtr.get().toBytes() == null) ? new byte[0] : dataPtr.get().toBytes();
                    StringVector.StringVectorNative stringVectorNative = this.f38248d;
                    StringVector.StringVectorNative stringVectorNative2 = this.f38249e;
                    x10.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long size = stringVectorNative.size();
                    for (long j10 = 0; j10 < size; j10++) {
                        String str = stringVectorNative.get(j10);
                        String str2 = stringVectorNative2.get(j10);
                        kotlin.jvm.internal.l.d(str);
                        kotlin.jvm.internal.l.d(str2);
                        linkedHashMap.put(str, str2);
                    }
                    tb.c.a aVar2 = new tb.c.a();
                    Request.Builder builder = aVar2.f76198j;
                    String str3 = this.f38251g;
                    int i11 = this.f38252h;
                    String str4 = this.f38253j;
                    String str5 = this.f38254k;
                    aVar2.e(X0.c(x10, str3));
                    if (str4.length() > 0) {
                        aVar2.f76189a = str4;
                    } else {
                        aVar2.f(str5);
                    }
                    aVar2.d(linkedHashMap);
                    aVar2.c("X-Guid", C5335f0.z().a().a());
                    kotlin.jvm.internal.l.d(bytes);
                    aVar2.b(bytes);
                    if (i11 > 0) {
                        builder.setReadTimeout(i11 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    }
                    if (z10) {
                        builder.streamMode();
                    }
                    p400tb.b bVarA = aVar2.a();
                    this.f38245a = 1;
                    objA = p400tb.c.a(bVarA, this);
                    if (objA == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    objA = obj;
                }
                fVar = (p400tb.f) objA;
            } catch (Exception unused) {
                String str6 = x10.f38244a;
                Request requestBuild = new Request.Builder().build();
                Response response = new Response();
                response.setStatusCode(-1);
                fVar = new p400tb.f(requestBuild, response);
            }
            int statusCode = fVar.f76211b.getStatusCode();
            B b10 = fVar.f76211b;
            if (statusCode == -1) {
                dataPtrCreate = Data.DataPtr.create(new byte[0], 0, true);
            } else if (z10) {
                try {
                    dataPtrCreate = X0.b(x10, b10);
                } catch (Exception unused2) {
                    String str7 = x10.f38244a;
                    b10.setStatusCode(-1);
                    dataPtrCreate = Data.DataPtr.create(new byte[0], 0, true);
                }
            } else {
                dataPtrCreate = Data.DataPtr.create(b10.getBody(), b10.getBody().length, true);
            }
            return new NetworkResponseKotlin.NetworkResponseKotlinNative(b10.getStatusCode(), dataPtrCreate, p042bi.H.y(b10.getHeaders()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public static final Data.DataPtr b(X0 x10, Response response) {
        int iIntValue;
        Integer numQ;
        x10.getClass();
        String str = response.getHeaders().get("Content-Length");
        if (str == null || (numQ = Gj.v.q(str)) == null) {
            iIntValue = 65536;
        } else {
            if (numQ.intValue() <= 0) {
                numQ = null;
            }
            if (numQ != null) {
                iIntValue = numQ.intValue();
            } else {
                iIntValue = 65536;
            }
        }
        InputStream inputStreamBodyAsInputStream = response.bodyAsInputStream();
        try {
            Data.DataPtr dataPtrCreate = Data.DataPtr.create(iIntValue);
            try {
                byte[] bArr = new byte[com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE];
                while (true) {
                    int i10 = inputStreamBodyAsInputStream.read(bArr, 0, com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
                    if (i10 < 0) {
                        Bd.c.g(inputStreamBodyAsInputStream, null);
                        kotlin.jvm.internal.l.f(dataPtrCreate, "use(...)");
                        return dataPtrCreate;
                    }
                    dataPtrCreate.get().appendBytes(bArr, i10);
                }
            } catch (Throwable th2) {
                dataPtrCreate.close();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Bd.c.g(inputStreamBodyAsInputStream, th3);
                throw th4;
            }
        }
    }

    public static final Request.Method c(X0 x10, String str) {
        x10.getClass();
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.l.f(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("get")) {
            return Request.Method.GET;
        }
        if (lowerCase.equals("post")) {
            return Request.Method.POST;
        }
        throw new RuntimeException("Not Implemented yet");
    }

    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c
    public final NetworkResponseKotlin.NetworkResponseKotlinNative a(String method, String url, String urlFromBagKey, Data.DataPtr dataPtr, StringVector.StringVectorNative stringVectorNative, StringVector.StringVectorNative stringVectorNative2, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(method, "method");
        kotlin.jvm.internal.l.g(url, "url");
        kotlin.jvm.internal.l.g(urlFromBagKey, "urlFromBagKey");
        Data.DataNative dataNative = dataPtr.get();
        if (dataNative != null) {
            dataNative.getLength();
        }
        return (NetworkResponseKotlin.NetworkResponseKotlinNative) C1699g.d(p108ei.f.f57341a, new a(dataPtr, this, stringVectorNative, stringVectorNative2, z10, method, i10, urlFromBagKey, url, null));
    }
}
