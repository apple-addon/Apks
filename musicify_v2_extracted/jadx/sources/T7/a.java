package T7;

import android.graphics.Bitmap;
import com.apple.android.music.utils.C4160l0;
import com.google.android.renderscript.Toolkit;
import kotlin.jvm.internal.l;
import p198j6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21159b;

    public a(int i10) {
        this.f21158a = i10;
        this.f21159b = a.class.getName() + "-" + i10 + "-0.75-2.0";
    }

    @Override // p238l6.c
    public final String a() {
        return this.f21159b;
    }

    @Override // p238l6.c
    public final Bitmap b(Bitmap bitmap, g gVar) {
        p198j6.a aVar = gVar.f60225a;
        int width = aVar instanceof p198j6.a.C0719a ? ((p198j6.a.C0719a) aVar).f60219a : bitmap.getWidth();
        p198j6.a aVar2 = gVar.f60226b;
        int height = aVar2 instanceof p198j6.a.C0719a ? ((p198j6.a.C0719a) aVar2).f60219a : bitmap.getHeight();
        float f10 = this.f21158a >= 420 ? 32.0f : 12.0f;
        float f11 = width;
        float f12 = height;
        Bitmap bitmapD = C4160l0.d(bitmap, f11 / f10, f12 / f10);
        C4160l0.a(bitmapD, -1, 0.75f);
        C4160l0.b(bitmapD, 2.0f);
        Toolkit toolkit = Toolkit.f55374a;
        l.d(bitmapD);
        Bitmap bitmapA = Toolkit.a(toolkit, bitmapD, 25);
        Bitmap bitmapD2 = C4160l0.d(bitmapA, f11, f12);
        bitmapD.recycle();
        bitmapA.recycle();
        l.d(bitmapD2);
        return bitmapD2;
    }
}
