package p405T7;

import android.graphics.Bitmap;
import com.apple.android.music.utils.C15572l0;
import com.google.android.renderscript.Toolkit;
import kotlin.jvm.internal.C19981l;
import p708j6.AbstractC19315a;
import p708j6.C19321g;
import p746l6.InterfaceC20130c;

/* JADX INFO: renamed from: T7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6362a implements InterfaceC20130c {

    /* JADX INFO: renamed from: a */
    public final int f21423a;

    /* JADX INFO: renamed from: b */
    public final String f21424b;

    public C6362a(int i10) {
        this.f21423a = i10;
        this.f21424b = C6362a.class.getName() + "-" + i10 + "-0.75-2.0";
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: a */
    public final String mo8649a() {
        return this.f21424b;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: b */
    public final Bitmap mo8650b(Bitmap bitmap, C19321g c19321g) {
        AbstractC19315a abstractC19315a = c19321g.f61796a;
        int width = abstractC19315a instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a).f61790a : bitmap.getWidth();
        AbstractC19315a abstractC19315a2 = c19321g.f61797b;
        int height = abstractC19315a2 instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a2).f61790a : bitmap.getHeight();
        float f10 = this.f21423a >= 420 ? 32.0f : 12.0f;
        float f11 = width;
        float f12 = height;
        Bitmap bitmapM19464d = C15572l0.m19464d(bitmap, f11 / f10, f12 / f10);
        C15572l0.m19461a(bitmapM19464d, -1, 0.75f);
        C15572l0.m19462b(bitmapM19464d, 2.0f);
        Toolkit toolkit = Toolkit.f56847a;
        C19981l.m26522d(bitmapM19464d);
        Bitmap bitmapM22596a = Toolkit.m22596a(toolkit, bitmapM19464d, 25);
        Bitmap bitmapM19464d2 = C15572l0.m19464d(bitmapM22596a, f11, f12);
        bitmapM19464d.recycle();
        bitmapM22596a.recycle();
        C19981l.m26522d(bitmapM19464d2);
        return bitmapM19464d2;
    }
}
