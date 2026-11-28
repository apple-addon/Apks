package W;

import C3.C0984b;
import F.C1104l;
import F.C1106n;
import com.google.android.exoplayer2.util.Log;
import java.util.List;

/* JADX INFO: renamed from: W.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2635d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.B<List<C2640f0.b>> f24484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.B<Object> f24485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24487d;

    public AbstractC2635d(C0984b c0984b) {
        F.B b10 = C1104l.f3644a;
        this.f24484a = new F.B<>();
        int[] iArr = C1106n.f3649a;
        new F.C((Object) null);
        this.f24485b = new F.B<>();
        this.f24486c = Log.LOG_LEVEL_OFF;
        this.f24487d = Integer.MIN_VALUE;
    }

    public final boolean a() {
        return (this.f24486c == Integer.MAX_VALUE || this.f24487d == Integer.MIN_VALUE) ? false : true;
    }

    public final void b() {
        this.f24486c = Log.LOG_LEVEL_OFF;
        this.f24487d = Integer.MIN_VALUE;
        this.f24485b.c();
        F.B<List<C2640f0.b>> b10 = this.f24484a;
        long[] jArr = b10.f3639a;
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
                        int i14 = b10.f3640b[i13];
                        List list = (List) b10.f3641c[i13];
                        int size = list.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            ((C2640f0.b) list.get(i15)).cancel();
                        }
                        b10.h(i13);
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
