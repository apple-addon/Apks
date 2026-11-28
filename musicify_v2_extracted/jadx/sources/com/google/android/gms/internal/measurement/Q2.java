package com.google.android.gms.internal.measurement;

import J3.C1346k;
import J3.C1358q;
import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Q2<MessageType extends Q2<MessageType, BuilderType>, BuilderType extends R2<MessageType, BuilderType>> implements T3 {
    protected int zza = 0;

    /* JADX WARN: Type inference failed for: r1v11, types: [E[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [E[], java.lang.Object[]] */
    public static <T> void g(Iterable<T> iterable, List<? super T> list) {
        Charset charset = C4709v3.f53901a;
        iterable.getClass();
        if (iterable instanceof I3) {
            List<?> listM537a = ((I3) iterable).m537a();
            I3 i10 = (I3) list;
            int size = list.size();
            for (Object obj : listM537a) {
                if (obj == null) {
                    String strD = C1358q.d(i10.size() - size, "Element at index ", " is null.");
                    for (int size2 = i10.size() - 1; size2 >= size; size2--) {
                        i10.remove(size2);
                    }
                    throw new NullPointerException(strD);
                }
                if (obj instanceof X2) {
                    i10.m538a();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    X2.g(bArr, 0, bArr.length);
                    i10.m538a();
                } else {
                    i10.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC4571b4) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            } else if (list instanceof C4578c4) {
                C4578c4 c4578c4 = (C4578c4) list;
                int i11 = ((C4578c4) list).f53704c + size3;
                E[] eArr = c4578c4.f53703b;
                if (i11 > eArr.length) {
                    if (eArr.length == 0) {
                        c4578c4.f53703b = new Object[Math.max(i11, 10)];
                    } else {
                        int length = eArr.length;
                        while (length < i11) {
                            length = C1346k.a(length, 3, 2, 1, 10);
                        }
                        c4578c4.f53703b = Arrays.copyOf(c4578c4.f53703b, length);
                    }
                }
            }
        }
        int size4 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    R2.g(size4, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size5 = list2.size();
        for (int i12 = 0; i12 < size5; i12++) {
            A.d.c cVar = (Object) list2.get(i12);
            if (cVar == null) {
                R2.g(size4, list);
                throw null;
            }
            list.add(cVar);
        }
    }

    public int d(InterfaceC4599f4 interfaceC4599f4) {
        int i10 = i();
        if (i10 != -1) {
            return i10;
        }
        int iE = interfaceC4599f4.e(this);
        h(iE);
        return iE;
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final C4577c3 e() {
        try {
            int iD = ((AbstractC4695t3) this).d(null);
            C4577c3 c4577c3 = X2.f53652b;
            byte[] bArr = new byte[iD];
            Logger logger = AbstractC4591e3.f53722c;
            AbstractC4591e3.a aVar = new AbstractC4591e3.a(bArr, iD);
            ((AbstractC4695t3) this).f(aVar);
            if (aVar.o1() == 0) {
                return new C4577c3(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(F9.j.c("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    public void h(int i10) {
        throw new UnsupportedOperationException();
    }

    public int i() {
        throw new UnsupportedOperationException();
    }

    public final byte[] j() {
        try {
            int iD = ((AbstractC4695t3) this).d(null);
            byte[] bArr = new byte[iD];
            Logger logger = AbstractC4591e3.f53722c;
            AbstractC4591e3.a aVar = new AbstractC4591e3.a(bArr, iD);
            ((AbstractC4695t3) this).f(aVar);
            if (aVar.o1() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(F9.j.c("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e10);
        }
    }
}
