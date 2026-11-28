package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f684b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f683a = r2
            r0.f684b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f683a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f684b
            androidx.paging.e r1 = (androidx.paging.C2932e) r1
            Qj.o0 r1 = r1.f32711b
            r2 = 0
            r1.a(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L14:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f684b
            Ak.d r1 = (Ak.InterfaceC0950d) r1
            r1.cancel()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
