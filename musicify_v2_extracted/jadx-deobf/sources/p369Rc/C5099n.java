package p369Rc;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import p000A.C0004e;
import p174I3.C2212d;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.EnumC2357b;
import p183Ic.EnumC2365j;
import p245Lc.C3498g;
import p245Lc.InterfaceC3493b;
import p315P0.C4569o;
import p622ed.C18275h;
import p622ed.C18279l;

/* JADX INFO: renamed from: Rc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5099n {

    /* JADX INFO: renamed from: f */
    public static final C2363h<EnumC2357b> f17343f = C2363h.m3731a(EnumC2357b.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g */
    public static final C2363h<EnumC2365j> f17344g = new C2363h<>("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, C2363h.f7669e);

    /* JADX INFO: renamed from: h */
    public static final C2363h<Boolean> f17345h;

    /* JADX INFO: renamed from: i */
    public static final C2363h<Boolean> f17346i;

    /* JADX INFO: renamed from: j */
    public static final Set<String> f17347j;

    /* JADX INFO: renamed from: k */
    public static final a f17348k;

    /* JADX INFO: renamed from: l */
    public static final Set<ImageHeaderParser.ImageType> f17349l;

    /* JADX INFO: renamed from: m */
    public static final ArrayDeque f17350m;

    /* JADX INFO: renamed from: a */
    public final InterfaceC3493b f17351a;

    /* JADX INFO: renamed from: b */
    public final DisplayMetrics f17352b;

    /* JADX INFO: renamed from: c */
    public final C3498g f17353c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f17354d;

    /* JADX INFO: renamed from: e */
    public final C5104s f17355e = C5104s.m7399a();

    /* JADX INFO: renamed from: Rc.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7369a();

        /* JADX INFO: renamed from: b */
        void mo7370b(InterfaceC3493b interfaceC3493b, Bitmap bitmap) throws IOException;
    }

    static {
        AbstractC5098m.e eVar = AbstractC5098m.f17336a;
        Boolean bool = Boolean.FALSE;
        f17345h = C2363h.m3731a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f17346i = C2363h.m3731a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        f17347j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f17348k = new a();
        f17349l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = C18279l.f58759a;
        f17350m = new ArrayDeque(0);
    }

    public C5099n(ArrayList arrayList, DisplayMetrics displayMetrics, InterfaceC3493b interfaceC3493b, C3498g c3498g) {
        this.f17354d = arrayList;
        C4569o.m6867h(displayMetrics, "Argument must not be null");
        this.f17352b = displayMetrics;
        C4569o.m6867h(interfaceC3493b, "Argument must not be null");
        this.f17351a = interfaceC3493b;
        C4569o.m6867h(c3498g, "Argument must not be null");
        this.f17353c = c3498g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        throw r4;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m7393c(InterfaceC5105t interfaceC5105t, BitmapFactory.Options options, b bVar, InterfaceC3493b interfaceC3493b) throws IOException {
        if (!options.inJustDecodeBounds) {
            bVar.mo7369a();
            interfaceC5105t.mo7402b();
        }
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = C5082B.f17305d;
        lock.lock();
        try {
            try {
                Bitmap bitmapMo7401a = interfaceC5105t.mo7401a(options);
                lock.unlock();
                return bitmapMo7401a;
            } catch (IllegalArgumentException e10) {
                StringBuilder sbM31d = C0004e.m31d("Exception decoding bitmap, outWidth: ", i10, ", outHeight: ", i11, ", outMimeType: ");
                sbM31d.append(str);
                sbM31d.append(", inBitmap: ");
                sbM31d.append(m7394d(options.inBitmap));
                IOException iOException = new IOException(sbM31d.toString(), e10);
                Log.isLoggable("Downsampler", 3);
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOException;
                }
                try {
                    interfaceC3493b.mo5416c(bitmap);
                    options.inBitmap = null;
                    Bitmap bitmapM7393c = m7393c(interfaceC5105t, options, bVar, interfaceC3493b);
                    C5082B.f17305d.unlock();
                    return bitmapM7393c;
                } catch (IOException unused) {
                    throw iOException;
                }
            }
        } catch (Throwable th2) {
            C5082B.f17305d.unlock();
            throw th2;
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: d */
    public static String m7394d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX INFO: renamed from: e */
    public static void m7395e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* JADX INFO: renamed from: a */
    public final C5090e m7396a(InterfaceC5105t interfaceC5105t, int i10, int i11, C2364i c2364i, b bVar) throws IOException {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f17353c.m5425d(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
        synchronized (C5099n.class) {
            arrayDeque = f17350m;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                m7395e(options);
            }
        }
        options.inTempStorage = bArr;
        EnumC2357b enumC2357b = (EnumC2357b) c2364i.m3733c(f17343f);
        EnumC2365j enumC2365j = (EnumC2365j) c2364i.m3733c(f17344g);
        AbstractC5098m abstractC5098m = (AbstractC5098m) c2364i.m3733c(AbstractC5098m.f17341f);
        boolean zBooleanValue = ((Boolean) c2364i.m3733c(f17345h)).booleanValue();
        C2363h<Boolean> c2363h = f17346i;
        try {
            C5090e c5090eM7378d = C5090e.m7378d(this.f17351a, m7397b(interfaceC5105t, options, abstractC5098m, enumC2357b, enumC2365j, c2364i.m3733c(c2363h) != null && ((Boolean) c2364i.m3733c(c2363h)).booleanValue(), i10, i11, zBooleanValue, bVar));
            m7395e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return c5090eM7378d;
        } finally {
            m7395e(options);
            ArrayDeque arrayDeque2 = f17350m;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f17353c.m5429h(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0215  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final Bitmap m7397b(InterfaceC5105t interfaceC5105t, BitmapFactory.Options options, AbstractC5098m abstractC5098m, EnumC2357b enumC2357b, EnumC2365j enumC2365j, boolean z10, int i10, int i11, boolean z11, b bVar) throws IOException {
        char c10;
        boolean z12;
        int i12;
        boolean z13;
        boolean zHasAlpha;
        boolean z14;
        int i13;
        Bitmap bitmap;
        ColorSpace colorSpace;
        Bitmap.Config config;
        int i14;
        int i15;
        int iFloor;
        int iFloor2;
        int i16 = C18275h.f58749a;
        SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        InterfaceC3493b interfaceC3493b = this.f17351a;
        m7393c(interfaceC5105t, options, bVar, interfaceC3493b);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i17 = iArr[0];
        int i18 = iArr[1];
        boolean z15 = (i17 == -1 || i18 == -1) ? false : z10;
        int iMo7403c = interfaceC5105t.mo7403c();
        switch (iMo7403c) {
            case 3:
            case 4:
                c10 = 180;
                break;
            case 5:
            case 6:
                c10 = 'Z';
                break;
            case 7:
            case 8:
                c10 = 270;
                break;
            default:
                c10 = 0;
                break;
        }
        switch (iMo7403c) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z12 = true;
                break;
            default:
                z12 = false;
                break;
        }
        int i19 = i10;
        if (i19 == Integer.MIN_VALUE) {
            i19 = (c10 == 'Z' || c10 == 270) ? i18 : i17;
        }
        if (i11 == -2147483648) {
            i11 = (c10 == 'Z' || c10 == 270) ? i17 : i18;
        }
        ImageHeaderParser.ImageType imageTypeMo7404d = interfaceC5105t.mo7404d();
        if (i17 <= 0 || i18 <= 0) {
            i12 = i17;
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageTypeMo7404d);
            }
        } else {
            if (c10 == 'Z' || c10 == 270) {
                i14 = i18;
                i15 = i17;
            } else {
                i15 = i18;
                i14 = i17;
            }
            float fMo7392b = abstractC5098m.mo7392b(i14, i15, i19, i11);
            if (fMo7392b <= 0.0f) {
                StringBuilder sb2 = new StringBuilder("Cannot scale with factor: ");
                sb2.append(fMo7392b);
                sb2.append(" from: ");
                sb2.append(abstractC5098m);
                sb2.append(", source: [");
                C2212d.m3579f(sb2, i17, "x", i18, "], target: [");
                sb2.append(i19);
                sb2.append("x");
                sb2.append(i11);
                sb2.append("]");
                throw new IllegalArgumentException(sb2.toString());
            }
            AbstractC5098m.g gVarMo7391a = abstractC5098m.mo7391a(i14, i15, i19, i11);
            if (gVarMo7391a == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            float f10 = i14;
            float f11 = i15;
            int i20 = i14 / ((int) (((double) (fMo7392b * f10)) + 0.5d));
            int i21 = i15 / ((int) (((double) (fMo7392b * f11)) + 0.5d));
            AbstractC5098m.g gVar = AbstractC5098m.g.MEMORY;
            int iMax = Math.max(1, Integer.highestOneBit(gVarMo7391a == gVar ? Math.max(i20, i21) : Math.min(i20, i21)));
            if (gVarMo7391a == gVar && iMax < 1.0f / fMo7392b) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageTypeMo7404d == ImageHeaderParser.ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f10 / fMin);
                iFloor2 = (int) Math.ceil(f11 / fMin);
                int i22 = iMax / 8;
                if (i22 > 0) {
                    iFloor /= i22;
                    iFloor2 /= i22;
                }
            } else if (imageTypeMo7404d == ImageHeaderParser.ImageType.PNG || imageTypeMo7404d == ImageHeaderParser.ImageType.PNG_A) {
                float f12 = iMax;
                iFloor = (int) Math.floor(f10 / f12);
                iFloor2 = (int) Math.floor(f11 / f12);
            } else if (imageTypeMo7404d.isWebp()) {
                float f13 = iMax;
                iFloor = Math.round(f10 / f13);
                iFloor2 = Math.round(f11 / f13);
            } else if (i14 % iMax == 0 && i15 % iMax == 0) {
                iFloor = i14 / iMax;
                iFloor2 = i15 / iMax;
            } else {
                options.inJustDecodeBounds = true;
                m7393c(interfaceC5105t, options, bVar, interfaceC3493b);
                options.inJustDecodeBounds = false;
                int[] iArr2 = {options.outWidth, options.outHeight};
                iFloor = iArr2[0];
                iFloor2 = iArr2[1];
            }
            double dMo7392b = abstractC5098m.mo7392b(iFloor, iFloor2, i19, i11);
            int iRound = (int) Math.round((dMo7392b <= 1.0d ? dMo7392b : 1.0d / dMo7392b) * 2.147483647E9d);
            int i23 = (int) ((((double) iRound) * dMo7392b) + 0.5d);
            options.inTargetDensity = (int) (((dMo7392b / ((double) (i23 / iRound))) * ((double) i23)) + 0.5d);
            if (dMo7392b > 1.0d) {
                dMo7392b = 1.0d / dMo7392b;
            }
            int iRound2 = (int) Math.round(dMo7392b * 2.147483647E9d);
            options.inDensity = iRound2;
            int i24 = options.inTargetDensity;
            if (i24 <= 0 || iRound2 <= 0 || i24 == iRound2) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inScaled = true;
            }
            Log.isLoggable("Downsampler", 2);
            i12 = i17;
            i18 = i18;
        }
        boolean zM7400b = this.f17355e.m7400b(i19, i11, z15, z12);
        if (zM7400b) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z13 = false;
            options.inMutable = false;
        } else {
            z13 = false;
        }
        if (zM7400b) {
            z14 = true;
        } else if (enumC2357b != EnumC2357b.PREFER_ARGB_8888) {
            try {
                zHasAlpha = interfaceC5105t.mo7404d().hasAlpha();
            } catch (IOException unused) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Objects.toString(enumC2357b);
                }
                zHasAlpha = z13;
            }
            Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            options.inPreferredConfig = config2;
            if (config2 == Bitmap.Config.RGB_565) {
                z14 = true;
                options.inDither = true;
            } else {
                z14 = true;
            }
        } else {
            z14 = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        if (i12 < 0 || i18 < 0 || !z11) {
            int i25 = options.inTargetDensity;
            float f14 = (i25 <= 0 || (i13 = options.inDensity) <= 0 || i25 == i13) ? z13 : z14 ? i25 / options.inDensity : 1.0f;
            float f15 = options.inSampleSize;
            int iCeil = (int) Math.ceil(i12 / f15);
            int iCeil2 = (int) Math.ceil(i18 / f15);
            int iRound3 = Math.round(iCeil * f14);
            i11 = Math.round(iCeil2 * f14);
            Log.isLoggable("Downsampler", 2);
            i19 = iRound3;
        }
        if (i19 > 0 && i11 > 0 && (config = options.inPreferredConfig) != Bitmap.Config.HARDWARE) {
            Bitmap.Config config3 = options.outConfig;
            if (config3 != null) {
                config = config3;
            }
            options.inBitmap = interfaceC3493b.mo5415b(i19, i11, config);
        }
        if (enumC2365j != null) {
            options.inPreferredColorSpace = ColorSpace.get((enumC2365j != EnumC2365j.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) ? z13 : z14 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapM7393c = m7393c(interfaceC5105t, options, bVar, interfaceC3493b);
        bVar.mo7370b(interfaceC3493b, bitmapM7393c);
        if (Log.isLoggable("Downsampler", 2)) {
            m7394d(bitmapM7393c);
            m7394d(options.inBitmap);
            Thread.currentThread().getName();
            SystemClock.elapsedRealtimeNanos();
        }
        if (bitmapM7393c == null) {
            return null;
        }
        bitmapM7393c.setDensity(this.f17352b.densityDpi);
        switch (iMo7403c) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                Matrix matrix = new Matrix();
                switch (iMo7403c) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF = new RectF(0.0f, 0.0f, bitmapM7393c.getWidth(), bitmapM7393c.getHeight());
                matrix.mapRect(rectF);
                Bitmap bitmapMo5418e = interfaceC3493b.mo5418e(Math.round(rectF.width()), Math.round(rectF.height()), bitmapM7393c.getConfig() != null ? bitmapM7393c.getConfig() : Bitmap.Config.ARGB_8888);
                matrix.postTranslate(-rectF.left, -rectF.top);
                bitmapMo5418e.setHasAlpha(bitmapM7393c.hasAlpha());
                C5082B.m7371a(bitmapM7393c, bitmapMo5418e, matrix);
                bitmap = bitmapMo5418e;
                break;
            default:
                bitmap = bitmapM7393c;
                break;
        }
        if (bitmapM7393c.equals(bitmap)) {
            return bitmap;
        }
        interfaceC3493b.mo5416c(bitmapM7393c);
        return bitmap;
    }

    /* JADX INFO: renamed from: Rc.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {
        @Override // p369Rc.C5099n.b
        /* JADX INFO: renamed from: a */
        public final void mo7369a() {
        }

        @Override // p369Rc.C5099n.b
        /* JADX INFO: renamed from: b */
        public final void mo7370b(InterfaceC3493b interfaceC3493b, Bitmap bitmap) {
        }
    }
}
