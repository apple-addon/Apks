package p924w4;

import com.google.android.exoplayer2.C16311C;
import java.util.List;
import p025B3.C0229a;
import p434Uf.AbstractC6765E;

/* JADX INFO: renamed from: w4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24297c {

    /* JADX INFO: renamed from: a */
    public final AbstractC6765E<C0229a> f82037a;

    /* JADX INFO: renamed from: b */
    public final long f82038b;

    /* JADX INFO: renamed from: c */
    public final long f82039c;

    /* JADX INFO: renamed from: d */
    public final long f82040d;

    public C24297c(List<C0229a> list, long j10, long j11) {
        this.f82037a = AbstractC6765E.m9125y(list);
        this.f82038b = j10;
        this.f82039c = j11;
        long j12 = C16311C.TIME_UNSET;
        if (j10 != C16311C.TIME_UNSET && j11 != C16311C.TIME_UNSET) {
            j12 = j10 + j11;
        }
        this.f82040d = j12;
    }
}
