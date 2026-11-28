package X2;

import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f25531c;

    public p() {
        this(0, 3);
    }

    public final String d() {
        return Gj.s.j(p042bi.v.j0(this.f25531c, ",\n", null, null, null, 62), "  ");
    }

    public p(int i10, int i11) {
        i10 = (i11 & 1) != 0 ? Log.LOG_LEVEL_OFF : i10;
        boolean z10 = (i11 & 2) == 0;
        this.f25529a = i10;
        this.f25530b = z10;
        this.f25531c = new ArrayList();
    }
}
