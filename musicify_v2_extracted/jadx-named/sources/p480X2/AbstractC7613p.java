package p480X2;

import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import p149Gj.C1728s;

/* JADX INFO: renamed from: X2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7613p implements InterfaceC7608k {

    /* JADX INFO: renamed from: a */
    public int f25874a;

    /* JADX INFO: renamed from: b */
    public final boolean f25875b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f25876c;

    public AbstractC7613p() {
        this(0, 3);
    }

    /* JADX INFO: renamed from: d */
    public final String m10109d() {
        return C1728s.m2960j(C10083v.m14454j0(this.f25876c, ",\n", null, null, null, 62), "  ");
    }

    public AbstractC7613p(int i10, int i11) {
        i10 = (i11 & 1) != 0 ? Log.LOG_LEVEL_OFF : i10;
        boolean z10 = (i11 & 2) == 0;
        this.f25874a = i10;
        this.f25875b = z10;
        this.f25876c = new ArrayList();
    }
}
