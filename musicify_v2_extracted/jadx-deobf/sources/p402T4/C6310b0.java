package p402T4;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: T4.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6310b0 {

    /* JADX INFO: renamed from: a */
    public final int f21196a;

    /* JADX INFO: renamed from: b */
    public final int f21197b;

    /* JADX INFO: renamed from: c */
    public final boolean f21198c;

    /* JADX INFO: renamed from: d */
    public final int f21199d;

    /* JADX INFO: renamed from: e */
    public final int f21200e;

    public C6310b0(boolean z10, int i10, int i11, int i12, int i13) {
        i11 = (i13 & 2) != 0 ? i10 : i11;
        i12 = (i13 & 8) != 0 ? i10 * 3 : i12;
        this.f21196a = i10;
        this.f21197b = i11;
        this.f21198c = z10;
        this.f21199d = i12;
        this.f21200e = Log.LOG_LEVEL_OFF;
        if (!z10 && i11 == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
    }
}
