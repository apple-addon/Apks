package com.google.android.gms.internal.cast;

import J3.C1346k;
import com.google.android.gms.internal.cast.AbstractC4423i6;
import com.google.android.gms.internal.cast.AbstractC4431j6;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4431j6<MessageType extends AbstractC4431j6<MessageType, BuilderType>, BuilderType extends AbstractC4423i6<MessageType, BuilderType>> implements i7 {
    protected int zza = 0;

    public static void e(ArrayList arrayList, List list) {
        Charset charset = Q6.f52973a;
        int size = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof p7) {
            p7 p7Var = (p7) list;
            int i10 = ((p7) list).f53247c + size;
            int length = p7Var.f53246b.length;
            if (i10 > length) {
                if (length != 0) {
                    while (length < i10) {
                        length = C1346k.a(length, 3, 2, 1, 10);
                    }
                    p7Var.f53246b = Arrays.copyOf(p7Var.f53246b, length);
                } else {
                    p7Var.f53246b = new Object[Math.max(i10, 10)];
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

    @Override // com.google.android.gms.internal.cast.i7
    public final C4494r6 c() {
        try {
            K6 k10 = (K6) this;
            int iA = k10.a();
            C4494r6 c4494r6 = AbstractC4502s6.f53286b;
            byte[] bArr = new byte[iA];
            Logger logger = AbstractC4526v6.f53347d;
            C4510t6 c4510t6 = new C4510t6(bArr, iA);
            k10.h(c4510t6);
            if (iA - c4510t6.f53322h == 0) {
                return new C4494r6(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(F9.k.c(new StringBuilder(name.length() + 72), "Serializing ", name, " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    public int d(r7 r7Var) {
        throw null;
    }
}
