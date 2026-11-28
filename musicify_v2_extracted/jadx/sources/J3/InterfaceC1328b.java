package J3;

import I3.C1284e;
import R3.C1869t;
import R3.InterfaceC1871v;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Objects;
import p509z3.C7054q;

/* JADX INFO: renamed from: J3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1328b {

    /* JADX INFO: renamed from: J3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f7949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.M f7950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC1871v.b f7952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f7953e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p509z3.M f7954f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f7955g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final InterfaceC1871v.b f7956h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f7957i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7958j;

        public a(long j10, p509z3.M m10, int i10, InterfaceC1871v.b bVar, long j11, p509z3.M m11, int i11, InterfaceC1871v.b bVar2, long j12, long j13) {
            this.f7949a = j10;
            this.f7950b = m10;
            this.f7951c = i10;
            this.f7952d = bVar;
            this.f7953e = j11;
            this.f7954f = m11;
            this.f7955g = i11;
            this.f7956h = bVar2;
            this.f7957i = j12;
            this.f7958j = j13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f7949a == aVar.f7949a && this.f7951c == aVar.f7951c && this.f7953e == aVar.f7953e && this.f7955g == aVar.f7955g && this.f7957i == aVar.f7957i && this.f7958j == aVar.f7958j && Objects.equals(this.f7950b, aVar.f7950b) && Objects.equals(this.f7952d, aVar.f7952d) && Objects.equals(this.f7954f, aVar.f7954f) && Objects.equals(this.f7956h, aVar.f7956h)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f7949a), this.f7950b, Integer.valueOf(this.f7951c), this.f7952d, Long.valueOf(this.f7953e), this.f7954f, Integer.valueOf(this.f7955g), this.f7956h, Long.valueOf(this.f7957i), Long.valueOf(this.f7958j));
        }
    }

    /* JADX INFO: renamed from: J3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0071b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C7054q f7959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<a> f7960b;

        public C0071b(C7054q c7054q, SparseArray<a> sparseArray) {
            this.f7959a = c7054q;
            SparseBooleanArray sparseBooleanArray = c7054q.f86832a;
            SparseArray<a> sparseArray2 = new SparseArray<>(sparseBooleanArray.size());
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                int iB = c7054q.b(i10);
                a aVar = sparseArray.get(iB);
                aVar.getClass();
                sparseArray2.append(iB, aVar);
            }
            this.f7960b = sparseArray2;
        }

        public final boolean a(int i10) {
            return this.f7959a.f86832a.get(i10);
        }
    }

    default void a(C1284e c1284e) {
    }

    default void d(C1869t c1869t) {
    }

    default void onPlayerError(p509z3.D d10) {
    }

    default void onPositionDiscontinuity(int i10) {
    }

    default void onVideoSizeChanged(p509z3.W w) {
    }

    default void b(a aVar, C1869t c1869t) {
    }

    default void e(androidx.media3.exoplayer.c cVar, C0071b c0071b) {
    }

    default void c(a aVar, int i10, long j10) {
    }
}
