package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17382V {

    /* JADX INFO: renamed from: b */
    public static final C17382V f55487b = new C17382V(new a("Failure occurred while trying to finish a future."));

    /* JADX INFO: renamed from: a */
    public final Throwable f55488a;

    public C17382V(Throwable th2) {
        th2.getClass();
        this.f55488a = th2;
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Throwable {
        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }
}
