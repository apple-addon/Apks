package Sb;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.fragment.app.ComponentCallbacksC2867o;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: Sb.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2266q1 {

    /* JADX INFO: renamed from: Sb.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20401a;

        static {
            int[] iArr = new int[com.apple.android.music.utils.A0.values().length];
            try {
                iArr[com.apple.android.music.utils.A0.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.utils.A0.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.utils.A0.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.music.utils.A0.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.apple.android.music.utils.A0.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f20401a = iArr;
        }
    }

    public static C2279s1 a(ComponentCallbacksC2867o componentCallbacksC2867o, String str, String str2, p308oi.l lVar, I.A0 a10, p308oi.a aVar, int i10) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        p308oi.a jVar = a10;
        if ((i10 & 8) != 0) {
            jVar = new Rb.j(1);
        }
        if ((i10 & 16) != 0) {
            aVar = new Rb.k(3);
        }
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F f11 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F f12 = new kotlin.jvm.internal.F();
        componentCallbacksC2867o.getLifecycle().a(new C2272r1(componentCallbacksC2867o, f12, f11, f10, str, str3, lVar));
        return new C2279s1(componentCallbacksC2867o, f12, aVar, jVar, f10);
    }

    public static final void b(ComponentCallbacksC2867o componentCallbacksC2867o, kotlin.jvm.internal.F<p152h.c<Uri>> f10) {
        Uri uriD;
        p152h.c<Uri> cVar;
        Context contextRequireContext = componentCallbacksC2867o.requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        try {
            File file = new File(contextRequireContext.getExternalFilesDir(null), "image_name");
            if (!file.exists()) {
                file.createNewFile();
            }
            uriD = FileProvider.d(contextRequireContext, file, contextRequireContext.getApplicationContext().getPackageName() + ".provider");
            kotlin.jvm.internal.l.f(uriD, "getUriForFile(...)");
        } catch (IOException unused) {
            uriD = null;
        }
        if (uriD == null || (cVar = f10.f62969a) == null) {
            return;
        }
        cVar.a(uriD, null);
    }
}
