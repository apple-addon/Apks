package Re;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: Re.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1962p0 extends Y3 {
    public static byte[] q(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th2;
        }
    }

    @Override // Re.Y3
    public final boolean o() {
        return false;
    }

    public final void p(String str, a4 a4Var, com.google.android.gms.internal.measurement.N1 n10, InterfaceC1976s0 interfaceC1976s0) {
        C1962p0 c1962p0;
        String str2;
        String str3 = a4Var.f17703a;
        g();
        m();
        try {
            URL url = new URI(str3).toURL();
            h();
            byte[] bArrJ = n10.j();
            O0 o0K = k();
            Map<String, String> map = a4Var.f17704b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            c1962p0 = this;
            str2 = str;
            try {
                o0K.p(new RunnableC1981t0(c1962p0, str2, url, bArrJ, map, interfaceC1976s0));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                C1947m0 c1947m0J = c1962p0.j();
                c1947m0J.f17991f.c("Failed to parse URL. Not uploading MeasurementBatch. appId", C1947m0.m(str2), str3);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c1962p0 = this;
            str2 = str;
        }
    }

    public final boolean r() {
        m();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f18141a.f17583a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
