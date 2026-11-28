package Re;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1981t0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f18116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1976s0 f18118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f18120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1962p0 f18121f;

    public RunnableC1981t0(C1962p0 c1962p0, String str, URL url, byte[] bArr, Map<String, String> map, InterfaceC1976s0 interfaceC1976s0) {
        this.f18121f = c1962p0;
        C5538m.e(str);
        C5538m.h(url);
        this.f18116a = url;
        this.f18117b = bArr;
        this.f18118c = interfaceC1976s0;
        this.f18119d = str;
        this.f18120e = map;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        IOException iOException;
        Map<String, List<String>> map;
        OutputStream outputStream2;
        int responseCode;
        ?? r16;
        int i10;
        String str = this.f18119d;
        C1962p0 c1962p0 = this.f18121f;
        O0 o10 = c1962p0.f18141a.f17601k;
        R0.h(o10);
        o10.u();
        OutputStream outputStream3 = null;
        try {
            URL url = this.f18116a;
            synchronized (C4609h0.class) {
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map<String, String> map2 = this.f18120e;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                byte[] bArr = this.f18117b;
                if (bArr != null) {
                    byte[] bArrT = c1962p0.h().T(bArr);
                    c1962p0.j().f17987H.a(Integer.valueOf(bArrT.length), "Uploading data. size");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", AppleHeaderName.ContentTypeGzip);
                    httpURLConnection.setFixedLengthStreamingMode(bArrT.length);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArrT);
                        outputStream.close();
                    } catch (IOException e10) {
                        iOException = e10;
                        map = null;
                        responseCode = 0;
                        outputStream3 = outputStream;
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e11) {
                                c1962p0.j().f17991f.c("Error closing HTTP compressed POST connection output stream. appId", C1947m0.m(str), e11);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, responseCode, iOException, null, map));
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream2 = null;
                        i10 = 0;
                        r16 = outputStream2;
                        Throwable th3 = th;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e12) {
                                c1962p0.j().f17991f.c("Error closing HTTP compressed POST connection output stream. appId", C1947m0.m(str), e12);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, i10, null, null, r16));
                        throw th3;
                    }
                }
                responseCode = httpURLConnection.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    try {
                        byte[] bArrQ = C1962p0.q(httpURLConnection);
                        httpURLConnection.disconnect();
                        c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, responseCode, null, bArrQ, headerFields));
                    } catch (IOException e13) {
                        e = e13;
                        map = headerFields;
                        iOException = e;
                        if (outputStream3 != null) {
                            outputStream3.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, responseCode, iOException, null, map));
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = null;
                        i10 = responseCode;
                        r16 = headerFields;
                        Throwable th5 = th;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, i10, null, null, r16));
                        throw th5;
                    }
                } catch (IOException e14) {
                    e = e14;
                    map = null;
                } catch (Throwable th6) {
                    th = th6;
                    outputStream = null;
                    r16 = 0;
                    i10 = responseCode;
                }
            } catch (IOException e15) {
                iOException = e15;
                map = null;
                responseCode = 0;
                if (outputStream3 != null) {
                    outputStream3.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, responseCode, iOException, null, map));
            } catch (Throwable th7) {
                th = th7;
                outputStream = null;
                outputStream2 = outputStream;
                i10 = 0;
                r16 = outputStream2;
                Throwable th8 = th;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c1962p0.k().r(new RunnableC1971r0(this.f18119d, this.f18118c, i10, null, null, r16));
                throw th8;
            }
        } catch (IOException e16) {
            iOException = e16;
            httpURLConnection = null;
            map = null;
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
            outputStream = null;
        }
    }
}
