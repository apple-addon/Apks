package com.apple.android.music.provider;

import Gj.p;
import J3.C;
import Nj.C1699g;
import Nj.D;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import Xj.j;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.utils.f1;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.v;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/provider/WidgetImageProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetImageProvider extends ContentProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f47961b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2505d f47962a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            int i10 = WidgetImageProvider.f47961b;
        }
    }

    static {
        TimeUnit.HOURS.toMillis(24L);
    }

    public WidgetImageProvider() {
        L0 l0C = p.c();
        c cVar = Y.f13596a;
        b.f26480b.getClass();
        this.f47962a = H.a(e.a.C0675a.c(l0C, j.f26494b.v0(4, "WidgetImageProvider")).plus(new a(D.a.f13561a)));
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
    public final ParcelFileDescriptor openFile(Uri uri, String mode) throws IOException {
        Float fP;
        Float fP2;
        l.g(uri, "uri");
        l.g(mode, "mode");
        if (!mode.equals("r")) {
            return super.openFile(uri, mode);
        }
        List<String> pathSegments = uri.getPathSegments();
        l.f(pathSegments, "getPathSegments(...)");
        String str = (String) v.d0(pathSegments);
        if (!l.c(str, TtmlNode.TAG_IMAGE)) {
            if (!l.c(str, "bitmap")) {
                throw new FileNotFoundException(C.e(uri, "Unknown path: "));
            }
            Context context = getContext();
            if (context == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                context = AppleMusicApplication.a.a();
            }
            List<String> pathSegments2 = uri.getPathSegments();
            l.f(pathSegments2, "getPathSegments(...)");
            String str2 = (String) v.e0(1, pathSegments2);
            if (str2 == null) {
                throw new FileNotFoundException("Missing bitmap key");
            }
            File file = new File(context.getCacheDir(), "widget_bitmaps");
            file.mkdirs();
            File file2 = new File(file, str2.concat(".png"));
            if (!file2.exists()) {
                throw new FileNotFoundException("Bitmap not found: ".concat(str2));
            }
            file2.setLastModified(System.currentTimeMillis());
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file2, 268435456);
            l.f(parcelFileDescriptorOpen, "open(...)");
            return parcelFileDescriptorOpen;
        }
        Context context2 = getContext();
        if (context2 == null) {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            context2 = AppleMusicApplication.a.a();
        }
        Context context3 = context2;
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            throw new FileNotFoundException("Missing url parameter");
        }
        String queryParameter2 = uri.getQueryParameter(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);
        float fFloatValue = (queryParameter2 == null || (fP2 = Gj.v.p(queryParameter2)) == null) ? 56.0f : fP2.floatValue();
        String queryParameter3 = uri.getQueryParameter("cornerRadius");
        float fFloatValue2 = (queryParameter3 == null || (fP = Gj.v.p(queryParameter3)) == null) ? 0.0f : fP.floatValue();
        int iB = (int) f1.b(fFloatValue, context3);
        float fB = f1.b(fFloatValue2, context3);
        boolean z10 = uri.getQueryParameter("outline") != null;
        float fB2 = f1.b(1.0f, context3);
        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
        l.d(parcelFileDescriptorArrCreatePipe);
        ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptorArrCreatePipe[1];
        try {
            C1699g.c(this.f47962a, null, null, new p261ma.a(parcelFileDescriptor2, queryParameter, fB, z10, fB2, context3, iB, null), 3);
            l.d(parcelFileDescriptor);
            return parcelFileDescriptor;
        } catch (Exception e10) {
            parcelFileDescriptor.close();
            parcelFileDescriptor2.close();
            throw new FileNotFoundException(A.b.e("Failed to schedule image load: ", e10.getMessage()));
        }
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
