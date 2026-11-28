package p049C5;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import p071D5.C0786c;

/* JADX INFO: renamed from: C5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0562b {

    /* JADX INFO: renamed from: a */
    public final ArrayList f1906a;

    /* JADX INFO: renamed from: C5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a */
        public C0786c f1907a;

        @Override // p049C5.C0562b.b
        /* JADX INFO: renamed from: a */
        public final WebResourceResponse mo1102a(String str) {
            try {
                C0786c c0786c = this.f1907a;
                c0786c.getClass();
                String strSubstring = (str.length() <= 1 || str.charAt(0) != '/') ? str : str.substring(1);
                InputStream inputStreamOpen = c0786c.f2666a.getAssets().open(strSubstring, 2);
                if (strSubstring.endsWith(".svgz")) {
                    inputStreamOpen = new GZIPInputStream(inputStreamOpen);
                }
                String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
                if (strGuessContentTypeFromName == null) {
                    strGuessContentTypeFromName = AppleHeaderName.ContentTypePlainText;
                }
                return new WebResourceResponse(strGuessContentTypeFromName, null, inputStreamOpen);
            } catch (IOException unused) {
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    /* JADX INFO: renamed from: C5.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        WebResourceResponse mo1102a(String str);
    }

    /* JADX INFO: renamed from: C5.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final String f1908a;

        /* JADX INFO: renamed from: b */
        public final String f1909b;

        /* JADX INFO: renamed from: c */
        public final b f1910c;

        public c(String str, b bVar) {
            if (str.isEmpty() || str.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f1908a = "groupactivities.apple.com";
            this.f1909b = str;
            this.f1910c = bVar;
        }
    }

    public C0562b(ArrayList arrayList) {
        this.f1906a = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final WebResourceResponse m1101a(Uri uri) {
        b bVar;
        String str;
        Iterator it = this.f1906a.iterator();
        do {
            bVar = null;
            if (!it.hasNext()) {
                return null;
            }
            c cVar = (c) it.next();
            cVar.getClass();
            boolean zEquals = uri.getScheme().equals("http");
            str = cVar.f1909b;
            if (!zEquals && ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(cVar.f1908a) && uri.getPath().startsWith(str))) {
                bVar = cVar.f1910c;
            }
        } while (bVar == null);
        return bVar.mo1102a(uri.getPath().replaceFirst(str, ""));
    }
}
