package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4653n2 extends android.database.ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4632k2 f53827a;

    public C4653n2(com.google.android.gms.internal.measurement.C4632k2 r1) {
            r0 = this;
            r0.f53827a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.k2 r0 = r0.f53827a
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f53794a
            r1 = 1
            r0.set(r1)
            return
    }
}
