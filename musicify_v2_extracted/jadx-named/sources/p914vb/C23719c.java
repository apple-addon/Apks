package p914vb;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import sb.C23150d;
import sb.InterfaceC23149c;

/* JADX INFO: renamed from: vb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23719c {

    /* JADX INFO: renamed from: a */
    public static final C23719c f79351a = new C23719c();

    /* JADX INFO: renamed from: vb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.icloud.ICloudBagProvider", m24904f = "ICloudExtensions.kt", m24905l = {99}, m24906m = "getUrl")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public String f79352a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f79353b;

        /* JADX INFO: renamed from: d */
        public int f79355d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f79353b = obj;
            this.f79355d |= Integer.MIN_VALUE;
            return C23719c.this.m30073b(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m30072a(AbstractC18775c abstractC18775c) {
        C23718b c23718b;
        if (abstractC18775c instanceof C23718b) {
            c23718b = (C23718b) abstractC18775c;
            int i10 = c23718b.f79350c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23718b.f79350c = i10 - Integer.MIN_VALUE;
            } else {
                c23718b = new C23718b(this, abstractC18775c);
            }
        } else {
            c23718b = new C23718b(this, abstractC18775c);
        }
        Object objMo29469a = c23718b.f79348a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23718b.f79350c;
        if (i11 == 0) {
            C8541r.m11034b(objMo29469a);
            Request requestBuild = new Request.Builder().setMethod(Request.Method.GET).setUri(Uri.parse("https://setup.icloud.com/configurations/init")).enableCache(true).build();
            requestBuild.getHeaders().set("X-MMe-Client-Info", C23721e.m30075b());
            Headers headers = requestBuild.getHeaders();
            String country = Locale.getDefault().getCountry();
            if (country == null || country.length() == 0) {
                country = "US";
            }
            headers.set("X-MMe-Country", country);
            requestBuild.getHeaders().set(AppleHeaderName.AcceptLanguage, C23721e.m30076c());
            C23150d.b bVar = C23150d.f77308a;
            InterfaceC23149c interfaceC23149cM29470a = C23150d.a.m29470a();
            c23718b.f79350c = 1;
            objMo29469a = interfaceC23149cM29470a.mo29469a(requestBuild, c23718b);
            if (objMo29469a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo29469a);
        }
        String json = ((Response) objMo29469a).bodyAsString();
        C19981l.m26525g(json, "json");
        Object objFromJson = new Gson().fromJson(json, (Class<Object>) C23717a.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (C23717a) objFromJson;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m30073b(String str, Continuation<? super String> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f79355d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f79355d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM30072a = aVar.f79353b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f79355d;
        if (i11 == 0) {
            C8541r.m11034b(objM30072a);
            aVar.f79352a = str;
            aVar.f79355d = 1;
            objM30072a = m30072a(aVar);
            if (objM30072a == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = aVar.f79352a;
            C8541r.m11034b(objM30072a);
        }
        return ((C23717a) objM30072a).m30071a(str);
    }
}
