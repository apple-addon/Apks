package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z5 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ji.d f53673c;

    public Z5(Ji.d dVar) {
        super("internal.logger");
        this.f53673c = dVar;
        this.f53815b.put("log", new b6(this, false, true));
        this.f53815b.put("silent", new O5("silent"));
        ((AbstractC4643m) this.f53815b.get("silent")).s("log", new b6(this, true, true));
        this.f53815b.put("unmonitored", new C4573c("unmonitored", 1));
        ((AbstractC4643m) this.f53815b.get("unmonitored")).s("log", new b6(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        return InterfaceC4671q.f53848v;
    }
}
