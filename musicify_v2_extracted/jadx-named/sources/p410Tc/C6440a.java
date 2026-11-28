package p410Tc;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.C16280a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.C3498g;
import p348Qc.C4784a;
import p622ed.C18268a;
import p622ed.C18279l;

/* JADX INFO: renamed from: Tc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6440a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f21711a;

    /* JADX INFO: renamed from: b */
    public final C3498g f21712b;

    /* JADX INFO: renamed from: Tc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3281v<Drawable> {

        /* JADX INFO: renamed from: a */
        public final AnimatedImageDrawable f21713a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f21713a = animatedImageDrawable;
        }

        @Override // p225Kc.InterfaceC3281v
        /* JADX INFO: renamed from: b */
        public final void mo5162b() {
            AnimatedImageDrawable animatedImageDrawable = this.f21713a;
            animatedImageDrawable.stop();
            animatedImageDrawable.clearAnimationCallbacks();
        }

        @Override // p225Kc.InterfaceC3281v
        /* JADX INFO: renamed from: c */
        public final Class<Drawable> mo5163c() {
            return Drawable.class;
        }

        @Override // p225Kc.InterfaceC3281v
        public final Drawable get() {
            return this.f21713a;
        }

        @Override // p225Kc.InterfaceC3281v
        public final int getSize() {
            AnimatedImageDrawable animatedImageDrawable = this.f21713a;
            return C18279l.m24291d(Bitmap.Config.ARGB_8888) * animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth() * 2;
        }
    }

    /* JADX INFO: renamed from: Tc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2366k<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a */
        public final C6440a f21714a;

        public b(C6440a c6440a) {
            this.f21714a = c6440a;
        }

        @Override // p183Ic.InterfaceC2366k
        /* JADX INFO: renamed from: a */
        public final boolean mo3734a(ByteBuffer byteBuffer, C2364i c2364i) throws IOException {
            ImageHeaderParser.ImageType imageTypeM20119c = C16280a.m20119c(this.f21714a.f21711a, byteBuffer);
            if (imageTypeM20119c != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                return Build.VERSION.SDK_INT >= 31 && imageTypeM20119c == ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            return true;
        }

        @Override // p183Ic.InterfaceC2366k
        /* JADX INFO: renamed from: b */
        public final InterfaceC3281v<Drawable> mo3735b(ByteBuffer byteBuffer, int i10, int i11, C2364i c2364i) throws IOException {
            return C6440a.m8685a(ImageDecoder.createSource(byteBuffer), i10, i11, c2364i);
        }
    }

    /* JADX INFO: renamed from: Tc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC2366k<InputStream, Drawable> {

        /* JADX INFO: renamed from: a */
        public final C6440a f21715a;

        public c(C6440a c6440a) {
            this.f21715a = c6440a;
        }

        @Override // p183Ic.InterfaceC2366k
        /* JADX INFO: renamed from: a */
        public final boolean mo3734a(InputStream inputStream, C2364i c2364i) throws IOException {
            C6440a c6440a = this.f21715a;
            ImageHeaderParser.ImageType imageTypeM20118b = C16280a.m20118b(c6440a.f21711a, inputStream, c6440a.f21712b);
            if (imageTypeM20118b != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                return Build.VERSION.SDK_INT >= 31 && imageTypeM20118b == ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            return true;
        }

        @Override // p183Ic.InterfaceC2366k
        /* JADX INFO: renamed from: b */
        public final InterfaceC3281v<Drawable> mo3735b(InputStream inputStream, int i10, int i11, C2364i c2364i) throws IOException {
            return C6440a.m8685a(ImageDecoder.createSource(C18268a.m24279b(inputStream)), i10, i11, c2364i);
        }
    }

    public C6440a(ArrayList arrayList, C3498g c3498g) {
        this.f21711a = arrayList;
        this.f21712b = c3498g;
    }

    /* JADX INFO: renamed from: a */
    public static a m8685a(ImageDecoder.Source source, int i10, int i11, C2364i c2364i) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C4784a(i10, i11, c2364i));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }
}
