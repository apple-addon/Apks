package p245Lc;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import p622ed.C18279l;

/* JADX INFO: renamed from: Lc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3499h implements InterfaceC3493b {

    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config f11810f = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a */
    public final C3501j f11811a;

    /* JADX INFO: renamed from: b */
    public final Set<Bitmap.Config> f11812b;

    /* JADX INFO: renamed from: c */
    public final a f11813c;

    /* JADX INFO: renamed from: d */
    public final long f11814d;

    /* JADX INFO: renamed from: e */
    public long f11815e;

    /* JADX INFO: renamed from: Lc.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C3499h(long j10) {
        C3501j c3501j = new C3501j();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f11814d = j10;
        this.f11811a = c3501j;
        this.f11812b = setUnmodifiableSet;
        this.f11813c = new a();
    }

    @Override // p245Lc.InterfaceC3493b
    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: a */
    public final void mo5414a(int i10) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i10 >= 40 || i10 >= 20) {
            mo5417d();
        } else if (i10 >= 20 || i10 == 15) {
            m5433g(this.f11814d / 2);
        }
    }

    @Override // p245Lc.InterfaceC3493b
    /* JADX INFO: renamed from: b */
    public final Bitmap mo5415b(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM5432f = m5432f(i10, i11, config);
        if (bitmapM5432f != null) {
            return bitmapM5432f;
        }
        if (config == null) {
            config = f11810f;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // p245Lc.InterfaceC3493b
    /* JADX INFO: renamed from: c */
    public final synchronized void mo5416c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f11811a.getClass();
                if (C18279l.m24290c(bitmap) <= this.f11814d && this.f11812b.contains(bitmap.getConfig())) {
                    this.f11811a.getClass();
                    int iM24290c = C18279l.m24290c(bitmap);
                    this.f11811a.m5438e(bitmap);
                    this.f11813c.getClass();
                    this.f11815e += (long) iM24290c;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f11811a.getClass();
                        C3501j.m5434c(C18279l.m24290c(bitmap), bitmap.getConfig());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Objects.toString(this.f11811a);
                    }
                    m5433g(this.f11814d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f11811a.getClass();
                C3501j.m5434c(C18279l.m24290c(bitmap), bitmap.getConfig());
                bitmap.isMutable();
                this.f11812b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p245Lc.InterfaceC3493b
    /* JADX INFO: renamed from: d */
    public final void mo5417d() {
        Log.isLoggable("LruBitmapPool", 3);
        m5433g(0L);
    }

    @Override // p245Lc.InterfaceC3493b
    /* JADX INFO: renamed from: e */
    public final Bitmap mo5418e(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM5432f = m5432f(i10, i11, config);
        if (bitmapM5432f != null) {
            bitmapM5432f.eraseColor(0);
            return bitmapM5432f;
        }
        if (config == null) {
            config = f11810f;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized Bitmap m5432f(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM5436b;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapM5436b = this.f11811a.m5436b(i10, i11, config != null ? config : f11810f);
            if (bitmapM5436b != null) {
                long j10 = this.f11815e;
                this.f11811a.getClass();
                this.f11815e = j10 - ((long) C18279l.m24290c(bitmapM5436b));
                this.f11813c.getClass();
                bitmapM5436b.setHasAlpha(true);
                bitmapM5436b.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f11811a.getClass();
                C3501j.m5434c(C18279l.m24291d(config) * i10 * i11, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f11811a.getClass();
                C3501j.m5434c(C18279l.m24291d(config) * i10 * i11, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f11811a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapM5436b;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m5433g(long j10) {
        while (this.f11815e > j10) {
            C3501j c3501j = this.f11811a;
            Bitmap bitmapM5421c = c3501j.f11822b.m5421c();
            if (bitmapM5421c != null) {
                c3501j.m5435a(Integer.valueOf(C18279l.m24290c(bitmapM5421c)), bitmapM5421c);
            }
            if (bitmapM5421c == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Objects.toString(this.f11811a);
                }
                this.f11815e = 0L;
                return;
            }
            this.f11813c.getClass();
            long j11 = this.f11815e;
            this.f11811a.getClass();
            this.f11815e = j11 - ((long) C18279l.m24290c(bitmapM5421c));
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f11811a.getClass();
                C3501j.m5434c(C18279l.m24290c(bitmapM5421c), bitmapM5421c.getConfig());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f11811a);
            }
            bitmapM5421c.recycle();
        }
    }
}
