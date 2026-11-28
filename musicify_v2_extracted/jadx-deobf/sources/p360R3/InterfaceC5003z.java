package p360R3;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p047C3.C0519d0;
import p047C3.InterfaceC0540o;
import p196J4.RunnableC2641U2;
import p307Od.C4480k;
import p307Od.C4481l;
import p987z3.C25739r;

/* JADX INFO: renamed from: R3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5003z {

    /* JADX INFO: renamed from: R3.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f17055a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4999v.b f17056b;

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList<C26014a> f17057c;

        /* JADX INFO: renamed from: R3.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26014a {

            /* JADX INFO: renamed from: a */
            public Handler f17058a;

            /* JADX INFO: renamed from: b */
            public Object f17059b;
        }

        public a(CopyOnWriteArrayList<C26014a> copyOnWriteArrayList, int i10, InterfaceC4999v.b bVar) {
            this.f17057c = copyOnWriteArrayList;
            this.f17055a = i10;
            this.f17056b = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m7294a(InterfaceC0540o<InterfaceC5003z> interfaceC0540o) {
            for (C26014a c26014a : this.f17057c) {
                C0519d0.m974S(c26014a.f17058a, new RunnableC2641U2(interfaceC0540o, 1, c26014a.f17059b));
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m7295b(C4994q c4994q, int i10, int i11, C25739r c25739r, int i12, Object obj, long j10, long j11) {
            m7294a(new C4481l(this, c4994q, new C4997t(i10, i11, c25739r, i12, obj, C0519d0.m991e0(j10), C0519d0.m991e0(j11))));
        }

        /* JADX INFO: renamed from: c */
        public final void m7296c(C4994q c4994q, int i10, int i11, C25739r c25739r, int i12, Object obj, long j10, long j11) {
            m7294a(new C4480k(this, c4994q, new C4997t(i10, i11, c25739r, i12, obj, C0519d0.m991e0(j10), C0519d0.m991e0(j11)), 1));
        }

        /* JADX INFO: renamed from: d */
        public final void m7297d(C4994q c4994q, int i10, int i11, C25739r c25739r, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            m7294a(new C5001x(this, c4994q, new C4997t(i10, i11, c25739r, i12, obj, C0519d0.m991e0(j10), C0519d0.m991e0(j11)), iOException, z10));
        }

        /* JADX INFO: renamed from: e */
        public final void m7298e(C4994q c4994q, int i10, int i11, C25739r c25739r, int i12, Object obj, long j10, long j11, int i13) {
            m7294a(new C5000w(this, c4994q, new C4997t(i10, i11, c25739r, i12, obj, C0519d0.m991e0(j10), C0519d0.m991e0(j11)), i13));
        }
    }

    /* JADX INFO: renamed from: j */
    default void mo3900j(int i10, InterfaceC4999v.b bVar, C4997t c4997t) {
    }

    /* JADX INFO: renamed from: l */
    default void mo3902l(int i10, InterfaceC4999v.b bVar, C4997t c4997t) {
    }

    /* JADX INFO: renamed from: i */
    default void mo3899i(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t) {
    }

    /* JADX INFO: renamed from: m */
    default void mo3903m(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t) {
    }

    /* JADX INFO: renamed from: y */
    default void mo3915y(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, int i11) {
    }

    /* JADX INFO: renamed from: u */
    default void mo3911u(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, IOException iOException, boolean z10) {
    }
}
