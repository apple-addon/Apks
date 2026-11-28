package p371Re;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import ne.C20856m;

/* JADX INFO: renamed from: Re.y2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5388y2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final URL f18467a;

    /* JADX INFO: renamed from: b */
    public final byte[] f18468b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5365u2 f18469c;

    /* JADX INFO: renamed from: d */
    public final String f18470d;

    /* JADX INFO: renamed from: e */
    public final HashMap f18471e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5377w2 f18472f;

    public RunnableC5388y2(C5377w2 c5377w2, String str, URL url, byte[] bArr, HashMap map, InterfaceC5365u2 interfaceC5365u2) {
        this.f18472f = c5377w2;
        C20856m.m27424e(str);
        this.f18467a = url;
        this.f18468b = bArr;
        this.f18469c = interfaceC5365u2;
        this.f18470d = str;
        this.f18471e = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m8014a(int i10, IOException iOException, byte[] bArr, Map map) {
        C5184O0 c5184o0Mo7590k = this.f18472f.mo7590k();
        RunnableC5383x2 runnableC5383x2 = new RunnableC5383x2();
        runnableC5383x2.f18444a = this;
        runnableC5383x2.f18445b = i10;
        runnableC5383x2.f18446c = iOException;
        runnableC5383x2.f18447d = bArr;
        runnableC5383x2.f18448e = map;
        c5184o0Mo7590k.m7526r(runnableC5383x2);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        Map<String, List<String>> map;
        Map<String, List<String>> map2;
        String str = this.f18470d;
        C5377w2 c5377w2 = this.f18472f;
        C5184O0 c5184o0 = c5377w2.f18376a.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7529u();
        int responseCode = 0;
        try {
            URL url = this.f18467a;
            try {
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
                    try {
                        HashMap map3 = this.f18471e;
                        if (map3 != null) {
                            for (Map.Entry entry : map3.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        byte[] bArr = this.f18468b;
                        if (bArr != null) {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(bArr);
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                c5377w2.mo7589j().f18220H.m7867a(Integer.valueOf(byteArray.length), "Uploading data. size");
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.addRequestProperty("Content-Encoding", AppleHeaderName.ContentTypeGzip);
                                httpURLConnection.setFixedLengthStreamingMode(byteArray.length);
                                httpURLConnection.connect();
                                OutputStream outputStream3 = httpURLConnection.getOutputStream();
                                try {
                                    outputStream3.write(byteArray);
                                    outputStream3.close();
                                } catch (IOException e10) {
                                    outputStream2 = outputStream3;
                                    e = e10;
                                    map = null;
                                    if (outputStream2 != null) {
                                        try {
                                            outputStream2.close();
                                        } catch (IOException e11) {
                                            c5377w2.mo7589j().f18224f.m7869c("Error closing HTTP compressed POST connection output stream. appId", C5315m0.m7789m(str), e11);
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    m8014a(responseCode, e, null, map);
                                } catch (Throwable th2) {
                                    outputStream = outputStream3;
                                    th = th2;
                                    map2 = null;
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException e12) {
                                            c5377w2.mo7589j().f18224f.m7869c("Error closing HTTP compressed POST connection output stream. appId", C5315m0.m7789m(str), e12);
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    m8014a(responseCode, null, null, map2);
                                    throw th;
                                }
                            } catch (IOException e13) {
                                c5377w2.mo7589j().f18224f.m7867a(e13, "Failed to gzip post request content");
                                throw e13;
                            }
                        }
                        responseCode = httpURLConnection.getResponseCode();
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            byte[] bArrM7980m = C5377w2.m7980m(httpURLConnection);
                            httpURLConnection.disconnect();
                            m8014a(responseCode, null, bArrM7980m, headerFields);
                        } catch (IOException e14) {
                            map = headerFields;
                            e = e14;
                            outputStream2 = null;
                            if (outputStream2 != null) {
                                outputStream2.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m8014a(responseCode, e, null, map);
                        } catch (Throwable th3) {
                            map2 = headerFields;
                            th = th3;
                            outputStream = null;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m8014a(responseCode, null, null, map2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = null;
                        map2 = outputStream;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m8014a(responseCode, null, null, map2);
                        throw th;
                    }
                } catch (IOException e15) {
                    e = e15;
                    outputStream2 = null;
                    map = outputStream2;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    m8014a(responseCode, e, null, map);
                }
            } catch (IOException e16) {
                e = e16;
                httpURLConnection = null;
                outputStream2 = null;
                map = outputStream2;
                if (outputStream2 != null) {
                    outputStream2.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                m8014a(responseCode, e, null, map);
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = null;
                outputStream = null;
                map2 = outputStream;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                m8014a(responseCode, null, null, map2);
                throw th;
            }
        } catch (IOException e17) {
            e = e17;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
