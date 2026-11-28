package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p348qj.InterfaceC6246i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ji.g f25130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Wi.m f25131b;

    public n(Ji.g r1, Wi.m r2) {
            r0 = this;
            r0.<init>()
            r0.f25130a = r1
            r0.f25131b = r2
            return
    }

    @Override // p348qj.InterfaceC6246i
    public final p348qj.C6245h a(p087dj.b r3) {
            r2 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r3, r0)
            Wi.m r0 = r2.f25131b
            qj.l r1 = r0.c()
            qj.m r1 = r1.f74443c
            cj.e r1 = Bf.d.d(r1)
            Ji.g r2 = r2.f25130a
            Wi.u r2 = Wi.t.a(r2, r3, r1)
            if (r2 != 0) goto L1b
            r2 = 0
            return r2
        L1b:
            r1 = r2
            Ji.f r1 = (Ji.f) r1
            java.lang.Class<?> r1 = r1.f9412a
            dj.b r1 = Ki.C1633f.a(r1)
            r1.equals(r3)
            qj.h r2 = r0.f(r2)
            return r2
    }
}
