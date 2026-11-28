package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4702u3 implements R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4702u3 f53892a = new C4702u3();

    @Override // com.google.android.gms.internal.measurement.R3
    public final boolean b(Class<?> cls) {
        return AbstractC4695t3.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public final S3 c(Class<?> cls) {
        if (!AbstractC4695t3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (S3) AbstractC4695t3.k(cls.asSubclass(AbstractC4695t3.class)).l(3);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
