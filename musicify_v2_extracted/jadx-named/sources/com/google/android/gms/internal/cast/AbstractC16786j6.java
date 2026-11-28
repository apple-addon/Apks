package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.AbstractC16777i6;
import com.google.android.gms.internal.cast.AbstractC16786j6;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import p118F9.C1365k;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.j6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16786j6<MessageType extends AbstractC16786j6<MessageType, BuilderType>, BuilderType extends AbstractC16777i6<MessageType, BuilderType>> implements InterfaceC16778i7 {
    protected int zza = 0;

    /* JADX INFO: renamed from: e */
    public static void m20574e(ArrayList arrayList, List list) {
        Charset charset = C16626Q6.f54409a;
        int size = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof C16841p7) {
            C16841p7 c16841p7 = (C16841p7) list;
            int i10 = ((C16841p7) list).f54686c + size;
            int length = c16841p7.f54685b.length;
            if (i10 > length) {
                if (length != 0) {
                    while (length < i10) {
                        length = C2507k.m4006a(length, 3, 2, 1, 10);
                    }
                    c16841p7.f54685b = Arrays.copyOf(c16841p7.f54685b, length);
                } else {
                    c16841p7.f54685b = new Object[Math.max(i10, 10)];
                }
            }
        }
        int size2 = list.size();
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            Object obj = arrayList.get(i11);
            if (obj == null) {
                int size4 = list.size() - size2;
                StringBuilder sb2 = new StringBuilder(String.valueOf(size4).length() + 26);
                sb2.append("Element at index ");
                sb2.append(size4);
                sb2.append(" is null.");
                String string = sb2.toString();
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size2) {
                        throw new NullPointerException(string);
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16778i7
    /* JADX INFO: renamed from: c */
    public final C16858r6 mo20571c() {
        try {
            AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) this;
            int iMo20417a = abstractC16578K6.mo20417a();
            C16858r6 c16858r6 = AbstractC16867s6.f54726b;
            byte[] bArr = new byte[iMo20417a];
            Logger logger = AbstractC16894v6.f54788d;
            C16876t6 c16876t6 = new C16876t6(bArr, iMo20417a);
            abstractC16578K6.m20422h(c16876t6);
            if (iMo20417a - c16876t6.f54763h == 0) {
                return new C16858r6(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(C1365k.m2299c(new StringBuilder(name.length() + 72), "Serializing ", name, " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public int mo20419d(InterfaceC16859r7 interfaceC16859r7) {
        throw null;
    }
}
