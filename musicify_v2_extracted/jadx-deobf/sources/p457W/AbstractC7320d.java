package p457W;

import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p047C3.C0514b;
import p108F.C1175B;
import p108F.C1176C;
import p108F.C1217l;
import p108F.C1219n;

/* JADX INFO: renamed from: W.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7320d {

    /* JADX INFO: renamed from: a */
    public final C1175B<List<C7325f0.b>> f24804a;

    /* JADX INFO: renamed from: b */
    public final C1175B<Object> f24805b;

    /* JADX INFO: renamed from: c */
    public int f24806c;

    /* JADX INFO: renamed from: d */
    public int f24807d;

    public AbstractC7320d(C0514b c0514b) {
        C1175B c1175b = C1217l.f3654a;
        this.f24804a = new C1175B<>();
        int[] iArr = C1219n.f3659a;
        new C1176C((Object) null);
        this.f24805b = new C1175B<>();
        this.f24806c = Log.LOG_LEVEL_OFF;
        this.f24807d = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9781a() {
        return (this.f24806c == Integer.MAX_VALUE || this.f24807d == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m9782b() {
        this.f24806c = Log.LOG_LEVEL_OFF;
        this.f24807d = Integer.MIN_VALUE;
        this.f24805b.m1996c();
        C1175B<List<C7325f0.b>> c1175b = this.f24804a;
        long[] jArr = c1175b.f3649a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        int i14 = c1175b.f3650b[i13];
                        List list = (List) c1175b.f3651c[i13];
                        int size = list.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            ((C7325f0.b) list.get(i15)).cancel();
                        }
                        c1175b.m2001h(i13);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }
}
