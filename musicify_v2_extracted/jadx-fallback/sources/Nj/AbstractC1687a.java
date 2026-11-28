package Nj;

/* JADX INFO: renamed from: Nj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1687a<T> extends Nj.C1733x0 implements kotlin.coroutines.Continuation<T>, Nj.G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p108ei.e f13599c;

    public AbstractC1687a(p108ei.e r1, boolean r2) {
            r0 = this;
            r0.<init>(r2)
            Nj.r0$a r2 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r2 = r1.get(r2)
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            r0.j0(r2)
            ei.e r1 = r1.plus(r0)
            r0.f13599c = r1
            return
    }

    public void A0(T r1) {
            r0 = this;
            return
    }

    public final void B0(Nj.I r4, Nj.AbstractC1687a r5, p308oi.p r6) {
            r3 = this;
            r4.getClass()
            int[] r0 = Nj.I.a.f13567a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L6b
            r0 = 2
            if (r4 == r0) goto L58
            r1 = 3
            if (r4 == r1) goto L1e
            r3 = 4
            if (r4 != r3) goto L18
            goto L57
        L18:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1e:
            ei.e r4 = r3.f13599c     // Catch: java.lang.Throwable -> L42
            r1 = 0
            java.lang.Object r1 = Uj.C.c(r4, r1)     // Catch: java.lang.Throwable -> L42
            boolean r2 = r6 instanceof p150gi.a     // Catch: java.lang.Throwable -> L2e
            if (r2 != 0) goto L30
            java.lang.Object r5 = com.apple.android.music.library3.W.e(r6, r5, r3)     // Catch: java.lang.Throwable -> L2e
            goto L37
        L2e:
            r5 = move-exception
            goto L44
        L30:
            kotlin.jvm.internal.J.d(r0, r6)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r5 = r6.invoke(r5, r3)     // Catch: java.lang.Throwable -> L2e
        L37:
            Uj.C.a(r4, r1)     // Catch: java.lang.Throwable -> L42
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r5 == r4) goto L57
            r3.resumeWith(r5)
            return
        L42:
            r4 = move-exception
            goto L48
        L44:
            Uj.C.a(r4, r1)     // Catch: java.lang.Throwable -> L42
            throw r5     // Catch: java.lang.Throwable -> L42
        L48:
            boolean r5 = r4 instanceof Nj.U
            if (r5 == 0) goto L50
            Nj.U r4 = (Nj.U) r4
            java.lang.Throwable r4 = r4.f13588a
        L50:
            ai.q$a r4 = p020ai.r.a(r4)
            r3.resumeWith(r4)
        L57:
            return
        L58:
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r6, r4)
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.b(r5, r3, r6)
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r3.resumeWith(r4)
            return
        L6b:
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.b(r5, r3, r6)     // Catch: java.lang.Throwable -> L79
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)     // Catch: java.lang.Throwable -> L79
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L79
            Uj.C2509h.a(r5, r4)     // Catch: java.lang.Throwable -> L79
            return
        L79:
            r4 = move-exception
            boolean r5 = r4 instanceof Nj.U
            if (r5 == 0) goto L82
            Nj.U r4 = (Nj.U) r4
            java.lang.Throwable r4 = r4.f13588a
        L82:
            ai.q$a r5 = p020ai.r.a(r4)
            r3.resumeWith(r5)
            throw r4
    }

    @Override // Nj.C1733x0
    public final java.lang.String T() {
            r1 = this;
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r0 = " was cancelled"
            java.lang.String r1 = r1.concat(r0)
            return r1
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            ei.e r0 = r0.f13599c
            return r0
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            ei.e r0 = r0.f13599c
            return r0
    }

    @Override // Nj.C1733x0
    public final void i0(Nj.C1728v r1) {
            r0 = this;
            ei.e r0 = r0.f13599c
            Nj.E.a(r0, r1)
            return
    }

    @Override // Nj.C1733x0
    public final void r0(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Nj.C1726u
            if (r0 == 0) goto L17
            Nj.u r3 = (Nj.C1726u) r3
            java.lang.Throwable r0 = r3.f13662a
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Nj.C1726u.f13661b
            int r3 = r1.get(r3)
            r1 = 1
            if (r3 != r1) goto L12
            goto L13
        L12:
            r1 = 0
        L13:
            r2.z0(r0, r1)
            return
        L17:
            r2.A0(r3)
            return
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r0 = p020ai.q.a(r3)
            if (r0 != 0) goto L7
            goto Ld
        L7:
            Nj.u r3 = new Nj.u
            r1 = 0
            r3.<init>(r0, r1)
        Ld:
            java.lang.Object r3 = r2.n0(r3)
            Uj.y r0 = Nj.y0.f13680b
            if (r3 != r0) goto L16
            return
        L16:
            r2.M(r3)
            return
    }

    public void z0(java.lang.Throwable r1, boolean r2) {
            r0 = this;
            return
    }
}
