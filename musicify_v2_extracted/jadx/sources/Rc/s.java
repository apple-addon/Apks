package Rc;

import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final File f17141d = new File("/proc/self/fd");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile s f17142e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17145c = true;

    public s() {
        new AtomicBoolean(false);
        this.f17143a = 20000;
    }

    public static s a() {
        if (f17142e == null) {
            synchronized (s.class) {
                try {
                    if (f17142e == null) {
                        f17142e = new s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17142e;
    }

    public final boolean b(int i10, int i11, boolean z10, boolean z11) {
        boolean z12;
        if (!z10) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z11) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i10 < 0 || i11 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        synchronized (this) {
            try {
                int i12 = this.f17144b + 1;
                this.f17144b = i12;
                if (i12 >= 50) {
                    this.f17144b = 0;
                    boolean z13 = ((long) f17141d.list().length) < ((long) this.f17143a);
                    this.f17145c = z13;
                    if (!z13) {
                        Log.isLoggable("Downsampler", 5);
                    }
                }
                z12 = this.f17145c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }
}
