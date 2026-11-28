package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4653n2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4632k2 f53827a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4653n2(C4632k2 c4632k2) {
        super(null);
        this.f53827a = c4632k2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f53827a.f53794a.set(true);
    }
}
