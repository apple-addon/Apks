package p498Y0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import kotlin.coroutines.Continuation;
import p438V0.C6984c;

/* JADX INFO: renamed from: Y0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7885j implements InterfaceC7884i {

    /* JADX INFO: renamed from: a */
    public static final C7885j f26947a = new C7885j();

    @Override // p498Y0.InterfaceC7884i
    /* JADX INFO: renamed from: a */
    public final Object mo10340a(C7880e c7880e, Continuation<? super Bitmap> continuation) {
        long j10 = c7880e.f26916u;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (j10 >> 32), (int) (j10 & 4294967295L), Bitmap.Config.ARGB_8888);
        c7880e.m10322c(C6984c.m9426a(new Canvas(bitmapCreateBitmap)), null);
        return bitmapCreateBitmap;
    }
}
