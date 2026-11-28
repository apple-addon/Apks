package Uj;

/* JADX INFO: renamed from: Uj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2505d implements Nj.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f22923a;

    public C2505d(p108ei.e eVar) {
        this.f22923a = eVar;
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
        return this.f22923a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f22923a + ')';
    }
}
