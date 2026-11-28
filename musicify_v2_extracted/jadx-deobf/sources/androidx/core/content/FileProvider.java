package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import p000A.C0001b;
import p195J3.C2448C;
import p195J3.C2454F;
import p195J3.C2456G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {

    /* JADX INFO: renamed from: d */
    public static final String[] f30935d = {"_display_name", "_size"};

    /* JADX INFO: renamed from: e */
    public static final File f30936e = new File("/");

    /* JADX INFO: renamed from: f */
    public static final HashMap<String, InterfaceC8852a> f30937f = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public final Object f30938a = new Object();

    /* JADX INFO: renamed from: b */
    public String f30939b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8852a f30940c;

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8852a {
        /* JADX INFO: renamed from: a */
        Uri mo11636a(File file);

        /* JADX INFO: renamed from: b */
        File mo11637b(Uri uri);
    }

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8853b implements InterfaceC8852a {

        /* JADX INFO: renamed from: a */
        public final String f30941a;

        /* JADX INFO: renamed from: b */
        public final HashMap<String, File> f30942b = new HashMap<>();

        public C8853b(String str) {
            this.f30941a = str;
        }

        @Override // androidx.core.content.FileProvider.InterfaceC8852a
        /* JADX INFO: renamed from: a */
        public final Uri mo11636a(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f30942b.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (FileProvider.m11631a(canonicalPath).startsWith(FileProvider.m11631a(path) + '/') && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException(C0001b.m5e("Failed to find configured root that contains ", canonicalPath));
                }
                String path2 = entry.getValue().getPath();
                return new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority(this.f30941a).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException(C2456G.m3868b(file, "Failed to resolve canonical path for "));
            }
        }

        @Override // androidx.core.content.FileProvider.InterfaceC8852a
        /* JADX INFO: renamed from: b */
        public final File mo11637b(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException(C2448C.m3856e(uri, "Unable to find path from root: "));
            }
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f30942b.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException(C2448C.m3856e(uri, "Unable to find configured root for "));
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                String path = canonicalFile.getPath();
                String path2 = file.getPath();
                if (FileProvider.m11631a(path).startsWith(FileProvider.m11631a(path2) + '/')) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException(C2456G.m3868b(file2, "Failed to resolve canonical path for "));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m11631a(String str) {
        return (str.length() <= 0 || str.charAt(str.length() - 1) != '/') ? str : C2454F.m3865c(1, 0, str);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8852a m11632c(Context context, String str) {
        InterfaceC8852a interfaceC8852aM11634e;
        HashMap<String, InterfaceC8852a> map = f30937f;
        synchronized (map) {
            try {
                interfaceC8852aM11634e = map.get(str);
                if (interfaceC8852aM11634e == null) {
                    try {
                        try {
                            interfaceC8852aM11634e = m11634e(context, str);
                            map.put(str, interfaceC8852aM11634e);
                        } catch (IOException e10) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
                        }
                    } catch (XmlPullParserException e11) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC8852aM11634e;
    }

    /* JADX INFO: renamed from: d */
    public static Uri m11633d(Context context, File file, String str) {
        return m11632c(context, str).mo11636a(file);
    }

    /* JADX INFO: renamed from: e */
    public static C8853b m11634e(Context context, String str) throws XmlPullParserException, IOException {
        C8853b c8853b = new C8853b(str);
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider == null) {
            throw new IllegalArgumentException(C0001b.m5e("Couldn't find meta-data for provider with authority ", str));
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return c8853b;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalStorageDirectory = f30936e;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] externalFilesDirs = context.getExternalFilesDirs(null);
                    if (externalFilesDirs.length > 0) {
                        externalStorageDirectory = externalFilesDirs[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] externalCacheDirs = context.getExternalCacheDirs();
                    if (externalCacheDirs.length > 0) {
                        externalStorageDirectory = externalCacheDirs[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        externalStorageDirectory = externalMediaDirs[0];
                    }
                }
                if (externalStorageDirectory == null) {
                    continue;
                } else {
                    String str2 = new String[]{attributeValue2}[0];
                    if (str2 != null) {
                        externalStorageDirectory = new File(externalStorageDirectory, str2);
                    }
                    if (TextUtils.isEmpty(attributeValue)) {
                        throw new IllegalArgumentException("Name must not be empty");
                    }
                    try {
                        c8853b.f30942b.put(attributeValue, externalStorageDirectory.getCanonicalFile());
                    } catch (IOException e10) {
                        throw new IllegalArgumentException(C2456G.m3868b(externalStorageDirectory, "Failed to resolve canonical path for "), e10);
                    }
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority;
        if (str == null || str.trim().isEmpty()) {
            throw new SecurityException("Provider must have a non-empty authority");
        }
        String str2 = providerInfo.authority.split(";")[0];
        synchronized (this.f30938a) {
            this.f30939b = str2;
        }
        HashMap<String, InterfaceC8852a> map = f30937f;
        synchronized (map) {
            map.remove(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8852a m11635b() {
        InterfaceC8852a interfaceC8852a;
        synchronized (this.f30938a) {
            try {
                if (this.f30939b == null) {
                    throw new NullPointerException("mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                }
                if (this.f30940c == null) {
                    this.f30940c = m11632c(getContext(), this.f30939b);
                }
                interfaceC8852a = this.f30940c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC8852a;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return m11635b().mo11637b(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        File fileMo11637b = m11635b().mo11637b(uri);
        int iLastIndexOf = fileMo11637b.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo11637b.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        int i10;
        File fileMo11637b = m11635b().mo11637b(uri);
        if ("r".equals(str)) {
            i10 = 268435456;
        } else if ("w".equals(str) || "wt".equals(str)) {
            i10 = 738197504;
        } else if ("wa".equals(str)) {
            i10 = 704643072;
        } else if ("rw".equals(str)) {
            i10 = 939524096;
        } else {
            if (!"rwt".equals(str)) {
                throw new IllegalArgumentException(C0001b.m5e("Invalid mode: ", str));
            }
            i10 = 1006632960;
        }
        return ParcelFileDescriptor.open(fileMo11637b, i10);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i10;
        File fileMo11637b = m11635b().mo11637b(uri);
        String queryParameter = uri.getQueryParameter(PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME);
        if (strArr == null) {
            strArr = f30935d;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i11 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i11] = "_display_name";
                i10 = i11 + 1;
                objArr[i11] = queryParameter == null ? fileMo11637b.getName() : queryParameter;
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i11] = "_size";
                    i10 = i11 + 1;
                    objArr[i11] = Long.valueOf(fileMo11637b.length());
                }
            }
            i11 = i10;
        }
        String[] strArr4 = new String[i11];
        System.arraycopy(strArr3, 0, strArr4, 0, i11);
        Object[] objArr2 = new Object[i11];
        System.arraycopy(objArr, 0, objArr2, 0, i11);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
