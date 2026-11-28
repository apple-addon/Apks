package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I1 implements O.e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.e1 f34255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.M f34256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.M f34257c;

    public I1(O.e1 r2, p024b0.J1 r3) {
            r1 = this;
            r1.<init>()
            r1.f34255a = r2
            K.K0 r2 = new K.K0
            r0 = 1
            r2.<init>(r3, r0)
            z0.M r2 = C4.f.f(r2)
            r1.f34256b = r2
            K.L0 r2 = new K.L0
            r0 = 3
            r2.<init>(r3, r0)
            z0.M r2 = C4.f.f(r2)
            r1.f34257c = r2
            return
    }

    @Override // O.e1
    public final java.lang.Object a(K.O0 r1, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            O.e1 r0 = r0.f34255a
            java.lang.Object r0 = r0.a(r1, r2, r3)
            return r0
    }

    @Override // O.e1
    public final boolean b() {
            r0 = this;
            O.e1 r0 = r0.f34255a
            boolean r0 = r0.b()
            return r0
    }

    @Override // O.e1
    public final boolean c() {
            r0 = this;
            z0.M r0 = r0.f34257c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final boolean d() {
            r0 = this;
            z0.M r0 = r0.f34256b
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final float e(float r1) {
            r0 = this;
            O.e1 r0 = r0.f34255a
            float r0 = r0.e(r1)
            return r0
    }
}
