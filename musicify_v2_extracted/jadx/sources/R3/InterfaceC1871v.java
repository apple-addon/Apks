package R3;

import J3.R0;
import android.os.Handler;
import java.io.IOException;
import p509z3.C7059w;

/* JADX INFO: renamed from: R3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1871v {

    /* JADX INFO: renamed from: R3.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f16825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f16828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f16829e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public final b a(Object obj) {
            if (this.f16825a.equals(obj)) {
                return this;
            }
            return new b(obj, this.f16826b, this.f16827c, this.f16828d, this.f16829e);
        }

        public final boolean b() {
            return this.f16826b != -1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f16825a.equals(bVar.f16825a) && this.f16826b == bVar.f16826b && this.f16827c == bVar.f16827c && this.f16828d == bVar.f16828d && this.f16829e == bVar.f16829e;
        }

        public final int hashCode() {
            return ((((((((this.f16825a.hashCode() + 527) * 31) + this.f16826b) * 31) + this.f16827c) * 31) + ((int) this.f16828d)) * 31) + this.f16829e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10, int i12) {
            this.f16825a = obj;
            this.f16826b = i10;
            this.f16827c = i11;
            this.f16828d = j10;
            this.f16829e = i12;
        }
    }

    /* JADX INFO: renamed from: R3.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(AbstractC1851a abstractC1851a, p509z3.M m10);
    }

    void a(c cVar);

    C7059w b();

    void c(c cVar, F3.C c10, R0 r10);

    void d(c cVar);

    void e(Handler handler, androidx.media3.exoplayer.drm.j jVar);

    void f(androidx.media3.exoplayer.drm.j jVar);

    default boolean g(C7059w c7059w) {
        return false;
    }

    InterfaceC1870u h(b bVar, V3.b bVar2, long j10);

    void j(InterfaceC1870u interfaceC1870u);

    default boolean k() {
        return true;
    }

    default p509z3.M l() {
        return null;
    }

    void m(c cVar);

    void maybeThrowSourceInfoRefreshError() throws IOException;

    void n(z zVar);

    void o(Handler handler, z zVar);

    /* JADX INFO: renamed from: R3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        InterfaceC1871v b(C7059w c7059w);

        default void d() {
        }

        default void a(p450w4.e eVar) {
        }

        @Deprecated
        default void c(boolean z10) {
        }

        default void e(int i10) {
        }
    }

    default void i(C7059w c7059w) {
    }
}
