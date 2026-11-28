package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f52920a;

    static {
        new H5(new a("Failure occurred while trying to finish a future."));
    }

    public H5(Throwable th2) {
        th2.getClass();
        this.f52920a = th2;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Throwable {
        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }
}
