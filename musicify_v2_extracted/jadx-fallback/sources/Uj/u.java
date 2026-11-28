package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class u<T> extends Nj.AbstractC1687a<T> implements p150gi.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.coroutines.Continuation<T> f22960d;

    public u(kotlin.coroutines.Continuation r2, p108ei.e r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r3, r0)
            r1.f22960d = r2
            return
    }

    public void C0() {
            r0 = this;
            return
    }

    @Override // Nj.C1733x0
    public void K(java.lang.Object r1) {
            r0 = this;
            kotlin.coroutines.Continuation<T> r0 = r0.f22960d
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            java.lang.Object r1 = Eg.b.f(r1)
            Uj.C2509h.a(r1, r0)
            return
    }

    @Override // Nj.C1733x0
    public void M(java.lang.Object r1) {
            r0 = this;
            kotlin.coroutines.Continuation<T> r0 = r0.f22960d
            java.lang.Object r1 = Eg.b.f(r1)
            r0.resumeWith(r1)
            return
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
            r1 = this;
            kotlin.coroutines.Continuation<T> r1 = r1.f22960d
            boolean r0 = r1 instanceof p150gi.d
            if (r0 == 0) goto L9
            gi.d r1 = (p150gi.d) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // Nj.C1733x0
    public final boolean l0() {
            r0 = this;
            r0 = 1
            return r0
    }
}
