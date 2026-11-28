package p234L0;

import java.util.List;
import java.util.Map;
import p067D1.C0761p;
import p108F.C1184K;
import p757m1.InterfaceC20547u;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: L0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3415h implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11452a;

    public /* synthetic */ C3415h(int i10) {
        this.f11452a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007d A[LOOP:0: B:11:0x0036->B:24:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[SYNTHETIC] */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11452a) {
            case 0:
                C3419l c3419l = (C3419l) obj2;
                C1184K<Object, InterfaceC3421n> c1184k = c3419l.f11466b;
                Object[] objArr = c1184k.f3558b;
                Object[] objArr2 = c1184k.f3559c;
                long[] jArr = c1184k.f3557a;
                int length = jArr.length - 2;
                Map<Object, Map<String, List<Object>>> map = c3419l.f11465a;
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
                                    Map<String, List<Object>> mapMo5329c = ((InterfaceC3421n) objArr2[i13]).mo5329c();
                                    if (mapMo5329c.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapMo5329c);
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
                return Integer.valueOf(((InterfaceC20547u) obj).mo27066f(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((C0761p) obj2).f2520a);
        }
    }
}
