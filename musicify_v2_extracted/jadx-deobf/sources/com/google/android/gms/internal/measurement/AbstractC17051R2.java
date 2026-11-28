package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC17045Q2;
import com.google.android.gms.internal.measurement.AbstractC17051R2;
import java.util.List;
import p195J3.C2519q;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17051R2<MessageType extends AbstractC17045Q2<MessageType, BuilderType>, BuilderType extends AbstractC17051R2<MessageType, BuilderType>> implements InterfaceC17080V3, Cloneable {
    /* JADX INFO: renamed from: g */
    public static void m21264g(int i10, List list) {
        String strM4021d = C2519q.m4021d(list.size() - i10, "Element at index ", " is null.");
        for (int size = list.size() - 1; size >= i10; size--) {
            list.remove(size);
        }
        throw new NullPointerException(strM4021d);
    }
}
