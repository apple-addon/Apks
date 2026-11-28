package p509z3;

import C3.d0;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class D extends Exception {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f86445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f86446h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86447j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f86450c;

    static {
        int i10 = d0.f1720a;
        f86442d = Integer.toString(0, 36);
        f86443e = Integer.toString(1, 36);
        f86444f = Integer.toString(2, 36);
        f86445g = Integer.toString(3, 36);
        f86446h = Integer.toString(4, 36);
        f86447j = Integer.toString(5, 36);
    }

    public D(String str, Throwable th2, int i10, Bundle bundle, long j10) {
        super(str, th2);
        this.f86448a = i10;
        this.f86450c = bundle;
        this.f86449b = j10;
    }

    public boolean a(D d10) {
        if (this == d10) {
            return true;
        }
        if (d10 != null && getClass() == d10.getClass()) {
            Throwable cause = getCause();
            Throwable cause2 = d10.getCause();
            if (cause == null || cause2 == null) {
                if (cause == null && cause2 == null) {
                }
            } else if (!Objects.equals(cause.getMessage(), cause2.getMessage()) || !cause.getClass().equals(cause2.getClass())) {
                return false;
            }
            if (this.f86448a == d10.f86448a && Objects.equals(getMessage(), d10.getMessage()) && this.f86449b == d10.f86449b) {
                return true;
            }
        }
        return false;
    }
}
