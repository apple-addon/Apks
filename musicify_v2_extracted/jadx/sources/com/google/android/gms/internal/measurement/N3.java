package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N3 implements R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public R3[] f53561a;

    @Override // com.google.android.gms.internal.measurement.R3
    public final boolean b(Class<?> cls) {
        for (R3 r10 : this.f53561a) {
            if (r10.b(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public final S3 c(Class<?> cls) {
        for (R3 r10 : this.f53561a) {
            if (r10.b(cls)) {
                return r10.c(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
