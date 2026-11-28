package com.apple.android.music;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.InterfaceC10494c;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p149Gj.C1731v;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: com.apple.android.music.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10602X0 implements InterfaceC10494c {

    /* JADX INFO: renamed from: a */
    public final String f39403a = C10602X0.class.getSimpleName();

    /* JADX INFO: renamed from: com.apple.android.music.X0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.SSNetworkProvider$sendRequest$1", m24904f = "SSNetworkProvider.kt", m24905l = {58}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39404a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Data.DataPtr f39405b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C10602X0 f39406c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ StringVector.StringVectorNative f39407d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StringVector.StringVectorNative f39408e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f39409f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f39410g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ int f39411h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f39412j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f39413k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Data.DataPtr dataPtr, C10602X0 c10602x0, StringVector.StringVectorNative stringVectorNative, StringVector.StringVectorNative stringVectorNative2, boolean z10, String str, int i10, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39405b = dataPtr;
            this.f39406c = c10602x0;
            this.f39407d = stringVectorNative;
            this.f39408e = stringVectorNative2;
            this.f39409f = z10;
            this.f39410g = str;
            this.f39411h = i10;
            this.f39412j = str2;
            this.f39413k = str3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39405b, this.f39406c, this.f39407d, this.f39408e, this.f39409f, this.f39410g, this.f39411h, this.f39412j, this.f39413k, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C23313f c23313f;
            Data.DataPtr dataPtrCreate;
            Object objM29616a;
            Data.DataPtr dataPtr = this.f39405b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39404a;
            boolean z10 = this.f39409f;
            C10602X0 c10602x0 = this.f39406c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    byte[] bytes = (dataPtr.get() == null || dataPtr.get().toBytes() == null) ? new byte[0] : dataPtr.get().toBytes();
                    StringVector.StringVectorNative stringVectorNative = this.f39407d;
                    StringVector.StringVectorNative stringVectorNative2 = this.f39408e;
                    c10602x0.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long size = stringVectorNative.size();
                    for (long j10 = 0; j10 < size; j10++) {
                        String str = stringVectorNative.get(j10);
                        String str2 = stringVectorNative2.get(j10);
                        C19981l.m26522d(str);
                        C19981l.m26522d(str2);
                        linkedHashMap.put(str, str2);
                    }
                    AbstractC23310c.a aVar = new AbstractC23310c.a();
                    Request.Builder builder = aVar.f77943j;
                    String str3 = this.f39410g;
                    int i11 = this.f39411h;
                    String str4 = this.f39412j;
                    String str5 = this.f39413k;
                    aVar.m29622e(C10602X0.m15219c(c10602x0, str3));
                    if (str4.length() > 0) {
                        aVar.f77934a = str4;
                    } else {
                        aVar.m29623f(str5);
                    }
                    aVar.m29621d(linkedHashMap);
                    aVar.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
                    C19981l.m26522d(bytes);
                    aVar.m29619b(bytes);
                    if (i11 > 0) {
                        builder.setReadTimeout(i11 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    }
                    if (z10) {
                        builder.streamMode();
                    }
                    C23309b c23309bM29618a = aVar.m29618a();
                    this.f39404a = 1;
                    objM29616a = AbstractC23310c.m29616a(c23309bM29618a, this);
                    if (objM29616a == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    objM29616a = obj;
                }
                c23313f = (C23313f) objM29616a;
            } catch (Exception unused) {
                String str6 = c10602x0.f39403a;
                Request requestBuild = new Request.Builder().build();
                Response response = new Response();
                response.setStatusCode(-1);
                c23313f = new C23313f(requestBuild, response);
            }
            int statusCode = c23313f.f77956b.getStatusCode();
            B b10 = c23313f.f77956b;
            if (statusCode == -1) {
                dataPtrCreate = Data.DataPtr.create(new byte[0], 0, true);
            } else if (z10) {
                try {
                    dataPtrCreate = C10602X0.m15218b(c10602x0, b10);
                } catch (Exception unused2) {
                    String str7 = c10602x0.f39403a;
                    b10.setStatusCode(-1);
                    dataPtrCreate = Data.DataPtr.create(new byte[0], 0, true);
                }
            } else {
                dataPtrCreate = Data.DataPtr.create(b10.getBody(), b10.getBody().length, true);
            }
            return new NetworkResponseKotlin.NetworkResponseKotlinNative(b10.getStatusCode(), dataPtrCreate, C10056H.m14330y(b10.getHeaders()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX INFO: renamed from: b */
    public static final Data.DataPtr m15218b(C10602X0 c10602x0, Response response) {
        int iIntValue;
        Integer numM2967q;
        c10602x0.getClass();
        String str = response.getHeaders().get("Content-Length");
        if (str == null || (numM2967q = C1731v.m2967q(str)) == null) {
            iIntValue = 65536;
        } else {
            if (numM2967q.intValue() <= 0) {
                numM2967q = null;
            }
            if (numM2967q != null) {
                iIntValue = numM2967q.intValue();
            } else {
                iIntValue = 65536;
            }
        }
        InputStream inputStreamBodyAsInputStream = response.bodyAsInputStream();
        try {
            Data.DataPtr dataPtrCreate = Data.DataPtr.create(iIntValue);
            try {
                byte[] bArr = new byte[C16311C.DEFAULT_BUFFER_SEGMENT_SIZE];
                while (true) {
                    int i10 = inputStreamBodyAsInputStream.read(bArr, 0, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
                    if (i10 < 0) {
                        C0354c.m563g(inputStreamBodyAsInputStream, null);
                        C19981l.m26524f(dataPtrCreate, "use(...)");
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
                C0354c.m563g(inputStreamBodyAsInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Request.Method m15219c(C10602X0 c10602x0, String str) {
        c10602x0.getClass();
        Locale ROOT = Locale.ROOT;
        C19981l.m26524f(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("get")) {
            return Request.Method.GET;
        }
        if (lowerCase.equals("post")) {
            return Request.Method.POST;
        }
        throw new RuntimeException("Not Implemented yet");
    }

    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.InterfaceC10494c
    /* JADX INFO: renamed from: a */
    public final NetworkResponseKotlin.NetworkResponseKotlinNative mo15059a(String method, String url, String urlFromBagKey, Data.DataPtr dataPtr, StringVector.StringVectorNative stringVectorNative, StringVector.StringVectorNative stringVectorNative2, int i10, boolean z10) {
        C19981l.m26525g(method, "method");
        C19981l.m26525g(url, "url");
        C19981l.m26525g(urlFromBagKey, "urlFromBagKey");
        Data.DataNative dataNative = dataPtr.get();
        if (dataNative != null) {
            dataNative.getLength();
        }
        return (NetworkResponseKotlin.NetworkResponseKotlinNative) C4101g.m6222d(C18311f.f58862a, new a(dataPtr, this, stringVectorNative, stringVectorNative2, z10, method, i10, urlFromBagKey, url, null));
    }
}
