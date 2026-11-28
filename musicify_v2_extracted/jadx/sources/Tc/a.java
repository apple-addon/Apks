package Tc;

import Ic.i;
import Ic.k;
import Kc.v;
import Lc.g;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f21446b;

    /* JADX INFO: renamed from: Tc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0221a implements v<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AnimatedImageDrawable f21447a;

        public C0221a(AnimatedImageDrawable animatedImageDrawable) {
            this.f21447a = animatedImageDrawable;
        }

        @Override // Kc.v
        public final void b() {
            AnimatedImageDrawable animatedImageDrawable = this.f21447a;
            animatedImageDrawable.stop();
            animatedImageDrawable.clearAnimationCallbacks();
        }

        @Override // Kc.v
        public final Class<Drawable> c() {
            return Drawable.class;
        }

        @Override // Kc.v
        public final Drawable get() {
            return this.f21447a;
        }

        @Override // Kc.v
        public final int getSize() {
            AnimatedImageDrawable animatedImageDrawable = this.f21447a;
            return l.d(Bitmap.Config.ARGB_8888) * animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth() * 2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements k<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f21448a;

        public b(a aVar) {
            this.f21448a = aVar;
        }

        @Override // Ic.k
        public final boolean a(ByteBuffer byteBuffer, i iVar) throws IOException {
            ImageHeaderParser.ImageType imageTypeC = com.bumptech.glide.load.a.c(this.f21448a.f21445a, byteBuffer);
            if (imageTypeC != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                return Build.VERSION.SDK_INT >= 31 && imageTypeC == ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            return true;
        }

        @Override // Ic.k
        public final v<Drawable> b(ByteBuffer byteBuffer, int i10, int i11, i iVar) throws IOException {
            return a.a(ImageDecoder.createSource(byteBuffer), i10, i11, iVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements k<InputStream, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f21449a;

        public c(a aVar) {
            this.f21449a = aVar;
        }

        @Override // Ic.k
        public final boolean a(InputStream inputStream, i iVar) throws IOException {
            a aVar = this.f21449a;
            ImageHeaderParser.ImageType imageTypeB = com.bumptech.glide.load.a.b(aVar.f21445a, inputStream, aVar.f21446b);
            if (imageTypeB != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                return Build.VERSION.SDK_INT >= 31 && imageTypeB == ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            return true;
        }

        @Override // Ic.k
        public final v<Drawable> b(InputStream inputStream, int i10, int i11, i iVar) throws IOException {
            return a.a(ImageDecoder.createSource(p103ed.a.b(inputStream)), i10, i11, iVar);
        }
    }

    public a(ArrayList arrayList, g gVar) {
        this.f21445a = arrayList;
        this.f21446b = gVar;
    }

    public static C0221a a(ImageDecoder.Source source, int i10, int i11, i iVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new Qc.a(i10, i11, iVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new C0221a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }
}
