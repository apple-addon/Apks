package Rc;

import I3.C1283d;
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
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ic.h<Ic.b> f17125f = Ic.h.a(Ic.b.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ic.h<Ic.j> f17126g = new Ic.h<>("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, Ic.h.f7589e);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ic.h<Boolean> f17127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Ic.h<Boolean> f17128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<String> f17129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f17130k;
    public static final Set<ImageHeaderParser.ImageType> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ArrayDeque f17131m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f17132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f17133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.g f17134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f17135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f17136e = s.a();

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        void b(Lc.b bVar, Bitmap bitmap) throws IOException;
    }

    static {
        m.e eVar = m.f17118a;
        Boolean bool = Boolean.FALSE;
        f17127h = Ic.h.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f17128i = Ic.h.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        f17129j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f17130k = new a();
        l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = p103ed.l.f57242a;
        f17131m = new ArrayDeque(0);
    }

    public n(ArrayList arrayList, DisplayMetrics displayMetrics, Lc.b bVar, Lc.g gVar) {
        this.f17135d = arrayList;
        P0.o.h(displayMetrics, "Argument must not be null");
        this.f17133b = displayMetrics;
        P0.o.h(bVar, "Argument must not be null");
        this.f17132a = bVar;
        P0.o.h(gVar, "Argument must not be null");
        this.f17134c = gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(Rc.t r8, android.graphics.BitmapFactory.Options r9, Rc.n.b r10, Lc.b r11) throws java.io.IOException {
        /*
            boolean r0 = r9.inJustDecodeBounds
            if (r0 != 0) goto La
            r10.a()
            r8.b()
        La:
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            java.lang.String r2 = r9.outMimeType
            java.util.concurrent.locks.Lock r3 = Rc.B.f17087d
            r3.lock()
            android.graphics.Bitmap r8 = r8.a(r9)     // Catch: java.lang.IllegalArgumentException -> L1d java.lang.Throwable -> L5e
            r3.unlock()
            return r8
        L1d:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            java.lang.String r6 = ", outHeight: "
            java.lang.String r7 = ", outMimeType: "
            java.lang.StringBuilder r0 = A.e.d(r5, r0, r6, r1, r7)     // Catch: java.lang.Throwable -> L5e
            r0.append(r2)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = ", inBitmap: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r1 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = d(r1)     // Catch: java.lang.Throwable -> L5e
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = "Downsampler"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r0 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5d
            r11.c(r0)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            r0 = 0
            r9.inBitmap = r0     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            android.graphics.Bitmap r8 = c(r8, r9, r10, r11)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            java.util.concurrent.locks.Lock r9 = Rc.B.f17087d
            r9.unlock()
            return r8
        L5c:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5d:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5e:
            r8 = move-exception
            java.util.concurrent.locks.Lock r9 = Rc.B.f17087d
            r9.unlock()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Rc.n.c(Rc.t, android.graphics.BitmapFactory$Options, Rc.n$b, Lc.b):android.graphics.Bitmap");
    }

    @TargetApi(19)
    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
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

    public final C1885e a(t tVar, int i10, int i11, Ic.i iVar, b bVar) throws IOException {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f17134c.d(com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
        synchronized (n.class) {
            arrayDeque = f17131m;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        Ic.b bVar2 = (Ic.b) iVar.c(f17125f);
        Ic.j jVar = (Ic.j) iVar.c(f17126g);
        m mVar = (m) iVar.c(m.f17123f);
        boolean zBooleanValue = ((Boolean) iVar.c(f17127h)).booleanValue();
        Ic.h<Boolean> hVar = f17128i;
        try {
            C1885e c1885eD = C1885e.d(this.f17132a, b(tVar, options, mVar, bVar2, jVar, iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue(), i10, i11, zBooleanValue, bVar));
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return c1885eD;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = f17131m;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f17134c.h(bArr);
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
    public final Bitmap b(t tVar, BitmapFactory.Options options, m mVar, Ic.b bVar, Ic.j jVar, boolean z10, int i10, int i11, boolean z11, b bVar2) throws IOException {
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
        int i16 = p103ed.h.f57232a;
        SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        Lc.b bVar3 = this.f17132a;
        c(tVar, options, bVar2, bVar3);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i17 = iArr[0];
        int i18 = iArr[1];
        boolean z15 = (i17 == -1 || i18 == -1) ? false : z10;
        int iC = tVar.c();
        switch (iC) {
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
        switch (iC) {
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
        ImageHeaderParser.ImageType imageTypeD = tVar.d();
        if (i17 <= 0 || i18 <= 0) {
            i12 = i17;
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageTypeD);
            }
        } else {
            if (c10 == 'Z' || c10 == 270) {
                i14 = i18;
                i15 = i17;
            } else {
                i15 = i18;
                i14 = i17;
            }
            float fB = mVar.b(i14, i15, i19, i11);
            if (fB <= 0.0f) {
                StringBuilder sb2 = new StringBuilder("Cannot scale with factor: ");
                sb2.append(fB);
                sb2.append(" from: ");
                sb2.append(mVar);
                sb2.append(", source: [");
                C1283d.f(sb2, i17, "x", i18, "], target: [");
                sb2.append(i19);
                sb2.append("x");
                sb2.append(i11);
                sb2.append("]");
                throw new IllegalArgumentException(sb2.toString());
            }
            m.g gVarA = mVar.a(i14, i15, i19, i11);
            if (gVarA == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            float f10 = i14;
            float f11 = i15;
            int i20 = i14 / ((int) (((double) (fB * f10)) + 0.5d));
            int i21 = i15 / ((int) (((double) (fB * f11)) + 0.5d));
            m.g gVar = m.g.MEMORY;
            int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(i20, i21) : Math.min(i20, i21)));
            if (gVarA == gVar && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageTypeD == ImageHeaderParser.ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f10 / fMin);
                iFloor2 = (int) Math.ceil(f11 / fMin);
                int i22 = iMax / 8;
                if (i22 > 0) {
                    iFloor /= i22;
                    iFloor2 /= i22;
                }
            } else if (imageTypeD == ImageHeaderParser.ImageType.PNG || imageTypeD == ImageHeaderParser.ImageType.PNG_A) {
                float f12 = iMax;
                iFloor = (int) Math.floor(f10 / f12);
                iFloor2 = (int) Math.floor(f11 / f12);
            } else if (imageTypeD.isWebp()) {
                float f13 = iMax;
                iFloor = Math.round(f10 / f13);
                iFloor2 = Math.round(f11 / f13);
            } else if (i14 % iMax == 0 && i15 % iMax == 0) {
                iFloor = i14 / iMax;
                iFloor2 = i15 / iMax;
            } else {
                options.inJustDecodeBounds = true;
                c(tVar, options, bVar2, bVar3);
                options.inJustDecodeBounds = false;
                int[] iArr2 = {options.outWidth, options.outHeight};
                iFloor = iArr2[0];
                iFloor2 = iArr2[1];
            }
            double dB = mVar.b(iFloor, iFloor2, i19, i11);
            int iRound = (int) Math.round((dB <= 1.0d ? dB : 1.0d / dB) * 2.147483647E9d);
            int i23 = (int) ((((double) iRound) * dB) + 0.5d);
            options.inTargetDensity = (int) (((dB / ((double) (i23 / iRound))) * ((double) i23)) + 0.5d);
            if (dB > 1.0d) {
                dB = 1.0d / dB;
            }
            int iRound2 = (int) Math.round(dB * 2.147483647E9d);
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
        boolean zB = this.f17136e.b(i19, i11, z15, z12);
        if (zB) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z13 = false;
            options.inMutable = false;
        } else {
            z13 = false;
        }
        if (zB) {
            z14 = true;
        } else if (bVar != Ic.b.PREFER_ARGB_8888) {
            try {
                zHasAlpha = tVar.d().hasAlpha();
            } catch (IOException unused) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Objects.toString(bVar);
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
            options.inBitmap = bVar3.b(i19, i11, config);
        }
        if (jVar != null) {
            options.inPreferredColorSpace = ColorSpace.get((jVar != Ic.j.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) ? z13 : z14 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapC = c(tVar, options, bVar2, bVar3);
        bVar2.b(bVar3, bitmapC);
        if (Log.isLoggable("Downsampler", 2)) {
            d(bitmapC);
            d(options.inBitmap);
            Thread.currentThread().getName();
            SystemClock.elapsedRealtimeNanos();
        }
        if (bitmapC == null) {
            return null;
        }
        bitmapC.setDensity(this.f17133b.densityDpi);
        switch (iC) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                Matrix matrix = new Matrix();
                switch (iC) {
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
                RectF rectF = new RectF(0.0f, 0.0f, bitmapC.getWidth(), bitmapC.getHeight());
                matrix.mapRect(rectF);
                Bitmap bitmapE = bVar3.e(Math.round(rectF.width()), Math.round(rectF.height()), bitmapC.getConfig() != null ? bitmapC.getConfig() : Bitmap.Config.ARGB_8888);
                matrix.postTranslate(-rectF.left, -rectF.top);
                bitmapE.setHasAlpha(bitmapC.hasAlpha());
                B.a(bitmapC, bitmapE, matrix);
                bitmap = bitmapE;
                break;
            default:
                bitmap = bitmapC;
                break;
        }
        if (bitmapC.equals(bitmap)) {
            return bitmap;
        }
        bVar3.c(bitmapC);
        return bitmap;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {
        @Override // Rc.n.b
        public final void a() {
        }

        @Override // Rc.n.b
        public final void b(Lc.b bVar, Bitmap bitmap) {
        }
    }
}
