package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16939B1 implements InterfaceC17282x3 {

    /* JADX INFO: renamed from: a */
    public static final C16939B1 f54829a = new C16939B1();

    @Override // com.google.android.gms.internal.measurement.InterfaceC17282x3
    /* JADX INFO: renamed from: l */
    public final boolean mo20738l(int i10) {
        C17231q1.d dVar;
        if (i10 == 0) {
            dVar = C17231q1.d.CONSENT_STATUS_UNSPECIFIED;
        } else if (i10 != 1) {
            dVar = i10 != 2 ? null : C17231q1.d.DENIED;
        } else {
            dVar = C17231q1.d.GRANTED;
        }
        return dVar != null;
    }
}
