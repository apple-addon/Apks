package p438vb;

import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p382sb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f77592a = new c();

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.operations.icloud.ICloudBagProvider", f = "ICloudExtensions.kt", l = {99}, m = "getUrl")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f77593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f77594b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77596d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f77594b = obj;
            this.f77596d |= Integer.MIN_VALUE;
            return c.this.b(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p150gi.c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f77591c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f77591c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objA = bVar.f77589a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f77591c;
        if (i11 == 0) {
            r.b(objA);
            Request requestBuild = new Request.Builder().setMethod(Request.Method.GET).setUri(Uri.parse("https://setup.icloud.com/configurations/init")).enableCache(true).build();
            requestBuild.getHeaders().set("X-MMe-Client-Info", e.b());
            Headers headers = requestBuild.getHeaders();
            String country = Locale.getDefault().getCountry();
            if (country == null || country.length() == 0) {
                country = "US";
            }
            headers.set("X-MMe-Country", country);
            requestBuild.getHeaders().set(AppleHeaderName.AcceptLanguage, e.c());
            d.b bVar2 = d.f75574a;
            p382sb.c cVarA = d.a.a();
            bVar.f77591c = 1;
            objA = cVarA.a(requestBuild, bVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        String json = ((Response) objA).bodyAsString();
        l.g(json, "json");
        Object objFromJson = new Gson().fromJson(json, (Class<Object>) p438vb.a.class);
        l.f(objFromJson, "fromJson(...)");
        return (p438vb.a) objFromJson;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, Continuation<? super String> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f77596d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f77596d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.f77594b;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f77596d;
        if (i11 == 0) {
            r.b(objA);
            aVar.f77593a = str;
            aVar.f77596d = 1;
            objA = a(aVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = aVar.f77593a;
            r.b(objA);
        }
        return ((p438vb.a) objA).a(str);
    }
}
