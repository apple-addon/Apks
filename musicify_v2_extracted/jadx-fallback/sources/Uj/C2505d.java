package Uj;

/* JADX INFO: renamed from: Uj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2505d implements Nj.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f22923a;

    public C2505d(p108ei.e r1) {
            r0 = this;
            r0.<init>()
            r0.f22923a = r1
            return
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            ei.e r0 = r0.f22923a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CoroutineScope(coroutineContext="
            r0.<init>(r1)
            ei.e r2 = r2.f22923a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
