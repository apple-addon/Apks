package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B1 implements InterfaceC4723x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B1 f53388a = new B1();

    @Override // com.google.android.gms.internal.measurement.InterfaceC4723x3
    public final boolean l(int i10) {
        C4673q1.d dVar;
        if (i10 == 0) {
            dVar = C4673q1.d.CONSENT_STATUS_UNSPECIFIED;
        } else if (i10 != 1) {
            dVar = i10 != 2 ? null : C4673q1.d.DENIED;
        } else {
            dVar = C4673q1.d.GRANTED;
        }
        return dVar != null;
    }
}
