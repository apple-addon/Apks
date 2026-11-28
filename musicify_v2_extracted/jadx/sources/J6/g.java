package J6;

import Gj.C1150b;
import android.net.Network;
import android.os.Handler;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C4184y;
import com.apple.android.music.utils.E;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9186d;

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i10) {
        this.f9183a = i10;
        this.f9184b = obj;
        this.f9185c = obj2;
        this.f9186d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f9183a) {
            case 0:
                ((q) this.f9184b).a((List) this.f9185c, (CollectionItemView) this.f9186d);
                return;
            default:
                Network network = (Network) this.f9184b;
                String str = (String) this.f9185c;
                C4184y c4184y = (C4184y) this.f9186d;
                ?? r10 = 0;
                BufferedReader bufferedReader = null;
                HttpURLConnection httpURLConnection = null;
                try {
                    try {
                        URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
                        kotlin.jvm.internal.l.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
                        try {
                            httpURLConnection2.setDoOutput(true);
                            httpURLConnection2.setConnectTimeout(4000);
                            httpURLConnection2.setReadTimeout(4000);
                            httpURLConnection2.setRequestMethod("POST");
                            httpURLConnection2.setRequestProperty("SOAPAction", "ValidateMobile");
                            httpURLConnection2.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
                            String str2 = c4184y.f51478q;
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                            String str3 = c4184y.f51478q;
                            kotlin.jvm.internal.l.d(str3);
                            byte[] bytes = str3.getBytes(C1150b.f5517b);
                            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                            bufferedOutputStream.write(bytes);
                            bufferedOutputStream.flush();
                            int responseCode = httpURLConnection2.getResponseCode();
                            c4184y.f51477p = responseCode;
                            if (200 <= responseCode && responseCode <= 299) {
                                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                            } else if (httpURLConnection2.getErrorStream() != null) {
                                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getErrorStream()));
                            }
                            StringBuilder sb2 = new StringBuilder();
                            if (bufferedReader != null) {
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        sb2.append(line);
                                    }
                                }
                            }
                            c4184y.f51478q = sb2.toString();
                            Handler handler = c4184y.f51468f;
                            E e10 = new E(c4184y);
                            handler.postDelayed(e10, 500L);
                            httpURLConnection2.disconnect();
                            r10 = e10;
                        } catch (Exception e11) {
                            e = e11;
                            httpURLConnection = httpURLConnection2;
                            e.getMessage();
                            c4184y.getClass();
                            c4184y.f51477p = 900;
                            c4184y.c();
                            r10 = httpURLConnection;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                r10 = httpURLConnection;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = httpURLConnection2;
                            if (r10 != 0) {
                                r10.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
                return;
        }
    }
}
