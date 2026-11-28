package androidx.media3.exoplayer.drm;

import android.os.Looper;
import p195J3.C2456G;
import p195J3.C2478R0;
import p987z3.C25739r;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9212k {

    /* JADX INFO: renamed from: a */
    public static final a f32422a = new a();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: r */
        public static final C2456G f32423r = new C2456G(4);

        void release();
    }

    /* JADX INFO: renamed from: a */
    int mo12974a(C25739r c25739r);

    /* JADX INFO: renamed from: b */
    InterfaceC9207f mo12975b(InterfaceC9211j.a aVar, C25739r c25739r);

    /* JADX INFO: renamed from: c */
    default b mo12976c(InterfaceC9211j.a aVar, C25739r c25739r) {
        return b.f32423r;
    }

    /* JADX INFO: renamed from: d */
    void mo12977d(Looper looper, C2478R0 c2478r0);

    default void prepare() {
    }

    default void release() {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC9212k {
        @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
        /* JADX INFO: renamed from: a */
        public final int mo12974a(C25739r c25739r) {
            return c25739r.f88851s != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
        /* JADX INFO: renamed from: b */
        public final InterfaceC9207f mo12975b(InterfaceC9211j.a aVar, C25739r c25739r) {
            if (c25739r.f88851s == null) {
                return null;
            }
            return new C9216o(new InterfaceC9207f.a(6001, new C9227z()));
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
        /* JADX INFO: renamed from: d */
        public final void mo12977d(Looper looper, C2478R0 c2478r0) {
        }
    }
}
