package p016Ag;

import android.util.Log;
import com.google.android.exoplayer2.C16311C;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p000A.C0002c;
import p195J3.C2495e;
import p935wg.C24701e;
import p935wg.C24702f;
import p935wg.C24705i;

/* JADX INFO: renamed from: Ag.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0133a {

    /* JADX INFO: renamed from: a */
    public final String f458a;

    /* JADX INFO: renamed from: b */
    public final HashMap f459b;

    /* JADX INFO: renamed from: c */
    public final HashMap f460c = new HashMap();

    public C0133a(String str, HashMap map) {
        this.f458a = str;
        this.f459b = map;
    }

    /* JADX INFO: renamed from: a */
    public static String m307a(String str, HashMap map) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb2.append((String) entry.getKey());
        sb2.append("=");
        sb2.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), C16311C.UTF8_NAME) : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb2.append("&");
            sb2.append((String) entry2.getKey());
            sb2.append("=");
            sb2.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), C16311C.UTF8_NAME) : "");
        }
        String string = sb2.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return C2495e.m3980a(str, "?", string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return C0002c.m10d(str, string);
    }

    /* JADX INFO: renamed from: b */
    public final C0134b m308b() throws Throwable {
        Throwable th2;
        HttpsURLConnection httpsURLConnection;
        C24705i.a aVar = C24705i.f84181d;
        aVar.getClass();
        C24705i.a.m30705a(new C24701e(0, aVar, C24705i.a.class, "isBlockingThread", "isBlockingThread()Z", 0), C24702f.f84179a);
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            String strM307a = m307a(this.f458a, this.f459b);
            Log.isLoggable("FirebaseCrashlytics", 2);
            httpsURLConnection = (HttpsURLConnection) new URL(strM307a).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : this.f460c.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, C16311C.UTF8_NAME));
                        char[] cArr = new char[C16311C.ROLE_FLAG_EASY_TO_READ];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int i10 = bufferedReader.read(cArr);
                            if (i10 == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, i10);
                        }
                        string = sb2.toString();
                    } catch (Throwable th3) {
                        th2 = th3;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection == null) {
                            throw th2;
                        }
                        httpsURLConnection.disconnect();
                        throw th2;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                C0134b c0134b = new C0134b();
                c0134b.f461a = responseCode;
                c0134b.f462b = string;
                return c0134b;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            httpsURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m309c(String str, String str2) {
        this.f460c.put(str, str2);
    }
}
