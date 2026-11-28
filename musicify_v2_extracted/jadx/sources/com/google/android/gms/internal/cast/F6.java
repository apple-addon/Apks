package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F6 implements h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F6 f52906a = new F6();

    @Override // com.google.android.gms.internal.cast.h7
    public final boolean b(Class cls) {
        return K6.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final g7 c(Class cls) {
        if (!K6.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (g7) K6.i(cls.asSubclass(K6.class)).l(3, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
