package J0;

import F.H;
import F.K;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7840c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7838a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K<Object, Object> f7841d = new K<>((Object) null);

    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[LOOP:0: B:5:0x000d->B:25:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b A[EDGE_INSN: B:29:0x006b->B:26:0x006b BREAK  A[LOOP:0: B:5:0x000d->B:25:0x0068], SYNTHETIC] */
    public final void a() {
        K<Object, Object> k10 = this.f7841d;
        Object[] objArr = k10.f3549c;
        long[] jArr = k10.f3547a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof H) {
                                l.e(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>");
                                H h3 = (H) obj;
                                Object[] objArr2 = h3.f3526a;
                                int i13 = h3.f3527b;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    Object obj2 = objArr2[i14];
                                    if (obj2 instanceof e) {
                                        ((e) obj2).a();
                                    }
                                }
                            } else if (obj instanceof e) {
                                ((e) obj).a();
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        k10.g();
    }
}
