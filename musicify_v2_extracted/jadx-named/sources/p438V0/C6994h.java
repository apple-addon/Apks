package p438V0;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: V0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6994h {
    /* JADX INFO: renamed from: a */
    public static final Bitmap m9432a(InterfaceC6969O interfaceC6969O) {
        if (interfaceC6969O instanceof C6992g) {
            return ((C6992g) interfaceC6969O).f23555a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    /* JADX INFO: renamed from: b */
    public static final Bitmap.Config m9433b(int i10) {
        if (i10 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i10 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i10 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i10 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i10 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }
}
