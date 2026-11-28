package R3;

import C3.InterfaceC0997o;
import C3.d0;
import J4.U2;
import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface z {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1871v.b f16843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0185a> f16844c;

        /* JADX INFO: renamed from: R3.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0185a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f16845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f16846b;
        }

        public a(CopyOnWriteArrayList<C0185a> copyOnWriteArrayList, int i10, InterfaceC1871v.b bVar) {
            this.f16844c = copyOnWriteArrayList;
            this.f16842a = i10;
            this.f16843b = bVar;
        }

        public final void a(InterfaceC0997o<z> interfaceC0997o) {
            for (C0185a c0185a : this.f16844c) {
                d0.S(c0185a.f16845a, new U2(interfaceC0997o, 1, c0185a.f16846b));
            }
        }

        public final void b(C1867q c1867q, int i10, int i11, p509z3.r rVar, int i12, Object obj, long j10, long j11) {
            a(new Od.l(this, c1867q, new C1869t(i10, i11, rVar, i12, obj, d0.e0(j10), d0.e0(j11))));
        }

        public final void c(C1867q c1867q, int i10, int i11, p509z3.r rVar, int i12, Object obj, long j10, long j11) {
            a(new Od.k(this, c1867q, new C1869t(i10, i11, rVar, i12, obj, d0.e0(j10), d0.e0(j11)), 1));
        }

        public final void d(C1867q c1867q, int i10, int i11, p509z3.r rVar, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            a(new x(this, c1867q, new C1869t(i10, i11, rVar, i12, obj, d0.e0(j10), d0.e0(j11)), iOException, z10));
        }

        public final void e(C1867q c1867q, int i10, int i11, p509z3.r rVar, int i12, Object obj, long j10, long j11, int i13) {
            a(new w(this, c1867q, new C1869t(i10, i11, rVar, i12, obj, d0.e0(j10), d0.e0(j11)), i13));
        }
    }

    default void j(int i10, InterfaceC1871v.b bVar, C1869t c1869t) {
    }

    default void l(int i10, InterfaceC1871v.b bVar, C1869t c1869t) {
    }

    default void i(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t) {
    }

    default void m(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t) {
    }

    default void y(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, int i11) {
    }

    default void u(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, IOException iOException, boolean z10) {
    }
}
