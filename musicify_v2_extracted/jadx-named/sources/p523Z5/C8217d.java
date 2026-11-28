package p523Z5;

import ai.C8537n;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.util.Log;
import java.util.Set;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p421U2.C6582a;
import p688i6.C19106k;
import p708j6.C19321g;
import p708j6.EnumC19320f;
import p775n6.C20758g;
import p803oi.InterfaceC21222a;
import p837qi.C22829a;
import p939wk.C24726A;
import p939wk.C24728C;
import p939wk.C24728C.a;
import p939wk.C24758v;

/* JADX INFO: renamed from: Z5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8217d extends AbstractC19983n implements InterfaceC21222a<C8220g> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8215b f28564a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8217d(C8215b c8215b) {
        super(0);
        this.f28564a = c8215b;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    @Override // p803oi.InterfaceC21222a
    public final C8220g invoke() throws Exception {
        C8223j c8223j;
        boolean z10;
        int i10;
        int iMin;
        double dMax;
        Bitmap bitmapCreateBitmap;
        C6582a c6582a;
        int iM8881c;
        boolean z11;
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        C8215b c8215b = this.f28564a;
        AbstractC8229p abstractC8229p = c8215b.f28552a;
        C8215b.a aVar = new C8215b.a(abstractC8229p.mo10763b());
        C24728C c24728cM30835b = C24758v.m30835b(aVar);
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(C24758v.m30835b(new C24726A(c24728cM30835b)).new a(), null, options);
        Exception exc = aVar.f28556b;
        if (exc != null) {
            throw exc;
        }
        options.inJustDecodeBounds = false;
        Paint paint = C8226m.f28573a;
        String str = options.outMimeType;
        Set<String> set = C8227n.f28574a;
        int i12 = C8227n.a.f28575a[c8215b.f28555d.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new C8537n();
                }
                c6582a = new C6582a(new C8224k(C24758v.m30835b(new C24726A(c24728cM30835b)).new a()));
                iM8881c = c6582a.m8881c();
                if (iM8881c != 2 || iM8881c == 7 || iM8881c == 4 || iM8881c == 5) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                switch (c6582a.m8881c()) {
                    case 3:
                    case 4:
                        i11 = C13449BR.horizontalMargin;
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
                c8223j = new C8223j(z11, i11);
            } else {
                c8223j = C8223j.f28568c;
            }
        } else if (str == null || !C8227n.f28574a.contains(str)) {
            c8223j = C8223j.f28568c;
        } else {
            c6582a = new C6582a(new C8224k(C24758v.m30835b(new C24726A(c24728cM30835b)).new a()));
            iM8881c = c6582a.m8881c();
            if (iM8881c != 2) {
                z11 = true;
            } else {
                z11 = true;
            }
            switch (c6582a.m8881c()) {
                case 3:
                case 4:
                    i11 = C13449BR.horizontalMargin;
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
            c8223j = new C8223j(z11, i11);
        }
        Exception exc2 = aVar.f28556b;
        if (exc2 != null) {
            throw exc2;
        }
        options.inMutable = false;
        C19106k c19106k = c8215b.f28553b;
        ColorSpace colorSpace = c19106k.f61205c;
        if (colorSpace != null) {
            options.inPreferredColorSpace = colorSpace;
        }
        options.inPremultiplied = c19106k.f61210h;
        int i13 = c8223j.f28570b;
        Bitmap.Config config = c19106k.f61204b;
        boolean z12 = c8223j.f28569a;
        if ((z12 || i13 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (c19106k.f61209g && config == Bitmap.Config.ARGB_8888 && C19981l.m26521c(options.outMimeType, "image/jpeg")) {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config2 = options.outConfig;
        Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
        if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
            config = config3;
        }
        options.inPreferredConfig = config;
        AbstractC8229p.a aVarMo10762a = abstractC8229p.mo10762a();
        boolean z13 = aVarMo10762a instanceof C8232s;
        Context context = c19106k.f61203a;
        C19321g c19321g = c19106k.f61206d;
        if (z13 && C19981l.m26521c(c19321g, C19321g.f61795c)) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((C8232s) aVarMo10762a).f28584a;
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
                C19321g c19321g2 = C19321g.f61795c;
                boolean zM26521c = C19981l.m26521c(c19321g, c19321g2);
                EnumC19320f enumC19320f = c19106k.f61207e;
                int iM27353e = zM26521c ? i15 : C20758g.m27353e(c19321g.f61796a, enumC19320f);
                int iM27353e2 = C19981l.m26521c(c19321g, c19321g2) ? i14 : C20758g.m27353e(c19321g.f61797b, enumC19320f);
                int iHighestOneBit = Integer.highestOneBit(i15 / iM27353e);
                int iHighestOneBit2 = Integer.highestOneBit(i14 / iM27353e2);
                int[] iArr = C8221h.a.f28567a;
                int i16 = iArr[enumC19320f.ordinal()];
                if (i16 == 1) {
                    iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                } else {
                    if (i16 != 2) {
                        throw new C8537n();
                    }
                    iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                }
                if (iMin < 1) {
                    iMin = 1;
                }
                options.inSampleSize = iMin;
                double d10 = i15;
                double d11 = iMin;
                double d12 = ((double) iM27353e) / (d10 / d11);
                double d13 = ((double) iM27353e2) / (((double) i14) / d11);
                int i17 = iArr[enumC19320f.ordinal()];
                if (i17 == 1) {
                    dMax = Math.max(d12, d13);
                } else {
                    if (i17 != 2) {
                        throw new C8537n();
                    }
                    dMax = Math.min(d12, d13);
                }
                if (c19106k.f61208f && dMax > 1.0d) {
                    dMax = 1.0d;
                }
                boolean z14 = dMax == 1.0d;
                options.inScaled = !z14;
                if (!z14) {
                    if (dMax > 1.0d) {
                        options.inDensity = C22829a.m29133a(((double) Log.LOG_LEVEL_OFF) / dMax);
                        options.inTargetDensity = Log.LOG_LEVEL_OFF;
                    } else {
                        options.inDensity = Log.LOG_LEVEL_OFF;
                        options.inTargetDensity = C22829a.m29133a(((double) Log.LOG_LEVEL_OFF) * dMax);
                    }
                }
                z10 = false;
            }
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(c24728cM30835b.new a(), null, options);
            c24728cM30835b.close();
            Exception exc3 = aVar.f28556b;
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
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, C8226m.f28573a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
            if (options.inSampleSize > 1 || options.inScaled) {
                z10 = true;
            }
            return new C8220g(bitmapDrawable, z10);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(c24728cM30835b, th2);
                throw th3;
            }
        }
    }
}
