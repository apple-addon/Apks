package ae;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import ne.C20856m;
import p750le.C20375o;
import p833qe.C22804a;

/* JADX INFO: renamed from: ae.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC8495e implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final C22804a f29474c = new C22804a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a */
    public final String f29475a;

    /* JADX INFO: renamed from: b */
    public final C20375o f29476b;

    public RunnableC8495e(String str) {
        C20856m.m27424e(str);
        this.f29475a = str;
        this.f29476b = new C20375o(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C22804a c22804a = f29474c;
        Status status = Status.f54258g;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f29475a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", AppleHeaderName.ContentTypeForm);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f54256e;
            } else {
                c22804a.m29127a("Unable to revoke access!", new Object[0]);
            }
            String str = "Response Code: " + responseCode;
            Object[] objArr = new Object[0];
            if (c22804a.f76007c <= 3) {
                c22804a.m29127a(str, objArr);
            }
        } catch (IOException e10) {
            c22804a.m29127a("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            c22804a.m29127a("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f29476b.m20344a(status);
    }
}
