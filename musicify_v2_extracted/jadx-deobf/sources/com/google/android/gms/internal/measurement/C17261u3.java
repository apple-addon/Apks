package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17261u3 implements InterfaceC17052R3 {

    /* JADX INFO: renamed from: a */
    public static final C17261u3 f55337a = new C17261u3();

    @Override // com.google.android.gms.internal.measurement.InterfaceC17052R3
    /* JADX INFO: renamed from: b */
    public final boolean mo5185b(Class<?> cls) {
        return AbstractC17254t3.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17052R3
    /* JADX INFO: renamed from: c */
    public final InterfaceC17059S3 mo5186c(Class<?> cls) {
        if (!AbstractC17254t3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC17059S3) AbstractC17254t3.m21716k(cls.asSubclass(AbstractC17254t3.class)).mo20794l(3);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
