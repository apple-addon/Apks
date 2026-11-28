package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17127c extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f55140c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17127c(String str, int i10) {
        super(str);
        this.f55140c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List list) {
        switch (this.f55140c) {
            case 0:
                return new C17180j(Double.valueOf(0.0d));
            default:
                return this;
        }
    }
}
