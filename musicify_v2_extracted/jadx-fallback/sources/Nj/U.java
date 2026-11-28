package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends java.lang.Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Throwable f13588a;

    public U(java.lang.Throwable r3, Nj.C r4, p108ei.e r5) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Coroutine dispatcher "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " threw an exception, context = "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
            r2.<init>(r4, r3)
            r2.f13588a = r3
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable getCause() {
            r0 = this;
            java.lang.Throwable r0 = r0.f13588a
            return r0
    }
}
