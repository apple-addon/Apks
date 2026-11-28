package T4;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20936e;

    public b0(boolean z10, int i10, int i11, int i12, int i13) {
        i11 = (i13 & 2) != 0 ? i10 : i11;
        i12 = (i13 & 8) != 0 ? i10 * 3 : i12;
        this.f20932a = i10;
        this.f20933b = i11;
        this.f20934c = z10;
        this.f20935d = i12;
        this.f20936e = Log.LOG_LEVEL_OFF;
        if (!z10 && i11 == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
    }
}
