package p371Re;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.C17023N1;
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

/* JADX INFO: renamed from: Re.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5333p0 extends AbstractC5236Y3 {
    /* JADX INFO: renamed from: q */
    public static byte[] m7933q(HttpURLConnection httpURLConnection) throws IOException {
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

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7934p(String str, C5247a4 c5247a4, C17023N1 c17023n1, InterfaceC5351s0 interfaceC5351s0) {
        C5333p0 c5333p0;
        String str2;
        String str3 = c5247a4.f17932a;
        mo7517g();
        m7639m();
        try {
            URL url = new URI(str3).toURL();
            m7604h();
            byte[] bArrM21248j = c17023n1.m21248j();
            C5184O0 c5184o0Mo7590k = mo7590k();
            Map<String, String> map = c5247a4.f17933b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            c5333p0 = this;
            str2 = str;
            try {
                c5184o0Mo7590k.m7524p(new RunnableC5357t0(c5333p0, str2, url, bArrM21248j, map, interfaceC5351s0));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                C5315m0 c5315m0Mo7589j = c5333p0.mo7589j();
                c5315m0Mo7589j.f18224f.m7869c("Failed to parse URL. Not uploading MeasurementBatch. appId", C5315m0.m7789m(str2), str3);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c5333p0 = this;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m7935r() {
        m7639m();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f18376a.f17811a.getSystemService("connectivity");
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
