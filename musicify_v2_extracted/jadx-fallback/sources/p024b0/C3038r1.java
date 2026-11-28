package p024b0;

/* JADX INFO: renamed from: b0.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3038r1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E1.C1053l f34657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U5.V f34658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f34659c;

    public /* synthetic */ C3038r1(E1.C1053l r1, U5.V r2, kotlin.jvm.internal.F r3) {
            r0 = this;
            r0.<init>()
            r0.f34657a = r1
            r0.f34658b = r2
            r0.f34659c = r3
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.util.List r3 = (java.util.List) r3
            kotlin.jvm.internal.F r0 = r2.f34659c
            T r0 = r0.f62969a
            E1.X r0 = (E1.X) r0
            E1.l r1 = r2.f34657a
            E1.L r3 = r1.a(r3)
            if (r0 == 0) goto L14
            r1 = 0
            r0.a(r1, r3)
        L14:
            U5.V r2 = r2.f34658b
            r2.invoke(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
