package Nj;

/* JADX INFO: renamed from: Nj.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1703i extends Nj.E0 {

    /* JADX INFO: renamed from: Nj.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Nj.InterfaceC1703i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p308oi.l<java.lang.Throwable, kotlin.Unit> f13633a;

        public a(p308oi.l<? super java.lang.Throwable, kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f13633a = r1
                return
        }

        @Override // Nj.InterfaceC1703i
        public final void a(java.lang.Throwable r1) {
                r0 = this;
                oi.l<java.lang.Throwable, kotlin.Unit> r0 = r0.f13633a
                r0.invoke(r1)
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CancelHandler.UserSupplied["
                r0.<init>(r1)
                oi.l<java.lang.Throwable, kotlin.Unit> r1 = r2.f13633a
                java.lang.Class r1 = r1.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                r1 = 64
                r0.append(r1)
                java.lang.String r2 = Nj.K.e(r2)
                r0.append(r2)
                r2 = 93
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    void a(java.lang.Throwable r1);
}
