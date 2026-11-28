package bh;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import org.json.JSONObject;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: bh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.RemoteSettingsFetcher$doConfigFetch$2", m24904f = "RemoteSettingsFetcher.kt", m24905l = {68, 70, 73}, m24906m = "invokeSuspend")
public final class C10041c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f36729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10042d f36730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36731c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10040b.b f36732d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C10040b.c f36733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10041c(C10042d c10042d, Map map, C10040b.b bVar, C10040b.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f36730b = c10042d;
        this.f36731c = map;
        this.f36732d = bVar;
        this.f36733e = cVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C10040b.b bVar = this.f36732d;
        C10040b.c cVar = this.f36733e;
        return new C10041c(this.f36730b, this.f36731c, bVar, cVar, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10041c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c9, code lost:
    
        if (r2.invoke(r9, r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dc, code lost:
    
        if (r2.invoke(r1, r8) == r0) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.String] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f36729a;
        C10040b.c cVar = this.f36733e;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                URLConnection uRLConnectionOpenConnection = C10042d.m14309a(this.f36730b).openConnection();
                C19981l.m26523e(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", AppleHeaderName.ContentTypeApplicationJson);
                for (Map.Entry entry : this.f36731c.entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb2 = new StringBuilder();
                    C19964F c19964f = new C19964F();
                    while (true) {
                        ?? line = bufferedReader.readLine();
                        c19964f.f64587a = line;
                        if (line == 0) {
                            break;
                        }
                        sb2.append((String) line);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    JSONObject jSONObject = new JSONObject(sb2.toString());
                    C10040b.b bVar = this.f36732d;
                    this.f36729a = 1;
                    if (bVar.invoke(jSONObject, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    String str = "Bad response code: " + responseCode;
                    this.f36729a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2 && i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = e10.toString();
            }
            this.f36729a = 3;
        }
        return Unit.f64582a;
    }
}
