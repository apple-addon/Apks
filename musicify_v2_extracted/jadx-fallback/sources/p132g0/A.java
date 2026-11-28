package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements p308oi.q<V0.C2558y, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.graphics.drawable.Drawable f58385a;

    public A(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.<init>()
            r0.f58385a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(V0.C2558y r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r2 = this;
            V0.y r3 = (V0.C2558y) r3
            long r0 = r3.f23313a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r3 = r5.intValue()
            r5 = r3 & 17
            r0 = 16
            r1 = 1
            if (r5 == r0) goto L15
            r5 = r1
            goto L16
        L15:
            r5 = 0
        L16:
            r3 = r3 & r1
            boolean r3 = r4.s(r3, r5)
            if (r3 == 0) goto L27
            g0.B r3 = p132g0.B.f58386a
            android.graphics.drawable.Drawable r2 = r2.f58385a
            r5 = 48
            r3.a(r2, r4, r5)
            goto L2a
        L27:
            r4.I()
        L2a:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
