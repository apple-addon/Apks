package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14907b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14906a = r2
            r0.f14907b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f14906a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f14907b
            com.google.android.gms.internal.cast.d0 r3 = (com.google.android.gms.internal.cast.C4377d0) r3
            int r0 = r3.f53105e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            ge.b r1 = com.google.android.gms.internal.cast.C4377d0.f53100j
            java.lang.String r2 = "transfer with type = %d has timed out"
            r1.c(r2, r0)
            r0 = 101(0x65, float:1.42E-43)
            r3.c(r0)
            return
        L20:
            java.lang.Object r3 = r3.f14907b
            androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
            Oa.o.g(r3)
            int r0 = Oa.o.f14912a
            int r0 = r0 + 1
            Oa.o.f14912a = r0
            Oa.o.e(r3)
            return
    }
}
