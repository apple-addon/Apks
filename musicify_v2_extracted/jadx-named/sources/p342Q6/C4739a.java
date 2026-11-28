package p342Q6;

import android.content.Context;
import android.os.Environment;
import com.apple.android.mediaservices.javanative.FilePath;
import com.apple.android.mediaservices.javanative.content.ContentBundle;
import com.apple.android.music.R;
import java.io.File;
import p133G3.C1491f;
import p195J3.C2446B;
import p195J3.C2495e;
import p893u6.C23422a;

/* JADX INFO: renamed from: Q6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4739a {
    /* JADX INFO: renamed from: a */
    public static ContentBundle.ContentBundlePtr m7028a(Context context) {
        int i10 = C23422a.f78225b;
        String strSubstring = context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath().split("MediaLibrary")[0];
        String absolutePath = context.getCacheDir().getAbsolutePath();
        String strSubstring2 = context.getFilesDir().getAbsolutePath() + "/MediaLibraryCore";
        if (context.getResources().getBoolean(R.bool.enable_media_library_sdcard_path) && "mounted".equals(Environment.getExternalStorageState())) {
            strSubstring = context.getExternalFilesDir(null).getAbsolutePath();
            File file = new File(C2446B.m3847a(C1491f.m2562c(strSubstring), File.separator, "Fuse"));
            if (!file.exists()) {
                file.mkdir();
            }
            absolutePath = strSubstring;
        }
        if (strSubstring.endsWith("/")) {
            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf("/"));
        }
        FilePath filePath = new FilePath(strSubstring);
        if (absolutePath.endsWith("/")) {
            absolutePath = absolutePath.substring(0, absolutePath.lastIndexOf("/"));
        }
        FilePath filePath2 = new FilePath(absolutePath);
        if (strSubstring2.endsWith("/")) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.lastIndexOf("/"));
        }
        return ContentBundle.ContentBundlePtr.create(filePath, filePath2, new FilePath(strSubstring2), m7029b(context));
    }

    /* JADX INFO: renamed from: b */
    public static String[] m7029b(Context context) {
        String language = context.getResources().getConfiguration().locale.getLanguage();
        String country = context.getResources().getConfiguration().locale.getCountry();
        if (language.equalsIgnoreCase("zh") && (country.equalsIgnoreCase("CN") || country.equalsIgnoreCase("TW") || country.equalsIgnoreCase("HK"))) {
            language = C2495e.m3980a(language, "_", country);
        }
        return language.isEmpty() ? new String[]{"en"} : new String[]{language, "en"};
    }
}
