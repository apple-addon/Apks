package L0;

import F.K;
import java.util.List;
import java.util.Map;
import p252m1.InterfaceC5472u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11326a;

    public /* synthetic */ h(int i10) {
        this.f11326a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007d A[LOOP:0: B:11:0x0036->B:24:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[SYNTHETIC] */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11326a) {
            case 0:
                l lVar = (l) obj2;
                K<Object, n> k10 = lVar.f11340b;
                Object[] objArr = k10.f3548b;
                Object[] objArr2 = k10.f3549c;
                long[] jArr = k10.f3547a;
                int length = jArr.length - 2;
                Map<Object, Map<String, List<Object>>> map = lVar.f11339a;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    int i13 = (i10 << 3) + i12;
                                    Object obj3 = objArr[i13];
                                    Map<String, List<Object>> mapC = ((n) objArr2[i13]).c();
                                    if (mapC.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapC);
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i11 == 8) {
                                if (i10 != length) {
                                    i10++;
                                }
                            }
                        } else if (i10 != length) {
                            i10++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 1:
                return Integer.valueOf(((InterfaceC5472u) obj).f(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((D1.p) obj2).f2521a);
        }
    }
}
