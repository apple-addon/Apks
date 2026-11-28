package p984z0;

import ai.C8535l;
import ai.C8543t;
import java.util.ArrayList;
import p108F.C1175B;
import p980yi.C25454W;

/* JADX INFO: renamed from: z0.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25530I0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f87794a;

    /* JADX INFO: renamed from: b */
    public final int f87795b;

    /* JADX INFO: renamed from: c */
    public int f87796c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f87797d;

    /* JADX INFO: renamed from: e */
    public final C1175B<C25561Y> f87798e;

    /* JADX INFO: renamed from: f */
    public final C8543t f87799f;

    public C25530I0(int i10, ArrayList arrayList) {
        this.f87794a = arrayList;
        this.f87795b = i10;
        if (i10 < 0) {
            C25535K0.m31694a("Invalid start index");
        }
        this.f87797d = new ArrayList();
        C1175B<C25561Y> c1175b = new C1175B<>();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C25578e0 c25578e0 = (C25578e0) this.f87794a.get(i12);
            int i13 = c25578e0.f87925c;
            int i14 = c25578e0.f87926d;
            c1175b.m2002i(i13, new C25561Y(i12, i11, i14));
            i11 += i14;
        }
        this.f87798e = c1175b;
        this.f87799f = C8535l.m11031b(new C25454W(this, 1));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m31693a(int i10, int i11) {
        int i12;
        C1175B<C25561Y> c1175b = this.f87798e;
        C25561Y c25561yM2118b = c1175b.m2118b(i10);
        if (c25561yM2118b == null) {
            return false;
        }
        int i13 = c25561yM2118b.f87884b;
        int i14 = i11 - c25561yM2118b.f87885c;
        c25561yM2118b.f87885c = i11;
        if (i14 == 0) {
            return true;
        }
        Object[] objArr = c1175b.f3651c;
        long[] jArr = c1175b.f3649a;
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
                        C25561Y c25561y = (C25561Y) objArr[(i15 << 3) + i17];
                        if (c25561y.f87884b >= i13 && !c25561y.equals(c25561yM2118b) && (i12 = c25561y.f87884b + i14) >= 0) {
                            c25561y.f87884b = i12;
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
