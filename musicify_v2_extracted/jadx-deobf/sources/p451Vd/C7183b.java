package p451Vd;

import android.net.Uri;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import p000A.C0002c;

/* JADX INFO: renamed from: Vd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7183b extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HashMap f24486a;

    public C7183b(HashMap map) {
        this.f24486a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        HashMap map = this.f24486a;
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string = builderBuildUpon.build().toString();
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode < 200 || responseCode >= 300) {
                        new StringBuilder(String.valueOf(string).length() + 65);
                    }
                } finally {
                    httpURLConnection.disconnect();
                }
            } catch (IOException | RuntimeException e10) {
                new StringBuilder(C0002c.m9c(C0002c.m9c(27, string), e10.getMessage()));
            }
        } catch (IndexOutOfBoundsException e11) {
            new StringBuilder(C0002c.m9c(C0002c.m9c(32, string), e11.getMessage()));
        }
    }
}
