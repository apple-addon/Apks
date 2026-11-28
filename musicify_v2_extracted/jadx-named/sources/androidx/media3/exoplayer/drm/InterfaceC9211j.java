package androidx.media3.exoplayer.drm;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p047C3.C0519d0;
import p060Cg.RunnableC0641d;
import p360R3.InterfaceC4999v;
import p481X3.RunnableC7625B;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9211j {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f32417a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4999v.b f32418b;

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList<C26099a> f32419c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26099a {

            /* JADX INFO: renamed from: a */
            public Handler f32420a;

            /* JADX INFO: renamed from: b */
            public InterfaceC9211j f32421b;
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: a */
        public final void m12988a(final C9223v c9223v) {
            for (C26099a c26099a : this.f32419c) {
                final InterfaceC9211j interfaceC9211j = c26099a.f32421b;
                C0519d0.m974S(c26099a.f32420a, new Runnable() { // from class: androidx.media3.exoplayer.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC9211j.a aVar = this.f32411a;
                        int i10 = aVar.f32417a;
                        InterfaceC9211j interfaceC9211j2 = interfaceC9211j;
                        InterfaceC4999v.b bVar = aVar.f32418b;
                        interfaceC9211j2.onDrmKeysLoaded(i10, bVar);
                        interfaceC9211j2.onDrmKeysLoaded(i10, bVar, c9223v);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m12989b() {
            for (C26099a c26099a : this.f32419c) {
                C0519d0.m974S(c26099a.f32420a, new RunnableC0641d(this, 3, c26099a.f32421b));
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m12990c(final int i10) {
            for (C26099a c26099a : this.f32419c) {
                final InterfaceC9211j interfaceC9211j = c26099a.f32421b;
                C0519d0.m974S(c26099a.f32420a, new Runnable() { // from class: androidx.media3.exoplayer.drm.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC9211j.a aVar = this.f32414a;
                        int i11 = aVar.f32417a;
                        interfaceC9211j.onDrmSessionAcquired(i11, aVar.f32418b, i10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m12991d(final Exception exc) {
            for (C26099a c26099a : this.f32419c) {
                final InterfaceC9211j interfaceC9211j = c26099a.f32421b;
                C0519d0.m974S(c26099a.f32420a, new Runnable() { // from class: androidx.media3.exoplayer.drm.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC9211j.a aVar = this.f32408a;
                        int i10 = aVar.f32417a;
                        interfaceC9211j.onDrmSessionManagerError(i10, aVar.f32418b, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m12992e() {
            for (C26099a c26099a : this.f32419c) {
                C0519d0.m974S(c26099a.f32420a, new RunnableC7625B(this, 1, c26099a.f32421b));
            }
        }

        public a(CopyOnWriteArrayList<C26099a> copyOnWriteArrayList, int i10, InterfaceC4999v.b bVar) {
            this.f32419c = copyOnWriteArrayList;
            this.f32417a = i10;
            this.f32418b = bVar;
        }
    }

    @Deprecated
    default void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar) {
    }

    default void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar, C9223v c9223v) {
    }

    default void onDrmKeysRestored(int i10, InterfaceC4999v.b bVar) {
    }

    default void onDrmSessionReleased(int i10, InterfaceC4999v.b bVar) {
    }

    default void onDrmSessionAcquired(int i10, InterfaceC4999v.b bVar, int i11) {
    }

    default void onDrmSessionManagerError(int i10, InterfaceC4999v.b bVar, Exception exc) {
    }
}
