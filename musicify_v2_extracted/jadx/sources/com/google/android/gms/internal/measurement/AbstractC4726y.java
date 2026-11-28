package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4726y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f53929a = new ArrayList();

    public abstract InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList);

    public final void b(String str) {
        if (!this.f53929a.contains(C4735z1.b(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException(A.b.e("Command not implemented: ", str));
    }
}
