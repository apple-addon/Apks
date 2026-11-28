package p369Rc;

import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Rc.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5104s {

    /* JADX INFO: renamed from: d */
    public static final File f17360d = new File("/proc/self/fd");

    /* JADX INFO: renamed from: e */
    public static volatile C5104s f17361e;

    /* JADX INFO: renamed from: a */
    public final int f17362a;

    /* JADX INFO: renamed from: b */
    public int f17363b;

    /* JADX INFO: renamed from: c */
    public boolean f17364c = true;

    public C5104s() {
        new AtomicBoolean(false);
        this.f17362a = 20000;
    }

    /* JADX INFO: renamed from: a */
    public static C5104s m7399a() {
        if (f17361e == null) {
            synchronized (C5104s.class) {
                try {
                    if (f17361e == null) {
                        f17361e = new C5104s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17361e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7400b(int i10, int i11, boolean z10, boolean z11) {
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
                int i12 = this.f17363b + 1;
                this.f17363b = i12;
                if (i12 >= 50) {
                    this.f17363b = 0;
                    boolean z13 = ((long) f17360d.list().length) < ((long) this.f17362a);
                    this.f17364c = z13;
                    if (!z13) {
                        Log.isLoggable("Downsampler", 5);
                    }
                }
                z12 = this.f17364c;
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
