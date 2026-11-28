package p234L0;

import bi.C10076o;
import bi.C10086y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p108F.C1184K;
import p108F.C1195W;
import p149Gj.C1710a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: L0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3422o implements InterfaceC3421n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<Object, Boolean> f11470a;

    /* JADX INFO: renamed from: b */
    public final C1184K<String, List<Object>> f11471b;

    /* JADX INFO: renamed from: c */
    public C1184K<String, List<InterfaceC21222a<Object>>> f11472c;

    /* JADX INFO: renamed from: L0.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3421n.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1184K<String, List<InterfaceC21222a<Object>>> f11473a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11474b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21222a<Object> f11475c;

        public a(C1184K<String, List<InterfaceC21222a<Object>>> c1184k, String str, InterfaceC21222a<? extends Object> interfaceC21222a) {
            this.f11473a = c1184k;
            this.f11474b = str;
            this.f11475c = interfaceC21222a;
        }

        @Override // p234L0.InterfaceC3421n.a
        /* JADX INFO: renamed from: a */
        public final void mo5331a() {
            C1184K<String, List<InterfaceC21222a<Object>>> c1184k = this.f11473a;
            String str = this.f11474b;
            List<InterfaceC21222a<Object>> listM2044k = c1184k.m2044k(str);
            if (listM2044k != null) {
                listM2044k.remove(this.f11475c);
            }
            List<InterfaceC21222a<Object>> list = listM2044k;
            if (list == null || list.isEmpty()) {
                return;
            }
            c1184k.m2046m(str, listM2044k);
        }
    }

    public C3422o(Map<String, ? extends List<? extends Object>> map, InterfaceC21233l<Object, Boolean> interfaceC21233l) {
        C1184K<String, List<Object>> c1184k;
        this.f11470a = interfaceC21233l;
        if (map == null || map.isEmpty()) {
            c1184k = null;
        } else {
            c1184k = new C1184K<>(map.size());
            for (Map.Entry<String, ? extends List<? extends Object>> entry : map.entrySet()) {
                c1184k.m2046m(entry.getKey(), entry.getValue());
            }
        }
        this.f11471b = c1184k;
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: a */
    public final boolean mo5327a(Object obj) {
        return this.f11470a.invoke(obj).booleanValue();
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: b */
    public final InterfaceC3421n.a mo5328b(String str, InterfaceC21222a<? extends Object> interfaceC21222a) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!C1710a.m2903q(str.charAt(i10))) {
                C1184K<String, List<InterfaceC21222a<Object>>> c1184kM2076b = this.f11472c;
                if (c1184kM2076b == null) {
                    c1184kM2076b = C1195W.m2076b();
                    this.f11472c = c1184kM2076b;
                }
                List<InterfaceC21222a<Object>> listM2072d = c1184kM2076b.m2072d(str);
                if (listM2072d == null) {
                    listM2072d = new ArrayList<>();
                    c1184kM2076b.m2046m(str, listM2072d);
                }
                listM2072d.add(interfaceC21222a);
                return new a(c1184kM2076b, str, interfaceC21222a);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: c */
    public final Map<String, List<Object>> mo5329c() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        int i10;
        long[] jArr2;
        int i11;
        C1184K<String, List<Object>> c1184k = this.f11471b;
        if (c1184k == null && this.f11472c == null) {
            return C10086y.f36820a;
        }
        int i12 = 0;
        int i13 = c1184k != null ? c1184k.f3561e : 0;
        C1184K<String, List<InterfaceC21222a<Object>>> c1184k2 = this.f11472c;
        HashMap map = new HashMap(i13 + (c1184k2 != null ? c1184k2.f3561e : 0));
        char c11 = 7;
        long j13 = -9187201950435737472L;
        int i14 = 8;
        if (c1184k != null) {
            Object[] objArr = c1184k.f3558b;
            Object[] objArr2 = c1184k.f3559c;
            long[] jArr3 = c1184k.f3557a;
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
        C1184K<String, List<InterfaceC21222a<Object>>> c1184k3 = this.f11472c;
        if (c1184k3 != null) {
            Object[] objArr3 = c1184k3.f3558b;
            Object[] objArr4 = c1184k3.f3559c;
            long[] jArr4 = c1184k3.f3557a;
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
                                    Object objInvoke = ((InterfaceC21222a) list.get(i12)).invoke();
                                    if (objInvoke != null) {
                                        if (!mo5327a(objInvoke)) {
                                            throw new IllegalStateException(C3411d.m5320a(objInvoke).toString());
                                        }
                                        map.put(str, C10076o.m14386p(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i12 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((InterfaceC21222a) list.get(i12)).invoke();
                                        if (objInvoke2 != null && !mo5327a(objInvoke2)) {
                                            throw new IllegalStateException(C3411d.m5320a(objInvoke2).toString());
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

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: d */
    public final Object mo5330d(String str) {
        C1184K<String, List<Object>> c1184k = this.f11471b;
        List<Object> listM2044k = c1184k != null ? c1184k.m2044k(str) : null;
        List<Object> list = listM2044k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (listM2044k.size() > 1 && c1184k != null) {
            List<Object> listSubList = listM2044k.subList(1, listM2044k.size());
            int iM2042i = c1184k.m2042i(str);
            if (iM2042i < 0) {
                iM2042i = ~iM2042i;
            }
            Object[] objArr = c1184k.f3559c;
            Object obj = objArr[iM2042i];
            c1184k.f3558b[iM2042i] = str;
            objArr[iM2042i] = listSubList;
        }
        return listM2044k.get(0);
    }
}
