package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.a7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16706a7 implements InterfaceC16769h7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16769h7[] f54499a;

    public C16706a7(InterfaceC16769h7... interfaceC16769h7Arr) {
        this.f54499a = interfaceC16769h7Arr;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16769h7
    /* JADX INFO: renamed from: b */
    public final boolean mo20385b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f54499a[i10].mo20385b(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16769h7
    /* JADX INFO: renamed from: c */
    public final InterfaceC16760g7 mo20386c(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC16769h7 interfaceC16769h7 = this.f54499a[i10];
            if (interfaceC16769h7.mo20385b(cls)) {
                return interfaceC16769h7.mo20386c(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
