package Z3;

import java.io.IOException;
import java.util.Arrays;
import p509z3.InterfaceC7050m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface M {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f27996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f27998d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f27995a = i10;
            this.f27996b = bArr;
            this.f27997c = i11;
            this.f27998d = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f27995a == aVar.f27995a && this.f27997c == aVar.f27997c && this.f27998d == aVar.f27998d && Arrays.equals(this.f27996b, aVar.f27996b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((((Arrays.hashCode(this.f27996b) + (this.f27995a * 31)) * 31) + this.f27997c) * 31) + this.f27998d;
        }
    }

    default int a(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
        return c(interfaceC7050m, i10, z10);
    }

    default void b(int i10, C3.K k10) {
        d(k10, i10, 0);
    }

    int c(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException;

    void d(C3.K k10, int i10, int i11);

    void e(long j10, int i10, int i11, int i12, a aVar);

    void f(p509z3.r rVar);

    default void g(long j10) {
    }
}
