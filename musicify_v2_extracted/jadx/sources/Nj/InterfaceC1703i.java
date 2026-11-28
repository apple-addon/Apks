package Nj;

import kotlin.Unit;

/* JADX INFO: renamed from: Nj.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1703i extends E0 {

    /* JADX INFO: renamed from: Nj.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1703i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p308oi.l<Throwable, Unit> f13633a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.l<? super Throwable, Unit> lVar) {
            this.f13633a = lVar;
        }

        @Override // Nj.InterfaceC1703i
        public final void a(Throwable th2) {
            this.f13633a.invoke(th2);
        }

        public final String toString() {
            return "CancelHandler.UserSupplied[" + this.f13633a.getClass().getSimpleName() + '@' + K.e(this) + ']';
        }
    }

    void a(Throwable th2);
}
