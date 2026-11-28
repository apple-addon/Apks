package C5;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1910a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0018b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D5.c f1911a;

        @Override // C5.b.InterfaceC0018b
        public final WebResourceResponse a(String str) {
            try {
                D5.c cVar = this.f1911a;
                cVar.getClass();
                String strSubstring = (str.length() <= 1 || str.charAt(0) != '/') ? str : str.substring(1);
                InputStream inputStreamOpen = cVar.f2664a.getAssets().open(strSubstring, 2);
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

    /* JADX INFO: renamed from: C5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0018b {
        WebResourceResponse a(String str);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC0018b f1914c;

        public c(String str, InterfaceC0018b interfaceC0018b) {
            if (str.isEmpty() || str.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f1912a = "groupactivities.apple.com";
            this.f1913b = str;
            this.f1914c = interfaceC0018b;
        }
    }

    public b(ArrayList arrayList) {
        this.f1910a = arrayList;
    }

    public final WebResourceResponse a(Uri uri) {
        InterfaceC0018b interfaceC0018b;
        String str;
        Iterator it = this.f1910a.iterator();
        do {
            interfaceC0018b = null;
            if (!it.hasNext()) {
                return null;
            }
            c cVar = (c) it.next();
            cVar.getClass();
            boolean zEquals = uri.getScheme().equals("http");
            str = cVar.f1913b;
            if (!zEquals && ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(cVar.f1912a) && uri.getPath().startsWith(str))) {
                interfaceC0018b = cVar.f1914c;
            }
        } while (interfaceC0018b == null);
        return interfaceC0018b.a(uri.getPath().replaceFirst(str, ""));
    }
}
