package com.google.android.gms.internal.measurement;

import J3.C1358q;
import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class R2<MessageType extends Q2<MessageType, BuilderType>, BuilderType extends R2<MessageType, BuilderType>> implements V3, Cloneable {
    public static void g(int i10, List list) {
        String strD = C1358q.d(list.size() - i10, "Element at index ", " is null.");
        for (int size = list.size() - 1; size >= i10; size--) {
            list.remove(size);
        }
        throw new NullPointerException(strD);
    }
}
