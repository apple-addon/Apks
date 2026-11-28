package p506z0;

import F.B;
import java.util.ArrayList;
import p020ai.l;
import p020ai.t;
import p503yi.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f85888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f85891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B<Y> f85892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f85893f;

    public I0(int i10, ArrayList arrayList) {
        this.f85888a = arrayList;
        this.f85889b = i10;
        if (i10 < 0) {
            K0.a("Invalid start index");
        }
        this.f85891d = new ArrayList();
        B<Y> b10 = new B<>();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C6966e0 c6966e0 = (C6966e0) this.f85888a.get(i12);
            int i13 = c6966e0.f86016c;
            int i14 = c6966e0.f86017d;
            b10.i(i13, new Y(i12, i11, i14));
            i11 += i14;
        }
        this.f85892e = b10;
        this.f85893f = l.b(new W(this, 1));
    }

    public final boolean a(int i10, int i11) {
        int i12;
        B<Y> b10 = this.f85892e;
        Y yB = b10.b(i10);
        if (yB == null) {
            return false;
        }
        int i13 = yB.f85976b;
        int i14 = i11 - yB.f85977c;
        yB.f85977c = i11;
        if (i14 == 0) {
            return true;
        }
        Object[] objArr = b10.f3641c;
        long[] jArr = b10.f3639a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i15 = 0;
        while (true) {
            long j10 = jArr[i15];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((255 & j10) < 128) {
                        Y y10 = (Y) objArr[(i15 << 3) + i17];
                        if (y10.f85976b >= i13 && !y10.equals(yB) && (i12 = y10.f85976b + i14) >= 0) {
                            y10.f85976b = i12;
                        }
                    }
                    j10 >>= 8;
                }
                if (i16 != 8) {
                    return true;
                }
            }
            if (i15 == length) {
                return true;
            }
            i15++;
        }
    }
}
