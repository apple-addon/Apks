package Qj;

/* JADX INFO: renamed from: Qj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1827d<T> extends Rj.g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p150gi.i f16086d;

    public C1827d(p308oi.p<? super Pj.t<? super T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, p108ei.e r2, int r3, Pj.a r4) {
            r0 = this;
            r0.<init>(r2, r3, r4)
            gi.i r1 = (p150gi.i) r1
            r0.f16086d = r1
            return
    }

    @Override // Rj.g
    public java.lang.Object f(Pj.t<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            gi.i r0 = r0.f16086d
            java.lang.Object r0 = r0.invoke(r1, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // Rj.g
    public Rj.g<T> g(p108ei.e r2, int r3, Pj.a r4) {
            r1 = this;
            Qj.d r0 = new Qj.d
            gi.i r1 = r1.f16086d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // Rj.g
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "block["
            r0.<init>(r1)
            gi.i r1 = r2.f16086d
            r0.append(r1)
            java.lang.String r1 = "] -> "
            r0.append(r1)
            java.lang.String r2 = super.toString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
