package Qj;

/* JADX INFO: renamed from: Qj.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1839n<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16140a;

    public C1839n(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f16140a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = r0.f16140a
            r0.add(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
