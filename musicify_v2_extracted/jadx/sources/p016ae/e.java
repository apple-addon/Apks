package p016ae;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import p245le.C5410o;
import p283ne.C5538m;
import p343qe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f29060c = new a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5410o f29062b;

    public e(String str) {
        C5538m.e(str);
        this.f29061a = str;
        this.f29062b = new C5410o(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = f29060c;
        Status status = Status.f52824g;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f29061a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", AppleHeaderName.ContentTypeForm);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f52822e;
            } else {
                aVar.a("Unable to revoke access!", new Object[0]);
            }
            String str = "Response Code: " + responseCode;
            Object[] objArr = new Object[0];
            if (aVar.f74294c <= 3) {
                aVar.a(str, objArr);
            }
        } catch (IOException e10) {
            aVar.a("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            aVar.a("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f29062b.a(status);
    }
}
