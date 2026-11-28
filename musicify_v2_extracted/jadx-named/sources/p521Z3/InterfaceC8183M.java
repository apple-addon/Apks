package p521Z3;

import java.io.IOException;
import java.util.Arrays;
import p047C3.C0497K;
import p987z3.C25739r;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: Z3.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8183M {

    /* JADX INFO: renamed from: Z3.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f28391a;

        /* JADX INFO: renamed from: b */
        public final byte[] f28392b;

        /* JADX INFO: renamed from: c */
        public final int f28393c;

        /* JADX INFO: renamed from: d */
        public final int f28394d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f28391a = i10;
            this.f28392b = bArr;
            this.f28393c = i11;
            this.f28394d = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f28391a == aVar.f28391a && this.f28393c == aVar.f28393c && this.f28394d == aVar.f28394d && Arrays.equals(this.f28392b, aVar.f28392b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((((Arrays.hashCode(this.f28392b) + (this.f28391a * 31)) * 31) + this.f28393c) * 31) + this.f28394d;
        }
    }

    /* JADX INFO: renamed from: a */
    default int mo7218a(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
        return mo5382c(interfaceC25734m, i10, z10);
    }

    /* JADX INFO: renamed from: b */
    default void mo7219b(int i10, C0497K c0497k) {
        mo5383d(c0497k, i10, 0);
    }

    /* JADX INFO: renamed from: c */
    int mo5382c(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: d */
    void mo5383d(C0497K c0497k, int i10, int i11);

    /* JADX INFO: renamed from: e */
    void mo5384e(long j10, int i10, int i11, int i12, a aVar);

    /* JADX INFO: renamed from: f */
    void mo5385f(C25739r c25739r);

    /* JADX INFO: renamed from: g */
    default void mo10697g(long j10) {
    }
}
