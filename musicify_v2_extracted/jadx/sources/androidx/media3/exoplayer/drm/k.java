package androidx.media3.exoplayer.drm;

import J3.G;
import J3.R0;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f31946a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final G f31947r = new G(4);

        void release();
    }

    int a(p509z3.r rVar);

    f b(j.a aVar, p509z3.r rVar);

    default b c(j.a aVar, p509z3.r rVar) {
        return b.f31947r;
    }

    void d(Looper looper, R0 r10);

    default void prepare() {
    }

    default void release() {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements k {
        @Override // androidx.media3.exoplayer.drm.k
        public final int a(p509z3.r rVar) {
            return rVar.f86919s != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.k
        public final f b(j.a aVar, p509z3.r rVar) {
            if (rVar.f86919s == null) {
                return null;
            }
            return new o(new f.a(6001, new z()));
        }

        @Override // androidx.media3.exoplayer.drm.k
        public final void d(Looper looper, R0 r10) {
        }
    }
}
