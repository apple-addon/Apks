package Z5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import java.util.Set;
import wk.A;
import wk.C;
import wk.C.a;
import wk.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.a<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f28166a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar) {
        super(0);
        this.f28166a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    @Override // p308oi.a
    public final g invoke() throws Exception {
        j jVar;
        boolean z10;
        int i10;
        int iMin;
        double dMax;
        Bitmap bitmapCreateBitmap;
        U2.a aVar;
        int iC;
        boolean z11;
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        b bVar = this.f28166a;
        p pVar = bVar.f28154a;
        b.a aVar2 = new b.a(pVar.b());
        C cB = v.b(aVar2);
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(v.b(new A(cB)).new a(), null, options);
        Exception exc = aVar2.f28158b;
        if (exc != null) {
            throw exc;
        }
        options.inJustDecodeBounds = false;
        Paint paint = m.f28175a;
        String str = options.outMimeType;
        Set<String> set = n.f28176a;
        int i12 = n.a.f28177a[bVar.f28157d.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new p020ai.n();
                }
                aVar = new U2.a(new k(v.b(new A(cB)).new a()));
                iC = aVar.c();
                if (iC != 2 || iC == 7 || iC == 4 || iC == 5) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                switch (aVar.c()) {
                    case 3:
                    case 4:
                        i11 = BR.horizontalMargin;
                        break;
                    case 5:
                    case 8:
                        i11 = 270;
                        break;
                    case 6:
                    case 7:
                        i11 = 90;
                        break;
                    default:
                        i11 = 0;
                        break;
                }
                jVar = new j(z11, i11);
            } else {
                jVar = j.f28170c;
            }
        } else if (str == null || !n.f28176a.contains(str)) {
            jVar = j.f28170c;
        } else {
            aVar = new U2.a(new k(v.b(new A(cB)).new a()));
            iC = aVar.c();
            if (iC != 2) {
                z11 = true;
            } else {
                z11 = true;
            }
            switch (aVar.c()) {
                case 3:
                case 4:
                    i11 = BR.horizontalMargin;
                    break;
                case 5:
                case 8:
                    i11 = 270;
                    break;
                case 6:
                case 7:
                    i11 = 90;
                    break;
                default:
                    i11 = 0;
                    break;
            }
            jVar = new j(z11, i11);
        }
        Exception exc2 = aVar2.f28158b;
        if (exc2 != null) {
            throw exc2;
        }
        options.inMutable = false;
        p178i6.k kVar = bVar.f28155b;
        ColorSpace colorSpace = kVar.f59638c;
        if (colorSpace != null) {
            options.inPreferredColorSpace = colorSpace;
        }
        options.inPremultiplied = kVar.f59643h;
        int i13 = jVar.f28172b;
        Bitmap.Config config = kVar.f59637b;
        boolean z12 = jVar.f28171a;
        if ((z12 || i13 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (kVar.f59642g && config == Bitmap.Config.ARGB_8888 && kotlin.jvm.internal.l.c(options.outMimeType, "image/jpeg")) {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config2 = options.outConfig;
        Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
        if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
            config = config3;
        }
        options.inPreferredConfig = config;
        p.a aVarA = pVar.a();
        boolean z13 = aVarA instanceof s;
        Context context = kVar.f59636a;
        p198j6.g gVar = kVar.f59639d;
        if (z13 && kotlin.jvm.internal.l.c(gVar, p198j6.g.f60224c)) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((s) aVarA).f28186a;
            options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
            z10 = false;
        } else {
            int i14 = options.outWidth;
            if (i14 <= 0 || (i10 = options.outHeight) <= 0) {
                options.inSampleSize = 1;
                z10 = false;
                options.inScaled = false;
            } else {
                int i15 = (i13 == 90 || i13 == 270) ? i10 : i14;
                if (i13 != 90 && i13 != 270) {
                    i14 = i10;
                }
                p198j6.g gVar2 = p198j6.g.f60224c;
                boolean zC = kotlin.jvm.internal.l.c(gVar, gVar2);
                p198j6.f fVar = kVar.f59640e;
                int iE = zC ? i15 : p276n6.g.e(gVar.f60225a, fVar);
                int iE2 = kotlin.jvm.internal.l.c(gVar, gVar2) ? i14 : p276n6.g.e(gVar.f60226b, fVar);
                int iHighestOneBit = Integer.highestOneBit(i15 / iE);
                int iHighestOneBit2 = Integer.highestOneBit(i14 / iE2);
                int[] iArr = h.a.f28169a;
                int i16 = iArr[fVar.ordinal()];
                if (i16 == 1) {
                    iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                } else {
                    if (i16 != 2) {
                        throw new p020ai.n();
                    }
                    iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                }
                if (iMin < 1) {
                    iMin = 1;
                }
                options.inSampleSize = iMin;
                double d10 = i15;
                double d11 = iMin;
                double d12 = ((double) iE) / (d10 / d11);
                double d13 = ((double) iE2) / (((double) i14) / d11);
                int i17 = iArr[fVar.ordinal()];
                if (i17 == 1) {
                    dMax = Math.max(d12, d13);
                } else {
                    if (i17 != 2) {
                        throw new p020ai.n();
                    }
                    dMax = Math.min(d12, d13);
                }
                if (kVar.f59641f && dMax > 1.0d) {
                    dMax = 1.0d;
                }
                boolean z14 = dMax == 1.0d;
                options.inScaled = !z14;
                if (!z14) {
                    if (dMax > 1.0d) {
                        options.inDensity = p347qi.a.a(((double) Log.LOG_LEVEL_OFF) / dMax);
                        options.inTargetDensity = Log.LOG_LEVEL_OFF;
                    } else {
                        options.inDensity = Log.LOG_LEVEL_OFF;
                        options.inTargetDensity = p347qi.a.a(((double) Log.LOG_LEVEL_OFF) * dMax);
                    }
                }
                z10 = false;
            }
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(cB.new a(), null, options);
            cB.close();
            Exception exc3 = aVar2.f28158b;
            if (exc3 != null) {
                throw exc3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
            if (z12 || i13 > 0) {
                Matrix matrix = new Matrix();
                float width = bitmapDecodeStream.getWidth() / 2.0f;
                float height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z12) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i13 > 0) {
                    matrix.postRotate(i13, width, height);
                }
                RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                float f10 = rectF.left;
                if (f10 != 0.0f || rectF.top != 0.0f) {
                    matrix.postTranslate(-f10, -rectF.top);
                }
                if (i13 == 90 || i13 == 270) {
                    int height2 = bitmapDecodeStream.getHeight();
                    int width2 = bitmapDecodeStream.getWidth();
                    Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                    if (config4 == null) {
                        config4 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                } else {
                    int width3 = bitmapDecodeStream.getWidth();
                    int height3 = bitmapDecodeStream.getHeight();
                    Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                    if (config5 == null) {
                        config5 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, m.f28175a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
            if (options.inSampleSize > 1 || options.inScaled) {
                z10 = true;
            }
            return new g(bitmapDrawable, z10);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(cB, th2);
                throw th3;
            }
        }
    }
}
