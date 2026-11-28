package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.H5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16553H5 {

    /* JADX INFO: renamed from: a */
    public final Throwable f54356a;

    static {
        new C16553H5(new a("Failure occurred while trying to finish a future."));
    }

    public C16553H5(Throwable th2) {
        th2.getClass();
        this.f54356a = th2;
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.cast.H5$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Throwable {
        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }
}
