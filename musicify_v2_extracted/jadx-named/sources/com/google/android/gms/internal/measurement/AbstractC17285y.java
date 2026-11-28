package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import p000A.C0001b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17285y {

    /* JADX INFO: renamed from: a */
    public final ArrayList f55374a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList);

    /* JADX INFO: renamed from: b */
    public final void m21749b(String str) {
        if (!this.f55374a.contains(C17294z1.m21756b(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException(C0001b.m5e("Command not implemented: ", str));
    }
}
