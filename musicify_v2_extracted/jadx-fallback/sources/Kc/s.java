package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f10928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f10929b;

    public s() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f10928a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f10929b = r0
            return
    }

    public s(p248lh.f r1, Rf.p r2, I.k1 r3) {
            r0 = this;
            r0.<init>()
            r0.f10928a = r1
            r0.f10929b = r2
            return
    }

    @Override // Rf.s
    public java.lang.Object o() {
            r3 = this;
            java.lang.Object r0 = r3.f10928a
            lh.f r0 = (p248lh.f) r0
            java.lang.Object r0 = r0.f64508a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r3 = r3.f10929b
            Rf.p r3 = (Rf.p) r3
            java.lang.Object r3 = r3.o()
            Rf.B r3 = (Rf.B) r3
            Kf.f r1 = new Kf.f
            r2 = 2
            r1.<init>(r2)
            Mf.p r2 = new Mf.p
            r2.<init>(r0, r3, r1)
            return r2
    }
}
