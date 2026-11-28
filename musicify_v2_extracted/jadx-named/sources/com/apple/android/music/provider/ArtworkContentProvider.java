package com.apple.android.music.provider;

import ad.FutureC8486f;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.URLUtil;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.eventbus.PlayerImageUpdate;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.utils.EnumC15503K;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.bumptech.glide.C16277k;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1369o;
import p149Gj.C1731v;
import p259M6.C3651d;
import p622ed.C18272e;
import p689i7.C19116a;
import p689i7.C19120e;
import p689i7.C19123h;
import p689i7.EnumC19125j;
import p753lh.C20390b;
import p911v6.C23670a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/provider/ArtworkContentProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtworkContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public static final UriMatcher f49250a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI("com.apple.android.music.provider.ArtworkProvider", "library/#/#", 1);
        uriMatcher.addURI("com.apple.android.music.provider.ArtworkProvider", "library/#/#/#", 1);
        f49250a = uriMatcher;
    }

    /* JADX INFO: renamed from: a */
    public static String m17647a(int i10, long j10, long j11, String str) throws Throwable {
        String strM17648b;
        C3651d c3651dM2312i = C1369o.m2312i(i10, String.valueOf(j10));
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            C23670a c23670aM32291d = ((C10503a) mediaLibraryM15114d0).mo15093q(C0354c.m568l(c3651dM2312i)).m32291d();
            C19981l.m26524f(c23670aM32291d, "blockingGet(...)");
            Vector<C23670a.a> vectorM30043a = c23670aM32291d.m30043a(c3651dM2312i);
            if (vectorM30043a != null && !vectorM30043a.isEmpty()) {
                return C19120e.m25340a(vectorM30043a.get(0).f79153b);
            }
            if (j11 != 0) {
                C3651d c3651dM2312i2 = C1369o.m2312i(1, String.valueOf(j11));
                MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                C23670a c23670aM32291d2 = mediaLibraryM15114d1 != null ? ((C10503a) mediaLibraryM15114d1).mo15093q(C0354c.m568l(c3651dM2312i2)).m32291d() : null;
                Vector<C23670a.a> vectorM30043a2 = c23670aM32291d2 != null ? c23670aM32291d2.m30043a(c3651dM2312i2) : null;
                if (vectorM30043a2 != null && !vectorM30043a2.isEmpty()) {
                    return C19120e.m25340a(vectorM30043a2.get(0).f79153b);
                }
            }
            String strM17648b2 = m17648b(j10, str);
            if (strM17648b2 != null) {
                return strM17648b2;
            }
            if (j11 != 0 && (strM17648b = m17648b(j11, str)) != null) {
                return strM17648b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m17648b(long j10, String str) throws Throwable {
        String strM15823q;
        String strM25363q;
        if (str != null) {
            try {
                if (str.length() != 0 && (strM15823q = EnumC11551N.m15823q(j10, str, ArtworkVariantType.DEFAULT)) != null && (strM25363q = EnumC19125j.INSTANCE.m25363q(strM15823q)) != null && URLUtil.isValidUrl(strM25363q)) {
                    return C19120e.m25340a(strM25363q);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        String strM25362p = EnumC19125j.INSTANCE.m25362p(j10);
        if (strM25362p == null || !URLUtil.isValidUrl(strM25362p)) {
            return null;
        }
        return C19120e.m25340a(strM25362p);
    }

    /* JADX INFO: renamed from: c */
    public final void m17649c(int i10, File file) {
        Bitmap bitmapDecodeResource;
        Context context = getContext();
        if (context == null || (bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i10)) == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        C19981l.m26525g(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        C19981l.m26525g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        C19981l.m26525g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String mode) throws Throwable {
        int i10;
        Long lM2968r;
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(mode, "mode");
        if (f49250a.match(uri) != 1 || !mode.equals("r")) {
            return super.openFile(uri, mode);
        }
        Context context = getContext();
        File fileM25355a = null;
        if (context == null) {
            return null;
        }
        String path = uri.getPath();
        if (path == null) {
            throw new FileNotFoundException("Invalid URI");
        }
        File file = new File(context.getCacheDir(), path);
        if (!file.exists()) {
            try {
                List<String> pathSegments = uri.getPathSegments();
                String str = pathSegments.get(1);
                C19981l.m26524f(str, "get(...)");
                int i11 = Integer.parseInt(str);
                String str2 = pathSegments.get(2);
                C19981l.m26524f(str2, "get(...)");
                long j10 = Long.parseLong(str2);
                if (pathSegments.size() > 3) {
                    String str3 = pathSegments.get(3);
                    C19981l.m26524f(str3, "get(...)");
                    i10 = Integer.parseInt(str3);
                } else {
                    i10 = 0;
                }
                String queryParameter = uri.getQueryParameter(MVPDLinkQueryParameters.TOKEN);
                String queryParameter2 = uri.getQueryParameter("trackPid");
                long jLongValue = (queryParameter2 == null || (lM2968r = C1731v.m2968r(queryParameter2)) == null) ? 0L : lM2968r.longValue();
                if (C19116a.m25331i(j10)) {
                    fileM25355a = C19123h.m25355a(EnumC15503K.SMALLEST_WIDTH_TABLET, EnumC15503K.SMALLEST_WIDTH_TABLET, C19116a.m25328f(j10));
                } else if (jLongValue != 0 && C19116a.m25331i(jLongValue)) {
                    fileM25355a = C19123h.m25355a(EnumC15503K.SMALLEST_WIDTH_TABLET, EnumC15503K.SMALLEST_WIDTH_TABLET, C19116a.m25328f(jLongValue));
                }
                if (fileM25355a != null && fileM25355a.exists() && fileM25355a.length() > 0) {
                    return ParcelFileDescriptor.open(fileM25355a, 268435456);
                }
                String strM17647a = m17647a(i11, j10, jLongValue, queryParameter);
                if (strM17647a != null && strM17647a.length() != 0) {
                    try {
                        C16277k<File> c16277kMo9587T = ComponentCallbacks2C16267c.m20092b(context).m10258c(context).mo9593m().mo9587T(strM17647a);
                        FutureC8486f futureC8486f = new FutureC8486f();
                        c16277kMo9587T.m20110P(futureC8486f, futureC8486f, c16277kMo9587T, C18272e.f58746b);
                        File file2 = (File) futureC8486f.get(30L, TimeUnit.SECONDS);
                        if (!file2.renameTo(file)) {
                            file = file2;
                        }
                        C20390b.m26863b().m26867f(new PlayerImageUpdate());
                    } catch (Exception unused) {
                    }
                }
                if (!file.exists() && i10 != 0) {
                    m17649c(i10, file);
                }
            } catch (NumberFormatException unused2) {
                throw new FileNotFoundException("Invalid URI");
            } catch (Exception unused3) {
            }
        }
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C19981l.m26525g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C19981l.m26525g(uri, "uri");
        return 0;
    }
}
