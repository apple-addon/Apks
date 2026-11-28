package p920w0;

import com.apple.android.music.collection.mediaapi.viewmodel.C11150d;
import p295O1.C4292f;
import p438V0.C7017y;
import p984z0.C25551T;

/* JADX INFO: renamed from: w0.C3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23882C3 {

    /* JADX INFO: renamed from: a */
    public static final C25551T f79788a = new C25551T(new C11150d(1));

    /* JADX INFO: renamed from: b */
    public static final C23889D3 f79789b;

    /* JADX INFO: renamed from: c */
    public static final C23889D3 f79790c;

    static {
        long j10 = C7017y.f23612i;
        f79789b = new C23889D3(j10, Float.NaN, true);
        f79790c = new C23889D3(j10, Float.NaN, false);
    }

    /* JADX INFO: renamed from: a */
    public static C23889D3 m30275a(float f10, int i10, long j10, boolean z10) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            j10 = C7017y.f23612i;
        }
        if (C4292f.m6472e(f10, Float.NaN) && C7017y.m9470c(j10, C7017y.f23612i)) {
            return z10 ? f79789b : f79790c;
        }
        return new C23889D3(j10, f10, z10);
    }
}
