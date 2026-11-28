package Lc;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config f11675f = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f11676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Bitmap.Config> f11677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f11678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11680e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public h(long j10) {
        j jVar = new j();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f11679d = j10;
        this.f11676a = jVar;
        this.f11677b = setUnmodifiableSet;
        this.f11678c = new a();
    }

    @Override // Lc.b
    @SuppressLint({"InlinedApi"})
    public final void a(int i10) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i10 >= 40 || i10 >= 20) {
            d();
        } else if (i10 >= 20 || i10 == 15) {
            g(this.f11679d / 2);
        }
    }

    @Override // Lc.b
    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapF = f(i10, i11, config);
        if (bitmapF != null) {
            return bitmapF;
        }
        if (config == null) {
            config = f11675f;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // Lc.b
    public final synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f11676a.getClass();
                if (l.c(bitmap) <= this.f11679d && this.f11677b.contains(bitmap.getConfig())) {
                    this.f11676a.getClass();
                    int iC = l.c(bitmap);
                    this.f11676a.e(bitmap);
                    this.f11678c.getClass();
                    this.f11680e += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f11676a.getClass();
                        j.c(l.c(bitmap), bitmap.getConfig());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Objects.toString(this.f11676a);
                    }
                    g(this.f11679d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f11676a.getClass();
                j.c(l.c(bitmap), bitmap.getConfig());
                bitmap.isMutable();
                this.f11677b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Lc.b
    public final void d() {
        Log.isLoggable("LruBitmapPool", 3);
        g(0L);
    }

    @Override // Lc.b
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapF = f(i10, i11, config);
        if (bitmapF != null) {
            bitmapF.eraseColor(0);
            return bitmapF;
        }
        if (config == null) {
            config = f11675f;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    public final synchronized Bitmap f(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.f11676a.b(i10, i11, config != null ? config : f11675f);
            if (bitmapB != null) {
                long j10 = this.f11680e;
                this.f11676a.getClass();
                this.f11680e = j10 - ((long) l.c(bitmapB));
                this.f11678c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f11676a.getClass();
                j.c(l.d(config) * i10 * i11, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f11676a.getClass();
                j.c(l.d(config) * i10 * i11, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f11676a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapB;
    }

    public final synchronized void g(long j10) {
        while (this.f11680e > j10) {
            j jVar = this.f11676a;
            Bitmap bitmapC = jVar.f11687b.c();
            if (bitmapC != null) {
                jVar.a(Integer.valueOf(l.c(bitmapC)), bitmapC);
            }
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Objects.toString(this.f11676a);
                }
                this.f11680e = 0L;
                return;
            }
            this.f11678c.getClass();
            long j11 = this.f11680e;
            this.f11676a.getClass();
            this.f11680e = j11 - ((long) l.c(bitmapC));
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f11676a.getClass();
                j.c(l.c(bitmapC), bitmapC.getConfig());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f11676a);
            }
            bitmapC.recycle();
        }
    }
}
