package p775n6;

import ai.C8537n;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import bi.C10083v;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p523Z5.EnumC8219f;
import p688i6.ViewOnAttachStateChangeListenerC19115t;
import p708j6.AbstractC19315a;
import p708j6.EnumC19320f;
import p721jk.C19599t;

/* JADX INFO: renamed from: n6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20758g {

    /* JADX INFO: renamed from: a */
    public static final Bitmap.Config[] f67397a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* JADX INFO: renamed from: b */
    public static final Bitmap.Config f67398b = Bitmap.Config.HARDWARE;

    /* JADX INFO: renamed from: c */
    public static final C19599t f67399c = new C19599t.a().m26032e();

    /* JADX INFO: renamed from: n6.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f67400a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f67401b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f67402c;

        static {
            int[] iArr = new int[EnumC8219f.values().length];
            try {
                iArr[EnumC8219f.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8219f.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8219f.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC8219f.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f67400a = iArr;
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
            f67401b = iArr2;
            int[] iArr3 = new int[EnumC19320f.values().length];
            try {
                iArr3[EnumC19320f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC19320f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f67402c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m27349a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m27350b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || C1708A.m2860Q(str)) {
            return null;
        }
        String strM2879j0 = C1708A.m2879j0(C1708A.m2879j0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(C1708A.m2875f0('.', C1708A.m2875f0('/', strM2879j0, strM2879j0), ""));
    }

    /* JADX INFO: renamed from: c */
    public static final ViewOnAttachStateChangeListenerC19115t m27351c(View view) {
        ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115t;
        Object tag = view.getTag(R.id.coil_request_manager);
        ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115t2 = tag instanceof ViewOnAttachStateChangeListenerC19115t ? (ViewOnAttachStateChangeListenerC19115t) tag : null;
        if (viewOnAttachStateChangeListenerC19115t2 != null) {
            return viewOnAttachStateChangeListenerC19115t2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R.id.coil_request_manager);
                viewOnAttachStateChangeListenerC19115t = tag2 instanceof ViewOnAttachStateChangeListenerC19115t ? (ViewOnAttachStateChangeListenerC19115t) tag2 : null;
                if (viewOnAttachStateChangeListenerC19115t == null) {
                    viewOnAttachStateChangeListenerC19115t = new ViewOnAttachStateChangeListenerC19115t(view);
                    view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC19115t);
                    view.setTag(R.id.coil_request_manager, viewOnAttachStateChangeListenerC19115t);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return viewOnAttachStateChangeListenerC19115t;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m27352d(Uri uri) {
        return C19981l.m26521c(uri.getScheme(), "file") && C19981l.m26521c((String) C10083v.m14448d0(uri.getPathSegments()), "android_asset");
    }

    /* JADX INFO: renamed from: e */
    public static final int m27353e(AbstractC19315a abstractC19315a, EnumC19320f enumC19320f) {
        if (abstractC19315a instanceof AbstractC19315a.a) {
            return ((AbstractC19315a.a) abstractC19315a).f61790a;
        }
        int i10 = a.f67402c[enumC19320f.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Log.LOG_LEVEL_OFF;
        }
        throw new C8537n();
    }
}
