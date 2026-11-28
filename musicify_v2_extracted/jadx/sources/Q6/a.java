package Q6;

import G3.f;
import J3.B;
import J3.C1334e;
import android.content.Context;
import android.os.Environment;
import com.apple.android.mediaservices.javanative.FilePath;
import com.apple.android.mediaservices.javanative.content.ContentBundle;
import com.apple.android.music.R;
import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static ContentBundle.ContentBundlePtr a(Context context) {
        int i10 = p416u6.a.f76477b;
        String strSubstring = context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath().split("MediaLibrary")[0];
        String absolutePath = context.getCacheDir().getAbsolutePath();
        String strSubstring2 = context.getFilesDir().getAbsolutePath() + "/MediaLibraryCore";
        if (context.getResources().getBoolean(R.bool.enable_media_library_sdcard_path) && "mounted".equals(Environment.getExternalStorageState())) {
            strSubstring = context.getExternalFilesDir(null).getAbsolutePath();
            File file = new File(B.a(f.c(strSubstring), File.separator, "Fuse"));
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
        return ContentBundle.ContentBundlePtr.create(filePath, filePath2, new FilePath(strSubstring2), b(context));
    }

    public static String[] b(Context context) {
        String language = context.getResources().getConfiguration().locale.getLanguage();
        String country = context.getResources().getConfiguration().locale.getCountry();
        if (language.equalsIgnoreCase("zh") && (country.equalsIgnoreCase("CN") || country.equalsIgnoreCase("TW") || country.equalsIgnoreCase("HK"))) {
            language = C1334e.a(language, "_", country);
        }
        return language.isEmpty() ? new String[]{"en"} : new String[]{language, "en"};
    }
}
