package Y0;

import V0.C2537c;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f26589a = new j();

    @Override // Y0.i
    public final Object a(e eVar, Continuation<? super Bitmap> continuation) {
        long j10 = eVar.f26561u;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (j10 >> 32), (int) (j10 & 4294967295L), Bitmap.Config.ARGB_8888);
        eVar.c(C2537c.a(new Canvas(bitmapCreateBitmap)), null);
        return bitmapCreateBitmap;
    }
}
