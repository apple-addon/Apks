package p371Re;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import ne.C20856m;

/* JADX INFO: renamed from: Re.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5357t0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final URL f18351a;

    /* JADX INFO: renamed from: b */
    public final byte[] f18352b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5351s0 f18353c;

    /* JADX INFO: renamed from: d */
    public final String f18354d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f18355e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5333p0 f18356f;

    public RunnableC5357t0(C5333p0 c5333p0, String str, URL url, byte[] bArr, Map<String, String> map, InterfaceC5351s0 interfaceC5351s0) {
        this.f18356f = c5333p0;
        C20856m.m27424e(str);
        C20856m.m27427h(url);
        this.f18351a = url;
        this.f18352b = bArr;
        this.f18353c = interfaceC5351s0;
        this.f18354d = str;
        this.f18355e = map;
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
        String str = this.f18354d;
        C5333p0 c5333p0 = this.f18356f;
        C5184O0 c5184o0 = c5333p0.f18376a.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7529u();
        OutputStream outputStream3 = null;
        try {
            URL url = this.f18351a;
            synchronized (C17167h0.class) {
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
                Map<String, String> map2 = this.f18355e;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                byte[] bArr = this.f18352b;
                if (bArr != null) {
                    byte[] bArrM7777T = c5333p0.m7604h().m7777T(bArr);
                    c5333p0.mo7589j().f18220H.m7867a(Integer.valueOf(bArrM7777T.length), "Uploading data. size");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", AppleHeaderName.ContentTypeGzip);
                    httpURLConnection.setFixedLengthStreamingMode(bArrM7777T.length);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArrM7777T);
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
                                c5333p0.mo7589j().f18224f.m7869c("Error closing HTTP compressed POST connection output stream. appId", C5315m0.m7789m(str), e11);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, responseCode, iOException, null, map));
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
                                c5333p0.mo7589j().f18224f.m7869c("Error closing HTTP compressed POST connection output stream. appId", C5315m0.m7789m(str), e12);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, i10, null, null, r16));
                        throw th3;
                    }
                }
                responseCode = httpURLConnection.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    try {
                        byte[] bArrM7933q = C5333p0.m7933q(httpURLConnection);
                        httpURLConnection.disconnect();
                        c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, responseCode, null, bArrM7933q, headerFields));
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
                        c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, responseCode, iOException, null, map));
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
                        c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, i10, null, null, r16));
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
                c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, responseCode, iOException, null, map));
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
                c5333p0.mo7590k().m7526r(new RunnableC5345r0(this.f18354d, this.f18353c, i10, null, null, r16));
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
