package Qj;

/* JADX INFO: renamed from: Qj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1835j implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16125a;

    public C1835j(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f16125a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = r0.f16125a
            java.lang.Object r0 = r1.emit(r0, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
