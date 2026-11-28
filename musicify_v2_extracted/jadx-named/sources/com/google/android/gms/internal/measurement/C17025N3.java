package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17025N3 implements InterfaceC17052R3 {

    /* JADX INFO: renamed from: a */
    public InterfaceC17052R3[] f55004a;

    @Override // com.google.android.gms.internal.measurement.InterfaceC17052R3
    /* JADX INFO: renamed from: b */
    public final boolean mo5185b(Class<?> cls) {
        for (InterfaceC17052R3 interfaceC17052R3 : this.f55004a) {
            if (interfaceC17052R3.mo5185b(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17052R3
    /* JADX INFO: renamed from: c */
    public final InterfaceC17059S3 mo5186c(Class<?> cls) {
        for (InterfaceC17052R3 interfaceC17052R3 : this.f55004a) {
            if (interfaceC17052R3.mo5185b(cls)) {
                return interfaceC17052R3.mo5186c(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
