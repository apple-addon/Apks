package L0;

import F.K;
import F.W;
import Gj.C1149a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<Object, Boolean> f11344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K<String, List<Object>> f11345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public K<String, List<p308oi.a<Object>>> f11346c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K<String, List<p308oi.a<Object>>> f11347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f11348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Object> f11349c;

        public a(K<String, List<p308oi.a<Object>>> k10, String str, p308oi.a<? extends Object> aVar) {
            this.f11347a = k10;
            this.f11348b = str;
            this.f11349c = aVar;
        }

        @Override // L0.n.a
        public final void a() {
            K<String, List<p308oi.a<Object>>> k10 = this.f11347a;
            String str = this.f11348b;
            List<p308oi.a<Object>> listK = k10.k(str);
            if (listK != null) {
                listK.remove(this.f11349c);
            }
            List<p308oi.a<Object>> list = listK;
            if (list == null || list.isEmpty()) {
                return;
            }
            k10.m(str, listK);
        }
    }

    public o(Map<String, ? extends List<? extends Object>> map, p308oi.l<Object, Boolean> lVar) {
        K<String, List<Object>> k10;
        this.f11344a = lVar;
        if (map == null || map.isEmpty()) {
            k10 = null;
        } else {
            k10 = new K<>(map.size());
            for (Map.Entry<String, ? extends List<? extends Object>> entry : map.entrySet()) {
                k10.m(entry.getKey(), entry.getValue());
            }
        }
        this.f11345b = k10;
    }

    @Override // L0.n
    public final boolean a(Object obj) {
        return this.f11344a.invoke(obj).booleanValue();
    }

    @Override // L0.n
    public final n.a b(String str, p308oi.a<? extends Object> aVar) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!C1149a.q(str.charAt(i10))) {
                K<String, List<p308oi.a<Object>>> kB = this.f11346c;
                if (kB == null) {
                    kB = W.b();
                    this.f11346c = kB;
                }
                List<p308oi.a<Object>> listD = kB.d(str);
                if (listD == null) {
                    listD = new ArrayList<>();
                    kB.m(str, listD);
                }
                listD.add(aVar);
                return new a(kB, str, aVar);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // L0.n
    public final Map<String, List<Object>> c() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        int i10;
        long[] jArr2;
        int i11;
        K<String, List<Object>> k10 = this.f11345b;
        if (k10 == null && this.f11346c == null) {
            return y.f36259a;
        }
        int i12 = 0;
        int i13 = k10 != null ? k10.f3551e : 0;
        K<String, List<p308oi.a<Object>>> k11 = this.f11346c;
        HashMap map = new HashMap(i13 + (k11 != null ? k11.f3551e : 0));
        char c11 = 7;
        long j13 = -9187201950435737472L;
        int i14 = 8;
        if (k10 != null) {
            Object[] objArr = k10.f3548b;
            Object[] objArr2 = k10.f3549c;
            long[] jArr3 = k10.f3547a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i15 = 0;
                j11 = 128;
                while (true) {
                    long j14 = jArr3[i15];
                    j12 = 255;
                    if ((((~j14) << c11) & j14 & j13) != j13) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j14 & 255) < 128) {
                                int i18 = (i15 << 3) + i17;
                                map.put((String) objArr[i18], (List) objArr2[i18]);
                            }
                            j14 >>= 8;
                            i17++;
                            c11 = c11;
                            j13 = j13;
                        }
                        c10 = c11;
                        j10 = j13;
                        if (i16 != 8) {
                            break;
                        }
                    } else {
                        c10 = c11;
                        j10 = j13;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    c11 = c10;
                    j13 = j10;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        K<String, List<p308oi.a<Object>>> k12 = this.f11346c;
        if (k12 != null) {
            Object[] objArr3 = k12.f3548b;
            Object[] objArr4 = k12.f3549c;
            long[] jArr4 = k12.f3547a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i19 = 0;
                while (true) {
                    long j15 = jArr4[i19];
                    if ((((~j15) << c10) & j15 & j10) != j10) {
                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                        int i21 = i12;
                        while (i21 < i20) {
                            if ((j15 & j12) < j11) {
                                int i22 = (i19 << 3) + i21;
                                Object obj = objArr3[i22];
                                List list = (List) objArr4[i22];
                                String str = (String) obj;
                                i11 = i14;
                                if (list.size() == 1) {
                                    Object objInvoke = ((p308oi.a) list.get(i12)).invoke();
                                    if (objInvoke != null) {
                                        if (!a(objInvoke)) {
                                            throw new IllegalStateException(d.a(objInvoke).toString());
                                        }
                                        map.put(str, p042bi.o.p(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i12 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((p308oi.a) list.get(i12)).invoke();
                                        if (objInvoke2 != null && !a(objInvoke2)) {
                                            throw new IllegalStateException(d.a(objInvoke2).toString());
                                        }
                                        arrayList.add(objInvoke2);
                                        i12++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i11 = i14;
                            }
                            j15 >>= i11;
                            i21++;
                            i14 = i11;
                            jArr4 = jArr2;
                            i12 = 0;
                        }
                        jArr = jArr4;
                        i10 = i14;
                        if (i20 != i10) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i10 = i14;
                    }
                    if (i19 == length2) {
                        break;
                    }
                    i19++;
                    i14 = i10;
                    jArr4 = jArr;
                    i12 = 0;
                }
            }
        }
        return map;
    }

    @Override // L0.n
    public final Object d(String str) {
        K<String, List<Object>> k10 = this.f11345b;
        List<Object> listK = k10 != null ? k10.k(str) : null;
        List<Object> list = listK;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (listK.size() > 1 && k10 != null) {
            List<Object> listSubList = listK.subList(1, listK.size());
            int i10 = k10.i(str);
            if (i10 < 0) {
                i10 = ~i10;
            }
            Object[] objArr = k10.f3549c;
            Object obj = objArr[i10];
            k10.f3548b[i10] = str;
            objArr[i10] = listSubList;
        }
        return listK.get(0);
    }
}
