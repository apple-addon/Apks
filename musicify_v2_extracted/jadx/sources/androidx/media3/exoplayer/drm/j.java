package androidx.media3.exoplayer.drm;

import C3.d0;
import R3.InterfaceC1871v;
import X3.B;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1871v.b f31942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0376a> f31943c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0376a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f31944a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public j f31945b;
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public final void a(final v vVar) {
            for (C0376a c0376a : this.f31943c) {
                final j jVar = c0376a.f31945b;
                d0.S(c0376a.f31944a, new Runnable() { // from class: androidx.media3.exoplayer.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a aVar = this.f31935a;
                        int i10 = aVar.f31941a;
                        j jVar2 = jVar;
                        InterfaceC1871v.b bVar = aVar.f31942b;
                        jVar2.onDrmKeysLoaded(i10, bVar);
                        jVar2.onDrmKeysLoaded(i10, bVar, vVar);
                    }
                });
            }
        }

        public final void b() {
            for (C0376a c0376a : this.f31943c) {
                d0.S(c0376a.f31944a, new Cg.d(this, 3, c0376a.f31945b));
            }
        }

        public final void c(final int i10) {
            for (C0376a c0376a : this.f31943c) {
                final j jVar = c0376a.f31945b;
                d0.S(c0376a.f31944a, new Runnable() { // from class: androidx.media3.exoplayer.drm.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a aVar = this.f31938a;
                        int i11 = aVar.f31941a;
                        jVar.onDrmSessionAcquired(i11, aVar.f31942b, i10);
                    }
                });
            }
        }

        public final void d(final Exception exc) {
            for (C0376a c0376a : this.f31943c) {
                final j jVar = c0376a.f31945b;
                d0.S(c0376a.f31944a, new Runnable() { // from class: androidx.media3.exoplayer.drm.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a aVar = this.f31932a;
                        int i10 = aVar.f31941a;
                        jVar.onDrmSessionManagerError(i10, aVar.f31942b, exc);
                    }
                });
            }
        }

        public final void e() {
            for (C0376a c0376a : this.f31943c) {
                d0.S(c0376a.f31944a, new B(this, 1, c0376a.f31945b));
            }
        }

        public a(CopyOnWriteArrayList<C0376a> copyOnWriteArrayList, int i10, InterfaceC1871v.b bVar) {
            this.f31943c = copyOnWriteArrayList;
            this.f31941a = i10;
            this.f31942b = bVar;
        }
    }

    @Deprecated
    default void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar) {
    }

    default void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar, v vVar) {
    }

    default void onDrmKeysRestored(int i10, InterfaceC1871v.b bVar) {
    }

    default void onDrmSessionReleased(int i10, InterfaceC1871v.b bVar) {
    }

    default void onDrmSessionAcquired(int i10, InterfaceC1871v.b bVar, int i11) {
    }

    default void onDrmSessionManagerError(int i10, InterfaceC1871v.b bVar, Exception exc) {
    }
}
