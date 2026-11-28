package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Throwable f52920a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.Throwable {
        @Override // java.lang.Throwable
        public final java.lang.Throwable fillInStackTrace() {
                r0 = this;
                return r0
        }
    }

    static {
            com.google.android.gms.internal.cast.H5 r0 = new com.google.android.gms.internal.cast.H5
            com.google.android.gms.internal.cast.H5$a r1 = new com.google.android.gms.internal.cast.H5$a
            java.lang.String r2 = "Failure occurred while trying to finish a future."
            r1.<init>(r2)
            r0.<init>(r1)
            return
    }

    public H5(java.lang.Throwable r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f52920a = r1
            return
    }
}
