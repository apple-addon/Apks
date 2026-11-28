package p987z3;

import android.os.Bundle;
import java.util.Objects;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25703D extends Exception {

    /* JADX INFO: renamed from: d */
    public static final String f88360d;

    /* JADX INFO: renamed from: e */
    public static final String f88361e;

    /* JADX INFO: renamed from: f */
    public static final String f88362f;

    /* JADX INFO: renamed from: g */
    public static final String f88363g;

    /* JADX INFO: renamed from: h */
    public static final String f88364h;

    /* JADX INFO: renamed from: j */
    public static final String f88365j;

    /* JADX INFO: renamed from: a */
    public final int f88366a;

    /* JADX INFO: renamed from: b */
    public final long f88367b;

    /* JADX INFO: renamed from: c */
    public final Bundle f88368c;

    static {
        int i10 = C0519d0.f1713a;
        f88360d = Integer.toString(0, 36);
        f88361e = Integer.toString(1, 36);
        f88362f = Integer.toString(2, 36);
        f88363g = Integer.toString(3, 36);
        f88364h = Integer.toString(4, 36);
        f88365j = Integer.toString(5, 36);
    }

    public C25703D(String str, Throwable th2, int i10, Bundle bundle, long j10) {
        super(str, th2);
        this.f88366a = i10;
        this.f88368c = bundle;
        this.f88367b = j10;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo3600a(C25703D c25703d) {
        if (this == c25703d) {
            return true;
        }
        if (c25703d != null && getClass() == c25703d.getClass()) {
            Throwable cause = getCause();
            Throwable cause2 = c25703d.getCause();
            if (cause == null || cause2 == null) {
                if (cause == null && cause2 == null) {
                }
            } else if (!Objects.equals(cause.getMessage(), cause2.getMessage()) || !cause.getClass().equals(cause2.getClass())) {
                return false;
            }
            if (this.f88366a == c25703d.f88366a && Objects.equals(getMessage(), c25703d.getMessage()) && this.f88367b == c25703d.f88367b) {
                return true;
            }
        }
        return false;
    }
}
