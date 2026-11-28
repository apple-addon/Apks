package com.apple.android.music.provider;

import Bd.c;
import F9.o;
import Gj.v;
import M6.d;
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
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.library.a;
import com.apple.android.music.common.N;
import com.apple.android.music.eventbus.PlayerImageUpdate;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.utils.K;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.bumptech.glide.k;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p015ad.f;
import p179i7.e;
import p179i7.h;
import p179i7.j;
import p248lh.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/provider/ArtworkContentProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UriMatcher f47960a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI("com.apple.android.music.provider.ArtworkProvider", "library/#/#", 1);
        uriMatcher.addURI("com.apple.android.music.provider.ArtworkProvider", "library/#/#/#", 1);
        f47960a = uriMatcher;
    }

    public static String a(int i10, long j10, long j11, String str) throws Throwable {
        String strB;
        d dVarI = o.i(i10, String.valueOf(j10));
        MediaLibrary mediaLibraryD0 = a.d0();
        if (mediaLibraryD0 != null) {
            p434v6.a aVarD = ((a) mediaLibraryD0).q(c.l(dVarI)).d();
            l.f(aVarD, "blockingGet(...)");
            Vector<p434v6.a.C0853a> vectorA = aVarD.a(dVarI);
            if (vectorA != null && !vectorA.isEmpty()) {
                return e.a(vectorA.get(0).f77396b);
            }
            if (j11 != 0) {
                d dVarI2 = o.i(1, String.valueOf(j11));
                MediaLibrary mediaLibraryD1 = a.d0();
                p434v6.a aVarD2 = mediaLibraryD1 != null ? ((a) mediaLibraryD1).q(c.l(dVarI2)).d() : null;
                Vector<p434v6.a.C0853a> vectorA2 = aVarD2 != null ? aVarD2.a(dVarI2) : null;
                if (vectorA2 != null && !vectorA2.isEmpty()) {
                    return e.a(vectorA2.get(0).f77396b);
                }
            }
            String strB2 = b(j10, str);
            if (strB2 != null) {
                return strB2;
            }
            if (j11 != 0 && (strB = b(j11, str)) != null) {
                return strB;
            }
        }
        return null;
    }

    public static String b(long j10, String str) throws Throwable {
        String strQ;
        String strQ2;
        if (str != null) {
            try {
                if (str.length() != 0 && (strQ = N.q(j10, str, ArtworkVariantType.DEFAULT)) != null && (strQ2 = j.INSTANCE.q(strQ)) != null && URLUtil.isValidUrl(strQ2)) {
                    return e.a(strQ2);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        String strP = j.INSTANCE.p(j10);
        if (strP == null || !URLUtil.isValidUrl(strP)) {
            return null;
        }
        return e.a(strP);
    }

    public final void c(int i10, File file) {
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
                    c.g(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        l.g(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        l.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        l.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String mode) throws Throwable {
        int i10;
        Long lR;
        l.g(uri, "uri");
        l.g(mode, "mode");
        if (f47960a.match(uri) != 1 || !mode.equals("r")) {
            return super.openFile(uri, mode);
        }
        Context context = getContext();
        File fileA = null;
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
                l.f(str, "get(...)");
                int i11 = Integer.parseInt(str);
                String str2 = pathSegments.get(2);
                l.f(str2, "get(...)");
                long j10 = Long.parseLong(str2);
                if (pathSegments.size() > 3) {
                    String str3 = pathSegments.get(3);
                    l.f(str3, "get(...)");
                    i10 = Integer.parseInt(str3);
                } else {
                    i10 = 0;
                }
                String queryParameter = uri.getQueryParameter(MVPDLinkQueryParameters.TOKEN);
                String queryParameter2 = uri.getQueryParameter("trackPid");
                long jLongValue = (queryParameter2 == null || (lR = v.r(queryParameter2)) == null) ? 0L : lR.longValue();
                if (p179i7.a.i(j10)) {
                    fileA = h.a(K.SMALLEST_WIDTH_TABLET, K.SMALLEST_WIDTH_TABLET, p179i7.a.f(j10));
                } else if (jLongValue != 0 && p179i7.a.i(jLongValue)) {
                    fileA = h.a(K.SMALLEST_WIDTH_TABLET, K.SMALLEST_WIDTH_TABLET, p179i7.a.f(jLongValue));
                }
                if (fileA != null && fileA.exists() && fileA.length() > 0) {
                    return ParcelFileDescriptor.open(fileA, 268435456);
                }
                String strA = a(i11, j10, jLongValue, queryParameter);
                if (strA != null && strA.length() != 0) {
                    try {
                        k<File> kVarT = com.bumptech.glide.c.b(context).c(context).m().T(strA);
                        f fVar = new f();
                        kVarT.P(fVar, fVar, kVarT, p103ed.e.f57229b);
                        File file2 = (File) fVar.get(30L, TimeUnit.SECONDS);
                        if (!file2.renameTo(file)) {
                            file = file2;
                        }
                        b.b().f(new PlayerImageUpdate());
                    } catch (Exception unused) {
                    }
                }
                if (!file.exists() && i10 != 0) {
                    c(i10, file);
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
        l.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        l.g(uri, "uri");
        return 0;
    }
}
