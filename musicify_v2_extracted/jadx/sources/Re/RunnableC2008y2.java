package Re;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.internal.measurement.C4609h0;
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
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC2008y2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f18231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1988u2 f18233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f18235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1998w2 f18236f;

    public RunnableC2008y2(C1998w2 c1998w2, String str, URL url, byte[] bArr, HashMap map, InterfaceC1988u2 interfaceC1988u2) {
        this.f18236f = c1998w2;
        C5538m.e(str);
        this.f18231a = url;
        this.f18232b = bArr;
        this.f18233c = interfaceC1988u2;
        this.f18234d = str;
        this.f18235e = map;
    }

    public final void a(int i10, IOException iOException, byte[] bArr, Map map) {
        O0 o0K = this.f18236f.k();
        RunnableC2003x2 runnableC2003x2 = new RunnableC2003x2();
        runnableC2003x2.f18208a = this;
        runnableC2003x2.f18209b = i10;
        runnableC2003x2.f18210c = iOException;
        runnableC2003x2.f18211d = bArr;
        runnableC2003x2.f18212e = map;
        o0K.r(runnableC2003x2);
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
        String str = this.f18234d;
        C1998w2 c1998w2 = this.f18236f;
        O0 o10 = c1998w2.f18141a.f17601k;
        R0.h(o10);
        o10.u();
        int responseCode = 0;
        try {
            URL url = this.f18231a;
            try {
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
                    try {
                        HashMap map3 = this.f18235e;
                        if (map3 != null) {
                            for (Map.Entry entry : map3.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        byte[] bArr = this.f18232b;
                        if (bArr != null) {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(bArr);
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                c1998w2.j().f17987H.a(Integer.valueOf(byteArray.length), "Uploading data. size");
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
                                            c1998w2.j().f17991f.c("Error closing HTTP compressed POST connection output stream. appId", C1947m0.m(str), e11);
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    a(responseCode, e, null, map);
                                } catch (Throwable th2) {
                                    outputStream = outputStream3;
                                    th = th2;
                                    map2 = null;
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException e12) {
                                            c1998w2.j().f17991f.c("Error closing HTTP compressed POST connection output stream. appId", C1947m0.m(str), e12);
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    a(responseCode, null, null, map2);
                                    throw th;
                                }
                            } catch (IOException e13) {
                                c1998w2.j().f17991f.a(e13, "Failed to gzip post request content");
                                throw e13;
                            }
                        }
                        responseCode = httpURLConnection.getResponseCode();
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            byte[] bArrM = C1998w2.m(httpURLConnection);
                            httpURLConnection.disconnect();
                            a(responseCode, null, bArrM, headerFields);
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
                            a(responseCode, e, null, map);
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
                            a(responseCode, null, null, map2);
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
                        a(responseCode, null, null, map2);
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
                    a(responseCode, e, null, map);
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
                a(responseCode, e, null, map);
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
                a(responseCode, null, null, map2);
                throw th;
            }
        } catch (IOException e17) {
            e = e17;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
