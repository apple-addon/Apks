package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC17045Q2;
import com.google.android.gms.internal.measurement.AbstractC17051R2;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;
import p000A.C0003d;
import p118F9.C1364j;
import p195J3.C2507k;
import p195J3.C2519q;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17045Q2<MessageType extends AbstractC17045Q2<MessageType, BuilderType>, BuilderType extends AbstractC17051R2<MessageType, BuilderType>> implements InterfaceC17066T3 {
    protected int zza = 0;

    /* JADX WARN: Type inference failed for: r1v11, types: [E[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [E[], java.lang.Object[]] */
    /* JADX INFO: renamed from: g */
    public static <T> void m21243g(Iterable<T> iterable, List<? super T> list) {
        Charset charset = C17268v3.f55346a;
        iterable.getClass();
        if (iterable instanceof InterfaceC16990I3) {
            List<?> listM20849a = ((InterfaceC16990I3) iterable).m20849a();
            InterfaceC16990I3 interfaceC16990I3 = (InterfaceC16990I3) list;
            int size = list.size();
            for (Object obj : listM20849a) {
                if (obj == null) {
                    String strM4021d = C2519q.m4021d(interfaceC16990I3.size() - size, "Element at index ", " is null.");
                    for (int size2 = interfaceC16990I3.size() - 1; size2 >= size; size2--) {
                        interfaceC16990I3.remove(size2);
                    }
                    throw new NullPointerException(strM4021d);
                }
                if (obj instanceof AbstractC17093X2) {
                    interfaceC16990I3.m20850a();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    AbstractC17093X2.m21378g(bArr, 0, bArr.length);
                    interfaceC16990I3.m20850a();
                } else {
                    interfaceC16990I3.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC17124b4) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            } else if (list instanceof C17132c4) {
                C17132c4 c17132c4 = (C17132c4) list;
                int i10 = ((C17132c4) list).f55148c + size3;
                E[] eArr = c17132c4.f55147b;
                if (i10 > eArr.length) {
                    if (eArr.length == 0) {
                        c17132c4.f55147b = new Object[Math.max(i10, 10)];
                    } else {
                        int length = eArr.length;
                        while (length < i10) {
                            length = C2507k.m4006a(length, 3, 2, 1, 10);
                        }
                        c17132c4.f55147b = Arrays.copyOf(c17132c4.f55147b, length);
                    }
                }
            }
        }
        int size4 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    AbstractC17051R2.m21264g(size4, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size5 = list2.size();
        for (int i11 = 0; i11 < size5; i11++) {
            C0003d.c cVar = (Object) list2.get(i11);
            if (cVar == null) {
                AbstractC17051R2.m21264g(size4, list);
                throw null;
            }
            list.add(cVar);
        }
    }

    /* JADX INFO: renamed from: d */
    public int mo21244d(InterfaceC17156f4 interfaceC17156f4) {
        int iMo21247i = mo21247i();
        if (iMo21247i != -1) {
            return iMo21247i;
        }
        int iMo21355e = interfaceC17156f4.mo21355e(this);
        mo21246h(iMo21355e);
        return iMo21355e;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17066T3
    /* JADX INFO: renamed from: e */
    public final C17131c3 mo21245e() {
        try {
            int iMo21244d = ((AbstractC17254t3) this).mo21244d(null);
            C17131c3 c17131c3 = AbstractC17093X2.f55096b;
            byte[] bArr = new byte[iMo21244d];
            Logger logger = AbstractC17147e3.f55166c;
            AbstractC17147e3.a aVar = new AbstractC17147e3.a(bArr, iMo21244d);
            ((AbstractC17254t3) this).mo21327f(aVar);
            if (aVar.m21434o1() == 0) {
                return new C17131c3(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(C1364j.m2297c("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void mo21246h(int i10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: i */
    public int mo21247i() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m21248j() {
        try {
            int iMo21244d = ((AbstractC17254t3) this).mo21244d(null);
            byte[] bArr = new byte[iMo21244d];
            Logger logger = AbstractC17147e3.f55166c;
            AbstractC17147e3.a aVar = new AbstractC17147e3.a(bArr, iMo21244d);
            ((AbstractC17254t3) this).mo21327f(aVar);
            if (aVar.m21434o1() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(C1364j.m2297c("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e10);
        }
    }
}
