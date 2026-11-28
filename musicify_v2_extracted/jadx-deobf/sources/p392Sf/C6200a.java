package p392Sf;

import android.graphics.Bitmap;
import kotlin.jvm.internal.C19981l;
import p195J3.C2456G;

/* JADX INFO: renamed from: Sf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6200a {

    /* JADX INFO: renamed from: Sf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20887a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20887a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8464a(String str, Bitmap inputBitmap) {
        C19981l.m26525g(inputBitmap, "inputBitmap");
        if (inputBitmap.getConfig() != Bitmap.Config.ARGB_8888 && inputBitmap.getConfig() != Bitmap.Config.ALPHA_8) {
            throw new IllegalArgumentException(("RenderScript Toolkit. " + str + " supports only ARGB_8888 and ALPHA_8 bitmaps. " + inputBitmap.getConfig() + " provided.").toString());
        }
        if (m8465b(inputBitmap) * inputBitmap.getWidth() == inputBitmap.getRowBytes()) {
            return;
        }
        int rowBytes = inputBitmap.getRowBytes();
        int width = inputBitmap.getWidth();
        int iM8465b = m8465b(inputBitmap);
        StringBuilder sbM3869c = C2456G.m3869c("RenderScript Toolkit ", rowBytes, str, ". Only bitmaps with rowSize equal to the width * vectorSize are currently supported. Provided were rowBytes=", ", width={");
        sbM3869c.append(width);
        sbM3869c.append(", and vectorSize=");
        sbM3869c.append(iM8465b);
        sbM3869c.append(".");
        throw new IllegalArgumentException(sbM3869c.toString().toString());
    }

    /* JADX INFO: renamed from: b */
    public static final int m8465b(Bitmap bitmap) {
        C19981l.m26525g(bitmap, "bitmap");
        Bitmap.Config config = bitmap.getConfig();
        int i10 = config == null ? -1 : a.f20887a[config.ordinal()];
        if (i10 == 1) {
            return 4;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new IllegalArgumentException("RenderScript Toolkit. Only ARGB_8888 and ALPHA_8 Bitmap are supported.");
    }
}
