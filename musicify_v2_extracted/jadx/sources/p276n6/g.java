package p276n6;

import Gj.A;
import Z5.f;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import jk.t;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f65741a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f65742b = Bitmap.Config.HARDWARE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f65743c = new t.a().e();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f65745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f65746c;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f65744a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            try {
                iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f65745b = iArr2;
            int[] iArr3 = new int[p198j6.f.values().length];
            try {
                iArr3[p198j6.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[p198j6.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f65746c = iArr3;
        }
    }

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || A.Q(str)) {
            return null;
        }
        String strJ0 = A.j0(A.j0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(A.f0('.', A.f0('/', strJ0, strJ0), ""));
    }

    public static final p178i6.t c(View view) {
        p178i6.t tVar;
        Object tag = view.getTag(R.id.coil_request_manager);
        p178i6.t tVar2 = tag instanceof p178i6.t ? (p178i6.t) tag : null;
        if (tVar2 != null) {
            return tVar2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R.id.coil_request_manager);
                tVar = tag2 instanceof p178i6.t ? (p178i6.t) tag2 : null;
                if (tVar == null) {
                    tVar = new p178i6.t(view);
                    view.addOnAttachStateChangeListener(tVar);
                    view.setTag(R.id.coil_request_manager, tVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tVar;
    }

    public static final boolean d(Uri uri) {
        return l.c(uri.getScheme(), "file") && l.c((String) v.d0(uri.getPathSegments()), "android_asset");
    }

    public static final int e(p198j6.a aVar, p198j6.f fVar) {
        if (aVar instanceof p198j6.a.C0719a) {
            return ((p198j6.a.C0719a) aVar).f60219a;
        }
        int i10 = a.f65746c[fVar.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Log.LOG_LEVEL_OFF;
        }
        throw new n();
    }
}
