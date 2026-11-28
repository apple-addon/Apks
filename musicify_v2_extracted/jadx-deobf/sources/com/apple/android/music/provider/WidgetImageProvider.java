package com.apple.android.music.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import ma.C20600a;
import p000A.C0001b;
import p149Gj.C1725p;
import p149Gj.C1731v;
import p195J3.C2448C;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.C7865j;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/provider/WidgetImageProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WidgetImageProvider extends ContentProvider {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f49251b = 0;

    /* JADX INFO: renamed from: a */
    public final C6877d f49252a;

    /* JADX INFO: renamed from: com.apple.android.music.provider.WidgetImageProvider$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14155a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            int i10 = WidgetImageProvider.f49251b;
        }
    }

    static {
        TimeUnit.HOURS.toMillis(24L);
    }

    public WidgetImageProvider() {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b.f26834b.getClass();
        this.f49252a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C7865j.f26848b.mo6127v0(4, "WidgetImageProvider")).plus(new C14155a(InterfaceC4046D.a.f13735a)));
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
    public final ParcelFileDescriptor openFile(Uri uri, String mode) throws IOException {
        Float fM2966p;
        Float fM2966p2;
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(mode, "mode");
        if (!mode.equals("r")) {
            return super.openFile(uri, mode);
        }
        List<String> pathSegments = uri.getPathSegments();
        C19981l.m26524f(pathSegments, "getPathSegments(...)");
        String str = (String) C10083v.m14448d0(pathSegments);
        if (!C19981l.m26521c(str, TtmlNode.TAG_IMAGE)) {
            if (!C19981l.m26521c(str, "bitmap")) {
                throw new FileNotFoundException(C2448C.m3856e(uri, "Unknown path: "));
            }
            Context context = getContext();
            if (context == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                context = AppleMusicApplication.C10541a.m15193a();
            }
            List<String> pathSegments2 = uri.getPathSegments();
            C19981l.m26524f(pathSegments2, "getPathSegments(...)");
            String str2 = (String) C10083v.m14449e0(1, pathSegments2);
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
            C19981l.m26524f(parcelFileDescriptorOpen, "open(...)");
            return parcelFileDescriptorOpen;
        }
        Context context2 = getContext();
        if (context2 == null) {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            context2 = AppleMusicApplication.C10541a.m15193a();
        }
        Context context3 = context2;
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            throw new FileNotFoundException("Missing url parameter");
        }
        String queryParameter2 = uri.getQueryParameter(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);
        float fFloatValue = (queryParameter2 == null || (fM2966p2 = C1731v.m2966p(queryParameter2)) == null) ? 56.0f : fM2966p2.floatValue();
        String queryParameter3 = uri.getQueryParameter("cornerRadius");
        float fFloatValue2 = (queryParameter3 == null || (fM2966p = C1731v.m2966p(queryParameter3)) == null) ? 0.0f : fM2966p.floatValue();
        int iM19398b = (int) C15557f1.m19398b(fFloatValue, context3);
        float fM19398b = C15557f1.m19398b(fFloatValue2, context3);
        boolean z10 = uri.getQueryParameter("outline") != null;
        float fM19398b2 = C15557f1.m19398b(1.0f, context3);
        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
        C19981l.m26522d(parcelFileDescriptorArrCreatePipe);
        ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptorArrCreatePipe[1];
        try {
            C4101g.m6221c(this.f49252a, null, null, new C20600a(parcelFileDescriptor2, queryParameter, fM19398b, z10, fM19398b2, context3, iM19398b, null), 3);
            C19981l.m26522d(parcelFileDescriptor);
            return parcelFileDescriptor;
        } catch (Exception e10) {
            parcelFileDescriptor.close();
            parcelFileDescriptor2.close();
            throw new FileNotFoundException(C0001b.m5e("Failed to schedule image load: ", e10.getMessage()));
        }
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
