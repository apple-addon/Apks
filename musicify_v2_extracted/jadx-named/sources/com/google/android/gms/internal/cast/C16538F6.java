package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.F6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16538F6 implements InterfaceC16769h7 {

    /* JADX INFO: renamed from: a */
    public static final C16538F6 f54342a = new C16538F6();

    @Override // com.google.android.gms.internal.cast.InterfaceC16769h7
    /* JADX INFO: renamed from: b */
    public final boolean mo20385b(Class cls) {
        return AbstractC16578K6.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16769h7
    /* JADX INFO: renamed from: c */
    public final InterfaceC16760g7 mo20386c(Class cls) {
        if (!AbstractC16578K6.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC16760g7) AbstractC16578K6.m20414i(cls.asSubclass(AbstractC16578K6.class)).mo20368l(3, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
