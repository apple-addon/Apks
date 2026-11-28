package p192J0;

import kotlin.jvm.internal.C19981l;
import p108F.C1181H;
import p108F.C1184K;

/* JADX INFO: renamed from: J0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2436d implements InterfaceC2438f {

    /* JADX INFO: renamed from: b */
    public boolean f7928b;

    /* JADX INFO: renamed from: c */
    public boolean f7929c;

    /* JADX INFO: renamed from: a */
    public boolean f7927a = true;

    /* JADX INFO: renamed from: d */
    public final C1184K<Object, Object> f7930d = new C1184K<>((Object) null);

    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[LOOP:0: B:5:0x000d->B:25:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b A[EDGE_INSN: B:29:0x006b->B:26:0x006b BREAK  A[LOOP:0: B:5:0x000d->B:25:0x0068], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m3837a() {
        C1184K<Object, Object> c1184k = this.f7930d;
        Object[] objArr = c1184k.f3559c;
        long[] jArr = c1184k.f3557a;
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
                            if (obj instanceof C1181H) {
                                C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>");
                                C1181H c1181h = (C1181H) obj;
                                Object[] objArr2 = c1181h.f3536a;
                                int i13 = c1181h.f3537b;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    Object obj2 = objArr2[i14];
                                    if (obj2 instanceof InterfaceC2437e) {
                                        ((InterfaceC2437e) obj2).m3838a();
                                    }
                                }
                            } else if (obj instanceof InterfaceC2437e) {
                                ((InterfaceC2437e) obj).m3838a();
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
        c1184k.m2040g();
    }
}
