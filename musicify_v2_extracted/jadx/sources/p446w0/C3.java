package p446w0;

import O1.f;
import V0.C2558y;
import com.apple.android.music.collection.mediaapi.viewmodel.d;
import p506z0.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f78021a = new T(new d(1));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D3 f78022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D3 f78023c;

    static {
        long j10 = C2558y.f23311i;
        f78022b = new D3(j10, Float.NaN, true);
        f78023c = new D3(j10, Float.NaN, false);
    }

    public static D3 a(float f10, int i10, long j10, boolean z10) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            j10 = C2558y.f23311i;
        }
        if (f.e(f10, Float.NaN) && C2558y.c(j10, C2558y.f23311i)) {
            return z10 ? f78022b : f78023c;
        }
        return new D3(j10, f10, z10);
    }
}
