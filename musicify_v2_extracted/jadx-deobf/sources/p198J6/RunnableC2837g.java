package p198J6;

import android.net.Network;
import android.os.Handler;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15597y;
import com.apple.android.music.utils.RunnableC15488E;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;

/* JADX INFO: renamed from: J6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2837g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9296c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9297d;

    public /* synthetic */ RunnableC2837g(Object obj, Object obj2, Object obj3, int i10) {
        this.f9294a = i10;
        this.f9295b = obj;
        this.f9296c = obj2;
        this.f9297d = obj3;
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
        switch (this.f9294a) {
            case 0:
                ((C2847q) this.f9295b).m4693a((List) this.f9296c, (CollectionItemView) this.f9297d);
                return;
            default:
                Network network = (Network) this.f9295b;
                String str = (String) this.f9296c;
                C15597y c15597y = (C15597y) this.f9297d;
                ?? r10 = 0;
                BufferedReader bufferedReader = null;
                HttpURLConnection httpURLConnection = null;
                try {
                    try {
                        URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
                        C19981l.m26523e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
                        try {
                            httpURLConnection2.setDoOutput(true);
                            httpURLConnection2.setConnectTimeout(4000);
                            httpURLConnection2.setReadTimeout(4000);
                            httpURLConnection2.setRequestMethod("POST");
                            httpURLConnection2.setRequestProperty("SOAPAction", "ValidateMobile");
                            httpURLConnection2.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
                            String str2 = c15597y.f52862q;
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                            String str3 = c15597y.f52862q;
                            C19981l.m26522d(str3);
                            byte[] bytes = str3.getBytes(C1711b.f5563b);
                            C19981l.m26524f(bytes, "getBytes(...)");
                            bufferedOutputStream.write(bytes);
                            bufferedOutputStream.flush();
                            int responseCode = httpURLConnection2.getResponseCode();
                            c15597y.f52861p = responseCode;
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
                            c15597y.f52862q = sb2.toString();
                            Handler handler = c15597y.f52851f;
                            RunnableC15488E runnableC15488E = new RunnableC15488E(c15597y);
                            handler.postDelayed(runnableC15488E, 500L);
                            httpURLConnection2.disconnect();
                            r10 = runnableC15488E;
                        } catch (Exception e10) {
                            e = e10;
                            httpURLConnection = httpURLConnection2;
                            e.getMessage();
                            c15597y.getClass();
                            c15597y.f52861p = 900;
                            c15597y.m19489c();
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
                } catch (Exception e11) {
                    e = e11;
                }
                return;
        }
    }
}
